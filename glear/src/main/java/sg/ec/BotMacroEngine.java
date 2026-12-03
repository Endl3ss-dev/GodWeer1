package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Predicate;
public final class BotMacroEngine {
   static final String ЩС = "{\n  \"enabled\": false,\n  \"onJoin\": [\"welcome\"],\n  \"onAuth\": [],\n  \"onWorld\": [],\n  \"bots\": {},\n  \"macros\": {\n    \"welcome\": [\n      {\"action\": \"wait\", \"ms\": 1000},\n      {\"action\": \"jump\"},\n      {\"action\": \"wait\", \"ms\": 700},\n      {\"action\": \"look\", \"yaw\": 90, \"pitch\": 0},\n      {\"action\": \"command\", \"text\": \"/help\"}\n    ],\n    \"dance\": [\n      {\"action\": \"repeat\", \"count\": 3, \"steps\": [\n        {\"action\": \"wait_until\", \"condition\": \"ground\", \"timeout_ms\": 5000},\n        {\"action\": \"jump\"},\n        {\"action\": \"turn\", \"yaw\": 90, \"pitch\": 0},\n        {\"action\": \"wait\", \"ms\": 1000}\n      ]}\n    ],\n    \"fishing\": [\n      {\"action\": \"wait_until\", \"condition\": \"rod\", \"timeout_ms\": 30000},\n      {\"action\": \"autofish\"}\n    ]\n  }\n}\n";
   private static final String Щ弟Н = new String(
      "{\n  \"enabled\": false,\n  \"onJoin\": [\"welcome\"],\n  \"onAuth\": [],\n  \"onWorld\": [],\n  \"bots\": {},\n  \"macros\": {\n    \"welcome\": [\n      {\"action\": \"wait\", \"ms\": 1000},\n      {\"action\": \"jump\"},\n      {\"action\": \"wait\", \"ms\": 700},\n      {\"action\": \"look\", \"yaw\": 90, \"pitch\": 0},\n      {\"action\": \"command\", \"text\": \"/help\"}\n    ],\n    \"dance\": [\n      {\"action\": \"repeat\", \"count\": 3, \"steps\": [\n        {\"action\": \"wait_until\", \"condition\": \"ground\", \"timeout_ms\": 5000},\n        {\"action\": \"jump\"},\n        {\"action\": \"turn\", \"yaw\": 90, \"pitch\": 0},\n        {\"action\": \"wait\", \"ms\": 1000}\n      ]}\n    ],\n    \"fishing\": [\n      {\"action\": \"wait_until\", \"condition\": \"rod\", \"timeout_ms\": 30000},\n      {\"action\": \"autofish\"}\n    ]\n  }\n}\n"
   );
   private static final long Щ弟Щ = 1000000L;
   private static final String Щ弟а = new String("Файл макросов больше 1 МБ");
   private static final String Щ弟с = new String("macros");
   private static final String Щ弟х = new String("[A-Za-z0-9_-]{1,64}");
   private static final String Щ弟必 = new String("stop");
   private static final String Щ弟П = new String("status");
   private static final String Щ弟ф = new String("onJoin");
   private static final String Щ弟л = new String("onAuth");
   private static final String Щ弟Д = new String("onWorld");
   private static final String Щ弟Ш = new String("bots");
   private static final String Щ弟Р = new String("bots");
   private static final String Щ弟з = new String("onJoin");
   private static final String Щ弟р = new String("onAuth");
   private static final String Щ弟Г = new String("onWorld");
   private static final String Щ弟т = new String("enabled");
   private static final String Щ弟А = new String("enabled");
   private static final String Щ弟г = new String("action");
   private static final String Щ弟Ж = new String("wait");
   private static final String Щ弟Э = new String("look");
   private static final String Щ弟Й = new String("turn");
   private static final String Щ弟Ф = new String("slot");
   private static final String Щ弟Ю = new String("click");
   private static final String Щ弟ъ = new String("quickmove");
   private static final String Щ弟Л = new String("move");
   private static final String Щ弟O = new String("goto");
   private static final String Щ弟Т = new String("interact");
   private static final String Щ弟Ч = new String("break");
   private static final String Щ弟в = new String("automsg");
   private static final String Щ弟ж = new String("chat");
   private static final String Щ弟щ = new String("command");
   private static final String Щ弟7 = new String("baritone");
   private static final String Щ弟l = new String("repeat");
   private static final String Щ弟о = new String("call");
   private static final String Щ弟Ъ = new String("wait_until");
   private static final String Щ弟й = new String("if");
   private static final String Щ弟Я = new String("autofish");
   private static final String Щ弟Ц = new String("jump");
   private static final String Щ弟4 = new String("use");
   private static final String Щ弟я = new String("use_offhand");
   private static final String Щ弟5 = new String("close");
   private static final String Щ弟э = new String("drop");
   private static final String Щ弟2 = new String("dropstack");
   private static final String Щ弟6 = new String("stop");
   private static final String Щ弟8 = new String("stop_all");
   private static final String Щ弟ю = new String("stopfish");
   private static final String Щ弟м = new String("stopmsg");
   private static final String Щ弟ь = new String("follow");
   private static final String Щ弟и = new String("come");
   private static final String Щ弟е = new String("ms");
   private static final double Щ弟М = 300000.0;
   private static final String Щ弟ч = new String("yaw");
   private static final double Щ弟п = -360000.0;
   private static final double Щ弟Ы = 360000.0;
   private static final String Щ弟诶 = new String("pitch");
   private static final double Щ弟Б = -90.0;
   private static final double Щ弟西 = 90.0;
   private static final String Щ弟К = new String("slot");
   private static final String Щ弟弟 = new String("slot");
   private static final String Щ弟О = new String("from");
   private static final String Щ弟В = new String("to");
   private static final String Щ弟Ь = new String("x");
   private static final double Щ弟У = -3.0E7;
   private static final double Щ弟б = 3.0E7;
   private static final String Щ弟С = new String("y");
   private static final double Щ弟д = -2048.0;
   private static final double Щ弟И = 2048.0;
   private static final String Щ弟9 = new String("z");
   private static final double Щ弟к = -3.0E7;
   private static final double Щ弟3 = 3.0E7;
   private static final String Щ弟衣 = new String("goto");
   private static final String Щ弟Х = new String("x");
   private static final String Щ弟1 = new String("y");
   private static final String Щ弟н = new String("z");
   private static final String Щ弟_ = new String("y");
   private static final int Щ弟0 = -30000000;
   private static final String Щ弟у = new String("y");
   private static final int Щ弟I = 30000000;
   private static final String Щ弟ы = new String("seconds");
   private static final double Щ弟ш = 86400.0;
   private static final String Щ弟ц = new String("text");
   private static final String ЩОЕ = new String("command");
   private static final String ЩОЗ = new String("/");
   private static final String ЩОН = new String("/");
   private static final String ЩОЩ = new String("command должен начинаться с / и содержать команду");
   private static final String ЩОа = new String("count");
   private static final String ЩОс = new String("steps");
   private static final String ЩОх = new String("У repeat отсутствует steps");
   private static final String ЩО必 = new String("macro");
   private static final String ЩОП = new String("У call отсутствует macro");
   private static final String ЩОф = new String("wait_until");
   private static final String ЩОл = new String("timeout_ms");
   private static final String ЩОД = new String("timeout_ms");
   private static final double ЩОШ = 300000.0;
   private static final String ЩОР = new String("if");
   private static final String ЩОз = new String("then");
   private static final String ЩОр = new String("У if отсутствует then");
   private static final String ЩОГ = new String("mode");
   private static final String ЩОт = new String("mode");
   private static final String ЩОА = new String("В макросе максимум 1000 шагов");
   private static final String ЩОг = new String("Вложенность макросов больше 16");
   private static final String ЩОЖ = new String("call");
   private static final String ЩОЭ = new String("repeat");
   private static final String ЩОЙ = new String("if");
   private static final String ЩОФ = new String("macro");
   private static final String ЩОЮ = new String("steps");
   private static final String ЩОъ = new String("count");
   private static final String ЩОЛ = new String("Развёрнутый макрос больше 1000 шагов");
   private static final String ЩОO = new String("if");
   private static final String ЩОТ = new String("then");
   private static final String ЩОЧ = new String("else");
   private static final String ЩОв = new String("else");
   private static final String ЩОж = new String("Развёрнутый макрос больше 1000 шагов");
   private static final String ЩОщ = new String("text");
   private static final String ЩО7 = new String("\n");
   private static final String ЩОl = new String("\r");
   private static final String ЩОо = new String("/");
   private static final String ЩОЪ = new String("text: от 1 до 256 символов в одной строке");
   private static final String ЩОй = new String("condition");
   private static final String ЩОЯ = new String("ground");
   private static final String ЩОЦ = new String("menu");
   private static final String ЩО4 = new String("no_menu");
   private static final String ЩОя = new String("auth");
   private static final String ЩО5 = new String("near");
   private static final String ЩОэ = new String("rod");
   private static final String ЩО2 = new String("near");
   private static final String ЩО6 = new String("x");
   private static final double ЩО8 = -3.0E7;
   private static final double ЩОю = 3.0E7;
   private static final String ЩОм = new String("y");
   private static final double ЩОь = -2048.0;
   private static final double ЩОи = 2048.0;
   private static final String ЩОе = new String("z");
   private static final double ЩОМ = -3.0E7;
   private static final double ЩОч = 3.0E7;
   private static final String ЩОп = new String("radius");
   private static final double ЩОЫ = 0.1;
   private static final double ЩО诶 = 1000.0;

