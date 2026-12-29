package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.resources.ResourceLocation;

public final class LegacyLanguageConverter {
   public static final String LANGUAGE_PREFIX = "lang/";
   private static final String 必ц = null;
   private static final String ПЕ = null;
   private static final int Пу = 0;
   private static final String ПЗ = null;
   private static final String ПН = null;
   private static final String ПЩ = null;
   private static final String Па = null;
   private static final String Пс = null;
   private static final int ПI = 0;
   private static final String Пх = null;
   private static final String CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");
   private static final String LINE_SEPARATOR = new String("\n");
   private static final int MAX_ENTRIES = 65536;
   private static final String JSON_LANGUAGE_PREFIX = new String("lang/");
   private static final String JSON_EXTENSION = new String(".json");
   private static final String CANDIDATE_PREFIX = new String("lang/");
   private static final String CANDIDATE_EXTENSION = new String(".json");

   private LegacyLanguageConverter() {
      throw new UnsupportedOperationException(CONSTRUCTOR_MESSAGE);
   }

   private static void addCandidate(List<ResourceLocation> candidates, String namespace, String language) {
      try {
         ResourceLocation identifier = ResourceLocation.fromNamespaceAndPath(namespace, "lang/" + language + ".lang");
         if (!candidates.contains(identifier)) {
            candidates.add(identifier);
         }
      } catch (Exception var4) {
      }
   }

   public static boolean isLanguageJson(ResourceLocation identifier) {
      String path = identifier.getPath();
      return path.startsWith(JSON_LANGUAGE_PREFIX) && path.endsWith(JSON_EXTENSION);
   }

   public static String toJson(String text) {
      JsonObject json = new JsonObject();
      int count = 0;

      for (String line : text.split(LINE_SEPARATOR)) {
         String stripped = line.strip();
         if (!stripped.isEmpty() && stripped.charAt(0) != '#') {
            int equalsIndex = stripped.indexOf(61);
            if (equalsIndex > 0) {
               json.addProperty(stripped.substring(0, equalsIndex), stripped.substring(equalsIndex + 1));
               if (++count >= 65536) {
                  break;
               }
            }
         }
      }

      return count == 0 ? null : json.toString();
   }

   public static List<ResourceLocation> legacyCandidates(ResourceLocation identifier) {
      String namespace = identifier.getNamespace();
      String language = identifier.getPath().substring(CANDIDATE_PREFIX.length(), identifier.getPath().length() - CANDIDATE_EXTENSION.length());
      ArrayList candidates = new ArrayList();
      addCandidate(candidates, namespace, language);
      int separator = language.indexOf(95);
      if (separator > 0) {
         addCandidate(candidates, namespace, language.substring(0, separator) + "_" + language.substring(separator + 1).toUpperCase(Locale.ROOT));
      }

      return candidates;
   }
}
