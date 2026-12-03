package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class AnchorActionTicks {
   private int lastActionTick = -1;
   private int markedTick = -1;
   private int waitStartedTick = -1;

   public void clearWait() {
      this.waitStartedTick = -1;
   }

   public boolean hasWaitElapsed(int tick, int delay) {
      if (this.waitStartedTick >= 0 && tick >= this.waitStartedTick) {
         return tick - this.waitStartedTick > delay;
      } else {
         this.waitStartedTick = tick;
         return false;
      }
   }

   public boolean isDifferentTick(int tick) {
      return this.markedTick < 0 || tick < this.markedTick || tick > this.markedTick;
   }

   public void reset() {
      this.lastActionTick = this.markedTick = this.waitStartedTick = -1;
   }

   public void markWait(int tick) {
      this.waitStartedTick = tick;
   }

   public void markTick(int tick) {
      this.markedTick = tick;
   }

   public boolean tryAction(int tick, int interval) {
      if (this.lastActionTick >= 0 && tick >= this.lastActionTick && tick - this.lastActionTick < interval) {
         return false;
      } else {
         this.lastActionTick = tick;
         return true;
      }
   }
}