   private static void ф(Map<String, List<BotMacroEngine.MacroStep>> var0, List<String> var1) {
      for (String var3 : var1) {
         if (!var0.containsKey(var3)) {
            throw new IllegalArgumentException("Макрос не найден: " + var3);
         }
      }
   }

   private static List<BotMacroEngine.MacroStep> ф(
      List<BotMacroEngine.MacroStep> var0, Map<String, List<BotMacroEngine.MacroStep>> var1, Set<String> var2, int var3
   ) {
      if (var3 > 16) {
         throw new IllegalArgumentException(ЩОг);
      } else {
         ArrayList var4 = new ArrayList();

         for (BotMacroEngine.MacroStep var6 : var0) {
            JsonObject var7 = var6.arguments;
            String var8 = var6.action;
            switch (var8) {
               case "call":
                  String var12 = var7.get(ЩОФ).getAsString();
                  if (!var1.containsKey(var12)) {
                     throw new IllegalArgumentException("Макрос не найден: " + var12);
                  }

                  if (!var2.add(var12)) {
                     throw new IllegalArgumentException("Рекурсивный вызов макроса: " + var12);
                  }

                  var4.addAll(ф(var1.get(var12), var1, var2, var3 + 1));
                  var2.remove(var12);
                  break;
               case "repeat":
                  List<BotMacroEngine.MacroStep> var10 = ф(ф(var7.getAsJsonArray(ЩОЮ)), var1, var2, var3 + 1);

                  for (int var11 = 0; var11 < var7.get(ЩОъ).getAsInt(); var11++) {
                     var4.addAll(var10);
                     if (var4.size() > 1000) {
                        throw new IllegalArgumentException(ЩОЛ);
                     }
                  }
                  break;
               case "if":
                  var4.add(
                     new BotMacroEngine.MacroStep(
                        ЩОO,
                        var7,
                        ф(ф(var7.getAsJsonArray(ЩОТ)), var1, var2, var3 + 1),
                        var7.has(ЩОЧ) ? ф(ф(var7.getAsJsonArray(ЩОв)), var1, var2, var3 + 1) : List.of()
                     )
                  );
                  break;
               default:
                  var4.add(var6);
            }

            if (method_37(var4) > 1000) {
               throw new IllegalArgumentException(ЩОж);
            }
         }

         return List.copyOf(var4);
      }
   }

