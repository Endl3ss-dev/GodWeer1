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
// Ported from LiquidBounce ScaffoldStrafeFeature.kt (84 lines), Kotlin -> Java 1:1.
// - Top-level ToggleableValueGroup (parent = ModuleScaffold): gate as in G1 header.
// - LB `tickHandler` -> PlayerTickEvent listeners (plan section 3); declaration order
//   preserved (moveTickHandler first, both default priority).
// - Group lifecycle: LB ToggleableValueGroup.onEnabled/onDisabled fire on `running`
//   edges. glear has no per-group lifecycle hook, so checkRunningState() edge-detects
//   `running` at the top of the tick handler (covers group/technique toggles) and is
//   idempotent via wasRunning [!]. On module disable the I2 lifecycle must call
//   checkRunningState() after the module flag flips, otherwise the Hypixel
//   onDisabled velocity cut is missed [!] (forward integration, plan item I2).
// - LB `player.moving` -> ScaffoldMovementMath.moving (A4); `withStrafe(speed=...)` ->
//   A4 overload withStrafe(player, velocity, speed); `MobEffects.SPEED` + `tickCount`
//   are the same in 26.2 (glear precedents).
package sg.ec.movement.scaffold.feature;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import sg.ec.BooleanSetting;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;

import static sg.ec.MinecraftAccess.MC;

/**
 * Strafe feature: reprojects the horizontal velocity along the input direction with
 * a fixed (optionally Hypixel-jittered) speed each tick.
 */
public final class ScaffoldStrafeFeature {

   public static final ScaffoldStrafeFeature INSTANCE = new ScaffoldStrafeFeature();

   public static final BooleanSetting ENABLED = new BooleanSetting("Strafe", false);

   private static final SliderSetting SPEED = new SliderSetting("Speed", 0.247F, 0.0F, 5.0F);

   private static final BooleanSetting HYPIXEL = new BooleanSetting("Hypixel", false);

   private static final BooleanSetting ONLY_ON_GROUND = new BooleanSetting("OnlyOnGround", false);

   private static int moveTicks = 0;

   private static boolean wasRunning = false;

   /**
    * LB {@code moveTickHandler = tickHandler { ... }} (default priority); registered
    * from the I2 lifecycle [!].
    */
   private final EventListener<PlayerTickEvent> moveTickHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerTickEvent event) {
         checkRunningState();

         if (!isEnabled()) {
            return;
         }

         if (ScaffoldMovementMath.moving(MC.player)) {
            moveTicks++;
            return;
         }

         moveTicks = 0;
      }
   };

   /**
    * LB {@code strafeHandler = tickHandler { ... }} (default priority); registered
    * from the I2 lifecycle [!].
    */
   private final EventListener<PlayerTickEvent> strafeHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerTickEvent event) {
         if (!isEnabled()) {
            return;
         }

         if (ONLY_ON_GROUND.getValue() && !MC.player.onGround()) {
            return;
         }

         if (HYPIXEL.getValue()) {
            double speed = 0.207;

            final MobEffectInstance speedEffect = MC.player.getEffect(MobEffects.SPEED);
            final int amplifier = speedEffect == null ? -1 : speedEffect.getAmplifier();
            if (amplifier >= 0) {
               speed = 0.295;
            }

            if (MC.player.tickCount % 20 == 0 || moveTicks <= 7) {
               speed = 0.09800000190734863;
            }

            MC.player.setDeltaMovement(
               ScaffoldMovementMath.withStrafe(MC.player, MC.player.getDeltaMovement(), speed));
         } else {
            MC.player.setDeltaMovement(
               ScaffoldMovementMath.withStrafe(MC.player, MC.player.getDeltaMovement(), SPEED.getValue()));
         }
      }
   };

   private ScaffoldStrafeFeature() {
   }

   /**
    * LB {@code override fun onEnabled() = moveTicks = 0} / {@code onDisabled()} Hypixel
    * velocity cut; edge-triggered on the group's `running` (see file header).
    */
   public static void checkRunningState() {
      final boolean running = isEnabled();

      if (running == wasRunning) {
         return;
      }

      wasRunning = running;

      if (running) {
         moveTicks = 0;
         return;
      }

      if (HYPIXEL.getValue()) {
         MC.player.setDeltaMovement(MC.player.getDeltaMovement().multiply(0.5, 1.0, 0.5));
      }
   }

   /**
    * Settings of this feature; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED, SPEED, HYPIXEL, ONLY_ON_GROUND};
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
