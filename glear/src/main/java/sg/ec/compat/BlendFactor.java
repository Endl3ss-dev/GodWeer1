package sg.ec.compat;

import org.lwjgl.opengl.GL11;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.platform.BlendFactor.
 */
public enum BlendFactor {
   ZERO(GL11.GL_ZERO),
   ONE(GL11.GL_ONE),
   SRC_ALPHA(GL11.GL_SRC_ALPHA),
   DST_ALPHA(GL11.GL_DST_ALPHA),
   ONE_MINUS_SRC_ALPHA(GL11.GL_ONE_MINUS_SRC_ALPHA),
   ONE_MINUS_DST_ALPHA(GL11.GL_ONE_MINUS_DST_ALPHA),
   SRC_COLOR(GL11.GL_SRC_COLOR),
   DST_COLOR(GL11.GL_DST_COLOR),
   ONE_MINUS_SRC_COLOR(GL11.GL_ONE_MINUS_SRC_COLOR),
   ONE_MINUS_DST_COLOR(GL11.GL_ONE_MINUS_DST_COLOR),
   SRC_ALPHA_SATURATE(GL11.GL_SRC_ALPHA_SATURATE),
   CONSTANT_COLOR(GL11.GL_CONSTANT_COLOR),
   ONE_MINUS_CONSTANT_COLOR(GL11.GL_ONE_MINUS_CONSTANT_COLOR),
   SRC1_ALPHA(GL30_SRC1_ALPHA),
   ONE_MINUS_SRC1_ALPHA(GL30_ONE_MINUS_SRC1_ALPHA),
   SRC1_COLOR(GL30_SRC1_COLOR),
   ONE_MINUS_SRC1_COLOR(GL30_ONE_MINUS_SRC1_COLOR);

   private static final int GL30_SRC1_ALPHA = 0x8589;
   private static final int GL30_ONE_MINUS_SRC1_ALPHA = 0x88FB;
   private static final int GL30_SRC1_COLOR = 0x88F9;
   private static final int GL30_ONE_MINUS_SRC1_COLOR = 0x88FA;

   private final int glFactor;

   BlendFactor(int glFactor) {
      this.glFactor = glFactor;
   }

   public int glFactor() {
      return this.glFactor;
   }
}
