package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class ItemPhysicsModule extends Module {
   private static final String MODULE_NAME = new String("ItemPhysics");
   private static final String MODULE_DESCRIPTION = new String("Реалистичная физика предметов на земле");

   public static boolean isActive() {
      ItemPhysicsModule module = DimasikClient.getInstance().getManagers().getModules().getItemPhysics();
      return module != null && module.isEnabled();
   }

   public ItemPhysicsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
   }
}
