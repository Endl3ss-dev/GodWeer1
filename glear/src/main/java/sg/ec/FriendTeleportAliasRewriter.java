package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Comparator;
import java.util.Locale;

public final class FriendTeleportAliasRewriter {
   private static final String COMMAND_PREFIX = new String("/");
   private static final String TP_COMMAND = new String("tp");
   private static final String TPA_COMMAND = new String("tpa");
   private static final String TPAHERE_COMMAND = new String("tpahere");
   private static final String CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");

   private FriendTeleportAliasRewriter() {
      throw new UnsupportedOperationException(CONSTRUCTOR_MESSAGE);
   }

   private static boolean matchesAlias(String text, String alias) {
      return !text.regionMatches(true, 0, alias, 0, alias.length())
         ? false
         : text.length() == alias.length() || Character.isWhitespace(text.charAt(alias.length()));
   }

   public static String rewrite(String command) {
      if (command != null && command.startsWith(COMMAND_PREFIX)) {
         int space = command.indexOf(32);
         String commandName = (space < 0 ? command.substring(1) : command.substring(1, space)).toLowerCase(Locale.ROOT);
         if (!commandName.equals(TP_COMMAND) && !commandName.equals(TPA_COMMAND) && !commandName.equals(TPAHERE_COMMAND)) {
            return command;
         } else {
            int argumentStart = space;

            while (argumentStart >= 0 && argumentStart < command.length() && Character.isWhitespace(command.charAt(argumentStart))) {
               argumentStart++;
            }

            if (argumentStart >= 0 && argumentStart < command.length()) {
               String arguments = command.substring(argumentStart);
               FriendEntry friend = DimasikClient.getInstance()
                  .getManagers()
                  .getFriends()
                  .stream()
                  .filter(FriendEntry::hasAlias)
                  .filter(var1x -> matchesAlias(arguments, var1x.getAlias()))
                  .max(Comparator.comparingInt(var0x -> var0x.getAlias().length()))
                  .orElse(null);
               if (friend == null) {
                  return command;
               } else {
                  String alias = friend.getAlias();
                  return command.substring(0, argumentStart) + friend.getName() + arguments.substring(alias.length());
               }
            } else {
               return command;
            }
         }
      } else {
         return command;
      }
   }
}
