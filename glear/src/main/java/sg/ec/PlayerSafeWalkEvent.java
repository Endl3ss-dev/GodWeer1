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
// Adapted from LiquidBounce ClientEvents.kt (object PlayerSafeWalkEvent),
// ported Kotlin -> Java (plan item A11.4).
package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


/**
 * Posted when the client asks whether safe-walk (stay on the block edge instead of
 * walking off) should be forced for the current tick.
 *
 * <p>Ported from LiquidBounce {@code PlayerSafeWalkEvent}: posted from the
 * {@code isStayingOnGroundSurface} mixin and from {@code SimulatedPlayerInput.fromClientPlayer}
 * (see {@code ScaffoldMovementMath.isCloseToEdge}). The Scaffold "Down" feature listens to it
 * and clears the flag when it wants the player to fall off the block.</p>
 */
public class PlayerSafeWalkEvent implements Event {
   private boolean safeWalk;

   public boolean isSafeWalk() {
      return this.safeWalk;
   }

   public void setSafeWalk(boolean safeWalk) {
      this.safeWalk = safeWalk;
   }

   public PlayerSafeWalkEvent() {
      this(false);
   }

   public PlayerSafeWalkEvent(boolean safeWalk) {
      this.safeWalk = safeWalk;
   }
}
