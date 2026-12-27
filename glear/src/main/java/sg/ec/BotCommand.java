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
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

public final class BotCommand extends ClientCommand {
   private final BotSessionManager field_429__C_0zMj2RMMYqjeJIkH_iwmmks = BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks();
   private final Supplier<Collection<String>> field_429__Supplier_mgr7r7;
   private static final String ИМ = new String("bot");
   private static final String Ич = new String("list");
   private static final String Ип = new String("macro");
   private static final String ИЫ = new String("reload");
   private static final String И诶 = new String("list");
   private static final String ИБ = new String("stop");
   private static final String И西 = new String("status");
   private static final String ИК = new String("name");
   private static final String И弟 = new String("baritone");
   private static final String ИО = new String("command");
   private static final String ИВ = new String("cancel");
   private static final String ИЬ = new String("mine");
   private static final String ИУ = new String("build");
   private static final String Иб = new String("explore");
   private static final String ИС = new String("arguments");
   private static final String Ид = new String("farm");
   private static final String ИИ = new String("stop");
   private static final String И9 = new String("homes");
   private static final String Ик = new String("griefs");
   private static final String И3 = new String("autojoin");
   private static final String И衣 = new String("stop");
   private static final String ИХ = new String("return");
   private static final String И1 = new String("stop");
   private static final String Ин = new String("default");
   private static final String И_ = new String("reallyworld");
   private static final String И0 = new String("autofish");
   private static final String Иу = new String("staff");
   private static final String ИI = new String("automsg");
   private static final String Иы = new String("seconds");
   private static final double Иш = 86400.0;
   private static final String Иц = new String("message");
   private static final String field_39_415 = new String("control");
   private static final String field_39_417 = new String("follow");
   private static final String field_39_41d = new String("come");
   private static final String field_39_429 = new String("reconnect");
   private static final String field_39_430 = new String("control");
   private static final String field_39_441 = new String("chat");
   private static final String field_39_445 = new String("message");
   private static final String field_39_5fc5 = new String("connect");
   private static final String field_39_41f = new String("ip");
   private static final String field_39_444 = new String("disconnect");
   private static final String field_39_43b = new String("remove");
   private static final String field_39_414 = new String("disconnectall");
   private static final String field_39_428 = new String("goto");
   private static final String field_39_420 = new String("x");
   private static final double field_39_437 = -3.0E7;
   private static final double field_39_440 = 3.0E7;
   private static final String field_39_413 = new String("y");
   private static final double field_39_442 = -2048.0;
   private static final double field_39_410 = 2048.0;
   private static final String field_39_433 = new String("z");
   private static final double field_39_416 = -3.0E7;
   private static final double field_39_42d = 3.0E7;
   private static final String field_39_419 = new String("interact");
   private static final String field_39_424 = new String("break");
   private static final String field_39_42e = new String("x");
   private static final int field_39_44a = -30000000;
   private static final int field_39_41b = 30000000;
   private static final String field_39_4f = new String("y");
   private static final String field_39_422 = new String("z");
   private static final int field_39_427 = -30000000;
   private static final int field_39_432 = 30000000;
   private static final String field_39_436 = new String("slot");
   private static final String field_39_449 = new String("slot");
   private static final String field_39_37 = new String("use");
   private static final String field_39_6c = new String("drop");
   private static final String field_39_43e = new String("dropstack");
   private static final String field_39_42a = new String("close");
   private static final String field_39_439 = new String("click");
   private static final String field_39_42f = new String("quickmove");
   private static final String field_39_426 = new String("slot");
   private static final String field_39_34 = new String("move");
   private static final String field_39_44f = new String("from");
   private static final String field_39_35 = new String("to");
   private static final String field_39_44d = new String("inventory");
   private static final String field_39_32 = new String("group");
   private static final String field_39_36 = new String("start");
   private static final String field_39_38 = new String("stop");
   private static final String field_39_44e = new String("chat");
   private static final String field_39_43c = new String("message");
   private static final String field_39_44c = new String("group");
   private static final String field_39_438 = new String("proxy");
   private static final String field_39_435 = new String("check");
   private static final String field_39_41c = new String("import");
   private static final String field_39_447 = new String("group");
   private static final String field_39_43f = new String("file");
   private static final String field_39_42b = new String("history");
   private static final String field_39_8bf6 = new String("info");
   private static final String field_39_411 = new String("captcha");
   private static final String field_39_897f = new String("next");
   private static final String field_39_41a = new String("retry");
   private static final String field_39_5f1f = new String("list");
   private static final String field_39_41e = new String("nick");
   private static final String field_39_412 = new String("all");
   private static final String field_39_42c = new String("\\d{1,2}(-\\d{1,2})?");
   private static final String field_39_423 = new String("Нет сохранённых ботов");
   private static final String field_39_431 = new String("Нет подключённых ботов");
   private static final String field_39_421 = new String("Мир бота ещё не загружен");
   private static final String field_39_434 = new String("Нет подключённых ботов.");
   private static final String field_39_418 = new String("all");
   private static final String field_39_39 = new String("all");
   private static final String field_39_43a = new String("nick");
   private static final String field_39_33 = new String("nick");
   private static final String field_39_8863 = new String("История чата пуста");
   private static final String field_39_425 = new String("file");
   private static final String field_39_31 = new String("\"");
   private static final String field_39_43d = new String("\"");
   private static final long field_39_5f = 2000000L;
   private static final String field_39_30 = new String("Файл прокси больше 2 МБ");
   private static final String field_39_443 = new String("group");
   private static final String field_39_49 = new String("Не удалось прочитать файл прокси");
   private static final String field_39_44b = new String("nick");
   private static final String field_39_448 = new String("group");
   private static final String field_39_446 = new String("chat");
   private static final String кЕ = new String("message");
   private static final String кЗ = new String("group");
   private static final String кН = new String("*");
   private static final String кЩ = new String("all");
   private static final String ка = new String("all");
   private static final String кс = new String("nick");
   private static final String кх = new String("move");
   private static final String к必 = new String("from");
   private static final String кП = new String("to");
   private static final String кф = new String("nick");
   private static final String кл = new String("slot");
   private static final String кД = new String("nick");
   private static final String кШ = new String("nick");
   private static final String кР = new String("use");
   private static final String кз = new String("dropstack");
   private static final String кр = new String("drop");
   private static final String кГ = new String("dropstack");
   private static final String кт = new String("nick");
   private static final String кА = new String("slot");
   private static final String кг = new String("slot");
   private static final String кЖ = new String("nick");
   private static final String кЭ = new String("x");
   private static final String кЙ = new String("y");
   private static final String кФ = new String("z");
   private static final String кЮ = new String("nick");
   private static final String къ = new String("x");
   private static final String кЛ = new String("y");
   private static final String кO = new String("z");
   private static final String кТ = new String("Все боты отключены.");
   private static final String кЧ = new String("nick");
   private static final String кв = new String("Все боты отключены.");
   private static final String кж = new String("nick");
   private static final String кщ = new String("ip");
   private static final String к7 = new String("nick");
   private static final String кl = new String("nick");
   private static final String ко = new String("message");
   private static final String кЪ = new String("nick");
   private static final String кй = new String("control");
   private static final String кЯ = new String("Для управления камерой укажи ник одного бота");
   private static final String кЦ = new String("reconnect");
   private static final String к4 = new String("control");
   private static final String кя = new String("reconnect");
   private static final String к5 = new String("nick");
   private static final String кэ = new String("seconds");
   private static final String к2 = new String("message");
   private static final String к6 = new String("nick");
   private static final String к8 = new String("nick");
   private static final String кю = new String("nick");
   private static final String км = new String("nick");
   private static final String кь = new String("all");
   private static final String ки = new String("Использование: .bot autojoin <ник|all> <гриф|1-88> — бот сам зайдёт на гриф через меню 1.21.11");
   private static final String ке = new String("Диапазон 1-88 распределяет ботов по грифам; .bot autojoin stop — остановить");
   private static final String кМ = new String("Коротко: .bot autojoin 1-88 — все боты");
   private static final String кч = new String("nick");
   private static final String кп = new String("griefs");
   private static final String кЫ = new String("nick");
   private static final String к诶 = new String("Использование: .bot autojoin <ник|all> <гриф|1-88>");
   private static final String кБ = new String("all");
   private static final String к西 = new String("nick");
   private static final String кК = new String("homes");
   private static final String к弟 = new String("nick");
   private static final String кО = new String(
      "Использование: .bot farm <nick|all> [домов] — без числа идёт до двух пустых домов подряд; .bot farm stop — остановить"
   );
   private static final String кВ = new String("nick");
   private static final String кЬ = new String("arguments");
   private static final String кУ = new String("nick");
   private static final String кб = new String("nick");
   private static final String кС = new String("cancel");
   private static final String кд = new String("nick");
   private static final String кИ = new String("command");
   private static final String к9 = new String("nick");
   private static final String кк = new String("name");
   private static final String к3 = new String("nick");
   private static final String к衣 = new String("nick");
   private static final String кХ = new String(", ");
   private static final String к1 = new String("nick");

