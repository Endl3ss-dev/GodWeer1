package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;

public class WaterSpeedModule extends Module {
   private final ModeSetting modeSetting;
   private final SliderSetting speedSetting;
   private final EventListener<PlayerTickEvent> tickListener;
   private final EventListener<PlayerMoveEvent> moveListener;
   private static final String MODULE_NAME = new String("WaterSpeed");
   private static final String MODULE_DESCRIPTION = new String("Ускорение в воде");
   private static final String MODE_LABEL = new String("Режим");
   private static final String HVH_OPTION = new String("HVH");
   private static final String SPEED_LABEL = new String("Скорость");
   private static final float DEFAULT_SPEED = 0.5F;
   private static final float MIN_SPEED = 0.1F;
   private static final float SPEED_STEP = 0.05F;
   private static final String TICK_HVH_MODE = new String("HVH");
   private static final String MOVE_HVH_MODE = new String("HVH");
   private static final String SPEED_VISIBLE_MODE = new String("HVH");

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player != null
         && MC.level != null
         && this.modeSetting.is(TICK_HVH_MODE)
         && MC.player.isInWater()
         && (MC.player.isSprinting() || MC.player.isSwimming())
         && FlightMovementHelper.method_37_42d()) {
         FlightMovementHelper.Э((double)this.speedSetting.getValue().floatValue());
      }
   }

   private void onPlayerMove(PlayerMoveEvent event) {
      if (MC.player != null && MC.level != null && this.modeSetting.is(MOVE_HVH_MODE) && MC.player.isInWater()) {
         Vec3 playerVelocity = MC.player.getDeltaMovement();
         Vec3 eventMovement = event.getMovement();
         event.setMovement(new Vec3(playerVelocity.x, eventMovement.y, playerVelocity.z));
      }
   }

   public WaterSpeedModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(MODE_LABEL, new SettingOption(HVH_OPTION));
      this.speedSetting = new SliderSetting(SPEED_LABEL, 0.5F, 0.1F, 2.0F).withStep(0.05F).visibleWhen(() -> this.modeSetting.is(SPEED_VISIBLE_MODE));
      this.tickListener = this::onPlayerTick;
      this.moveListener = this::onPlayerMove;
      this.addSettings(new Setting[]{this.modeSetting, this.speedSetting});
   }
}
