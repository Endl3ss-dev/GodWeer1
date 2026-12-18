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
// Adapted from LiquidBounce utils/clicking/Clicker.kt + RollingClickArray.kt and
// utils/clicking/pattern/patterns/* (net.ccbluex.liquidbounce.utils.clicking),
// ported Kotlin -> Java 1:1 for the SimulatePlacementAttempts subset
// (isClickTick, click{}, maxCps = 100) on the glear ScaffoldClicker settings idiom.
package sg.ec.movement.scaffold;

import java.util.Arrays;
import java.util.Random;
import java.util.function.BooleanSupplier;
import sg.ec.BooleanSetting;
import sg.ec.MinMaxSetting;
import sg.ec.ModeSetting;
import sg.ec.Module;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;

/**
 * Attack/click scheduler for Scaffold's {@code SimulatePlacementAttempts} (LB {@code Clicker}).
 *
 * <p>LB simulates Minecraft's "count every click until handled" behaviour by pre-calculating
 * how many clicks land in each tick of a cycle ({@code RollingClickArray}: a circular buffer of
 * {@code cycleLength * iterations} slots, the far half is regenerated when the head crosses the
 * midpoint). Scaffold's clicker uses {@code keyUse}, so LB's {@code AttackCooldown} branch
 * ({@code mc.missTime}) and {@code ItemCooldown} do not apply ({@code itemCooldown = null}).
 * A forced click fires when no click happened for 1000 ms (LB {@code isEnforcedClick}).</p>
 *
 * <p>Settings are registered by the module through {@link #register} (glear idiom); CPS and
 * technique changes refill the array on the next {@link #tick()}, which the module must call
 * first in its {@code PlayerTickEvent} handler — same relative order as LB's
 * {@code GameTickEvent} handler at {@code FIRST_PRIORITY} before the module's own handler.</p>
 */
public final class ScaffoldClicker {

   /** LB {@code Clicker.DEFAULT_CYCLE_LENGTH}. */
   private static final int CYCLE_LENGTH = 20;
   /** LB {@code RollingClickArray(..., iterations)}. */
   private static final int ITERATIONS = 2;
   /** LB {@code Clicker.RNG} (companion, shared by the patterns). */
   private static final Random RNG = new Random();
   /** LB companion {@code lastClickTime} — shared forced-click gate, milliseconds. */
   private static long lastClickTime;

   // RollingClickArray (LB): circular buffer, head-relative access.
   private final int[] array = new int[CYCLE_LENGTH * ITERATIONS];
   private int head;

   // Options (glear idiom; LB semantics: CPS 1..100, default 5..8; 7 techniques).
   private final SliderSetting low = new SliderSetting("CPS Min", 5, 1, 100).withStep(1);
   private final SliderSetting high = new SliderSetting("CPS Max", 8, 1, 100).withStep(1).minimumFrom(low);
   private final ModeSetting technique = new ModeSetting("Clicker Technique",
      new SettingOption("Stabilized"), new SettingOption("Efficient"), new SettingOption("Spamming"),
      new SettingOption("DoubleClick"), new SettingOption("Drag"), new SettingOption("Butterfly"),
      new SettingOption("NormalDistribution"));
   private final MinMaxSetting cps = new MinMaxSetting("CPS", low, high);

   // Fill state: refills when the selected technique or CPS bounds change (LB onChanged).
   private String filledPattern;
   private int filledMin = -1;
   private int filledMax = -1;

   /** LB {@code ticksSinceLastClick}. */
   private int ticksSinceLastClick;

   /**
    * Registers CPS + technique settings, visible only while {@code enabled} holds
    * (LB {@code SimulatePlacementAttempts} toggleable group).
    */
   public void register(Module parent, BooleanSetting enabled) {
      parent.addSettings(cps.visibleWhen(enabled::getValue), technique.visibleWhen(enabled::getValue));
   }

