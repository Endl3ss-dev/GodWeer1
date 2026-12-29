package net.skycore.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import net.skycore.client.module.misc.ItemSaverModule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class ItemSaverContainerCloseMixin {

    @Inject(method = "handleContainerClose", at = @At("HEAD"))
    private void skycore$onContainerClose(ClientboundContainerClosePacket packet, CallbackInfo ci) {
        if (Minecraft.getInstance().isSameThread()) {
            ItemSaverModule.onServerClosedContainer(packet.getContainerId());
        }
    }
}