   private int _ч() {
      List<BotSession> var1 = this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_433__List_1wvunsu();
      if (var1.isEmpty()) {
         ChatMessages.show(field_39_434);
      } else {
         for (BotSession var3 : var1) {
            ChatMessages.show(var3.nickname() + " — " + var3.address() + " — " + var3.status());
         }
      }

      return 1;
   }

   private RequiredArgumentBuilder<ClientSuggestionProvider, String> method_432__RequiredArgumentBuilder_16fylsi() {
      return this.в(true);
   }

   private int и(String var1, String var2) {
      return this.в(
         () -> this.в(
               var1,
               true,
               var3 -> {
                  String var4 = var2;
                  if (I(var1) && var2 == null) {
                     var4 = this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks
                        .method_412__List_1wvunsu()
                        .stream()
                        .filter(var1xxx -> var1xxx.nickname().equalsIgnoreCase(var3))
                        .map(BotSessionManager.SavedBot::address)
                        .findFirst()
                        .orElse(null);
                  }

                  this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.е(var3, var4);
               }
            )
      );
   }

   private int в(Runnable var1) {
      try {
         var1.run();
      } catch (IllegalStateException | IllegalArgumentException var3) {
         ChatMessages.show(var3.getMessage());
      }

      return 1;
   }

