package net.skycore.client.module.misc;

import java.util.Locale;

/** Pure text helpers used by Custom Chat and its headless tests. */
final class CustomChatText {
   private static final String[] KILL_MARKERS = {"вы убили", "you killed"};

   private CustomChatText() {
   }

   static boolean isCommand(String text, String commandPrefix) {
      return text != null && (text.startsWith("/") || text.startsWith("$")
         || commandPrefix != null && !commandPrefix.isEmpty() && text.startsWith(commandPrefix));
   }

   static String formatOutgoing(String message, boolean globalChat, String prefix, String postfix, boolean replaceLetters, boolean useOne,
      String commandPrefix) {
      if (message == null || isCommand(message, commandPrefix)) {
         return message;
      }
      String formatted = formatOutgoing(message, globalChat, prefix, postfix, replaceLetters, useOne);
      return isCommand(formatted, commandPrefix) ? message : formatted;
   }

   static String formatOutgoing(String message, boolean globalChat, String prefix, String postfix, boolean replaceLetters, boolean useOne) {
      if (message == null) {
         return null;
      }

      StringBuilder formatted = new StringBuilder(message.length() + 1 + length(prefix) + length(postfix));
      if (globalChat) {
         formatted.append('*');
      }
      if (prefix != null) {
         formatted.append(prefix);
      }
      formatted.append(message);
      if (postfix != null) {
         formatted.append(postfix);
      }

      String result = formatted.toString();
      return replaceLetters ? replaceLetters(result, useOne) : result;
   }

   static String replaceLetters(String text, boolean useOne) {
      if (text == null || text.isEmpty()) {
         return text;
      }

      StringBuilder replaced = new StringBuilder(text.length());
      for (int i = 0; i < text.length(); i++) {
         char character = text.charAt(i);
         replaced.append(switch (character) {
            case 'В' -> 'V';
            case 'в' -> 'v';
            case 'Д' -> 'D';
            case 'д' -> 'd';
            case 'И' -> useOne ? '1' : 'I';
            case 'и' -> useOne ? '1' : 'i';
            case 'Ч', 'ч' -> '4';
            case 'С', 'с' -> character;
            case 'О' -> 'O';
            case 'о' -> 'o';
            case 'У' -> 'U';
            case 'у' -> 'u';
            case 'Б' -> '6';
            case 'б' -> '6';
            case 'З' -> '3';
            case 'з' -> '3';
            case 'Е' -> 'E';
            case 'е' -> 'e';
            case 'М' -> 'M';
            case 'м' -> 'm';
            case 'К' -> 'K';
            case 'к' -> 'k';
            default -> character;
         });
      }
      return replaced.toString();
   }

   static String extractKillTarget(String message) {
      if (message == null || message.isBlank()) {
         return null;
      }

      String lowered = message.toLowerCase(Locale.ROOT);
      int markerIndex = -1;
      String marker = null;
      for (String candidate : KILL_MARKERS) {
         int index = lowered.indexOf(candidate);
         if (index >= 0 && (markerIndex < 0 || index < markerIndex)) {
            markerIndex = index;
            marker = candidate;
         }
      }
      if (marker == null) {
         return null;
      }

      String remainder = trimPunctuation(message.substring(markerIndex + marker.length()));
      String loweredRemainder = remainder.toLowerCase(Locale.ROOT);
      for (String optionalPrefix : new String[]{"игрока", "игрок"}) {
         if (loweredRemainder.startsWith(optionalPrefix)
            && loweredRemainder.length() > optionalPrefix.length()
            && (Character.isWhitespace(loweredRemainder.charAt(optionalPrefix.length()))
               || loweredRemainder.charAt(optionalPrefix.length()) == ':')) {
            remainder = trimPunctuation(remainder.substring(optionalPrefix.length()));
            break;
         }
      }
      if (remainder.isEmpty()) {
         return null;
      }

      int separator = 0;
      while (separator < remainder.length() && !Character.isWhitespace(remainder.charAt(separator))) {
         separator++;
      }
      String target = trimPunctuation(remainder.substring(0, separator));
      return target.isEmpty() ? null : target;
   }

   private static String trimPunctuation(String text) {
      int start = 0;
      int end = text.length();
      while (start < end && isPunctuation(text.charAt(start))) {
         start++;
      }
      while (end > start && isPunctuation(text.charAt(end - 1))) {
         end--;
      }
      return text.substring(start, end);
   }

   private static boolean isPunctuation(char character) {
      return Character.isWhitespace(character) || switch (character) {
         case '!', '.', ',', ':', ';', '»', '«', '[', ']', '(', ')', '{', '}', '<', '>' -> true;
         default -> false;
      };
   }

   static String withPlayer(String template, String playerName) {
      if (template == null) {
         return "";
      }
      String name = playerName == null ? "" : playerName;
      return template.replace("{player}", name).replace("%player%", name);
   }

   private static int length(String text) {
      return text == null ? 0 : text.length();
   }
}
