package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import java.util.Map;

public class CommandFixerModule extends Module {
   private static final String MODULE_NAME = new String("CommandFixer");
   private static final String MODULE_DESCRIPTION = new String("Исправляет раскладку и регистр серверных команд");
   private static final String INPUT_COMMAND_PREFIX = new String("/");
   private static final String FALLBACK_COMMAND_PREFIX = new String("/");
   private static final String SPAWN_LAYOUT_ALIAS_1 = new String(".ыэфцт");
   private static final String SPAWN_COMMAND_1 = new String("/spawn");
   private static final String SPAWN_LAYOUT_ALIAS_2 = new String(".ызфцт");
   private static final String SPAWN_COMMAND_2 = new String("/spawn");
   private static final String AUCTION_LAYOUT_ALIAS = new String(".фр");
   private static final String AUCTION_COMMAND = new String("/ah");
   private static final String RANDOM_TELEPORT_LAYOUT_ALIAS = new String(".кез");
   private static final String RANDOM_TELEPORT_COMMAND = new String("/rtp");
   private static final String BP_LAYOUT_ALIAS = new String(".из");
   private static final String BP_COMMAND = new String("/bp");
   private static final String EVENT_SHOP_LAYOUT_ALIAS = new String(".умутеырщз");
   private static final String EVENT_SHOP_COMMAND = new String("/eventshop");
   private static final String NEAR_LAYOUT_ALIAS = new String(".туфк");
   private static final String NEAR_COMMAND = new String("/near");
   private static final String HOME_LAYOUT_ALIAS = new String(".рщьу");
   private static final String HOME_COMMAND = new String("/home");
   private static final String SHOP_LAYOUT_ALIAS = new String(".ырщз");
   private static final String SHOP_COMMAND = new String("/shop");
   private static final Map<String, String> commandAliases = Map.ofEntries(
      Map.entry(SPAWN_LAYOUT_ALIAS_1, SPAWN_COMMAND_1),
      Map.entry(SPAWN_LAYOUT_ALIAS_2, SPAWN_COMMAND_2),
      Map.entry(AUCTION_LAYOUT_ALIAS, AUCTION_COMMAND),
      Map.entry(RANDOM_TELEPORT_LAYOUT_ALIAS, RANDOM_TELEPORT_COMMAND),
      Map.entry(BP_LAYOUT_ALIAS, BP_COMMAND),
      Map.entry(EVENT_SHOP_LAYOUT_ALIAS, EVENT_SHOP_COMMAND),
      Map.entry(NEAR_LAYOUT_ALIAS, NEAR_COMMAND),
      Map.entry(HOME_LAYOUT_ALIAS, HOME_COMMAND),
      Map.entry(SHOP_LAYOUT_ALIAS, SHOP_COMMAND)
   );

   public static String normalizeCommand(String input) {
      if (input != null && !input.isEmpty()) {
         int commandEnd = 0;

         while (commandEnd < input.length() && !Character.isWhitespace(input.charAt(commandEnd))) {
            commandEnd++;
         }

         String lowercaseCommand = input.substring(0, commandEnd).toLowerCase(Locale.ROOT);
         String aliasKey = lowercaseCommand.startsWith(INPUT_COMMAND_PREFIX) ? "." + lowercaseCommand.substring(1) : lowercaseCommand;
         String replacement = commandAliases.get(aliasKey);
         if (replacement == null && input.startsWith(FALLBACK_COMMAND_PREFIX)) {
            replacement = lowercaseCommand;
         }

         return replacement == null ? input : replacement + input.substring(commandEnd);
      } else {
         return input;
      }
   }

   public CommandFixerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }
}
