package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class WindowThemePalette {
   public static final float 必2 = 40.0F;
   public static final float 必6 = 0.0F;
   public static final float 必8 = 0.0F;
   public static final float 必ю = 0.0F;
   private static final float сЦт = 0.99F;
   private static final float сЦА = 0.22F;
   private static final float сЦг = 0.2126F;
   private static final float сЦЖ = 0.7152F;
   private static final float сЦЭ = 0.0722F;
   private static final float сЦЙ = 0.65F;
   private static final float сЦФ = 0.65F;
   private static final float сЦЮ = 0.65F;
   private static final float сЦъ = 0.9F;
   private static final float сЦЛ = 0.01F;
   private static final float сЦO = 0.12F;
   private static final float сЦТ = 0.55F;
   private static final float сЦЧ = 0.38F;
   private static final float сЦв = 0.108F;
   private static final float сЦж = 0.12F;
   private static final float сЦщ = 0.24F;
   private static final float сЦ7 = 0.38F;
   private static final float сЦl = 0.08F;
   private static final float сЦо = 0.38F;
   private static final float сЦЪ = 0.3F;
   private static final float сЦй = 0.18F;
   private static final float сЦЯ = 0.4F;
   private static final float сЦЦ = 0.93F;
   private static final ThreadLocal<int[]> paletteOverride = new ThreadLocal<>();

   private static int getBaseBackground() {
      int background = getRawColor(ThemeColorRole.WINDOW_BACKGROUND);
      int luminance = Math.round(
         (float)ColorUtils.red(background) * 0.2126F + (float)ColorUtils.green(background) * 0.7152F + (float)ColorUtils.blue(background) * 0.0722F
      );
      return ColorUtils.opaqueRgb(
         Math.round((float)luminance + (float)(ColorUtils.red(background) - luminance) * 0.65F),
         Math.round((float)luminance + (float)(ColorUtils.green(background) - luminance) * 0.65F),
         Math.round((float)luminance + (float)(ColorUtils.blue(background) - luminance) * 0.65F)
      );
   }

   public static int getSoftShadowColor() {
      return ColorUtils.withOpacity(tintBackground(0.38F), 0.108F);
   }

   private static int tintBackground(float progress) {
      return ColorUtils.lerpRgbaVector(getBaseBackground(), getRawColor(ThemeColorRole.MAIN), progress);
   }

   private WindowThemePalette() {
   }

   public static int getWindowBackground() {
      return ColorUtils.withOpacity(getRawColor(ThemeColorRole.WINDOW_BACKGROUND), 0.93F);
   }

   public static int getPanelBackground() {
      return ColorUtils.withOpacity(getBaseBackground(), 0.9F);
   }

   public static float getAlpha(ThemeColorRole role) {
      return (float)(getColor(role) >>> 24 & 0xFF);
   }

   public static int getDividerColor() {
      return ColorUtils.withOpacity(tintBackground(0.38F), 0.3F);
   }

   private static int getRawColor(ThemeColorRole role) {
      int[] palette = paletteOverride.get();
      return palette != null && role.ordinal() < palette.length ? palette[role.ordinal()] : ThemeEditor.Я(role);
   }

   public static int getOutlineColor() {
      return ColorUtils.withOpacity(tintBackground(0.38F), 0.08F);
   }

   public static int getShaderBackground() {
      return tintBackground(0.01F);
   }

   public static int getSurfaceOverlay() {
      return ColorUtils.withOpacity(tintBackground(0.12F), 0.55F);
   }

   public static float negativeRadius(float radius) {
      return -Math.abs(radius);
   }

   public static int getSurfaceColor() {
      return tintBackground(0.12F);
   }

   public static void withPalette(int[] palette, Runnable action) {
      int[] previous = paletteOverride.get();
      paletteOverride.set(palette);

      try {
         action.run();
      } finally {
         if (previous == null) {
            paletteOverride.remove();
         } else {
            paletteOverride.set(previous);
         }
      }
   }

   public static int getInactiveStateColor() {
      return ColorUtils.withOpacity(tintBackground(0.18F), 0.4F);
   }

   public static int getTranslucentBackground() {
      return ColorUtils.withOpacity(getRawColor(ThemeColorRole.WINDOW_BACKGROUND), 0.24F);
   }

   public static int getColor(ThemeColorRole role) {
      return switch (role) {
         case BACKGROUND -> ColorUtils.withOpacity(getBaseBackground(), 0.99F);
         case SHADOW -> getRawColor(ThemeColorRole.WINDOW_SHADOW);
         case TEXT, ACTIVE_TEXT, CATEGORY_TEXT, DEOPEN_SETTING_TEXT -> getRawColor(ThemeColorRole.WINDOW_TEXT);
         case DEACTIVE_TEXT, SUR_TEXT, CATEGORY_SURTEST, DESELECT_CATEGORY_TEXT, OPEN_SETTING_TEXT -> getRawColor(ThemeColorRole.WINDOW_SUR_TEXT);
         case CIRCLE -> getRawColor(ThemeColorRole.WINDOW_TEXT);
         case ACTIVE_STATE, SCROLL -> getRawColor(ThemeColorRole.MAIN);
         case DEACTIVE_STATE -> getInactiveStateColor();
         case SELECTED -> ColorUtils.withOpacity(getRawColor(ThemeColorRole.MAIN), 0.22F);
         default -> getRawColor(role);
      };
   }
}
