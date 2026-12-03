package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundEntityPositionSyncPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.phys.Vec3;

public final class IncomingPacketSanityFilter extends ClientService {
   private static final double Нl = 1.0E9;
   private static final double Но = 0.0;
   private static final int хь = 0;
   private static final int хи = 0;
   private final EventListener<PacketReceiveEvent> packetListener = this::onPacketReceive;
   private static final double MAX_EXPLOSION_COORDINATE = 1.0E9;
   private static final double MAX_EXPLOSION_RADIUS = 1.0E9;
   private static final int MAX_EXPLOSION_BLOCK_COUNT = 1000000;
   private static final double MAX_PARTICLE_X = 1.0E9;
   private static final double MAX_PARTICLE_Y = 1.0E9;
   private static final double MAX_PARTICLE_Z = 1.0E9;
   private static final double MAX_PARTICLE_X_SPREAD = 1.0E9;
   private static final double MAX_PARTICLE_Y_SPREAD = 1.0E9;
   private static final double MAX_PARTICLE_Z_SPREAD = 1.0E9;
   private static final double MAX_PARTICLE_SPEED = 1.0E9;
   private static final int MAX_PARTICLE_COUNT = 100000;
   private static final double MAX_PLAYER_POSITION_VALUE = 1.0E9;
   private static final double MAX_ENTITY_TELEPORT_VALUE = 1000000.0;
   private static final double MAX_ENTITY_SYNC_VALUE = 1000000.0;
   private static final double MAX_KNOCKBACK_VALUE = 1.0E9;

   private boolean isInvalidNumber(double var1, double var3) {
      return !Double.isFinite(var1) || Math.abs(var1) > var3;
   }

   private boolean isInvalidVector(Vec3 var1, double var2) {
      return var1 == null || this.isInvalidNumber(var1.x, var2) || this.isInvalidNumber(var1.y, var2) || this.isInvalidNumber(var1.z, var2);
   }

   private void onPacketReceive(PacketReceiveEvent var1) {
      if (MC.player != null && MC.level != null) {
         Packet var2 = var1.getPacket();
         if (var2 instanceof ClientboundExplodePacket var8) {
            if (this.isInvalidVector(var8.center(), 1.0E9)
               || this.isInvalidNumber((double)var8.radius(), 1.0E9)
               || var8.blockCount() < 0
               || var8.blockCount() > 1000000
               || var8.playerKnockback().filter(var1x -> this.isInvalidVector(var1x, 1.0E9)).isPresent()) {
               var1.setCancelled(true);
            }
         } else if (var2 instanceof ClientboundLevelParticlesPacket var7) {
            if (this.isInvalidNumber(var7.getX(), 1.0E9)
               || this.isInvalidNumber(var7.getY(), 1.0E9)
               || this.isInvalidNumber(var7.getZ(), 1.0E9)
               || this.isInvalidNumber((double)var7.getXDist(), 1.0E9)
               || this.isInvalidNumber((double)var7.getYDist(), 1.0E9)
               || this.isInvalidNumber((double)var7.getZDist(), 1.0E9)
               || this.isInvalidNumber((double)var7.getMaxSpeed(), 1.0E9)
               || var7.getCount() < 0
               || var7.getCount() > 100000) {
               var1.setCancelled(true);
            }
         } else if (var2 instanceof ClientboundPlayerPositionPacket var6) {
            if (this.isInvalidTransform(var6.change(), 1.0E9)) {
               var1.setCancelled(true);
            }
         } else if (var2 instanceof ClientboundGameEventPacket var5) {
            if (var5.getEvent() == ClientboundGameEventPacket.DEMO_EVENT) {
               var1.setCancelled(true);
            }
         } else if (var2 instanceof ClientboundTeleportEntityPacket var4) {
            if (this.isInvalidTransform(var4.change(), 1000000.0)) {
               var1.setCancelled(true);
            }
         } else if (var2 instanceof ClientboundEntityPositionSyncPacket var3 && this.isInvalidTransform(var3.values(), 1000000.0)) {
            var1.setCancelled(true);
         }
      }
   }

   private boolean isInvalidTransform(PositionMoveRotation var1, double var2) {
      return var1 == null
         || this.isInvalidVector(var1.position(), var2)
         || this.isInvalidVector(var1.deltaMovement(), var2)
         || this.isInvalidNumber((double)var1.yRot(), var2)
         || this.isInvalidNumber((double)var1.xRot(), var2);
   }
}
