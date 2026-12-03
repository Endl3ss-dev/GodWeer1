package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class BuiltinThemePalettes {
   private static final String с_в = new String("Ocean");
   private static final String с_诶 = new String("Violet");
   private static final double с_ж = 255.0;
   private static final double с_щ = 255.0;
   private static final double с_7 = 13.0;
   private static final double с_l = 200.0;
   private static final double с_о = 170.0;
   private static final double с_Ъ = 13.0;
   private static final double с_й = 130.0;
   private static final double с_Я = 255.0;
   private static final double с_Ц = 255.0;
   private static final double с_4 = 255.0;
   private static final double с_я = 200.0;
   private static final double с_5 = 255.0;
   private static final double с_э = 255.0;
   private static final double с_2 = 255.0;
   private static final double с_6 = 255.0;
   private static final double с_8 = 255.0;
   private static final double с_ю = 255.0;
   private static final double с_м = 255.0;
   private static final double с_ь = 255.0;
   private static final double с_и = 255.0;
   private static final double с_е = 255.0;
   private static final double с_М = 255.0;
   private static final double с_ч = 175.0;
   private static final double с_п = 150.0;
   private static final double с_Ы = 175.0;
   private static final String с_ц = new String("Red");
   private static final double с_Б = 255.0;
   private static final double с_西 = 255.0;
   private static final double с_К = 32.0;
   private static final double с_弟 = 205.0;
   private static final double с_О = 235.0;
   private static final double с_В = 28.0;
   private static final double с_Ь = 150.0;
   private static final double с_У = 255.0;
   private static final double с_б = 255.0;
   private static final double с_С = 255.0;
   private static final double с_д = 205.0;
   private static final double с_И = 255.0;
   private static final double с_9 = 255.0;
   private static final double с_к = 255.0;
   private static final double с_3 = 255.0;
   private static final double с_衣 = 255.0;
   private static final double с_Х = 255.0;
   private static final double с_1 = 255.0;
   private static final double с_н = 255.0;
   private static final double с__ = 255.0;
   private static final double с_0 = 255.0;
   private static final double с_у = 255.0;
   private static final double с_I = 170.0;
   private static final double с_ы = 145.0;
   private static final double с_ш = 230.0;
   private static final LinkedHashMap<String, int[]> PALETTES = new LinkedHashMap<>();
   private static final double с0Е = 255.0;
   private static final double с0З = 255.0;
   private static final double с0Н = 32.0;
   private static final double с0Щ = 205.0;
   private static final double с0а = 235.0;
   private static final double с0с = 28.0;
   private static final double с0х = 150.0;
   private static final double с0必 = 255.0;
   private static final double с0П = 255.0;
   private static final double с0ф = 255.0;
   private static final double с0л = 205.0;
   private static final double с0Д = 255.0;
   private static final double с0Ш = 255.0;
   private static final double с0Р = 255.0;
   private static final double с0з = 255.0;
   private static final double с0р = 255.0;
   private static final double с0Г = 255.0;
   private static final double с0т = 255.0;
   private static final double с0А = 255.0;
   private static final double с0г = 255.0;
   private static final double с0Ж = 255.0;
   private static final double с0Э = 255.0;
   private static final double с0Й = 170.0;
   private static final double с0Ф = 145.0;
   private static final double с0Ю = 230.0;

   public static Map<String, int[]> getAll() {
      return Collections.unmodifiableMap(PALETTES);
   }

   private BuiltinThemePalettes() {
   }

   private static void register(String name, int[] colors) {
      PALETTES.put(name, colors);
   }

   static {
      register(
         с_в,
         new int[]{
            ColorUtils.packArgb(128, 179, 255, 255.0),
            ColorUtils.packArgb(128, 179, 255, 255.0),
            ColorUtils.packArgb(255, 255, 255, 13.0),
            ColorUtils.packArgb(15, 19, 28, 200.0),
            ColorUtils.packArgb(0, 0, 0, 170.0),
            ColorUtils.packArgb(255, 255, 255, 13.0),
            ColorUtils.packArgb(128, 179, 255, 130.0),
            ColorUtils.packArgb(128, 179, 255, 255.0),
            ColorUtils.packArgb(5, 8, 15, 255.0),
            ColorUtils.packArgb(167, 207, 255, 255.0),
            ColorUtils.packArgb(31, 32, 40, 200.0),
            ColorUtils.packArgb(206, 207, 210, 255.0),
            ColorUtils.packArgb(133, 136, 142, 255.0),
            ColorUtils.packArgb(133, 136, 142, 255.0),
            ColorUtils.packArgb(236, 236, 237, 255.0),
            ColorUtils.packArgb(206, 207, 210, 255.0),
            ColorUtils.packArgb(114, 115, 121, 255.0),
            ColorUtils.packArgb(114, 115, 121, 255.0),
            ColorUtils.packArgb(255, 255, 255, 255.0),
            ColorUtils.packArgb(95, 102, 116, 255.0),
            ColorUtils.packArgb(255, 255, 255, 255.0),
            ColorUtils.packArgb(195, 195, 195, 255.0),
            ColorUtils.packArgb(15, 19, 28, 175.0),
            ColorUtils.packArgb(15, 19, 28, 150.0),
            ColorUtils.packArgb(15, 19, 28, 175.0)
         }
      );
      register(
         с_诶,
         new int[]{
            ColorUtils.packArgb(168, 115, 255, 255.0),
            ColorUtils.packArgb(168, 115, 255, 255.0),
            ColorUtils.packArgb(255, 255, 255, 32.0),
            ColorUtils.packArgb(13, 12, 16, 205.0),
            ColorUtils.packArgb(0, 0, 0, 235.0),
            ColorUtils.packArgb(255, 255, 255, 28.0),
            ColorUtils.packArgb(168, 115, 255, 150.0),
            ColorUtils.packArgb(168, 115, 255, 255.0),
            ColorUtils.packArgb(30, 30, 36, 255.0),
            ColorUtils.packArgb(205, 180, 255, 255.0),
            ColorUtils.packArgb(31, 29, 38, 205.0),
            ColorUtils.packArgb(240, 240, 243, 255.0),
            ColorUtils.packArgb(156, 158, 165, 255.0),
            ColorUtils.packArgb(156, 158, 165, 255.0),
            ColorUtils.packArgb(240, 240, 243, 255.0),
            ColorUtils.packArgb(236, 236, 239, 255.0),
            ColorUtils.packArgb(130, 132, 140, 255.0),
            ColorUtils.packArgb(130, 132, 140, 255.0),
            ColorUtils.packArgb(255, 255, 255, 255.0),
            ColorUtils.packArgb(110, 112, 120, 255.0),
            ColorUtils.packArgb(255, 255, 255, 255.0),
            ColorUtils.packArgb(200, 200, 205, 255.0),
            ColorUtils.packArgb(13, 12, 16, 170.0),
            ColorUtils.packArgb(13, 12, 16, 145.0),
            ColorUtils.packArgb(0, 0, 0, 230.0)
         }
      );
      register(
         с_ц,
         new int[]{
            ColorUtils.packArgb(244, 95, 110, 255.0),
            ColorUtils.packArgb(244, 95, 110, 255.0),
            ColorUtils.packArgb(255, 255, 255, 32.0),
            ColorUtils.packArgb(14, 12, 13, 205.0),
            ColorUtils.packArgb(0, 0, 0, 235.0),
            ColorUtils.packArgb(255, 255, 255, 28.0),
            ColorUtils.packArgb(244, 95, 110, 150.0),
            ColorUtils.packArgb(244, 95, 110, 255.0),
            ColorUtils.packArgb(30, 30, 36, 255.0),
            ColorUtils.packArgb(255, 160, 170, 255.0),
            ColorUtils.packArgb(32, 29, 30, 205.0),
            ColorUtils.packArgb(240, 240, 243, 255.0),
            ColorUtils.packArgb(156, 158, 165, 255.0),
            ColorUtils.packArgb(156, 158, 165, 255.0),
            ColorUtils.packArgb(240, 240, 243, 255.0),
            ColorUtils.packArgb(236, 236, 239, 255.0),
            ColorUtils.packArgb(130, 132, 140, 255.0),
            ColorUtils.packArgb(130, 132, 140, 255.0),
            ColorUtils.packArgb(255, 255, 255, 255.0),
            ColorUtils.packArgb(110, 112, 120, 255.0),
            ColorUtils.packArgb(255, 255, 255, 255.0),
            ColorUtils.packArgb(200, 200, 205, 255.0),
            ColorUtils.packArgb(14, 12, 13, 170.0),
            ColorUtils.packArgb(14, 12, 13, 145.0),
            ColorUtils.packArgb(0, 0, 0, 230.0)
         }
      );
   }
}
