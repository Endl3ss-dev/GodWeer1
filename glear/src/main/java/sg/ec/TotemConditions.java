package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.CopyOnWriteArrayList;

public class TotemConditions extends CopyOnWriteArrayList<TotemCondition> {
   public TotemConditions(AutoTotemModule module) {
      this.add(new TotemHealthCondition());
      this.add(new TotemFallCondition());
      this.add(new TotemCrystalCondition());
      this.add(new TotemTntCondition());
      this.add(new TotemMissingArmorCondition());
      this.add(new TotemAnchorCondition());
      this.add(new TotemSpearCondition());

      for (TotemCondition condition : this) {
         condition.setModule(module);
      }
   }

   public boolean shouldEquipTotem() {
      for (TotemCondition condition : this) {
         if (condition.shouldEquipTotem()) {
            return true;
         }
      }

      return false;
   }
}
