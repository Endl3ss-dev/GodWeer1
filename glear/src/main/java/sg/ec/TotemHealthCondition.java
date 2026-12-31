package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.effect.MobEffects;

public class TotemHealthCondition extends TotemCondition {
   private static final String ABSORPTION_OPTION = new String("Золотые сердца");

   @Override
   public boolean shouldEquipTotem() {
      float threshold = MC.player.isFallFlying() ? this.module.getElytraHealthSetting().getValue() : this.module.getHealthSetting().getValue();
      return this.getEffectiveHealth() <= threshold;
   }

   private float getEffectiveHealth() {
      float health = MC.player.getHealth();
      if (this.module.getChecksSetting().isSelected(ABSORPTION_OPTION) && MC.player.hasEffect(MobEffects.ABSORPTION)) {
         health += MC.player.getAbsorptionAmount();
      }

      return health;
   }
}
