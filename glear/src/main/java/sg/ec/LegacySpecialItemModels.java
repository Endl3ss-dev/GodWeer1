package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class LegacySpecialItemModels {
   private static final String аУ = "special";
   private static final String аб = null;
   private static final String аС = null;
   private static final String ад = null;
   private static final String аИ = null;
   private static final String а9 = null;
   private static final String ак = null;
   private static final String а3 = null;
   private static final String а衣 = null;
   private static final String аХ = null;
   private static final String а1 = null;
   private static final String ЩЗы = new String("type");
   private static final String ЩЗш = new String("This is a utility class and cannot be instantiated");
   private static final String ан = null;
   private static final String а_ = null;
   private static final String а0 = null;
   private static final String ау = null;
   private static final String аI = null;
   private static final String аы = null;
   private static final String аш = null;
   private static final String ац = null;
   private static final String сЕ = null;
   private static final String сЗ = null;
   private static final String сН = null;
   private static final String сЩ = null;
   private static final String са = null;
   private static final String сс = null;
   private static final String сх = null;
   private static final String с必 = null;
   private static final String сП = null;
   private static final String сф = null;
   private static final String сл = null;
   private static final String сД = null;
   private static final String сШ = null;
   private static final String сР = null;
   private static final String сз = null;
   private static final String ср = null;
   private static final String сГ = null;
   private static final String ст = null;
   private static final String сА = null;
   private static final String ЩЗц = new String("special");
   private static final String ЩНЕ = new String("model");
   private static final String ЩНЗ = new String("transformation");
   private static final String ЩНН = new String("transformation");
   private static final String ЩНЩ = new String("minecraft:");
   private static final String ЩНа = new String("minecraft:");
   private static final String ЩНс = new String("head");
   private static final String ЩНх = new String("texture");
   private static final String ЩН必 = new String("kind");
   private static final String ЩНП = new String("player");
   private static final String ЩНф = new String("animation");
   private static final String ЩНл = new String("kind");
   private static final String ЩНД = new String("animation");
   private static final String ЩНШ = new String("type");
   private static final String ЩНР = new String("minecraft:player_head");
   private static final String ЩНз = new String("banner");
   private static final String ЩНр = new String(
      "{\"left_rotation\":[0.0,-0.0,0.0,1.0],\"right_rotation\":[0.0,0.0,0.0,1.0],\"scale\":[0.6666667,-0.6666667,-0.6666667],\"translation\":[0.5,0.0,0.5]}"
   );
   private static final String ЩНГ = new String("conduit");
   private static final String ЩНт = new String(
      "{\"left_rotation\":[0.0,0.0,0.0,1.0],\"right_rotation\":[0.0,0.0,0.0,1.0],\"scale\":[1.0,1.0,1.0],\"translation\":[0.5,0.5,0.5]}"
   );
   private static final String ЩНА = new String("head");
   private static final String ЩНг = new String(
      "{\"left_rotation\":[1.0,0.0,0.0,-0.0],\"right_rotation\":[0.0,0.0,0.0,1.0],\"scale\":[1.0,1.0,1.0],\"translation\":[0.5,0.0,0.5]}"
   );
   private static final String ЩНЖ = new String("player_head");
   private static final String ЩНЭ = new String(
      "{\"left_rotation\":[1.0,0.0,0.0,-0.0],\"right_rotation\":[0.0,0.0,0.0,1.0],\"scale\":[1.0,1.0,1.0],\"translation\":[0.5,0.0,0.5]}"
   );
   private static final String ЩНЙ = new String("shulker_box");
   private static final String ЩНФ = new String(
      "{\"left_rotation\":[1.0,0.0,0.0,0.0],\"right_rotation\":[-0.0,-0.0,-0.0,1.0],\"scale\":[0.9995,0.9995,0.9995],\"translation\":[0.5,1.4995,0.5]}"
   );
   private static final String[] з = new String[]{ЩНз, ЩНр, ЩНГ, ЩНт, ЩНА, ЩНг, ЩНЖ, ЩНЭ, ЩНЙ, ЩНФ};
   private static final Map<String, JsonObject> Е8 = method_44b__Map_i9eozg();

   private static boolean е(JsonObject var0) {
      if (ЩНс.equals(ЦХ(method_36(var0))) && !var0.has(ЩНх)) {
         JsonElement var1 = var0.get(ЩН必);
         if (var1 != null && var1.isJsonPrimitive() && ЩНП.equals(ЦХ(var1.getAsString()))) {
            JsonElement sx = var0.get(ЩНф);
            if (sx != null && sx.isJsonPrimitive() && sx.getAsFloat() != 0.0F) {
               return false;
            } else {
               var0.remove(ЩНл);
               var0.remove(ЩНД);
               var0.addProperty(ЩНШ, ЩНР);
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static String Це(String var0) {
      JsonElement var1;
      try {
         var1 = JsonParser.parseString(var0);
      } catch (Exception var3) {
         return var0;
      }

      return var1.isJsonObject() && Е(var1) ? var1.toString() : var0;
   }

   private static boolean Е(JsonElement var0) {
      if (var0.isJsonArray()) {
         boolean var5 = false;

         for (JsonElement var7 : var0.getAsJsonArray()) {
            var5 |= Е(var7);
         }

         return var5;
      } else if (!var0.isJsonObject()) {
         return false;
      } else {
         JsonObject var1 = var0.getAsJsonObject();
         boolean var2 = Х(var1);

         for (Entry var4 : var1.entrySet()) {
            var2 |= Е((JsonElement)var4.getValue());
         }

         return var2;
      }
   }

   private static Map<String, JsonObject> method_44b__Map_i9eozg() {
      HashMap var0 = new HashMap();

      for (byte var1 = 0; var1 < з.length; var1 = (byte)(var1 + 2)) {
         var0.put(з[var1], JsonParser.parseString(з[var1 + 1]).getAsJsonObject());
      }

      return Map.copyOf(var0);
   }

   private static boolean Х(JsonObject var0) {
      if (!ЩЗц.equals(ЦХ(method_36(var0)))) {
         return false;
      } else {
         JsonElement var1 = var0.get(ЩНЕ);
         if (var1 != null && var1.isJsonObject()) {
            boolean var2 = е(var1.getAsJsonObject());
            if (var0.has(ЩНЗ)) {
               return var2;
            } else {
               JsonObject var3 = Е8.get(ЦХ(method_36(var1.getAsJsonObject())));
               if (var3 == null) {
                  return var2;
               } else {
                  var0.add(ЩНН, var3.deepCopy());
                  return true;
               }
            }
         } else {
            return false;
         }
      }
   }

   private static String method_36(JsonObject var0) {
      JsonElement var1 = var0.get(ЩЗы);
      return var1 != null && var1.isJsonPrimitive() ? var1.getAsString() : null;
   }

   private LegacySpecialItemModels() {
      throw new UnsupportedOperationException(ЩЗш);
   }

   private static String ЦХ(String var0) {
      if (var0 == null) {
         return null;
      } else {
         return var0.startsWith(ЩНЩ) ? var0.substring(ЩНа.length()) : var0;
      }
   }
}
