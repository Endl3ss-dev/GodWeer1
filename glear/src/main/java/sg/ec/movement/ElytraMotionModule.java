package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public class ElytraMotionModule extends Module {
   private final SliderSetting distanceSetting;
   private final BooleanSetting restoreSpeedSetting;
   private Vec3 savedVelocity;
   private final EventListener<GlidingVelocityEvent> glidingVelocityListener;
   private static final String MODULE_NAME = new String("ElytraMotion");
   private static final String MODULE_DESCRIPTION = new String("Останавливает полёт рядом с целью");
   private static final String DISTANCE_LABEL = new String("Дистанция");
   private static final float DEFAULT_DISTANCE = 3.0F;
   private static final float MAX_DISTANCE = 5.0F;
   private static final float DISTANCE_STEP = 0.1F;
   private static final String RESTORE_SPEED_LABEL = new String("Возвращать скорость");
   private static final double TARGET_VERTICAL_PREDICTION_TICKS = 2.0;

   @Override
   public void onDisable() {
      this.savedVelocity = null;
   }

   private void onGlidingVelocity(GlidingVelocityEvent event) {
      LivingEntity target = DimasikClient.getInstance().getManagers().getModules().getAttackAura().method_420__LivingEntity_2zo57r();
      ElytraTargetModule elytraTarget = DimasikClient.getInstance().getManagers().getModules().getElytraTarget();
      if (target != null
         && MC.player.isFallFlying()
         && MC.player.getEyePosition().distanceTo(target.getBoundingBox().getCenter().add(0.0, (target.getY() - target.yo) * 2.0, 0.0))
            < (double)this.distanceSetting.getValue().floatValue()
         && !elytraTarget.method_416__boolean(target)) {
         if (this.restoreSpeedSetting.getValue() && this.savedVelocity == null) {
            this.savedVelocity = event.getVelocity();
         }

         event.setVelocity(Vec3.ZERO);
      } else if (this.restoreSpeedSetting.getValue() && this.savedVelocity != null) {
         event.setVelocity(this.savedVelocity);
         this.savedVelocity = null;
      }
   }

   public ElytraMotionModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.distanceSetting = new SliderSetting(DISTANCE_LABEL, 3.0F, 1.0F, 5.0F).withStep(0.1F);
      this.restoreSpeedSetting = new BooleanSetting(RESTORE_SPEED_LABEL, true);
      this.savedVelocity = null;
      this.glidingVelocityListener = this::onGlidingVelocity;
      this.addSettings(new Setting[]{this.distanceSetting, this.restoreSpeedSetting});
   }
}
