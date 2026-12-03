package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
public final class SupportSurfaceGeometry {
   private static final double НтЗ = 1.0E-4;
   private static final double НтН = 0.3;
   private static final double НтЩ = 0.3;
   private static final double Нта = 0.3;
   private static final double Нтс = 0.3;
   private static final double Нтх = 0.15;

   private SupportSurfaceGeometry() {
   }

   static BlockPos supportBlock(Vec3 position) {
      return new BlockPos((int)Math.floor(position.x), (int)Math.ceil(position.y - 1.0E-4), (int)Math.floor(position.z));
   }

   static Vec3 projectOnShape(Vec3 position, VoxelShape shape) {
      double highest = Double.NEGATIVE_INFINITY;
      int blockX = (int)Math.floor(position.x);
      int blockZ = (int)Math.floor(position.z);

      for (AABB box : shape.toAabbs()) {
         if (box.maxX > position.x - (double)blockX - 0.3
            && box.minX < position.x - (double)blockX + 0.3
            && box.maxZ > position.z - (double)blockZ - 0.3
            && box.minZ < position.z - (double)blockZ + 0.3) {
            highest = Math.max(highest, box.maxY);
         }
      }

      return Double.isFinite(highest) ? new Vec3(position.x, position.y - 1.0 + highest, position.z) : null;
   }

   static boolean isNear(Vec3 position, Vec3 support, double radius) {
      return support != null && position.subtract(support).horizontalDistanceSqr() <= radius * radius && Math.abs(position.y - support.y) <= 0.15;
   }
}
