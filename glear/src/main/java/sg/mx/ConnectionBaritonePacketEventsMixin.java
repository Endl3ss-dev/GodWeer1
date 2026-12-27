package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.event.events.PacketEvent;
import baritone.api.event.events.type.EventState;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Connection.class})
public class ConnectionBaritonePacketEventsMixin {
   @Shadow
   private Channel channel;
   @Shadow
   @Final
   private PacketFlow receiving;

   @Inject(
      method = {"sendPacket"},
      at = {@At("HEAD")}
   )
   private void preDispatchPacket(Packet<?> packet, ChannelFutureListener listener, boolean flush, CallbackInfo callback) {
      if (this.receiving == PacketFlow.CLIENTBOUND) {
         for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
            if (baritone.getPlayerContext().player() != null && baritone.getPlayerContext().player().connection.getConnection() == (Connection)(Object)this) {
               baritone.getGameEventHandler().onSendPacket(new PacketEvent((Connection)(Object)this, EventState.PRE, packet));
            }
         }
      }
   }

   @Inject(
      method = {"sendPacket"},
      at = {@At("RETURN")}
   )
   private void postDispatchPacket(Packet<?> packet, ChannelFutureListener listener, boolean flush, CallbackInfo callback) {
      if (this.receiving == PacketFlow.CLIENTBOUND) {
         for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
            if (baritone.getPlayerContext().player() != null && baritone.getPlayerContext().player().connection.getConnection() == (Connection)(Object)this) {
               baritone.getGameEventHandler().onSendPacket(new PacketEvent((Connection)(Object)this, EventState.POST, packet));
            }
         }
      }
   }

   @Inject(
      method = {"channelRead0"},
      at = {@At(
         value = "INVOKE",
         target = "net/minecraft/network/Connection.genericsFtw(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;)V"
      )}
   )
   private void preProcessPacket(ChannelHandlerContext context, Packet<?> packet, CallbackInfo callback) {
      if (this.receiving == PacketFlow.CLIENTBOUND) {
         for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
            if (baritone.getPlayerContext().player() != null && baritone.getPlayerContext().player().connection.getConnection() == (Connection)(Object)this) {
               baritone.getGameEventHandler().onReceivePacket(new PacketEvent((Connection)(Object)this, EventState.PRE, packet));
            }
         }
      }
   }

   @Inject(
      method = {"channelRead0"},
      at = {@At("RETURN")}
   )
   private void postProcessPacket(ChannelHandlerContext context, Packet<?> packet, CallbackInfo callback) {
      if (this.channel.isOpen() && this.receiving == PacketFlow.CLIENTBOUND) {
         for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
            if (baritone.getPlayerContext().player() != null && baritone.getPlayerContext().player().connection.getConnection() == (Connection)(Object)this) {
               baritone.getGameEventHandler().onReceivePacket(new PacketEvent((Connection)(Object)this, EventState.POST, packet));
            }
         }
      }
   }
}
