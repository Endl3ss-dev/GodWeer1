package glear.mixins.client;

import glear.modules.impl.movement.GuiMove;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketSendListener;
import net.minecraft.network.protocol.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Connection.class)
public class ConnectionPacketMixin {

	@Inject(
			method = "send(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketSendListener;Z)V",
			at = @At("HEAD"),
			cancellable = true
	)
	private void glear$onSend(Packet<?> packet, PacketSendListener listener, boolean flush, CallbackInfo ci) {
		if (GuiMove.getInstance().handlePacketSend(packet)) {
			ci.cancel();
		}
	}

	@Inject(
			method = "channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V",
			at = @At("HEAD"),
			cancellable = true
	)
	private void glear$onReceive(ChannelHandlerContext context, Packet<?> packet, CallbackInfo ci) {
		if (GuiMove.getInstance().shouldCancelPacketReceive(packet)) {
			ci.cancel();
		}
	}
}
