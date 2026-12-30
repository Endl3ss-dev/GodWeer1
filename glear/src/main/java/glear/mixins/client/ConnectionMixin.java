package glear.mixins.client;

import glear.light.modules.impl.movement.AirStuck;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketSendListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Stops movement packets from leaving the client while {@link AirStuck} is active, so the
 * server keeps the player at the frozen position.
 */
@Mixin(Connection.class)
public abstract class ConnectionMixin {

    @Inject(method = "send(Lnet/minecraft/network/protocol/Packet;)V", at = @At("HEAD"), cancellable = true)
    private void glear$blockMovementSingle(Packet<?> packet, CallbackInfo ci) {
        if (packet instanceof ServerboundMovePlayerPacket && AirStuck.shouldBlockMovementPacket()) {
            ci.cancel();
        }
    }

    @Inject(method = "send(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketSendListener;Z)V",
            at = @At("HEAD"), cancellable = true)
    private void glear$blockMovementFull(Packet<?> packet, PacketSendListener listener, boolean flush, CallbackInfo ci) {
        if (packet instanceof ServerboundMovePlayerPacket && AirStuck.shouldBlockMovementPacket()) {
            ci.cancel();
        }
    }
}
