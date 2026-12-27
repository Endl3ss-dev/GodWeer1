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

public class MacroConfigFile extends ConfigFile {
   private static final String сЯр = new String("dimasik/client");
   private static final String сЯГ = new String("macro");

   public MacroConfigFile() {
      super(сЯр, сЯГ);
   }

   @Override
   protected void writeContent() {
      JsonObject var1 = new JsonObject();

      for (KeybindMacro var3 : DimasikClient.getInstance().getManagers().getMacros()) {
         var1.addProperty(var3.getCommand(), var3.getKeyCode());
      }

      this.writeJson(var1);
   }

   @Override
   protected void readContent() {
      if (!this.readText().isEmpty()) {
         JsonParser var1 = new JsonParser();
         JsonObject var2 = var1.parse(this.readText()).getAsJsonObject();
         DimasikClient.getInstance().getManagers().getMacros().clear();

         for (Entry var4 : var2.entrySet()) {
            DimasikClient.getInstance().getManagers().getMacros().add(new KeybindMacro((String)var4.getKey(), ((JsonElement)var4.getValue()).getAsInt()));
         }
      }
   }
}
