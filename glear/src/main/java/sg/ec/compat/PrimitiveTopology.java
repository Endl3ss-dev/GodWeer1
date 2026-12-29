package sg.ec.compat;

import org.lwjgl.opengl.GL11;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.PrimitiveTopology.
 */
public enum PrimitiveTopology {
   POINTS(GL11.GL_POINTS),
   LINES(GL11.GL_LINES),
   LINE_STRIP(GL11.GL_LINE_STRIP),
   TRIANGLES(GL11.GL_TRIANGLES),
   TRIANGLE_STRIP(GL11.GL_TRIANGLE_STRIP),
   TRIANGLE_FAN(GL11.GL_TRIANGLE_FAN),
   QUADS(GL11.GL_TRIANGLES),
   DEBUG_LINES(GL11.GL_LINES);

   private final int glMode;

   PrimitiveTopology(int glMode) {
      this.glMode = glMode;
   }

   public int glMode() {
      return this.glMode;
   }

   public int indexCount(int vertexCount) {
      return switch (this) {
         case QUADS -> vertexCount / 4 * 6;
         case TRIANGLES, LINES, POINTS, DEBUG_LINES -> vertexCount;
         case TRIANGLE_STRIP, TRIANGLE_FAN, LINE_STRIP -> Math.max(0, vertexCount - 2) * 3;
         default -> vertexCount;
      };
   }

   public boolean requiresIndexGeneration() {
      return this == QUADS;
   }
}
