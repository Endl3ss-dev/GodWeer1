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
import net.minecraft.util.Util;

public final class ScriptCommand extends ClientCommand {
   private static final String ЩыI = new String("script");
   private static final String Щыы = new String("scripts");
   private static final String Щыш = new String("run");
   private static final String Щыц = new String("id");
   private static final String ЩшЕ = new String("command");
   private static final String ЩшЗ = new String("arguments");
   private static final String ЩшН = new String("site");
   private static final String ЩшЩ = new String("login");
   private static final String Щша = new String("code");
   private static final String Щшс = new String("logout");
   private static final String Щшх = new String("status");
   private static final String Щш必 = new String("upload");
   private static final String ЩшП = new String("file");
   private static final String Щшф = new String("list");
   private static final String Щшл = new String("reload");
   private static final String ЩшД = new String("dir");
   private static final String ЩшШ = new String("mcp");
   private static final String ЩшР = new String("toggle");
   private static final String Щшз = new String("id");
   private static final String Щшр = new String("settings");
   private static final String ЩшГ = new String("id");
   private static final String Щшт = new String("set");
   private static final String ЩшА = new String("id");
   private static final String Щшг = new String("setting");
   private static final String ЩшЖ = new String("value");
   private static final String ЩшЭ = new String("id");
   private static final String ЩшЙ = new String("setting");
   private static final String ЩшФ = new String("value");
   private static final String ЩшЮ = new String("id");
   private static final String Щшъ = new String("id");
   private static final String ЩшЛ = new String("выключен");
   private static final String ЩшO = new String("Компиляция запущена. Результат — во вкладке Скрипты → Консоль.");
   private static final String ЩшТ = new String("file");
   private static final String ЩшЧ = new String("Синхронизация сайта отключена");
   private static final String Щшв = new String("code");
   private static final String Щшж = new String("id");
   private static final String Щшщ = new String("command");
   private static final String Щш7 = new String("arguments");
   private static final String Щшl = new String("id");
   private static final String Щшо = new String("command");
   private static final String ЩшЪ = new String("id");

   private int Р(Runnable var1) {
      try {
         var1.run();
      } catch (Exception var3) {
         ChatMessages.show("Скрипты: " + var3.getMessage());
      }

      return 1;
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(
         this.literal(Щыш)
            .then(
               this.argument(Щыц, StringArgumentType.string())
                  .suggests((var0, var1x) -> {
                     for (ScriptManager.ScriptInstance var3 : ScriptManager.getInstance().getScripts()) {
                        if (var3.enabled) {
                           var1x.suggest(StringArgumentType.escapeIfRequired(var3.id));
                        }
                     }

                     return var1x.buildFuture();
                  })
                  .then(
                     ((RequiredArgumentBuilder)this.argument(ЩшЕ, StringArgumentType.word())
                           .suggests((var0, var1x) -> {
                              for (String var3 : ScriptManager.getInstance().getCommandNames(StringArgumentType.getString(var0, ЩшЪ))) {
                                 var1x.suggest(var3);
                              }

                              return var1x.buildFuture();
                           })
                           .executes(
                              var1x -> this.Р(
                                    () -> ScriptManager.getInstance()
                                          .executeCommand(StringArgumentType.getString(var1x, Щшl), StringArgumentType.getString(var1x, Щшо), "")
                                 )
                           ))
                        .then(
                           this.argument(ЩшЗ, StringArgumentType.greedyString())
                              .executes(
                                 var1x -> this.Р(
                                       () -> ScriptManager.getInstance()
                                             .executeCommand(
                                                StringArgumentType.getString(var1x, Щшж),
                                                StringArgumentType.getString(var1x, Щшщ),
                                                StringArgumentType.getString(var1x, Щш7)
                                             )
                                    )
                              )
                        )
                  )
            )
      );
      var1.then(this.literal(ЩшН).executes(var1x -> this.Р(StudioClient::openScriptsPage)));
      var1.then(
         this.literal(ЩшЩ)
            .then(
               this.argument(Щша, StringArgumentType.word())
                  .executes(var1x -> this.Р(() -> StudioClient.getInstance().pair(StringArgumentType.getString(var1x, Щшв))))
            )
      );
      var1.then(this.literal(Щшс).executes(var1x -> this.Р(() -> {
            StudioClient.getInstance().logout();
            ChatMessages.show(ЩшЧ);
         })));
      var1.then(this.literal(Щшх).executes(var1x -> this.Р(() -> ChatMessages.show(StudioClient.getInstance().getStatusMessage()))));
      var1.then(this.literal(Щш必).then(this.argument(ЩшП, StringArgumentType.word()).suggests((var0, var1x) -> {
         for (ScriptManager.ScriptInstance var3 : ScriptManager.getInstance().getScripts()) {
            var1x.suggest(var3.filename);
         }

         return var1x.buildFuture();
      }).executes(var1x -> this.Р(() -> StudioClient.getInstance().uploadScript(StringArgumentType.getString(var1x, ЩшТ))))));
      var1.then(this.literal(Щшф).executes(var1x -> this.Р(() -> {
            for (ScriptManager.ScriptInstance var1xx : ScriptManager.getInstance().getScripts()) {
               ChatMessages.show(var1xx.id + " — " + var1xx.status());
            }
         })));
      var1.then(this.literal(Щшл).executes(var1x -> this.Р(() -> {
            ScriptManager.getInstance().reload();
            ChatMessages.show(ЩшO);
         })));
      var1.then(this.literal(ЩшД).executes(var1x -> this.Р(() -> Util.getPlatform().openPath(ScriptManager.getInstance().getSourceDirectory()))));
      var1.then(this.literal(ЩшШ).executes(var1x -> this.Р(() -> ChatMessages.show(ScriptManager.getMcpUnavailableReason()))));
      var1.then(this.literal(ЩшР).then(this.argument(Щшз, StringArgumentType.string()).suggests((var0, var1x) -> {
         for (ScriptManager.ScriptInstance var3 : ScriptManager.getInstance().getScripts()) {
            var1x.suggest(StringArgumentType.escapeIfRequired(var3.id));
         }

         return var1x.buildFuture();
      }).executes(var1x -> this.Р(() -> ScriptManager.getInstance().toggle(ScriptManager.getInstance().findScript(StringArgumentType.getString(var1x, Щшъ)))))));
      var1.then(
         this.literal(Щшр)
            .then(
               this.argument(ЩшГ, StringArgumentType.string())
                  .executes(
                     var1x -> this.Р(
                           () -> ScriptManager.getInstance()
                                 .findScript(StringArgumentType.getString(var1x, ЩшЮ))
                                 .settings()
                                 .forEach(var0x -> ChatMessages.show(var0x.id() + " = " + var0x.serialized()))
                        )
                  )
            )
      );
      var1.then(
         this.literal(Щшт)
            .then(
               this.argument(ЩшА, StringArgumentType.string())
                  .then(
                     this.argument(Щшг, StringArgumentType.word())
                        .then(
                           this.argument(ЩшЖ, StringArgumentType.greedyString())
                              .executes(
                                 var1x -> this.Р(
                                       () -> ScriptManager.getInstance()
                                             .setScriptSetting(
                                                StringArgumentType.getString(var1x, ЩшЭ),
                                                StringArgumentType.getString(var1x, ЩшЙ),
                                                StringArgumentType.getString(var1x, ЩшФ)
                                             )
                                    )
                              )
                        )
                  )
            )
      );
   }

   public ScriptCommand() {
      super(ЩыI, Щыы);
   }
}