   static BotMacroEngine.MacroConfig ф(String var0) {
      JsonObject var1 = JsonParser.parseString(var0).getAsJsonObject();
      LinkedHashMap<String, List<BotMacroEngine.MacroStep>> var2 = new LinkedHashMap<>();

      for (Entry var4 : var1.getAsJsonObject(Щ弟с).entrySet()) {
         if (!((String)var4.getKey()).matches(Щ弟х)) {
            throw new IllegalArgumentException("Неверное имя макроса: " + (String)var4.getKey());
         }

         if (Set.of(Щ弟必, Щ弟П).contains(var4.getKey())) {
            throw new IllegalArgumentException("Имя " + (String)var4.getKey() + " зарезервировано для команды управления макросами");
         }

         try {
            var2.put((String)var4.getKey(), ф(((JsonElement)var4.getValue()).getAsJsonArray()));
         } catch (RuntimeException var13) {
            throw new IllegalArgumentException("Макрос " + (String)var4.getKey() + ": " + var13.getMessage(), var13);
         }
      }

      LinkedHashMap<String, List<BotMacroEngine.MacroStep>> var14 = new LinkedHashMap<>();

      for (Entry<String, List<BotMacroEngine.MacroStep>> var5 : var2.entrySet()) {
         var14.put(var5.getKey(), ф(var5.getValue(), var2, new HashSet<>(Set.of(var5.getKey())), 0));
      }

      List<String> var16 = ф(var1, Щ弟ф);
      List<String> var17 = ф(var1, Щ弟л);
      List<String> var6 = ф(var1, Щ弟Д);
      LinkedHashMap var7 = new LinkedHashMap();
      if (var1.has(Щ弟Ш)) {
         for (Entry var9 : var1.getAsJsonObject(Щ弟Р).entrySet()) {
            JsonObject var10 = ((JsonElement)var9.getValue()).getAsJsonObject();

            for (String var12 : List.of(Щ弟з, Щ弟р, Щ弟Г)) {
               ф(var2, ф(var10, var12));
            }

            var7.put(((String)var9.getKey()).toLowerCase(Locale.ROOT), var10.deepCopy());
         }
      }

      ф(var2, var16);
      ф(var2, var17);
      ф(var2, var6);
      return new BotMacroEngine.MacroConfig(var1.has(Щ弟т) && var1.get(Щ弟А).getAsBoolean(), Map.copyOf(var14), var16, var17, var6, Map.copyOf(var7));
   }

