package sg.ec.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

/** Transform each unique edge once; keep the original quad order for translucent blending. */
final class AuraMesh {
   private static final float[] GLOW_STOPS = {0.0F, 0.30F, 0.65F, 1.0F};
   private static final int EDGE_SIZE = (AuraGeometry.SEGMENTS + 1) * 3;
   private final float[][] inward = new float[2][EDGE_SIZE];
   private final float[][] outward = new float[2][EDGE_SIZE];
   private final Vector3f position = new Vector3f();

   void draw(VertexConsumer vertices, Matrix4fc pose, AuraGeometry geometry, int color) {
      int solid = color | 0xFF000000;
      for (int ring = 0; ring < AuraGeometry.RINGS; ring++) {
         transformEdge(inward[0], pose, geometry, ring, -AuraGeometry.CORE_HALF_WIDTH);
         transformEdge(outward[0], pose, geometry, ring, AuraGeometry.CORE_HALF_WIDTH);
         drawStrip(vertices, inward[0], outward[0], solid, solid);
         float glow = geometry.glowWidth(ring);
         for (int band = 0; band < GLOW_STOPS.length - 1; band++) {
            // The far edge of one band is the near edge of the next. Only XYZ is shared:
            // the first glow strip and the solid core have different alpha at the same edge.
            int near = band & 1;
            int far = 1 - near;
            float offset = AuraGeometry.CORE_HALF_WIDTH + glow * GLOW_STOPS[band + 1];
            int nearColor = color | geometry.glowAlpha(band) << 24;
            int farColor = color | geometry.glowAlpha(band + 1) << 24;
            transformEdge(outward[far], pose, geometry, ring, offset);
            drawStrip(vertices, outward[near], outward[far], nearColor, farColor);
            transformEdge(inward[far], pose, geometry, ring, -offset);
            drawStrip(vertices, inward[far], inward[near], farColor, nearColor);
         }
      }
   }

   private void transformEdge(float[] edge, Matrix4fc pose, AuraGeometry geometry, int ring, float offset) {
      for (int point = 0; point < AuraGeometry.SEGMENTS; point++) {
         pose.transformPosition(geometry.x(ring, point, offset), 0.0F, geometry.z(ring, point, offset), position);
         edge[3 * point] = position.x;
         edge[3 * point + 1] = position.y;
         edge[3 * point + 2] = position.z;
      }
      System.arraycopy(edge, 0, edge, EDGE_SIZE - 3, 3);
   }

   private static void drawStrip(VertexConsumer vertices, float[] inner, float[] outer, int innerColor, int outerColor) {
      for (int i = 0; i < EDGE_SIZE - 3; i += 3) {
         vertices.addVertex(inner[i], inner[i + 1], inner[i + 2]).setColor(innerColor);
         vertices.addVertex(inner[i + 3], inner[i + 4], inner[i + 5]).setColor(innerColor);
         vertices.addVertex(outer[i + 3], outer[i + 4], outer[i + 5]).setColor(outerColor);
         vertices.addVertex(outer[i], outer[i + 1], outer[i + 2]).setColor(outerColor);
      }
   }
}
