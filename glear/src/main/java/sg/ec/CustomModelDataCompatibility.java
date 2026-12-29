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
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.resources.ResourceLocation;

public final class CustomModelDataCompatibility {
   public static final String аЕ = "items";
   public static final String аЗ = null;
   private static final String аН = null;
   private static final String аЩ = null;
   private static final String аа = null;
   private static final String ас = null;
   private static final String ах = null;
   private static final String а必 = null;
   private static final String аП = null;
   private static final String аф = null;
   private static final String ал = null;
   private static final String аД = null;
   private static final String аШ = null;
   private static final String аР = null;
   private static final String аз = null;
   private static final String ар = null;
   private static final String аГ = null;
   private static final String ат = null;
   private static final String аА = null;
   private static final String аг = null;
   private static final String аЖ = null;
   private static final String аЭ = null;
   private static final String аЙ = null;
   private static final String аФ = null;
   private static final String аЮ = null;
   private static final String аъ = null;
   private static final String аЛ = null;
   private static final String аO = null;
   private static final String аТ = null;
   private static final String аЧ = null;
   private static final String ав = null;
   private static final String аж = null;
   private static final String ащ = null;
   private static final String сЪю = new String("items");
   private static final String сЪм = new String("models/");
   private static final String сЪь = new String(".json");
   private static final String сЪи = new String("type");
   private static final String сЪе = new String("minecraft:range_dispatch");
   private static final String сЪМ = new String("property");
   private static final String сЪч = new String("minecraft:custom_model_data");
   private static final String сЪп = new String("entries");
   private static final String сЪЫ = new String("fallback");
   private static final String сЪ诶 = new String("model");
   private static final String сЪБ = new String("predicate");
   private static final String сЪ西 = new String("custom_model_data");
   private static final String сЪК = new String("type");
   private static final String сЪ弟 = new String("minecraft:model");
   private static final String сЪО = new String("model");
   private static final String сЪВ = new String("This is a utility class and cannot be instantiated");
   private static final String сЪЬ = new String("models/item/");
   private static final String сЪУ = new String(".json");
   private static final String сЪб = new String("models/item");
   private static final String сЪС = new String("items/");
   private static final String сЪд = new String(".json");
   private static final String сЪИ = new String("overrides");
   private static final String сЪ9 = new String("predicate");
   private static final String сЪк = new String("custom_model_data");
   private static final String сЪ3 = new String("model");
   private static final String сЪ衣 = new String("threshold");
   private static final String сЪХ = new String("model");
   private static final String сЪ1 = new String("threshold");

   private static JsonArray method_41d__JsonArray_p8b051(String var0) {
      JsonElement var1;
      try {
         var1 = JsonParser.parseString(var0);
      } catch (Exception var5) {
         return null;
      }

      if (!var1.isJsonObject()) {
         return null;
      } else {
         JsonArray sx = var1.getAsJsonObject().getAsJsonArray(сЪИ);
         if (sx != null && !sx.isEmpty()) {
            for (JsonElement sxx : sx) {
               if (!sxx.isJsonObject() || !Н(sxx.getAsJsonObject())) {
                  return null;
               }
            }

            return sx;
         } else {
            return null;
         }
      }
   }

   private static JsonObject method_31(JsonObject var0) {
      JsonElement var1 = var0.getAsJsonObject(сЪ9).get(сЪк);
      JsonElement var2 = var0.get(сЪ3);
      if (!var1.isJsonPrimitive() || !var1.getAsJsonPrimitive().isNumber()) {
         return null;
      } else if (var2 != null && var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isString()) {
         ResourceLocation var3 = method_31(var2.getAsString());
         if (var3 == null) {
            return null;
         } else {
            JsonObject var4 = new JsonObject();
            var4.addProperty(сЪ衣, var1.getAsFloat());
            var4.add(сЪХ, Л(var3));
            return var4;
         }
      } else {
         return null;
      }
   }

   private static boolean Н(JsonObject var0) {
      JsonElement var1 = var0.get(сЪБ);
      if (var1 != null && var1.isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject();
         return var2.size() == 1 && var2.has(сЪ西);
      } else {
         return false;
      }
   }

   private static ResourceLocation method_31(String var0) {
      try {
         return ResourceLocation.parse(var0);
      } catch (Exception var2) {
         return null;
      }
   }

   public static ResourceLocation Т(ResourceLocation var0) {
      String var1 = var0.getPath();
      return var1.startsWith(сЪЬ) && var1.endsWith(сЪУ) ? ResourceLocation.fromNamespaceAndPath(var0.getNamespace(), "items" + var1.substring(сЪб.length())) : null;
   }

   private static JsonObject Л(ResourceLocation var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty(сЪК, сЪ弟);
      var1.addProperty(сЪО, var0.toString());
      return var1;
   }

   public static ResourceLocation method_31(ResourceLocation var0) {
      return ResourceLocation.fromNamespaceAndPath(var0.getNamespace(), "models/item" + var0.getPath().substring(сЪю.length()));
   }

   private CustomModelDataCompatibility() {
      throw new UnsupportedOperationException(сЪВ);
   }

   public static boolean Н(ResourceLocation var0) {
      String var1 = var0.getPath();
      return var1.startsWith(сЪС) && var1.endsWith(сЪд);
   }

   public static String Л(ResourceLocation var0, String var1) {
      JsonArray var2 = method_41d__JsonArray_p8b051(var1);
      if (var2 == null) {
         return null;
      } else {
         ArrayList<JsonObject> var3 = new ArrayList<>();

         for (JsonElement var5 : var2) {
            JsonObject var6 = method_31(var5.getAsJsonObject());
            if (var6 == null) {
               return null;
            }

            var3.add(var6);
         }

         if (var3.isEmpty()) {
            return null;
         } else {
            var3.sort(Comparator.comparingDouble(var0x -> var0x.get(сЪ1).getAsDouble()));
            JsonArray var7 = new JsonArray();

            for (JsonObject var10 : var3) {
               var7.add(var10);
            }

            JsonObject var9 = new JsonObject();
            var9.addProperty(сЪи, сЪе);
            var9.addProperty(сЪМ, сЪч);
            var9.add(сЪп, var7);
            var9.add(сЪЫ, Л(ф(var0)));
            JsonObject var11 = new JsonObject();
            var11.add(сЪ诶, var9);
            return var11.toString();
         }
      }
   }

   private static ResourceLocation ф(ResourceLocation var0) {
      String var1 = var0.getPath();
      return ResourceLocation.fromNamespaceAndPath(var0.getNamespace(), var1.substring(сЪм.length(), var1.length() - сЪь.length()));
   }
}
