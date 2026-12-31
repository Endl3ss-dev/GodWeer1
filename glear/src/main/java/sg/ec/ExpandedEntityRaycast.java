package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.Predicate;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class ExpandedEntityRaycast {
   private static final double X_INFLATION = 1.5;
   private static final double Y_INFLATION = 1.5;
   private static final double Z_INFLATION = 1.5;

   public static AABB expandedBounds(AABB bounds) {
      return bounds.inflate(bounds.getXsize() * 1.5, bounds.getYsize() * 1.5, bounds.getZsize() * 1.5);
   }

   public static EntityHitResult trace(Entity source, double range, Predicate<Entity> filter) {
      Vec3 start = source.getEyePosition();
      Vec3 end = start.add(source.getLookAngle().scale(range));
      Level level = source.level();
      BlockHitResult blockHit = level.clip(new ClipContext(start, end, Block.COLLIDER, Fluid.NONE, source));
      if (blockHit.getType() != Type.MISS) {
         end = blockHit.getLocation();
      }

      EntityHitResult nearestHit = null;
      double nearestDistanceSquared = Double.POSITIVE_INFINITY;

      for (Entity entity : level.getEntities(source, new AABB(start, start).inflate(range), filter)) {
         AABB bounds = entity.getBoundingBox();
         AABB expanded = expandedBounds(bounds);
         Vec3 intersection = expanded.contains(start) ? start : (Vec3)expanded.clip(start, end).orElse(null);
         if (intersection != null) {
            Vec3 closestPoint = new Vec3(
               Math.clamp(intersection.x, bounds.minX, bounds.maxX),
               Math.clamp(intersection.y, bounds.minY, bounds.maxY),
               Math.clamp(intersection.z, bounds.minZ, bounds.maxZ)
            );
            if (!(start.distanceToSqr(closestPoint) > range * range)
               && level.clip(new ClipContext(start, closestPoint, Block.COLLIDER, Fluid.NONE, source)).getType() == Type.MISS) {
               double distanceSquared = intersection.distanceToSqr(start);
               if (distanceSquared < nearestDistanceSquared) {
                  nearestHit = new EntityHitResult(entity, intersection);
                  nearestDistanceSquared = distanceSquared;
               }
            }
         }
      }

      return nearestHit;
   }

   private ExpandedEntityRaycast() {
   }
}
