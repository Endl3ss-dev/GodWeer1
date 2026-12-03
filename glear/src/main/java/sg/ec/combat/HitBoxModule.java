package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

public final class HitBoxModule extends Module {
   private final SliderSetting sizeXSetting;
   private final SliderSetting sizeYSetting;
   private final BooleanSetting visibleSetting;
   private static final String MODULE_NAME = new String("HitBox");
   private static final String MODULE_DESCRIPTION = new String("Расширяет хитбоксы игроков по X и Y");
   private static final String SIZE_X_LABEL = new String("Размер X");
   private static final float DEFAULT_SIZE_X = 0.25F;
   private static final float SIZE_X_STEP = 0.05F;
   private static final String SIZE_Y_LABEL = new String("Размер Y");
   private static final float SIZE_Y_STEP = 0.05F;
   private static final String VISIBLE_LABEL = new String("Видимые");

   private boolean isEligiblePlayer(Entity entity) {
      return entity instanceof Player && entity != MC.player && entity.isAlive() && !entity.isSpectator();
   }

   private AABB expandBounds(Entity entity, AABB bounds) {
      if (this.isEnabled() && bounds != null && this.isEligiblePlayer(entity)) {
         double horizontalExpansion = Math.max(0.0, (double)this.sizeXSetting.getValue().floatValue());
         double verticalExpansion = Math.max(0.0, (double)this.sizeYSetting.getValue().floatValue());
         return horizontalExpansion == 0.0 && verticalExpansion == 0.0
            ? bounds
            : new AABB(
               bounds.minX - horizontalExpansion,
               bounds.minY - verticalExpansion,
               bounds.minZ - horizontalExpansion,
               bounds.maxX + horizontalExpansion,
               bounds.maxY + verticalExpansion,
               bounds.maxZ + horizontalExpansion
            );
      } else {
         return bounds;
      }
   }

   public AABB getVisibleBounds(Entity entity, AABB bounds) {
      return !this.visibleSetting.getValue() ? bounds : this.expandBounds(entity, bounds);
   }

   public HitBoxModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.sizeXSetting = new SliderSetting(SIZE_X_LABEL, 0.25F, 0.0F, 2.0F).withStep(0.05F);
      this.sizeYSetting = new SliderSetting(SIZE_Y_LABEL, 0.0F, 0.0F, 2.0F).withStep(0.05F);
      this.visibleSetting = new BooleanSetting(VISIBLE_LABEL, false);
      this.addSettings(new Setting[]{this.sizeXSetting, this.sizeYSetting, this.visibleSetting});
   }

   public AABB getInteractionBounds(Entity entity, AABB bounds) {
      return this.visibleSetting.getValue() ? bounds : this.expandBounds(entity, bounds);
   }
}
