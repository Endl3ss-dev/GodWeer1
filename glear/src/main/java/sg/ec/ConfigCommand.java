package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.io.File;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.Util;

public class ConfigCommand extends ClientCommand {
   private final StringChoiceArgument stringChoiceArgument = new StringChoiceArgument();
   private final EventListener<ChatScreenInitEvent> chatScreenInitEventListener = this::с;
   private static final String хВЗ = new String("config");
   private static final String хВН = new String("cfg");
   private static final String хВЩ = new String("saveall");
   private static final String хВа = new String("loadall");
   private static final String хВс = new String("upload");
   private static final String хВх = new String("name");
   private static final String хВ必 = new String("site");
   private static final String хВП = new String("save");
   private static final String хВф = new String("name");
   private static final String хВл = new String("load");
   private static final String хВД = new String("name");
   private static final String хВШ = new String("module");
   private static final String хВР = new String("dir");
   private static final String хВз = new String("list");
   private static final String хВр = new String("remove");
   private static final String хВГ = new String("config");
   private static final String хВт = new String("reset");
   private static final String хВА = new String("DimasikRoot");
   private static final String хВг = new String("[+]");
   private static final String хВЖ = new String(" ");
   private static final String хВЭ = new String("[x]");
   private static final String хВЙ = new String(" ");
   private static final String хВФ = new String("config");
   private static final String хВЮ = new String("Не удалось удалить конфиг!");
   private static final String хВъ = new String("Данного файла не существует!");
   private static final String хВЛ = new String("У вас отсутствуют конфиги!");
   private static final String хВO = new String("DimasikRoot");
   private static final String хВТ = new String("DimasikRoot");
   private static final String хВЧ = new String("/Dimas/dimasik/configs/custom/");
   private static final String хВв = new String("Успешно открыл папку с конфигами.");
   private static final String хВж = new String("module");
   private static final String хВщ = new String("name");
   private static final String хВ7 = new String("dimasik/configs/custom");
   private static final String хВl = new String("Модуль не найден!");
   private static final String хВо = new String("name");
   private static final String хВЪ = new String("dimasik/configs/custom");
   private static final String хВй = new String("name");
   private static final String хВЯ = new String("dimasik/configs/custom");
   private static final String хВЦ = new String("name");
   private static final String хВ4 = new String("Успешно загрузил все настройки.");
   private static final String хВя = new String("Успешно сохранил все настройки.");

   private static <T> void resetSetting(Setting<T> var0) {
      var0.setValue(var0.getDefaultValue());
   }

   private static File resolveConfigFile(String var0) {
      return new File(System.getenv(хВА) + "\\Dimas\\", "dimasik/configs/custom/" + var0 + ".conf");
   }

   public void с(ChatScreenInitEvent var1) {
      this.stringChoiceArgument.setList(DimasikClient.getInstance().getManagers().getConfigs().listCustomNames());
   }

