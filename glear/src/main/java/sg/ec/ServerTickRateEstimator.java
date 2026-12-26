package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.util.Mth;

public class ServerTickRateEstimator extends ClientService {
   private static final float Нгя = 20.0F;
   long lastUpdateNanos;
   private static final float Нг5 = 1.0E9F;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener = this::onPacketReceive;
   private static final float Нгэ = 20.0F;
   private static float tickRateDelta = 0.0F;
   private static float ticksPerSecond = 20.0F;

   // [+] HUD must not display the default/stale 20 TPS as a measured value.
   private static Object sampledConnection;
   private static long recentSampleNanos;
   private static int connectionSamples;

   public static float getRecentTicksPerSecond() {
      return MC.getConnection() != null && MC.getConnection() == sampledConnection
         && connectionSamples >= 2 && System.nanoTime() - recentSampleNanos <= 5000000000L
         ? ticksPerSecond : Float.NaN;
   }

   public static float getTicksPerSecond() {
      return ticksPerSecond;
   }

   private void onPacketReceive(PacketReceiveEvent event) {
      if (event.getPacket() instanceof ClientboundSetTimePacket) {
         this.sampleTimeUpdate();
      }
   }

   public static float getTickRateDelta() {
      return tickRateDelta;
   }

   private void sampleTimeUpdate() {
      Object connection = MC.getConnection();
      if (connection != sampledConnection) {
         sampledConnection = connection;
         connectionSamples = 0;
      }
      connectionSamples = Math.min(2, connectionSamples + 1);
      recentSampleNanos = System.nanoTime();
      long elapsedNanos = System.nanoTime() - this.lastUpdateNanos;
      float maximumTps = 20.0F;
      float measuredTps = maximumTps * (1.0E9F / (float)elapsedNanos);
      float clampedTps = Mth.clamp(measuredTps, 0.0F, maximumTps);
      ticksPerSecond = (float)Math.round(clampedTps * 2.0F) / 2.0F;
      tickRateDelta = clampedTps - maximumTps;
      this.lastUpdateNanos = System.nanoTime();
   }
}
