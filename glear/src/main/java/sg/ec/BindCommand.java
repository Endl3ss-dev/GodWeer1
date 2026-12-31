package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import org.lwjgl.glfw.GLFW;

public class BindCommand extends ClientCommand {
   private static final String Чу = new String("bind");
   private static final String ЧI = new String("b");
   private static final String Чы = new String("add");
   private static final String Чш = new String("module");
   private static final String Чц = new String("key");
   private static final String вЕ = new String("remove");
   private static final String вЗ = new String("target");
   private static final String вН = new String("list");
   private static final String вЩ = new String("clear");
   private static final String ва = new String("Нельзя удалить бинд модуля ClickGui.");
   private static final String вс = new String(", ");
   private static final String вх = new String("У вас отсутствуют установленные бинды.");
   private static final String в必 = new String("Список биндов:");
   private static final String вП = new String("Нет биндов для удаления. Бинд ClickGui сохранён.");
   private static final String вф = new String("\"");
   private static final String вл = new String(" ");
   private static final String вД = new String("_");
   private static final String вШ = new String("-");
   private static final String вР = new String("\"");
   private static final String вз = new String(" ");
   private static final String вр = new String("_");
   private static final String вГ = new String("-");
   private static final String вт = new String("_");
   private static final String вА = new String("CTRL");
   private static final String вг = new String("CONTROL");
   private static final String вЖ = new String("RCTRL");
   private static final String вЭ = new String("RIGHTCTRL");
   private static final String вЙ = new String("RIGHT_CTRL");
   private static final String вФ = new String("SHIFT");
   private static final String вЮ = new String("LSHIFT");
   private static final String въ = new String("RSHIFT");
   private static final String вЛ = new String("RIGHTSHIFT");
   private static final String вO = new String("ALT");
   private static final String вТ = new String("LALT");
   private static final String вЧ = new String("RALT");
   private static final String вв = new String("RIGHTALT");
   private static final String вж = new String("WIN");
   private static final String вщ = new String("WINDOWS");
   private static final String в7 = new String("SUPER");
   private static final String вl = new String("ESC");
   private static final String во = new String("DEL");
   private static final String вЪ = new String("INS");
   private static final String вй = new String("RETURN");
   private static final String вЯ = new String("PGUP");
   private static final String вЦ = new String("PGDOWN");
   private static final String в4 = new String("PGDN");
   private static final String вя = new String("CAPS");
   private static final String в5 = new String("NUMLOCK");
   private static final String вэ = new String("SCROLLLOCK");
   private static final String в2 = new String("PRINTSCREEN");
   private static final String в6 = new String("PRTSC");
   private static final String в8 = new String("ARROW_UP");
   private static final String вю = new String("ARROW_DOWN");
   private static final String вм = new String("ARROW_LEFT");
   private static final String вь = new String("ARROW_RIGHT");
   private static final String ви = new String("LEFT_CONTROL");
   private static final String ве = new String("RIGHT_CONTROL");
   private static final String вМ = new String("LEFT_SHIFT");
   private static final String вч = new String("RIGHT_SHIFT");
   private static final String вп = new String("LEFT_ALT");
   private static final String вЫ = new String("RIGHT_ALT");
   private static final String в诶 = new String("LEFT_SUPER");
   private static final String вБ = new String("ESCAPE");
   private static final String в西 = new String("DELETE");
   private static final String вК = new String("INSERT");
   private static final String в弟 = new String("ENTER");
   private static final String вО = new String("PAGE_UP");
   private static final String вВ = new String("PAGE_DOWN");
   private static final String вЬ = new String("CAPS_LOCK");
   private static final String вУ = new String("NUM_LOCK");
   private static final String вб = new String("SCROLL_LOCK");
   private static final String вС = new String("PRINT_SCREEN");
   private static final String вд = new String("UP");
   private static final String вИ = new String("DOWN");
   private static final String в9 = new String("LEFT");
   private static final String вк = new String("RIGHT");
   private static final String в3 = new String("NONE");
   private static final String в衣 = new String("GLFW_KEY_");
   private static final String вХ = new String("GLFW_KEY_");
   private static final String в1 = new String("GLFW_KEY_UNKNOWN");
   private static final String вн = new String("GLFW_KEY_LAST");
   private static final String в_ = new String("GLFW_KEY_");
   private static final String в0 = new String(" ");
   private static final String ву = new String("\"");
   private static final String вI = new String(" ");
   private static final String вы = new String("_");
   private static final String вш = new String("-");
   private static final String вц = new String("ClickGui");
   private static final String жЕ = new String("target");
   private static final String жЗ = new String("module");
   private static final String жН = new String("key");

   private CompletableFuture<Suggestions> Ф(SuggestionsBuilder var1) {
      String var2 = var1.getRemaining().trim().toUpperCase(Locale.ROOT);

      for (Field sx : GLFW.class.getFields()) {
         if (Ы(sx)) {
            String sxx = sx.getName().substring(в_.length());
            if (sxx.startsWith(var2)) {
               var1.suggest(sxx);
            }
         }
      }

      return var1.buildFuture();
   }

