package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.util.Util;

public class FixedRateFrameDispatcher {
   private long lastFrameNanos;
   private int pendingFrames;
   private final boolean limitToFps;
   private int rate = 0;
   private long intervalNanos = 0L;
   private static final long NANOS_PER_SECOND = 1000000000L;

   public void dispatch(int rate, FrameCallback... callbacks) {
      if (this.rate != rate) {
         this.intervalNanos = 1000000000L / (long)rate;
         this.rate = rate;
      }

      long now = Util.getNanos();
      long elapsed = now - this.lastFrameNanos;
      this.pendingFrames = this.pendingFrames + (int)(elapsed / this.intervalNanos);
      this.lastFrameNanos = this.lastFrameNanos + (long)this.pendingFrames * this.intervalNanos;

      for (this.pendingFrames = Math.min(this.pendingFrames, this.limitToFps ? Math.min(this.rate, Minecraft.getInstance().getFps()) : this.rate);
         this.pendingFrames > 0;
         this.pendingFrames--
      ) {
         for (FrameCallback callback : callbacks) {
            callback.onFrame();
         }
      }
   }

   public FixedRateFrameDispatcher(boolean limitToFps) {
      this.lastFrameNanos = Util.getNanos();
      this.limitToFps = limitToFps;
      this.pendingFrames = 0;
   }
}
