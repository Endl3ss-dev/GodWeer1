package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public final class PartyTeleportRequestCommand extends ClientCommand implements MinecraftAccess {
   private static final String field_37_31 = new String("tpa");
   private static final String field_37_43d = new String("player");
   private static final String field_37_5f = new String("Вы не в пати");
   private static final String field_37_30 = new String("player");

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(this.argument(field_37_43d, StringArgumentType.word()).suggests((var1x, var2) -> {
         String var3 = var2.getRemaining().toLowerCase(Locale.ROOT);

         for (PartyStateStore.LocalContext var5 : this.弟弟()) {
            if (var5.irc().toLowerCase(Locale.ROOT).startsWith(var3)) {
               var2.suggest(var5.irc());
            }
         }

         return var2.buildFuture();
      }).executes(var1x -> this.method_31((String)var1x.getArgument(field_37_30, String.class))));
   }

   public PartyTeleportRequestCommand() {
      super(field_37_31);
   }

   private List<PartyStateStore.LocalContext> 弟弟() {
      String var1 = MC.player == null ? null : MC.player.getGameProfile().name();
      return PartyController.method_418__lPc430LIkyo22MjR_waxm6x()
         .method_419__List_1wvunsu()
         .stream()
         .filter(var0 -> var0.irc() != null && !var0.irc().isBlank())
         .filter(var1xx -> var1 == null || !var1.equalsIgnoreCase(var1xx.game()))
         .toList();
   }

   private int method_31(String var1) {
      if (MC.player == null) {
         return 0;
      } else {
         PartyController var2 = PartyController.method_418__lPc430LIkyo22MjR_waxm6x();
         if (!var2.И5()) {
            ChatMessages.show(field_37_5f);
            return 0;
         } else {
            PartyStateStore.LocalContext var3 = this.弟弟().stream().filter(var1xx -> var1xx.irc().equalsIgnoreCase(var1)).findFirst().orElse(null);
            if (var3 == null) {
               ChatMessages.show("Игрок " + var1 + " не найден в пати");
               return 0;
            } else if (var3.game() != null && !var3.game().isBlank()) {
               MC.player.connection.sendCommand("tpa " + var3.game());
               ChatMessages.show("Запрос на телепортацию отправлен " + var3.irc() + " (" + var3.game() + ")");
               return 1;
            } else {
               ChatMessages.show("Ник " + var3.irc() + " в майнкрафте пока неизвестен");
               return 0;
            }
         }
      }
   }
}
