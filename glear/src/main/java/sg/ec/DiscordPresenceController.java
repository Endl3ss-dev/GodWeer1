package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BiConsumer;
import net.minecraft.client.Minecraft;

public final class DiscordPresenceController {
   private final DiscordActivityConfig config;
   private final Minecraft client;
   private final ElapsedTimer updateTimer = new ElapsedTimer();
   private final ElapsedTimer reconnectTimer = new ElapsedTimer();
   private boolean running;
   private boolean activitySent;
   private long startTimeSeconds;
   private static final long MILLIS_PER_SECOND = 1000L;

   public void start() {
      this.running = true;
      this.activitySent = false;
      this.startTimeSeconds = System.currentTimeMillis() / 1000L;
      this.updateTimer.reset();
      this.reconnectTimer.reset();
      this.tryConnect();
   }

   public void stop() {
      this.running = false;
      this.activitySent = false;
      DiscordRichPresence.setErrorCallback((BiConsumer<Integer, String>)null);
      if (DiscordRichPresence.isConnected()) {
         DiscordRichPresence.close();
      }
   }

   public DiscordPresenceController(DiscordActivityConfig config, Minecraft client) {
      this.config = config;
      this.client = client;
   }

   private void sendActivity() {
      if (this.running && this.config.isValid() && DiscordRichPresence.isConnected()) {
         DiscordRichPresence.setActivity(new ConfiguredDiscordActivity(this.config, this.client, this.startTimeSeconds));
         this.activitySent = true;
         this.updateTimer.reset();
      }
   }

   private void tryConnect() {
      if (this.running && this.config.isValid() && !DiscordRichPresence.isConnected()) {
         DiscordRichPresence.setErrorCallback((var1, var2) -> this.activitySent = false);
         this.activitySent = DiscordRichPresence.connect(this.config.getApplicationId(), this::sendActivity);
         if (this.activitySent) {
            this.sendActivity();
         }
      }
   }

   public void tick() {
      if (this.running && this.config.isValid()) {
         if (!DiscordRichPresence.isConnected()) {
            this.activitySent = false;
            if (this.reconnectTimer.elapsedAndReset(this.config.getReconnectIntervalMillis(), true)) {
               this.tryConnect();
            }
         } else if (!this.activitySent || this.updateTimer.elapsedAndReset(this.config.getUpdateIntervalMillis(), true)) {
            this.sendActivity();
         }
      }
   }
}
