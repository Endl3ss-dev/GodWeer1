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
// Ported from LiquidBounce ScaffoldTowerPulldown.kt (44 lines), Kotlin -> Java 1:1.
// - LB `sequenceHandler` + `tickUntil { ... }` coroutine -> a two-phase state machine
//   advanced by a PlayerTickEvent listener (plan section 3: waitTicks/tickUntil ->
//   counter/state machine; READ_FINAL_STATE (−1000) -> glear priority 0) [!].
// - LB `isBlockBelow` -> ScaffoldMovementMath.isBlockBelow (stateless port) [!].
// - Suffix "Y/v" lost (glear SliderSetting has no suffix) [!].
package sg.ec.movement.scaffold.tower;

import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.PlayerJumpEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.movement.ScaffoldMovementMath;

import static sg.ec.MinecraftAccess.MC;

/**
 * Tower mode "Pulldown": on a jump, waits until the upward motion decays below the
 * trigger while airborne, then yanks the player down ({@code y = -1.0}) when there is
 * a block below.
 */
public final class ScaffoldTowerPulldown extends ScaffoldTower {

   public static final ScaffoldTowerPulldown INSTANCE = new ScaffoldTowerPulldown();

   private static final SliderSetting TRIGGER_MOTION =
      new SliderSetting("Trigger", 0.1F, 0.0F, 0.2F);

   private static final int PHASE_IDLE = 0;
   private static final int PHASE_WAIT_DECAY = 1;

   private static int phase = PHASE_IDLE;

   /**
    * LB {@code sequenceHandler<PlayerJumpEvent>(READ_FINAL_STATE)}; registered from
    * the I2 lifecycle [!].
    */
   private final EventListener<PlayerJumpEvent> jumpHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerJumpEvent event) {
         if (!isTowerSelected("Pulldown")) {
            return;
         }

         if (event.getMotion() == 0.0F || event.isCancelled()) {
            return;
         }

         // Wait until we can proceed with our tower (tickUntil below)
         phase = PHASE_WAIT_DECAY;
      }
   };

   /**
    * LB sequence continuation on each game tick (default priority); registered from
    * the I2 lifecycle [!].
    */
   private final EventListener<PlayerTickEvent> tickHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerTickEvent event) {
         if (!isTowerSelected("Pulldown")) {
            phase = PHASE_IDLE;
            return;
         }

         if (phase != PHASE_WAIT_DECAY) {
            return;
         }

         // tickUntil { player.deltaMovement.y < triggerMotion && !player.onGround() }
         if (!(MC.player.getDeltaMovement().y < TRIGGER_MOTION.getValue()
            && !MC.player.onGround())) {
            return;
         }

         phase = PHASE_IDLE;

         if (!ScaffoldMovementMath.isBlockBelow()) {
            return;
         }

         final var delta = MC.player.getDeltaMovement();
         MC.player.setDeltaMovement(delta.x, -1.0, delta.z);
      }
   };

   private ScaffoldTowerPulldown() {
      super("Pulldown");
   }

   /**
    * Settings of this mode; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{TRIGGER_MOTION};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }
}
