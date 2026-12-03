package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BooleanSupplier;

public class SettingLabel extends Setting<String> {
   public SettingLabel(String name) {
      super(name, "");
   }

   public SettingLabel(String name, BooleanSupplier visibility) {
      this(name);
      this.visibleWhen(visibility);
   }

   public SettingLabel visibleWhen(BooleanSupplier visibility) {
      this.setVisibility(visibility);
      return this;
   }
}
