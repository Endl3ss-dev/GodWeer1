package sg.ec.render;

/** Reusable, dependency-free mesh centre lines. Distances are in world blocks. */
final class AuraGeometry {
   static final int RINGS = 3;
   static final int SEGMENTS = 192;
   static final float CORE_HALF_WIDTH = 0.009F;
   static final float MAX_WAVE = 0.075F;
   private static final int POINTS = SEGMENTS + 1;
   static final float MIN_SPACING = 0.35F;
   static final float MAX_SPACING = 0.80F;
   static final float DEFAULT_SPACING = 0.40F;
   private final float[] radii = new float[RINGS];
   private static final float[] GLOW_WIDTHS = {0.025F, 0.040F, 0.055F};
   private static final double[] WEIGHTS = {0.60, 0.28, 0.12};
   private static final int[] HARMONICS = {2, 4, 6};
   private static final double[] RATES = {0.73, -0.91, 1.13};
   private static final double[] COS = new double[POINTS];
   private static final double[] SIN = new double[POINTS];
   private static final double[][] WAVE_COS = new double[3][POINTS];
   private static final double[][] WAVE_SIN = new double[3][POINTS];
   private final float[][] x = new float[RINGS][POINTS];
   private final float[][] z = new float[RINGS][POINTS];
   private final float[][] normalX = new float[RINGS][POINTS];
   private final float[][] normalZ = new float[RINGS][POINTS];
   private final double[] phaseSin = new double[3];
   private final double[] phaseCos = new double[3];

   static {
      for (int point = 0; point < POINTS; point++) {
         double angle = Math.PI * 2.0 * point / SEGMENTS;
         COS[point] = Math.cos(angle);
         SIN[point] = Math.sin(angle);
         for (int wave = 0; wave < HARMONICS.length; wave++) {
            WAVE_COS[wave][point] = Math.cos(angle * HARMONICS[wave]);
            WAVE_SIN[wave][point] = Math.sin(angle * HARMONICS[wave]);
         }
      }
   }

   void update(double time, float strength, float spacing) {
      float gap = finiteClamp(spacing, MIN_SPACING, MAX_SPACING, DEFAULT_SPACING);
      // The slider sets the outer centre-line gap; the next gap is 30% smaller.
      // Even at minimum spacing, the full wave + glow envelopes remain disjoint.
      radii[0] = 0.60F;
      radii[1] = radii[0] + gap * 0.70F;
      radii[2] = radii[1] + gap;
      double amplitude = MAX_WAVE * finiteClamp(strength, 0.0F, 1.0F, 0.5F);
      if (!Double.isFinite(time)) time = 0.0;
      for (int ring = 0; ring < RINGS; ring++) {
         for (int wave = 0; wave < HARMONICS.length; wave++) {
            double phase = time * RATES[wave] * (1.0 + ring * 0.19) + ring * 2.1 + wave * 0.8;
            phaseSin[wave] = Math.sin(phase);
            phaseCos[wave] = Math.cos(phase);
         }
         for (int point = 0; point < SEGMENTS; point++) {
            double radius = radii[ring];
            double derivative = 0.0;
            for (int wave = 0; wave < HARMONICS.length; wave++) {
               radius += amplitude * WEIGHTS[wave]
                  * (WAVE_SIN[wave][point] * phaseCos[wave] + WAVE_COS[wave][point] * phaseSin[wave]);
               derivative += amplitude * WEIGHTS[wave] * HARMONICS[wave]
                  * (WAVE_COS[wave][point] * phaseCos[wave] - WAVE_SIN[wave][point] * phaseSin[wave]);
            }
            double dx = derivative * COS[point] - radius * SIN[point];
            double dz = derivative * SIN[point] + radius * COS[point];
            double inverseLength = 1.0 / Math.sqrt(dx * dx + dz * dz);
            x[ring][point] = (float)(radius * COS[point]);
            z[ring][point] = (float)(radius * SIN[point]);
            normalX[ring][point] = (float)(dz * inverseLength);
            normalZ[ring][point] = (float)(-dx * inverseLength);
         }
         // Bit-identical seam, also for the normal-offset glow strips.
         x[ring][SEGMENTS] = x[ring][0];
         z[ring][SEGMENTS] = z[ring][0];
         normalX[ring][SEGMENTS] = normalX[ring][0];
         normalZ[ring][SEGMENTS] = normalZ[ring][0];
      }
   }

   float x(int ring, int point, float offset) {
      return x[ring][point] + normalX[ring][point] * offset;
   }

   float z(int ring, int point, float offset) {
      return z[ring][point] + normalZ[ring][point] * offset;
   }

   static float glowWidth(int ring) {
      return GLOW_WIDTHS[ring];
   }

   float radius(int ring) {
      return radii[ring];
   }

   static float finiteClamp(float value, float min, float max, float fallback) {
      return Float.isFinite(value) ? Math.max(min, Math.min(max, value)) : fallback;
   }
}
