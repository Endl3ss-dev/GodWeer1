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
// Ported from LiquidBounce ScaffoldSpeedLimiterFeature.kt (40 lines), Kotlin -> Java 1:1.
// - Top-level ToggleableValueGroup (parent = ModuleScaffold): gate as in G1 header.
// - LB handler priority SAFETY_FEATURE (−50) -> glear 30 (plan section 3).
// - LB `it.directionalInput = DirectionalInput.NONE`: glear's KeyboardInputMixin builds
//   `keyPresses` from the pressed flags and `moveVector` from the impulses
//   (KeyboardInputMixin:76-91), so NONE zeroes both representations [!].
// - LB `player.horizontalSpeed` -> ScaffoldMovementMath.horizontalSpeed (A4).
package sg.ec.movement.scaffold.feature;

import sg.ec.BooleanSetting;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.MovementInputEvent;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;

import static sg.ec.MinecraftAccess.MC;

/**
 * SpeedLimiter feature: stops all directional input while the horizontal speed
 * exceeds the configured limit.
 */
public final class ScaffoldSpeedLimiterFeature {

   public static final ScaffoldSpeedLimiterFeature INSTANCE = new ScaffoldSpeedLimiterFeature();

   public static final BooleanSetting ENABLED = new BooleanSetting("SpeedLimiter", false);

   private static final SliderSetting SPEED_LIMIT =
      new SliderSetting("SpeedLimit", 0.11F, 0.01F, 0.4F);

   /**
    * LB handler on MovementInputEvent at {@code SAFETY_FEATURE}; registered from the
    * I2 lifecycle [!].
    */
   private final EventListener<MovementInputEvent> moveEvent = new EventListener<>() {

      @Override
      public int getPriority() {
         return 30;
      }

      @Override
      public void onEvent(MovementInputEvent event) {
         if (!isEnabled()) {
            return;
         }

         if (ScaffoldMovementMath.horizontalSpeed(MC.player) > SPEED_LIMIT.getValue()) {
            event.setForwardPressed(false);
            event.setBackwardPressed(false);
            event.setLeftPressed(false);
            event.setRightPressed(false);
            event.setForwardImpulse(0.0F);
            event.setLeftImpulse(0.0F);
         }
      }
   };

   private ScaffoldSpeedLimiterFeature() {
   }

   /**
    * Settings of this feature; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED, SPEED_LIMIT};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   /**
    * LB {@code ToggleableValueGroup.running} for a top-level group (see G1 header).
    */
   private static boolean isEnabled() {
      return ENABLED.getValue()
         && ScaffoldModule.INSTANCE.isEnabled();
   }
}
