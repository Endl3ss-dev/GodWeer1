package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class IRCModule extends Module {
   private static final String MODULE_NAME = new String("IRC");
   private static final String MODULE_DESCRIPTION = new String("Глобальный чат пользователей клиента");

   public IRCModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.setEnabledState(true);
   }
}