   private void Й2() {
      DimasikClient.getInstance().getManagers().getConfigs().saveAll();
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.then(
         this.literal(Чы)
            .then(
               this.argument(Чш, StringArgumentType.string())
                  .suggests((var1x, var2) -> this.М(var2))
                  .then(this.argument(Чц, StringArgumentType.word()).suggests((var1x, var2) -> this.Ф(var2)).executes(var1x -> {
                     String var2 = StringArgumentType.getString(var1x, жЗ);
                     String var3 = StringArgumentType.getString(var1x, жН);
                     return this.弟(var2, var3);
                  }))
            )
      );
      var1.then(this.literal(вЕ).then(this.argument(вЗ, StringArgumentType.string()).suggests((var1x, var2) -> this.т(var2)).executes(var1x -> {
         String var2 = StringArgumentType.getString(var1x, жЕ);
         return this.ф(var2);
      })));
      var1.then(this.literal(вН).executes(var1x -> this.КВ()));
      var1.then(this.literal(вЩ).executes(var1x -> this.Кз()));
   }

   private Module method_41a__Module_f9votx(String var1) {
      String var2 = this.ЫЙ(var1);

      for (Module var4 : this.method_41a__ModuleRegistry_uysuyh()) {
         String var5 = this.ЫЙ(var4.getName());
         String var6 = this.ЫЙ(var4.getClass().getSimpleName());
         if (var5.equals(var2) || var6.equals(var2)) {
            return var4;
         }
      }

      return null;
   }

