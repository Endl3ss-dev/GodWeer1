package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;

public final class ConfiguredDiscordActivity extends DiscordActivity {
   private final DiscordActivityConfig config;
   private static final String BUTTONS_KEY = new String("buttons");

   public ConfiguredDiscordActivity(DiscordActivityConfig config, Minecraft client, long startTimeSeconds) {
      this.config = config;
      this.setIfNotBlank(config.getDetails(), this::setDetails);
      this.setIfNotBlank(config.resolveState(client), this::setState);
      if (!DiscordActivityButton.isBlank(config.getLargeImage())) {
         this.setLargeImage(config.getLargeImage(), this.nullIfBlank(config.getLargeText()));
      }

      if (!DiscordActivityButton.isBlank(config.getSmallImage())) {
         this.setSmallImage(config.getSmallImage(), this.nullIfBlank(config.getSmallText()));
      }

      if (config.isStartTimestampEnabled()) {
         this.setStart(startTimeSeconds);
      }
   }

   @Override
   public JsonObject toJson() {
      JsonObject json = super.toJson();
      JsonArray buttons = new JsonArray();
      int count = 0;

      for (DiscordActivityButton button : this.config.getButtons()) {
         if (button.isValid()) {
            buttons.add(button.toJson());
            if (++count == 2) {
               break;
            }
         }
      }

      if (buttons.size() > 0) {
         json.add(BUTTONS_KEY, buttons);
      }

      return json;
   }

   private String nullIfBlank(String value) {
      return DiscordActivityButton.isBlank(value) ? null : value;
   }

   private void setIfNotBlank(String value, ConfiguredDiscordActivity.TextSetter setter) {
      if (!DiscordActivityButton.isBlank(value)) {
         setter.ЮГ(value);
      }
   }

   private interface TextSetter {
      void ЮГ(String var1);
   }
}
