package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class CustomGuiRenderContext {
   private static final float ЕА衣 = -1.0F;
   private static final float ЕАХ = 255.0F;
   private static final float ЕА1 = 255.0F;
   private static final String ЕАн = new String("This is a utility class and cannot be instantiated");
   private static final float ЕА_ = -1.0F;
   private static final float ЕА0 = 255.0F;
   private static final CustomGuiBatchRenderer renderer = new CustomGuiBatchRenderer();
   private static final Vector4f scissor = new Vector4f(-1.0F);
   private static Matrix4f matrix = new Matrix4f();
   private static float opacity = 255.0F;

   public static void drawRoundedRect(float x, float y, float width, float height, float radius, int argb) {
      drawRoundedRect(x, y, width, height, new Vector4f(radius), new Vector4i(argb));
   }

   public static void drawOutline(float x, float y, float width, float height, float thickness, Vector4f radii, Vector4i colors) {
      renderer.drawShaderQuad(x, y, width, height, thickness, 2, null, radii, colors);
   }

   private CustomGuiRenderContext() {
      throw new UnsupportedOperationException(ЕАн);
   }

   public static void drawCircle(float x, float y, float width, float height, float strokeWidth, float progress, int argb) {
      drawCircle(x, y, width, height, strokeWidth, Math.clamp(progress, 0.0F, 1.0F), new Vector4i(argb));
   }

   public static void drawBlur(float x, float y, float width, float height, float amount, float radius, int argb) {
      drawBlur(x, y, width, height, amount, new Vector4f(radius), new Vector4i(argb));
   }

   public static void drawTexture(float x, float y, float width, float height, Vector4f radii, Vector4i colors, ResourceLocation id) {
      renderer.drawShaderQuad(x, y, width, height, 0.0F, 6, id, radii, colors);
   }

   public static void drawText(SdfFont font, String text, float x, float y, float size, int argb) {
      renderer.drawText(font, text, x, y, size, argb);
   }

   public static void drawBlur(float x, float y, float width, float height, float amount, float radius, Vector4i colors) {
      drawBlur(x, y, width, height, amount, new Vector4f(radius), colors);
   }

   public static void setMatrix(Matrix4f transform) {
      matrix = transform;
   }

   public static void setScissor(float x, float y, float width, float height) {
      scissor.set(x, y, width, height);
   }

   public static void flush() {
      try {
         renderer.flush();
      } finally {
         matrix = new Matrix4f();
      }
   }

   public static void clearScissor() {
      scissor.set(-1.0F);
   }

   public static void drawRoundedRect(float x, float y, float width, float height, Vector4f radii, Vector4i colors) {
      renderer.drawShaderQuad(x, y, width, height, 0.0F, 1, null, radii, colors);
   }

   public static void drawBlur(float x, float y, float width, float height, float amount, Vector4f radii, int argb) {
      drawBlur(x, y, width, height, amount, radii, new Vector4i(argb));
   }

   public static Vector4f getScissor() {
      return scissor;
   }

   public static void drawCircle(float x, float y, float width, float height, float strokeWidth, float progress, Vector4i colors) {
      renderer.drawShaderQuad(x, y, width, height, Math.clamp(progress, 0.0F, 1.0F), 5, null, new Vector4f(strokeWidth), colors);
   }

   public static void drawOutline(float x, float y, float width, float height, float thickness, Vector4f radii, int argb) {
      drawOutline(x, y, width, height, thickness, radii, new Vector4i(argb));
   }

   public static void drawOutline(float x, float y, float width, float height, float thickness, float radius, Vector4i colors) {
      drawOutline(x, y, width, height, thickness, new Vector4f(radius), colors);
   }

   public static Matrix4f getMatrix() {
      return matrix;
   }

   public static void resetOpacity() {
      opacity = 255.0F;
   }

   public static void drawOutline(float x, float y, float width, float height, float thickness, float radius, int argb) {
      drawOutline(x, y, width, height, thickness, new Vector4f(radius), new Vector4i(argb));
   }

   public static void drawBlur(float x, float y, float width, float height, float amount, Vector4f radii, Vector4i colors) {
   }

   public static float getOpacity() {
      return opacity;
   }

   public static void setOpacity(float value) {
      opacity = Math.clamp(value, 0.0F, 255.0F);
   }

   public static void drawRoundedRect(float x, float y, float width, float height, Vector4f radii, int argb) {
      drawRoundedRect(x, y, width, height, radii, new Vector4i(argb));
   }

   public static void drawRoundedRect(float x, float y, float width, float height, float radius, Vector4i colors) {
      drawRoundedRect(x, y, width, height, new Vector4f(radius), colors);
   }
}
