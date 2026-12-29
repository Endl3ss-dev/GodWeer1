package sg.ec.compat;

import com.mojang.blaze3d.pipeline.RenderTarget;

/**
 * Порт 1.21.4: статический фасад RenderSystem 26.x (sg.ec.compat.RenderSystem),
 * добавлен позже в LegacyGl-варианте; здесь хранится только состояние target-override'ов.
 */
public final class RenderSystemCompat {
   public static final java.util.concurrent.atomic.AtomicReference<GpuTextureView> outputColorTextureOverride = new java.util.concurrent.atomic.AtomicReference<>();
   public static final java.util.concurrent.atomic.AtomicReference<GpuTextureView> outputDepthTextureOverride = new java.util.concurrent.atomic.AtomicReference<>();

   private RenderSystemCompat() {
   }

   public static GpuTextureView colorView(RenderTarget target) {
      GpuTextureView override = outputColorTextureOverride.get();
      if (override != null) {
         return override;
      }
      return GpuTextureView.ofRenderTargetColor(target);
   }

   public static GpuTextureView depthView(RenderTarget target) {
      GpuTextureView override = outputDepthTextureOverride.get();
      if (override != null) {
         return override;
      }
      return GpuTextureView.ofRenderTargetDepth(target);
   }
}
