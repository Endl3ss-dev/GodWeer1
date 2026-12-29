package sg.ec.compat;

import org.lwjgl.opengl.GL11;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.platform.PolygonMode.
 */
public enum PolygonMode {
   POINT(GL11.GL_POINT),
   WIREFRAME(GL11.GL_LINE),
   FILL(GL11.GL_FILL);

   private final int glMode;

   PolygonMode(int glMode) {
      this.glMode = glMode;
   }

   public int glMode() {
      return this.glMode;
   }
}
