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
// Ported from LiquidBounce ScaffoldNormalTechnique.kt (182 lines), Kotlin -> Java 1:1.
// Direct forward references to files ported later (F6/F8/I6 — resolved by stage L) [!]:
//   ScaffoldDownFeature.shouldGoDown, ScaffoldTellyFeature.ENABLED/doNotAim/getResetMode,
//   ScaffoldModule.getTargetedPosition. LB `tree(...)` config wiring is done in I1 [!].
package sg.ec.movement.scaffold.technique;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import sg.ec.BooleanSetting;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.ModeSetting;
import sg.ec.PlayerAfterJumpEvent;
import sg.ec.Raytracing;
import sg.ec.Rotation;
import sg.ec.Setting;
import sg.ec.SettingOption;
import sg.ec.blockfind.AimMode;
import sg.ec.blockfind.BlockPlacementTarget;
import sg.ec.blockfind.BlockPosOffsets;
import sg.ec.blockfind.FaceTargetPositionFactory;
import sg.ec.blockfind.RotationTargetPositionFactories;
import sg.ec.blockfind.TargetFinding;
import sg.ec.math.Line;
import sg.ec.movement.scaffold.ScaffoldModule;
import sg.ec.movement.scaffold.technique.normal.ScaffoldDownFeature;
import sg.ec.movement.scaffold.technique.normal.ScaffoldTellyFeature;

import static sg.ec.MinecraftAccess.MC;

/**
 * Normal technique, which is basically just normal scaffold.
 */
public final class ScaffoldNormalTechnique extends ScaffoldTechnique {

   public static final ScaffoldNormalTechnique INSTANCE = new ScaffoldNormalTechnique("Normal");

   public static final ModeSetting AIM_MODE =
      new ModeSetting("RotationMode", AimMode.STABILIZED.ordinal(), aimModeOptions());

   public static final BooleanSetting REQUIRES_SIGHT = new BooleanSetting("RequiresSight", false);

   private static double randomization = ThreadLocalRandom.current().nextDouble(-0.02, 0.02);

   /**
    * LB registers this handler at object init; glear subscribes only while the scaffold
    * module is enabled (ModuleRegistry rule) — registered from the I2 lifecycle [!].
    * Priority 30 = LB {@code SAFETY_FEATURE} (−50) mapped by plan section 3.
    */
   private final EventListener<PlayerAfterJumpEvent> afterJumpEventListener = new EventListener<>() {

      @Override
      public int getPriority() {
         return 30;
      }

      @Override
      public void onEvent(PlayerAfterJumpEvent event) {
         randomization = ThreadLocalRandom.current().nextDouble(-0.01, 0.01);
      }
   };

   private ScaffoldNormalTechnique(String name) {
      super(name);
   }

   /**
    * Settings of this technique; registered by the scaffold module (plan item I1, with
    * visibility bound to the {@code RotationMode} selection).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{AIM_MODE, REQUIRES_SIGHT};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   @Override
   public BlockPlacementTarget findPlacementTarget(
      Vec3 predictedPos,
      Pose predictedPose,
      Line optimalLine,
      ItemStack bestStack
   ) {
      Comparator<BlockPos> priorityComparator = priorityComparator(predictedPos, optimalLine);

      // LB: if (ModuleFreeze.running) FULL — glear has no Freeze module, that branch is a
      // permanent false stub (plan section 4) [!]
      List<BlockPos> offsets = ScaffoldDownFeature.shouldGoDown()
         ? BlockPosOffsets.DOWN.getOffsets()
         : BlockPosOffsets.NORMAL.getOffsets();

      FaceTargetPositionFactory facePositionFactory =
         getFacePositionFactoryForConfig(predictedPos, predictedPose, optimalLine);

      TargetFinding.BlockPlacementTargetFindingOptions searchOptions =
         new TargetFinding.BlockPlacementTargetFindingOptions(
            new TargetFinding.BlockOffsetOptions(offsets, priorityComparator),
            new TargetFinding.FaceHandlingOptions(
               facePositionFactory,
               ScaffoldDownFeature.shouldGoDown()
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
      if (ScaffoldTellyFeature.ENABLED.getValue() && ScaffoldTellyFeature.doNotAim()) {
         return switch (ScaffoldTellyFeature.getResetMode()) {
            case REVERSE -> new Rotation(
               Math.round(MC.player.getYRot() / 45.0F) * 45.0F,
               MC.player.getXRot() < 45.0F ? 45.0F : MC.player.getXRot()
            );
            case RESET -> null;
         };
      }

      if (REQUIRES_SIGHT.getValue()) {
         if (target == null) {
            return null;
         }

         BlockHitResult raycast = Raytracing.traceFromPlayer(target.rotation());

         if (raycast.getType() == HitResult.Type.BLOCK
            && raycast.getBlockPos().equals(target.interactedBlockPos())) {
            return target.rotation();
         }
      }

      return super.getRotations(target);
   }

   @Override
   public BlockHitResult getCrosshairTarget(BlockPlacementTarget target, Rotation rotation) {
      if (target == null) {
         return null;
      }

      BlockHitResult crosshairTarget = super.getCrosshairTarget(target, rotation);

      // Prefer a visible hit result
      if (crosshairTarget != null && target.doesCrosshairTargetMatchRequirements(crosshairTarget)) {
         return crosshairTarget;
      }

      // Allow a non-visible hit result
      if (ScaffoldDownFeature.shouldGoDown()) {
         return target.getBlockHitResult();
      }

      return null;
   }

   private static FaceTargetPositionFactory getFacePositionFactoryForConfig(
      Vec3 predictedPos,
      Pose predictedPose,
      Line optimalLine
   ) {
      FaceTargetPositionFactory.PositionFactoryConfiguration config =
         new FaceTargetPositionFactory.PositionFactoryConfiguration(
            predictedPos.add(0.0, MC.player.getEyeHeight(predictedPose), 0.0),
            randomization
         );

      return switch (currentAimMode()) {
         case CENTER -> FaceTargetPositionFactory.CenterTargetPositionFactory.INSTANCE;
         case RANDOM -> FaceTargetPositionFactory.RandomTargetPositionFactory.INSTANCE;
         case STABILIZED ->
            new RotationTargetPositionFactories.StabilizedRotationTargetPositionFactory(config, optimalLine);
         case NEAREST_ROTATION ->
            new RotationTargetPositionFactories.NearestRotationTargetPositionFactory(config);
         case REVERSE_YAW ->
            new RotationTargetPositionFactories.ReverseYawTargetPositionFactory(config);
         case DIAGONAL_YAW ->
            new RotationTargetPositionFactories.DiagonalYawTargetPositionFactory(config);
         case ANGLE_YAW ->
            new RotationTargetPositionFactories.AngleYawTargetPositionFactory(config);
         case EDGE_POINT ->
            new RotationTargetPositionFactories.EdgePointTargetPositionFactory(config);
      };
   }

   /**
    * LB {@code by enumChoice("RotationMode", AimMode.STABILIZED)}: the selected option name
    * is the AimMode tag (plan section 2).
    */
   private static AimMode currentAimMode() {
      String selected = AIM_MODE.getSelectedOption().getName();

      for (AimMode mode : AimMode.values()) {
         if (mode.getTag().equals(selected)) {
            return mode;
         }
      }

      return AimMode.STABILIZED;
   }

   private static SettingOption[] aimModeOptions() {
      AimMode[] modes = AimMode.values();
      SettingOption[] options = new SettingOption[modes.length];

      for (int i = 0; i < modes.length; i++) {
         options[i] = new SettingOption(modes[i].getTag());
      }

      return options;
   }

}
