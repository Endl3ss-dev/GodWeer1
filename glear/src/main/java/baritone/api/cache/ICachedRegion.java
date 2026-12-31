package baritone.api.cache;

public interface ICachedRegion extends IBlockTypeAccess {
   int getZ();

   boolean isCached(int var1, int var2);

   int getX();
}
