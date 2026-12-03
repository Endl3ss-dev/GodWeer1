package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.List;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public final class WardenAnarchyCommand extends ClientCommand {
   private static final String сдЦ = new String("warden");
   private static final String сд4 = new String("add");
   private static final String сдя = new String("анархия");
   private static final String сд5 = new String("remove");
   private static final String сдэ = new String("анархия");
   private static final String сд2 = new String("list");
   private static final String сд6 = new String("clear");
   private static final String сд8 = new String("Можно добавить максимум 10 анархий.");
   private static final String сдю = new String("Список анархий пуст.");
   private static final String сдм = new String("Список анархий очищен.");
   private static final String сдь = new String("анархия");
   private static final String сди = new String("анархия");

   public WardenAnarchyCommand() {
      super(сдЦ);
   }

   private void Н8() {
      DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
   }

   private int УУ() {
      this.ч().уА().clear();
      this.Н8();
      ChatMessages.show(сдм);
      return 1;
   }

   private AutoWardenModule ч() {
      return DimasikClient.getInstance().getManagers().getModules().getAutoWarden();
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
                  this.literal(сд4)
                     .then(
                        this.argument(сдя, IntegerArgumentType.integer(1, 999)).executes(var1x -> this.method_38(IntegerArgumentType.getInteger(var1x, сди)))
                     )
               ))
               .then(
                  this.literal(сд5)
                     .then(this.argument(сдэ, IntegerArgumentType.integer(1, 999)).executes(var1x -> this.с(IntegerArgumentType.getInteger(var1x, сдь))))
               ))
            .then(this.literal(сд2).executes(var1x -> this.Ую())))
         .then(this.literal(сд6).executes(var1x -> this.УУ()));
   }

   private int Ую() {
      List var1 = this.ч().уА();
      if (var1.isEmpty()) {
         ChatMessages.show(сдю);
         return 1;
      } else {
         ChatMessages.show("Анархии (" + var1.size() + "): " + var1);
         return 1;
      }
   }

   private int method_38(int var1) {
      List var2 = this.ч().уА();
      if (var2.contains(var1)) {
         ChatMessages.show("Анархия " + var1 + " уже в списке.");
         return 1;
      } else if (var2.size() >= 10) {
         ChatMessages.show(сд8);
         return 1;
      } else {
         var2.add(var1);
         this.Н8();
         ChatMessages.show("Анархия " + var1 + " добавлена.");
         return 1;
      }
   }

   private int с(int var1) {
      if (!this.ч().уА().remove(Integer.valueOf(var1))) {
         ChatMessages.show("Анархия " + var1 + " не найдена.");
         return 1;
      } else {
         this.Н8();
         ChatMessages.show("Анархия " + var1 + " удалена.");
         return 1;
      }
   }
}
