package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class KeybindMacro {
   private final String command;
   private final int keyCode;

   public KeybindMacro(String command, int keyCode) {
      this.command = command;
      this.keyCode = keyCode;
   }

   public int getKeyCode() {
      return this.keyCode;
   }

   public String getCommand() {
      return this.command;
   }
}
