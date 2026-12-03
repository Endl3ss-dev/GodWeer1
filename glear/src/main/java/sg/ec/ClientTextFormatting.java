package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import java.util.regex.Pattern;
import net.minecraft.network.chat.Component;

public class ClientTextFormatting {
   private static final String OWNER_ROLE = new String("owner");
   private static final String ADMIN_ROLE = new String("admin");
   private static final String ADMIN_ROLE_RUSSIAN = new String("админ");
   private static final String CURATOR_ROLE = new String("curator");
   private static final String CURATOR_ROLE_RUSSIAN = new String("куратор");
   private static final String MODERATOR_ROLE = new String("moder");
   private static final String MODERATOR_ROLE_RUSSIAN = new String("модер");
   private static final String HELPER_ROLE = new String("helper");
   private static final String HELPER_ROLE_RUSSIAN = new String("хелпер");
   private static final String SUPPORT_ROLE = new String("support");
   private static final String SUPPORT_ROLE_RUSSIAN = new String("поддержка");
   private static final String STAFF_ROLE = new String("staff");
   private static final String STAFF_ROLE_RUSSIAN = new String("сотрудник");
   private static final String TRAINEE_ROLE = new String("стажер");
   private static final String TRAINEE_ROLE_RUSSIAN_YO = new String("стажёр");
   private static final String NORMALIZED_SPACE = new String(" ");
   private static final String FORMAT_CODE_REGEX = new String("(?i)§[0-9A-FK-ORX]");
   private static final String WHITESPACE_REGEX = new String("\\s+");
   private static final Pattern FORMAT_CODES = Pattern.compile(FORMAT_CODE_REGEX);
   private static final Pattern WHITESPACE = Pattern.compile(WHITESPACE_REGEX);

   public static boolean isStaffRole(String text) {
      return text != null && PlayerNamePatterns.staffRole().matcher(text.toLowerCase(Locale.ROOT)).matches();
   }

   public static String truncate(SdfFont font, String text, float maximumWidth, int fontSize) {
      int end = 0;

      while (end < text.length()) {
         int next = text.offsetByCodePoints(end, 1);
         if (font.getRenderer().getWidth(text.substring(0, next), (float)fontSize, 0.0F) > maximumWidth) {
            break;
         }

         end = next;
      }

      return text.substring(0, end);
   }

   public static String plainComponent(Component component) {
      String plain = FORMAT_CODES.matcher(component.getString()).replaceAll("");
      return WHITESPACE.matcher(plain).replaceAll(NORMALIZED_SPACE).trim();
   }

   public static int staffPriority(String text) {
      if (text == null) {
         return 0;
      } else {
         String lowercase = text.toLowerCase(Locale.ROOT);
         if (lowercase.contains(OWNER_ROLE)) {
            return 10;
         } else if (lowercase.contains(ADMIN_ROLE) || lowercase.contains(ADMIN_ROLE_RUSSIAN)) {
            return 9;
         } else if (lowercase.contains(CURATOR_ROLE) || lowercase.contains(CURATOR_ROLE_RUSSIAN)) {
            return 8;
         } else if (lowercase.contains(MODERATOR_ROLE) || lowercase.contains(MODERATOR_ROLE_RUSSIAN)) {
            return 7;
         } else if (lowercase.contains(HELPER_ROLE) || lowercase.contains(HELPER_ROLE_RUSSIAN)) {
            return 6;
         } else if (lowercase.contains(SUPPORT_ROLE) || lowercase.contains(SUPPORT_ROLE_RUSSIAN)) {
            return 5;
         } else if (!lowercase.contains(STAFF_ROLE) && !lowercase.contains(STAFF_ROLE_RUSSIAN)) {
            return !lowercase.contains(TRAINEE_ROLE) && !lowercase.contains(TRAINEE_ROLE_RUSSIAN_YO) ? 0 : 3;
         } else {
            return 4;
         }
      }
   }
}
