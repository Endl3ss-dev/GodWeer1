package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class IrcPartyCommand extends ClientCommand {
   private static final String алр = new String("party");
   private static final String алГ = new String("trace");
   private static final String алт = new String("create");
   private static final String алА = new String("join");
   private static final String алг = new String("leave");
   private static final String алЖ = new String("disband");
   private static final String алЭ = new String("message");
   private static final String алЙ = new String("name");
   private static final String алФ = new String("password");
   private static final String алЮ = new String("name");
   private static final String алъ = new String("password");
   private static final String алЛ = new String("name");
   private static final String алO = new String("message");
   private static final String алТ = new String("MANUAL_STATUS");
   private static final String алЧ = new String("включён. ");
   private static final String алв = new String("выключен. ");

   private LiteralArgumentBuilder<ClientSuggestionProvider> р(String var1, boolean var2) {
      return (LiteralArgumentBuilder<ClientSuggestionProvider>)this.literal(var1)
         .then(
            ((RequiredArgumentBuilder)this.argument(алЙ, StringArgumentType.word())
                  .executes(var1x -> PartyController.method_418__lPc430LIkyo22MjR_waxm6x().И((String)var1x.getArgument(алЛ, String.class), "", var2) ? 1 : 0))
               .then(
                  this.argument(алФ, StringArgumentType.word())
                     .executes(
                        var1x -> PartyController.method_418__lPc430LIkyo22MjR_waxm6x()
                                 .И((String)var1x.getArgument(алЮ, String.class), (String)var1x.getArgument(алъ, String.class), var2)
                              ? 1
                              : 0
                     )
               )
         );
   }

   public IrcPartyCommand() {
      super(алр);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(this.literal(алГ).executes(var0 -> {
         PartyTrace.log(алТ, PartyController.method_418__lPc430LIkyo22MjR_waxm6x().Ид());
         ChatMessages.show("Party trace " + (PartyTrace.isEnabled() ? алЧ : алв) + PartyController.method_418__lPc430LIkyo22MjR_waxm6x().Ид());
         return 1;
      }));
      var1.then(this.р(алт, true));
      var1.then(this.р(алА, false));
      var1.then(this.literal(алг).executes(var0 -> PartyController.method_418__lPc430LIkyo22MjR_waxm6x().ИO() ? 1 : 0));
      var1.then(this.literal(алЖ).executes(var0 -> PartyController.method_418__lPc430LIkyo22MjR_waxm6x().И8() ? 1 : 0));
      var1.then(
         this.argument(алЭ, StringArgumentType.greedyString())
            .executes(var0 -> PartyController.method_418__lPc430LIkyo22MjR_waxm6x().Б((String)var0.getArgument(алO, String.class)) ? 1 : 0)
      );
   }
}
