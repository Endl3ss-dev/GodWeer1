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
// Ported from LiquidBounce ScaffoldLedgeFeature.kt (top-level ledge() function,
// 72 lines). Direct forward references (I3/I5) [!]: ScaffoldModule.getRotationStrategy
// (A10 calculateTicks host), ScaffoldModule.blockCount. LB debugParameter calls are
// omitted (section 4).
package sg.ec.movement.scaffold.feature;

import sg.ec.Rotation;
import sg.ec.blockfind.BlockPlacementTarget;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;

import static sg.ec.MinecraftAccess.MC;

/**
 * Ledge protection: decides how to keep the player from walking off the block they are
 * bridging from.
 */
public final class ScaffoldLedgeFeature {

   private ScaffoldLedgeFeature() {
   }

   public static LedgeAction ledge(
      BlockPlacementTarget target,
      Rotation rotation,
      ScaffoldLedgeExtension extension
   ) {
      if (ScaffoldMovementMath.isCloseToEdge(MC.player)) {
         int ticks = ScaffoldModule.getRotationStrategy().calculateTicks(rotation);

         // LB debugParameter("TicksUntilDestination") — skipped (section 4)

         boolean isLowOnBlocks = ScaffoldModule.blockCount <= 0;
         boolean isNotReady = ticks >= 1;

         if (isLowOnBlocks || isNotReady) {
            return new LedgeAction(false, Math.max(1, ticks), false, false);
         }
      }

      return extension != null ? extension.ledge(target, rotation) : LedgeAction.NO_LEDGE;
   }
}
