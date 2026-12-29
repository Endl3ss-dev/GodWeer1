package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.buffers.Std140SizeCalculator.
 */
public final class Std140SizeCalculator {
   private int offset;

   private void align(int alignment) {
      this.offset = (this.offset + alignment - 1) & ~(alignment - 1);
   }

   public Std140SizeCalculator putFloat() {
      this.align(4);
      this.offset += 4;
      return this;
   }

   public Std140SizeCalculator putInt() {
      this.align(4);
      this.offset += 4;
      return this;
   }

   public Std140SizeCalculator putVec2() {
      this.align(8);
      this.offset += 8;
      return this;
   }

   public Std140SizeCalculator putVec3() {
      this.align(16);
      this.offset += 16;
      return this;
   }

   public Std140SizeCalculator putVec4() {
      this.align(16);
      this.offset += 16;
      return this;
   }

   public int get() {
      return this.offset;
   }
}