   /**
    * LB Clicker's {@code GameTickEvent} handler at {@code FIRST_PRIORITY}: counts ticks since
    * the last click, invalidates this tick's click amount and advances the rolling array,
    * regenerating the far half at the midpoint. Settings changes refill both halves first.
    */
   public void tick() {
      String selected = technique.getSelectedOption().getName();
      int min = low.getValue().intValue();
      int max = high.getValue().intValue();
      if (!selected.equals(filledPattern) || min != filledMin || max != filledMax) {
         fill();
      }

      ticksSinceLastClick++;

      if (advance()) {
         int[] cycleArray = new int[CYCLE_LENGTH];
         fillCycle(cycleArray);
         push(cycleArray);
      }
   }

   /**
    * LB {@code isClickTick}: whether a click attempt can be executed right now.
    */
   public boolean isClickTick() {
      return willClickAt(0);
   }

   /**
    * LB {@code willClickAt(tick)}.
    */
   public boolean willClickAt(int tick) {
      return getClickAmount(tick) > 0;
   }

   /**
    * LB {@code ticksUntilClick}: ticks until the next planned click (LB checks the first
    * {@code iterations} slots only — kept 1:1).
    */
   public int ticksUntilClick() {
      for (int i = 0; i < ITERATIONS; i++) {
         if (willClickAt(i)) {
            return i;
         }
      }

      return ITERATIONS;
   }

   /**
    * LB {@code getClickAmount(tick)}: forced click (1) when the 1000 ms gate passed,
    * otherwise the planned amount for that tick of the cycle.
    */
   public int getClickAmount(int tick) {
      if (isEnforcedClick(tick)) {
         return 1;
      }

      return array[(head + tick) % array.length];
   }

   /**
    * LB {@code getClickAmount()} (current tick).
    */
   public int getClickAmount() {
      return getClickAmount(0);
   }

   /**
    * LB {@code canExecuteClickNow()}: same gating as {@link #click} before invoking the block.
    */
   public boolean canExecuteClickNow() {
      if (getClickAmount() <= 0) {
         return false;
      }

      // passesAttackCooldown: AttackCooldown exists only for keyAttack; this clicker is
      // keyUse. itemCooldown is null for Scaffold.
      return true;
   }

   /**
    * LB {@code click(block)}: executes up to {@code getClickAmount()} attempts; only
    * successful {@code block} runs count as clicks and refresh the 1000 ms gate.
    *
    * <p>{@code block} should return true if the click was successful (placement happened).</p>
    */
   public void click(BooleanSupplier block) {
      int clicks = getClickAmount();

      int amount = 0;
      for (int i = 0; i < clicks; i++) {
         // passesAttackCooldown is always true here (keyUse — see canExecuteClickNow).
         if (block.getAsBoolean()) {
            amount++;
            lastClickTime = System.currentTimeMillis();
            ticksSinceLastClick = 0;
         }
      }
   }

   /**
    * LB companion {@code ticksSinceLastClick} getter (diagnostics/features).
    */
   public int getTicksSinceLastClick() {
      return ticksSinceLastClick;
   }

   /**
    * LB {@code isEnforcedClick(tick)}: a forced click is due when no click happened within
    * the last 1000 ms (minus {@code tick} preview ticks). LB's {@code hasCooldown} +
    * {@code itemCooldown} branch does not apply — Scaffold passes {@code itemCooldown = null}.
    */
   private boolean isEnforcedClick(int tick) {
      return System.currentTimeMillis() - lastClickTime + tick * 50L >= 1000L;
   }

   // RollingClickArray (LB) ------------------------------------------------

   /**
    * Advances the head and returns true when the halfway point is reached (far half
    * must be regenerated).
    */
   private boolean advance() {
      return advance(1);
   }

   private boolean advance(int amount) {
      head = (head + amount) % array.length;
      return head % CYCLE_LENGTH == 0;
   }

   /**
    * Clears the array (LB {@code RollingClickArray.clear()}).
    */
   private void clear() {
      Arrays.fill(array, 0);
      head = 0;
   }

   /**
    * Pushes a fresh cycle into the half opposite the head (LB {@code push}, head must be
    * 0 or CYCLE_LENGTH).
    */
   private void push(int[] cycleArray) {
      if (head == 0) {
         System.arraycopy(cycleArray, 0, array, CYCLE_LENGTH, CYCLE_LENGTH);
      } else if (head == CYCLE_LENGTH) {
         System.arraycopy(cycleArray, 0, array, 0, CYCLE_LENGTH);
      } else {
         throw new IllegalStateException("Head must be at 0 or cycle length");
      }
   }

