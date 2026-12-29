package sg.ec.compat;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.GpuFormat.
 * Хранит GL internal format + компоненты для создания текстур.
 */
public enum GpuFormat {
   R8_UNORM(GL30.GL_R8, 1, GL11.GL_RED, GL11.GL_UNSIGNED_BYTE),
   RG8_UNORM(GL30.GL_RG8, 2, GL30.GL_RG, GL11.GL_UNSIGNED_BYTE),
   RG16_SINT(GL30.GL_RG16I, 2, GL30.GL_RG_INTEGER, GL11.GL_SHORT),
   RG16_FLOAT(GL30.GL_RG16F, 2, GL30.GL_RG, GL11.GL_FLOAT),
   RG32_FLOAT(GL30.GL_RG32F, 2, GL30.GL_RG, GL11.GL_FLOAT),
   RGB8_UNORM(GL30.GL_RGB8, 3, GL11.GL_RGB, GL11.GL_UNSIGNED_BYTE),
   RGBA8_UNORM(GL30.GL_RGBA8, 4, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE),
   RGBA16_FLOAT(GL30.GL_RGBA16F, 4, GL11.GL_RGBA, GL11.GL_FLOAT),
   RGBA32_FLOAT(GL30.GL_RGBA32F, 4, GL11.GL_RGBA, GL11.GL_FLOAT),
   RGB32_FLOAT(GL30.GL_RGB32F, 3, GL11.GL_RGB, GL11.GL_FLOAT),
   RGB16_FLOAT(GL30.GL_RGB16F, 3, GL11.GL_RGB, GL11.GL_FLOAT),
   DEPTH_COMPONENT32F(GL30.GL_DEPTH_COMPONENT32F, 1, GL11.GL_DEPTH_COMPONENT, GL11.GL_FLOAT),
   D32_FLOAT(GL30.GL_DEPTH_COMPONENT32F, 1, GL11.GL_DEPTH_COMPONENT, GL11.GL_FLOAT);

   private final int glInternalFormat;
   private final int components;
   private final int glFormat;
   private final int glType;

   GpuFormat(int glInternalFormat, int components, int glFormat, int glType) {
      this.glInternalFormat = glInternalFormat;
      this.components = components;
      this.glFormat = glFormat;
      this.glType = glType;
   }

   public int glInternalFormat() {
      return this.glInternalFormat;
   }

   public int components() {
      return this.components;
   }

   public int glFormat() {
      return this.glFormat;
   }

   public int glType() {
      return this.glType;
   }

   public boolean isDepth() {
      return this == DEPTH_COMPONENT32F || this == D32_FLOAT;
   }
}
