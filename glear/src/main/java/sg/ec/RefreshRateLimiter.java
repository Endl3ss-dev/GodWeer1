package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;

public final class RefreshRateLimiter {
   private static long cachedRefreshIntervalNanos = 16666666L;
   private static long nextRefreshQueryNanos;
   private final long minimumIntervalNanos;
   private long nextFrameNanos;
   private static final long NANOS_PER_SECOND = 1000000000L;
   private static final long REFRESH_NANOS_PER_SECOND = 1000000000L;
   private static final long REFRESH_QUERY_INTERVAL_NANOS = 1000000000L;
   private static final long DEFAULT_REFRESH_INTERVAL_NANOS = 16666666L;

   private static long refreshIntervalNanos(long nowNanos) {
      if (nowNanos >= nextRefreshQueryNanos) {
         int refreshRate = Minecraft.getInstance().getWindow().getRefreshRate();
         if (refreshRate <= 0) {
            refreshRate = 60;
         }

         cachedRefreshIntervalNanos = 1000000000L / (long)refreshRate;
         nextRefreshQueryNanos = nowNanos + 1000000000L;
      }

      return cachedRefreshIntervalNanos;
   }

   public RefreshRateLimiter(int framesPerSecond) {
      this.minimumIntervalNanos = framesPerSecond > 0 ? 1000000000L / (long)framesPerSecond : 0L;
   }

   public boolean tryAcquire() {
      long nowNanos = System.nanoTime();
      long intervalNanos = Math.max(this.minimumIntervalNanos, refreshIntervalNanos(nowNanos));
      if (nowNanos < this.nextFrameNanos) {
         return false;
      } else {
         this.nextFrameNanos += intervalNanos;
         if (nowNanos >= this.nextFrameNanos) {
            this.nextFrameNanos = nowNanos + intervalNanos;
         }

         return true;
      }
   }

   public RefreshRateLimiter() {
      this(0);
   }
}