   private static boolean method_418__boolean(String var0) {
      return var0 != null && var0.matches(field_39_42c);
   }

   private static boolean I(String var0) {
      return var0.equalsIgnoreCase(field_39_412);
   }

   public BotCommand() {
      this(null);
   }

   List<String> в(String var1, boolean var2) {
      if (!I(var1)) {
         return List.of(var1);
      } else {
         TreeMap<String, String> var3 = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
         if (this.field_429__Supplier_mgr7r7 != null) {
            for (String var5 : this.field_429__Supplier_mgr7r7.get()) {
               var3.put(var5, var5);
            }
         } else {
            if (var2) {
               for (BotSessionManager.SavedBot var8 : this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_412__List_1wvunsu()) {
                  var3.put(var8.nickname(), var8.nickname());
               }
            }

            for (BotSession var9 : this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_433__List_1wvunsu()) {
               var3.put(var9.nickname(), var9.nickname());
            }
         }

         return var3.values().stream().filter(var0 -> !I(var0)).toList();
      }
   }

   BotCommand(Supplier<Collection<String>> var1) {
      super(ИМ);
      this.field_429__Supplier_mgr7r7 = var1;
   }

   private int к(String var1) {
      ChatMessages.show("Инвентарь бота " + var1 + ":");
      LocalPlayer var2 = this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_41a__LocalPlayer_w4tbgu(var1);
      if (var2 == null) {
         ChatMessages.show(field_39_421);
         return 1;
      } else {
         AbstractContainerMenu var3 = var2.containerMenu;
         ChatMessages.show("Слоты контейнера: 0–" + (var3.slots.size() - 1) + ", выбранная панель: " + (var2.getInventory().getSelectedSlot() + 1));

         for (int var4 = 0; var4 < var3.slots.size(); var4++) {
            ItemStack var5 = var3.getSlot(var4).getItem();
            if (!var5.isEmpty()) {
               ChatMessages.show(var4 + ": " + var5.getHoverName().getString() + " × " + var5.getCount());
            }
         }

         return 1;
      }
   }

