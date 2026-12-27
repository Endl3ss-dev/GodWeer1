package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class InputKeyEvent implements Event {
   private final int keyCode;
   private final int action;

   public InputKeyEvent(int keyCode, int action) {
      this.keyCode = keyCode;
      this.action = action;
   }

   public int getKeyCode() {
      return this.keyCode;
   }

   public int getAction() {
      return this.action;
   }
}
