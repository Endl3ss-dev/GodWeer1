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
// Ported from LiquidBounce ScaffoldAutoBlockFeature.kt (28 lines), Kotlin -> Java 1:1.
// Settings-only ToggleableValueGroup (default enabled = true), no handlers.
// Deviation: glear SliderSetting has no suffix — LB's "ticks" on SlotResetDelay
// is dropped [!]. Consumers read the statics (forward-ref from I5).
package sg.ec.movement.scaffold.feature;

import sg.ec.BooleanSetting;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.SliderValueType;

/**
 * AutoBlock feature: automatically switches to a block and holds it while
 * scaffold is active.
 */
public final class ScaffoldAutoBlockFeature {

   public static final BooleanSetting ENABLED = new BooleanSetting("AutoBlock", true);

   public static final BooleanSetting ALWAYS_HOLD_BLOCK = new BooleanSetting("Always", false);

   public static final SliderSetting SLOT_RESET_DELAY =
      new SliderSetting("SlotResetDelay", 5.0F, 0.0F, 40.0F)
         .withStep(1.0F)
         .withValueType(SliderValueType.INTEGER);

   public static final SliderSetting DO_NOT_USE_BELOW_COUNT =
      new SliderSetting("DoNotUseBelowCount", 1.0F, 0.0F, 64.0F)
         .withStep(1.0F)
         .withValueType(SliderValueType.INTEGER);

   private ScaffoldAutoBlockFeature() {
   }

   /**
    * Settings of this group; the scaffold module registers them (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED, ALWAYS_HOLD_BLOCK, SLOT_RESET_DELAY, DO_NOT_USE_BELOW_COUNT};
   }
}
