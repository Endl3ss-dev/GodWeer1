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
import com.google.gson.JsonPrimitive;
import com.mojang.serialization.JsonOps;
import java.nio.charset.StandardCharsets;
import net.minecraft.server.packs.OverlayMetadataSection;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackFormat;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;

public final class ReallyWorldPackRewriter {
   private static final int хО = 88;
   private static final int хВ = 0;
   private static final String сФ = null;
   private static final String а1п = new String("(?:.*/)?assets/[^/]+/items/.+\\.json");
   private static final String а1Ы = new String("type");
   private static final String а1诶 = new String("special");
   private static final String а1Б = new String("model");
   private static final String а1西 = new String("type");
   private static final String а1К = new String("head");
   private static final String а1弟 = new String("kind");
   private static final String а1О = new String("player");
   private static final String а1В = new String("type");
   private static final String а1Ь = new String("minecraft:player_head");
   private static final String а1У = new String("type");
   private static final String а1б = new String("player_head");
   private static final String а1С = new String("kind");
   private static final String а1д = new String("transformation");
   private static final String а1И = new String("transformation");
   private static final String а19 = new String("type");
   private static final String а1к = new String("range_dispatch");
   private static final String а13 = new String("property");
   private static final String а1衣 = new String("custom_model_data");
   private static final String а1Х = new String("index");
   private static final String а11 = new String("index");
   private static final String а1н = new String("pack");
   private static final String а1_ = new String("dimasik_rwfixer_revision");
   private static final String а10 = new String("dimasik_rwfixer_revision");
   private static final String а1у = new String("min_format");
   private static final String а1I = new String("max_format");
   private static final String а1ы = new String(
      "{\n  \"pack\": {\"description\": \"ReallyWorld 26.2 (Dimasik fixed)\"},\n  \"overlays\": {\"entries\": [{\"directory\": \"1_21_2\"}]},\n  \"sodium\": {\n    \"ignored_shaders\": [\n      \"rendertype_entity_translucent.fsh\",\n      \"rendertype_entity_translucent.vsh\"\n    ]\n  }\n}\n"
   );
   private static final String а1ш = new String("pack");
   private static final String а1ц = new String("description");
   private static final String анЕ = new String("description");
   private static final String анЗ = new String("ReallyWorld 26.2 (RwFixed)");
   private static final String анН = new String("pack_format");
   private static final String анЩ = new String("supported_formats");
   private static final String ана = new String("min_format");
   private static final String анс = new String("max_format");
   private static final String анх = new String("overlays");
   private static final String ан必 = new String("entries");
   private static final String анП = new String("formats");
   private static final String анф = new String("min_format");
   private static final String анл = new String("min_format");
   private static final String анД = new String("min_inclusive");
   private static final String анШ = new String("max_format");
   private static final String анР = new String("max_format");
   private static final String анз = new String("max_inclusive");
   private static final String анр = new String("min_format");
   private static final String анГ = new String("min_inclusive");
   private static final String ант = new String("min_format");
   private static final String анА = new String("max_inclusive");
   private static final String анг = new String("max_format");
   private static final String анЖ = new String("formats");
   private static final String анЭ = new String("formats");
   private static final String анЙ = new String("sodium");
   private static final String анФ = new String("ignored_shaders");
   private static final String анЮ = new String("rendertype_entity_translucent.fsh");
   private static final String анъ = new String("rendertype_entity_translucent.vsh");
   private static final String анЛ = new String("ignored_shaders");
   private static final String анO = new String("dimasik_rwfixer_revision");
   private static final String анТ = new String("pack");
   private static final String анЧ = new String("overlays");
   private static final String анв = new String("overlays");
   private static final String анж = new String("min_inclusive");
   private static final String анщ = new String(
      "{\n  \"translation\": [0.5, 0.0, 0.5],\n  \"left_rotation\": [1.0, 0.0, 0.0, -0.0],\n  \"scale\": [1.0, 1.0, 1.0],\n  \"right_rotation\": [0.0, 0.0, 0.0, 1.0]\n}\n"
   );
   private static final JsonObject л = JsonParser.parseString(анщ).getAsJsonObject();

   public static boolean method_42d__boolean(byte[] var0) {
      try {
         JsonObject var1 = JsonParser.parseString(new String(var0, StandardCharsets.UTF_8)).getAsJsonObject();
         JsonObject sx = var1.getAsJsonObject(а1н);
         boolean sxx = var1.has(а1_) && var1.get(а10).getAsInt() == 4 && sx.get(а1у).getAsInt() == 88 && sx.get(а1I).getAsInt() == 88;
         if (sxx) {
            о(var1);
         }

         return sxx;
      } catch (RuntimeException var41) {
         return false;
      }
   }

   private static boolean I(JsonObject var0, String var1, String var2) {
      JsonElement var3 = var0.get(var1);
      return var3 != null && var3.isJsonPrimitive() && (var2.equals(var3.getAsString()) || ("minecraft:" + var2).equals(var3.getAsString()));
   }

   public static String ИВ(String var0) {
      return "RwFixed-r4-" + var0 + ".zip";
   }

