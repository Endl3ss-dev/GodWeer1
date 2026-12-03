package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import org.joml.Vector2f;

public class PlayerStateHistory extends ClientService {
   private final Queue<String> chatQueue = new ConcurrentLinkedQueue<>();
   private int ticks = 0;
   private final Vector2f pitchHistory = new Vector2f();
   private double sentX;
   private double sentY;
   private double sentZ;
   private float sentYaw;
   private float sentPitch;
   private float yaw;
   private float pitch;
   private float previousYaw;
   private float previousPitch;
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::onPlayerTick;
   private final EventListener<PacketSendEvent> packetSendEventListener = this::onPacketSend;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::onPacketReceive;

   public float getSentPitch() {
      return this.sentPitch;
   }

   public float getPitch() {
      return this.pitch;
   }

   public float getPreviousPitch() {
      return this.previousPitch;
   }

   public Vector2f getPitchHistory() {
      return this.pitchHistory;
   }

   public int getTicks() {
      return this.ticks;
   }

   public void onPacketReceive(PacketReceiveEvent event) {
      if (event.getPacket() instanceof ServerboundSetCarriedItemPacket packet) {
         TrackedInventoryActions.setTrackedSelectedSlot(packet.getSlot());
      }
   }

   public void onPlayerTick(PlayerTickEvent event) {
      VoicechatAudioPlayback.expireInactivePlayback();
      this.pitchHistory.y = this.pitchHistory.x;
      this.pitchHistory.x = MC.player.getXRot();
      this.previousYaw = this.yaw;
      this.previousPitch = this.pitch;
      this.yaw = MC.player.getYRot();
      this.pitch = MC.player.getXRot();
      this.ticks++;

      String message;
      while ((message = this.chatQueue.poll()) != null) {
         ChatMessages.show(message);
      }
   }

   public void onPacketSend(PacketSendEvent event) {
      if (event.getPacket() instanceof ServerboundMovePlayerPacket packet) {
         if (packet.hasRotation()) {
            this.sentYaw = packet.getYRot(0.0F);
            this.sentPitch = packet.getXRot(0.0F);
         }

         if (packet.hasPosition()) {
            this.sentX = packet.getX(0.0);
            this.sentY = packet.getY(0.0);
            this.sentZ = packet.getZ(0.0);
         }
      }
   }

   public double getSentY() {
      return this.sentY;
   }

   public double getSentX() {
      return this.sentX;
   }

   public float getPreviousYaw() {
      return this.previousYaw;
   }

   public float getYaw() {
      return this.yaw;
   }

   public double getSentZ() {
      return this.sentZ;
   }

   public Queue<String> getChatQueue() {
      return this.chatQueue;
   }

   public float getSentYaw() {
      return this.sentYaw;
   }
}
