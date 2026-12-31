package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.function.BooleanSupplier;

public class WorldTimeSetting extends ModeSetting {
   private long cycleTimeTicks = -1L;
   private static final long INITIAL_CYCLE_TIME = -1L;
   private static final String VANILLA_MODE = new String("Обычное");
   private static final String MORNING_LABEL = new String("Утро");
   private static final String DAY_LABEL = new String("День");
   private static final String EVENING_LABEL = new String("Вечер");
   private static final String SUNSET_LABEL = new String("Закат");
   private static final String NIGHT_LABEL = new String("Ночь");
   private static final String CYCLE_LABEL = new String("Цикл");
   private static final long MORNING_TICKS = 23200L;
   private static final long DAY_TICKS = 6000L;
   private static final long EVENING_TICKS = 10500L;
   private static final long SUNSET_TICKS = 12650L;
   private static final long NIGHT_TICKS = 21000L;
   private static final long CYCLE_DAY_TICKS = 24000L;
   private static final long DEFAULT_DAY_TICKS = 24000L;
   private static final String CYCLE_MODE = new String("Цикл");
   private static final long DISABLED_CYCLE_TIME = -1L;
   private static final long INITIALIZE_DAY_TICKS = 24000L;
   private static final long CYCLE_TICK_STEP = 20L;
   private static final long TICK_DAY_TICKS = 24000L;
   private static final long RESET_CYCLE_TIME = -1L;
   private static final float DAY_FRACTION_TICKS = 24000.0F;
   private static final String VANILLA_DISPLAY_KEY = new String("Обычное");
   private static final String MORNING_DISPLAY_KEY = new String("Утро");
   private static final String AUTO_DISPLAY = new String("Авто");
   private static final String DAWN_DISPLAY = new String("Рассвет");
   private static final float INITIAL_NEAREST_DISTANCE = Float.MAX_VALUE;
   private static final String NEAREST_MORNING_KEY = new String("Утро");
   private static final String NEAREST_DAY_KEY = new String("День");
   private static final String NEAREST_EVENING_KEY = new String("Вечер");
   private static final String NEAREST_SUNSET_KEY = new String("Закат");
   private static final String NEAREST_NIGHT_KEY = new String("Ночь");
   private static final long NEAREST_MORNING_TICKS = 23200L;
   private static final long NEAREST_DAY_TICKS = 6000L;
   private static final long NEAREST_EVENING_TICKS = 10500L;
   private static final long NEAREST_SUNSET_TICKS = 12650L;
   private static final long NEAREST_NIGHT_TICKS = 21000L;
   private static final long NOT_A_FIXED_TIME = -1L;
   private static final float NEAREST_FRACTION_DAY_TICKS = 24000.0F;

   public long getWorldTime(long worldTime) {
      String var3 = this.getSelectedOption().getName();

      return switch (var3) {
         case "Утро" -> 23200L;
         case "День" -> 6000L;
         case "Вечер" -> 10500L;
         case "Закат" -> 12650L;
         case "Ночь" -> 21000L;
         case "Цикл" -> this.cycleTimeTicks >= 0L ? this.cycleTimeTicks : Math.floorMod(worldTime, 24000L);
         default -> Math.floorMod(worldTime, 24000L);
      };
   }

   public WorldTimeSetting visibleWhen(BooleanSupplier var1) {
      this.setVisibility(var1);
      return this;
   }

   public boolean isVanilla() {
      return this.is(VANILLA_MODE);
   }

   public void resetCycle() {
      this.cycleTimeTicks = -1L;
   }

   public void tickCycle(long worldTime) {
      if (!this.is(CYCLE_MODE)) {
         this.cycleTimeTicks = -1L;
      } else if (this.cycleTimeTicks < 0L) {
         this.cycleTimeTicks = Math.floorMod(worldTime, 24000L);
      } else {
         this.cycleTimeTicks = (this.cycleTimeTicks + 20L) % 24000L;
      }
   }

   public WorldTimeSetting(String name, SettingOption... options) {
      super(name, options);
   }

   public void cycleSelection(int delta) {
      List options = this.getValue();
      if (!options.isEmpty()) {
         int index = Math.max(0, options.indexOf(this.getSelectedOption()));
         this.select((SettingOption)options.get(Math.floorMod(index + delta, options.size())));
      }
   }

   public float getDayFraction(long worldTime) {
      return (float)this.getWorldTime(worldTime) / 24000.0F;
   }

   public String getDisplayName() {
      String var1 = this.getSelectedOption().getName();

      return switch (var1) {
         case "Обычное" -> AUTO_DISPLAY;
         case "Утро" -> DAWN_DISPLAY;
         default -> this.getSelectedOption().getName();
      };
   }

   public void selectNearestTime(float fraction) {
      float wrapped = fraction - (float)Math.floor((double)fraction);
      SettingOption nearest = null;
      float nearestDistance = Float.MAX_VALUE;

      for (SettingOption option : this.getValue()) {
         String optionName = option.getName();

         long ticks = switch (optionName) {
            case "Утро" -> 23200L;
            case "День" -> 6000L;
            case "Вечер" -> 10500L;
            case "Закат" -> 12650L;
            case "Ночь" -> 21000L;
            default -> -1L;
         };
         if (ticks >= 0L) {
            float optionFraction = (float)ticks / 24000.0F;
            float distance = Math.abs(optionFraction - wrapped);
            distance = Math.min(distance, 1.0F - distance);
            if (distance < nearestDistance) {
               nearestDistance = distance;
               nearest = option;
            }
         }
      }

      if (nearest != null) {
         this.select(nearest);
      }
   }
}
