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
// Adapted from LiquidBounce NetworkEvents.kt (class BlinkPacketEvent) +
// BlinkManager.Action, ported Kotlin -> Java 1:1.
package sg.ec;

import net.minecraft.network.protocol.Packet;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


/**
 * Asked right before the blink queue decides what to do with a packet
 * (LB {@code BlinkManager.fireEvent}). Listeners raise the {@link Action} — the setter
 * keeps the highest-priority vote ({@code QUEUE > PASS > FLUSH}), exactly like LB's
 * {@code BlinkPacketEvent.action} property. Scaffold's Blink feature votes
 * {@code QUEUE} while its pulse is active.
 */
public final class BlinkPacketEvent implements Event {

   public enum Origin {
      INCOMING,
      OUTGOING
   }

   /**
    * LB {@code BlinkManager.Action} — {@code FLUSH(0)} default: flush the queue and let the
    * packet through; {@code PASS(1)}: leave everything as is; {@code QUEUE(2)}: queue it.
    */
   public enum Action {
      FLUSH(0),
      PASS(1),
      QUEUE(2);

      public final int priority;

      Action(int priority) {
         this.priority = priority;
      }
   }

   private final Packet<?> packet;
   private final Origin origin;
   private Action action = Action.FLUSH;

   public BlinkPacketEvent(Packet<?> packet, Origin origin) {
      this.packet = packet;
      this.origin = origin;
   }

   public Packet<?> getPacket() {
      return packet;
   }

   public Origin getOrigin() {
      return origin;
   }

   public Action getAction() {
      return action;
   }

   /**
    * LB's action setter: only a strictly higher-priority vote replaces the current one.
    */
   public void setAction(Action action) {
      if (action == this.action || this.action.priority >= action.priority) {
         return;
      }

      this.action = action;
   }
}