   static BotMacroEngine.MacroConfig ф(Path var0) throws IOException {
      Files.createDirectories(var0.getParent());
      if (!Files.exists(var0)) {
         Files.writeString(var0, Щ弟Н);
      }

      if (Files.size(var0) > 1000000L) {
         throw new IllegalArgumentException(Щ弟а);
      } else {
         return ф(Files.readString(var0));
      }
   }

   private static void method_421__void(JsonObject var0) {
      String var1 = var0.get(ЩОщ).getAsString();
      if (var1.isBlank() || var1.length() > 256 || var1.contains(ЩО7) || var1.contains(ЩОl) || var1.equals(ЩОо)) {
         throw new IllegalArgumentException(ЩОЪ);
      }
   }

   private static double ф(JsonObject var0, String var1, double var2, double var4) {
      double var6 = var0.get(var1).getAsDouble();
      if (Double.isFinite(var6) && !(var6 < var2) && !(var6 > var4)) {
         return var6;
      } else {
         throw new IllegalArgumentException(var1 + ": от " + var2 + " до " + var4);
      }
   }

   private static void ф(JsonObject var0, String var1, int var2, int var3) {
      double var4 = ф(var0, var1, (double)var2, (double)var3);
      if (var4 != Math.rint(var4)) {
         throw new IllegalArgumentException(var1 + " должен быть целым числом");
      }
   }

   private static List<String> ф(JsonObject var0, String var1) {
      if (!var0.has(var1)) {
         return List.of();
      } else {
         ArrayList var2 = new ArrayList();

         for (JsonElement var4 : var0.getAsJsonArray(var1)) {
            var2.add(var4.getAsString());
         }

         return List.copyOf(var2);
      }
   }

   private static void ч(JsonObject var0) {
      String var1 = var0.get(ЩОй).getAsString();
      if (!Set.of(ЩОЯ, ЩОЦ, ЩО4, ЩОя, ЩО5, ЩОэ).contains(var1)) {
         throw new IllegalArgumentException("Неизвестное условие: " + var1);
      } else {
         if (var1.equals(ЩО2)) {
            ф(var0, ЩО6, -3.0E7, 3.0E7);
            ф(var0, ЩОм, -2048.0, 2048.0);
            ф(var0, ЩОе, -3.0E7, 3.0E7);
            ф(var0, ЩОп, 0.1, 1000.0);
         }
      }
   }

