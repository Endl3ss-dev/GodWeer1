package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public final class FakeRekSkinCommand extends ClientCommand {
   private static final String ЩпР = new String("fakerek");
   private static final String Щпз = new String("skin");
   private static final String Щпр = new String("reset");
   private static final String ЩпГ = new String("name");
   private static final String Щпт = new String("name");
   private static final String ЩпА = new String("[A-Za-z0-9_]{1,16}");
   private static final String Щпг = new String("Укажи ник владельца скина Minecraft");
   private static final String ЩпЖ = new String("FakeRek: исходный скин восстановлен");

   public FakeRekSkinCommand() {
      super(ЩпР);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(((LiteralArgumentBuilder)this.literal(Щпз).then(this.literal(Щпр).executes(var0 -> {
         FakeRekModule.instance.clearSkin();
         ChatMessages.show(ЩпЖ);
         return 1;
      }))).then(this.argument(ЩпГ, StringArgumentType.word()).executes(var0 -> {
         String var1x = (String)var0.getArgument(Щпт, String.class);
         if (!var1x.matches(ЩпА)) {
            ChatMessages.show(Щпг);
            return 0;
         } else {
            FakeRekModule.instance.setSkinOwner(var1x);
            ChatMessages.show("FakeRek: загрузка скина " + var1x);
            return 1;
         }
      })));
   }
}
