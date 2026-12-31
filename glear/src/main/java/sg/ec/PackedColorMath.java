package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.awt.Color;

public final class PackedColorMath {
   public static final int WHITE = -1;
   private static final float RED_SCALE = 255.0F;
   private static final float GREEN_SCALE = 255.0F;
   private static final float BLUE_SCALE = 255.0F;
   private static final float FIRST_RED_SCALE = 255.0F;
   private static final float SECOND_RED_SCALE = 255.0F;
   private static final float FIRST_GREEN_SCALE = 255.0F;
   private static final float SECOND_GREEN_SCALE = 255.0F;
   private static final float FIRST_BLUE_SCALE = 255.0F;
   private static final float SECOND_BLUE_SCALE = 255.0F;
   private static final float FIRST_ALPHA_SCALE = 255.0F;
   private static final float SECOND_ALPHA_SCALE = 255.0F;
   private static final float HSB_RED_SCALE = 255.0F;
   private static final float HSB_GREEN_SCALE = 255.0F;
   private static final float HSB_BLUE_SCALE = 255.0F;
   private static final float HSB_ALPHA_SCALE = 255.0F;
   private static final float OPACITY_SCALE = 255.0F;

   public static float[] rgbWithByteAlpha(int argb) {
      return new float[]{(float)red(argb) / 255.0F, (float)green(argb) / 255.0F, (float)blue(argb) / 255.0F, (float)alpha(argb)};
   }

   public static int withAlphaByte(int argb, int alpha) {
      return packArgb(red(argb), green(argb), blue(argb), alpha);
   }

   public static int packArgb(int red, int green, int blue, int alpha) {
      return rgba(red, green, blue, alpha);
   }

   public static int rgba(int red, int green, int blue, int alpha) {
      return clampByte(alpha) << 24 | clampByte(red) << 16 | clampByte(green) << 8 | clampByte(blue);
   }

   public static int alpha(int argb) {
      return argb >>> 24 & 0xFF;
   }

   private PackedColorMath() {
   }

   public static int lerp(int first, int second, float progress) {
      float[] a = rgbWithByteAlpha(first);
      float[] b = rgbWithByteAlpha(second);
      return packArgb(
         (int)MathUtils.lerp(a[0] * 255.0F, b[0] * 255.0F, progress),
         (int)MathUtils.lerp(a[1] * 255.0F, b[1] * 255.0F, progress),
         (int)MathUtils.lerp(a[2] * 255.0F, b[2] * 255.0F, progress),
         (int)MathUtils.lerp(a[3] * 255.0F, b[3] * 255.0F, progress)
      );
   }

   public static int rgb(int red, int green, int blue) {
      return rgba(red, green, blue, 255);
   }

   public static int red(int argb) {
      return argb >> 16 & 0xFF;
   }

   public static int green(int argb) {
      return argb >> 8 & 0xFF;
   }

   public static int blue(int argb) {
      return argb & 0xFF;
   }

   public static int withOpacity(int argb, float opacity) {
      int alpha = Math.min(255, Math.max(0, (int)(opacity * 255.0F)));
      return packArgb(red(argb), green(argb), blue(argb), alpha);
   }

   private static int clampByte(int value) {
      return value < 0 ? 0 : Math.min(value, 255);
   }

   public static int scaleBrightness(int argb, float factor) {
      float[] components = rgbWithByteAlpha(argb);
      float[] hsb = Color.RGBtoHSB((int)(components[0] * 255.0F), (int)(components[1] * 255.0F), (int)(components[2] * 255.0F), null);
      hsb[2] *= factor;
      hsb[2] = Math.max(0.0F, Math.min(1.0F, hsb[2]));
      int rgb = Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]);
      return withAlphaByte(rgb, (int)(components[3] * 255.0F));
   }
}
