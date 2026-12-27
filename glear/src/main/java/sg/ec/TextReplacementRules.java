package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TextReplacementRules {
   private static final String аlы = new String("ꔀꔁꔄꔅꔈꔉꔒꔓꔖꔗꔠꔡꔤꔥꔨꔩꔲꔳꔶꔷꕀꕁꕄꕅꕈꕉꕒꕖꕠ");
   public static final String RANK_GLYPHS = "ꔀꔁꔄꔅꔈꔉꔒꔓꔖꔗꔠꔡꔤꔥꔨꔩꔲꔳꔶꔷꕀꕁꕄꕅꕈꕉꕒꕖꕠ";
   private static final String фХ = null;
   private static final String аlш = new String("ꔀꔁꔄꔅꔈꔉꔒꔓꔖꔗꔠꔡꔤꔥꔨꔩꔲꔳꔶꔷꕀꕁꕄꕅꕈꕉꕒꕖꕠ");
   private static final String аlц = new String("§.");
   private static final String аоЕ = new String("§.");
   private static final String аоЗ = new String("§.");
   private static final String аоН = new String("[;\\n]");
   private static final String аоЩ = new String("=");
   private static final String аоа = new String("[A-Za-z0-9_]{1,16}");
   private static final String аос = new String("координаты");
   private static final String аох = new String("коорд");
   private static final String ао必 = new String("xyz");
   private static final String аоП = new String("x");
   private static final String аоф = new String("позиция");
   private static final String аол = new String("у/с");
   private static final String аоД = new String("убийства");
   private static final String аоШ = new String("смерти");
   private static final String аоР = new String("убийства/смерти");
   private static final String аоз = new String("kills");
   private static final String аор = new String("deaths");
   private static final String аоГ = new String("kills/deaths");
   private static final String аот = new String("k/d");
   private static final String аоА = new String("ромашки");
   private static final String аог = new String(
      "(?iu)(?<![A-Za-zА-Яа-яЁё0-9_])((?:ник|никнейм|ранг|донат|клан|координаты|коорд|xyz|x|позиция|у\\s*/\\s*[сc]|убийства(?:\\s*/\\s*смерти)?|смерти|kills(?:\\s*/\\s*deaths)?|deaths|k/d|elo|ело|эл[оo]|баланс|рилики|рубли|ромашки|пинг))\\s*[:：=]"
   );
   private static final String аоЖ = new String("\\s+");
   private static final String аоЭ = new String("у/c");
   private static final String аоЙ = new String("у/с");
   private static final String аоФ = new String(
      "(?iu)(?<![A-Za-zА-Яа-яЁё0-9_])((?:ник|никнейм|ранг|донат|клан|координаты|коорд|xyz|x|позиция|у\\s*/\\s*[сc]|убийства(?:\\s*/\\s*смерти)?|смерти|kills(?:\\s*/\\s*deaths)?|deaths|k/d|elo|ело|эл[оo]|баланс|рилики|рубли|ромашки|пинг))\\s*[:：=]"
   );
   private static final String аоЮ = new String("(?iu)(?<![A-Za-zА-Яа-яЁё0-9_])(?:ранг|донат)\\s*[:：]\\s*([^\\r\\n]+)");
   private static final String аоъ = new String("[ꔀꔁꔄꔅꔈꔉꔒꔓꔖꔗꔠꔡꔤꔥꔨꔩꔲꔳꔶꔷꕀꕁꕄꕅꕈꕉꕒꕖꕠ]");
   private static final String аоЛ = new String("player");
   private static final String аоO = new String("media");
   private static final String аоТ = new String("hero");
   private static final String аоЧ = new String("yt");
   private static final String аов = new String("titan");
   private static final String аож = new String("helper");
   private static final String аощ = new String("avenger");
   private static final String ао7 = new String("ml.moder");
   private static final String аоl = new String("overlord");
   private static final String аоо = new String("moder");
   private static final String аоЪ = new String("magister");
   private static final String аой = new String("moder+");
   private static final String аоЯ = new String("imperator");
   private static final String аоЦ = new String("st.moder");
   private static final String ао4 = new String("dragon");
   private static final String аоя = new String("gl.moder");
   private static final String ао5 = new String("bull");
   private static final String аоэ = new String("ml.admin");
   private static final String ао2 = new String("tiger");
   private static final String ао6 = new String("admin");
   private static final String ао8 = new String("hydra");
   private static final String аою = new String("god");
   private static final String аом = new String("dracula");
   private static final String аоь = new String("vampire");
   private static final String аои = new String("cobra");
   private static final String аое = new String("pegas");
   private static final String аоМ = new String("rabbit");
   private static final String аоч = new String("bunny");
   private static final String аоп = new String("d.helper");
   public static final String[] RANK_NAMES = new String[]{
      аоЛ, аоO, аоТ, аоЧ, аов, аож, аощ, ао7, аоl, аоо, аоЪ, аой, аоЯ, аоЦ, ао4, аоя, ао5, аоэ, ао2, ао6, ао8, аою, аом, аоь, аои, аое, аоМ, аоч, аоп
   };
   private static final ConcurrentHashMap<String, Pattern> patternCache = new ConcurrentHashMap<>();

   public static String findFieldLabel(String text) {
      Matcher var1 = cachedPattern(аог).matcher(normalize(text).text);
      return var1.find() ? var1.group(1).toLowerCase(Locale.ROOT).replaceAll(аоЖ, "").replace(аоЭ, аоЙ) : "";
   }

   public static boolean shouldHideField(String text, boolean hideCoordinates, boolean hideKillDeathStats, boolean hideDaisies) {
      String var4 = findFieldLabel(text);
      return hideCoordinates && Set.of(аос, аох, ао必, аоП, аоф).contains(var4)
         || hideKillDeathStats && Set.of(аол, аоД, аоШ, аоР, аоз, аор, аоГ, аот).contains(var4)
         || hideDaisies && var4.equals(аоА);
   }

   public static void addNameReplacements(List<TextReplacementRules.Replacement> replacements, String text, String name, String replacement) {
      if (name != null && !name.isBlank() && replacement != null && !name.equals(replacement)) {
         String var4 = name.replaceAll(аlц, "");
         if (!var4.isBlank()) {
            TextReplacementRules.NormalizedText var5 = normalize(text);
            Matcher var6 = namePattern(var4).matcher(var5.text);

            while (var6.find()) {
               replacements.add(var5.edit(var6.start(), var6.end(), replacement));
            }
         }
      }
   }

   public static Map<String, String> parseNameMappings(String text) {
      LinkedHashMap var1 = new LinkedHashMap();

      for (String var5 : text.split(аоН)) {
         String[] var6 = var5.split(аоЩ, 2);
         if (var6.length == 2 && var6[0].trim().matches(аоа) && !var6[1].isBlank()) {
            var1.put(var6[0].trim().toLowerCase(Locale.ROOT), var6[1].trim());
         }
      }

      return var1;
   }

   public static List<TextReplacementRules.Replacement> selectNonOverlapping(List<TextReplacementRules.Replacement> replacements, int textLength) {
      ArrayList var2 = new ArrayList();
      replacements.stream()
         .filter(var1x -> var1x.start >= 0 && var1x.end <= textLength && var1x.end > var1x.start)
         .sorted(Comparator.comparingInt(TextReplacementRules.Replacement::start))
         .forEach(var1x -> {
            if (var2.isEmpty() || var1x.start >= ((TextReplacementRules.Replacement)var2.getLast()).end) {
               var2.add(var1x);
            }
         });
      return var2;
   }

   public static String getRankGlyph(String rank) {
      for (int var1 = 0; var1 < RANK_NAMES.length; var1++) {
         if (RANK_NAMES[var1].equalsIgnoreCase(rank)) {
            return аlы.substring(var1, var1 + 1);
         }
      }

      return аlш.substring(0, 1);
   }

   public static int findContentStart(String text) {
      TextReplacementRules.NormalizedText var1 = normalize(text);
      Matcher var2 = cachedPattern(аоФ).matcher(var1.text);
      if (var2.find()) {
         return var1.indexes[var2.start(1)];
      } else {
         for (int var3 = 0; var3 < var1.text.length(); var3++) {
            if (Character.isLetterOrDigit(var1.text.charAt(var3)) || var1.text.charAt(var3) == '#') {
               return var1.indexes[var3];
            }
         }

         return text.length();
      }
   }

   private TextReplacementRules() {
   }

   private static Pattern cachedPattern(String regex) {
      if (patternCache.size() > 256) {
         patternCache.clear();
      }

      return patternCache.computeIfAbsent(regex, Pattern::compile);
   }

   public static void addRankReplacements(List<TextReplacementRules.Replacement> replacements, String text, String rank, boolean replaceLabelValue) {
      String var4 = getRankGlyph(rank);
      if (replaceLabelValue) {
         addRegexReplacements(replacements, text, аоЮ, 1, var4);
      }

      addRegexReplacements(replacements, text, аоъ, 0, var4);
   }

   private static TextReplacementRules.NormalizedText normalize(String text) {
      StringBuilder var1 = new StringBuilder();
      int[] var2 = new int[text.length()];
      int var3 = 0;

      for (int var4 = 0; var4 < text.length(); var4++) {
         char var5 = text.charAt(var4);
         if (var5 == 167 && var4 + 1 < text.length()) {
            var4++;
         } else if (Character.getType(var5) != 16) {
            var2[var3++] = var4;
            var1.append(Character.isSpaceChar(var5) ? ' ' : var5);
         }
      }

      return new TextReplacementRules.NormalizedText(var1.toString(), Arrays.copyOf(var2, var3));
   }

   private static Pattern namePattern(String name) {
      return cachedPattern("(?i)(?<![A-Za-z0-9_])" + Pattern.quote(name) + "(?![A-Za-z0-9_])");
   }

   public static String apply(String text, List<TextReplacementRules.Replacement> replacements) {
      StringBuilder var2 = new StringBuilder();
      int var3 = 0;

      for (TextReplacementRules.Replacement var5 : selectNonOverlapping(replacements, text.length())) {
         var2.append(text, var3, var5.start).append(var5.value);
         var3 = var5.end;
      }

      return var2.append(text.substring(var3)).toString();
   }

   public static void addRegexReplacements(List<TextReplacementRules.Replacement> replacements, String text, String regex, int group, String replacement) {
      TextReplacementRules.NormalizedText var5 = normalize(text);
      Matcher var6 = cachedPattern(regex).matcher(var5.text);

      while (var6.find()) {
         if (var6.end(group) > var6.start(group)) {
            replacements.add(var5.edit(var6.start(group), var6.end(group), replacement));
         }
      }
   }

   public static boolean containsName(String text, String name) {
      if (name != null && !name.isBlank()) {
         String var2 = name.replaceAll(аоЕ, "");
         return !var2.isBlank() && namePattern(var2).matcher(text.replaceAll(аоЗ, "")).find();
      } else {
         return false;
      }
   }

   private static record NormalizedText(String text, int[] indexes) {
      TextReplacementRules.Replacement edit(int start, int end, String value) {
         return new TextReplacementRules.Replacement(this.indexes[start], this.indexes[end - 1] + 1, value);
      }
   }

   public static record Replacement(int start, int end, String value) {
   }
}
