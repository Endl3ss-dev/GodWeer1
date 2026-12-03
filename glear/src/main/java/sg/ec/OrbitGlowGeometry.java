package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class OrbitGlowGeometry {
   private static final float RADIUS_MULTIPLIER = 1.65F;
   private static final float HEIGHT_OFFSET = 0.15F;
   private static final float MIN_RADIUS_SCALE = 0.5F;
   private static final float BASE_RADIUS_SCALE = 0.7F;
   private static final float OPACITY_RADIUS_REDUCTION = 0.2F;
   private static final float LAYER_HEIGHT_DIVISOR = 1.7F;
   private static final double LAYER_PHASE_DIVISOR = 1.5;
   private static final float LAYER_ALPHA_SCALE = 255.0F;
   private static final float LAYER_ALPHA_FACTOR = 0.08F;
   private static final float RING_ALPHA_SCALE = 255.0F;
   private static final float RING_ALPHA_FACTOR = 0.22F;
   private static final float RING_HEIGHT_DIVISOR = 1.75F;
   private static final double RING_PHASE_DIVISOR = 1.5;
   private static final double RING_PHASE_OFFSET = 30.0;
   private static final float RING_SIZE_MULTIPLIER = 1.08F;

   private OrbitGlowGeometry() {
   }

   public static void generatePoints(
      float width, float height, double phaseDegrees, float opacity, float size, int layers, OrbitGlowGeometry.PointConsumer consumer
   ) {
      float radius = width * 1.65F;
      float adjustedHeight = height - 0.15F;
      float radiusScale = Math.max(0.5F, 0.7F - 0.2F * opacity);

      for (int angle = 0; angle < 360; angle += 2) {
         double radians = Math.toRadians((double)angle + phaseDegrees);
         float x = (float)(Math.cos(radians) * (double)radius * (double)radiusScale);
         float z = (float)(Math.sin(radians) * (double)radius * (double)radiusScale);

         for (int layer = 0; layer < layers; layer++) {
            float y = adjustedHeight / 1.7F + adjustedHeight / 2.0F * (float)Math.cos(Math.toRadians(phaseDegrees / 1.5 + (double)(layer * 2)));
            int alpha = Math.clamp((long)((int)(255.0F * opacity * ((float)layer / (float)layers) * 0.08F)), 0, 255);
            consumer.Ь(x, y, z, size, alpha);
         }
      }

      int ringAlpha = Math.clamp((long)((int)(255.0F * opacity * 0.22F)), 0, 255);

      for (int ringAngle = 0; ringAngle < 360; ringAngle += 2) {
         double ringRadians = Math.toRadians((double)ringAngle + phaseDegrees);
         float ringX = (float)(Math.cos(ringRadians) * (double)radius * (double)radiusScale);
         float ringZ = (float)(Math.sin(ringRadians) * (double)radius * (double)radiusScale);
         float ringY = adjustedHeight / 1.75F + adjustedHeight / 2.0F * (float)Math.cos(Math.toRadians(phaseDegrees / 1.5 + 30.0));
         consumer.Ь(ringX, ringY, ringZ, size * 1.08F, ringAlpha);
      }
   }

   @FunctionalInterface
   public interface PointConsumer {
      void Ь(float var1, float var2, float var3, float var4, int var5);
   }
}
