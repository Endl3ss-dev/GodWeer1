package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class TotemFallCondition extends TotemCondition {
   private static final float VELOCITY_THRESHOLD_DIVISOR = 5.0F;
   private static final String FALL_OPTION = new String("Падение");

   @Override
   public boolean shouldEquipTotem() {
      boolean falling = MC.player.fallDistance >= (double)this.module.getFallDistanceSetting().getValue().floatValue()
         || MC.player.getDeltaMovement().y <= (double)(-(this.module.getFallDistanceSetting().getValue() / 5.0F));
      return this.module.getChecksSetting().isSelected(FALL_OPTION) && falling;
   }
}
