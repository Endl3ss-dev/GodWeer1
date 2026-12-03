package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class ScoreboardHPModule extends Module {
   private final BooleanSetting fixMaxHealth;
   private static final String MODULE_NAME = new String("Scoreboard HP");
   private static final String MODULE_DESCRIPTION = new String("Получает здоровье из скорборда");
   private static final String FIX_MAX_HEALTH_LABEL = new String("Фиксить максимальное здоровье");

   public BooleanSetting getFixMaxHealth() {
      return this.fixMaxHealth;
   }

   public ScoreboardHPModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.fixMaxHealth = new BooleanSetting(FIX_MAX_HEALTH_LABEL, true);
      this.addSettings(new Setting[]{this.fixMaxHealth});
   }
}
