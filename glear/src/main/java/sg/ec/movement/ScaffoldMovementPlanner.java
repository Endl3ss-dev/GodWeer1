// Adapted from LiquidBounce ScaffoldMovementPlanner.kt, (c) 2015-2026 CCBlueX, GPL-3.0-or-later.
package sg.ec.movement;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import sg.ec.MinecraftAccess;

/** Shared horizontal movement line for prediction and stabilization. */
final class ScaffoldMovementPlanner implements MinecraftAccess {
   private static final double[] OFFSETS = {.301, 0, -.301};
   private static final double EPSILON = .001;
   private static final double AREA_MARGIN = .02;
   private final BlockPos[] history = new BlockPos[4];
   private final Candidate[] candidates = new Candidate[9];
   private int cursor, count;
   private BlockPos previous;
   private float angle = Float.NaN;
   double dx, dz, nearestX, nearestZ, offsetX, offsetZ;

   ScaffoldMovementPlanner() {
      for (int i = 0; i < candidates.length; i++) candidates[i] = new Candidate();
   }

   private static final class Candidate {
      final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
      final Shapes.DoubleLineConsumer visitor = this::measure;
      double area, delta, distance;
      AABB box;

      void measure(double x0, double y0, double z0, double x1, double y1, double z1) {
         double x = Math.min(box.maxX, pos.getX() + x1) - Math.max(box.minX, pos.getX() + x0);
         double z = Math.min(box.maxZ, pos.getZ() + z1) - Math.max(box.minZ, pos.getZ() + z0);
         if (x <= 0 || z <= 0) return;
         double gap = Math.abs(box.minY - (pos.getY() + y1));
         if (gap + EPSILON < delta) {
            delta = gap;
            area = x * z;
         } else if (Math.abs(gap - delta) <= EPSILON) area += x * z;
      }

      boolean stable(Candidate best) {
         return delta <= best.delta + EPSILON && area + AREA_MARGIN >= best.area;
      }

      boolean better(Candidate other) {
         if (delta + EPSILON < other.delta) return true;
         if (other.delta + EPSILON < delta) return false;
         if (area > other.area + AREA_MARGIN) return true;
         if (area + AREA_MARGIN < other.area) return false;
         return distance < other.distance;
      }
   }

   private Candidate support(double x, double y, double z) {
      Candidate best = null, last = null, prior = null;
      int n = 0;
      for (double ox : OFFSETS) {
         next: for (double oz : OFFSETS) {
            Candidate c = candidates[n];
            c.pos.set(Mth.floor(x + ox), Mth.floor(y - 1), Mth.floor(z + oz));
            for (int i = 0; i < n; i++) if (c.pos.equals(candidates[i].pos)) continue next;
            var shape = MC.level.getBlockState(c.pos).getCollisionShape(MC.level, c.pos);
            if (shape.isEmpty()) continue;
            n++;
            c.box = MC.player.getBoundingBox();
            c.area = 0;
            c.delta = Double.POSITIVE_INFINITY;
            double ax = x - (c.pos.getX() + .5), az = z - (c.pos.getZ() + .5);
            c.distance = ax * ax + az * az;
            shape.forAllBoxes(c.visitor);
            if (best == null || c.better(best)) best = c;
            if (c.pos.equals(history[(cursor + 3) % 4])) last = c;
            if (c.pos.equals(previous)) prior = c;
         }
      }
      if (last != null && last.stable(best)) return last;
      return prior != null && prior.stable(best) ? prior : best;
   }

   boolean plan(double[] input) {
      if (input == null) return false;
      float yaw = (float)Math.toDegrees(Math.atan2(-input[0], input[1]));
      if (Float.isNaN(angle) || Math.abs(Mth.wrapDegrees(yaw - angle)) > 30) {
         angle = Mth.wrapDegrees((float)Math.rint(yaw / 45f) * 45f);
      }
      dx = -Math.sin(Math.toRadians(angle));
      dz = Math.cos(Math.toRadians(angle));
      double x = MC.player.getX(), z = MC.player.getZ();
      Candidate chosen = support(x, MC.player.getY(), z);
      if (chosen == null) {
         previous = null;
         return false;
      }
      if (!chosen.pos.equals(previous)) previous = chosen.pos.immutable();
      offsetX = x - (previous.getX() + .5);
      offsetZ = z - (previous.getZ() + .5);
      nearestX = x;
      nearestZ = z;
      if (count < 2) return true;
      BlockPos a = history[(cursor + 2) % 4], b = history[(cursor + 3) % 4];
      double u = b.getX() - a.getX(), v = b.getZ() - a.getZ(), h = b.getY() - a.getY();
      double length = Math.sqrt(u*u + h*h + v*v);
      if (length == 0 || (dx*u + dz*v) / length < .5) return true;
      double mx = a.getX() + .5 + u/2, mz = a.getZ() + .5 + v/2;
      double t = ((x-mx)*u + (z-mz)*v + (MC.player.getY()-a.getY()-h/2)*h) / (length*length);
      double along = (x-mx-t*u)*dx + (z-mz-t*v)*dz;
      nearestX = mx + t*u + along*dx;
      nearestZ = mz + t*v + along*dz;
      return true;
   }

   void placed(BlockPos pos) {
      if (pos.equals(history[(cursor + 3) % 4])) return;
      history[cursor] = pos.immutable();
      cursor = (cursor + 1) % 4;
      count = Math.min(count + 1, 4);
   }

   void reset() {
      java.util.Arrays.fill(history, null);
      previous = null;
      cursor = count = 0;
      angle = Float.NaN;
   }
}
