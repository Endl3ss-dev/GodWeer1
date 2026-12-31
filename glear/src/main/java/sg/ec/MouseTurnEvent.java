package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class MouseTurnEvent extends CancellableEvent implements Event {
   private float deltaX;
   private float deltaY;

   public float getDeltaY() {
      return this.deltaY;
   }

   public void setDeltaX(float deltaX) {
      this.deltaX = deltaX;
   }

   public float getDeltaX() {
      return this.deltaX;
   }

   public void setDeltaY(float deltaY) {
      this.deltaY = deltaY;
   }

   public MouseTurnEvent(float deltaX, float deltaY) {
      this.deltaX = deltaX;
      this.deltaY = deltaY;
   }
}
