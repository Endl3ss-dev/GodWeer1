package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.awt.Color;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.Mth;
import org.joml.Vector4f;

public final class ColorUtils {
   private static final long 必5 = 10000L;
   private static final float НШь = 8.0F;
   private static final float НШи = 360.0F;
   private static final float НШе = 360.0F;
   private static final float НШМ = 0.85F;
   private static final int НШч = -16777216;
   private static final float НШп = 16.0F;
   private static final float НШЫ = 360.0F;
   private static final int НШ诶 = 16777215;
   private static final int НШБ = 16777215;
   private static final long НШ西 = 10000L;
   private static final float НШК = 10000.0F;
   private static final float НШ弟 = 0.5F;
   private static final float НШО = 0.5F;
   private static final double НШВ = Math.PI;
   private static final double НШЬ = 2.0;
   private static final long НШУ = 360L;
   private static final float НШб = 180.0F;
   private static final float НШС = 255.0F;
   private static final float НШд = 255.0F;
   private static final float НШИ = 255.0F;
   private static final float НШ9 = 1.5F;
   private static final float НШк = 255.0F;
   private static final float НШ3 = 255.0F;
   private static final float НШ衣 = 255.0F;
   private static final float НШХ = 255.0F;
   private static final float НШ1 = 255.0F;
   private static final float НШн = 255.0F;
   private static final float НШ_ = 255.0F;
   private static final float НШ0 = 255.0F;
   private static final float НШу = 255.0F;
   private static final float НШI = 255.0F;
   private static final float НШы = 255.0F;
   private static final float НШш = 255.0F;
   private static final float НШц = 255.0F;
   private static final float НРЕ = 255.0F;
   private static final float НРЗ = 255.0F;
   private static final float НРН = 255.0F;
   private static final int НРЩ = -16777216;
   private static final float НРа = 255.0F;
   private static final float НРс = 255.0F;
   private static final float НРх = 255.0F;
   private static final String НР必 = new String("#");
   private static final String НРП = new String("0x");
   private static final String НРф = new String("0X");
   private static final double НРл = 255.0;
   private static final String НРД = new String("This is a utility class and cannot be instantiated");

   public static int animatedAccent(int offset) {
      if (ThemeEditor.Ум()) {
         float hue = ((float)System.currentTimeMillis() / 8.0F + (float)(offset * 16)) % 360.0F / 360.0F;
         if (hue < 0.0F) {
            hue++;
         }

         return Color.HSBtoRGB(hue, 0.85F, 1.0F) | 0xFF000000;
      } else {
         return animateGradientWithAlpha(ThemeEditor.Н(ThemeColorRole.MAIN), ThemeEditor.Н(ThemeColorRole.MAIN_TWO), (float)offset * 16.0F / 360.0F, 255);
      }
   }

   public static int green(int color) {
      return color >> 8 & 0xFF;
   }

   public static int red(int color) {
      return color >> 16 & 0xFF;
   }

   public static int alpha(int color) {
      return color >> 24 & 0xFF;
   }

   public static Vector4f normalizedArgb(int color) {
      float alpha = (float)(color >> 24 & 0xFF) / 255.0F;
      float red = (float)(color >> 16 & 0xFF) / 255.0F;
      float green = (float)(color >> 8 & 0xFF) / 255.0F;
      float blue = (float)(color & 0xFF) / 255.0F;
      return new Vector4f(red, green, blue, alpha);
   }

   public static int lerpRgba(int startColor, int endColor, float progress) {
      float[] startChannels = normalizedRgba(startColor);
      float[] endChannels = normalizedRgba(endColor);
      return packArgb(
         (int)MathUtils.lerp(startChannels[0] * 255.0F, endChannels[0] * 255.0F, progress),
         (int)MathUtils.lerp(startChannels[1] * 255.0F, endChannels[1] * 255.0F, progress),
         (int)MathUtils.lerp(startChannels[2] * 255.0F, endChannels[2] * 255.0F, progress),
         (double)((int)MathUtils.lerp(startChannels[3] * 255.0F, endChannels[3] * 255.0F, progress))
      );
   }

   public static int lerpRgbaVector(int startColor, int endColor, float progress) {
      Vector4f startChannels = normalizedArgb(startColor).mul(255.0F);
      Vector4f endChannels = normalizedArgb(endColor).mul(255.0F);
      return packArgb(
         (int)MathUtils.lerp(startChannels.x, endChannels.x, progress),
         (int)MathUtils.lerp(startChannels.y, endChannels.y, progress),
         (int)MathUtils.lerp(startChannels.z, endChannels.z, progress),
         (double)MathUtils.lerp(startChannels.w, endChannels.w, progress)
      );
   }

   private ColorUtils() {
      throw new UnsupportedOperationException(НРД);
   }

