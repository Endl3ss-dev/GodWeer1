package sg.ec.compat;

import com.mojang.blaze3d.pipeline.RenderTarget;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.textures.GpuTextureView.
 * Оборачивает GpuTexture либо GL-текстуру MC RenderTarget (1.21.4).
 */
public final class GpuTextureView {
   private final GpuTexture texture;
   private final int glIdOverride;
   private final int width;
   private final int height;
   private final boolean depth;
   private final boolean renderbufferDepth;

   GpuTextureView(GpuTexture texture, boolean depth) {
      this.texture = texture;
      this.glIdOverride = 0;
      this.width = texture.getWidth(0);
      this.height = texture.getHeight(0);
      this.depth = depth;
      this.renderbufferDepth = false;
   }

   private GpuTextureView(int glIdOverride, int width, int height, boolean depth, GpuFormat format, boolean renderbufferDepth) {
      this.texture = GpuTexture.wrapExisting(glIdOverride, format, width, height);
      this.glIdOverride = glIdOverride;
      this.width = width;
      this.height = height;
      this.depth = depth;
      this.renderbufferDepth = renderbufferDepth;
   }

   public static GpuTextureView ofTexture(GpuTexture texture) {
      return new GpuTextureView(texture, false);
   }

   public static GpuTextureView ofRenderTargetColor(RenderTarget target) {
      return new GpuTextureView(target.getColorTextureId(), target.width, target.height, false, GpuFormat.RGBA8_UNORM, false);
   }

   public static GpuTextureView ofRenderTargetDepth(RenderTarget target) {
      return new GpuTextureView(target.getDepthTextureId(), target.width, target.height, true, GpuFormat.D32_FLOAT, true);
   }

   public boolean isRenderbufferDepth() {
      return this.renderbufferDepth;
   }

   /** Совместимость: view на цвет MC-таргета. */
   public static GpuTextureView color(RenderTarget target) {
      return ofRenderTargetColor(target);
   }

   /** Совместимость: view на глубину MC-таргета. */
   public static GpuTextureView depth(RenderTarget target) {
      return ofRenderTargetDepth(target);
   }

   public GpuTexture texture() {
      return this.texture;
   }

   public GpuTexture getTexture() {
      return this.texture;
   }

   public int glId() {
      return this.glIdOverride != 0 ? this.glIdOverride : this.texture.glId();
   }

   public int width() {
      return this.width;
   }

   public int height() {
      return this.height;
   }

   public boolean isDepthView() {
      return this.depth;
   }

   public GpuFormat format() {
      return this.texture.getFormat();
   }

   public boolean isClosed() {
      return this.texture != null && this.texture.isClosed();
   }

   public void close() {
      // View не владеет текстурой (в blaze3d 26.x view закрывает только view-объект).
   }
}
