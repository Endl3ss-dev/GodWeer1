package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class TickCooldown {
   private boolean marked;
   private int lastTick;

   public void reset() {
      this.marked = false;
   }

   public boolean hasElapsed(int tick, int delay) {
      return !this.marked || tick - this.lastTick >= delay;
   }

   public void mark(int tick) {
      this.lastTick = tick;
      this.marked = true;
   }
}
