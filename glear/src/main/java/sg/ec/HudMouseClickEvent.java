package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class HudMouseClickEvent extends CancellableEvent implements Event {
   private final float mouseX;
   private final float mouseY;
   private final int button;

   public float getMouseX() {
      return this.mouseX;
   }

   public int getButton() {
      return this.button;
   }

   public HudMouseClickEvent(float mouseX, float mouseY, int button) {
      this.mouseX = mouseX;
      this.mouseY = mouseY;
      this.button = button;
   }

   public float getMouseY() {
      return this.mouseY;
   }
}