   /**
    * LB {@code fill()} (CPS/technique changed): clear, then generate and push
    * {@code ITERATIONS} fresh cycles.
    */
   private void fill() {
      filledPattern = technique.getSelectedOption().getName();
      filledMin = low.getValue().intValue();
      filledMax = high.getValue().intValue();

      clear();

      for (int i = 0; i < ITERATIONS; i++) {
         int[] cycleArray = new int[CYCLE_LENGTH];
         fillCycle(cycleArray);
         push(cycleArray);
         advance(CYCLE_LENGTH);
      }
   }

   // Patterns (LB utils/clicking/pattern/patterns/*) -----------------------

   /**
    * Fills a zeroed cycle with this tick's planned clicks using the selected technique
    * (LB {@code ClickPattern.fill(clickArray, cps, this)}).
    */
   private void fillCycle(int[] clickArray) {
      int clicks = randomCps();
      String selected = technique.getSelectedOption().getName();

      switch (selected) {
         case "Efficient" -> {
            // Efficient will introduce wide gaps when the CPS is lower than half of the
            // cycle length, so we will use StabilizedPattern instead (LB re-rolls cps).
            if (clicks < 10) {
               stabilized(clickArray, randomCps());
            } else {
               for (int i = 0; i < clicks; i++) {
                  clickArray[i * 2 % clickArray.length]++;
               }
            }
         }
         case "DoubleClick", "Spamming" -> {
            int amount = selected.equals("DoubleClick") ? 2 : 1;
            for (int i = 0; i < clicks; i++) {
               clickArray[RNG.nextInt(clickArray.length)] += amount;
            }
         }
         case "Drag" -> {
            // Travel time: finger top -> bottom, then back without clicking.
            int travel = RNG.nextInt(17, 19);
            for (int i = 0; i < clicks; i++) {
               clickArray[i % travel]++;
            }
         }
         case "Butterfly" -> {
            int empty = clickArray.length;
            while (clicks > 0) {
               if (empty == 0) {
                  clickArray[RNG.nextInt(clickArray.length)]++;
                  clicks--;
                  continue;
               }

               int index = RNG.nextInt(empty--);
               for (int j = 0; j < clickArray.length; j++) {
                  if (clickArray[j] == 0 && index-- == 0) {
                     clickArray[j] = RNG.nextInt(1, 3);
                     clicks -= clickArray[j];
                     break;
                  }
               }
            }
         }
         case "NormalDistribution" -> {
            double tick = 0;
            while (tick < CYCLE_LENGTH) {
               boolean slow = RNG.nextDouble() >= 10.0 / 110;
               double ms = slow
                  ? 179.5242718446602 + RNG.nextGaussian() * 20.416937885616676
                  : 87.88 + RNG.nextGaussian() * 13.420088130563776;
               tick += Math.max(1, ms) / 50;
               if (tick < CYCLE_LENGTH) {
                  clickArray[(int) tick]++;
               }
            }
         }
         default -> stabilized(clickArray, clicks);
      }
   }

   /**
    * LB {@code StabilizedPattern}: spread the clicks evenly over the cycle.
    */
   private void stabilized(int[] clickArray, int clicks) {
      if (clicks <= 0) {
         return;
      }

      int interval = clickArray.length / clicks;
      int remainder = clickArray.length % clicks;

      int currentIndex = 0;
      for (int i = 0; i < clicks; i++) {
         clickArray[currentIndex % clickArray.length]++;
         currentIndex += Math.max(interval, 1);
         if (remainder > 0) {
            currentIndex++;
            remainder--;
         }
      }
   }

   /**
    * LB {@code cps.random()}: uniform integer in [CPS Min, CPS Max] (both clamped to 1..100).
    */
   private int randomCps() {
      int min = low.getValue().intValue();
      int max = Math.max(high.getValue().intValue(), min);
      return min + RNG.nextInt(max - min + 1);
   }
}
