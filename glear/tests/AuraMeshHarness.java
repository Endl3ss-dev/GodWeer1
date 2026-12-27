package sg.ec.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Arrays;
import java.util.Random;
import org.joml.Matrix4f;

/** Compare the complete ordered quad stream, including both copies of every seam. No client or GPU. */
public final class AuraMeshHarness {
   private static final float[] STOPS = {0.0F, 0.30F, 0.65F, 1.0F};
   private static final int VERTICES = AuraGeometry.RINGS * AuraGeometry.SEGMENTS * 7 * 4;

   public static void main(String[] args) {
      Random random = new Random(742939);
      AuraGeometry geometry = new AuraGeometry();
      AuraMesh mesh = new AuraMesh();
      Trace expected = new Trace();
      Trace actual = new Trace();
      Matrix4f pose = new Matrix4f();
      for (int frame = 0; frame < 160; frame++) {
         float spacing = (frame & 1) == 0 ? 0.20F : 0.35F;
         float glow = switch (frame % 4) {
            case 0 -> 1.0F;
            case 1 -> 1.5F;
            case 2 -> 3.0F;
            default -> 1.0F + random.nextFloat() * 2.0F;
         };
         geometry.update(frame * 0.071, frame % 3 * 0.5F, spacing, glow);
         if (frame % 5 == 0) pose.identity();
         else pose.rotationXYZ(random.nextFloat(), random.nextFloat(), random.nextFloat())
            .translate(random.nextFloat() - 0.5F, -frame * 0.3F, -2.25F).scale(1.0F + random.nextFloat());
         int color = random.nextInt() & 0xFFFFFF;
         expected.size = actual.size = 0;
         for (int ring = 0; ring < AuraGeometry.RINGS; ring++) {
            float half = AuraGeometry.CORE_HALF_WIDTH;
            strip(expected, pose, geometry, ring, -half, half, color | 0xFF000000, color | 0xFF000000);
            for (int band = 0; band < STOPS.length - 1; band++) {
               float near = half + geometry.glowWidth(ring) * STOPS[band];
               float far = half + geometry.glowWidth(ring) * STOPS[band + 1];
               int a = color | geometry.glowAlpha(band) << 24;
               int b = color | geometry.glowAlpha(band + 1) << 24;
               strip(expected, pose, geometry, ring, near, far, a, b);
               strip(expected, pose, geometry, ring, -far, -near, b, a);
            }
         }
         mesh.draw(actual, pose, geometry, color);
         if (expected.size != VERTICES * 4 || actual.size != expected.size || !Arrays.equals(actual.data, expected.data)) {
            throw new AssertionError("Vertex stream mismatch, frame " + frame + ", word " + Arrays.mismatch(actual.data, expected.data));
         }
      }
      System.out.println("Aura: " + 160 * VERTICES + " vertices matched (raw XYZ bits, ARGB and order)");
   }

   private static void strip(Trace out, Matrix4f pose, AuraGeometry geometry, int ring, float inner, float outer, int a, int b) {
      for (int p = 0; p < AuraGeometry.SEGMENTS; p++) {
         out.addVertex(pose, geometry.x(ring, p, inner), 0, geometry.z(ring, p, inner)).setColor(a);
         out.addVertex(pose, geometry.x(ring, p + 1, inner), 0, geometry.z(ring, p + 1, inner)).setColor(a);
         out.addVertex(pose, geometry.x(ring, p + 1, outer), 0, geometry.z(ring, p + 1, outer)).setColor(b);
         out.addVertex(pose, geometry.x(ring, p, outer), 0, geometry.z(ring, p, outer)).setColor(b);
      }
   }

   static final class Trace implements VertexConsumer {
      final int[] data = new int[VERTICES * 4];
      int size;

      public VertexConsumer addVertex(float x, float y, float z) {
         data[size++] = Float.floatToRawIntBits(x);
         data[size++] = Float.floatToRawIntBits(y);
         data[size++] = Float.floatToRawIntBits(z);
         return this;
      }

      public VertexConsumer setColor(int color) { data[size++] = color; return this; }
      public VertexConsumer setColor(int r, int g, int b, int a) { throw new AssertionError(); }
      public VertexConsumer setUv(float u, float v) { throw new AssertionError(); }
      public VertexConsumer setUv1(int u, int v) { throw new AssertionError(); }
      public VertexConsumer setUv2(int u, int v) { throw new AssertionError(); }
      public VertexConsumer setNormal(float x, float y, float z) { throw new AssertionError(); }
      public VertexConsumer setLineWidth(float width) { throw new AssertionError(); }
   }
}
