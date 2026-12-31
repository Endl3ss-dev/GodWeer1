package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class PlayerTickTimer {
   private int startTick = 0;

   public void reset() {
      this.startTick = DimasikClient.getInstance().getServices().getPlayerStateHistory().getTicks();
   }

   public boolean hasElapsed(int delay) {
      return DimasikClient.getInstance().getServices().getPlayerStateHistory().getTicks() - this.startTick >= delay;
   }
}
