package glear.mixins.client;

import com.mojang.blaze3d.platform.Window;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Exposes the framebuffer size of the Minecraft 1.21.4 {@link Window}.
 *
 * <p>1.21.4 keeps {@code framebufferWidth} and {@code framebufferHeight} private and only
 * exposes the GUI-scaled size. The GUI renderer works in absolute framebuffer pixels, so it
 * needs the real values.</p>
 */
@Mixin(Window.class)
public interface WindowAccessor {

    @Accessor("framebufferWidth")
    int glear$getFramebufferWidth();

    @Accessor("framebufferHeight")
    int glear$getFramebufferHeight();
}
