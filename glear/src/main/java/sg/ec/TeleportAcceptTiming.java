package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class TeleportAcceptTiming {
   private boolean waiting;
   private long waitStartedAt;
   private long lastAcceptAt;
   private static final long READY_WAIT_MILLIS = 500L;
   private static final long ACCEPT_INTERVAL_MILLIS = 300L;

   public boolean isWaiting() {
      return this.waiting;
   }

   public void markAccepted(long timeMillis, boolean hasPending) {
      this.lastAcceptAt = timeMillis;
      this.waiting = hasPending;
   }

   public void clearWait() {
      this.waiting = false;
      this.waitStartedAt = 0L;
   }

   public boolean isReady(long timeMillis, boolean delayElapsed, int combatSeconds) {
      if (delayElapsed && combatSeconds <= 1) {
         if (!this.waiting) {
            this.waiting = true;
            this.waitStartedAt = timeMillis;
         }

         return timeMillis - this.waitStartedAt >= 500L && timeMillis - this.lastAcceptAt >= 300L && combatSeconds == 0;
      } else {
         this.clearWait();
         return false;
      }
   }

   public void reset() {
      this.clearWait();
      this.lastAcceptAt = 0L;
   }
}
