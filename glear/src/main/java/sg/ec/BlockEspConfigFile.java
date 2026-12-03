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
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

public final class BlockEspConfigFile extends ConfigFile {
   private static final String ЕбЯ = new String("dimasik/client");
   private static final String ЕбЦ = new String("blockesp");
   private static final String Еб4 = new String("target");
   private static final String Ебя = new String("color");
   private static final String Еб5 = new String("properties");
   private static final String Ебэ = new String("blockesp");
   private static final String Еб2 = new String("blockesp");
   private static final String Еб6 = new String("color");
   private static final String Еб8 = new String("target");
   private static final String Ебю = new String("target");
   private static final String Ебм = new String("block");
   private static final String Ебь = new String("block");
   private static final String Еби = new String("color");
   private static final int Ебе = 16777215;
   private static final String ЕбМ = new String("properties");
   private static final String Ебч = new String("properties");
   private static final String Ебп = new String("properties");

   @Override
   protected void writeContent() {
      JsonArray var1 = new JsonArray();

      for (EspTargetRegistry.TargetRule sx : this.西().copyRules()) {
         JsonObject sxx = new JsonObject();
         sxx.addProperty(Еб4, sx.target());
         sxx.addProperty(Ебя, sx.color());
         if (sx.hasProperties()) {
            JsonObject sxxx = new JsonObject();
            sx.properties().forEach(sxxx::addProperty);
            sxx.add(Еб5, sxxx);
         }

         var1.add(sxx);
      }

      JsonObject sx = new JsonObject();
      sx.add(Ебэ, var1);
      this.writeJson(sx);
   }

   private EspTargetRegistry 西() {
      return DimasikClient.getInstance().getManagers().getEspTargets();
   }

   public BlockEspConfigFile() {
      super(ЕбЯ, ЕбЦ);
   }

   private Map<String, String> 西(JsonObject var1) {
      if (var1.has(ЕбМ) && var1.get(Ебч).isJsonObject()) {
         LinkedHashMap var2 = new LinkedHashMap();

         for (Entry var4 : var1.getAsJsonObject(Ебп).entrySet()) {
            JsonElement var5 = (JsonElement)var4.getValue();
            if (var5 != null && var5.isJsonPrimitive()) {
               var2.put((String)var4.getKey(), var5.getAsString());
            }
         }

         return var2;
      } else {
         return Map.of();
      }
   }

   @Override
   protected void readContent() {
      String var1 = this.readText();
      if (!var1.isEmpty()) {
         JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
         JsonArray var3 = var2.getAsJsonArray(Еб2);
         if (var3 != null) {
            ArrayList var4 = new ArrayList();

            for (JsonElement var6 : var3) {
               if (var6.isJsonObject()) {
                  JsonObject var7 = var6.getAsJsonObject();
                  if (var7.has(Еб6)) {
                     String var8 = var7.has(Еб8) ? Ебю : (var7.has(Ебм) ? Ебь : null);
                     if (var8 != null) {
                        String var9 = EspTargetRegistry.normalizeTarget(var7.get(var8).getAsString());
                        if (var9 != null) {
                           Identifier var10 = Identifier.tryParse(var9);
                           if (var10 != null && (BuiltInRegistries.BLOCK.containsKey(var10) || BuiltInRegistries.ENTITY_TYPE.containsKey(var10))) {
                              Map var11 = this.西(var7);
                              if (!var11.isEmpty()) {
                                 Block var12 = (Block)BuiltInRegistries.BLOCK.getOptional(var10).orElse(null);
                                 var11 = BlockStatePropertyArguments.normalizeProperties(var12, var11);
                                 if (var11 == null) {
                                    continue;
                                 }
                              }

                              var4.add(new EspTargetRegistry.TargetRule(var9, var7.get(Еби).getAsInt() & 16777215, var11));
                           }
                        }
                     }
                  }
               }
            }

            this.西().replaceRules(var4);
         }
      }
   }
}
