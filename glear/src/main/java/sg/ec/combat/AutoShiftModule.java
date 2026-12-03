package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.LivingEntity;

public class AutoShiftModule extends Module {
   private final SliderSetting delaySetting;
   private final ElapsedTimer sneakTimer;
   private boolean sneaking;
   private final EventListener<AttackEntityEvent> attackListener;
   private final EventListener<PlayerTickEvent> tickListener;
   private static final String MODULE_NAME = new String("AutoShift");
   private static final String MODULE_DESCRIPTION = new String("Автоматически приседает при ударе");
   private static final String DELAY_LABEL = new String("Задержка");
   private static final float DEFAULT_DELAY = 100.0F;
   private static final float MAX_DELAY = 500.0F;
   private static final float DELAY_STEP = 10.0F;

   private void onPlayerTick(PlayerTickEvent event) {
      if (this.sneaking) {
         if (this.sneakTimer.hasElapsedStrict(this.delaySetting.getValue().longValue())) {
            this.releaseSneak();
         } else {
            MC.options.keyShift.setDown(true);
         }
      }
   }

   private void releaseSneak() {
      if (this.sneaking) {
         if (MC.options != null) {
            MC.options.keyShift.setDown(false);
         }

         this.sneaking = false;
      }
   }

   private void onAttackEntity(AttackEntityEvent event) {
      if (MC.player != null
         && MC.level != null
         && event.getStage() == AttackEntityEvent.Stage.POST
         && event.getPlayer() == MC.player
         && event.getTarget() instanceof LivingEntity target
         && target.isAlive()) {
         MC.options.keyShift.setDown(true);
         this.sneaking = true;
         this.sneakTimer.reset();
      }
   }

   public AutoShiftModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.delaySetting = new SliderSetting(DELAY_LABEL, 100.0F, 0.0F, 500.0F).withStep(10.0F);
      this.sneakTimer = new ElapsedTimer();
      this.attackListener = this::onAttackEntity;
      this.tickListener = this::onPlayerTick;
      this.addSettings(new Setting[]{this.delaySetting});
   }

   @Override
   public void onDisable() {
      this.releaseSneak();
   }
}
