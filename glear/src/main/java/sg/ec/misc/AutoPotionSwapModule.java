package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class AutoPotionSwapModule extends Module {
   private int 诶 = 0;
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private static final String MODULE_NAME = new String("AutoPotionSwap");

   public void onPlayerTick(PlayerTickEvent event) {
   }

   public AutoPotionSwapModule() {
      super(MODULE_NAME, "", ModuleCategory.MISC);
   }

   private void ф(int var1) {
      this.诶 = var1;
   }
}
