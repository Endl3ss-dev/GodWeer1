package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;

public class TotemCrystalCondition extends TotemCondition {
   private final PlayerTickTimer lastSeenTimer = new PlayerTickTimer();
   private boolean seenCrystal = false;
   private static final String CRYSTAL_OPTION = new String("Кристаллы");
   private static final String ABSORPTION_OPTION = new String("Золотые сердца");

   private float getEffectiveHealth() {
      float health = MC.player.getHealth();
      if (this.module.getChecksSetting().isSelected(ABSORPTION_OPTION) && MC.player.hasEffect(MobEffects.ABSORPTION)) {
         health += MC.player.getAbsorptionAmount();
      }

      return health;
   }

   @Override
   public boolean shouldEquipTotem() {
      if (!this.module.getChecksSetting().isSelected(CRYSTAL_OPTION)) {
         return false;
      } else {
         if (this.shouldCheckCrystals()) {
            for (Entity entity : MC.level.entitiesForRendering()) {
               if (entity instanceof EndCrystal crystal && crystal.distanceTo(MC.player) <= this.module.getCrystalDistanceSetting().getValue()) {
                  this.lastSeenTimer.reset();
                  this.seenCrystal = true;
                  return true;
               }
            }
         }

         return this.seenCrystal && !this.lastSeenTimer.hasElapsed(this.module.getCrystalSwapDelaySetting().getValue().intValue());
      }
   }

   private boolean shouldCheckCrystals() {
      return this.module.getCustomOrbHealthSetting().getValue() && this.getEffectiveHealth() <= this.module.getOrbHealthSetting().getValue()
         || !this.module.getPreserveOrbSetting().getValue()
         || !MC.player.getOffhandItem().getItem().equals(Items.PLAYER_HEAD);
   }
}
