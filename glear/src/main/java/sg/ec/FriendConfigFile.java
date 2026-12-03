package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Map.Entry;

public class FriendConfigFile extends ConfigFile {
   private static final String ЩЯ诶 = new String("dimasik/client");
   private static final String ЩЯБ = new String("friend");
   private static final String ЩЯ西 = new String("name");
   private static final String ЩЯК = new String("fakeName");
   private static final String ЩЯ弟 = new String("name");
   private static final String ЩЯО = new String("name");
   private static final String ЩЯВ = new String("name");
   private static final String ЩЯЬ = new String("fakeName");
   private static final String ЩЯУ = new String("fakeName");
   private static final String ЩЯб = new String("fakeName");

   public FriendConfigFile() {
      super(ЩЯ诶, ЩЯБ);
   }

   @Override
   protected void writeContent() {
      JsonObject var1 = new JsonObject();

      for (FriendEntry var3 : DimasikClient.getInstance().getManagers().getFriends()) {
         JsonObject var4 = new JsonObject();
         var4.addProperty(ЩЯ西, var3.getName());
         if (var3.hasAlias()) {
            var4.addProperty(ЩЯК, var3.getAlias());
         }

         var1.add(var3.getName(), var4);
      }

      this.writeJson(var1);
   }

   @Override
   protected void readContent() {
      if (!this.readText().isEmpty()) {
         JsonParser var1 = new JsonParser();
         JsonObject var2 = var1.parse(this.readText()).getAsJsonObject();
         DimasikClient.getInstance().getManagers().getFriends().clear();

         for (Entry var4 : var2.entrySet()) {
            String var5 = (String)var4.getKey();
            String var6 = null;
            JsonElement var7 = (JsonElement)var4.getValue();
            if (var7.isJsonObject()) {
               JsonObject var8 = var7.getAsJsonObject();
               if (var8.has(ЩЯ弟) && !var8.get(ЩЯО).isJsonNull()) {
                  var5 = var8.get(ЩЯВ).getAsString();
               }

               if (var8.has(ЩЯЬ) && !var8.get(ЩЯУ).isJsonNull()) {
                  var6 = var8.get(ЩЯб).getAsString();
               }
            } else if (var7.isJsonPrimitive()) {
               String var9 = var7.getAsString();
               if (!var9.equalsIgnoreCase(var5)) {
                  var6 = var9;
               }
            }

            DimasikClient.getInstance().getManagers().getFriends().put(var5, var6);
         }
      }
   }
}
