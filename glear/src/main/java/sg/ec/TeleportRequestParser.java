package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TeleportRequestParser {
   private static final String USERNAME_PATTERN = "(?<![A-Za-z0-9_])([A-Za-z0-9_]{3,16})(?![A-Za-z0-9_])";
   private static final String FORMAT_CODE_REGEX = new String("§.");
   private static final String PVP_ENGLISH = new String("pvp");
   private static final String PVP_RUSSIAN = new String("пвп");
   private static final String MODE_WORD = new String("режим");
   private static final String RUSSIAN_REQUEST_REGEX = new String(
      "(?<![A-Za-z0-9_])([A-Za-z0-9_]{3,16})(?![A-Za-z0-9_])\\s+(?:просит|запрашивает|хочет)\\s+(?:к\\s+вам\\s+)?(?:телепорт|тп)"
   );
   private static final String ENGLISH_REQUEST_REGEX = new String(
      "(?<![A-Za-z0-9_])([A-Za-z0-9_]{3,16})(?![A-Za-z0-9_])\\s+(?:has\\s+requested|requests|wants)\\s+to\\s+teleport"
   );
   private static final String SECONDS_REGEX = new String("(\\d+)\\s*(?:сек|s\\b)");
   private static final int UNKNOWN_SECONDS = Integer.MAX_VALUE;
   private static final int OVERFLOW_SECONDS = Integer.MAX_VALUE;
   private static final Pattern RUSSIAN_REQUEST = Pattern.compile(RUSSIAN_REQUEST_REGEX, 66);
   private static final Pattern ENGLISH_REQUEST = Pattern.compile(ENGLISH_REQUEST_REGEX, 2);
   private static final Pattern SECONDS = Pattern.compile(SECONDS_REGEX, 66);

   public static int pvpSeconds(String text) {
      String normalized = text.replaceAll(FORMAT_CODE_REGEX, "").toLowerCase(Locale.ROOT);
      if ((normalized.contains(PVP_ENGLISH) || normalized.contains(PVP_RUSSIAN)) && normalized.contains(MODE_WORD)) {
         Matcher matcher = SECONDS.matcher(normalized);
         if (!matcher.find()) {
            return Integer.MAX_VALUE;
         } else {
            try {
               return Integer.parseInt(matcher.group(1));
            } catch (NumberFormatException var4) {
               return Integer.MAX_VALUE;
            }
         }
      } else {
         return 0;
      }
   }

   public static String requester(String text) {
      Matcher russian = RUSSIAN_REQUEST.matcher(text);
      if (russian.find()) {
         return russian.group(1);
      } else {
         Matcher english = ENGLISH_REQUEST.matcher(text);
         return english.find() ? english.group(1) : null;
      }
   }

   private TeleportRequestParser() {
   }
}
