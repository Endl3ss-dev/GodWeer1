package net.skycore.client.module.misc;

import java.util.List;
import net.skycore.client.config.Translations;

public final class CustomChatTextTest {
   private static void check(boolean expected, String message) {
      if (!expected) {
         throw new AssertionError(message);
      }
   }

   public static void main(String[] args) {
      String cyrillic = "ВвДдИиЧчСсОоУуБбЗзЕеМмКк";
      check(CustomChatText.replaceLetters(cyrillic, false).equals("VvDdIi44СсOoUu6633EeMmKk"),
         "configured Cyrillic-to-Latin replacements and unchanged С");
      check(CustomChatText.replaceLetters(cyrillic, true).equals("VvDd1144СсOoUu6633EeMmKk"),
         "И can use digit one instead of Latin I");
      check(CustomChatText.replaceLetters("Сс", false).equals("Сс"), "Cyrillic С remains unchanged");

      check(CustomChatText.formatOutgoing("В!", true, "[", "]", true, false).equals("*[V!]"),
         "global marker, prefix, replacement and postfix order");
      check(CustomChatText.formatOutgoing("В", false, "<", ">", false, false).equals("<В>"),
         "prefix and postfix work with replacements disabled");
      check(CustomChatText.formatOutgoing("hello", false, "", "", false, false).equals("hello"),
         "disabled options preserve the original message");
      check(CustomChatText.formatOutgoing("hello", false, ".", "", false, false, ".").equals("hello"),
         "a custom prefix cannot turn ordinary chat into a client command");
      check(CustomChatText.formatOutgoing(".friend", true, "", "", true, false, ".").equals(".friend"),
         "existing client commands bypass all formatting");

      check(CustomChatText.isCommand("/msg Alex hi", "."), "slash commands bypass chat formatting");
      check(CustomChatText.isCommand("$hello", "."), "IRC command bypasses chat formatting");
      check(CustomChatText.isCommand(".friend add Alex", "."), "client commands bypass chat formatting");
      check(!CustomChatText.isCommand("Hello world", "."), "ordinary chat is formatted");

      check("Player_123".equals(CustomChatText.extractKillTarget("Вы убили: Player_123! +5")),
         "Russian kill message target extraction");
      check("Player_123".equals(CustomChatText.extractKillTarget("Вы убили игрока: Player_123!")),
         "Russian kill message with an optional noun");
      check("Alex".equals(CustomChatText.extractKillTarget("You killed Alex.")), "English kill message target extraction");
      check(CustomChatText.extractKillTarget("Welcome to the server") == null, "unrelated chat does not trigger a kill reply");
      check("GG Alex / Alex".equals(CustomChatText.withPlayer("GG {player} / %player%", "Alex")),
         "kill-message name placeholders");

      for (String label : List.of("Custom Chat", "Customizes outgoing chat with letter replacements, prefix/postfix, global chat, spam and kill replies.",
         "Letter replacements", "Transliterates the configured Cyrillic letters in outgoing chat messages.", "I replacement",
         "Global chat", "Adds an asterisk before ordinary outgoing messages.", "Chat prefix", "Chat postfix", "Spammer",
         "Spam message", "Spam delay", "Send kill message", "Kill message")) {
         String russian = Translations.russian(label);
         check(!russian.equals(label) && Translations.english(russian).equals(label), "translation: " + label);
      }
      for (String mode : List.of("I", "1")) {
         check(Translations.english(Translations.russian(mode)).equals(mode), "replacement mode translation: " + mode);
      }

      System.out.println("Custom Chat text mapping, formatting, command bypass and kill-message parsing passed.");
   }
}
