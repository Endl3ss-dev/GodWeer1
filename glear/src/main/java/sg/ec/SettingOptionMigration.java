package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
public final class SettingOptionMigration {
   private static final String SETTINGS_KEY = new String("Settings");
   private static final String SETTINGS_OBJECT_KEY = new String("Settings");
   private static final String COPY_SETTINGS_KEY = new String("Settings");

   public static JsonObject migrate(JsonObject moduleJson, String settingName, String oldOption, String newOption) {
      if (moduleJson != null && moduleJson.has(SETTINGS_KEY) && moduleJson.get(SETTINGS_OBJECT_KEY).isJsonObject()) {
         JsonObject copy = moduleJson.deepCopy();
         JsonObject settings = copy.getAsJsonObject(COPY_SETTINGS_KEY);
         if (settings.has(settingName) && settings.get(settingName).isJsonPrimitive() && oldOption.equals(settings.get(settingName).getAsString())) {
            settings.addProperty(settingName, newOption);
         }

         if (settings.has(settingName + " Binds") && settings.get(settingName + " Binds").isJsonObject()) {
            JsonObject binds = settings.getAsJsonObject(settingName + " Binds");
            if (binds.has(oldOption) && !binds.has(newOption)) {
               binds.add(newOption, binds.remove(oldOption));
            }
         }

         return copy;
      } else {
         return moduleJson;
      }
   }

   private SettingOptionMigration() {
   }
}