   private void в(String var1, boolean var2, Consumer<String> var3) {
      List<String> var4 = this.в(var1, var2);
      if (var4.isEmpty()) {
         throw new IllegalStateException(var2 ? field_39_423 : field_39_431);
      } else {
         for (String var6 : var4) {
            try {
               var3.accept(var6);
            } catch (IllegalStateException | IllegalArgumentException var8) {
               ChatMessages.show("Бот " + var6 + ": " + var8.getMessage());
            }
         }
      }
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.executes(var1x -> {
         this.printHelp(DimasikClient.getInstance().getManagers().getCommands().getPrefix().toString());
         return this._ч();
      });
      var1.then(
         ((LiteralArgumentBuilder)this.literal(Ич).executes(var1x -> this._ч()))
            .then(
               this.method_432__RequiredArgumentBuilder_16fylsi()
                  .executes(
                     var1x -> this.в(
                           () -> this.в(
                                 StringArgumentType.getString(var1x, к1),
                                 true,
                                 var1xxx -> {
                                    BotSession var2 = this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1xxx);
                                    ChatMessages.show(
                                       var1xxx
                                          + " — "
                                          + (var2 == null ? this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.诶(var1xxx) : var2.address() + " — " + var2.status())
                                    );
                                 }
                              )
                        )
                  )
            )
      );
      var1.then(
         ((LiteralArgumentBuilder)((LiteralArgumentBuilder)this.literal(Ип).then(this.literal(ИЫ).executes(var1x -> this.в(() -> {
                     this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.lк();
                     ChatMessages.show("Макросы загружены: " + this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_5f1f__Path_cmjjww().toAbsolutePath());
                  }))))
               .then(
                  this.literal(И诶)
                     .executes(
                        var1x -> this.в(
                              () -> ChatMessages.show("Макросы: " + String.join(кХ, this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_42d__List_1wvunsu()))
                           )
                     )
               ))
            .then(
               ((RequiredArgumentBuilder)((RequiredArgumentBuilder)this.method_432__RequiredArgumentBuilder_16fylsi()
                        .then(
                           this.literal(ИБ)
                              .executes(
                                 var1x -> this.в(() -> this.в(StringArgumentType.getString(var1x, к衣), false, this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks::нб))
                              )
                        ))
                     .then(
                        this.literal(И西)
                           .executes(
                              var1x -> this.в(() -> this.в(StringArgumentType.getString(var1x, к3), false, this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks::нЦ))
                           )
                     ))
                  .then(
                     this.argument(ИК, StringArgumentType.word())
                        .suggests((var1x, var2) -> {
                           for (String var4 : this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_42d__List_1wvunsu()) {
                              if (var4.toLowerCase(Locale.ROOT).startsWith(var2.getRemainingLowerCase())) {
                                 var2.suggest(var4);
                              }
                           }

                           return var2.buildFuture();
                        })
                        .executes(
                           var1x -> this.в(
                                 () -> this.в(
                                       StringArgumentType.getString(var1x, к9),
                                       false,
                                       var2 -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_431__void(var2, StringArgumentType.getString(var1x, кк))
                                    )
                              )
                        )
                  )
            )
      );
      var1.then(
         this.literal(И弟)
            .then(
               this.method_432__RequiredArgumentBuilder_16fylsi()
                  .then(
                     this.argument(ИО, StringArgumentType.greedyString())
                        .executes(
                           var1x -> this.в(
                                 () -> this.в(
                                       StringArgumentType.getString(var1x, кд),
                                       false,
                                       var2 -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.в(var2, StringArgumentType.getString(var1x, кИ))
                                    )
                              )
                        )
                  )
            )
      );
      var1.then(
         this.literal(ИВ)
            .then(
               this.method_432__RequiredArgumentBuilder_16fylsi()
                  .executes(
                     var1x -> this.в(
                           () -> this.в(StringArgumentType.getString(var1x, кб), false, var1xxx -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.в(var1xxx, кС))
                        )
                  )
            )
      );

      for (String var5 : new String[]{ИЬ, ИУ, Иб}) {
         var1.then(
            this.literal(var5)
               .then(
                  ((RequiredArgumentBuilder)this.method_432__RequiredArgumentBuilder_16fylsi()
                        .executes(
                           var2 -> this.в(
                                 () -> this.в(
                                       StringArgumentType.getString(var2, кУ), false, var2xx -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.в(var2xx, var5)
                                    )
                              )
                        ))
                     .then(
                        this.argument(ИС, StringArgumentType.greedyString())
                           .executes(
                              var2 -> this.в(
                                    () -> this.в(
                                          StringArgumentType.getString(var2, кВ),
                                          false,
                                          var3 -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.в(var3, var5 + " " + StringArgumentType.getString(var2, кЬ))
                                       )
                                 )
                           )
                     )
               )
         );
      }

