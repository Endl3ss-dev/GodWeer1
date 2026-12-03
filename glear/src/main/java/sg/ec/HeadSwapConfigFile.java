package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.resources.Identifier;

public final class HeadSwapConfigFile extends ConfigFile {
   private static final String иТ = new String("dimasik/client");
   private static final String иЧ = new String("headswap");
   private static final String ив = new String("item");
   private static final String иж = new String("name");
   private static final String ищ = new String("item");
   private static final String и7 = new String("name");
   private static final String иl = new String("item");
   private static final String ио = new String("name");

   public HeadSwapConfigFile() {
      super(иТ, иЧ);
   }

   private HeadSwapModule method_32__HeadSwapModule_11g1j1d() {
      return DimasikClient.getInstance().getManagers().getModules().getHeadSwap();
   }

   @Override
   protected void readContent() {
      String var1 = this.readText();
      if (!var1.isEmpty()) {
         JsonObject var2 = JsonParser.parseString(var1).getAsJsonObject();
         if (var2.has(ищ) && var2.has(и7)) {
            Identifier var3 = Identifier.tryParse(var2.get(иl).getAsString());
            String var4 = var2.get(ио).getAsString();
            this.method_32__HeadSwapModule_11g1j1d().з(var3, var4);
         } else {
            this.method_32__HeadSwapModule_11g1j1d().вЬ();
         }
      }
   }

   @Override
   protected void writeContent() {
      JsonObject var1 = new JsonObject();
      HeadSwapModule var2 = this.method_32__HeadSwapModule_11g1j1d();
      if (var2.шэ()) {
         Identifier var3 = var2.method_415__Identifier_1cexznr();
         if (var3 != null) {
            var1.addProperty(ив, var3.toString());
         }

         var1.addProperty(иж, var2.дф());
      }

      this.writeJson(var1);
   }
}
