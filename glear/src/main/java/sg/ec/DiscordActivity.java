package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;

public class DiscordActivity {
   private String details;
   private String state;
   private DiscordActivity.Assets assets;
   private DiscordActivity.Timestamps timestamps;

   public void setEnd(long end) {
      if (this.timestamps == null) {
         this.timestamps = new DiscordActivity.Timestamps();
      }

      this.timestamps.end = end;
   }

   public void setLargeImage(String image, String text) {
      if (this.assets == null) {
         this.assets = new DiscordActivity.Assets();
      }

      this.assets.largeImage = image;
      this.assets.largeText = text;
   }

   public void setState(String state) {
      this.state = state;
   }

   public void setDetails(String details) {
      this.details = details;
   }

   public void setSmallImage(String image, String text) {
      if (this.assets == null) {
         this.assets = new DiscordActivity.Assets();
      }

      this.assets.smallImage = image;
      this.assets.smallText = text;
   }

   public void setStart(long start) {
      if (this.timestamps == null) {
         this.timestamps = new DiscordActivity.Timestamps();
      }

      this.timestamps.start = start;
   }

   public JsonObject toJson() {
      JsonObject activity = new JsonObject();
      if (this.details != null) {
         activity.addProperty("details", this.details);
      }

      if (this.state != null) {
         activity.addProperty("state", this.state);
      }

      if (this.assets != null) {
         JsonObject assetsJson = new JsonObject();
         if (this.assets.largeImage != null) {
            assetsJson.addProperty("large_image", this.assets.largeImage);
         }

         if (this.assets.largeText != null) {
            assetsJson.addProperty("large_text", this.assets.largeText);
         }

         if (this.assets.smallImage != null) {
            assetsJson.addProperty("small_image", this.assets.smallImage);
         }

         if (this.assets.smallText != null) {
            assetsJson.addProperty("small_text", this.assets.smallText);
         }

         activity.add("assets", assetsJson);
      }

      if (this.timestamps != null) {
         JsonObject timestampsJson = new JsonObject();
         if (this.timestamps.start != null) {
            timestampsJson.addProperty("start", this.timestamps.start);
         }

         if (this.timestamps.end != null) {
            timestampsJson.addProperty("end", this.timestamps.end);
         }

         activity.add("timestamps", timestampsJson);
      }

      return activity;
   }

   public static class Assets {
      public String largeImage;
      public String largeText;
      public String smallImage;
      public String smallText;
   }

   public static class Timestamps {
      public Long start;
      public Long end;
   }
}