      var1.then(
         ((LiteralArgumentBuilder)((LiteralArgumentBuilder)this.literal(Ид).executes(var0 -> {
               ChatMessages.show(кО);
               return 1;
            })).then(this.literal(ИИ).executes(var1x -> this.в(this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks::lф))))
            .then(
               ((RequiredArgumentBuilder)this.method_432__RequiredArgumentBuilder_16fylsi()
                     .executes(var1x -> this.в(() -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.К(StringArgumentType.getString(var1x, к弟), 0))))
                  .then(
                     this.argument(И9, IntegerArgumentType.integer(1, 100))
                        .executes(
                           var1x -> this.в(
                                 () -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks
                                       .К(StringArgumentType.getString(var1x, к西), IntegerArgumentType.getInteger(var1x, кК))
                              )
                        )
                  )
            )
      );
      RequiredArgumentBuilder var10 = (RequiredArgumentBuilder)this.method_432__RequiredArgumentBuilder_16fylsi().executes(var1x -> this.в(() -> {
            String var2 = StringArgumentType.getString(var1x, кЫ);
            if (!method_418__boolean(var2)) {
               throw new IllegalArgumentException(к诶);
            } else {
               this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_6c__void(кБ, var2);
            }
         }));
      var10.then(
         this.argument(Ик, StringArgumentType.word())
            .executes(
               var1x -> this.в(
                     () -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks
                           .method_6c__void(StringArgumentType.getString(var1x, кч), StringArgumentType.getString(var1x, кп))
                  )
            )
      );
      var1.then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)this.literal(И3).executes(var0 -> {
         ChatMessages.show(ки);
         ChatMessages.show(ке);
         ChatMessages.show(кМ);
         return 1;
      })).then(this.literal(И衣).executes(var1x -> this.в(this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks::lД)))).then(var10));
      var1.then(this.literal(ИХ).executes(var1x -> {
         this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.lЭ();
         return 1;
      }));
      var1.then(
         ((LiteralArgumentBuilder)this.literal(И1).executes(var1x -> this.в(() -> this.в(кь, false, this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks::нФ))))
            .then(
               this.method_432__RequiredArgumentBuilder_16fylsi()
                  .executes(var1x -> this.в(() -> this.в(StringArgumentType.getString(var1x, км), false, this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks::нФ)))
            )
      );
      RequiredArgumentBuilder var11 = (RequiredArgumentBuilder)this.method_432__RequiredArgumentBuilder_16fylsi()
         .executes(var1x -> this.в(() -> this.в(StringArgumentType.getString(var1x, кю), false, this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks::не)));

      for (String var7 : new String[]{Ин, И_}) {
         var11.then(
            this.literal(var7)
               .executes(
                  var2 -> this.в(
                        () -> this.в(StringArgumentType.getString(var2, к8), false, var2xx -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.Ц(var2xx, var7))
                     )
               )
         );
      }

      var1.then(this.literal(И0).then(var11));
      var1.then(
         this.literal(Иу)
            .then(
               this.method_432__RequiredArgumentBuilder_16fylsi()
                  .executes(var1x -> this.в(() -> this.в(StringArgumentType.getString(var1x, к6), false, this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks::нl)))
            )
      );
      var1.then(
         this.literal(ИI)
            .then(
               this.method_432__RequiredArgumentBuilder_16fylsi()
                  .then(
                     this.argument(Иы, DoubleArgumentType.doubleArg(1.0, 86400.0))
                        .then(
                           this.argument(Иц, StringArgumentType.greedyString())
                              .executes(
                                 var1x -> this.в(
                                       () -> this.в(
                                             StringArgumentType.getString(var1x, к5),
                                             false,
                                             var2 -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks
                                                   .К(var2, DoubleArgumentType.getDouble(var1x, кэ), StringArgumentType.getString(var1x, к2))
                                          )
                                    )
                              )
                        )
                  )
            )
      );

      for (String var31 : new String[]{field_39_415, field_39_417, field_39_41d, field_39_429}) {
         var1.then(this.literal(var31).then(this.в(!var31.equals(field_39_430)).executes(var2 -> this.в(() -> {
               String var3 = StringArgumentType.getString(var2, кЪ);
               if (var31.equals(кй) && I(var3)) {
                  throw new IllegalArgumentException(кЯ);
               } else {
                  this.в(var3, var31.equals(кЦ), var2xx -> {
                     switch (var31) {
                        case "control":
                           this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.нц(var2xx);
                           break;
                        case "reconnect":
                           this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.нв(var2xx);
                           break;
                        default:
                           this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.З(var2xx, var31);
                     }
                  });
               }
            }))));
      }

      var1.then(
         this.literal(field_39_441)
            .then(
               this.method_432__RequiredArgumentBuilder_16fylsi()
                  .then(this.argument(field_39_445, StringArgumentType.greedyString()).executes(var1x -> this.в(() -> {
                        String var2 = StringArgumentType.getString(var1x, кl);
                        String var3 = StringArgumentType.getString(var1x, ко);
                        if (I(var2)) {
                           this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.нр(var3);
                        } else {
                           this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.Ф(var2, var3);
                        }
                     })))
            )
      );
      var1.then(
         this.literal(field_39_5fc5)
            .then(
               ((RequiredArgumentBuilder)this.method_432__RequiredArgumentBuilder_16fylsi()
                     .executes(var1x -> this.и(StringArgumentType.getString(var1x, к7), (String)null)))
                  .then(
                     this.argument(field_39_41f, StringArgumentType.greedyString())
                        .executes(var1x -> this.и(StringArgumentType.getString(var1x, кж), StringArgumentType.getString(var1x, кщ)))
                  )
            )
      );

      for (String var32 : new String[]{field_39_444, field_39_43b}) {
         var1.then(this.literal(var32).then(this.method_432__RequiredArgumentBuilder_16fylsi().executes(var1x -> {
            String var2 = StringArgumentType.getString(var1x, кЧ);
            if (I(var2)) {
               this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.lг();
               ChatMessages.show(кв);
            } else {
               this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.нЗ(var2);
            }

            return 1;
         })));
      }

      var1.then(this.literal(field_39_414).executes(var1x -> {
         this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.lг();
         ChatMessages.show(кТ);
         return 1;
      }));
      var1.then(
         this.literal(field_39_428)
            .then(
               this.method_432__RequiredArgumentBuilder_16fylsi()
                  .then(
                     this.argument(field_39_420, DoubleArgumentType.doubleArg(-3.0E7, 3.0E7))
                        .then(
                           this.argument(field_39_413, DoubleArgumentType.doubleArg(-2048.0, 2048.0))
                              .then(
                                 this.argument(field_39_433, DoubleArgumentType.doubleArg(-3.0E7, 3.0E7))
                                    .executes(
                                       var1x -> this.в(
                                             () -> this.в(
                                                   StringArgumentType.getString(var1x, кЮ),
                                                   false,
                                                   var2 -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks
                                                         .К(
                                                            var2,
                                                            DoubleArgumentType.getDouble(var1x, къ),
                                                            DoubleArgumentType.getDouble(var1x, кЛ),
                                                            DoubleArgumentType.getDouble(var1x, кO)
                                                         )
                                                )
                                          )
                                    )
                              )
                        )
                  )
            )
      );

      for (String var33 : new String[]{field_39_419, field_39_424}) {
         var1.then(
            this.literal(var33)
               .then(
                  this.method_432__RequiredArgumentBuilder_16fylsi()
                     .then(
                        this.argument(field_39_42e, IntegerArgumentType.integer(-30000000, 30000000))
                           .then(
                              this.argument(field_39_4f, IntegerArgumentType.integer(-2048, 2048))
                                 .then(
                                    this.argument(field_39_422, IntegerArgumentType.integer(-30000000, 30000000))
                                       .executes(
                                          var2 -> this.в(
                                                () -> this.в(
                                                      StringArgumentType.getString(var2, кЖ),
                                                      false,
                                                      var3 -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks
                                                            .К(
                                                               var3,
                                                               var33,
                                                               IntegerArgumentType.getInteger(var2, кЭ),
                                                               IntegerArgumentType.getInteger(var2, кЙ),
                                                               IntegerArgumentType.getInteger(var2, кФ)
                                                            )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
      }

      var1.then(
         this.literal(field_39_436)
            .then(
               this.method_432__RequiredArgumentBuilder_16fylsi()
                  .then(
                     this.argument(field_39_449, IntegerArgumentType.integer(1, 9))
                        .executes(
                           var1x -> this.в(
                                 () -> this.в(
                                       StringArgumentType.getString(var1x, кт),
                                       false,
                                       var2 -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.К(var2, кА, IntegerArgumentType.getInteger(var1x, кг), 0, 0)
                                    )
                              )
                        )
                  )
            )
      );

      for (String var34 : new String[]{field_39_37, field_39_6c, field_39_43e, field_39_42a}) {
         var1.then(
            this.literal(var34)
               .then(
                  this.method_432__RequiredArgumentBuilder_16fylsi()
                     .executes(
                        var2 -> this.в(
                              () -> {
                                 String var3 = StringArgumentType.getString(var2, кШ);
                                 if (var34.equals(кР)) {
                                    BotContainerPresentation.setMirroredSessions(this.в(var3, false));
                                 }

                                 this.в(
                                    var3,
                                    false,
                                    var2xx -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks
                                          .К(var2xx, var34.equals(кз) ? кр : var34, var34.equals(кГ) ? 1 : 0, 0, 0)
                                 );
                              }
                           )
                     )
               )
         );
      }

      RequiredArgumentBuilder var17 = (RequiredArgumentBuilder)this.method_432__RequiredArgumentBuilder_16fylsi()
         .executes(var1x -> this.в(() -> this.в(StringArgumentType.getString(var1x, кД), false, this::к)));

      for (String var8 : new String[]{field_39_439, field_39_42f}) {
         var17.then(
            this.literal(var8)
               .then(
                  this.argument(field_39_426, IntegerArgumentType.integer(0))
                     .executes(
                        var2 -> this.в(
                              () -> this.в(
                                    StringArgumentType.getString(var2, кф),
                                    false,
                                    var3 -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.К(var3, var8, IntegerArgumentType.getInteger(var2, кл), 0, 0)
                                 )
                           )
                     )
               )
         );
      }

      var17.then(
         this.literal(field_39_34)
            .then(
               this.argument(field_39_44f, IntegerArgumentType.integer(0))
                  .then(
                     this.argument(field_39_35, IntegerArgumentType.integer(0))
                        .executes(
                           var1x -> this.в(
                                 () -> this.в(
                                       StringArgumentType.getString(var1x, кс),
                                       false,
                                       var2 -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks
                                             .К(var2, кх, IntegerArgumentType.getInteger(var1x, к必), IntegerArgumentType.getInteger(var1x, кП), 0)
                                    )
                              )
                        )
                  )
            )
      );
      var1.then(this.literal(field_39_44d).then(var17));
      RequiredArgumentBuilder var24 = this.argument(field_39_32, StringArgumentType.word()).suggests((var1x, var2) -> {
         var2.suggest(кН);
         if (кЩ.startsWith(var2.getRemainingLowerCase())) {
            var2.suggest(ка);
         }

         for (String var4 : this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_30__List_1wvunsu()) {
            if (var4.toLowerCase(Locale.ROOT).startsWith(var2.getRemainingLowerCase())) {
               var2.suggest(var4);
            }
         }

         return var2.buildFuture();
      });

      for (String var9 : new String[]{field_39_36, field_39_38}) {
         var24.then(
            this.literal(var9).executes(var2 -> this.в(() -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.е(StringArgumentType.getString(var2, кЗ), var9, "")))
         );
      }

      var24.then(
         this.literal(field_39_44e)
            .then(
               this.argument(field_39_43c, StringArgumentType.greedyString())
                  .executes(
                     var1x -> this.в(
                           () -> this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks
                                 .е(StringArgumentType.getString(var1x, field_39_448), field_39_446, StringArgumentType.getString(var1x, кЕ))
                        )
                  )
            )
      );
      var1.then(this.literal(field_39_44c).then(var24));
      var1.then(
         ((LiteralArgumentBuilder)this.literal(field_39_438)
               .then(
                  this.literal(field_39_435)
                     .then(
                        this.method_432__RequiredArgumentBuilder_16fylsi()
                           .executes(
                              var1x -> this.в(
                                    () -> this.в(StringArgumentType.getString(var1x, field_39_44b), true, this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks::н_)
                                 )
                           )
                     )
               ))
            .then(
               this.literal(field_39_41c)
                  .then(
                     this.argument(field_39_447, StringArgumentType.word())
                        .then(
                           this.argument(field_39_43f, StringArgumentType.greedyString())
                              .executes(
                                 var1x -> this.в(
                                       () -> {
                                          try {
                                             String var2 = StringArgumentType.getString(var1x, field_39_425).trim();
                                             if (var2.startsWith(field_39_31) && var2.endsWith(field_39_43d)) {
                                                var2 = var2.substring(1, var2.length() - 1);
                                             }

                                             Path var3 = Path.of(var2);
                                             if (!var3.isAbsolute()) {
                                                var3 = Minecraft.getInstance().gameDirectory.toPath().resolve(var3);
                                             }

                                             if (Files.size(var3) > 2000000L) {
                                                throw new IllegalArgumentException(field_39_30);
                                             } else {
                                                int var4 = this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks
                                                   .method_431__int(Files.readString(var3), StringArgumentType.getString(var1x, field_39_443));
                                                ChatMessages.show("Прокси назначены ботам: " + var4);
                                             }
                                          } catch (IOException var5x) {
                                             throw new IllegalArgumentException(field_39_49);
                                          }
                                       }
                                    )
                              )
                        )
                  )
            )
      );
      var1.then(
         this.literal(field_39_42b)
            .then(
               this.method_432__RequiredArgumentBuilder_16fylsi()
                  .executes(var1x -> this.в(() -> this.в(StringArgumentType.getString(var1x, field_39_33), true, var1xxx -> {
                           ChatMessages.show("История бота " + var1xxx + ":");
                           List<String> var2 = this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.l(var1xxx);

                           for (String var4 : var2.subList(Math.max(0, var2.size() - 20), var2.size())) {
                              ChatMessages.show(ChatLinks.makeClickable(var4));
                           }

                           if (var2.isEmpty()) {
                              ChatMessages.show(field_39_8863);
                           }
                        })))
            )
      );
      var1.then(
         this.literal(field_39_8bf6)
            .then(
               this.method_432__RequiredArgumentBuilder_16fylsi()
                  .executes(
                     var1x -> this.в(
                           () -> this.в(
                                 StringArgumentType.getString(var1x, field_39_43a),
                                 true,
                                 var1xxx -> {
                                    BotSession var2 = this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_418__rpp1dTKyPPBFM5Qe_cvw0er(var1xxx);
                                    if (var2 != null) {
                                       ChatMessages.show(var1xxx + ": " + var2.versionName() + ", " + var2.proxyName() + ", пинг: " + var2.ping() + " мс");
                                    }

                                    ChatMessages.show(
                                       var1xxx
                                          + " — состояние: "
                                          + this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.诶(var1xxx)
                                          + "; последнее отключение: "
                                          + this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.о(var1xxx)
                                    );
                                 }
                              )
                        )
                  )
            )
      );
      var1.then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)this.literal(field_39_411).then(this.literal(field_39_897f).executes(var1x -> {
         this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.l1();
         return 1;
      }))).then(this.literal(field_39_41a).executes(var1x -> {
         this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.lз();
         return 1;
      }))).then(this.literal(field_39_5f1f).executes(var1x -> {
         for (BotSessionManager.CaptchaLink var3 : this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_42b__List_1wvunsu()) {
            ChatMessages.show("Капча: " + var3.nickname());
         }

         return 1;
      })));
   }

   private RequiredArgumentBuilder<ClientSuggestionProvider, String> в(boolean var1) {
      return this.argument(field_39_41e, StringArgumentType.word()).suggests((var2, var3) -> {
         TreeMap<String, String> var4 = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
         if (this.field_429__Supplier_mgr7r7 != null) {
            for (String var6 : this.field_429__Supplier_mgr7r7.get()) {
               var4.put(var6, var6);
            }
         } else {
            for (BotSessionManager.SavedBot var11 : this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_412__List_1wvunsu()) {
               var4.put(var11.nickname(), var11.nickname());
            }

            for (BotSession var12 : this.field_429__C_0zMj2RMMYqjeJIkH_iwmmks.method_433__List_1wvunsu()) {
               var4.put(var12.nickname(), var12.nickname());
            }
         }

         String var10 = var3.getRemainingLowerCase();
         if (var1 && field_39_418.startsWith(var10)) {
            var3.suggest(field_39_39);
         }

         for (String var7 : var4.values()) {
            if (!I(var7) && var7.toLowerCase(Locale.ROOT).startsWith(var10)) {
               var3.suggest(var7);
            }
         }

         return var3.buildFuture();
      });
   }
}
