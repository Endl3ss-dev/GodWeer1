/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015 - 2026 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
// Ported from LiquidBounce ScaffoldGodBridgeTechnique.kt (228 lines), Kotlin -> Java 1:1.
// Direct forward references (stages F10/I1/I4/I5/I6) [!]:
//   ScaffoldLedgeExtension + LedgeAction (F10), ScaffoldModule.isTechniqueSelected (I1),
//   ScaffoldModule.rawInput (I4), ScaffoldModule.blockCount (I5),
//   ScaffoldModule.getTargetedPosition + isValidCrosshairTarget (I6).
// clipLedged reconstruction: plan section 4 — LB PlayerSimulationCache.getSnapshotAt(1)
// is replaced by InputPredictor.simulateLocalPlayer(1); the flag is recomputed from the
// requested vs simulated horizontal displacement. DEVIATION [!]: LB sets clipLedged when
// its maybeBackOffFromEdge step-recovery changed the movement (partial edge backoff),
// while this proxy fires when tickLocal's collision check zeroed a horizontal component
// (full stop) — it can trigger more often (walls) and has no step recovery.
// The LB access-widener entry for LivingEntity.getJumpPower was added to
// dimasik.accesswidener [!]; the "blocks"-style labels and canBeNone have no glear
// equivalent (plan section 2) [!].
package sg.ec.movement.scaffold.technique;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import sg.ec.DirectionalInput;
import sg.ec.InputPredictor;
import sg.ec.MinMaxSetting;
import sg.ec.MultiToggleSetting;
import sg.ec.Raytracing;
import sg.ec.Rotation;
import sg.ec.Setting;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;
import sg.ec.SliderValueType;
import sg.ec.blockfind.BlockPlacementTarget;
import sg.ec.blockfind.BlockPosOffsets;
import sg.ec.blockfind.FaceTargetPositionFactory;
import sg.ec.blockfind.TargetFinding;
import sg.ec.math.Line;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;
import sg.ec.movement.scaffold.feature.LedgeAction;
import sg.ec.movement.scaffold.feature.ScaffoldLedgeExtension;

import static sg.ec.MinecraftAccess.MC;

/**
 * GodBridge technique: places blocks while bridging backwards/diagonally, with ledge
 * protection actions (jump/sneak/stop input/step back).
 */
public final class ScaffoldGodBridgeTechnique extends ScaffoldTechnique implements ScaffoldLedgeExtension {

   public static final ScaffoldGodBridgeTechnique INSTANCE = new ScaffoldGodBridgeTechnique("GodBridge");

   private static final double VANILLA_GRAVITY = 0.08;
   private static final double VANILLA_VERTICAL_DRAG = 0.98;

   private static final SliderSetting SNEAK_TIME_LOW = new SliderSetting("SneakTime Min", 1, 1, 10).withStep(1);
   private static final SliderSetting SNEAK_TIME_HIGH =
      new SliderSetting("SneakTime Max", 1, 1, 10).withStep(1).minimumFrom(SNEAK_TIME_LOW);
   /**
    * LB {@code intRange("SneakTime", 1..1, 1..10)}; glear splits MinMax endpoints into two
    * sliders (ScaffoldClicker precedent) [!]. {@code sneakTime.random()} becomes
    * {@code sample()} rounded: identical for the default 1..1, upper-exclusive before
    * rounding for wider ranges (LB IntRange.random is inclusive) [!].
    */
   public static final MinMaxSetting SNEAK_TIME = new MinMaxSetting("SneakTime", SNEAK_TIME_LOW, SNEAK_TIME_HIGH);

   /**
    * LB {@code enum class Mode(override val tag, val creator)} — the Tagged tags are kept
    * for the MultiToggleSetting option names (plan section 2).
    */
   public enum Mode {
      JUMP("Jump", () -> new LedgeAction(true, 0, false, false)),
      SNEAK("Sneak", () -> new LedgeAction(false, Math.round(SNEAK_TIME.sample()), false, false)),
      /**
       * Might not be as consistent as the other modes.
       */
      STOP_INPUT("StopInput", () -> new LedgeAction(false, 0, true, false)),
      BACKWARDS("Backwards", () -> new LedgeAction(false, 0, false, true));

      private final String tag;
      private final Supplier<LedgeAction> creator;

      Mode(String tag, Supplier<LedgeAction> creator) {
         this.tag = tag;
         this.creator = creator;
      }

      public String getTag() {
         return this.tag;
      }

      public LedgeAction create() {
         return this.creator.get();
      }
   }

