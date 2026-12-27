package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class MainMenuConfigFile extends ConfigFile {
   private String backgroundId = MainMenuBackground.SAKURA.getId();
   private static final String CONFIG_DIRECTORY = new String("dimasik/client");
   private static final String CONFIG_NAME = new String("mainmenu");
   private static final String WRITE_THEME_KEY = new String("theme");
   private static final String HAS_THEME_KEY = new String("theme");
   private static final String NULL_THEME_KEY = new String("theme");
   private static final String READ_THEME_KEY = new String("theme");

   public MainMenuBackground getBackground() {
      return MainMenuBackground.fromId(this.backgroundId);
   }

   @Override
   protected void readContent() {
      String text = this.readText();
      if (text != null && !text.isBlank()) {
         JsonObject json = JsonParser.parseString(text).getAsJsonObject();
         if (json.has(HAS_THEME_KEY) && !json.get(NULL_THEME_KEY).isJsonNull()) {
            this.backgroundId = MainMenuBackground.fromId(json.get(READ_THEME_KEY).getAsString()).getId();
         }
      }
   }

   @Override
   protected void writeContent() {
      JsonObject json = new JsonObject();
      json.addProperty(WRITE_THEME_KEY, this.backgroundId);
      this.writeJson(json);
   }

   public String getBackgroundId() {
      return this.backgroundId;
   }

   public MainMenuConfigFile() {
      super(CONFIG_DIRECTORY, CONFIG_NAME);
   }

   public void setBackgroundId(String id) {
      this.backgroundId = MainMenuBackground.fromId(id).getId();
      this.save();
   }
}
