package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

public final class AutoContractCommand extends ClientCommand {
   public static String лП;
   private static final String Ева = new String("autocontract");
   private static final String Евс = new String("act");
   private static final String Евх = new String("nickname");
   private static final String Ев必 = new String("nickname");
   private static final String ЕвП = new String("Цель установлена: ");
   private static final String Евф = new String("Текущая цель: ");
   private static final String Евл = new String("не задано");

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.executes(
         var0 -> {
            String var1x = лП;
            ChatMessages.show(
               Component.literal(Евф)
                  .setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
                  .append(Component.literal(var1x == null ? Евл : var1x).setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)))
            );
            return 1;
         }
      );
      var1.then(
         this.argument(Евх, StringArgumentType.greedyString())
            .executes(
               var0 -> {
                  String var1x = StringArgumentType.getString(var0, Ев必);
                  лП = var1x;
                  ChatMessages.show(
                     Component.literal(ЕвП)
                        .setStyle(Style.EMPTY.withColor(ChatFormatting.GRAY))
                        .append(Component.literal(var1x).setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)))
                  );
                  return 1;
               }
            )
      );
   }

   public AutoContractCommand() {
      super(Ева, Евс);
   }
}
