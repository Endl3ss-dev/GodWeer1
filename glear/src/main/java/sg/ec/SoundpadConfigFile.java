package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public final class SoundpadConfigFile extends ConfigFile {
   private final SoundpadController soundpadController;
   private static final String ащв = new String("dimasik/configs");
   private static final String ащж = new String("soundpad");
   private static final String ащщ = new String("HearLocal");
   private static final String ащ7 = new String("LocalVolume");
   private static final String ащl = new String("Bindings");
   private static final String ащо = new String("HearLocal");
   private static final String ащЪ = new String("HearLocal");
   private static final String ащй = new String("LocalVolume");
   private static final String ащЯ = new String("LocalVolume");
   private static final float ащЦ = 0.8F;
   private static final String ащ4 = new String("Bindings");
   private static final String ащя = new String("Bindings");
   private static final String ащ5 = new String("Bindings");

   @Override
   protected void writeContent() {
      JsonObject var1 = new JsonObject();
      var1.addProperty(ащщ, this.soundpadController.isLocalMonitoringEnabled());
      var1.addProperty(ащ7, this.soundpadController.getLocalVolume());
      JsonObject sx = new JsonObject();

      for (Entry<String, Integer> sxx : this.soundpadController.copyBindings().entrySet()) {
         sx.addProperty(sxx.getKey(), sxx.getValue());
      }

      var1.add(ащl, sx);
      this.writeJson(var1);
   }

   public SoundpadConfigFile(SoundpadController soundpadController) {
      super(ащв, ащж);
      this.soundpadController = soundpadController;
   }

   @Override
   protected void readContent() {
      String var1 = this.readText();
      if (!var1.isBlank()) {
         JsonObject var2 = new JsonParser().parse(var1).getAsJsonObject();
         boolean var3 = !var2.has(ащо) || var2.get(ащЪ).getAsBoolean();
         float var4 = var2.has(ащй) ? var2.get(ащЯ).getAsFloat() : 0.8F;
         LinkedHashMap var5 = new LinkedHashMap();
         if (var2.has(ащ4) && var2.get(ащя).isJsonObject()) {
            for (Entry var7 : var2.getAsJsonObject(ащ5).entrySet()) {
               var5.put((String)var7.getKey(), Integer.valueOf(((JsonElement)var7.getValue()).getAsInt()));
            }
         }

         this.soundpadController.applyConfig(var5, var3, var4);
         this.soundpadController.reload(false);
      }
   }
}
