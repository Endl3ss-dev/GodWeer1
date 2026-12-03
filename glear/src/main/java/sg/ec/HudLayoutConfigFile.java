package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class HudLayoutConfigFile extends ConfigFile {
   private static final String Н衣Щ = new String("dimasik/client");
   private static final String Н衣а = new String("draggable");
   private static final String Н衣с = new String("hud_without_config");
   private static final String Н衣х = new String("x");
   private static final String Н衣必 = new String("y");
   private static final String Н衣П = new String("x");
   private static final String Н衣ф = new String("x");
   private static final String Н衣л = new String("y");
   private static final String Н衣Д = new String("y");
   private static final String Н衣Ш = new String(":");

   public static void В(JsonObject var0) {
      for (HudElement var2 : DimasikClient.getInstance().getManagers().getHudLayout()) {
         if (var0.has(var2.getName())) {
            if (var0.get(var2.getName()).isJsonObject()) {
               JsonObject sx = var0.getAsJsonObject(var2.getName());
               if (sx.has(Н衣П)) {
                  var2.method_39_35(sx.get(Н衣ф).getAsFloat());
               }

               if (sx.has(Н衣л)) {
                  var2.о(sx.get(Н衣Д).getAsFloat());
               }
            } else {
               String[] sxx = var0.get(var2.getName()).getAsString().split(Н衣Ш);
               if (sxx.length == 2) {
                  var2.method_39_35(Float.parseFloat(sxx[0]));
                  var2.о(Float.parseFloat(sxx[1]));
               }
            }
         }
      }
   }

   public HudLayoutConfigFile() {
      super(Н衣Щ, Н衣а);
   }

   public static JsonObject method_42e__JsonObject_76xh9f() {
      JsonObject var0 = new JsonObject();

      for (HudElement var2 : DimasikClient.getInstance().getManagers().getHudLayout()) {
         if (!var2.getName().equals(Н衣с)) {
            if (var2 instanceof ScoreboardHud) {
               ScoreboardHud var3 = (ScoreboardHud)var2;
               if (!var3.та()) {
                  continue;
               }
            }

            JsonObject var4 = new JsonObject();
            var4.addProperty(Н衣х, var2.method_445__float());
            var4.addProperty(Н衣必, var2.IЮ());
            var0.add(var2.getName(), var4);
         }
      }

      return var0;
   }

   @Override
   protected void writeContent() {
      this.writeJson(method_42e__JsonObject_76xh9f());
   }

   @Override
   protected void readContent() {
      if (!this.readText().isEmpty()) {
         JsonParser var1 = new JsonParser();
         JsonObject var2 = var1.parse(this.readText()).getAsJsonObject();
         В(var2);
      }
   }
}
