package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.KeyMapping;

public class TapeMouseModule extends Module {
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private static final String MODULE_NAME = new String("TapeMouse");
   private static final String MODULE_DESCRIPTION = new String("Автоматический клик левой кнопкой мыши");
   private static final float ATTACK_STRENGTH_PARTIAL_TICK = 0.5F;
   private static final float MIN_ATTACK_STRENGTH = 0.9F;

   public void onPlayerTick(PlayerTickEvent event) {
      if (MC.player != null && MC.gameMode != null && MC.player.getAttackStrengthScale(0.5F) > 0.9F && !MC.player.isUsingItem()) {
         KeyMapping.click(MC.options.keyAttack.getDefaultKey());
      }
   }

   public TapeMouseModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }
}
