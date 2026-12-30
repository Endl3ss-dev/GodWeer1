package glear.mixins.client;

import glear.light.LightClient;
import glear.light.modules.impl.player.CustomChat;
import net.minecraft.client.multiplayer.ClientPacketListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Applies {@link CustomChat} to plain chat messages right before they are sent.
 * Commands go through {@code sendCommand} and are not affected.
 */
@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {

    @ModifyVariable(method = "sendChat(Ljava/lang/String;)V", at = @At("HEAD"), argsOnly = true)
    private String glear$decorateChat(String message) {
        if (LightClient.getFunctionManager() == null) {
            return message;
        }
        if (LightClient.getFunctionManager().getFunctionByName("CustomChat") instanceof CustomChat chat
                && chat.isState()) {
            return chat.decorate(message);
        }
        return message;
    }
}
