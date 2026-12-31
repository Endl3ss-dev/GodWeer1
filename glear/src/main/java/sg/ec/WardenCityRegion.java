package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

public final class WardenCityRegion implements MinecraftAccess {
   public static final int с8 = -2070;
   public static final int сю = 0;
   public static final int см = 0;
   public static final int сь = 0;
   public static final int си = 0;
   public static final int се = 0;
   private static final String OVERWORLD_ID = new String("minecraft:overworld");
   private static final double CONTAINS_MIN_X = -2070.0;
   private static final double CONTAINS_MAX_X = -1921.0;
   private static final double CONTAINS_MIN_Z = -2076.0;
   private static final double CONTAINS_MAX_Z = -1929.0;
   private static final double BOUNDS_MIN_X = -2070.0;
   private static final double BOUNDS_MIN_Z = -2076.0;
   private static final double BOUNDS_MAX_X = -1921.0;
   private static final double BOUNDS_MAX_Z = -1929.0;
   private static final double MIN_X_MARGIN = 10.0;
   private static final double MAX_X_MARGIN = 10.0;
   private static final double MIN_Z_MARGIN = 10.0;
   private static final double MAX_Z_MARGIN = 10.0;

   public static boolean containsXZ(double x, double z) {
      return x >= -2070.0 && x <= -1921.0 && z >= -2076.0 && z <= -1929.0;
   }

   public static boolean isOverworld(Level level) {
      return level != null && level.dimension().identifier().toString().equals(OVERWORLD_ID);
   }

   private WardenCityRegion() {
   }

   public static int clampX(int x, AABB bounds) {
      return bounds == null ? x : (int)Math.max(bounds.minX + 10.0, Math.min(bounds.maxX - 10.0, (double)x));
   }

   public static int clampZ(int z, AABB bounds) {
      return bounds == null ? z : (int)Math.max(bounds.minZ + 10.0, Math.min(bounds.maxZ - 10.0, (double)z));
   }

   public static AABB boundsAtY(int y) {
      return new AABB(-2070.0, (double)y, -2076.0, -1921.0, (double)y, -1929.0);
   }

   public static boolean isPlayerInside() {
      return MC.player != null && MC.level != null && isOverworld(MC.level) && containsXZ(MC.player.getX(), MC.player.getZ());
   }

   public static boolean containsChestPosition(BlockPos position) {
      return position.getY() >= -60
         && position.getY() <= -35
         && position.getX() >= -2070
         && position.getX() <= -1921
         && position.getZ() >= -2076
         && position.getZ() <= -1929;
   }
}