   public static int withOpacity(int color, float opacity) {
      int alpha = Math.min(255, Math.max(0, (int)(opacity * 255.0F)));
      return packArgb(red(color), green(color), blue(color), (double)alpha);
   }

   public static int scaleRgba(int color, float factor) {
      int scaledRed = (int)((float)red(color) * factor);
      int scaledGreen = (int)((float)green(color) * factor);
      int scaledBlue = (int)((float)blue(color) * factor);
      int scaledAlpha = (int)((float)alpha(color) * factor);
      return packArgb(scaledRed, scaledGreen, scaledBlue, (double)scaledAlpha);
   }

   public static int opaqueRgb(int red, int green, int blue) {
      return 0xFF000000 | red << 16 | green << 8 | blue;
   }

   public static int packArgb(int red, int green, int blue, double alpha) {
      return (int)alpha << 24 | red << 16 | green << 8 | blue;
   }

   public static Component rainbowText(String text) {
      MutableComponent result = Component.empty();

      for (int index = 0; index < text.length(); index++) {
         char character = text.charAt(index);
         MutableComponent component = Component.literal(String.valueOf(character)).setStyle(Style.EMPTY.withColor(new Color(animatedAccent(index)).getRGB()));
         result.append(component);
      }

      return result;
   }

   public static int animateSaturatedGradient(int startColor, int endColor, int offset, int timeDivisor) {
      int phaseDegrees = (int)((System.currentTimeMillis() / (long)timeDivisor + (long)offset) % 360L);
      phaseDegrees = (phaseDegrees > 180 ? 360 - phaseDegrees : phaseDegrees) + 180;
      int mixedColor = lerpRgba(startColor, endColor, Mth.clamp((float)phaseDegrees / 180.0F - 1.0F, 0.0F, 1.0F));
      float[] rgba = normalizedRgba(mixedColor);
      float[] hsb = Color.RGBtoHSB((int)(rgba[0] * 255.0F), (int)(rgba[1] * 255.0F), (int)(rgba[2] * 255.0F), null);
      hsb[1] *= 1.5F;
      hsb[1] = Math.min(hsb[1], 1.0F);
      return Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]);
   }

   public static int animateGradientWithAlpha(int startColor, int endColor, float phaseOffset, int alpha) {
      if ((startColor & 16777215) == (endColor & 16777215)) {
         return packArgb(red(startColor), green(startColor), blue(startColor), (double)alpha);
      } else {
         float phase = ((float)(System.currentTimeMillis() % 10000L) / 10000.0F + phaseOffset) % 1.0F;
         if (phase < 0.0F) {
            phase++;
         }

         float progress = 0.5F - 0.5F * (float)Math.cos((double)phase * Math.PI * 2.0);
         int mixedColor = lerpRgba(startColor, endColor, progress);
         return packArgb(red(mixedColor), green(mixedColor), blue(mixedColor), (double)alpha);
      }
   }

   public static int parseHex(String input) {
      String hex = input.trim();
      if (hex.startsWith(НР必)) {
         hex = hex.substring(1);
      }

      if (hex.startsWith(НРП) || hex.startsWith(НРф)) {
         hex = hex.substring(2);
      }

      if (hex.length() == 3 || hex.length() == 4) {
         char shortRed = hex.charAt(0);
         char shortGreen = hex.charAt(1);
         char shortBlue = hex.charAt(2);
         char shortAlpha = hex.length() == 4 ? hex.charAt(3) : 70;
         hex = "" + shortRed + shortRed + shortGreen + shortGreen + shortBlue + shortBlue + shortAlpha + shortAlpha;
      }

      if (hex.length() == 6) {
         int rgbRed = Integer.parseInt(hex.substring(0, 2), 16);
         int rgbGreen = Integer.parseInt(hex.substring(2, 4), 16);
         int rgbBlue = Integer.parseInt(hex.substring(4, 6), 16);
         return packArgb(rgbRed, rgbGreen, rgbBlue, 255.0);
      } else if (hex.length() == 8) {
         int rgbaRed = Integer.parseInt(hex.substring(0, 2), 16);
         int rgbaGreen = Integer.parseInt(hex.substring(2, 4), 16);
         int rgbaBlue = Integer.parseInt(hex.substring(4, 6), 16);
         int rgbaAlpha = Integer.parseInt(hex.substring(6, 8), 16);
         return packArgb(rgbaRed, rgbaGreen, rgbaBlue, (double)rgbaAlpha);
      } else {
         throw new IllegalArgumentException("Unsupported hex format: " + input);
      }
   }

   public static float[] normalizedRgba(int color) {
      return new float[]{
         (float)(color >> 16 & 0xFF) / 255.0F, (float)(color >> 8 & 0xFF) / 255.0F, (float)(color & 0xFF) / 255.0F, (float)(color >> 24 & 0xFF) / 255.0F
      };
   }

   public static int blue(int color) {
      return color & 0xFF;
   }
}
