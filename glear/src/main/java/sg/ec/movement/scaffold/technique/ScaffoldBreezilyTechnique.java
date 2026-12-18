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
// Ported from LiquidBounce ScaffoldBreezilyTechnique.kt (169 lines), Kotlin -> Java 1:1.
// Direct forward references (stages I4/I6) [!]: ScaffoldModule.rawInput,
// ScaffoldModule.getTargetedPosition. LB MovementInputEvent carries a whole
// DirectionalInput; the glear event uses individual pressed flags — only left/right are
// rewritten here, forwards/backwards stay untouched, so the semantics match [!].
// The LB floatRange suffix "blocks" is dropped (no glear equivalent, plan section 2) [!];
// LB floatRange.random() and glear MinMaxSetting.sample() are both upper-exclusive
// ThreadLocalRandom draws — EdgeDistance sampling is identical [!].
package sg.ec.movement.scaffold.technique;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import sg.ec.DimasikClient;
import sg.ec.DirectionalInput;
import sg.ec.EventListener;
import sg.ec.MinMaxSetting;
import sg.ec.MovementInputEvent;
import sg.ec.Rotation;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.blockfind.BlockPlacementTarget;
import sg.ec.blockfind.BlockPosOffsets;
import sg.ec.blockfind.FaceTargetPositionFactory;
import sg.ec.blockfind.TargetFinding;
import sg.ec.math.Line;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;

import static sg.ec.MinecraftAccess.MC;

/**
 * Breezily technique: strafes along the block edge while bridging forwards.
 */
public final class ScaffoldBreezilyTechnique extends ScaffoldTechnique {

   public static final ScaffoldBreezilyTechnique INSTANCE = new ScaffoldBreezilyTechnique("Breezily");

   private static float lastSideways = 0.0F;
   private static long lastAirTime = 0L;
   private static double currentEdgeDistanceRandom = 0.45;

   private static final SliderSetting EDGE_DISTANCE_LOW =
      new SliderSetting("EdgeDistance Min", 0.45F, 0.25F, 0.5F);
   private static final SliderSetting EDGE_DISTANCE_HIGH =
      new SliderSetting("EdgeDistance Max", 0.5F, 0.25F, 0.5F).minimumFrom(EDGE_DISTANCE_LOW);
   /**
    * LB {@code floatRange("EdgeDistance", 0.45f..0.5f, 0.25f..0.5f, "blocks")}; glear
    * splits MinMax endpoints into two sliders (ScaffoldClicker precedent) [!].
    */
   public static final MinMaxSetting EDGE_DISTANCE =
      new MinMaxSetting("EdgeDistance", EDGE_DISTANCE_LOW, EDGE_DISTANCE_HIGH);

   /**
    * Priority 30 = LB {@code SAFETY_FEATURE} (−50) mapped by plan section 3. Registered
    * from the I2 lifecycle like the other technique listeners [!].
    */
   private final EventListener<MovementInputEvent> movementInputEventListener = new EventListener<>() {

      @Override
      public int getPriority() {
         return 30;
      }

      @Override
      public void onEvent(MovementInputEvent event) {
         handleMovementInput(event);
      }
   };

   private ScaffoldBreezilyTechnique(String name) {
      super(name);
   }

   /**
    * Settings of this technique; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{EDGE_DISTANCE};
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

   private static void handleMovementInput(MovementInputEvent event) {
      if (!event.isForwardPressed() || MC.player.isShiftKeyDown()) {
         return;
      }

      BlockState below = blockState(MC.player.blockPosition().below());

      if (below != null && below.isAir()) {
         lastAirTime = System.currentTimeMillis();
      } else if (System.currentTimeMillis() - lastAirTime > 500L) {
         return;
      }

      double modX = MC.player.getX() - Math.floor(MC.player.getX());
      double modZ = MC.player.getZ() - Math.floor(MC.player.getZ());

      double ma = 1.0 - currentEdgeDistanceRandom;
      float currentSideways = 0.0F;

      switch (Direction.fromYRot(MC.player.getYRot())) {
         case SOUTH -> {
            if (modX > ma) currentSideways = 1.0F;
            if (modX < currentEdgeDistanceRandom) currentSideways = -1.0F;
         }
         case NORTH -> {
            if (modX > ma) currentSideways = -1.0F;
            if (modX < currentEdgeDistanceRandom) currentSideways = 1.0F;
         }
         case EAST -> {
            if (modZ > ma) currentSideways = -1.0F;
            if (modZ < currentEdgeDistanceRandom) currentSideways = 1.0F;
         }
         case WEST -> {
            if (modZ > ma) currentSideways = 1.0F;
            if (modZ < currentEdgeDistanceRandom) currentSideways = -1.0F;
         }
         default -> {
            // do nothing
         }
      }

      if (lastSideways != currentSideways && currentSideways != 0.0F) {
         lastSideways = currentSideways;
         currentEdgeDistanceRandom = EDGE_DISTANCE.sample();
      }

      // LB: event.directionalInput = DirectionalInput(fwd, bwd, lastSideways == -1,
      // lastSideways == 1) — forwards/backwards preserved, left/right rewritten.
      event.setLeftPressed(lastSideways == -1.0F);
      event.setRightPressed(lastSideways == 1.0F);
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
      return new Rotation(movingYaw, 80.0F);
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

   private static BlockState blockState(BlockPos pos) {
      return MC.level == null ? null : MC.level.getBlockState(pos);
   }
}
