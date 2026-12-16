// Adapted from LiquidBounce FaceTargetPositionFactory.kt and TargetFinding.kt.
// Copyright (c) 2015-2026 CCBlueX, GPL-3.0-or-later.
package sg.ec.movement;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import sg.ec.MinecraftAccess;
import sg.ec.ModeSetting;

/** Reusable shape visitor. Coordinates are world-relative throughout. */
final class ScaffoldFaceTarget implements MinecraftAccess {
   private final Shapes.DoubleLineConsumer visitor = this::visit;
   private BlockPos block;
   private Direction face;
   private Vec3 eye, ray, best;
   private ModeSetting mode;
   private ScaffoldMovementPlanner line;
   private boolean moving;
   private double minX, minY, minZ, maxX, maxY, maxZ, score;
   double minPlacementY;

   Vec3 select(BlockPos block, Direction face, Vec3 eye, ModeSetting mode, boolean moving, ScaffoldMovementPlanner line, float yaw, float pitch) {
      this.block = block;
      this.face = face;
      this.eye = eye;
      this.mode = mode;
      this.moving = moving;
      this.line = line;
      ray = Vec3.directionFromRotation(pitch, yaw);
      best = null;
      score = -1;
      MC.level.getBlockState(block).getShape(MC.level, block).forAllBoxes(visitor);
      return best;
   }

   private void visit(double x0, double y0, double z0, double x1, double y1, double z1) {
      switch (face) {
         case EAST -> x0 = x1;
         case WEST -> x1 = x0;
         case UP -> y0 = y1;
         case DOWN -> y1 = y0;
         case NORTH -> z1 = z0;
         case SOUTH -> z0 = z1;
      }
      double lower = y0 + block.getY();
      if (y1 >= .9 && y0 < .6) y0 = .6;
      double trim = mode == null || mode.is("Center") ? 0 : .15;
      minX = block.getX() + x0 + trim * (x1-x0);
      maxX = block.getX() + x1 - trim * (x1-x0);
      minY = block.getY() + y0 + trim * (y1-y0);
      maxY = block.getY() + y1 - trim * (y1-y0);
      minZ = block.getZ() + z0 + trim * (z1-z0);
      maxZ = block.getZ() + z1 - trim * (z1-z0);
      Vec3 point = choose();
      double distance = switch (face) {
         case UP, DOWN -> Math.abs(y0-.5);
         case WEST, EAST -> Math.abs(x0-.5);
         case NORTH, SOUTH -> Math.abs(z0-.5);
      };
      if (distance > score || distance == score && point.y > best.y) {
         score = distance;
         best = point;
         minPlacementY = lower;
      }
   }

   private Vec3 choose() {
      if (mode == null || mode.is("Center")) return new Vec3((minX+maxX)/2, (minY+maxY)/2, (minZ+maxZ)/2);
      if (mode.is("Random")) {
         var rng = ThreadLocalRandom.current();
         return new Vec3(minX + rng.nextDouble()*(maxX-minX), minY + rng.nextDouble()*(maxY-minY), minZ + rng.nextDouble()*(maxZ-minZ));
      }
      if (mode.is("Stabilized") && line != null) cropToLine();
      if (moving && mode.is("EdgePoint")) {
         return new Vec3(furthest(minX, maxX, MC.player.getX()), furthest(minY, maxY, MC.player.getY()),
            furthest(minZ, maxZ, MC.player.getZ()));
      }
      if (moving && (mode.is("ReverseYaw") || mode.is("DiagonalYaw") || mode.is("AngleYaw"))) {
         float angle = mode.is("ReverseYaw") ? 180 : mode.is("DiagonalYaw") ? 75 : 45;
         float yaw = MC.player.getYRot();
         Vec3 high = intersectYaw(yaw + angle), low = intersectYaw(yaw - angle);
         double a = error(high, yaw + angle), b = error(low, yaw - angle);
         if (Math.min(a,b) <= 5) return a < b ? high : low;
      }
      return nearestPoint();
   }

