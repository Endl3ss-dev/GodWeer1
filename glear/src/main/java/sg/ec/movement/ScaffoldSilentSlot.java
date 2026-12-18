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
// Adapted from LiquidBounce SilentHotbar.kt (net.ccbluex.liquidbounce.utils.client.SilentHotbar),
// ported Kotlin -> Java 1:1 on top of the existing glear HotbarSlotLease adapter.
package sg.ec.movement;

import sg.ec.HotbarSlotLease;

/**
 * Timed silent hotbar selection for Scaffold (LB {@code SilentHotbar}).
 *
 * <p>Semantics 1:1 with LB: {@link #selectSlotSilently(Object, int, int)} enforces a hotbar slot
 * for {@code ticksUntilReset} game ticks, then restores the player's original slot;
 * {@link #resetSlot(Object)} restores immediately (only for the same requester).
 * LB's {@code SelectHotbarSlotSilentlyEvent} veto has no glear counterpart — the glear
 * {@link HotbarSlotLease#acquire} result is returned instead (fails when there is no
 * player/gameMode).</p>
 *
 * <p>Not thread-safe, main thread only (as in LB). Unlike LB's global EventListener, the
 * countdown is advanced by {@link #tick()}, which Scaffold calls first in its
 * {@code PlayerTickEvent} handler — same relative order as LB's {@code GameTickEvent}
 * priority 1001 before the module's own handler.</p>
 */
public final class ScaffoldSilentSlot {

   private static final ScaffoldSilentSlot INSTANCE = new ScaffoldSilentSlot();

   /** LB {@code Inventory.SELECTION_SIZE} (hotbar slots 0..8). */
   private static final int HOTBAR_SIZE = 9;

   private Object requester;
   private int ticksUntilReset;
   private int ticksSinceLastUpdate;
   private boolean active;

   private ScaffoldSilentSlot() {
   }

   public static ScaffoldSilentSlot getInstance() {
      return INSTANCE;
   }

   /**
    * LB {@code SilentHotbar.selectSlotSilently(requester, slot, ticksUntilReset)}:
    * silently selects hotbar slot {@code slot} (0..8) for {@code ticksUntilReset} ticks.
    *
    * @return {@code true} when the slot is selected or no selection is required,
    *         {@code false} when the request failed (no player/gameMode/invalid slot)
    */
   public boolean selectSlotSilently(Object requester, int slot, int ticksUntilReset) {
      if (requester == null || slot < 0 || slot >= HOTBAR_SIZE) {
         return false;
      }

      if (this.active && this.requester != requester) {
         // LB overwrites the state unconditionally; the lease hands the slot over.
         HotbarSlotLease.getInstance().transfer(this.requester, requester);
      }

      boolean acquired = HotbarSlotLease.getInstance().acquire(requester, slot, false);
      if (!acquired) {
         return false;
      }

      this.requester = requester;
      this.ticksUntilReset = ticksUntilReset;
      this.ticksSinceLastUpdate = 0;
      this.active = true;
      return true;
   }

   /**
    * LB {@code SilentHotbar.resetSlot(requester)}: restores the original slot immediately
    * when {@code requester} owns the current selection.
    */
   public void resetSlot(Object requester) {
      if (this.active && this.requester == requester) {
         HotbarSlotLease.getInstance().release(requester);
         clear();
      }
   }

   /**
    * LB {@code SilentHotbar.isSlotModifiedBy(requester)}.
    */
   public boolean isSlotModifiedBy(Object requester) {
      return this.active && this.requester == requester;
   }

   /**
    * LB SilentHotbar's {@code GameTickEvent} handler: counts ticks since the last update and
    * releases the slot when {@code ticksUntilReset} elapsed.
    */
   public void tick() {
      if (!this.active) {
         return;
      }

      if (this.ticksSinceLastUpdate >= this.ticksUntilReset) {
         HotbarSlotLease.getInstance().release(this.requester);
         clear();
         return;
      }

      this.ticksSinceLastUpdate++;
   }

   /**
    * Full reset (world change — LB {@code worldChangeHandler} clears the state).
    */
   public void reset() {
      if (this.active) {
         HotbarSlotLease.getInstance().release(this.requester);
      }

      clear();
   }

   private void clear() {
      this.requester = null;
      this.ticksUntilReset = 0;
      this.ticksSinceLastUpdate = 0;
      this.active = false;
   }
}
