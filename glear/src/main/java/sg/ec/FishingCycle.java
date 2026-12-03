package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class FishingCycle {
   private FishingCycle.Phase phase = FishingCycle.Phase.IDLE;
   private Object trackedHook;
   private long actionAtMillis;
   private long castDeadlineMillis;
   private static final long REEL_DELAY_MILLIS = 600L;
   private static final long CAST_DELAY_MILLIS = 300L;
   private static final long CAST_TIMEOUT_MILLIS = 2500L;

   public FishingCycle.Action update(long nowMillis, Object hook, boolean biting, boolean enabled) {
      if (!enabled) {
         this.reset();
         return FishingCycle.Action.NONE;
      } else {
         if (this.phase == FishingCycle.Phase.IDLE) {
            if (hook != null && biting) {
               this.trackedHook = hook;
               this.actionAtMillis = nowMillis + 600L;
               this.phase = FishingCycle.Phase.REEL;
            }
         } else if (this.phase == FishingCycle.Phase.REEL) {
            if (hook != this.trackedHook) {
               this.reset();
            } else if (nowMillis >= this.actionAtMillis) {
               this.phase = FishingCycle.Phase.CAST;
               this.actionAtMillis = nowMillis + 300L;
               this.castDeadlineMillis = nowMillis + 2500L;
               return FishingCycle.Action.REEL;
            }
         } else if ((hook == null || hook == this.trackedHook) && nowMillis <= this.castDeadlineMillis) {
            if (hook == null && nowMillis >= this.actionAtMillis) {
               this.reset();
               return FishingCycle.Action.CAST;
            }
         } else {
            this.reset();
         }

         return FishingCycle.Action.NONE;
      }
   }

   public void reset() {
      this.phase = FishingCycle.Phase.IDLE;
      this.trackedHook = null;
      this.actionAtMillis = this.castDeadlineMillis = 0L;
   }

   public static enum Action {
      NONE,
      REEL,
      CAST;
   }

   private static enum Phase {
      IDLE,
      REEL,
      CAST;
   }
}
