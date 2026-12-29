package sg.ec.compat;

import org.lwjgl.opengl.GL11;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.IndexType.
 */
public enum IndexType {
   SHORT(GL11.GL_UNSIGNED_SHORT, 2),
   INT(GL11.GL_UNSIGNED_INT, 4);

   private final int glType;
   private final int bytes;

   IndexType(int glType, int bytes) {
      this.glType = glType;
      this.bytes = bytes;
   }

   public int glType() {
      return this.glType;
   }

   public int bytes() {
      return this.bytes;
   }

   public static int valueSize() {
      return 4;
   }

   public static IndexType least(int indexCount) {
      return indexCount > 0xFFFF ? INT : SHORT;
   }
}
