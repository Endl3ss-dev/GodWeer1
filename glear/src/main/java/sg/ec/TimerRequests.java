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
// Adapted from LiquidBounce utils/client/Timer.kt + utils/client/RequestHandler.kt
// (net.ccbluex.liquidbounce.utils.client), ported Kotlin -> Java 1:1 on top of the
// existing glear TickRateScale adapter.
package sg.ec;

/**
 * Prioritized timer-speed requests, ported 1:1 from LiquidBounce {@code Timer}/{@code RequestHandler}.
 *
 * <p>LB semantics: each provider (module) may have one active request; a new request from the same
 * provider replaces the old one; the request expires after {@code resetAfterTicks + 1} game ticks;
 * the highest-priority active request wins; requests of disabled modules are dropped.
 * Applied through {@link TickRateScale#override(float, long)} refreshed every tick — the same
 * idiom the previous glear Scaffold used ({@code TickRateScale.override(speed, 60)}).</p>
 *
 * <p>LB {@code Priority} values (higher = higher priority): NOT_IMPORTANT(-20), NORMAL(0),
 * IMPORTANT_FOR_USAGE_1(20), IMPORTANT_FOR_USAGE_2(30), IMPORTANT_FOR_USAGE_3(35),
 * IMPORTANT_FOR_PLAYER_LIFE(40), IMPORTANT_FOR_USER_SAFETY(60).</p>
 */
public final class TimerRequests {

   /** LB {@code Priority.IMPORTANT_FOR_USAGE_1} — Scaffold timer, Karhu tower. */
   public static final int IMPORTANT_FOR_USAGE_1 = 20;
   /** LB {@code Priority.IMPORTANT_FOR_USAGE_2} — KillAura etc. */
   public static final int IMPORTANT_FOR_USAGE_2 = 30;
   /** LB {@code Priority.IMPORTANT_FOR_USAGE_3}. */
   public static final int IMPORTANT_FOR_USAGE_3 = 35;
   /** LB {@code Priority.IMPORTANT_FOR_PLAYER_LIFE} — Scaffold rotations. */
   public static final int IMPORTANT_FOR_PLAYER_LIFE = 40;
   /** LB {@code Priority.IMPORTANT_FOR_USER_SAFETY}. */
   public static final int IMPORTANT_FOR_USER_SAFETY = 60;

   private static final int MAX_REQUESTS = 8;
   private static final float NO_SPEED = 1.0F;
   /** Re-apply window in wall-clock ms (old glear Scaffold used 60). */
   private static final long REFRESH_MILLIS = 60L;

   private static final float[] speeds = new float[MAX_REQUESTS];
   private static final int[] priorities = new int[MAX_REQUESTS];
   private static final int[] expiresIn = new int[MAX_REQUESTS];
   private static final Object[] providers = new Object[MAX_REQUESTS];
   private static final boolean[] used = new boolean[MAX_REQUESTS];

   private static int currentTick;
   private static float activeSpeed = NO_SPEED;
   private static boolean active;

   private TimerRequests() {
   }

   /**
    * LB {@code Timer.requestTimerSpeed(timerSpeed, priority, provider, resetAfterTicks = 1)}:
    * requests a timer speed change. A higher-priority active request wins.
    */
   public static void request(float timerSpeed, int priority, Object provider, int resetAfterTicks) {
      if (provider == null) {
         return;
      }

      int slot = findSlot(provider);
      if (slot < 0) {
         slot = findFreeSlot();
         if (slot < 0) {
            // Table full: drop the lowest-priority expired-or-weakest entry (LB queue never fills
            // in practice; with MAX_REQUESTS=8 this is a safety valve, not a behavior change).
            slot = findWeakestSlot();
            if (slot < 0) {
               return;
            }
         }
      }

      speeds[slot] = timerSpeed;
      priorities[slot] = priority;
      expiresIn[slot] = currentTick + resetAfterTicks + 1;
      providers[slot] = provider;
      used[slot] = true;

      refreshActive();
   }

   /**
    * LB {@code Timer.tickHandler} ({@code GameTickEvent} at FIRST_PRIORITY): advances the tick
    * counter, expires outdated requests and requests of disabled modules, and re-applies the
    * winning speed.
    */
   public static void tick() {
      currentTick++;

      boolean changed = false;
      for (int i = 0; i < MAX_REQUESTS; i++) {
         if (!used[i]) {
            continue;
         }

         if (expiresIn[i] <= currentTick || !isProviderRunning(providers[i])) {
            used[i] = false;
            providers[i] = null;
            changed = true;
         }
      }

      if (changed || active) {
         refreshActive();
      }
   }

   /**
    * LB {@code Timer.timerSpeed}: the currently winning requested speed (1.0 when none).
    */
   public static float getTimerSpeed() {
      return active ? activeSpeed : NO_SPEED;
   }

   /**
    * Clears every request (module disable / world change helper).
    */
   public static void clear() {
      for (int i = 0; i < MAX_REQUESTS; i++) {
         used[i] = false;
         providers[i] = null;
      }

      active = false;
      activeSpeed = NO_SPEED;
   }

   private static void refreshActive() {
      float bestSpeed = NO_SPEED;
      int bestPriority = Integer.MIN_VALUE;
      boolean found = false;

      for (int i = 0; i < MAX_REQUESTS; i++) {
         if (used[i] && priorities[i] > bestPriority) {
            bestPriority = priorities[i];
            bestSpeed = speeds[i];
            found = true;
         }
      }

      active = found;
      activeSpeed = found ? bestSpeed : NO_SPEED;

      if (found && activeSpeed != NO_SPEED) {
         // Re-applied every tick by tick(); falls back to baseScale when requests stop.
         TickRateScale.override(activeSpeed, REFRESH_MILLIS);
      }
   }

   private static int findSlot(Object provider) {
      for (int i = 0; i < MAX_REQUESTS; i++) {
         if (used[i] && providers[i] == provider) {
            return i;
         }
      }

      return -1;
   }

   private static int findFreeSlot() {
      for (int i = 0; i < MAX_REQUESTS; i++) {
         if (!used[i]) {
            return i;
         }
      }

      return -1;
   }

   private static int findWeakestSlot() {
      int weakest = -1;
      int weakestPriority = Integer.MAX_VALUE;

      for (int i = 0; i < MAX_REQUESTS; i++) {
         if (used[i] && priorities[i] < weakestPriority) {
            weakestPriority = priorities[i];
            weakest = i;
         }
      }

      return weakest;
   }

   /**
    * LB {@code Request.top.provider.running}: a module provider counts as running while enabled.
    */
   private static boolean isProviderRunning(Object provider) {
      if (provider instanceof Module module) {
         return module.isEnabled();
      }

      return true;
   }
}
