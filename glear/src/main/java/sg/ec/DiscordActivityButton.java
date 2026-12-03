package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;

public final class DiscordActivityButton {
   private final String label;
   private final String url;
   private static final String LABEL_KEY = new String("label");
   private static final String URL_KEY = new String("url");

   public String getUrl() {
      return this.url;
   }

   public JsonObject toJson() {
      JsonObject json = new JsonObject();
      json.addProperty(LABEL_KEY, this.label);
      json.addProperty(URL_KEY, this.url);
      return json;
   }

   public boolean isValid() {
      return !isBlank(this.label) && !isBlank(this.url);
   }

   public DiscordActivityButton(String label, String url) {
      this.label = label;
      this.url = url;
   }

   public String getLabel() {
      return this.label;
   }

   static boolean isBlank(String value) {
      return value == null || value.isBlank();
   }
}
