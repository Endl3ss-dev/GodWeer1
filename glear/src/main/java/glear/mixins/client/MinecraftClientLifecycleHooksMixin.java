package glear.mixins.client;

import glear.client.ClientWindowBranding;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Replaces the vanilla window title with the branded one.
 *
 * <p>Ported from the 26.2 client, where {@code Minecraft.updateTitle()} was
 * cancelled in favour of the branded title. The GLFW title handling is kept
 * intact: the vanilla title is restored when the client identity is unhooked.</p>
 */
@Mixin(Minecraft.class)
public class MinecraftClientLifecycleHooksMixin {
    @Inject(method = "updateTitle", at = @At("HEAD"), cancellable = true)
    private void glear$customWindowTitle(CallbackInfo callback) {
        Minecraft client = (Minecraft) (Object) this;
        client.getWindow().setTitle(ClientWindowBranding.activeWindowTitle());
        callback.cancel();
    }
}
