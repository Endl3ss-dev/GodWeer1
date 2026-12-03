package baritone.api.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class VecUtils {
   public static Vec3 getBlockPosCenter(BlockPos var0) {
      return new Vec3((double)var0.getX() + 0.5, (double)var0.getY() + 0.5, (double)var0.getZ() + 0.5);
   }

   private VecUtils() {
   }

   public static double entityFlatDistanceToCenter(Entity var0, BlockPos var1) {
      return distanceToCenter(var1, var0.position().x, (double)var1.getY() + 0.5, var0.position().z);
   }

   public static double distanceToCenter(BlockPos var0, double var1, double var3, double var5) {
      double var7 = (double)var0.getX() + 0.5 - var1;
      double sx = (double)var0.getY() + 0.5 - var3;
      double sxx = (double)var0.getZ() + 0.5 - var5;
      return Math.sqrt(var7 * var7 + sx * sx + sxx * sxx);
   }

   public static double entityDistanceToCenter(Entity var0, BlockPos var1) {
      return distanceToCenter(var1, var0.position().x, var0.position().y, var0.position().z);
   }

   public static Vec3 calculateBlockCenter(Level var0, BlockPos var1) {
      if (var1 instanceof BetterBlockPos) {
         var1 = new BlockPos(var1.getX(), var1.getY(), var1.getZ());
      }

      BlockState var2 = var0.getBlockState(var1);
      VoxelShape sx = var2.getCollisionShape(var0, var1);
      if (sx.isEmpty()) {
         return getBlockPosCenter(var1);
      } else {
         double sxx = (sx.min(Axis.X) + sx.max(Axis.X)) / 2.0;
         double sxxx = (sx.min(Axis.Y) + sx.max(Axis.Y)) / 2.0;
         double sxxxx = (sx.min(Axis.Z) + sx.max(Axis.Z)) / 2.0;
         if (!Double.isNaN(sxx) && !Double.isNaN(sxxx) && !Double.isNaN(sxxxx)) {
            if (var2.getBlock() instanceof BaseFireBlock) {
               sxxx = 0.0;
            }

            return new Vec3((double)var1.getX() + sxx, (double)var1.getY() + sxxx, (double)var1.getZ() + sxxxx);
         } else {
            throw new IllegalStateException(var2 + " " + var1 + " " + sx);
         }
      }
   }
}
