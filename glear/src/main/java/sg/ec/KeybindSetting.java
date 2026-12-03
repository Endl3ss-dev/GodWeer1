package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BooleanSupplier;

public class KeybindSetting extends Setting<Integer> {
   public KeybindSetting(String name, BooleanSupplier visibility) {
      super(name, -1);
      this.visibleWhen(visibility);
   }

   public KeybindSetting(String name) {
      super(name, -1);
   }

   public KeybindSetting visibleWhen(BooleanSupplier visibility) {
      this.setVisibility(visibility);
      return this;
   }

   public KeybindSetting(String name, int keyCode, BooleanSupplier visibility) {
      super(name, keyCode);
      this.visibleWhen(visibility);
   }

   public KeybindSetting(String name, int keyCode) {
      super(name, keyCode);
   }
}
