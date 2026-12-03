package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class HudMouseScrollEvent extends CancellableEvent implements Event {
   private final float mouseX;
   private final float mouseY;
   private final double scrollDelta;

   public HudMouseScrollEvent(float mouseX, float mouseY, double scrollDelta) {
      this.mouseX = mouseX;
      this.mouseY = mouseY;
      this.scrollDelta = scrollDelta;
   }

   public float getMouseX() {
      return this.mouseX;
   }

   public double getScrollDelta() {
      return this.scrollDelta;
   }

   public float getMouseY() {
      return this.mouseY;
   }
}
