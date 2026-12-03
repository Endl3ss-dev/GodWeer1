package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

public final class DiscordActivityConfig {
   private final long applicationId;
   private final String details;
   private final String state;
   private final String largeImage;
   private final String largeText;
   private final String smallImage;
   private final String smallText;
   private final boolean showStartTimestamp;
   private final boolean showServerFallback;
   private final long updateIntervalMillis;
   private final long reconnectIntervalMillis;
   private final List<DiscordActivityButton> buttons;
   private static final String SINGLEPLAYER_STATE = new String("Singleplayer");

   public long getReconnectIntervalMillis() {
      return this.reconnectIntervalMillis;
   }

   public DiscordActivityConfig(
      long applicationId,
      String details,
      String state,
      String largeImage,
      String largeText,
      String smallImage,
      String smallText,
      boolean showStartTimestamp,
      boolean showServerFallback,
      long updateIntervalMillis,
      long reconnectIntervalMillis,
      List<DiscordActivityButton> buttons
   ) {
      this.applicationId = applicationId;
      this.details = details;
      this.state = state;
      this.largeImage = largeImage;
      this.largeText = largeText;
      this.smallImage = smallImage;
      this.smallText = smallText;
      this.showStartTimestamp = showStartTimestamp;
      this.showServerFallback = showServerFallback;
      this.updateIntervalMillis = updateIntervalMillis;
      this.reconnectIntervalMillis = reconnectIntervalMillis;
      this.buttons = List.copyOf(buttons);
   }

   private String getServerState(Minecraft client) {
      if (client == null || client.level == null) {
         return "";
      } else if (client.isLocalServer()) {
         return SINGLEPLAYER_STATE;
      } else if (client.getConnection() == null) {
         return "";
      } else {
         ServerData server = client.getConnection().getServerData();
         return server == null ? "" : server.ip;
      }
   }

   public long getUpdateIntervalMillis() {
      return this.updateIntervalMillis;
   }

   public String getState() {
      return this.state;
   }

   public String resolveState(Minecraft client) {
      if (!this.showServerFallback) {
         return this.state;
      } else {
         String serverState = this.getServerState(client);
         if (DiscordActivityButton.isBlank(serverState)) {
            return this.state;
         } else {
            return DiscordActivityButton.isBlank(this.state) ? serverState : this.state;
         }
      }
   }

   public boolean isValid() {
      return this.applicationId > 0L;
   }

   public long getApplicationId() {
      return this.applicationId;
   }

   public String getDetails() {
      return this.details;
   }

   public String getSmallText() {
      return this.smallText;
   }

   public String getSmallImage() {
      return this.smallImage;
   }

   public String getLargeImage() {
      return this.largeImage;
   }

   public boolean isStartTimestampEnabled() {
      return this.showStartTimestamp;
   }

   public List<DiscordActivityButton> getButtons() {
      return this.buttons;
   }

   public String getLargeText() {
      return this.largeText;
   }
}
