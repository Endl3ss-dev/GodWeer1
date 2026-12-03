package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class NoWebControllerModule extends Module {
   private static final String MODULE_NAME = new String("NoWebController");
   private static final String MODULE_DESCRIPTION = new String("Позволяет взаимодействовать с объектами сквозь паутину");

   public NoWebControllerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
   }
}
