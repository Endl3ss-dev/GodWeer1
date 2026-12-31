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
import java.util.List;

public final class NukerConfigFile extends ConfigFile {
   private static final String аяы = new String("dimasik/client");
   private static final String аяш = new String("nuker");
   private static final String аяц = new String("blocks");
   private static final String а5Е = new String("blocks");
   private static final String а5З = new String("blocks");
   private static final String а5Н = new String("blocks");

   @Override
   protected void readContent() {
      String var1 = this.readText();
      if (!var1.isBlank()) {
         JsonObject sx = JsonParser.parseString(var1).getAsJsonObject();
         if (sx.has(а5Е) && sx.get(а5З).isJsonArray()) {
            List<String> sxx = new ArrayList<>();

            for (JsonElement sxxx : sx.getAsJsonArray(а5Н)) {
               if (sxxx.isJsonPrimitive() && sxxx.getAsJsonPrimitive().isString()) {
                  String sxxxx = NukerBlockRegistry.normalizeBlockId(sxxx.getAsString());
                  if (sxxxx != null) {
                     sxx.add(sxxxx);
                  }
               }
            }

            this.Л().clearBlocks();
            sxx.forEach(this.Л()::add);
         }
      }
   }

   public NukerConfigFile() {
      super(аяы, аяш);
   }

   private NukerBlockRegistry Л() {
      return DimasikClient.getInstance().getManagers().getNukerBlocks();
   }

   @Override
   protected void writeContent() {
      JsonArray var1 = new JsonArray();
      this.Л().copyBlocks().forEach(var1::add);
      JsonObject var2 = new JsonObject();
      var2.add(аяц, var1);
      this.writeJson(var2);
   }
}
