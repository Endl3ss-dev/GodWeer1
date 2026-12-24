package sg.ec.render;

/** Run without Minecraft, Gradle or third-party libraries; see tests/run-aura-geometry.sh. */
public final class AuraGeometryHarness {
   private static long checks;

   public static void main(String[] args) {
      AuraGeometry geometry = new AuraGeometry();
      for (float strength : new float[]{0.0F, 0.5F, 1.0F, -100.0F, 100.0F, Float.NaN, Float.POSITIVE_INFINITY}) {
         for (int frame = 0; frame < 360; frame++) {
            verify(geometry, frame * 0.173, strength);
         }
      }
      verify(geometry, Double.NaN, Float.NaN);
      verify(geometry, 1.0E9, 1.0F);
      geometry.update(0.0, 0.0F);
      for (int ring = 0; ring < AuraGeometry.RINGS; ring++) {
         near(Math.hypot(geometry.x(ring, 37, 0), geometry.z(ring, 37, 0)), AuraGeometry.radius(ring), 2.0E-7, "zero strength circle");
      }
      geometry.update(2.0, 1.0F);
      float previous = geometry.x(0, 19, 0);
      geometry.update(2.00001, 1.0F);
      check(Math.abs(previous - geometry.x(0, 19, 0)) < 0.00001, "continuous time");
      geometry.update(3.0, 1.0F);
      float innerWave = geometry.x(0, 0, 0) - AuraGeometry.radius(0);
      float outerWave = geometry.x(2, 0, 0) - AuraGeometry.radius(2);
      check(Math.abs(innerWave - outerWave) > 0.001, "independent rings");
      System.out.println("PASS AuraGeometry: " + checks + " checks; 3 rings, closure, symmetry, normal width, bounds, winding, no overlap, animation, invalid settings");
   }

   private static void verify(AuraGeometry geometry, double time, float strength) {
      geometry.update(time, strength);
      for (int ring = 0; ring < AuraGeometry.RINGS; ring++) {
         float extent = AuraGeometry.CORE_HALF_WIDTH + AuraGeometry.glowWidth(ring);
         near(geometry.x(ring, 0, extent), geometry.x(ring, AuraGeometry.SEGMENTS, extent), 0, "closed x");
         near(geometry.z(ring, 0, extent), geometry.z(ring, AuraGeometry.SEGMENTS, extent), 0, "closed z");
         for (int point = 0; point < AuraGeometry.SEGMENTS; point++) {
            double radius = Math.hypot(geometry.x(ring, point, 0), geometry.z(ring, point, 0));
            check(Math.abs(radius - AuraGeometry.radius(ring)) <= AuraGeometry.MAX_WAVE + 2.0E-7, "bounded wave");
            int opposite = (point + AuraGeometry.SEGMENTS / 2) % AuraGeometry.SEGMENTS;
            near(geometry.x(ring, point, 0), -geometry.x(ring, opposite, 0), 2.0E-7, "centred x");
            near(geometry.z(ring, point, 0), -geometry.z(ring, opposite, 0), 2.0E-7, "centred z");
            double width = Math.hypot(
               geometry.x(ring, point, AuraGeometry.CORE_HALF_WIDTH) - geometry.x(ring, point, -AuraGeometry.CORE_HALF_WIDTH),
               geometry.z(ring, point, AuraGeometry.CORE_HALF_WIDTH) - geometry.z(ring, point, -AuraGeometry.CORE_HALF_WIDTH)
            );
            near(width, 2 * AuraGeometry.CORE_HALF_WIDTH, 3.0E-7, "equal solid width");
            check(upward(geometry, ring, point, -extent, -AuraGeometry.CORE_HALF_WIDTH), "inner glow winding");
            check(upward(geometry, ring, point, -AuraGeometry.CORE_HALF_WIDTH, AuraGeometry.CORE_HALF_WIDTH), "core winding");
            check(upward(geometry, ring, point, AuraGeometry.CORE_HALF_WIDTH, extent), "outer glow winding");
            for (float side : new float[]{-extent, extent}) {
               double glowRadius = Math.hypot(geometry.x(ring, point, side), geometry.z(ring, point, side));
               check(Double.isFinite(glowRadius), "finite geometry");
               check(glowRadius >= AuraGeometry.radius(ring) - AuraGeometry.MAX_WAVE - extent - 2.0E-7, "inner envelope");
               check(glowRadius <= AuraGeometry.radius(ring) + AuraGeometry.MAX_WAVE + extent + 2.0E-7, "outer envelope");
            }
         }
         if (ring > 0) {
            float priorExtent = AuraGeometry.CORE_HALF_WIDTH + AuraGeometry.glowWidth(ring - 1);
            // Globally disjoint envelopes, not just vertices at matching angles.
            check(AuraGeometry.radius(ring - 1) + AuraGeometry.MAX_WAVE + priorExtent
               < AuraGeometry.radius(ring) - AuraGeometry.MAX_WAVE - extent, "no overlap at any phase");
            check(AuraGeometry.glowWidth(ring - 1) < AuraGeometry.glowWidth(ring), "glow narrows towards centre");
         }
      }
   }

   private static boolean upward(AuraGeometry g, int ring, int point, float inner, float outer) {
      double ax = g.x(ring, point, inner), az = g.z(ring, point, inner);
      double bx = g.x(ring, point + 1, inner), bz = g.z(ring, point + 1, inner);
      double cx = g.x(ring, point + 1, outer), cz = g.z(ring, point + 1, outer);
      double dx = g.x(ring, point, outer), dz = g.z(ring, point, outer);
      return (bz - az) * (cx - ax) - (bx - ax) * (cz - az) > 0
         && (cz - az) * (dx - ax) - (cx - ax) * (dz - az) > 0;
   }

   private static void near(double actual, double expected, double tolerance, String label) {
      check(Math.abs(actual - expected) <= tolerance, label + ": " + actual + " != " + expected);
   }

   private static void check(boolean condition, String label) {
      checks++;
      if (!condition) throw new AssertionError(label);
   }
}