   private static List<BotMacroEngine.MacroStep> ф(JsonArray var0) {
      ArrayList var1 = new ArrayList();

      for (JsonElement var3 : var0) {
         JsonObject var4 = var3.getAsJsonObject();
         String var5 = var4.get(Щ弟г).getAsString().toLowerCase(Locale.ROOT);
         switch (var5) {
            case "wait":
               ф(var4, Щ弟е, 0.0, 300000.0);
               break;
            case "look":
            case "turn":
               ф(var4, Щ弟ч, -360000.0, 360000.0);
               ф(var4, Щ弟诶, -90.0, 90.0);
               break;
            case "slot":
               ф(var4, Щ弟К, 1, 9);
               break;
            case "click":
            case "quickmove":
               ф(var4, Щ弟弟, 0, 1000);
               break;
            case "move":
               ф(var4, Щ弟О, 0, 1000);
               ф(var4, Щ弟В, 0, 1000);
               break;
            case "goto":
            case "interact":
            case "break":
               ф(var4, Щ弟Ь, -3.0E7, 3.0E7);
               ф(var4, Щ弟С, -2048.0, 2048.0);
               ф(var4, Щ弟9, -3.0E7, 3.0E7);
               if (!var5.equals(Щ弟衣)) {
                  for (String var9 : List.of(Щ弟Х, Щ弟1, Щ弟н)) {
                     ф(var4, var9, var9.equals(Щ弟_) ? -2048 : -30000000, var9.equals(Щ弟у) ? 2048 : 30000000);
                  }
               }
               break;
            case "automsg":
               ф(var4, Щ弟ы, 1.0, 86400.0);
               method_421__void(var4);
               break;
            case "chat":
            case "command":
            case "baritone":
               method_421__void(var4);
               String var8 = var4.get(Щ弟ц).getAsString();
               if (var5.equals(ЩОЕ) && (!var8.startsWith(ЩОЗ) || var8.equals(ЩОН))) {
                  throw new IllegalArgumentException(ЩОЩ);
               }
               break;
            case "repeat":
               ф(var4, ЩОа, 1, 100);
               if (!var4.has(ЩОс)) {
                  throw new IllegalArgumentException(ЩОх);
               }
               break;
            case "call":
               if (!var4.has(ЩО必)) {
                  throw new IllegalArgumentException(ЩОП);
               }
               break;
            case "wait_until":
            case "if":
               ч(var4);
               if (var5.equals(ЩОф) && var4.has(ЩОл)) {
                  ф(var4, ЩОД, 1.0, 300000.0);
               }

               if (var5.equals(ЩОР) && !var4.has(ЩОз)) {
                  throw new IllegalArgumentException(ЩОр);
               }
               break;
            case "autofish":
               if (var4.has(ЩОГ)) {
                  BotAutoFishing.FishingMode.С(var4.get(ЩОт).getAsString());
               }
            case "jump":
            case "use":
            case "use_offhand":
            case "close":
            case "drop":
            case "dropstack":
            case "stop":
            case "stop_all":
            case "stopfish":
            case "stopmsg":
            case "follow":
            case "come":
               break;
            default:
               throw new IllegalArgumentException("Неизвестное действие макроса: " + var5);
         }

         var1.add(new BotMacroEngine.MacroStep(var5, var4.deepCopy()));
      }

      if (var1.size() > 1000) {
         throw new IllegalArgumentException(ЩОА);
      } else {
         return List.copyOf(var1);
      }
   }

   private static int method_37(List<BotMacroEngine.MacroStep> var0) {
      int var1 = 0;

      for (BotMacroEngine.MacroStep var3 : var0) {
         var1 += 1 + method_37(var3.yes) + method_37(var3.no);
      }

      return var1;
   }

   static record MacroConfig(
      boolean enabled,
      Map<String, List<BotMacroEngine.MacroStep>> macros,
      List<String> join,
      List<String> auth,
      List<String> world,
      Map<String, JsonObject> bots
   ) {
      List<BotMacroEngine.MacroStep> event(String var1, String var2) {
         if (!this.enabled) {
            return List.of();
         } else {
            JsonObject var3 = this.bots.get(var1.toLowerCase(Locale.ROOT));
            List var10000;
            if (var3 != null && var3.has(var2)) {
               var10000 = BotMacroEngine.ф(var3, var2);
            } else {
               switch (var2) {
                  case "onJoin":
                     var10000 = this.join;
                     break;
                  case "onAuth":
                     var10000 = this.auth;
                     break;
                  case "onWorld":
                     var10000 = this.world;
                     break;
                  default:
                     throw new IllegalArgumentException("Неизвестное событие: " + var2);
               }
            }

            return var10000.stream().flatMap(var1x -> this.macros.get(var1x).stream()).toList();
         }
      }
   }

