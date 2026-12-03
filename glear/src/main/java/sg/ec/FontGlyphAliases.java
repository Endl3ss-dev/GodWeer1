package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class FontGlyphAliases {
   private static final int ЗФГ = 42240;
   private static final String ЗФт = new String("rank");
   private static final int ЗФА = -16777216;
   private static final int ЗФг = 16777215;
   private static final int ЗФЖ = 42240;
   private static final String ЗФЭ = new String("PLAYER");
   private static final int ЗФЙ = 42244;
   private static final String ЗФФ = new String("HERO");
   private static final int ЗФЮ = 42248;
   private static final String ЗФъ = new String("TITAN");
   private static final int ЗФЛ = 42258;
   private static final String ЗФO = new String("AVENGER");
   private static final int ЗФТ = 42262;
   private static final String ЗФЧ = new String("OVERLORD");
   private static final int ЗФв = 42272;
   private static final String ЗФж = new String("MAGISTER");
   private static final int ЗФщ = 42276;
   private static final String ЗФ7 = new String("IMPERATOR");
   private static final int ЗФl = 42280;
   private static final String ЗФо = new String("DRAGON");
   private static final int ЗФЪ = 42336;
   private static final String ЗФй = new String("D.HELPER");
   private static final int ЗФЯ = 42290;
   private static final String ЗФЦ = new String("BULL");
   private static final int ЗФ4 = 42294;
   private static final String ЗФя = new String("TIGER");
   private static final int ЗФ5 = 42308;
   private static final String ЗФэ = new String("DRACULA");
   private static final int ЗФ2 = 42326;
   private static final String ЗФ6 = new String("BUNNY");
   private static final int ЗФ8 = 42312;
   private static final String ЗФю = new String("COBRA");
   private static final int ЗФм = 42304;
   private static final String ЗФь = new String("HYDRA");
   private static final int ЗФи = 42322;
   private static final String ЗФе = new String("RABBIT");
   private static final int ЗФМ = 42249;
   private static final String ЗФч = new String("HELPER");
   private static final int ЗФп = 42259;
   private static final String ЗФЫ = new String("ML.MODER");
   private static final int ЗФ诶 = 42263;
   private static final String ЗФБ = new String("MODER");
   private static final int ЗФ西 = 42273;
   private static final String ЗФК = new String("MODER+");
   private static final int ЗФ弟 = 42277;
   private static final String ЗФО = new String("ST.MODER");
   private static final int ЗФВ = 42281;
   private static final String ЗФЬ = new String("GL.MODER");
   private static final int ЗФУ = 42291;
   private static final String ЗФб = new String("ML.ADMIN");
   private static final int ЗФС = 42295;
   private static final String ЗФд = new String("ADMIN");
   private static final int ЗФИ = 42241;
   private static final String ЗФ9 = new String("MEDIA");
   private static final int ЗФк = 42245;
   private static final String ЗФ3 = new String("YT");
   private static final int ЗФ衣 = 42305;
   private static final String ЗФХ = new String("GOD");
   private static final int ЗФ1 = 42313;
   private static final String ЗФн = new String("PEGAS");
   private static final int ЗФ_ = 42309;
   private static final String ЗФ0 = new String("DIABLO");
   private static final String ЗФу = new String("&");
   private static final String ЗФI = new String("A");
   private static final String ЗФы = new String("B");
   private static final String ЗФш = new String("C");
   private static final String ЗФц = new String("D");
   private static final String ЗЮЕ = new String("E");
   private static final int ЗЮЗ = 42800;
   private static final String ЗЮН = new String("F");
   private static final String ЗЮЩ = new String("G");
   private static final String ЗЮа = new String("H");
   private static final String ЗЮс = new String("I");
   private static final String ЗЮх = new String("J");
   private static final String ЗЮ必 = new String("K");
   private static final String ЗЮП = new String("L");
   private static final String ЗЮф = new String("M");
   private static final String ЗЮл = new String("N");
   private static final String ЗЮД = new String("O");
   private static final String ЗЮШ = new String("P");
   private static final String ЗЮР = new String("Q");
   private static final String ЗЮз = new String("R");
   private static final String ЗЮр = new String("T");
   private static final String ЗЮГ = new String("U");
   private static final int ЗЮт = 42801;
   private static final String ЗЮА = new String("S");
   private static final String ЗЮг = new String("V");
   private static final String ЗЮЖ = new String("W");
   private static final String ЗЮЭ = new String("X");
   private static final String ЗЮЙ = new String("Y");
   private static final String ЗЮФ = new String("Z");
   private static final int ЗЮЮ = 42240;
   private static final int ЗЮъ = 42244;
   private static final int ЗЮЛ = 42248;
   private static final int ЗЮO = 42258;
   private static final int ЗЮТ = 42262;
   private static final int ЗЮЧ = 42272;
   private static final int ЗЮв = 42276;
   private static final int ЗЮж = 42280;
   private static final int ЗЮщ = 42336;
   private static final int ЗЮ7 = 42290;
   private static final int ЗЮl = 42294;
   private static final int ЗЮо = 42308;
   private static final int ЗЮЪ = 42326;
   private static final int ЗЮй = 42312;
   private static final int ЗЮЯ = 42304;
   private static final int ЗЮЦ = 42322;
   private static final int ЗЮ4 = 42249;
   private static final int ЗЮя = 42259;
   private static final int ЗЮ5 = 42263;
   private static final int ЗЮэ = 42273;
   private static final int ЗЮ2 = 42277;
   private static final int ЗЮ6 = 42281;
   private static final int ЗЮ8 = 42291;
   private static final int ЗЮю = 42295;
   private static final int ЗЮм = 42241;
   private static final int ЗЮь = 42245;
   private static final int ЗЮи = 42305;
   private static final int ЗЮе = 42309;
   private static final int ЗЮМ = 42313;
   private static final int ЗЮч = 42240;
   private static final String ЗЮп = new String("PLAYER");
   private static final int ЗЮЫ = 42244;
   private static final String ЗЮ诶 = new String("HERO");
   private static final int ЗЮБ = 42248;
   private static final String ЗЮ西 = new String("TITAN");
   private static final int ЗЮК = 42258;
   private static final String ЗЮ弟 = new String("AVENGER");
   private static final int ЗЮО = 42262;
   private static final String ЗЮВ = new String("OVERLORD");
   private static final int ЗЮЬ = 42272;
   private static final String ЗЮУ = new String("MAGISTER");
   private static final int ЗЮб = 42276;
   private static final String ЗЮС = new String("IMPERATOR");
   private static final int ЗЮд = 42280;
   private static final String ЗЮИ = new String("DRAGON");
   private static final int ЗЮ9 = 42336;
   private static final String ЗЮк = new String("D.HELPER");
   private static final int ЗЮ3 = 42290;
   private static final String ЗЮ衣 = new String("BULL");
   private static final int ЗЮХ = 42294;
   private static final String ЗЮ1 = new String("TIGER");
   private static final int ЗЮн = 42308;
   private static final String ЗЮ_ = new String("DRACULA");
   private static final int ЗЮ0 = 42326;
   private static final String ЗЮу = new String("BUNNY");
   private static final int ЗЮI = 42312;
   private static final String ЗЮы = new String("COBRA");
   private static final int ЗЮш = 42304;
   private static final String ЗЮц = new String("HYDRA");
   private static final int ЗъЕ = 42322;
   private static final String ЗъЗ = new String("RABBIT");
   private static final int ЗъН = 42249;
   private static final String ЗъЩ = new String("HELPER");
   private static final int Зъа = 42259;
   private static final String Зъс = new String("ML.MODER");
   private static final int Зъх = 42263;
   private static final String Зъ必 = new String("MODER");
   private static final int ЗъП = 42273;
   private static final String Зъф = new String("MODER+");
   private static final int Зъл = 42277;
   private static final String ЗъД = new String("ST.MODER");
   private static final int ЗъШ = 42281;
   private static final String ЗъР = new String("GL.MODER");
   private static final int Зъз = 42291;
   private static final String Зър = new String("ML.ADMIN");
   private static final int ЗъГ = 42295;
   private static final String Зът = new String("ADMIN");
   private static final int ЗъА = 42241;
   private static final String Зъг = new String("MEDIA");
   private static final int ЗъЖ = 42245;
   private static final String ЗъЭ = new String("YT");
   private static final int ЗъЙ = 42305;
   private static final String ЗъФ = new String("GOD");
   private static final int ЗъЮ = 42313;
   private static final String Зъъ = new String("PEGAS");
   private static final int ЗъЛ = 42309;
   private static final String ЗъO = new String("DIABLO");
   private static final Map<Integer, String> replacements = new HashMap<>();
   private static final Map<Integer, Integer> colors = new HashMap<>();
   private static final LinkedHashMap<Character, String> rankNames = new LinkedHashMap<>();

   public static int getColor(int codePoint, int argb) {
      Integer var2 = colors.get(codePoint);
      return var2 == null ? argb : argb & 0xFF000000 | var2 & 16777215;
   }

   public static boolean isRankCode(int codePoint) {
      int var1 = codePoint - 42240;
      if (var1 >= 0 && var1 <= 99) {
         int var2 = var1 >>> 4;
         int var3 = var1 & 15;
         return var2 < 6 ? var3 <= 9 : var2 == 6 && var3 <= 3;
      } else {
         return false;
      }
   }

   public static String getRankName(int codePoint) {
      return rankNames.getOrDefault((char)codePoint, ЗФт);
   }

   public static char getRankGlyph(String rankName) {
      for (Entry var2 : rankNames.entrySet()) {
         if (((String)var2.getValue()).equalsIgnoreCase(rankName)) {
            return (Character)var2.getKey();
         }
      }

      return rankNames.keySet().iterator().next();
   }

   public static String getReplacement(int codePoint) {
      return replacements.get(codePoint);
   }

   public static boolean isNamedRank(char glyph) {
      return rankNames.containsKey(Character.valueOf(glyph));
   }

   public static String[] getRankNames() {
      return rankNames.values().toArray(new String[0]);
   }

   static {
      replacements.put(42240, ЗФЭ);
      replacements.put(42244, ЗФФ);
      replacements.put(42248, ЗФъ);
      replacements.put(42258, ЗФO);
      replacements.put(42262, ЗФЧ);
      replacements.put(42272, ЗФж);
      replacements.put(42276, ЗФ7);
      replacements.put(42280, ЗФо);
      replacements.put(42336, ЗФй);
      replacements.put(42290, ЗФЦ);
      replacements.put(42294, ЗФя);
      replacements.put(42308, ЗФэ);
      replacements.put(42326, ЗФ6);
      replacements.put(42312, ЗФю);
      replacements.put(42304, ЗФь);
      replacements.put(42322, ЗФе);
      replacements.put(42249, ЗФч);
      replacements.put(42259, ЗФЫ);
      replacements.put(42263, ЗФБ);
      replacements.put(42273, ЗФК);
      replacements.put(42277, ЗФО);
      replacements.put(42281, ЗФЬ);
      replacements.put(42291, ЗФб);
      replacements.put(42295, ЗФд);
      replacements.put(42241, ЗФ9);
      replacements.put(42245, ЗФ3);
      replacements.put(42305, ЗФХ);
      replacements.put(42313, ЗФн);
      replacements.put(42309, ЗФ0);
      replacements.put(9733, ЗФу);
      replacements.put(7424, ЗФI);
      replacements.put(665, ЗФы);
      replacements.put(7428, ЗФш);
      replacements.put(7429, ЗФц);
      replacements.put(7431, ЗЮЕ);
      replacements.put(42800, ЗЮН);
      replacements.put(610, ЗЮЩ);
      replacements.put(668, ЗЮа);
      replacements.put(618, ЗЮс);
      replacements.put(7434, ЗЮх);
      replacements.put(7435, ЗЮ必);
      replacements.put(671, ЗЮП);
      replacements.put(7437, ЗЮф);
      replacements.put(628, ЗЮл);
      replacements.put(7439, ЗЮД);
      replacements.put(7448, ЗЮШ);
      replacements.put(491, ЗЮР);
      replacements.put(640, ЗЮз);
      replacements.put(7451, ЗЮр);
      replacements.put(7452, ЗЮГ);
      replacements.put(42801, ЗЮА);
      replacements.put(7456, ЗЮг);
      replacements.put(7457, ЗЮЖ);
      replacements.put(7521, ЗЮЭ);
      replacements.put(655, ЗЮЙ);
      replacements.put(7458, ЗЮФ);
      colors.put(42240, ColorUtils.opaqueRgb(160, 160, 160));
      colors.put(42244, ColorUtils.opaqueRgb(130, 145, 255));
      colors.put(42248, ColorUtils.opaqueRgb(250, 235, 90));
      colors.put(42258, ColorUtils.opaqueRgb(140, 220, 90));
      colors.put(42262, ColorUtils.opaqueRgb(120, 255, 255));
      colors.put(42272, ColorUtils.opaqueRgb(230, 160, 90));
      colors.put(42276, ColorUtils.opaqueRgb(230, 90, 90));
      colors.put(42280, ColorUtils.opaqueRgb(255, 90, 245));
      colors.put(42336, ColorUtils.opaqueRgb(250, 235, 90));
      colors.put(42290, ColorUtils.opaqueRgb(160, 110, 230));
      colors.put(42294, ColorUtils.opaqueRgb(230, 160, 90));
      colors.put(42308, ColorUtils.opaqueRgb(230, 90, 90));
      colors.put(42326, ColorUtils.opaqueRgb(110, 110, 110));
      colors.put(42312, ColorUtils.opaqueRgb(160, 240, 110));
      colors.put(42304, ColorUtils.opaqueRgb(150, 190, 40));
      colors.put(42322, ColorUtils.opaqueRgb(160, 160, 160));
      colors.put(42249, ColorUtils.opaqueRgb(250, 235, 90));
      colors.put(42259, ColorUtils.opaqueRgb(130, 145, 255));
      colors.put(42263, ColorUtils.opaqueRgb(130, 145, 255));
      colors.put(42273, ColorUtils.opaqueRgb(160, 110, 230));
      colors.put(42277, ColorUtils.opaqueRgb(130, 145, 255));
      colors.put(42281, ColorUtils.opaqueRgb(160, 110, 230));
      colors.put(42291, ColorUtils.opaqueRgb(100, 190, 240));
      colors.put(42295, ColorUtils.opaqueRgb(230, 90, 90));
      colors.put(42241, ColorUtils.opaqueRgb(160, 110, 230));
      colors.put(42245, ColorUtils.opaqueRgb(255, 255, 255));
      colors.put(42305, ColorUtils.opaqueRgb(250, 235, 90));
      colors.put(42309, ColorUtils.opaqueRgb(200, 30, 30));
      colors.put(42313, ColorUtils.opaqueRgb(255, 230, 90));
      rankNames.put(Character.valueOf('ꔀ'), ЗЮп);
      rankNames.put(Character.valueOf('ꔄ'), ЗЮ诶);
      rankNames.put(Character.valueOf('ꔈ'), ЗЮ西);
      rankNames.put(Character.valueOf('ꔒ'), ЗЮ弟);
      rankNames.put(Character.valueOf('ꔖ'), ЗЮВ);
      rankNames.put(Character.valueOf('ꔠ'), ЗЮУ);
      rankNames.put(Character.valueOf('ꔤ'), ЗЮС);
      rankNames.put(Character.valueOf('ꔨ'), ЗЮИ);
      rankNames.put(Character.valueOf('ꕠ'), ЗЮк);
      rankNames.put(Character.valueOf('ꔲ'), ЗЮ衣);
      rankNames.put(Character.valueOf('ꔶ'), ЗЮ1);
      rankNames.put(Character.valueOf('ꕄ'), ЗЮ_);
      rankNames.put(Character.valueOf('ꕖ'), ЗЮу);
      rankNames.put(Character.valueOf('ꕈ'), ЗЮы);
      rankNames.put(Character.valueOf('ꕀ'), ЗЮц);
      rankNames.put(Character.valueOf('ꕒ'), ЗъЗ);
      rankNames.put(Character.valueOf('ꔉ'), ЗъЩ);
      rankNames.put(Character.valueOf('ꔓ'), Зъс);
      rankNames.put(Character.valueOf('ꔗ'), Зъ必);
      rankNames.put(Character.valueOf('ꔡ'), Зъф);
      rankNames.put(Character.valueOf('ꔥ'), ЗъД);
      rankNames.put(Character.valueOf('ꔩ'), ЗъР);
      rankNames.put(Character.valueOf('ꔳ'), Зър);
      rankNames.put(Character.valueOf('ꔷ'), Зът);
      rankNames.put(Character.valueOf('ꔁ'), Зъг);
      rankNames.put(Character.valueOf('ꔅ'), ЗъЭ);
      rankNames.put(Character.valueOf('ꕁ'), ЗъФ);
      rankNames.put(Character.valueOf('ꕉ'), Зъъ);
      rankNames.put(Character.valueOf('ꕅ'), ЗъO);
   }
}
