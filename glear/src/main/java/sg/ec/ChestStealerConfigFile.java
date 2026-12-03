package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.LinkedHashSet;
import java.util.Map.Entry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ChestStealerConfigFile extends ConfigFile {
   private static final String сЬЯ = new String("dimasik/client");
   private static final String сЬЦ = new String("stealer");

   private ChestStealerModule method_426__ChestStealerModule_13al6cb() {
      return DimasikClient.getInstance().getManagers().getModules().getChestStealer();
   }

   @Override
   protected void writeContent() {
      JsonObject var1 = new JsonObject();

      for (Identifier var3 : this.method_426__ChestStealerModule_13al6cb().getSelectedItems()) {
         var1.addProperty(var3.toString(), true);
      }

      this.writeJson(var1);
   }

   @Override
   protected void readContent() {
      String var1 = this.readText();
      if (!var1.isEmpty()) {
         JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
         LinkedHashSet var3 = new LinkedHashSet();

         for (Entry var5 : var2.entrySet()) {
            if (!((JsonElement)var5.getValue()).isJsonPrimitive()
               || !((JsonElement)var5.getValue()).getAsJsonPrimitive().isBoolean()
               || ((JsonElement)var5.getValue()).getAsBoolean()) {
               Identifier var6 = Identifier.tryParse((String)var5.getKey());
               if (var6 != null && BuiltInRegistries.ITEM.containsKey(var6)) {
                  var3.add(var6);
               }
            }
         }

         this.method_426__ChestStealerModule_13al6cb().setSelectedItems(var3);
      }
   }

   public ChestStealerConfigFile() {
      super(сЬЯ, сЬЦ);
   }
}
