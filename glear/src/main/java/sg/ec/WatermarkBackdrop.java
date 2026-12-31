package sg.ec;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Immediate, Watermark-only backdrop. Flush queued GUI drawing before begin(), call
 * it once per Watermark frame, then panel() for each panel before its text/icons.
 * Panel bounds use the same unscaled window coordinates as the HUD batch;
 * no GuiRenderContext transform, opacity or scissor is inherited.
 */
public final class WatermarkBackdrop {
    private static final Logger LOGGER = LoggerFactory.getLogger(WatermarkBackdrop.class);
    private static final Identifier SHADER = Identifier.fromNamespaceAndPath("dimasik", "core/watermark_backdrop");
    private static final Identifier PIPELINE = Identifier.fromNamespaceAndPath("dimasik", "pipeline/watermark_backdrop");
    private static final Supplier<String> PASS_NAME = () -> "Watermark backdrop";
    private static final ShaderSource SHADER_SOURCE = WatermarkBackdrop::shaderSource;
    private static final int UNIFORM_BYTES = 80;
    private static final long RETRY_DELAY_NANOS = 5_000_000_000L;
    private static final double PHASE_PERIOD = Math.PI * 20.0;

    private static GpuDevice device;
    private static RenderPipeline pipeline;
    private static GpuTexture snapshot;
    private static GpuTextureView snapshotView;
    private static RenderTarget target;
    private static ByteBuffer uniforms;
    private static String vertexSource;
    private static String fragmentSource;
    private static boolean ready;
    private static boolean failureLogged;
    private static long retryAt;
    private static long previousTime;
    private static double phase;
    private static float scaleX, scaleY;

    private WatermarkBackdrop() {
    }

