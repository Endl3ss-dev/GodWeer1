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
// Ported from LiquidBounce utils/raytracing/Raytracing.kt (traceFromPlayer/traceFromPoint).
// Not a scaffold file in LB; placed at sg/ec root as shared infrastructure (plan section 1
// policy for reuse candidates) [!]. Only the two functions scaffold needs are ported —
// the LB default rotation (RotationManager.currentRotation ?: player.rotation) and
// hasLineOfSight are not (no scaffold call site uses them) [!].
package sg.ec;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.ClipContext;

import static sg.ec.MinecraftAccess.MC;

/**
 * Raytracing helpers (LB {@code Raytracing.kt}).
 */
public final class Raytracing {

   private Raytracing() {
   }

   /**
    * Traces from the player's eyes along the given rotation.
    *
    * <p>LB defaults: {@code range = max(blockInteractionRange, entityInteractionRange)},
    * {@code block = OUTLINE}, {@code fluid = NONE}, {@code tickDelta = 1},
    * {@code entity = mc.cameraEntity}.</p>
    */
   public static BlockHitResult traceFromPlayer(Rotation rotation) {
      return traceFromPoint(
         Math.max(MC.player.blockInteractionRange(), MC.player.entityInteractionRange()),
         ClipContext.Block.OUTLINE,
         ClipContext.Fluid.NONE,
         MC.player.getEyePosition(1.0F),
         rotation.directionVector()
      );
   }

   /**
    * LB {@code traceFromPoint(start, direction)} with its default range/block/fluid.
    */
   public static BlockHitResult traceFromPoint(Vec3 start, Vec3 direction) {
      return traceFromPoint(
         Math.max(MC.player.blockInteractionRange(), MC.player.entityInteractionRange()),
         ClipContext.Block.OUTLINE,
         ClipContext.Fluid.NONE,
         start,
         direction
      );
   }

   public static BlockHitResult traceFromPoint(
      double range,
      ClipContext.Block block,
      ClipContext.Fluid fluid,
      Vec3 start,
      Vec3 direction
   ) {
      Vec3 end = start.add(direction.x * range, direction.y * range, direction.z * range);
      Entity cameraEntity = MC.getCameraEntity();

      return MC.level.clip(new ClipContext(start, end, block, fluid, cameraEntity));
   }
}
