// LiquidBounce Clicker, RollingClickArray and pattern/patterns, adapted for the use key.
// Copyright (c) 2015-2026 CCBlueX, GPL-3.0-or-later.
package sg.ec.movement;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import sg.ec.BooleanSetting;
import sg.ec.ModeSetting;
import sg.ec.MinMaxSetting;
import sg.ec.SliderSetting;

public final class ScaffoldClicker {
   private static final int PERIOD = 20;
   private final int[] slots = new int[PERIOD * 2];
   private final SliderSetting low = new SliderSetting("CPS Min", 5, 1, 100).withStep(1);
   private final SliderSetting high = new SliderSetting("CPS Max", 8, 1, 100).withStep(1).minimumFrom(low);
   private final ModeSetting technique = ScaffoldSettings.choice("Clicker Technique", "Stabilized", "Efficient", "Spamming",
      "DoubleClick", "Drag", "Butterfly", "NormalDistribution");
   private String pattern;
   private int cursor, min, max;
   private long last;

   // glear seam: parameter widened from ScaffoldModule to Module so the LB Scaffold port
   // (sg.ec.movement.scaffold.ScaffoldModule) can register it too; parent is only used
   // for addSettings. Plan §5.8.
   public void register(sg.ec.Module parent, BooleanSetting enabled) {
      parent.addSettings(new MinMaxSetting("CPS", low, high).visibleWhen(enabled::getValue), technique.visibleWhen(enabled::getValue));
   }

   public void reset() {
      pattern = null;
      last = 0;
   }

   public void tick() {
      String selected = technique.getSelectedOption().getName();
      if (!selected.equals(pattern) || min != low.getValue() || max != high.getValue()) {
         pattern = selected;
         min = low.getValue().intValue();
         max = high.getValue().intValue();
         cursor = 0;
         fill(0);
         fill(PERIOD);
      }
      cursor = (cursor + 1) % slots.length;
      if (cursor % PERIOD == 0) fill((cursor + PERIOD) % slots.length);
   }

   public int attempts() {
      return last == 0 || System.nanoTime()-last >= 1000000000L ? 1 : slots[cursor];
   }

   public void clicked() { last = System.nanoTime(); }

   private void fill(int start) {
      Arrays.fill(slots, start, start+PERIOD, 0);
      var rng = ThreadLocalRandom.current();
      int clicks = ScaffoldSettings.sample(low, high);
      switch (pattern) {
         case "Efficient" -> {
            if (clicks < 10) stabilized(start, ScaffoldSettings.sample(low, high));
            else for (int i=0; i<clicks; i++) slots[start+(i*2)%PERIOD]++;
         }
         case "DoubleClick", "Spamming" -> {
            int amount = pattern.equals("DoubleClick") ? 2 : 1;
            for (int i=0; i<clicks; i++) slots[start+rng.nextInt(PERIOD)] += amount;
         }
         case "Drag" -> {
            int travel = rng.nextInt(17,19);
            for (int i=0; i<clicks; i++) slots[start+i%travel]++;
         }
         case "Butterfly" -> {
            int empty = PERIOD;
            while (clicks > 0) {
               if (empty == 0) {
                  slots[start+rng.nextInt(PERIOD)]++;
                  clicks--;
                  continue;
               }
               int index = rng.nextInt(empty--);
               for (int j=start; j<start+PERIOD; j++) {
                  if (slots[j] == 0 && index-- == 0) {
                     slots[j] = rng.nextInt(1,3);
                     clicks -= slots[j];
                     break;
                  }
               }
            }
         }
         case "NormalDistribution" -> {
            double tick = 0;
            while (tick < PERIOD) {
               boolean slow = rng.nextDouble() >= 10.0/110;
               double ms = slow ? 179.5242718446602 + rng.nextGaussian()*20.416937885616676
                  : 87.88 + rng.nextGaussian()*13.420088130563776;
               tick += Math.max(1,ms)/50;
               if (tick < PERIOD) slots[start+(int)tick]++;
            }
         }
         default -> stabilized(start, clicks);
      }
   }

   private void stabilized(int start, int clicks) {
      int step = Math.max(1, PERIOD/clicks), remainder = PERIOD%clicks;
      for (int i=0, index=0; i<clicks; i++) {
         slots[start+index%PERIOD]++;
         index += step + (i<remainder ? 1 : 0);
      }
   }
}
