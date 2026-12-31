package sg.ec;

import java.util.Random;

/** Uses compiled client classes, but never constructs a client, world or renderer. */
public final class RenderCoreHarness {
   public static void main(String[] args) {
      checkGlyphs();
      checkAccents();
      float[] edges = {-1, -0.0F, 0, 0.125F, 0.5F, 0.99999994F, 1, 2, Float.NaN, Float.NEGATIVE_INFINITY, Float.POSITIVE_INFINITY};
      for (int start = 0; start <= 255; start++) {
         for (int end = 0; end <= 255; end++) {
            for (float progress : edges) checkColor(start * 0x01010101, end * 0x01010101, progress);
         }
      }
      Random random = new Random(612207);
      for (int i = 0; i < 100000; i++) checkColor(random.nextInt(), random.nextInt(), random.nextFloat());
      System.out.println("PASS: glyph pages, theme roles and " + (edges.length * 65536 + 100000) + " ARGB cases per interpolation method");
   }

   private static void checkColor(int a, int b, float t) {
      float[] x = ColorUtils.normalizedRgba(a);
      float[] y = ColorUtils.normalizedRgba(b);
      int original = ColorUtils.packArgb(
         (int)MathUtils.lerp(x[0] * 255, y[0] * 255, t),
         (int)MathUtils.lerp(x[1] * 255, y[1] * 255, t),
         (int)MathUtils.lerp(x[2] * 255, y[2] * 255, t),
         (int)MathUtils.lerp(x[3] * 255, y[3] * 255, t)
      );
      if (ColorUtils.lerpRgba(a, b, t) != original || ColorUtils.lerpRgbaVector(a, b, t) != original) {
         throw new AssertionError("channel or rounding change: " + a + ", " + b + ", " + t);
      }
   }

   private static void checkGlyphs() {
      GlyphTable<Integer> glyphs = new GlyphTable<>();
      int[] keys = {-1, 0, 255, 256, 'ё', 'ꔀ', 65535, 65536, 0x1F642, Character.MAX_CODE_POINT};
      for (int key : keys) glyphs.put(key, key);
      for (int key : keys) {
         if (glyphs.get(key) != key) throw new AssertionError("glyph lookup: " + key);
      }
      if (glyphs.get(257) != null || glyphs.get(60000) != null || glyphs.get(65537) != null) {
         throw new AssertionError("missing glyph resolved to a different character");
      }
   }

   private static void checkAccents() {
      var colors = ThemeEditor.field_430__EnumMap_xyhovv;
      colors.put(ThemeColorRole.MAIN, new ColorSetting("primary", 0x66112233));
      colors.put(ThemeColorRole.MAIN_TWO, new ColorSetting("secondary", 0xAA112233));
      colors.put(ThemeColorRole.CIRCLE, new ColorSetting("slider", 0x22AABBCC));
      colors.put(ThemeColorRole.TEXT, new ColorSetting("text", 0xFF000001));
      if (ThemeEditor.Я(ThemeColorRole.CIRCLE) != 0x22AABBCC) throw new AssertionError("solid role");
      colors.get(ThemeColorRole.MAIN_TWO).setValue(0xAABBDDFF);
      if (ThemeEditor.Я(ThemeColorRole.CIRCLE) >>> 24 != 0x22 || ThemeEditor.Я(ThemeColorRole.MAIN_TWO) >>> 24 != 0xAA) {
         throw new AssertionError("gradient alpha");
      }
      if (ThemeEditor.Я(ThemeColorRole.TEXT) != 0xFF000001) throw new AssertionError("non-accent");
   }
}
