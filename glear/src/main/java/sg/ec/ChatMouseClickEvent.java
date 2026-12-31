package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class ChatMouseClickEvent extends CancellableEvent implements Event {
   private final float mouseX;
   private final float mouseY;
   private final int button;
   private final boolean doubleClick;

   public boolean isDoubleClick() {
      return this.doubleClick;
   }

   public float getMouseX() {
      return this.mouseX;
   }

   public ChatMouseClickEvent(float mouseX, float mouseY, int button, boolean doubleClick) {
      this.mouseX = mouseX;
      this.mouseY = mouseY;
      this.button = button;
      this.doubleClick = doubleClick;
   }

   public int getButton() {
      return this.button;
   }

   public float getMouseY() {
      return this.mouseY;
   }
}
