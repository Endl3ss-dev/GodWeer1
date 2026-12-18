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
// Ported from LiquidBounce ScaffoldAccelerationFeature.kt (39 lines), Kotlin -> Java 1:1.
// Top-level ToggleableValueGroup (parent = ModuleScaffold): LB gate is
// `running` = module enabled + group enabled (no technique condition, unlike the
// technique-scoped features of F6-F9); reproduced by isEnabled() below [!].
// LB GameTickEvent maps to glear PlayerTickEvent (plan A precedent).
// LB `Vec3.multiply(factorX, factorY=1, factorZ)` (MinecraftVectorExtensions.kt:181)
// maps to vanilla Vec3.multiply(double, double, double) (26.2 Vec3:164) with y = 1.
package sg.ec.movement.scaffold.feature;

import sg.ec.BooleanSetting;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.movement.scaffold.ScaffoldModule;

import static sg.ec.MinecraftAccess.MC;

/**
 * Acceleration feature: multiplies the horizontal delta movement every tick while
 * scaffold is active (speed boost).
 */
public final class ScaffoldAccelerationFeature {

   public static final ScaffoldAccelerationFeature INSTANCE = new ScaffoldAccelerationFeature();

   public static final BooleanSetting ENABLED = new BooleanSetting("Acceleration", false);

   private static final SliderSetting SPEED_MULTIPLIER =
      new SliderSetting("SpeedMultiplier", 0.6F, 0.1F, 3.0F);

   private static final BooleanSetting ONLY_ON_GROUND = new BooleanSetting("OnlyOnGround", false);

   /**
    * LB handler on GameTickEvent (default priority); registered from the I2 lifecycle [!].
    */
   private final EventListener<PlayerTickEvent> handleTick = new EventListener<>() {

      @Override
      public void onEvent(PlayerTickEvent event) {
         if (!isEnabled()) {
            return;
         }

         if (ONLY_ON_GROUND.getValue() && !MC.player.onGround()) {
            return;
         }

         final double factor = SPEED_MULTIPLIER.getValue();
         final var delta = MC.player.getDeltaMovement();
         MC.player.setDeltaMovement(delta.multiply(factor, 1.0, factor));
      }
   };

   private ScaffoldAccelerationFeature() {
   }

   /**
    * Settings of this feature; registered by the scaffold module (plan item I2).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED, SPEED_MULTIPLIER, ONLY_ON_GROUND};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   /**
    * LB {@code ToggleableValueGroup.running} for a top-level group: module enabled
    * (I2 forward-ref) + this group enabled — no technique check (see file header).
    */
   private static boolean isEnabled() {
      return ENABLED.getValue()
         && ScaffoldModule.INSTANCE.isEnabled();
   }
}