   static record MacroStep(String action, JsonObject arguments, List<BotMacroEngine.MacroStep> yes, List<BotMacroEngine.MacroStep> no) {
      MacroStep(String var1, JsonObject var2) {
         this(var1, var2, List.of(), List.of());
      }
   }

   static final class RunningMacro {
      private final ArrayDeque<BotMacroEngine.MacroStep> Э = new ArrayDeque<>();
      private double хП;
      private long 必М;
      private BotMacroEngine.MacroStep З;
      private double хф;
      private static final String ащА = new String("Очередь макросов переполнена");
      private static final String ащг = new String("condition");
      private static final double ащЖ = 1000000.0;
      private static final String ащЭ = new String("wait_until");
      private static final String ащЙ = new String("timeout_ms");
      private static final String ащФ = new String("timeout_ms");
      private static final double ащЮ = 10000.0;
      private static final String ащъ = new String("condition");
      private static final String ащЛ = new String("if");
      private static final String ащO = new String("Очередь макросов переполнена");
      private static final String ащТ = new String("wait");
      private static final String ащЧ = new String("ms");

      void 西(List<BotMacroEngine.MacroStep> var1) {
         if (this.Э.size() + var1.size() > 2000) {
            throw new IllegalStateException(ащА);
         } else {
            this.Э.addAll(var1);
         }
      }

      void Х(long var1, boolean var3, Predicate<BotMacroEngine.MacroStep> var4, Consumer<BotMacroEngine.MacroStep> var5) {
         double var6 = this.必М == 0L ? 0.0 : (double)Math.max(0L, var1 - this.必М) / 1000000.0;
         this.必М = var1;
         if (var3) {
            this.хП = Math.max(0.0, this.хП - var6);
            if (!(this.хП > 0.0) && !this.Э.isEmpty()) {
               BotMacroEngine.MacroStep var8 = this.Э.getFirst();
               if (var8.action.equals(ащЭ)) {
                  if (this.З != var8) {
                     this.З = var8;
                     this.хф = 0.0;
                  } else {
                     this.хф += var6;
                  }

                  if (var4.test(var8)) {
                     this.Э.removeFirst();
                     this.З = null;
                  } else if (this.хф >= (var8.arguments.has(ащЙ) ? var8.arguments.get(ащФ).getAsDouble() : 10000.0)) {
                     throw new IllegalStateException("Тайм-аут ожидания: " + var8.arguments.get(ащъ).getAsString());
                  }
               } else {
                  this.Э.removeFirst();
                  if (!var8.action.equals(ащЛ)) {
                     if (var8.action.equals(ащТ)) {
                        this.хП = var8.arguments.get(ащЧ).getAsDouble();
                     } else {
                        var5.accept(var8);
                     }
                  } else {
                     List var9 = var4.test(var8) ? var8.yes : var8.no;
                     if (this.Э.size() + var9.size() > 2000) {
                        throw new IllegalStateException(ащO);
                     }

                     for (int var10 = var9.size() - 1; var10 >= 0; var10--) {
                        this.Э.addFirst((BotMacroEngine.MacroStep)var9.get(var10));
                     }
                  }
               }
            }
         }
      }

      void хБ() {
         this.Э.clear();
         this.хП = 0.0;
         this.必М = 0L;
         this.З = null;
         this.хф = 0.0;
      }

      String АЦ() {
         return "шагов в очереди: "
            + this.Э.size()
            + "; пауза: "
            + Math.round(this.хП)
            + " мс"
            + (this.З == null ? "" : "; ожидает " + this.З.arguments.get(ащг).getAsString());
      }

      void Х(long var1, boolean var3, Consumer<BotMacroEngine.MacroStep> var4) {
         this.Х(var1, var3, var0 -> true, var4);
      }
   }
}
