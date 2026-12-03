package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.Arrays;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class HelpCommand extends ClientCommand {
   private static final String ЩОБ = new String("help");
   private static final String ЩО西 = new String("Команды клиента:");
   private static final String ЩОК = new String(", ");
   private static final String ЩО弟 = new String("Описание отсутствует");

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.executes(
         var0 -> {
            CommandRegistry var1x = DimasikClient.getInstance().getManagers().getCommands();
            String var2 = var1x.getPrefix().toString();
            ChatMessages.show(ЩО西);
            ChatMessages.show("Подробная помощь: " + var2 + "<команда> help");

            for (ClientCommand var4 : var1x) {
               String var5 = var4.getAliases().length == 0
                  ? ""
                  : " (" + String.join(ЩОК, Arrays.stream(var4.getAliases()).map(var1xx -> var2 + var1xx).toList()) + ")";
               String var6 = var4.getDescription() != null && !var4.getDescription().isBlank() ? var4.getDescription() : ЩО弟;
               ChatMessages.show(var2 + var4.getName() + var5 + " — " + var6);
            }

            return 1;
         }
      );
   }

   public HelpCommand() {
      super(ЩОБ);
   }
}