   private static byte[] I(JsonObject var0) {
      JsonObject var1 = l(var0, а1ш);
      if (!var1.has(а1ц)) {
         var1.addProperty(анЕ, анЗ);
      }

      var1.remove(анН);
      var1.remove(анЩ);
      var1.addProperty(ана, 88);
      var1.addProperty(анс, 88);
      if (var0.get(анх) instanceof JsonObject var2 && var2.get(ан必) instanceof JsonArray var3) {
         boolean var12 = false;

         for (JsonElement var6 : var3) {
            if (var6 instanceof JsonObject) {
               JsonObject var7 = (JsonObject)var6;
               JsonElement var8 = var7.get(анП);
               if (!var7.has(анф)) {
                  var7.add(анл, I(var8, анД));
               }

               if (!var7.has(анШ)) {
                  var7.add(анР, I(var8, анз));
               }

               var12 |= I(var7.get(анр)) <= PackFormat.lastPreMinorVersion(PackType.CLIENT_RESOURCES);
            }
         }

         for (JsonElement var18 : var3) {
            if (var18 instanceof JsonObject) {
               JsonObject var20 = (JsonObject)var18;
               if (var12) {
                  JsonObject var22 = new JsonObject();
                  var22.addProperty(анГ, I(var20.get(ант)));
                  var22.addProperty(анА, I(var20.get(анг)));
                  var20.add(анЖ, var22);
               } else {
                  var20.remove(анЭ);
               }
            }
         }
      }

      JsonObject var9 = l(var0, анЙ);
      JsonArray var10 = var9.get(анФ) instanceof JsonArray var13 ? var13 : new JsonArray();

      for (String var21 : new String[]{анЮ, анъ}) {
         JsonPrimitive var23 = new JsonPrimitive(var21);
         if (!var10.contains(var23)) {
            var10.add(var23);
         }
      }

      var9.add(анЛ, var10);
      var0.addProperty(анO, 4);
      о(var0);
      return var0.toString().getBytes(StandardCharsets.UTF_8);
   }

   private ReallyWorldPackRewriter() {
   }

   public static boolean ИЭ(String var0) {
      return var0.matches(а1п);
   }

   public static byte[] method_42d__byteArray1(byte[] var0) {
      JsonElement var1 = JsonParser.parseString(new String(var0, StandardCharsets.UTF_8));
      return Э(var1) ? var1.toString().getBytes(StandardCharsets.UTF_8) : var0;
   }

   private static boolean Э(JsonElement var0) {
      boolean var1 = false;
      if (var0.isJsonArray()) {
         for (JsonElement var3 : var0.getAsJsonArray()) {
            var1 |= Э(var3);
         }
      } else if (var0.isJsonObject()) {
         JsonObject var5 = var0.getAsJsonObject();
         if (I(var5, а1Ы, а1诶) && var5.get(а1Б) instanceof JsonObject var6) {
            if (I(var6, а1西, а1К) && I(var6, а1弟, а1О)) {
               var6.addProperty(а1В, а1Ь);
               var1 = true;
            }

            if (I(var6, а1У, а1б)) {
               var1 |= var6.remove(а1С) != null;
               if (!var5.has(а1д)) {
                  var5.add(а1И, л.deepCopy());
                  var1 = true;
               }
            }
         }

         if (I(var5, а19, а1к) && I(var5, а13, а1衣) && !var5.has(а1Х)) {
            var5.addProperty(а11, 0);
            var1 = true;
         }

         for (JsonElement var8 : var5.asMap().values()) {
            var1 |= Э(var8);
         }
      }

      return var1;
   }

   private static JsonElement I(JsonElement var0, String var1) {
      if (var0 instanceof JsonObject var2 && var2.has(var1)) {
         return var2.get(var1).deepCopy();
      }

      if (var0 != null && var0.isJsonPrimitive()) {
         return var0.deepCopy();
      } else {
         if (var0 instanceof JsonArray var3 && !var3.isEmpty()) {
            return var3.get(анж.equals(var1) ? 0 : var3.size() - 1).deepCopy();
         }

         return new JsonPrimitive(88);
      }
   }

   public static byte[] l() {
      JsonObject var0 = JsonParser.parseString(а1ы).getAsJsonObject();
      return I(var0);
   }

   private static JsonObject l(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      if (var2 instanceof JsonObject) {
         return (JsonObject)var2;
      } else {
         JsonObject var2x = new JsonObject();
         var0.add(var1, var2x);
         return var2x;
      }
   }

   private static void о(JsonObject var0) {
      PackMetadataSection.CLIENT_TYPE.codec().parse(JsonOps.INSTANCE, var0.get(анТ)).getOrThrow(IllegalArgumentException::new);
      if (var0.has(анЧ)) {
         OverlayMetadataSection.CLIENT_TYPE.codec().parse(JsonOps.INSTANCE, var0.get(анв)).getOrThrow(IllegalArgumentException::new);
      }
   }

   public static byte[] l(byte[] var0) {
      JsonObject var1;
      try {
         var1 = JsonParser.parseString(new String(var0, StandardCharsets.UTF_8)).getAsJsonObject();
      } catch (RuntimeException var3) {
         return l();
      }

      return I(var1);
   }

   private static int I(JsonElement var0) {
      return var0 instanceof JsonArray var1 ? var1.get(0).getAsInt() : var0.getAsInt();
   }
}
