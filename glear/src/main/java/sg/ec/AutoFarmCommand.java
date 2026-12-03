package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.core.BlockPos;

public final class AutoFarmCommand extends ClientCommand implements MinecraftAccess {
   private static final String хЮО = new String("autofarm");
   private static final String хЮВ = new String("me");
   private static final String хЮЬ = new String("x");
   private static final String хЮУ = new String("y");
   private static final String хЮб = new String("z");
   private static final String хЮС = new String("backcommand");
   private static final String хЮд = new String("command");
   private static final String хЮИ = new String("reset");
   private static final String хЮ9 = new String("Точки очищены");
   private static final String хЮк = new String("command");
   private static final String хЮ3 = new String("x");
   private static final String хЮ衣 = new String("y");
   private static final String хЮХ = new String("z");
   private static final String хЮ1 = new String(".autofarm pos1|pos2 me|<x> <y> <z>; backcommand <команда>; reset");

   private AutoFarmModule method_42f__AutoFarmModule_12y2m92() {
      return DimasikClient.getInstance().getManagers().getModules().getAutoFarm();
   }

   public AutoFarmCommand() {
      super(хЮО);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.executes(var0 -> {
         ChatMessages.show(хЮ1);
         return 1;
      });

      for (int var2 = 1; var2 <= 2; var2++) {
         int var3 = var2;
         var1.then(
            ((LiteralArgumentBuilder)this.literal("pos" + var2)
                  .then(
                     this.literal(хЮВ)
                        .executes(
                           var2x -> MC.player == null
                                 ? 0
                                 : this.Я(var3, BlockPos.containing(MC.player.getX(), MC.player.getY() + (double)(var3 == 1 ? -5 : 5), MC.player.getZ()))
                        )
                  ))
               .then(
                  this.argument(хЮЬ, IntegerArgumentType.integer())
                     .then(
                        this.argument(хЮУ, IntegerArgumentType.integer())
                           .then(
                              this.argument(хЮб, IntegerArgumentType.integer())
                                 .executes(
                                    var2x -> this.Я(
                                          var3,
                                          new BlockPos(
                                             IntegerArgumentType.getInteger(var2x, хЮ3),
                                             IntegerArgumentType.getInteger(var2x, хЮ衣),
                                             IntegerArgumentType.getInteger(var2x, хЮХ)
                                          )
                                       )
                                 )
                           )
                     )
               )
         );
      }

      var1.then(((LiteralArgumentBuilder)this.literal(хЮС).executes(var1x -> {
         ChatMessages.show("Команда возврата: /" + this.method_42f__AutoFarmModule_12y2m92().лд());
         return 1;
      })).then(this.argument(хЮд, StringArgumentType.greedyString()).executes(var1x -> {
         this.method_42f__AutoFarmModule_12y2m92().ью(StringArgumentType.getString(var1x, хЮк));
         return 1;
      })));
      var1.then(this.literal(хЮИ).executes(var1x -> {
         this.method_42f__AutoFarmModule_12y2m92().Ь(null);
         this.method_42f__AutoFarmModule_12y2m92().р(null);
         ChatMessages.show(хЮ9);
         return 1;
      }));
   }

   private int Я(int var1, BlockPos var2) {
      if (var1 == 1) {
         this.method_42f__AutoFarmModule_12y2m92().Ь(var2);
      } else {
         this.method_42f__AutoFarmModule_12y2m92().р(var2);
      }

      ChatMessages.show(var1 + " точка: " + var2.toShortString());
      return 1;
   }
}
