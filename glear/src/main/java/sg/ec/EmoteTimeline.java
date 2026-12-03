package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;
public final class EmoteTimeline {
   long startedAtNanos;
   long stoppedAtNanos;
   private static final long х_м = 1000000L;
   private static final long х_ь = 1000000L;
   private static final long х_и = -10000000L;
   private static final long х_е = 10000000L;
   private static final long х_М = 1000000L;
   private static final long х_ч = 180000000L;
   private static final float х_п = 1.0E9F;
   private static final float х_Ы = 0.18F;
   private static final float х_诶 = 1.8E8F;
   private static final float х_Б = 3.0F;
   private static final float х_西 = 3.0F;

   EmoteTimeline(long nowNanos, long ageMillis) {
      this.startedAtNanos = nowNanos - ageMillis * 1000000L;
   }

   void synchronize(long nowNanos, long ageMillis, boolean stopped, long stopAgeMillis) {
      long targetStart = nowNanos - ageMillis * 1000000L;
      this.startedAtNanos = this.startedAtNanos + Math.clamp(targetStart - this.startedAtNanos, -10000000L, 10000000L);
      if (stopped) {
         long targetStop = nowNanos - stopAgeMillis * 1000000L;
         this.stoppedAtNanos = this.stoppedAtNanos == 0L ? targetStop : Math.min(this.stoppedAtNanos, targetStop);
      }
   }

   float getOpacity(long nowNanos) {
      float ageSeconds = (float)(nowNanos - this.startedAtNanos) / 1.0E9F;
      float fadeIn = Math.clamp(ageSeconds / 0.18F, 0.0F, 1.0F);
      float fadeOut = this.stoppedAtNanos == 0L ? 1.0F : 1.0F - Math.clamp((float)(nowNanos - this.stoppedAtNanos) / 1.8E8F, 0.0F, 1.0F);
      return fadeIn * fadeIn * (3.0F - 2.0F * fadeIn) * fadeOut * fadeOut * (3.0F - 2.0F * fadeOut);
   }

   void stop(long nowNanos) {
      if (this.stoppedAtNanos == 0L) {
         this.stoppedAtNanos = nowNanos;
      }
   }

   boolean hasFinished(long nowNanos) {
      return this.stoppedAtNanos != 0L && nowNanos - this.stoppedAtNanos >= 180000000L;
   }
}
