package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class ReconnectCommand extends ClientCommand {
   private static final String ЕСС = new String("rct");
   private static final String ЕСд = new String("grief");
   private static final String ЕСИ = new String("grief");
   private static final String ЕС9 = new String("Гриф не найден!");

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.executes(var0 -> {
         AutoJoinerModule autoJoiner = DimasikClient.getInstance().getManagers().getModules().getAutoJoiner();
         AutoJoinerModule.HolyWorldTarget sx = AutoJoinerModule.getCurrentHolyTarget();
         if (sx != null) {
            if (!autoJoiner.method_37(sx)) {
               ChatMessages.show("Не удалось начать перезаход на анархию #" + sx.number());
               return 1;
            } else {
               ChatMessages.show("Перезаход на " + sx.category().name() + " анархию #" + sx.number());
               return 1;
            }
         } else {
            int sxx = AutoJoinerModule.щУ();
            if (sxx == -1) {
               ChatMessages.show(ЕС9);
               return 1;
            } else if (!autoJoiner.Ы(sxx)) {
               ChatMessages.show("Не удалось начать перезаход на гриф #" + sxx);
               return 1;
            } else {
               ChatMessages.show("Перезаход на гриф #" + sxx);
               return 1;
            }
         }
      });
      var1.then(this.argument(ЕСд, IntegerArgumentType.integer(1, 96)).executes(var0 -> {
         int var1x = IntegerArgumentType.getInteger(var0, ЕСИ);
         AutoJoinerModule var2 = DimasikClient.getInstance().getManagers().getModules().getAutoJoiner();
         if (!var2.Ы(var1x)) {
            ChatMessages.show("Не удалось начать перезаход на гриф #" + var1x);
            return 1;
         } else {
            ChatMessages.show("Перезаход на гриф #" + var1x);
            return 1;
         }
      }));
   }

   public ReconnectCommand() {
      super(ЕСС);
   }
}
