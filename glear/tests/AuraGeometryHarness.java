package sg.ec.render;

/** Run without Minecraft, Gradle or third-party libraries; see tests/run-aura-geometry.sh. */
public final class AuraGeometryHarness {
   private static long checks;

   public static void main(String[] args) {
      AuraGeometry geometry = new AuraGeometry();
      near(AuraGeometry.MAX_SPACING, 0.35, 1E-7, "new spacing cap");
      near(AuraGeometry.MIN_SPACING, 0.20, 1E-7, "tight spacing");
      for (float strength : new float[]{0.0F, 0.5F, 1.0F, -100.0F, 100.0F, Float.NaN, Float.POSITIVE_INFINITY}) {
         for (int frame = 0; frame < 360; frame++) {
            verify(geometry, frame * 0.173, strength, AuraGeometry.DEFAULT_SPACING, AuraGeometry.DEFAULT_GLOW);
         }
      }
      verify(geometry, Double.NaN, Float.NaN, Float.NaN, Float.NaN);
      verify(geometry, 1.0E9, 1.0F, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
      for (float spacing : new float[]{-100.0F, 0.20F, 0.35F, 0.40F, 0.80F, 100.0F, Float.NaN}) {
         for (int frame = 0; frame < 360; frame++) verify(geometry, frame * 0.173, 1.0F, spacing, 3.0F);
      }
      geometry.update(0, 1, 0.8F, 1);
      near(geometry.radius(2) - geometry.radius(1), 0.35, 2E-7, "legacy setting capped");
      near(geometry.waveLimit(), 0.075, 1E-7, "original full waves");
      float[] oldWidths = {0.025F, 0.040F, 0.055F};
      int[] oldAlpha = {72, 36, 10, 0};
      for (int step = 0; step <= 40; step++) {
         float glow = 1.0F + step * 0.05F;
         for (int i = 20; i <= 35; i++) {
            verify(geometry, i + step * 0.37, 1, i / 100.0F, glow);
            check(geometry.waveLimit() > 0.01F, "waves still active");
            for (int ring = 0; ring < 3; ring++) {
               near(geometry.glowWidth(ring), oldWidths[ring] * (1 + 0.2 * (glow - 1)), 1E-7, "halo width");
            }
            for (int stop = 0; stop < 4; stop++) {
               check(geometry.glowAlpha(stop) == Math.round(oldAlpha[stop] * glow), "glow alpha");
            }
         }
      }
      for (float spacing = 0.20F; spacing < 0.355F; spacing += 0.01F) {
         verify(geometry, 17.0, 1.0F, spacing, 3.0F);
         near(geometry.radius(2) - geometry.radius(1), spacing, 2.0E-7, "slider sets outer gap");
         near(geometry.radius(1) - geometry.radius(0), spacing * 0.70F, 2.0E-7, "inner gap is 70 percent");
         check(geometry.radius(1) - geometry.radius(0) < geometry.radius(2) - geometry.radius(1), "gaps decrease towards centre");
      }
      geometry.update(0.0, 0.0F, AuraGeometry.DEFAULT_SPACING, AuraGeometry.DEFAULT_GLOW);
      for (int ring = 0; ring < AuraGeometry.RINGS; ring++) {
         near(Math.hypot(geometry.x(ring, 37, 0), geometry.z(ring, 37, 0)), geometry.radius(ring), 2.0E-7, "zero strength circle");
      }
      geometry.update(2.0, 1.0F, AuraGeometry.DEFAULT_SPACING, AuraGeometry.DEFAULT_GLOW);
      float previous = geometry.x(0, 19, 0);
      geometry.update(2.00001, 1.0F, AuraGeometry.DEFAULT_SPACING, AuraGeometry.DEFAULT_GLOW);
      check(Math.abs(previous - geometry.x(0, 19, 0)) < 0.00001, "continuous time");
      geometry.update(3.0, 1.0F, AuraGeometry.DEFAULT_SPACING, AuraGeometry.DEFAULT_GLOW);
      float innerWave = geometry.x(0, 0, 0) - geometry.radius(0);
      float outerWave = geometry.x(2, 0, 0) - geometry.radius(2);
      check(Math.abs(innerWave - outerWave) > 0.001, "independent rings");
      System.out.println("PASS AuraGeometry: " + checks + " checks; 3 rings, closure, symmetry, normal width, bounds, winding, no overlap, animation, invalid settings, decreasing configurable gaps, adjustable glow");
   }

   private static void verify(AuraGeometry geometry, double time, float strength, float spacing, float glow) {
      geometry.update(time, strength, spacing, glow);
      for (int ring = 0; ring < AuraGeometry.RINGS; ring++) {
         float extent = AuraGeometry.CORE_HALF_WIDTH + geometry.glowWidth(ring);
         near(geometry.x(ring, 0, extent), geometry.x(ring, AuraGeometry.SEGMENTS, extent), 0, "closed x");
         near(geometry.z(ring, 0, extent), geometry.z(ring, AuraGeometry.SEGMENTS, extent), 0, "closed z");
         for (int point = 0; point < AuraGeometry.SEGMENTS; point++) {
            double radius = Math.hypot(geometry.x(ring, point, 0), geometry.z(ring, point, 0));
            check(Math.abs(radius - geometry.radius(ring)) <= geometry.waveLimit() + 2.0E-7, "bounded wave");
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
               check(glowRadius >= geometry.radius(ring) - geometry.waveLimit() - extent - 2.0E-7, "inner envelope");
               check(glowRadius <= geometry.radius(ring) + geometry.waveLimit() + extent + 2.0E-7, "outer envelope");
            }
         }
         if (ring > 0) {
            float priorExtent = AuraGeometry.CORE_HALF_WIDTH + geometry.glowWidth(ring - 1);
            // Globally disjoint envelopes, not just vertices at matching angles.
            check(geometry.radius(ring - 1) + geometry.waveLimit() + priorExtent
               < geometry.radius(ring) - geometry.waveLimit() - extent, "no overlap at any phase");
            check(geometry.glowWidth(ring - 1) < geometry.glowWidth(ring), "glow narrows towards centre");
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
