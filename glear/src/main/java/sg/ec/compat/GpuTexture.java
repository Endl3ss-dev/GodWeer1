package sg.ec.compat;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.textures.GpuTexture.
 * Может оборачивать уже существующий GL-id (текстуры MC RenderTarget).
 */
public final class GpuTexture implements AutoCloseable {
   public static final int USAGE_COPY_SRC = 1;
   public static final int USAGE_COPY_DST = 2;
   public static final int USAGE_TEXTURE_BINDING = 4;
   public static final int USAGE_COLOR_ATTACHMENT = 8;
   public static final int USAGE_DEPTH_STENCIL_ATTACHMENT = 16;
   public static final int USAGE_MIPMAPS = 32;
   public static final int USAGE_CUBEMAP_COMPATIBLE = 64;

   private final int glId;
   private final GpuFormat format;
   private final int width;
   private final int height;
   private final int depthOrLayers;
   private final int mipLevels;
   private final int usage;
   private final boolean owned;
   private boolean closed;

   GpuTexture(int glId, GpuFormat format, int width, int height, int depthOrLayers, int mipLevels, int usage, boolean owned) {
      this.glId = glId;
      this.format = format;
      this.width = width;
      this.height = height;
      this.depthOrLayers = depthOrLayers;
      this.mipLevels = mipLevels;
      this.usage = usage;
      this.owned = owned;
   }

   static GpuTexture createNew(GpuFormat format, int width, int height, int depthOrLayers, int mipLevels, int usage) {
      int glId = GL11.glGenTextures();
      GL11.glBindTexture(GL11.GL_TEXTURE_2D, glId);
      GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
      GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
      GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_CLAMP_TO_EDGE);
      GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_CLAMP_TO_EDGE);
      GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, format.glInternalFormat(), width, height, 0, format.glFormat(), format.glType(), 0L);
      if (mipLevels > 1) {
         GL30.glGenerateMipmap(GL11.GL_TEXTURE_2D);
      }
      GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
      return new GpuTexture(glId, format, width, height, depthOrLayers, mipLevels, usage, true);
   }

   static GpuTexture wrapExisting(int glId, GpuFormat format, int width, int height) {
      return new GpuTexture(glId, format, width, height, 1, 1, USAGE_TEXTURE_BINDING | USAGE_COLOR_ATTACHMENT, false);
   }

   public int glId() {
      return this.glId;
   }

   public GpuFormat getFormat() {
      return this.format;
   }

   public int getWidth(int mipLevel) {
      return Math.max(1, this.width >> mipLevel);
   }

   public int getHeight(int mipLevel) {
      return Math.max(1, this.height >> mipLevel);
   }

   public int getDepthOrLayers() {
      return this.depthOrLayers;
   }

   public int getMipLevels() {
      return this.mipLevels;
   }

   public boolean isClosed() {
      return this.closed;
   }

   public GpuTextureView getColorTextureView() {
      return new GpuTextureView(this, false);
   }

   public GpuTextureView getDepthTextureView() {
      return new GpuTextureView(this, true);
   }

   public GpuTextureView getTextureView() {
      return this.getColorTextureView();
   }

   public GpuSampler getSampler() {
      return new GpuSampler(FilterMode.LINEAR, GpuSampler.Wrap.CLAMP_TO_EDGE);
   }

   @Override
   public void close() {
      if (!this.closed) {
         this.closed = true;
         if (this.owned && this.glId != 0) {
            GL11.glDeleteTextures(this.glId);
         }
      }
   }
}
