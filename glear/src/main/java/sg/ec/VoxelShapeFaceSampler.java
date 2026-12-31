package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class VoxelShapeFaceSampler {
   private static final double[][] FACE_SAMPLE_OFFSETS = new double[][]{{0.5, 0.5}, {0.25, 0.5}, {0.75, 0.5}, {0.5, 0.25}, {0.5, 0.75}};
   private static final double Щф5 = 0.1;
   private static final double Щфэ = 0.1;
   private static final double Щф2 = 0.1;
   private static final double Щф6 = 1.0E-7;
   private static final double Щф8 = 1.0E-7;
   private static final double Щфю = 1.0E-7;
   private static final double Щфм = 1.0E-7;
   private static final double Щфь = 1.0E-7;
   private static final double Щфи = 1.0E-7;
   private static final double Щфе = 1.0E-10;
   private static final double ЩфМ = 0.001;
   private static final double Щфч = 1.0E-6;
   private static final double Щфп = 0.5;
   private static final double ЩфЫ = 0.5;
   private static final double Щф诶 = 0.25;
   private static final double ЩфБ = 0.5;
   private static final double Щф西 = 0.75;
   private static final double ЩфК = 0.5;
   private static final double Щф弟 = 0.5;
   private static final double ЩфО = 0.25;
   private static final double ЩфВ = 0.5;
   private static final double ЩфЬ = 0.75;

   private VoxelShapeFaceSampler() {
   }

   public static BlockPlacementHit sampleFace(VoxelShape shape, BlockPos position, Direction face, Vec3 eye, double reach) {
      if (shape.isEmpty()) {
         return null;
      } else {
         AABB var6 = shape.bounds().move(position);
         if (var6.contains(eye)) {
            Vec3 var7 = eye.add((double)(-face.getStepX()) * 0.1, (double)(-face.getStepY()) * 0.1, (double)(-face.getStepZ()) * 0.1);
            BlockHitResult var8 = shape.clip(eye, var7, position);
            if (var8 != null && var8.isInside() && var8.getDirection() == face && eye.distanceToSqr(var8.getLocation()) <= reach * reach) {
               return new BlockPlacementHit(position.immutable(), face, var8.getLocation(), true);
            }
         }
         boolean var18 = switch (face) {
            case UP -> eye.y >= var6.maxY - 1.0E-7;
            case DOWN -> eye.y <= var6.minY + 1.0E-7;
            case EAST -> eye.x >= var6.maxX - 1.0E-7;
            case WEST -> eye.x <= var6.minX + 1.0E-7;
            case SOUTH -> eye.z >= var6.maxZ - 1.0E-7;
            case NORTH -> eye.z <= var6.minZ + 1.0E-7;
            default -> throw new MatchException(null, null);
         };
         if (!var6.contains(eye) && !var18) {
            return null;
         } else {
            for (AABB var9 : shape.toAabbs()) {
               AABB var10 = var9.move(position);

               for (double[] var14 : FACE_SAMPLE_OFFSETS) {
                  Vec3 var15 = switch (face) {
                     case UP -> new Vec3(Mth.lerp(var14[0], var10.minX, var10.maxX), var10.maxY, Mth.lerp(var14[1], var10.minZ, var10.maxZ));
                     case DOWN -> new Vec3(Mth.lerp(var14[0], var10.minX, var10.maxX), var10.minY, Mth.lerp(var14[1], var10.minZ, var10.maxZ));
                     case EAST -> new Vec3(var10.maxX, Mth.lerp(var14[1], var10.minY, var10.maxY), Mth.lerp(var14[0], var10.minZ, var10.maxZ));
                     case WEST -> new Vec3(var10.minX, Mth.lerp(var14[1], var10.minY, var10.maxY), Mth.lerp(var14[0], var10.minZ, var10.maxZ));
                     case SOUTH -> new Vec3(Mth.lerp(var14[0], var10.minX, var10.maxX), Mth.lerp(var14[1], var10.minY, var10.maxY), var10.maxZ);
                     case NORTH -> new Vec3(Mth.lerp(var14[0], var10.minX, var10.maxX), Mth.lerp(var14[1], var10.minY, var10.maxY), var10.minZ);
                     default -> throw new MatchException(null, null);
                  };
                  Vec3 var16 = var15.subtract(eye);
                  if (!(var16.lengthSqr() < 1.0E-10) && !(var16.lengthSqr() > reach * reach)) {
                     BlockHitResult var17 = shape.clip(eye, var15.add(var16.normalize().scale(0.001)), position);
                     if (var17 != null
                        && var17.getDirection() == face
                        && !(eye.distanceToSqr(var17.getLocation()) > reach * reach)
                        && (var17.isInside() || !(var17.getLocation().distanceToSqr(var15) > 1.0E-6))) {
                        return new BlockPlacementHit(position.immutable(), face, var17.getLocation(), var17.isInside());
                     }
                  }
               }
            }

            return null;
         }
      }
   }
}