   private static Component Ы(String var0, String var1) {
      return Component.empty()
         .append(Ы(хВг, ColorUtils.opaqueRgb(22, 251, 27), var0 + "cfg load " + var1, "Загрузить " + var1))
         .append(Component.literal(хВЖ))
         .append(Ы(хВЭ, ColorUtils.opaqueRgb(251, 22, 22), var0 + "cfg remove " + var1, "Удалить " + var1))
         .append(Component.literal(хВЙ))
         .append(Component.literal(var1));
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
                                    this.literal(хВЩ).executes(var0 -> {
                                       DimasikClient.getInstance().getManagers().getConfigs().saveAll();
                                       ChatMessages.show(хВя);
                                       return 1;
                                    })
                                 ))
                                 .then(this.literal(хВа).executes(var0 -> {
                                    DimasikClient.getInstance().getManagers().getConfigs().loadAll();
                                    ChatMessages.show(хВ4);
                                    return 1;
                                 })))
                              .then(this.literal(хВс).then(this.argument(хВх, this.stringChoiceArgument).executes(var0 -> {
                                 StudioClient.getInstance().uploadConfig((String)var0.getArgument(хВЦ, String.class));
                                 return 1;
                              }))))
                           .then(this.literal(хВ必).executes(var0 -> {
                              StudioClient.openConfigsPage();
                              return 1;
                           })))
                        .then(this.literal(хВП).then(this.argument(хВф, StringArgumentType.word()).executes(var0 -> {
                           String var1x = (String)var0.getArgument(хВй, String.class);
                           new ModuleConfigFile(хВЯ, var1x).save();
                           ChatMessages.show("Успешно сохранил конфиг с именем: " + var1x);
                           return 1;
                        }))))
                     .then(this.literal(хВл).then(((RequiredArgumentBuilder)this.argument(хВД, this.stringChoiceArgument).executes(var0 -> {
                        String var1x = (String)var0.getArgument(хВо, String.class);
                        new ModuleConfigFile(хВЪ, var1x).load();
                        ChatMessages.show("Успешно загрузил конфиг с именем: " + var1x);
                        return 1;
                     })).then(this.argument(хВШ, ModuleNameArgument.modules()).executes(var0 -> {
                        String var1x = (String)var0.getArgument(хВж, String.class);
                        String var2 = (String)var0.getArgument(хВщ, String.class);
                        Module var3 = null;

                        for (Module var5 : DimasikClient.getInstance().getManagers().getModules()) {
                           if (var5.getName().equalsIgnoreCase(var1x)) {
                              var3 = var5;
                              break;
                           }
                        }

                        if (var3 != null) {
                           new ModuleConfigFile(хВ7, var2).Л(var3);
                           ChatMessages.show("Модуль " + var1x + " из конфига " + var2 + " успешно загружен!");
                        } else {
                           ChatMessages.show(хВl);
                        }

                        return 1;
                     })))))
                  .then(this.literal(хВР).executes(var0 -> {
                     String var1x = System.getenv(хВO) == null ? Minecraft.getInstance().gameDirectory.toString() : System.getenv(хВТ);
                     File var2 = new File(var1x, хВЧ);
                     Util.getPlatform().openPath(var2.toPath());
                     ChatMessages.show(хВв);
                     return 1;
                  })))
               .then(this.literal(хВз).executes(var1x -> {
                  List<String> var2 = DimasikClient.getInstance().getManagers().getConfigs().listCustomNames();
                  this.stringChoiceArgument.setList(var2);
                  if (var2.isEmpty()) {
                     ChatMessages.show(хВЛ);
                     return 1;
                  } else {
                     String var3 = DimasikClient.getInstance().getManagers().getCommands().getPrefix().toString();

                     for (String var5 : var2) {
                        ChatMessages.show(Ы(var3, var5));
                     }

                     return 1;
                  }
               })))
            .then(this.literal(хВр).then(this.argument(хВГ, this.stringChoiceArgument).executes(var1x -> {
               String var2 = (String)var1x.getArgument(хВФ, String.class);
               File var3 = resolveConfigFile(var2);
               if (var3.exists()) {
                  if (var3.delete()) {
                     this.stringChoiceArgument.setList(DimasikClient.getInstance().getManagers().getConfigs().listCustomNames());
                     ChatMessages.show("Вы успешно удалили конфиг " + var2 + "!");
                  } else {
                     ChatMessages.show(хВЮ);
                  }
               } else {
                  ChatMessages.show(хВъ);
               }

               return 1;
            }))))
         .then(this.literal(хВт).executes(var0 -> {
            for (Module var2 : DimasikClient.getInstance().getManagers().getModules()) {
               for (Setting var4 : var2.getMutableSettings()) {
                  if (var4 instanceof ModeSetting var5) {
                     var5.resetSelection();
                  } else if (var4 instanceof MultiToggleSetting var6) {
                     var6.resetSelections();
                  } else {
                     resetSetting(var4);
                     if (var4 instanceof BooleanSetting var7) {
                        var7.getBinding().setKeyCode(-1);
                     }
                  }
               }

               if (var2.isEnabled()) {
                  var2.toggle();
               }

               var2.getKeyBinding().setKeyCode(-1);
            }

            return 1;
         }));
   }

   private static Component Ы(String var0, int var1, String var2, String var3) {
      return Component.literal(var0)
         .setStyle(Style.EMPTY.withColor(var1).withBold(true).withClickEvent(new net.minecraft.network.chat.ClickEvent(net.minecraft.network.chat.ClickEvent.Action.RUN_COMMAND, var2)).withHoverEvent(new net.minecraft.network.chat.HoverEvent(net.minecraft.network.chat.HoverEvent.Action.SHOW_TEXT, Component.literal(var3))));
   }

   public ConfigCommand() {
      super(хВЗ, хВН);
   }
}
