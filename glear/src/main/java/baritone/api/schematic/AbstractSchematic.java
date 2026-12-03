package baritone.api.schematic;

public abstract class AbstractSchematic implements ISchematic {
   protected int x;
   protected int y;
   protected int z;

   @Override
   public int heightY() {
      return this.y;
   }

   public AbstractSchematic() {
      this(0, 0, 0);
   }

   @Override
   public int widthX() {
      return this.x;
   }

   public AbstractSchematic(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   @Override
   public int lengthZ() {
      return this.z;
   }
}
