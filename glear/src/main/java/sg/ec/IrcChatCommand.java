package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class IrcChatCommand extends ClientCommand {
   private static final String ЗУЦ = new String("irc");
   private static final String ЗУ4 = new String("string");
   // IRC-модуль удалён из клиента, поэтому команда только сообщает об этом.
   private static final String ЗУь = new String("Модуль IRC удалён из клиента.");

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(this.argument(ЗУ4, StringArgumentType.greedyString()).executes(var1x -> {
         ChatMessages.show(ЗУь);
         return 0;
      }));
   }

   public IrcChatCommand() {
      super(ЗУЦ);
   }
}
