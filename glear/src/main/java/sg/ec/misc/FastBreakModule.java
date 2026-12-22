package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.mx.MultiPlayerGameModeAccessor;

public class FastBreakModule extends Module {
   private final SliderSetting breakingThreshold;
   private final EventListener<BlockDamageEvent> blockDamageListener;
   private static final String MODULE_NAME = new String("FastBreak");
   private static final String MODULE_DESCRIPTION = new String("Позволяет быстро ломать блоки");
   private static final String SPEED_LABEL = new String("Скорость");
   private static final float DEFAULT_THRESHOLD = 0.8F;
   private static final float MIN_THRESHOLD = 0.1F;
   private static final float THRESHOLD_STEP = 0.1F;

   public void onBlockDamage(BlockDamageEvent event) {
      this.accelerateBreaking();
   }

   public void accelerateBreaking() {
      if (MC.gameMode != null) {
         MultiPlayerGameModeAccessor gameMode = (MultiPlayerGameModeAccessor)MC.gameMode;
         gameMode.setBlockBreakingCooldown(0);
         if (gameMode.getCurrentBreakingProgress() > this.breakingThreshold.getValue()) {
            gameMode.setCurrentBreakingProgress(1.0F);
         }
      }
   }

   public FastBreakModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.breakingThreshold = new SliderSetting(SPEED_LABEL, 0.8F, 0.1F, 1.0F).withStep(0.1F);
      this.blockDamageListener = this::onBlockDamage;
      this.addSettings(new Setting[]{this.breakingThreshold});
   }
}
