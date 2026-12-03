package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.player.Player;

public final class AutoTrapQueries {
   public static boolean hasPlacementWork() {
      ModuleRegistry modules = DimasikClient.getInstance().getManagers().getModules();
      AutoTrapModule autoTrap = modules.getAutoTrap();
      return autoTrap != null && autoTrap.hasPlacementWork();
   }

   public static Player getTarget() {
      ModuleRegistry modules = DimasikClient.getInstance().getManagers().getModules();
      AutoTrapModule autoTrap = modules.getAutoTrap();
      return autoTrap == null ? null : autoTrap.getTarget();
   }

   private AutoTrapQueries() {
   }
}