    /**
     * Copies the completed background once; every panel samples that immutable
     * copy, never its own render attachment. False means the caller must draw its
     * normal filled fallback. No render passes are submitted for a false result.
     */
    public static boolean begin(float blurPx, float glass, float liquidPx, float darkness,
                                float rim, float speed, float tint, int accentArgb,
                                float left, float top, float right, float bottom) {
        ready = false;
        if (!RenderSystem.isOnRenderThread()) {
            return false;
        }
        GpuDevice currentDevice = RenderSystem.tryGetDevice();
        if (currentDevice == null) {
            return false;
        }
        long now = System.nanoTime();
        if (currentDevice == device && now < retryAt) {
            return false;
        }
        try {
            Minecraft client = Minecraft.getInstance();
            if (client == null || client.gameRenderer == null || client.getWindow().isMinimized()) {
                return false;
            }
            RenderTarget currentTarget = client.gameRenderer.mainRenderTarget();
            if (currentTarget == null || currentTarget.width <= 0 || currentTarget.height <= 0) {
                return false;
            }
            GpuTexture source = currentTarget.getColorTexture();
            GpuTextureView output = currentTarget.getColorTextureView();
            if (source == null || output == null || source.isClosed() || output.isClosed()
                || (source.usage() & GpuTexture.USAGE_COPY_SRC) == 0) {
                return false;
            }
            if (device != currentDevice) {
                releaseSnapshot();
                device = currentDevice;
                pipeline = null;
                retryAt = 0L;
                previousTime = 0L;
            }
            if (uniforms == null) {
                uniforms = ByteBuffer.allocateDirect(UNIFORM_BYTES).order(ByteOrder.nativeOrder());
            }
            if (vertexSource == null || fragmentSource == null) {
                vertexSource = readShader("vsh");
                fragmentSource = readShader("fsh");
            }
            GpuFormat format = source.getFormat();
            if (pipeline == null || pipeline.getColorTargetState().format() != format) {
                pipeline = RenderPipeline.builder()
                    .withLocation(PIPELINE)
                    .withVertexShader(SHADER)
                    .withFragmentShader(SHADER)
                    .withBindGroupLayout(BindGroupLayout.builder()
                        .withUniform("WatermarkData", UniformType.UNIFORM_BUFFER)
                        .withSampler("BackdropSampler")
                        .build())
                    .withColorTargetState(new ColorTargetState(
                        Optional.of(BlendFunction.TRANSLUCENT), format, ColorTargetState.WRITE_COLOR))
                    .withCull(false)
                    .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
                    .build();
            }
            // Also restores this isolated shader after F3+T clears the pipeline cache.
            if (!device.precompilePipeline(pipeline, SHADER_SOURCE).isValid()) {
                unavailable(now, null);
                return false;
            }
            if (snapshot == null || snapshot.isClosed() || snapshotView == null || snapshotView.isClosed()
                || snapshot.getWidth(0) != currentTarget.width || snapshot.getHeight(0) != currentTarget.height
                || snapshot.getFormat() != format) {
                releaseSnapshot();
                snapshot = device.createTexture("Watermark backdrop snapshot",
                    GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING,
                    format, currentTarget.width, currentTarget.height, 1, 1);
                snapshotView = device.createTextureView(snapshot);
            }
            // [!] Match GuiBatchRenderer on HiDPI. Keep a full-size allocation so moving
            // the HUD never reallocates it, but copy only the area sampled this frame.
            int w = currentTarget.width, h = currentTarget.height;
            scaleX = (float)w / Math.max(1, client.getWindow().getScreenWidth());
            scaleY = (float)h / Math.max(1, client.getWindow().getScreenHeight());
            int pad = (int)Math.ceil(blurPx + 4 * glass + liquidPx) + 4;
            int x0 = Math.clamp((int)Math.floor(left * scaleX) - pad, 0, w);
            int y0 = Math.clamp(h - (int)Math.ceil(bottom * scaleY) - pad, 0, h);
            int x1 = Math.clamp((int)Math.ceil(right * scaleX) + pad, 0, w);
            int y1 = Math.clamp(h - (int)Math.floor(top * scaleY) + pad, 0, h);
            if (x0 >= x1 || y0 >= y1) return false;
            // Blaze3D shares the encoder with the frame. Never force a GPU submit mid-HUD.
            device.createCommandEncoder().copyTextureToTexture(source, snapshot, 0, x0, y0, x0, y0,
                x1 - x0, y1 - y0);
            target = currentTarget;
            double elapsed = previousTime == 0L ? 0.0 : Math.max(0.0, Math.min(0.25, (now - previousTime) * 1.0E-9));
            previousTime = now;
            phase = (phase + elapsed * finiteClamp(speed, 3.0F)) % PHASE_PERIOD;
            uniforms.putFloat(16, currentTarget.width).putFloat(20, currentTarget.height).putFloat(28, (float) phase);
            uniforms.putFloat(32, finiteClamp(blurPx, 12.0F)).putFloat(36, finiteClamp(glass, 1.0F));
            uniforms.putFloat(40, finiteClamp(liquidPx, 12.0F)).putFloat(44, finiteClamp(darkness, 1.0F));
            uniforms.putFloat(48, finiteClamp(rim, 1.0F)).putFloat(52, finiteClamp(tint, 1.0F));
            uniforms.putFloat(56, 1.0F).putFloat(60, 0.0F);
            uniforms.putFloat(64, ((accentArgb >>> 16) & 255) / 255.0F);
            uniforms.putFloat(68, ((accentArgb >>> 8) & 255) / 255.0F);
            uniforms.putFloat(72, (accentArgb & 255) / 255.0F).putFloat(76, 1.0F);
            ready = true;
            failureLogged = false;
            retryAt = 0L;
            return true;
        } catch (IOException | RuntimeException | LinkageError failure) {
            unavailable(now, failure);
            return false;
        }
    }

    /**
     * A single rounded SDF fill in one draw/pass, with no strip/corner tessellation.
     * False means the caller must fill this panel with its normal fallback.
     * Invalid/fully offscreen geometry is a successful no-op.
     */
    public static boolean panel(float x, float y, float width, float height, float radius) {
        return panel(x, y, width, height, radius, 1.0F);
    }