   private static double furthest(double low, double high, double origin) {
      return Math.abs(low-origin) >= Math.abs(high-origin) ? low : high;
   }

   private void cropToLine() {
      double t;
      if (minX == maxX && Math.abs(line.dx) > 1e-8) t = (minX-eye.x)/line.dx;
      else if (minZ == maxZ && Math.abs(line.dz) > 1e-8) t = (minZ-eye.z)/line.dz;
      else return;
      double x = MC.player.getX(), z = MC.player.getZ();
      double length = Math.hypot(x-line.nearestX, z-line.nearestZ);
      if (length < 1e-8) return;
      double ax = eye.x + line.dx*t, az = eye.z + line.dz*t;
      double bx = x + 2*(x-line.nearestX)/length, bz = z + 2*(z-line.nearestZ)/length;
      double x0 = Math.max(minX, Math.min(ax,bx)), x1 = Math.min(maxX, Math.max(ax,bx));
      double z0 = Math.max(minZ, Math.min(az,bz)), z1 = Math.min(maxZ, Math.max(az,bz));
      double y0 = Math.max(minY, MC.player.getY()-2), y1 = Math.min(maxY, MC.player.getY()+1);
      if (x1 < x0 || z1 < z0 || (x1-x0+z1-z0)*(y1-y0) < .0001) return;
      minX=x0; maxX=x1; minY=y0; maxY=y1; minZ=z0; maxZ=z1;
   }

   private double error(Vec3 p, float yaw) {
      if (p == null) return Double.POSITIVE_INFINITY;
      return Math.abs(Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(eye.x-p.x, p.z-eye.z))-yaw));
   }

   // Clip a vertical yaw plane to the face in horizontal projection.
   private Vec3 intersectYaw(float yaw) {
      double x = -Math.sin(Math.toRadians(yaw)), z = Math.cos(Math.toRadians(yaw));
      double start = 0, end = Double.POSITIVE_INFINITY;
      if (Math.abs(x) < 1e-9) {
         if (eye.x < minX || eye.x > maxX) return null;
      } else {
         double a = (minX-eye.x)/x, b = (maxX-eye.x)/x;
         start = Math.max(start, Math.min(a,b));
         end = Math.min(end, Math.max(a,b));
      }
      if (Math.abs(z) < 1e-9) {
         if (eye.z < minZ || eye.z > maxZ) return null;
      } else {
         double a = (minZ-eye.z)/z, b = (maxZ-eye.z)/z;
         start = Math.max(start, Math.min(a,b));
         end = Math.min(end, Math.max(a,b));
      }
      if (end < start) return null;
      double t = start == 0 ? end : start;
      return new Vec3(eye.x+x*t, minY, eye.z+z*t);
   }

   // Squared distance from an infinite line to a rectangle is convex in t.
   // Its minimum is bounded by the projections of the two extreme corners.
   private Vec3 nearestPoint() {
      double center = ((minX+maxX)*.5-eye.x)*ray.x + ((minY+maxY)*.5-eye.y)*ray.y + ((minZ+maxZ)*.5-eye.z)*ray.z;
      double radius = (Math.abs(ray.x)*(maxX-minX)+Math.abs(ray.y)*(maxY-minY)+Math.abs(ray.z)*(maxZ-minZ))*.5;
      double a = center-radius, b = center+radius;
      for (int i=0; i<32 && b-a>1e-8; i++) {
         double t = (a+b)*.5;
         double x = eye.x+t*ray.x, y = eye.y+t*ray.y, z = eye.z+t*ray.z;
         double derivative = (x-Mth.clamp(x,minX,maxX))*ray.x + (y-Mth.clamp(y,minY,maxY))*ray.y
            + (z-Mth.clamp(z,minZ,maxZ))*ray.z;
         if (derivative < 0) a=t;
         else b=t;
      }
      double t = (a+b)*.5;
      return new Vec3(Mth.clamp(eye.x+t*ray.x,minX,maxX), Mth.clamp(eye.y+t*ray.y,minY,maxY), Mth.clamp(eye.z+t*ray.z,minZ,maxZ));
   }
}
