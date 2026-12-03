package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.joml.Matrix4f;
import org.joml.Vector4i;
public final class MusicGuiDrawing {
   private static Matrix4f savedMatrix;
   private static float savedOpacity;
   private static final float TRIANGLE_STRIP_HEIGHT = 0.8F;
   private static final float TRIANGLE_SCAN_STEP = 0.75F;

   static void fillTriangle(float x1, float y1, float x2, float y2, float x3, float y3, int color) {
      float minY = Math.min(y1, Math.min(y2, y3));
      float maxY = Math.max(y1, Math.max(y2, y3));

      for (float scanY = minY; scanY < maxY; scanY += 0.75F) {
         float left = Float.POSITIVE_INFINITY;
         float right = Float.NEGATIVE_INFINITY;
         float[] xs = new float[]{x1, x2, x3};
         float[] ys = new float[]{y1, y2, y3};

         for (int edge = 0; edge < 3; edge++) {
            int nextEdge = (edge + 1) % 3;
            if (ys[edge] != ys[nextEdge] && !(scanY < Math.min(ys[edge], ys[nextEdge])) && !(scanY > Math.max(ys[edge], ys[nextEdge]))) {
               float intersectionX = xs[edge] + (xs[nextEdge] - xs[edge]) * (scanY - ys[edge]) / (ys[nextEdge] - ys[edge]);
               left = Math.min(left, intersectionX);
               right = Math.max(right, intersectionX);
            }
         }

         if (right > left) {
            drawRoundedRect(left, scanY, right - left, 0.8F, 0.0F, color);
         }
      }
   }

   static void withScissor(float x, float y, float width, float height, Runnable draw) {
      GuiRenderContext.pushScissor(x, y, width, height);

      try {
         draw.run();
      } finally {
         GuiRenderContext.popScissor();
      }
   }

   static float textWidth(String text, float size, boolean semibold) {
      return GuiRenderContext.getTextWidth(font(semibold), text, size, 1.0F);
   }

   static float textWidth(String text, float size) {
      return textWidth(text, size, false);
   }

   static boolean beginScreenDrawing() {
      savedMatrix = new Matrix4f(GuiRenderContext.getMatrix());
      savedOpacity = GuiRenderContext.getOpacity();
      GuiRenderContext.setMatrix(new Matrix4f());
      return true;
   }

   static void drawLine(float x1, float y1, float x2, float y2, float thickness, int color) {
      int steps = Math.max(1, (int)Math.ceil(Math.hypot((double)(x2 - x1), (double)(y2 - y1))));

      for (int step = 0; step <= steps; step++) {
         float fraction = (float)step / (float)steps;
         drawRoundedRect(
            x1 + (x2 - x1) * fraction - thickness / 2.0F, y1 + (y2 - y1) * fraction - thickness / 2.0F, thickness, thickness, thickness / 2.0F, color
         );
      }
   }

   static void drawOutline(float x, float y, float width, float height, float radius, float thickness, int color) {
      GuiRenderContext.drawOutline(x, y, width, height, thickness, radius, color);
   }

   static void drawShadow(float x, float y, float width, float height, float radius, float radiusExpansion, float padding, int color) {
      GuiRenderContext.drawShadow(x - padding, y - padding, width + padding * 2.0F, height + padding * 2.0F, radius + radiusExpansion, color);
   }

   static void drawRoundedRect(float x, float y, float width, float height, float radius, int color) {
      GuiRenderContext.drawRoundedRect(x, y, width, height, radius, color);
   }

   static void endScreenDrawing(boolean unusedFlag) {
      GuiRenderContext.disableScissor();
      GuiRenderContext.setMatrix(savedMatrix);
      GuiRenderContext.setOpacity(savedOpacity);
   }

   static SdfFont font(boolean semibold) {
      return semibold ? MusicGuiDrawing.Fonts.semibold : MusicGuiDrawing.Fonts.medium;
   }

   static void drawGradient(float x, float y, float width, float height, int firstColor, int secondColor, float unusedOpacity) {
      drawGradient(x, y, width, height, 0.0F, firstColor, secondColor, unusedOpacity);
   }

   static void drawGradient(float x, float y, float width, float height, float radius, int firstColor, int secondColor, float unusedOpacity) {
      GuiRenderContext.drawRoundedRect(x, y, width, height, radius, new Vector4i(firstColor, firstColor, secondColor, secondColor));
   }

   private static final class Fonts {
      private static final String MEDIUM_FONT = new String("rogalik/sf_medium.ttf");
      private static final String SEMIBOLD_FONT = new String("rogalik/sf_semibold.ttf");
      private static final SdfFont medium = new SdfFont(MEDIUM_FONT);
      private static final SdfFont semibold = new SdfFont(SEMIBOLD_FONT);
   }
}
