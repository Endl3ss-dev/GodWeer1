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
// Ported from LiquidBounce ScaffoldDownFeature.kt (52 lines), Kotlin -> Java 1:1.
// LB ToggleableValueGroup handlers are gated by `running` (= module enabled + parent
// technique selected + group enabled, ToggleableValueGroup.kt); glear reproduces that
// with the isEnabled() guard at the top of each listener and module-level
// register/unregister from I2 [!]. OBJECTION_AGAINST_EVERYTHING (−100) maps to glear
// priority 10 (plan section 3) [!].
package sg.ec.movement.scaffold.technique.normal;

import sg.ec.BooleanSetting;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.MovementInputEvent;
import sg.ec.PlayerSafeWalkEvent;
import sg.ec.Setting;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;
import sg.ec.movement.scaffold.technique.ScaffoldNormalTechnique;

import static sg.ec.MinecraftAccess.MC;

/**
 * Down feature: scaffold downwards while holding shift, dropping off ledges when safe.
 */
public final class ScaffoldDownFeature {

   public static final ScaffoldDownFeature INSTANCE = new ScaffoldDownFeature();

   public static final BooleanSetting ENABLED = new BooleanSetting("Down", false);

   /**
    * Priority 10 = LB {@code OBJECTION_AGAINST_EVERYTHING} (−100), plan section 3.
    * Registered from the I2 lifecycle [!].
    */
   private final EventListener<MovementInputEvent> handleMoveInput = new EventListener<>() {

      @Override
      public int getPriority() {
         return 10;
      }

      @Override
      public void onEvent(MovementInputEvent event) {
         if (!isEnabled()) {
            return;
         }

         if (shouldFallOffBlock()) {
            event.setSneaking(false);
         }
      }
   };

   private final EventListener<PlayerSafeWalkEvent> handleSafeWalk = new EventListener<>() {

      @Override
      public int getPriority() {
         return 10;
      }

      @Override
      public void onEvent(PlayerSafeWalkEvent event) {
         if (!isEnabled()) {
            return;
         }

         if (shouldFallOffBlock()) {
            event.setSafeWalk(false);
         }
      }
   };

   private ScaffoldDownFeature() {
   }

   /**
    * Settings of this feature; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   public static boolean shouldGoDown() {
      return ENABLED.getValue() && MC.options.keyShift.isDown();
   }

   /**
    * When we are using the down scaffold, we want to jump down on the next block in some
    * situations.
    */
   public static boolean shouldFallOffBlock() {
      return shouldGoDown()
         && ScaffoldMovementMath.canStandOn(MC.player.blockPosition().offset(0, -2, 0));
   }

   /**
    * LB gates these handlers through {@code ToggleableValueGroup.running}: module enabled
    * (glear: I2 registration) + parent technique selected + group enabled.
    */
   private static boolean isEnabled() {
      return ENABLED.getValue()
         && ScaffoldModule.isTechniqueSelected(ScaffoldNormalTechnique.INSTANCE);
   }
}
