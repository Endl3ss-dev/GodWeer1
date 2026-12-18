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
// Adapted from LiquidBounce GameEvents.kt (class SprintEvent), ported Kotlin -> Java 1:1.
// Named SprintStateEvent to stay clear of the existing glear SprintStartEvent/SprintSyncEvent.
package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


/**
 * Sprint decision hook with its evaluation source (LB {@code SprintEvent}):
 * posted when the client computes whether sprinting should be on — from keyboard input
 * ({@link Source#INPUT}), from the movement tick ({@link Source#MOVEMENT_TICK}) or right
 * before the sprint state is synced to the server ({@link Source#NETWORK}).
 * Listeners may flip {@code sprint} to override the decision.
 */
public final class SprintStateEvent implements Event {

   public enum Source {
      INPUT,
      MOVEMENT_TICK,
      NETWORK
   }

   private final DirectionalInput directionalInput;
   private boolean sprint;
   private final Source source;

   public SprintStateEvent(DirectionalInput directionalInput, boolean sprint, Source source) {
      this.directionalInput = directionalInput;
      this.sprint = sprint;
      this.source = source;
   }

   public DirectionalInput getDirectionalInput() {
      return directionalInput;
   }

   public boolean getSprint() {
      return sprint;
   }

   public void setSprint(boolean sprint) {
      this.sprint = sprint;
   }

   public Source getSource() {
      return source;
   }
}
