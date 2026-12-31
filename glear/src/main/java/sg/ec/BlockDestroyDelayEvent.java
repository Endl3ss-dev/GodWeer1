package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class BlockDestroyDelayEvent implements Event {
   private final int delay;
   private boolean clearDelay;

   public boolean shouldClearDelay() {
      return this.clearDelay;
   }

   public int getDelay() {
      return this.delay;
   }

   public void setClearDelay(boolean clearDelay) {
      this.clearDelay = clearDelay;
   }

   public BlockDestroyDelayEvent(int delay) {
      this.delay = delay;
   }
}
