package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public final class UnhookCommand extends ClientCommand {
   private static final String ау3 = new String("unhook");
   private static final String ау衣 = new String("key");
   private static final String ауХ = new String("keys");
   private static final String ау1 = new String("keys");

   public UnhookCommand() {
      super(ау3);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(
         ((LiteralArgumentBuilder)this.literal(ау衣)
               .executes(
                  var0 -> {
                     ChatMessages.show(
                        "Восстановление: "
                           + DimasikClient.getInstance().getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18().Лд()
                           + ". Назначить: .unhook key LALT+H"
                     );
                     return 1;
                  }
               ))
            .then(this.argument(ауХ, StringArgumentType.word()).executes(var0 -> {
               try {
                  DimasikClient.getInstance().getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18().ч(StringArgumentType.getString(var0, ау1));
               } catch (IllegalArgumentException var2) {
                  ChatMessages.show(var2.getMessage());
               }

               return 1;
            }))
      );
      var1.executes(var0 -> {
         DimasikClient.getInstance().getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18().нЛ();
         return 1;
      });
   }
}
