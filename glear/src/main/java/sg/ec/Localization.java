package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class Localization {
   public static final String сO = "Русский";
   public static final String сТ = null;
   private static final Map<String, String> translations = new ConcurrentHashMap<>();
   private static volatile boolean english;

   public static boolean isEnglish() {
      return english;
   }

   public static String choose(String russianText, String englishText) {
      return english ? englishText : russianText;
   }

   public static String translate(String text) {
      if (text != null && !text.isEmpty() && english) {
         String translated = translations.get(text);
         return translated != null ? translated : text;
      } else {
         return text;
      }
   }

   public static void setTranslations(Map<String, String> values) {
      translations.clear();
      if (values != null) {
         translations.putAll(values);
      }
   }

   public static int searchScore(String query, String... candidates) {
      int score = MultilingualSearch.score(query, candidates);
      if (score < 0) {
         return 0;
      } else if (score >= 1000) {
         return 100;
      } else if (score >= 800) {
         return 80;
      } else {
         return score >= 600 ? 60 : 40;
      }
   }

   private Localization() {
   }

   public static boolean isRussian() {
      return !english;
   }

   public static void setEnglish(boolean enabled) {
      english = enabled;
   }

   public static void syncFromClickGui() {
      try {
         ClickGuiModule module = DimasikClient.getInstance().getManagers().getModules().getClickGui();
         english = module != null && module.isEnglish();
      } catch (Throwable var1) {
         english = false;
      }
   }

   public static boolean matches(String query, String candidate) {
      return MultilingualSearch.matches(query, candidate);
   }
}
