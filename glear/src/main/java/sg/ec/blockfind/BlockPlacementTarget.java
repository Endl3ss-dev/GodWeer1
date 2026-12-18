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
// Ported from LiquidBounce TargetFinding.kt (data class BlockPlacementTarget),
// Kotlin -> Java 1:1.
package sg.ec.blockfind;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import sg.ec.Rotation;

/**
 * A draft of a block placement found by {@code findBestBlockPlacementTarget}.
 *
 * @param interactedBlockPos BlockPos which is right-clicked
 * @param placedBlock block pos at which a new block is placed
 * @param direction face of {@code interactedBlockPos} that is clicked
 * @param interactionPoint exact point on {@code interactedBlockPos} selected by target finding
 * @param minPlacementY some blocks must be placed above a certain height of the block (for
 * example stairs and slabs must be placed at the upper half, {@code minY = 0.5})
 * @param rotation rotation aiming at {@code interactionPoint}
 */
public record BlockPlacementTarget(
   BlockPos interactedBlockPos,
   BlockPos placedBlock,
   Direction direction,
   Vec3 interactionPoint,
   double minPlacementY,
   Rotation rotation
) {

   public BlockHitResult getBlockHitResult() {
      return new BlockHitResult(this.interactionPoint, this.direction, this.interactedBlockPos, false);
   }

   public boolean doesCrosshairTargetMatchRequirements(BlockHitResult crosshairTarget) {
      if (crosshairTarget.getType() != HitResult.Type.BLOCK) {
         return false;
      }

      if (!crosshairTarget.getBlockPos().equals(this.interactedBlockPos)) {
         return false;
      }

      if (crosshairTarget.getDirection() != this.direction) {
         return false;
      }

      return crosshairTarget.getLocation().y >= this.minPlacementY;
   }
}
