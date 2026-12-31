package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BooleanSupplier;

public class ActionSetting extends Setting<Boolean> {
   private Runnable action;
   private boolean Ео = true;

   public ActionSetting(String name) {
      super(name, false);
   }

   public boolean method_35_446() {
      return this.Ео;
   }

   public ActionSetting method_418__ActionSetting_1k40qf3() {
      this.Ео = false;
      return this;
   }

   public Runnable getAction() {
      return this.action;
   }

   public ActionSetting onAction(Runnable action) {
      this.action = action;
      return this;
   }

   public ActionSetting visibleWhen(BooleanSupplier visibility) {
      this.setVisibility(visibility);
      return this;
   }
}
