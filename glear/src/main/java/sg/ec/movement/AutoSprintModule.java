package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.effect.MobEffects;

public class AutoSprintModule extends Module {
   private final BooleanSetting keepSprintingSetting;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<AttackSprintReductionEvent> attackSprintReductionEventListener;
   private static final String MODULE_NAME = new String("AutoSprint");
   private static final String MODULE_DESCRIPTION = new String("Автоматически включает режим бега");
   private static final String Е6Э = new String("Сохранять спринт");
   private static final float Е6Й = 1.5F;
   private static final float Е6Ф = 0.92F;
   private static final String Е6Ю = new String("Grim");

   public AutoSprintModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.keepSprintingSetting = new BooleanSetting(Е6Э, false);
      this.playerTickEventListener = this::я4;
      this.attackSprintReductionEventListener = this::д;
      this.addSettings(new Setting[]{this.keepSprintingSetting});
   }

   public void я4(PlayerTickEvent var1) {
      if (this.ГН()) {
         MC.options.keySprint.setDown(true);
      } else {
         MC.options.keySprint.setDown(false);
         MC.player.setSprinting(false);
      }
   }

   private boolean ГН() {
      AttackAuraModule var1 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
      LivingEntitySnapshot.MotionState var2 = LivingEntitySnapshot.method_426__gj3bpRtHCNGJ1zmJ_wHzDkMSbXVGlwDVr_zg3q5m(MC.player, 1);
      boolean var3 = var1.isEnabled() && var1.method_420__LivingEntity_2zo57r() != null
         || DimasikClient.getInstance().getManagers().getModules().getTriggerBot().ФД();
      boolean var4 = var2 != null && var3 && var2.method_41d__double() > 0.0 && !var2.I5() && var2.с(1.5F) > 0.92F && !MC.player.isUnderWater();
      GuiMoveModule var5 = DimasikClient.getInstance().getManagers().getModules().getGuiMove();
      boolean var6 = var5.method_34_447()
         || var5.isEnabled()
            && var5.method_41d__ModeSetting_auoqtu().is(Е6Ю)
            && MC.gui.screen() != null
            && !(MC.gui.screen() instanceof ModuleBrowserScreen)
            && !(MC.gui.screen() instanceof DropdownGuiScreen);
      boolean var7 = !MC.player.isPassenger() || MC.player.getVehicle().canSprint() && MC.player.getVehicle().isLocalInstanceAuthoritative();
      boolean var8 = !MC.player.hasEffect(MobEffects.BLINDNESS)
         && var7
         && !MC.player.isFallFlying()
         && (!MC.player.isMovingSlowly() || MC.player.isUnderWater())
         && (!MC.player.isInWater() || MC.player.isUnderWater())
         && !MC.player.horizontalCollision
         && !MC.player.minorHorizontalCollision;
      return !var6 && var8 && !var4;
   }

   private void д(AttackSprintReductionEvent var1) {
      if (this.keepSprintingSetting.getValue() && MC.player.isInWater()) {
         var1.setCancelled(true);
      }
   }

   private void Аэ() {
      LivingEntitySnapshot.MotionState var1 = LivingEntitySnapshot.method_426__gj3bpRtHCNGJ1zmJ_wHzDkMSbXVGlwDVr_zg3q5m(MC.player, 1);
      boolean var2 = var1 != null && DimasikClient.getInstance().getManagers().getModules().getAttackAura().isEnabled() && var1.method_41d__double() > 0.0;
      if (var2) {
         MC.options.keyUp.setDown(false);
         MC.options.keySprint.setDown(false);
      }
   }
}
