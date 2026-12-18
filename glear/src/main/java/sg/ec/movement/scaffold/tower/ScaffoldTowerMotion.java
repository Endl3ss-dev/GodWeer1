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
// Ported from LiquidBounce ScaffoldTowerMotion.kt (71 lines), Kotlin -> Java 1:1.
// - LB `tickHandler` -> PlayerTickEvent (plan section 3), default priorities.
// - LB `ModuleScaffold.blockCount` -> forward-ref public static field (plan item I5) [!];
//   `isBlockBelow` -> ScaffoldMovementMath.isBlockBelow (stateless port, tower H-files) [!].
// - LB `truncate(y)` -> (double) (long) y (toward-zero, identical for world heights).
// - LB `awardStat(Stats.JUMP)` verified in 26.2 (Player.awardStat usages; Stats.JUMP
//   exists, Stats.java:44) — plan section 4 [verified].
// - Suffix "Y/v" is not applicable here; glear SliderSetting has no suffixes anyway [!].
package sg.ec.movement.scaffold.tower;

import net.minecraft.stats.Stats;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.PlayerJumpEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;

import static sg.ec.MinecraftAccess.MC;

/**
 * Tower mode "Motion": jumps up with a fixed motion once the player rose above the
 * jump-off position by {@code TriggerHeight}, clamping the position to whole blocks.
 */
public final class ScaffoldTowerMotion extends ScaffoldTower {

   public static final ScaffoldTowerMotion INSTANCE = new ScaffoldTowerMotion();

   private static final SliderSetting MOTION =
      new SliderSetting("Motion", 0.42F, 0.0F, 1.0F);

   private static final SliderSetting TRIGGER_HEIGHT =
      new SliderSetting("TriggerHeight", 0.78F, 0.76F, 1.0F);

   private static final SliderSetting SLOW = new SliderSetting("Slow", 1.0F, 0.0F, 3.0F);

   /**
    * The position where the player jumped off.
    */
   private static double jumpOffPosition = Double.NaN;

   /**
    * LB handler on PlayerJumpEvent (default priority); registered from the I2 lifecycle [!].
    */
   private final EventListener<PlayerJumpEvent> jumpHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerJumpEvent event) {
         if (!isTowerSelected("Motion")) {
            return;
         }

         jumpOffPosition = MC.player.getY();
      }
   };

   /**
    * LB handler on GameTickEvent (default priority); registered from the I2 lifecycle [!].
    */
   private final EventListener<PlayerTickEvent> tickHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerTickEvent event) {
         if (!isTowerSelected("Motion")) {
            return;
         }

         if (!MC.options.keyJump.isDown() || ScaffoldModule.blockCount <= 0
            || !ScaffoldMovementMath.isBlockBelow()) {
            jumpOffPosition = Double.NaN;
            return;
         }

         if (Double.isNaN(jumpOffPosition)) {
            return;
         }

         if (MC.player.getY() > jumpOffPosition + TRIGGER_HEIGHT.getValue()) {
            MC.player.setPos(MC.player.getX(), (double) (long) MC.player.getY(), MC.player.getZ());

            final var delta = MC.player.getDeltaMovement();
            MC.player.setDeltaMovement(delta.x, MOTION.getValue(), delta.z);
            MC.player.setDeltaMovement(
               MC.player.getDeltaMovement().multiply(SLOW.getValue(), 1.0, SLOW.getValue()));
            MC.player.awardStat(Stats.JUMP);

            jumpOffPosition = MC.player.getY();
         }
      }
   };

   private ScaffoldTowerMotion() {
      super("Motion");
   }

   /**
    * Settings of this mode; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{MOTION, TRIGGER_HEIGHT, SLOW};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }
}
