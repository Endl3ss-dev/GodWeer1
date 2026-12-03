package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class ArrowWheelDrawing {
   private static final double сюГ = 255.0;
   private static final float сют = 0.74F;
   private static final float сюА = 6.5F;
   private static final float сюг = 1.35F;
   private static final float сюЖ = 1.05F;
   private static final float сюЭ = 0.75F;
   private static final float сюЙ = 0.2F;
   private static final float сюФ = 14.0F;
   private static final float сюЮ = 185.0F;
   private static final float сюъ = 1.05F;
   private static final String сюЛ = new String("This is a utility class and cannot be instantiated");

   public static void drawCenter(float centerX, float centerY, float radius, float scale, float opacity) {
      GuiRenderContext.drawBlur(
         centerX - radius, centerY - radius, radius * 2.0F, radius * 2.0F, 14.0F, radius, ColorUtils.packArgb(220, 227, 239, (double)(185.0F * opacity))
      );
      GuiRenderContext.drawRoundedRect(
         centerX - radius, centerY - radius, radius * 2.0F, radius * 2.0F, radius, roleColor(ThemeColorRole.WINDOW_BACKGROUND, opacity)
      );
      GuiRenderContext.drawOutline(
         centerX - radius, centerY - radius, radius * 2.0F, radius * 2.0F, 1.05F * scale, radius, roleColor(ThemeColorRole.OUTLINE, opacity)
      );
   }

   private static int color(int red, int green, int blue, int alpha, float opacity) {
      return ColorUtils.packArgb(red, green, blue, (double)((float)alpha * Math.clamp(opacity, 0.0F, 1.0F)));
   }

   public static void drawSector(
      PotionWheelRenderer renderer,
      float centerX,
      float centerY,
      float innerRadius,
      float outerRadius,
      float startAngle,
      float sectorAngle,
      boolean available,
      float opacity,
      float hover,
      float scale
   ) {
      int accentColor = ColorUtils.packArgb(232, 116, 134, 255.0);
      int strokeColor = ColorUtils.lerpRgbaVector(
         available ? color(220, 227, 239, 185, opacity) : color(225, 216, 220, 188, opacity), color(244, 220, 225, 210, opacity), hover
      );
      int outerOutline = ColorUtils.lerpRgbaVector(
         available ? roleColor(ThemeColorRole.OUTLINE, opacity) : color(199, 119, 133, 52, opacity),
         ColorUtils.withOpacity(accentColor, 0.74F * opacity),
         hover
      );
      int fillColor = ColorUtils.lerpRgbaVector(
         available ? roleColor(ThemeColorRole.WINDOW_BACKGROUND, opacity) : color(18, 14, 18, 178, opacity), color(126, 48, 64, 174, opacity), hover
      );
      float gap = 6.5F * scale;
      float rounding = 1.35F * scale;
      float expansion = 1.05F * scale;
      renderer.drawBlurredSector(centerX, centerY, innerRadius, outerRadius, startAngle, sectorAngle, gap, rounding, strokeColor);
      renderer.drawSector(
         centerX,
         centerY,
         Math.max(0.0F, innerRadius - expansion),
         outerRadius + expansion,
         startAngle,
         sectorAngle,
         gap - 0.75F * scale,
         rounding + 0.2F * scale,
         outerOutline
      );
      renderer.drawSector(centerX, centerY, innerRadius, outerRadius, startAngle, sectorAngle, gap, rounding, fillColor);
   }

   private static int roleColor(ThemeColorRole role, float opacity, int alpha) {
      int color = ThemeEditor.Я(role);
      return ColorUtils.packArgb(
         ColorUtils.red(color), ColorUtils.green(color), ColorUtils.blue(color), (double)((float)alpha * Math.clamp(opacity, 0.0F, 1.0F))
      );
   }

   private ArrowWheelDrawing() {
      throw new UnsupportedOperationException(сюЛ);
   }

   public static void drawBackground(float width, float height) {
      GuiRenderContext.drawRoundedRect(0.0F, 0.0F, width, height, 0.0F, roleColor(ThemeColorRole.WINDOW_BACKGROUND, 1.0F, 38));
   }

   private static int roleColor(ThemeColorRole role, float opacity) {
      int color = ThemeEditor.Я(role);
      return ColorUtils.packArgb(
         ColorUtils.red(color), ColorUtils.green(color), ColorUtils.blue(color), (double)((float)ColorUtils.alpha(color) * Math.clamp(opacity, 0.0F, 1.0F))
      );
   }
}
