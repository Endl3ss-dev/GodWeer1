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
import java.nio.file.Files;
import java.util.ArrayList;

public class ThemeConfigFile extends ConfigFile {
   private final ThemeRegistry themeRegistry;
   private boolean сс;
   private static final String сСЬ = new String("dimasik/configs");
   private static final String сСУ = new String("themes");
   private static final String сСб = new String("current");
   private static final String сСС = new String("active");
   private static final String сСд = new String("name");
   private static final String сСИ = new String("creator");
   private static final String сС9 = new String("colors");
   private static final String сСк = new String("themes");
   private static final String сС3 = new String("current");
   private static final String сС衣 = new String("current");
   private static final String сСХ = new String("themes");
   private static final String сС1 = new String("themes");
   private static final String сСн = new String("themes");
   private static final String сС_ = new String("name");
   private static final String сС0 = new String("colors");
   private static final String сСу = new String("colors");
   private static final String сСI = new String("name");
   private static final String сСы = new String("creator");
   private static final String сСш = new String("creator");
   private static final String сСц = new String("Unknown");
   private static final String сдЕ = new String("colors");
   private static final String сдЗ = new String("active");
   private static final String сдН = new String("active");
   private static final String сдЩ = new String("active");

   public ThemeConfigFile(ThemeRegistry themeRegistry) {
      super(сСЬ, сСУ);
      this.themeRegistry = themeRegistry;
   }

   @Override
   protected void writeContent() {
      if (this.сс) {
         JsonObject var1 = new JsonObject();
         var1.addProperty(сСб, this.themeRegistry.getSelectedName());
         var1.add(сСС, this.themeRegistry.saveState());
         JsonArray var2 = new JsonArray();

         for (ThemePalette var4 : this.themeRegistry.getEditableThemes()) {
            JsonObject var5 = new JsonObject();
            var5.addProperty(сСд, var4.getName());
            var5.addProperty(сСИ, var4.getAuthor());
            JsonArray var6 = new JsonArray();

            for (int var10 : var4.getColors()) {
               var6.add(var10);
            }

            var5.add(сС9, var6);
            var2.add(var5);
         }

         var1.add(сСк, var2);
         this.writeJson(var1);
      }
   }

   @Override
   protected void readContent() {
      this.сс = false;
      String var1 = this.readText();
      if (var1 != null && !var1.isBlank()) {
         JsonElement var2 = JsonParser.parseString(var1);
         if (var2.isJsonObject()) {
            JsonObject var3 = var2.getAsJsonObject();
            String var4 = var3.has(сС3) ? var3.get(сС衣).getAsString() : "";
            ArrayList var5 = new ArrayList();
            if (var3.has(сСХ) && var3.get(сС1).isJsonArray()) {
               for (JsonElement var8 : var3.getAsJsonArray(сСн)) {
                  if (var8.isJsonObject()) {
                     JsonObject var9 = var8.getAsJsonObject();
                     if (var9.has(сС_) && var9.has(сС0) && var9.get(сСу).isJsonArray()) {
                        String var10 = var9.get(сСI).getAsString();
                        String var11 = var9.has(сСы) ? var9.get(сСш).getAsString() : сСц;
                        JsonArray var12 = var9.getAsJsonArray(сдЕ);
                        int[] var13 = new int[var12.size()];

                        for (int var14 = 0; var14 < var12.size(); var14++) {
                           var13[var14] = var12.get(var14).getAsInt();
                        }

                        var5.add(new ThemePalette(var10, var11, true, var13));
                     }
                  }
               }
            }

            JsonObject var15 = var3.has(сдЗ) && var3.get(сдН).isJsonObject() ? var3.getAsJsonObject(сдЩ) : null;
            this.themeRegistry.load(var5, var4, var15);
            this.сс = true;
         }
      } else {
         this.сс = !Files.exists(this.getPath());
      }
   }
}
