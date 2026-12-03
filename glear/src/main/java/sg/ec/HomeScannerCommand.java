package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.world.entity.player.Player;

public final class HomeScannerCommand extends ClientCommand {
   private static final String field_36_448 = new String("findpos");
   private static final String field_36_446 = new String("scan");
   private static final String field_38_415 = new String("last");
   private static final String field_38_417 = new String("sethome");
   private static final String field_38_41d = new String("count");
   private static final String field_38_429 = new String("start");
   private static final String field_38_430 = new String("stop");
   private static final String field_38_441 = new String("list");
   private static final String field_38_445 = new String("clear");
   private static final String field_38_5fc5 = new String("x");
   private static final double field_38_41f = -3.0E7;
   private static final double field_38_444 = 3.0E7;
   private static final String field_38_43b = new String("z");
   private static final double field_38_414 = -3.0E7;
   private static final double field_38_428 = 3.0E7;
   private static final String field_38_420 = new String("nickname");
   private static final String field_38_437 = new String("FindPos: сначала зайди на сервер.");
   private static final String field_38_440 = new String("HomeScanner не зарегистрирован в ModuleManagers");
   private static final String field_38_413 = new String("nickname");
   private static final String field_38_442 = new String("x");
   private static final String field_38_410 = new String("z");
   private static final String field_38_433 = new String("координатам");
   private static final String field_38_416 = new String("count");
   private static final String field_38_42d = new String("start");
   private static final String field_38_419 = new String("count");
   private static final String field_38_424 = new String("last");

   public HomeScannerCommand() {
      super(field_36_448);
   }

   private static void O(String var0) {
      if (MinecraftAccess.MC.player != null && MinecraftAccess.MC.level != null && MinecraftAccess.MC.getConnection() != null) {
         PartyController var1 = PartyController.method_418__lPc430LIkyo22MjR_waxm6x();
         long var2 = System.nanoTime();

         for (PartyStateStore.PositionState var5 : var1.method_445__Map_i9eozg().values()) {
            PartyPosition var6 = var5.getPosition();
            if (var0.equalsIgnoreCase(var6.name()) || var0.equalsIgnoreCase(var6.member())) {
               if (!var1.И(var6)) {
                  ChatMessages.show("FindPos: игрок " + var0 + " находится на другом сервере или в другом измерении.");
                  return;
               }

               Player var7 = MinecraftAccess.MC.level.getPlayerByUUID(var6.uuid());
               double var8 = var7 != null && !var7.isRemoved() ? var7.getX() : var5.Ы(var2);
               double var10 = var7 != null && !var7.isRemoved() ? var7.getZ() : var5.诶(var2);
               method_420__HomeScannerModule_y8zwp5().о(var8, var10, var0);
               return;
            }
         }

         for (Player var13 : MinecraftAccess.MC.level.players()) {
            if (var13 != MinecraftAccess.MC.player && !var13.isRemoved()) {
               String var14 = var13.getGameProfile().name();
               if (var1.method_418__boolean(var13.getUUID(), var14)) {
                  String var15 = var1.method_418__String_10kvj7p(var13.getUUID(), var14);
                  if (var0.equalsIgnoreCase(var14) || var0.equalsIgnoreCase(var15)) {
                     method_420__HomeScannerModule_y8zwp5().о(var13.getX(), var13.getZ(), var0);
                     return;
                  }
               }
            }
         }

         ChatMessages.show("FindPos: нет координат игрока '" + var0 + "' в пати. Проверь, что он в пати и передаёт свою позицию.");
      } else {
         ChatMessages.show(field_38_437);
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.executes(var0 -> {
         method_420__HomeScannerModule_y8zwp5().Я9();
         return 1;
      });
      var1.then(((LiteralArgumentBuilder)this.literal(field_36_446).executes(var0 -> {
         method_420__HomeScannerModule_y8zwp5().method_434__void(100);
         return 1;
      })).then(this.argument(field_38_415, IntegerArgumentType.integer(1, 100)).executes(var0 -> {
         method_420__HomeScannerModule_y8zwp5().method_434__void(IntegerArgumentType.getInteger(var0, field_38_424));
         return 1;
      })));
      var1.then(
         this.literal(field_38_417)
            .then(
               ((RequiredArgumentBuilder)this.argument(field_38_41d, IntegerArgumentType.integer(1, 100)).executes(var0 -> {
                     method_420__HomeScannerModule_y8zwp5().щ(IntegerArgumentType.getInteger(var0, field_38_419));
                     return 1;
                  }))
                  .then(
                     this.argument(field_38_429, IntegerArgumentType.integer(1, 100))
                        .executes(
                           var0 -> {
                              method_420__HomeScannerModule_y8zwp5()
                                 .method_38(IntegerArgumentType.getInteger(var0, field_38_416), IntegerArgumentType.getInteger(var0, field_38_42d));
                              return 1;
                           }
                        )
                  )
            )
      );
      var1.then(this.literal(field_38_430).executes(var0 -> {
         method_420__HomeScannerModule_y8zwp5().Яо();
         return 1;
      }));
      var1.then(this.literal(field_38_441).executes(var0 -> {
         method_420__HomeScannerModule_y8zwp5().Я衣();
         return 1;
      }));
      var1.then(this.literal(field_38_445).executes(var0 -> {
         method_420__HomeScannerModule_y8zwp5().Я8();
         return 1;
      }));
      var1.then(
         this.argument(field_38_5fc5, DoubleArgumentType.doubleArg(-3.0E7, 3.0E7))
            .then(
               this.argument(field_38_43b, DoubleArgumentType.doubleArg(-3.0E7, 3.0E7))
                  .executes(
                     var0 -> {
                        method_420__HomeScannerModule_y8zwp5()
                           .о(DoubleArgumentType.getDouble(var0, field_38_442), DoubleArgumentType.getDouble(var0, field_38_410), field_38_433);
                        return 1;
                     }
                  )
            )
      );
      var1.then(this.argument(field_38_420, StringArgumentType.word()).executes(var0 -> {
         O(StringArgumentType.getString(var0, field_38_413));
         return 1;
      }));
   }

   private static HomeScannerModule method_420__HomeScannerModule_y8zwp5() {
      HomeScannerModule var0 = HomeScannerModule.method_43e__HomeScannerModule_y8zwp5();
      if (var0 == null) {
         throw new IllegalStateException(field_38_440);
      } else {
         return var0;
      }
   }
}
