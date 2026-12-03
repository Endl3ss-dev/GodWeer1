package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public enum KeyBindMode {
   TOGGLE("Toggle"),
   HOLD("Hold");

   private final String label;

   public static KeyBindMode fromLabel(String label) {
      return label.equals("Hold") ? HOLD : TOGGLE;
   }

   public String getLabel() {
      return this.label;
   }

   private KeyBindMode(String label) {
      this.label = label;
   }
}
