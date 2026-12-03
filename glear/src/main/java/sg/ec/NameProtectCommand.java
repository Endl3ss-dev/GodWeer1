package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public final class NameProtectCommand extends ClientCommand {
   private static final String Н衣Р = new String("customn");
   private static final String Н衣з = new String("off");
   private static final String Н衣р = new String("name");
   private static final String Н衣Г = new String("Protected");
   private static final String Н衣т = new String("Кастомный ник сброшен. Состояние NameProtect не изменено.");
   private static final String Н衣А = new String("Укажите ник: .customn <ник>");
   private static final String Н衣г = new String("name");

   private int method_5fc5__int(String var1) {
      String var2 = var1.trim();
      if (var2.isEmpty()) {
         ChatMessages.show(Н衣А);
         return 1;
      } else {
         NameProtectModule sx = this.method_435__NameProtectModule_14dpg1k();
         sx.setSelfAlias(var2);
         if (!sx.isEnabled()) {
            sx.enable();
         }

         DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
         ChatMessages.show("Отображаемый ник установлен: " + sx.getSelfAlias());
         return 1;
      }
   }

   public NameProtectCommand() {
      super(Н衣Р);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)var1.executes(var1x -> {
            ChatMessages.show("Текущий отображаемый ник: " + this.method_435__NameProtectModule_14dpg1k().getSelfAlias());
            return 1;
         }))
         .then(this.literal(Н衣з).executes(var1x -> this.method_42a__int()))
         .then(this.argument(Н衣р, StringArgumentType.greedyString()).executes(var1x -> this.method_5fc5__int(StringArgumentType.getString(var1x, Н衣г))));
   }

   private NameProtectModule method_435__NameProtectModule_14dpg1k() {
      return DimasikClient.getInstance().getManagers().getModules().getNameProtect();
   }

   private int method_42a__int() {
      NameProtectModule var1 = this.method_435__NameProtectModule_14dpg1k();
      var1.setSelfAlias(Н衣Г);
      DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
      ChatMessages.show(Н衣т);
      return 1;
   }
}
