package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class AccumulatedMouseMovementEvent implements Event {
   private final double deltaX;
   private final double deltaY;

   public AccumulatedMouseMovementEvent(double deltaX, double deltaY) {
      this.deltaX = deltaX;
      this.deltaY = deltaY;
   }

   public double getDeltaX() {
      return this.deltaX;
   }

   public double getDeltaY() {
      return this.deltaY;
   }
}
