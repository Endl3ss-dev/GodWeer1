package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class PearlBoostModule extends Module {
   private final SliderSetting verticalOffset;
   private final EventListener<PlayerPositionCorrectionEvent> positionCorrectionListener;
   private static final String MODULE_NAME = new String("PearlBoost");
   private static final String MODULE_DESCRIPTION = new String("Увеличивает буст эндер-жемчуга по Y");
   private static final String BOOST_LABEL = new String("Значение буста");
   private static final float DEFAULT_OFFSET = 1.2F;
   private static final float MAX_OFFSET = 3.0F;
   private static final float OFFSET_STEP = 0.1F;

   public PearlBoostModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.verticalOffset = new SliderSetting(BOOST_LABEL, 1.2F, 0.0F, 3.0F).withStep(0.1F);
      this.positionCorrectionListener = this::onPositionCorrection;
      this.addSettings(new Setting[]{this.verticalOffset});
   }

   public void onPositionCorrection(PlayerPositionCorrectionEvent event) {
      MC.player.setPosRaw(MC.player.getX(), MC.player.getY() + (double)this.verticalOffset.getValue().floatValue(), MC.player.getZ());
   }
}
