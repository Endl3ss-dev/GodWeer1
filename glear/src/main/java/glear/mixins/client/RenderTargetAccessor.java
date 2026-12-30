package glear.mixins.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Exposes the raw GL attachment ids of the Minecraft 1.21.4 {@link RenderTarget}.
 *
 * <p>In 1.21.4 the main render target keeps its colour and depth texture ids in package-private
 * fields. The GUI render backend needs them to capture the current frame for the background blur
 * effect, so they are exposed through an accessor mixin.</p>
 */
@Mixin(RenderTarget.class)
public interface RenderTargetAccessor {

    @Accessor("colorTextureId")
    int glear$getColorTextureId();

    @Accessor("depthBufferId")
    int glear$getDepthBufferId();

    @Accessor("frameBufferId")
    int glear$getFrameBufferId();
}
