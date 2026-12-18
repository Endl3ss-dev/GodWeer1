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
// Ported from LiquidBounce ScaffoldTowerVulcan.kt (57 lines), Kotlin -> Java 1:1.
// - LB PacketEvent -> glear PacketSendEvent (posted by ConnectionPacketEventsMixin).
// - LB mutates `packet.x/z` (LB accesswidener: accessible+mutable field, LB lines 36-52)
//   -> mirrored in glear dimasik.accesswidener (x/z accessible+mutable) [!].
// - LB `ModuleScaffold.blockCount` -> forward-ref (I5) [!]; `isBlockBelow` ->
//   ScaffoldMovementMath.isBlockBelow (stateless port) [!]; `player.moving` -> A4.
// - LB `awardStat(Stats.JUMP)` verified in 26.2 (plan section 4) [verified].
package sg.ec.movement.scaffold.tower;

import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.stats.Stats;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.PacketSendEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;

import static sg.ec.MinecraftAccess.MC;

/**
 * Tower mode "Vulcan": even/odd tick vertical motion (0.7 / 0.42-0.6) plus a small
 * x/z offset on the movement packet while standing still (anti-cheat desync).
 */
public final class ScaffoldTowerVulcan extends ScaffoldTower {

   public static final ScaffoldTowerVulcan INSTANCE = new ScaffoldTowerVulcan();

   /**
    * LB handler on GameTickEvent (default priority); registered from the I2 lifecycle [!].
    */
   private final EventListener<PlayerTickEvent> tickHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerTickEvent event) {
         if (!isTowerSelected("Vulcan")) {
            return;
         }

         if (!MC.options.keyJump.isDown() || ScaffoldModule.blockCount <= 0
            || !ScaffoldMovementMath.isBlockBelow()) {
            return;
         }

         final var delta = MC.player.getDeltaMovement();

         if (MC.player.tickCount % 2 == 0) {
            MC.player.setDeltaMovement(delta.x, 0.7, delta.z);
         } else {
            final double y = ScaffoldMovementMath.moving(MC.player) ? 0.42 : 0.6;
            MC.player.setDeltaMovement(delta.x, y, delta.z);
            MC.player.awardStat(Stats.JUMP);
         }
      }
   };

   /**
    * LB handler on PacketEvent (default priority); registered from the I2 lifecycle [!].
    */
   private final EventListener<PacketSendEvent> packetHandler = new EventListener<>() {

      @Override
      public void onEvent(PacketSendEvent event) {
         if (!isTowerSelected("Vulcan")) {
            return;
         }

         final Packet<?> packet = event.getPacket();

         if (packet instanceof ServerboundMovePlayerPacket movePacket
            && !ScaffoldMovementMath.moving(MC.player)) {
            if (MC.player.tickCount % 2 == 0) {
               movePacket.x += 0.1;
               movePacket.z += 0.1;
            }
         }
      }
   };

   private ScaffoldTowerVulcan() {
      super("Vulcan");
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }
}