   private int а(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().toUpperCase(Locale.ROOT).replace(вР, "").replace(вз, вр).replace(вГ, вт);

         var2 = switch (var2) {
            case "CTRL", "CONTROL" -> ви;
            case "RCTRL", "RIGHTCTRL", "RIGHT_CTRL" -> ве;
            case "SHIFT", "LSHIFT" -> вМ;
            case "RSHIFT", "RIGHTSHIFT" -> вч;
            case "ALT", "LALT" -> вп;
            case "RALT", "RIGHTALT" -> вЫ;
            case "WIN", "WINDOWS", "SUPER" -> в诶;
            case "ESC" -> вБ;
            case "DEL" -> в西;
            case "INS" -> вК;
            case "RETURN" -> в弟;
            case "PGUP" -> вО;
            case "PGDOWN", "PGDN" -> вВ;
            case "CAPS" -> вЬ;
            case "NUMLOCK" -> вУ;
            case "SCROLLLOCK" -> вб;
            case "PRINTSCREEN", "PRTSC" -> вС;
            case "ARROW_UP" -> вд;
            case "ARROW_DOWN" -> вИ;
            case "ARROW_LEFT" -> в9;
            case "ARROW_RIGHT" -> вк;
            default -> var2;
         };

         try {
            Field var7 = GLFW.class.getField("GLFW_KEY_" + var2);
            return !Ы(var7) ? -1 : var7.getInt(null);
         } catch (ReflectiveOperationException var51) {
            return -1;
         }
      } else {
         return -1;
      }
   }

   private String ЫЙ(String var1) {
      return var1.trim().replace(вф, "").replace(вл, "").replace(вД, "").replace(вШ, "").toLowerCase(Locale.ROOT);
   }

   private int Кз() {
      int var1 = 0;

      for (Module var3 : this.method_41a__ModuleRegistry_uysuyh()) {
         if (!this.Г(var3) && var3.getKeyBinding().getKeyCode() != -1) {
            var3.getKeyBinding().setKeyCode(-1);
            var1++;
         }
      }

      if (var1 == 0) {
         ChatMessages.show(вП);
         return 1;
      } else {
         this.Й2();
         ChatMessages.show("Удалены все бинды, кроме ClickGui. Количество: " + var1);
         return 1;
      }
   }

   private ModuleRegistry method_41a__ModuleRegistry_uysuyh() {
      return DimasikClient.getInstance().getManagers().getModules();
   }

   private int ф(String var1) {
      Module var2 = this.method_41a__Module_f9votx(var1);
      if (var2 != null) {
         if (this.Г(var2)) {
            ChatMessages.show(ва);
            return 1;
         } else if (var2.getKeyBinding().getKeyCode() == -1) {
            ChatMessages.show("У модуля " + var2.getName() + " отсутствует бинд.");
            return 1;
         } else {
            String var8 = this.А(var2.getKeyBinding().getKeyCode());
            var2.getKeyBinding().setKeyCode(-1);
            this.Й2();
            ChatMessages.show("Удалён бинд: " + var2.getName() + " — " + var8);
            return 1;
         }
      } else {
         int var3 = this.а(var1);
         if (var3 == -1) {
            ChatMessages.show("Модуль или клавиша " + var1 + " не найдены.");
            return 1;
         } else {
            ArrayList var4 = new ArrayList();
            boolean var5 = false;

            for (Module var7 : this.method_41a__ModuleRegistry_uysuyh()) {
               if (var7.getKeyBinding().getKeyCode() == var3) {
                  if (this.Г(var7)) {
                     var5 = true;
                  } else {
                     var7.getKeyBinding().setKeyCode(-1);
                     var4.add(var7.getName());
                  }
               }
            }

            if (var4.isEmpty()) {
               if (var5) {
                  ChatMessages.show("Нельзя удалить бинд ClickGui с клавиши " + this.А(var3) + ".");
               } else {
                  ChatMessages.show("На клавишу " + this.А(var3) + " ничего не назначено.");
               }

               return 1;
            } else {
               this.Й2();
               ChatMessages.show("С клавиши " + this.А(var3) + " удалены бинды: " + String.join(вс, var4));
               return 1;
            }
         }
      }
   }

   private String А(int var1) {
      if (var1 == -1) {
         return в3;
      } else {
         for (Field var5 : GLFW.class.getFields()) {
            if (Ы(var5)) {
               try {
                  if (var5.getInt(null) == var1) {
                     return var5.getName().substring(в衣.length());
                  }
               } catch (IllegalAccessException var7) {
               }
            }
         }

         String var8 = KeyDisplayNames.getLabel(var1);
         return var8.isEmpty() ? String.valueOf(var1) : var8;
      }
   }

   private CompletableFuture<Suggestions> М(SuggestionsBuilder var1) {
      String var2 = this.Ыл(var1.getRemaining());

      for (Module var4 : this.method_41a__ModuleRegistry_uysuyh()) {
         this.Ы(var1, var2, var4.getName(), true);
         String var5 = var4.getClass().getSimpleName();
         if (!var5.equalsIgnoreCase(var4.getName())) {
            this.Ы(var1, var2, var5, true);
         }
      }

      return var1.buildFuture();
   }

   private CompletableFuture<Suggestions> т(SuggestionsBuilder var1) {
      String var2 = this.Ыл(var1.getRemaining());

      for (Module var4 : this.method_41a__ModuleRegistry_uysuyh()) {
         if (var4.getKeyBinding().getKeyCode() != -1) {
            this.Ы(var1, var2, var4.getName(), false);
            String var5 = var4.getClass().getSimpleName();
            if (!var5.equalsIgnoreCase(var4.getName())) {
               this.Ы(var1, var2, var5, false);
            }

            String var6 = this.А(var4.getKeyBinding().getKeyCode());
            if (this.Ыл(var6).startsWith(var2)) {
               var1.suggest(var6);
            }
         }
      }

      return var1.buildFuture();
   }

   private int 弟(String var1, String var2) {
      Module var3 = this.method_41a__Module_f9votx(var1);
      if (var3 == null) {
         ChatMessages.show("Модуль " + var1 + " не найден.");
         return 1;
      } else {
         int var4 = this.а(var2);
         if (var4 == -1) {
            ChatMessages.show("Клавиша " + var2 + " не найдена.");
            return 1;
         } else {
            var3.getKeyBinding().setKeyCode(var4);
            this.Й2();
            ChatMessages.show("Установлен бинд: " + var3.getName() + " — " + this.А(var4));
            return 1;
         }
      }
   }

   private boolean Г(Module var1) {
      return var1 == this.method_41a__ModuleRegistry_uysuyh().getClickGui() || var1.getName().equalsIgnoreCase(вц);
   }

   public BindCommand() {
      super(Чу, ЧI);
   }

   private String Ыл(String var1) {
      return var1.trim().toLowerCase(Locale.ROOT).replace(ву, "").replace(вI, "").replace(вы, "").replace(вш, "");
   }

   private static boolean Ы(Field var0) {
      return var0.getName().startsWith(вХ)
         && var0.getType() == int.class
         && Modifier.isStatic(var0.getModifiers())
         && !var0.getName().equals(в1)
         && !var0.getName().equals(вн);
   }

   private void Ы(SuggestionsBuilder var1, String var2, String var3, boolean var4) {
      if (this.Ыл(var3).startsWith(var2)) {
         String var5 = var3.contains(в0) ? "\"" + var3 + "\"" : var3;
         if (var4) {
            var5 = var5 + " ";
         }

         var1.suggest(var5);
      }
   }

   private int КВ() {
      List<Module> var1 = this.method_41a__ModuleRegistry_uysuyh()
         .stream()
         .filter(var0 -> var0.getKeyBinding().getKeyCode() != -1)
         .sorted(Comparator.comparing(Module::getName, String.CASE_INSENSITIVE_ORDER))
         .toList();
      if (var1.isEmpty()) {
         ChatMessages.show(вх);
         return 1;
      } else {
         ChatMessages.show(в必);

         for (Module var3 : var1) {
            ChatMessages.show(var3.getName() + " -> " + this.А(var3.getKeyBinding().getKeyCode()));
         }

         return 1;
      }
   }
}
