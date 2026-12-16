package sg.ec.misc;

import sg.ec.BooleanSetting;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.TextSetting;

public final class CustomChatModule extends Module {
   // Unicode has no dedicated small capital X.
   private static final String CAPS = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ";
   private static final String[] LETTERS = new String[CAPS.length()];
   static {
      for (int i = 0; i < LETTERS.length; i++) {
         LETTERS[i] = String.valueOf(CAPS.charAt(i));
      }
   }

   private final BooleanSetting smallCaps = new BooleanSetting("Стиль латиницы: Small Caps", true);

   private final TextSetting prefix = new TextSetting("Префикс", "");
   private final TextSetting postfix = new TextSetting("Постфикс", "");

   public CustomChatModule() {
      super("CustomChat", "Оформляет латиницу прямо при вводе в чат", ModuleCategory.MISC);
      this.addSettings(this.smallCaps, this.prefix, this.postfix);
   }

   public String decorate(String message, char commandPrefix) {
      if (!this.isEnabled() || message.isBlank() || isCommand(message.stripLeading().charAt(0), commandPrefix)) {
         return message;
      }
      String before = this.prefix.getValue().strip();
      String after = this.postfix.getValue().strip();
      if (before.isEmpty() && after.isEmpty()) {
         return message;
      }
      // Never truncate the player's message to fit the chat protocol limit.
      int length = message.length() + before.length() + after.length()
         + (before.isEmpty() ? 0 : 1) + (after.isEmpty() ? 0 : 1);
      if (length > 256) {
         return message;
      }
      if (!before.isEmpty()) {
         message = before + " " + message;
      }
      return after.isEmpty() ? message : message + " " + after;
   }

   private static boolean isCommand(char first, char commandPrefix) {
      return first == '/' || first == commandPrefix || first == '#';
   }

   public String formatInput(String text, String current, boolean replacingAll, char prefix) {
      if (!this.isEnabled() || !this.smallCaps.getValue() || text.isEmpty()) {
         return text;
      }
      String message = replacingAll || current.isBlank() ? text : current;
      int start = 0;
      while (start < message.length() && Character.isWhitespace(message.charAt(start))) {
         start++;
      }
      if (start < message.length()) {
         char first = message.charAt(start);
         if (isCommand(first, prefix)) {
            return text;
         }
      }

      char[] result = null;
      for (int i = 0; i < text.length(); i++) {
         int index = (text.charAt(i) | 32) - 'a';
         if (index >= 0 && index < CAPS.length()) {
            char replacement = CAPS.charAt(index);
            if (text.length() == 1) {
               return LETTERS[index];
            }
            if (result == null) {
               result = text.toCharArray();
            }
            result[i] = replacement;
         }
      }
      return result == null ? text : new String(result);
   }
}
