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
// Ported from LiquidBounce ScaffoldTechnique.kt (64 lines), Kotlin -> Java 1:1.
// LB `sealed class` becomes `abstract class` (Java) [!]; the config parent
// (ModeValueGroup/ModuleScaffold.technique) is wired in stage I1 and skipped here [!].
package sg.ec.movement.scaffold.technique;

import java.util.Comparator;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import sg.ec.Raytracing;
import sg.ec.Rotation;
import sg.ec.blockfind.BlockPlacementTarget;
import sg.ec.blockfind.TargetFinding;
import sg.ec.math.Line;

/**
 * Base class of all scaffold placement techniques.
 */
public abstract class ScaffoldTechnique {

   private final String name;

   protected ScaffoldTechnique(String name) {
      this.name = name;
   }

   /**
    * LB {@code Mode(name)}: the technique's config key, used by the module's ModeSetting
    * (plan item I1).
    */
   public final String getName() {
      return this.name;
   }

   public abstract BlockPlacementTarget findPlacementTarget(
      Vec3 predictedPos,
      Pose predictedPose,
      Line optimalLine,
      ItemStack bestStack
   );

   public Rotation getRotations(BlockPlacementTarget target) {
      return target == null ? null : target.rotation();
   }

   public BlockHitResult getCrosshairTarget(BlockPlacementTarget target, Rotation rotation) {
      return Raytracing.traceFromPlayer(rotation);
   }

   /**
    * Prioritize the block that is closest to the line, if there was no line found,
    * prioritize the nearest block.
    */
   protected static Comparator<BlockPos> priorityComparator(Vec3 predictedPos, Line optimalLine) {
      return optimalLine != null
         ? TargetFinding.BlockPlacementTargetFindingOptions.leastBlockDistanceToLine(optimalLine)
         : TargetFinding.BlockPlacementTargetFindingOptions.leastBlockDistanceToPos(predictedPos);
   }
}
