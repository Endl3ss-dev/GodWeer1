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
// Ported from LiquidBounce ScaffoldTowerHypixel.kt (74 lines), Kotlin -> Java 1:1.
// - LB `isEqual1_8` (ViaFabricPlus VfpCompatibility) -> glear
//   `ProtocolVersion.v1_8.equals(ClientProtocolVersion.getTargetVersion())`
//   (returns null when ViaFabricPlus is not loaded -> not equal, same as LB's
//   usesViaFabricPlus guard) [plan section 4, verified].
// - LB chat(translation(...)) -> glear ChatMessages.sendText with the literal en_us
//   texts (no translation infra in glear) [!] — honest deviation per plan section 4.
// - LB `player.horizontalSpeed` -> ScaffoldMovementMath.horizontalSpeed (A4).
// - LB `ModuleScaffold.blockCount` -> forward-ref (I5) [!].
package sg.ec.movement.scaffold.tower;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import sg.ec.ChatMessages;
import sg.ec.ClientProtocolVersion;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.PlayerTickEvent;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;

import static sg.ec.MinecraftAccess.MC;

/**
 * Tower mode "Hypixel": alternating 0.42 / −0.38 vertical motion while standing
 * still on the ground; warns once about the protocol and once about movement.
 */
public final class ScaffoldTowerHypixel extends ScaffoldTower {

   public static final ScaffoldTowerHypixel INSTANCE = new ScaffoldTowerHypixel();

   private static boolean notifiedWrongProtocol = false;
   private static boolean notifiedStationary = false;

   /**
    * LB handler on GameTickEvent (default priority); registered from the I2 lifecycle [!].
    */
   private final EventListener<PlayerTickEvent> tickHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerTickEvent event) {
         if (!isTowerSelected("Hypixel")) {
            return;
         }

         if (!MC.options.keyJump.isDown() || ScaffoldModule.blockCount <= 0) {
            return;
         }

         if (!ProtocolVersion.v1_8.equals(ClientProtocolVersion.getTargetVersion())) {
            if (!notifiedWrongProtocol) {
               notifiedWrongProtocol = true;
               ChatMessages.sendText("Please use 1.8.x as protocol for this tower to work.");
            }
         } else {
            notifiedWrongProtocol = false;
         }

         if (ScaffoldMovementMath.horizontalSpeed(MC.player) > 0.01) {
            if (!notifiedStationary) {
               notifiedStationary = true;
               ChatMessages.sendText("This tower only works only when standing still.");
            }
            return;
         }

         final var delta = MC.player.getDeltaMovement();

         if (MC.player.onGround()) {
            MC.player.setDeltaMovement(delta.x, 0.42, delta.z);
         }

         final double y = MC.player.getDeltaMovement().y;
         if (y <= 0.0 && y >= -0.09) {
            MC.player.setDeltaMovement(delta.x, -0.38, delta.z);
         }
      }
   };

   private ScaffoldTowerHypixel() {
      super("Hypixel");
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }
}