   /**
    * LB {@code multiEnumChoice("Modes", Mode.JUMP, canBeNone = false)}: default = JUMP.
    * glear MultiToggleSetting cannot express canBeNone — an empty selection falls back to
    * SNEAK at the pick sites instead of LB's UI-level guarantee [!].
    */
   public static final MultiToggleSetting MODES = new MultiToggleSetting("Modes", modeOptions());

   public static final SliderSetting FORCE_SNEAK_BELOW_COUNT =
      new SliderSetting("ForceSneakBelowCount", 3.0F, 0.0F, 10.0F)
         .withStep(1.0F)
         .withValueType(SliderValueType.INTEGER);

   private static boolean isOnRightSide = false;

   private ScaffoldGodBridgeTechnique(String name) {
      super(name);
   }

   /**
    * Settings of this technique; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{MODES, FORCE_SNEAK_BELOW_COUNT, SNEAK_TIME};
   }

   @Override
   public LedgeAction ledge(BlockPlacementTarget target, Rotation rotation) {
      if (!ScaffoldModule.isTechniqueSelected(this)) {
         return LedgeAction.NO_LEDGE;
      }

      Vec3 positionBefore = MC.player.position();
      Vec3 requestedMotion = MC.player.getDeltaMovement();

      // tickLocal adds the sprint-jump horizontal impulse to the velocity before moving;
      // mirror it so the clip check does not misfire while sprint-jumping.
      if (MC.player.input.keyPresses.jump() && MC.player.onGround() && MC.player.isSprinting()) {
         float jumpYaw = (float) Math.toRadians(MC.player.getYRot());
         requestedMotion = requestedMotion.add(-Math.sin(jumpYaw) * 0.2, 0.0, Math.cos(jumpYaw) * 0.2);
      }

      InputPredictor snapshotOne = InputPredictor.simulateLocalPlayer(1);

      Vec3 appliedMotion = snapshotOne.pos.subtract(positionBefore);
      boolean clipLedged = !Mth.equal(requestedMotion.x, appliedMotion.x)
         || !Mth.equal(requestedMotion.z, appliedMotion.z);

      if (!clipLedged) {
         return LedgeAction.NO_LEDGE;
      }

      Vec3 cameraPosition = snapshotOne.pos.add(0.0, MC.player.getEyeHeight(), 0.0);
      BlockHitResult currentCrosshairTarget =
         Raytracing.traceFromPoint(cameraPosition, rotation.directionVector());

      if (target == null) {
         return LedgeAction.NO_LEDGE;
      }

      boolean targetFulfillsRequirements =
         target.doesCrosshairTargetMatchRequirements(currentCrosshairTarget);
      boolean isValidCrosshairTarget =
         ScaffoldModule.isValidCrosshairTarget(currentCrosshairTarget);

      // Does the crosshair target meet the requirements?
      if (targetFulfillsRequirements && isValidCrosshairTarget) {
         return LedgeAction.NO_LEDGE;
      }

      // If the crosshair target does not meet the requirements, we need to prevent the
      // player from falling off the ledge e.g. by jumping or sneaking.
      List<Mode> selectedModes = selectedModes();
      Mode currentMode = ScaffoldModule.blockCount < FORCE_SNEAK_BELOW_COUNT.getValue().intValue()
         ? Mode.SNEAK
         : randomOf(selectedModes);

      Mode effectiveMode;

      if (currentMode == Mode.JUMP && canJumpTwoBlocksHigh()) {
         List<Mode> filtered = new ArrayList<>(selectedModes);
         filtered.remove(Mode.JUMP);
         effectiveMode = filtered.isEmpty() ? Mode.SNEAK : randomOf(filtered);
      } else {
         effectiveMode = currentMode;
      }

      return effectiveMode.create();
   }

   @Override
   public BlockPlacementTarget findPlacementTarget(
      Vec3 predictedPos,
      Pose predictedPose,
      Line optimalLine,
      ItemStack bestStack
   ) {
      TargetFinding.BlockPlacementTargetFindingOptions searchOptions =
         new TargetFinding.BlockPlacementTargetFindingOptions(
            new TargetFinding.BlockOffsetOptions(
               BlockPosOffsets.NORMAL.getOffsets(),
               TargetFinding.BlockPlacementTargetFindingOptions.leastBlockDistanceToPos(predictedPos)
            ),
            new TargetFinding.FaceHandlingOptions(
               FaceTargetPositionFactory.CenterTargetPositionFactory.INSTANCE
            ),
            bestStack,
            new TargetFinding.PlayerLocationOnPlacement(predictedPos, predictedPose)
         );

      return TargetFinding.findBestBlockPlacementTarget(
         ScaffoldModule.getTargetedPosition(BlockPos.containing(predictedPos)),
         searchOptions
      );
   }

   @Override
   public Rotation getRotations(BlockPlacementTarget target) {
      if (ScaffoldModule.rawInput.equals(DirectionalInput.NONE)) {
         if (target == null) {
            return null;
         }

         return getRotationForNoInput(target);
      }

      float direction =
         ScaffoldMovementMath.getMovementDirectionOfInput(MC.player, ScaffoldModule.rawInput) + 180.0F;

      // Round to 45°-steps (NORTH, NORTH_EAST, etc.)
      float movingYaw = Math.round(direction / 45.0F) * 45.0F;
      boolean isMovingStraight = movingYaw % 90.0F == 0.0F;

      return isMovingStraight
         ? getRotationForStraightInput(movingYaw)
         : getRotationForDiagonalInput(movingYaw);
   }

   private static Rotation getRotationForStraightInput(float movingYaw) {
      if (MC.player.onGround()) {
         isOnRightSide =
            Math.floor(MC.player.getX() + Math.cos(Math.toRadians(movingYaw)) * 0.5)
               != Math.floor(MC.player.getX())
            || Math.floor(MC.player.getZ() + Math.sin(Math.toRadians(movingYaw)) * 0.5)
               != Math.floor(MC.player.getZ());

         BlockPos posInDirection = BlockPos.containing(
            MC.player.position().relative(Direction.fromYRot(movingYaw), 0.6)
         );

         BlockState belowPlayer = blockState(MC.player.blockPosition().below());
         BlockState belowNext = blockState(posInDirection.below());
         boolean isLeaningOffBlock = belowPlayer != null && belowPlayer.isAir();
         boolean nextBlockIsAir = belowNext != null && belowNext.isAir();

         if (isLeaningOffBlock && nextBlockIsAir) {
            isOnRightSide = !isOnRightSide;
         }
      }

      float finalYaw = movingYaw + (isOnRightSide ? 45.0F : -45.0F);
      return new Rotation(finalYaw, 75.7F);
   }

   private static Rotation getRotationForDiagonalInput(float movingYaw) {
      return new Rotation(movingYaw, 75.6F);
   }

   private static Rotation getRotationForNoInput(BlockPlacementTarget target) {
      float axisMovement = (float) (Math.floor(target.rotation().yaw() / 90.0) * 90.0);

      float yaw = axisMovement + 45.0F;
      float pitch = 75.0F;

      return new Rotation(yaw, pitch);
   }

   /**
    * Uses vanilla jump power as the initial upward velocity and then integrates the
    * vanilla per-tick gravity/drag until the upward motion is exhausted.
    *
    * <p>{@code LivingEntity.getJumpPower} is protected — reachable through the
    * dimasik.accesswidener entry added for this port [!].</p>
    */
   private static boolean canJumpTwoBlocksHigh() {
      double verticalMotion = MC.player.getJumpPower();
      double height = 0.0;

      while (verticalMotion > 0.0) {
         height += verticalMotion;
         verticalMotion = (verticalMotion - VANILLA_GRAVITY) * VANILLA_VERTICAL_DRAG;
      }

      // Player can only move up more than one block at a time
      return height >= 2.0;
   }

   private static List<Mode> selectedModes() {
      List<Mode> result = new ArrayList<>();

      for (Mode mode : Mode.values()) {
         if (MODES.isSelected(mode.getTag())) {
            result.add(mode);
         }
      }

      return result;
   }

   /**
    * LB {@code collection.random()}; an empty selection (impossible in LB because of
    * {@code canBeNone = false}) falls back to {@code Mode.SNEAK} [!].
    */
   private static Mode randomOf(List<Mode> modes) {
      if (modes.isEmpty()) {
         return Mode.SNEAK;
      }

      return modes.get(ThreadLocalRandom.current().nextInt(modes.size()));
   }

   private static SettingOption[] modeOptions() {
      Mode[] modes = Mode.values();
      SettingOption[] options = new SettingOption[modes.length];

      for (int i = 0; i < modes.length; i++) {
         // LB default: multiEnumChoice("Modes", Mode.JUMP, ...)
         options[i] = new SettingOption(modes[i].getTag(), modes[i] == Mode.JUMP);
      }

      return options;
   }

   private static BlockState blockState(BlockPos pos) {
      return MC.level == null ? null : MC.level.getBlockState(pos);
   }
}
