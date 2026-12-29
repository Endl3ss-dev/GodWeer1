package sg.ec.compat;

import org.lwjgl.opengl.GL11;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.platform.CompareOp.
 * Значение ALWAYS_PASS в оригинальных пайплайнах glear означает «без теста глубины».
 */
public enum CompareOp {
   ALWAYS_FAIL(GL11.GL_NEVER),
   ALWAYS_PASS(GL11.GL_ALWAYS),
   LESS_THAN(GL11.GL_LESS),
   LESS_THAN_OR_EQUAL(GL11.GL_LEQUAL),
   EQUAL(GL11.GL_EQUAL),
   NOT_EQUAL(GL11.GL_NOTEQUAL),
   GREATER_THAN_OR_EQUAL(GL11.GL_GEQUAL),
   GREATER_THAN(GL11.GL_GREATER);

   private final int glFunc;

   CompareOp(int glFunc) {
      this.glFunc = glFunc;
   }

   public int glFunc() {
      return this.glFunc;
   }

   public boolean isAlwaysPass() {
      return this == ALWAYS_PASS;
   }
}
