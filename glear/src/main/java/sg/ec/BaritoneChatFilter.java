package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class BaritoneChatFilter {
   private static final String DEFAULT_COMMAND_PREFIX = new String("#");

   public static boolean shouldCancelCommand(boolean disabled, String message) {
      return disabled && isBaritoneCommand(message);
   }

   public static boolean shouldCancelChat(boolean disabled, String message) {
      return disabled && isBaritoneCommand(message);
   }

   private static boolean isBaritoneCommand(String message) {
      return message != null
         && (message.stripLeading().startsWith(DEFAULT_COMMAND_PREFIX) || message.stripLeading().startsWith(BaritoneModule.getCommandPrefix()));
   }

   private BaritoneChatFilter() {
   }
}
