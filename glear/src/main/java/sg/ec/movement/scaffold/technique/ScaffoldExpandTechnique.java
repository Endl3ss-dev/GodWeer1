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
// Ported from LiquidBounce ScaffoldExpandTechnique.kt (96 lines), Kotlin -> Java 1:1.
// Direct forward reference: ScaffoldModule.getTargetedPosition (stage I6) [!].
// The LB int-setting suffix "blocks" is dropped — glear SliderSetting has no suffix [!].
package sg.ec.movement.scaffold.technique;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import sg.ec.Rotation;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.SliderValueType;
import sg.ec.blockfind.BlockPlacementTarget;
import sg.ec.blockfind.FaceTargetPositionFactory;
import sg.ec.blockfind.TargetFinding;
import sg.ec.math.Line;
import sg.ec.movement.scaffold.ScaffoldModule;

import static sg.ec.MinecraftAccess.MC;

/**
 * Expand technique: tries placement targets further and further along the view yaw.
 */
public final class ScaffoldExpandTechnique extends ScaffoldTechnique {

   public static final ScaffoldExpandTechnique INSTANCE = new ScaffoldExpandTechnique("Expand");

   public static final SliderSetting EXPAND_LENGTH =
      new SliderSetting("Length", 4.0F, 1.0F, 10.0F)
         .withStep(1.0F)
         .withValueType(SliderValueType.INTEGER);

   private ScaffoldExpandTechnique(String name) {
      super(name);
   }

   /**
    * Settings of this technique; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{EXPAND_LENGTH};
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
            TargetFinding.BlockOffsetOptions.Default,
            new TargetFinding.FaceHandlingOptions(
               FaceTargetPositionFactory.CenterTargetPositionFactory.INSTANCE,
               true
            ),
            bestStack,
            new TargetFinding.PlayerLocationOnPlacement(predictedPos, predictedPose)
         );

      int expandLength = EXPAND_LENGTH.getValue().intValue();

      for (int i = 0; i <= expandLength; i++) {
         BlockPos position = ScaffoldModule.getTargetedPosition(expandPos(predictedPos, i));

         BlockPlacementTarget result =
            TargetFinding.findBestBlockPlacementTarget(position, searchOptions);

         if (result != null) {
            return result;
         }
      }

      return null;
   }

   @Override
   public Rotation getRotations(BlockPlacementTarget target) {
      if (target == null) {
         return null;
      }

      Vec3 blockCenter = Vec3.atCenterOf(target.placedBlock());

      return Rotation.lookingAt(blockCenter, MC.player.getEyePosition());
   }

   @Override
   public BlockHitResult getCrosshairTarget(BlockPlacementTarget target, Rotation rotation) {
      if (target == null) {
         return null;
      }

      BlockHitResult crosshairTarget = super.getCrosshairTarget(target, rotation);

      if (crosshairTarget != null && target.doesCrosshairTargetMatchRequirements(crosshairTarget)) {
         return crosshairTarget;
      }

      return target.getBlockHitResult();
   }

   private static BlockPos expandPos(Vec3 position, int expand) {
      float yaw = MC.player.getYRot();

      return BlockPos.containing(position).offset(
         (int) (-Math.sin(Math.toRadians(yaw)) * expand),
         0,
         (int) (Math.cos(Math.toRadians(yaw)) * expand)
      );
   }
}