    /**
     * Variant with per-panel opacity (0..1) so animated HUD widgets can fade smoothly
     * without changing Watermark's full-opacity panels.
     */
    public static boolean panel(float x, float y, float width, float height, float radius, float opacity) {
        if (!ready || !RenderSystem.isOnRenderThread()) {
            return false;
        }
        float clampedOpacity = finiteClamp(opacity, 1.0F);
        if (clampedOpacity <= 0.001F) {
            return true;
        }
        x *= scaleX;
        y *= scaleY;
        width *= scaleX;
        height *= scaleY;
        radius *= Math.min(scaleX, scaleY);
        if (!Float.isFinite(x) || !Float.isFinite(y)
            || !Float.isFinite(width) || !Float.isFinite(height) || width <= 0.0F || height <= 0.0F
            || x + width < -1.0F || y + height < -1.0F || x > target.width + 1.0F || y > target.height + 1.0F) {
            return true;
        }
        try {
            uniforms.putFloat(0, x).putFloat(4, y).putFloat(8, width).putFloat(12, height);
            uniforms.putFloat(24, finiteClamp(radius, Math.min(width, height) * 0.5F));
            uniforms.putFloat(56, clampedOpacity);
            uniforms.position(0).limit(UNIFORM_BYTES);
            CommandEncoder encoder = device.createCommandEncoder();
            GpuBufferSlice data = encoder.transientMemory().uploadGpu(uniforms,
                device.getDeviceInfo().limits().minUniformOffsetAlignment(), GpuBuffer.USAGE_UNIFORM);
            try (RenderPass pass = encoder.createRenderPass(PASS_NAME, target.getColorTextureView(), Optional.empty())) {
                pass.setPipeline(pipeline);
                pass.setUniform("WatermarkData", data);
                pass.bindTexture("BackdropSampler", snapshotView,
                    RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                pass.draw(6, 1, 0, 0);
            }
            return true;
        } catch (RuntimeException | LinkageError failure) {
            unavailable(System.nanoTime(), failure);
            return false;
        }
    }

    private static float finiteClamp(float value, float max) {
        return Float.isFinite(value) ? Math.max(0.0F, Math.min(max, value)) : 0.0F;
    }

    private static String readShader(String extension) throws IOException {
        String path = "/assets/dimasik/shaders/core/watermark_backdrop." + extension;
        try (InputStream input = WatermarkBackdrop.class.getResourceAsStream(path)) {
            if (input == null) {
                throw new IOException("Missing Watermark shader: " + path);
            }
            return new String(input.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private static String shaderSource(Identifier id, ShaderType type) {
        if (!SHADER.equals(id)) {
            return null;
        }
        return type == ShaderType.VERTEX ? vertexSource : fragmentSource;
    }

    private static void unavailable(long now, Throwable failure) {
        ready = false;
        retryAt = now + RETRY_DELAY_NANOS;
        if (!failureLogged) {
            LOGGER.warn("Watermark backdrop unavailable; using the filled HUD fallback", failure);
            failureLogged = true;
        }
        releaseSnapshot();
    }

    static void release() {
        if (RenderSystem.isOnRenderThread()) {
            ready = false;
            releaseSnapshot();
        }
    }

    private static void releaseSnapshot() {
        target = null;
        GpuTextureView oldView = snapshotView;
        GpuTexture oldTexture = snapshot;
        snapshotView = null;
        snapshot = null;
        try {
            if (oldView != null && !oldView.isClosed()) {
                oldView.close();
            }
        } catch (RuntimeException failure) {
            LOGGER.debug("Watermark snapshot view cleanup failed", failure);
        }
        try {
            if (oldTexture != null && !oldTexture.isClosed()) {
                oldTexture.close();
            }
        } catch (RuntimeException failure) {
            LOGGER.debug("Watermark snapshot texture cleanup failed", failure);
        }
    }
}
