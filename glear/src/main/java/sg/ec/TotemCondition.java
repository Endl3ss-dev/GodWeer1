package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public abstract class TotemCondition implements MinecraftAccess {
   protected AutoTotemModule module;

   public void setModule(AutoTotemModule module) {
      this.module = module;
   }

   public abstract boolean shouldEquipTotem();
}
