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
// Ported from LiquidBounce ScaffoldTowerKarhu.kt (57 lines), Kotlin -> Java 1:1.
// - LB `sequenceHandler` + two chained `tickUntil { ... }` -> a three-phase state
//   machine advanced by a PlayerTickEvent listener (plan section 3;
//   READ_FINAL_STATE (−1000) -> glear priority 0) [!].
// - LB `Timer.requestTimerSpeed(speed, Priority.IMPORTANT_FOR_USAGE_1, ModuleScaffold)`
//   (resetAfterTicks default 1) -> TimerRequests.request(speed,
//   TimerRequests.IMPORTANT_FOR_USAGE_1, ScaffoldModule.INSTANCE, 1) (I1 forward-ref) [!].
// - LB `isBlockBelow` -> ScaffoldMovementMath.isBlockBelow (stateless port) [!].
// - Suffix "Y/v" lost (glear SliderSetting has no suffix) [!].
package sg.ec.movement.scaffold.tower;

import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.PlayerJumpEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.TimerRequests;
import sg.ec.BooleanSetting;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;

import static sg.ec.MinecraftAccess.MC;

/**
 * Tower mode "Karhu": requests a timer speed while airborne and optionally yanks the
 * player down when the motion decays, if there is a block below.
 */
public final class ScaffoldTowerKarhu extends ScaffoldTower {

   public static final ScaffoldTowerKarhu INSTANCE = new ScaffoldTowerKarhu();

   private static final SliderSetting TIMER_SPEED =
      new SliderSetting("Timer", 5.0F, 0.1F, 10.0F);

   private static final SliderSetting TRIGGER_MOTION =
      new SliderSetting("Trigger", 0.06F, 0.0F, 0.2F);

   private static final BooleanSetting PULLDOWN = new BooleanSetting("Pulldown", true);

   private static final int PHASE_IDLE = 0;
   private static final int PHASE_WAIT_AIR = 1;
   private static final int PHASE_WAIT_DESCENT = 2;

   private static int phase = PHASE_IDLE;

   /**
    * LB {@code sequenceHandler<PlayerJumpEvent>(READ_FINAL_STATE)}; registered from
    * the I2 lifecycle [!].
    */
   private final EventListener<PlayerJumpEvent> jumpHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerJumpEvent event) {
         if (!isTowerSelected("Karhu")) {
            return;
         }

         if (event.getMotion() == 0.0F || event.isCancelled()) {
            return;
         }

         // tickUntil { !player.onGround() } first (see tick handler)
         phase = PHASE_WAIT_AIR;
      }
   };

   /**
    * LB sequence continuation on each game tick (default priority); registered from
    * the I2 lifecycle [!].
    */
   private final EventListener<PlayerTickEvent> tickHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerTickEvent event) {
         if (!isTowerSelected("Karhu")) {
            phase = PHASE_IDLE;
            return;
         }

         switch (phase) {
            case PHASE_WAIT_AIR -> {
               // tickUntil { !player.onGround() }
               if (MC.player.onGround()) {
                  return;
               }

               TimerRequests.request(TIMER_SPEED.getValue(),
                  TimerRequests.IMPORTANT_FOR_USAGE_1, ScaffoldModule.INSTANCE, 1);

               phase = PULLDOWN.getValue() ? PHASE_WAIT_DESCENT : PHASE_IDLE;
            }
            case PHASE_WAIT_DESCENT -> {
               // tickUntil { !player.onGround() && player.deltaMovement.y < triggerMotion }
               if (!( !MC.player.onGround()
                  && MC.player.getDeltaMovement().y < TRIGGER_MOTION.getValue())) {
                  return;
               }

               phase = PHASE_IDLE;

               if (!ScaffoldMovementMath.isBlockBelow()) {
                  return;
               }

               final var delta = MC.player.getDeltaMovement();
               MC.player.setDeltaMovement(delta.x, delta.y - 1.0, delta.z);
            }
            default -> {
            }
         }
      }
   };

   private ScaffoldTowerKarhu() {
      super("Karhu");
   }

   /**
    * Settings of this mode; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{TIMER_SPEED, TRIGGER_MOTION, PULLDOWN};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }
}
