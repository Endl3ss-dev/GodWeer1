package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

public class ElytraPlusModule extends Module {
   private boolean П5;
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::Ад;
   private static final String MODULE_NAME = new String("ElytraPlus");
   private static final String MODULE_DESCRIPTION = new String("Управляет полётом на элитрах");
   private static final String хьС = new String("ElytraPlus работает только с протоколом 1.17.1 через ViaFabric");
   private static final String хьд = new String("ElytraPlus работает только при включении на земле");
   private static final float хьИ = -30.0F;
   private static final float хь9 = 30.0F;
   private static final double хьк = 0.08;
   private static final double хь3 = 0.29;
   private static final double хь衣 = 0.301;

   @Override
   public void onEnable() {
      this.П5 = false;
      if (MC.player != null) {
         ChatMessages.show(хьС);
         if (!MC.player.onGround()) {
            ChatMessages.show(хьд);
            this.П5 = true;
         }
      }
   }

   public ElytraPlusModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
   }

   private void Ад(PlayerTickEvent var1) {
      if (this.П5) {
         this.П5 = false;
         this.disable();
      } else if (MC.player != null && MC.level != null && MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
         MC.player.setXRot(Mth.clamp(MC.player.getXRot(), -30.0F, 30.0F));
         if (MC.player.onGround()) {
            MC.player.jumpFromGround();
         } else {
            if (!MC.player.isFallFlying()) {
               MC.player.startFallFlying();
               MC.player.connection.send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
            }

            if (MC.player.isFallFlying()) {
               double var2 = 0.08;
               double var4 = Math.toRadians((double)MC.player.getYRot());
               double var6 = -Math.sin(var4) * var2;
               double var8 = Math.cos(var4) * var2;
               double var10 = MC.player.tickCount % 2 == 0 ? 0.29 : 0.301;
               MC.player.setDeltaMovement(var6, var10, var8);
            }
         }
      }
   }
}
