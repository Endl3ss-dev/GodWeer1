package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BooleanSupplier;

public class BooleanSetting extends Setting<Boolean> {
   private final KeyBinding binding = new KeyBinding(KeyBindMode.TOGGLE, -1);

   public BooleanSetting visibleWhen(BooleanSupplier visibility) {
      this.setVisibility(visibility);
      return this;
   }

   public KeyBinding getBinding() {
      return this.binding;
   }

   public BooleanSetting(String name, boolean value) {
      super(name, value);
   }
}
