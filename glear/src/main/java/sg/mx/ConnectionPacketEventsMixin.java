package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BotNetworkConnection;
import sg.ec.BotWorldContexts;
import sg.ec.DimasikClient;
import sg.ec.NetworkStallDiagnostics;
import sg.ec.ObservedMovementPackets;
import sg.ec.PacketReceiveEvent;
import sg.ec.PacketSendEvent;
import sg.ec.PacketSendObservedEvent;
import sg.ec.SilentPacketSender;

@Mixin({Connection.class})
public class ConnectionPacketEventsMixin {
   @Inject(
      method = {"send(Lnet/minecraft/network/protocol/Packet;Lio/netty/channel/ChannelFutureListener;Z)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onSend(Packet<?> packet, @Nullable ChannelFutureListener listener, boolean flush, CallbackInfo callback) {
      if (!((Object)this instanceof BotNetworkConnection)) {
         boolean silent = SilentPacketSender.getPendingSilentPackets().remove(packet);
         Minecraft client = Minecraft.getInstance();
         if (!BotWorldContexts.hasVisibleWorld() && client.player != null && client.getConnection() != null) {
            if (DimasikClient.getInstance().getManagers().getModules().getAirStuck().н(packet)) {
               NetworkStallDiagnostics.recordOutboundCancelled((Connection)(Object)this, packet);
               callback.cancel();
            } else {
               if (!silent) {
                  PacketSendEvent event = new PacketSendEvent(packet);
                  DimasikClient.getInstance().getEventBus().post(event);
                  if (event.isCancelled()) {
                     NetworkStallDiagnostics.recordOutboundCancelled((Connection)(Object)this, packet);
                     callback.cancel();
                     return;
                  }
               }

               DimasikClient.getInstance().getEventBus().post(new PacketSendObservedEvent(packet));
               ObservedMovementPackets.ш((Connection)(Object)this, packet);
               NetworkStallDiagnostics.recordOutbound((Connection)(Object)this, packet);
            }
         }
      }
   }

   @Inject(
      method = {"channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/network/Connection;packetListener:Lnet/minecraft/network/PacketListener;",
         opcode = 180
      )},
      cancellable = true
   )
   private void onReceive(ChannelHandlerContext context, Packet<?> packet, CallbackInfo callback) {
      if (!((Object)this instanceof BotNetworkConnection)) {
         Minecraft client = Minecraft.getInstance();
         if (!BotWorldContexts.hasVisibleWorld() && client.player != null && client.getConnection() != null) {
            Connection connection = (Connection)(Object)this;
            NetworkStallDiagnostics.recordInbound(connection, context, packet);
            PacketReceiveEvent event = new PacketReceiveEvent(packet);
            NetworkStallDiagnostics.setListenerBusy(connection, true);

            try {
               DimasikClient.getInstance().getEventBus().post(event);
            } finally {
               NetworkStallDiagnostics.setListenerBusy(connection, false);
            }

            if (event.isCancelled()) {
               NetworkStallDiagnostics.recordInboundCancelled(connection, packet);
               callback.cancel();
            }
         }
      }
   }
}
