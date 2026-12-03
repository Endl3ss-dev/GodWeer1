package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;

public class OutgoingPlayerStateTracker extends ClientService implements MinecraftAccess {
   private int selectedSlot;
   private float yaw;
   private float pitch;
   private float fallDistance;
   private double x;
   private double y;
   private double z;
   private boolean onGround;
   private boolean sprinting;
   private boolean sneaking;
   private boolean horizontalCollision;
   private double lastSampledY;
   private boolean sampledY;
   private final EventListener<ClientWorldTickEvent> worldTickListener = this::onWorldTick;
   private final EventListener<PacketSendEvent> packetSendListener = this::onPacketSend;
   private final EventListener<PacketSendObservedEvent> packetObservedListener = this::onPacketObserved;

   public EventListener<PacketSendEvent> getPacketSendListener() {
      return this.packetSendListener;
   }

   public void onWorldTick(ClientWorldTickEvent var1) {
      if (MC.player == null) {
         this.fallDistance = 0.0F;
         this.sampledY = false;
      } else {
         double var2 = MC.player.getY();
         if (!this.sampledY) {
            this.lastSampledY = var2;
            this.sampledY = true;
         } else {
            double var4 = this.lastSampledY - var2;
            if (MC.player.onGround()) {
               this.fallDistance = 0.0F;
            } else if (var4 > 0.0) {
               this.fallDistance += (float)var4;
            }

            this.lastSampledY = var2;
         }
      }
   }

   public float getPitch() {
      return this.pitch;
   }

   public double getX() {
      return this.x;
   }

   public double getY() {
      return this.y;
   }

   public EventListener<ClientWorldTickEvent> getWorldTickListener() {
      return this.worldTickListener;
   }

   public boolean hasSampledY() {
      return this.sampledY;
   }

   public boolean isSneaking() {
      return this.sneaking;
   }

   public double getLastSampledY() {
      return this.lastSampledY;
   }

   public float getFallDistance() {
      return this.fallDistance;
   }

   public boolean isSprinting() {
      return this.sprinting;
   }

   public boolean isOnGround() {
      return this.onGround;
   }

   public int getSelectedSlot() {
      return this.selectedSlot;
   }

   public float getYaw() {
      return this.yaw;
   }

   public void onPacketSend(PacketSendEvent var1) {
      if (MC.player != null) {
         if (var1.getPacket() instanceof ServerboundMovePlayerPacket var2) {
            if (var2.hasPosition()) {
               this.x = var2.getX(MC.player.getX());
               this.y = var2.getY(MC.player.getY());
               this.z = var2.getZ(MC.player.getZ());
            }

            if (var2.hasRotation()) {
               this.yaw = var2.getYRot(MC.player.getYRot());
               this.pitch = var2.getXRot(MC.player.getXRot());
            }

            this.onGround = var2.isOnGround();
            this.horizontalCollision = var2.horizontalCollision();
         }

         if (var1.getPacket() instanceof ServerboundSetCarriedItemPacket var4) {
            this.selectedSlot = var4.getSlot();
         }

         if (var1.getPacket() instanceof ServerboundPlayerInputPacket var5) {
            this.sneaking = var5.input().shift();
         }
      }
   }

   public EventListener<PacketSendObservedEvent> getPacketObservedListener() {
      return this.packetObservedListener;
   }

   public void onPacketObserved(PacketSendObservedEvent var1) {
      if (var1.packet() instanceof ServerboundPlayerCommandPacket var2) {
         switch (var2.getAction()) {
            case START_SPRINTING:
               this.sprinting = true;
               break;
            case STOP_SPRINTING:
               this.sprinting = false;
         }
      }
   }

   public boolean hasHorizontalCollision() {
      return this.horizontalCollision;
   }

   public double getZ() {
      return this.z;
   }
}
