package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class NoFriendDamageModule extends Module {
   private static final String MODULE_NAME = new String("NoFriendDamage");
   private static final String MODULE_DESCRIPTION = new String("Отменяет урон по друзьям");

   public NoFriendDamageModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
   }
}
