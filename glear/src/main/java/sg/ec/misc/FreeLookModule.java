package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class FreeLookModule extends Module {
   private static final String MODULE_NAME = new String("FreeLook");
   private static final String MODULE_DESCRIPTION = new String("Позволяет осмотреться от третьего лица без отображения другим игрокам");

   public FreeLookModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }

   @Override
   public void onDisable() {
      DimasikClient.getInstance().getManagers().getRotationRequests().setUnprioritizedStrategy(null);
   }

   @Override
   public void onEnable() {
      DimasikClient.getInstance().getManagers().getRotationRequests().setUnprioritizedStrategy(new RotationStrategy(null));
   }
}
