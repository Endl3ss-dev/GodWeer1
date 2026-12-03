package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import net.minecraft.world.phys.Vec3;

public class FlightModule extends Module {
   private final ModeSetting modeSetting;
   private final SliderSetting horizontalSetting;
   private final SliderSetting verticalSetting;
   private final SliderSetting horizontalSpeedSetting;
   private final SliderSetting verticalSpeedSetting;
   private final CustomElytraFlightController field_417__Bkxny7ZP0PfLiWbD_17gk5a7;
   private final InventoryBlockPlacementController field_417__I1CDNRlBoZBz8J4y_t10qcz;
   private String н;
   private Object Щ;
   private Object field_430__Object_yenjub;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<PlayerMoveEvent> playerMoveEventListener;
   private final EventListener<LocalPlayerMoveRelativeEvent> localPlayerMoveRelativeEventListener;
   private final EventListener<LivingEntityTravelEvent> livingEntityTravelEventListener;
   private final EventListener<PlayerSyncEvent.Post> postListener;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<StartItemUseEvent> startItemUseEventListener;
   private final EventListener<PlayerAttackEvent> playerAttackEventListener;
   private final EventListener<BlockDamageEvent> blockDamageEventListener;
   private static final String MODULE_NAME = new String("Flight");
   private static final String MODULE_DESCRIPTION = new String("Полёт и ускорение полёта");
   private static final String Зжч = new String("Mode");
   private static final String Зжп = new String("Vanilla");
   private static final String ЗжЫ = new String("SvinWorld");
   private static final String Зж诶 = new String("FunTime/Grim");
   private static final String ЗжБ = new String("DragonFly");
   private static final String Зж西 = new String("Horizontal");
   private static final float ЗжК = 0.1F;
   private static final float Зж弟 = 5.0F;
   private static final float ЗжО = 0.1F;
   private static final String ЗжВ = new String("Vertical");
   private static final float ЗжЬ = 0.5F;
   private static final float ЗжУ = 3.0F;
   private static final float Зжб = 0.1F;
   private static final String ЗжС = new String("Speed XZ");
   private static final float Зжд = 1.012F;
   private static final float ЗжИ = 0.1F;
   private static final float Зж9 = 5.0F;
   private static final float Зжк = 0.1F;
   private static final String Зж3 = new String("Speed Y");
   private static final float Зж衣 = 0.1F;
   private static final float ЗжХ = 5.0F;
   private static final float Зж1 = 0.1F;
   private static final String Зжн = new String("SvinWorld");
   private static final String Зж_ = new String("FunTime/Grim");
   private static final String Зж0 = new String("DragonFly");
   private static final String Зжу = new String("Vanilla");
   private static final String ЗжI = new String("SvinWorld");
   private static final String Зжы = new String("FunTime/Grim");
   private static final String Зжш = new String("SvinWorld");
   private static final String Зжц = new String("FunTime/Grim");
   private static final String ЗщЕ = new String("State");
   private static final String ЗщЗ = new String("State");
   private static final String ЗщН = new String("State");
   private static final String ЗщЩ = new String("FunTime/Grim");
   private static final String Зща = new String("FunTime/Grim");
   private static final String Зщс = new String("FunTime/Grim");
   private static final String Зщх = new String("SvinWorld");
   private static final String Зщ必 = new String("SvinWorld");
   private static final String ЗщП = new String("FunTime/Grim");
   private static final String Зщф = new String("SvinWorld");
   private static final String Зщл = new String("SvinWorld");
   private static final String ЗщД = new String("SvinWorld");
   private static final String ЗщШ = new String("SvinWorld");
   private static final String ЗщР = new String("FunTime/Grim");
   private static final String Зщз = new String("SvinWorld");
   private static final String Зщр = new String("DragonFly");
   private static final String ЗщГ = new String("DragonFly");
   private static final String Зщт = new String("Vanilla");
   private static final String ЗщА = new String("Vanilla");

   private boolean О(String var1) {
      return this.isEnabled()
         && this.н.equals(var1)
         && this.modeSetting.is(var1)
         && this.Щ == MC.player
         && this.field_430__Object_yenjub == MC.level
         && MC.player != null
         && MC.level != null;
   }

   public FlightModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(Зжч, new SettingOption(Зжп), new SettingOption(ЗжЫ), new SettingOption(Зж诶), new SettingOption(ЗжБ));
      this.horizontalSetting = new SliderSetting(Зж西, 1.0F, 0.1F, 5.0F).withStep(0.1F).visibleWhen(() -> this.modeSetting.is(ЗщА));
      this.verticalSetting = new SliderSetting(ЗжВ, 0.5F, 0.0F, 3.0F).withStep(0.1F).visibleWhen(() -> this.modeSetting.is(Зщт));
      this.horizontalSpeedSetting = new SliderSetting(ЗжС, 1.012F, 0.1F, 5.0F).withStep(0.1F).visibleWhen(() -> this.modeSetting.is(ЗщГ));
      this.verticalSpeedSetting = new SliderSetting(Зж3, 1.0F, 0.1F, 5.0F).withStep(0.1F).visibleWhen(() -> this.modeSetting.is(Зщр));
      this.field_417__Bkxny7ZP0PfLiWbD_17gk5a7 = new CustomElytraFlightController(() -> this.modeSetting.is(Зщз));
      this.field_417__I1CDNRlBoZBz8J4y_t10qcz = new InventoryBlockPlacementController();
      this.н = "";
      this.playerTickEventListener = this::method_31;
      this.movementInputEventListener = var1 -> {
         if (this.method_418__boolean() && this.modeSetting.is(ЗщР)) {
            this.field_417__I1CDNRlBoZBz8J4y_t10qcz.Я(var1);
         }
      };
      this.playerMoveEventListener = var1 -> {
         if (this.method_418__boolean() && this.modeSetting.is(ЗщШ)) {
            this.field_417__Bkxny7ZP0PfLiWbD_17gk5a7.к(var1);
         }
      };
      this.localPlayerMoveRelativeEventListener = var1 -> {
         if (this.О(ЗщД)) {
            this.field_417__Bkxny7ZP0PfLiWbD_17gk5a7.Т弟();
         }
      };
      this.livingEntityTravelEventListener = var1 -> {
         if (this.О(Зщл)) {
            this.field_417__Bkxny7ZP0PfLiWbD_17gk5a7.method_35(var1);
         }
      };
      this.postListener = var1 -> {
         if (this.О(Зщф)) {
            this.field_417__Bkxny7ZP0PfLiWbD_17gk5a7.ТК();
         }
      };
      this.packetSendEventListener = var1 -> {
         if (this.О(Зщ必)) {
            this.field_417__Bkxny7ZP0PfLiWbD_17gk5a7.Ю(var1);
         } else if (this.О(ЗщП)) {
            this.field_417__I1CDNRlBoZBz8J4y_t10qcz.Е(var1);
         }
      };
      this.packetReceiveEventListener = var1 -> {
         if (this.О(Зщх)) {
            this.field_417__Bkxny7ZP0PfLiWbD_17gk5a7.Щ西(var1);
         }
      };
      this.startItemUseEventListener = var1 -> {
         if (this.О(Зщс) && this.field_417__I1CDNRlBoZBz8J4y_t10qcz.Ря()) {
            var1.setCancelled(true);
         }
      };
      this.playerAttackEventListener = var1 -> {
         if (this.О(Зща) && this.field_417__I1CDNRlBoZBz8J4y_t10qcz.Ря()) {
            var1.setCancelled(true);
         }
      };
      this.blockDamageEventListener = var1 -> {
         if (this.О(ЗщЩ) && this.field_417__I1CDNRlBoZBz8J4y_t10qcz.Ря()) {
            var1.setCancelled(true);
         }
      };
      this.addSettings(new Setting[]{this.modeSetting, this.horizontalSetting, this.verticalSetting, this.horizontalSpeedSetting, this.verticalSpeedSetting});
      this.addSettings(this.field_417__Bkxny7ZP0PfLiWbD_17gk5a7.method_437__Setting_fi8brtArray1());
   }

   @Override
   public void onEnable() {
      this.method_418__boolean();
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.уЬ();
      this.Щ = this.field_430__Object_yenjub = null;
      super.onDisable();
   }

   private void уЬ() {
      String var1 = this.н;
      this.н = "";
      if (var1.equals(Зжш)) {
         this.field_417__Bkxny7ZP0PfLiWbD_17gk5a7.Та();
      } else if (var1.equals(Зжц)) {
         this.field_417__I1CDNRlBoZBz8J4y_t10qcz.н8();
      }

      if (!var1.isEmpty()) {
         TickRateScale.setBaseScale(1.0F);
         if (MC.player != null && this.Щ == MC.player) {
            MC.player.noPhysics = false;
            MC.player.setDeltaMovement(Vec3.ZERO);
         }
      }
   }

   @Override
   public void loadSettings(JsonObject var1) {
      if (var1 != null) {
         JsonObject var2 = var1.deepCopy();
         boolean var3 = var2.has(ЗщЕ) ? var2.get(ЗщЗ).getAsBoolean() : this.isEnabled();
         var2.addProperty(ЗщН, false);
         super.loadSettings(var2);
         if (var3) {
            this.enable();
         }
      }
   }

   private void method_31(PlayerTickEvent var1) {
      if (this.method_418__boolean()) {
         if (this.modeSetting.is(Зжн)) {
            this.field_417__Bkxny7ZP0PfLiWbD_17gk5a7.Т5();
         } else if (this.modeSetting.is(Зж_)) {
            this.field_417__I1CDNRlBoZBz8J4y_t10qcz.нФ();
         } else if (this.modeSetting.is(Зж0)) {
            if (MC.player.getAbilities().flying) {
               FlightMovementHelper.method_37(
                  (double)this.horizontalSpeedSetting.getValue().floatValue(), (double)this.verticalSpeedSetting.getValue().floatValue()
               );
            }
         } else if (this.modeSetting.is(Зжу)) {
            FlightMovementHelper.Э((double)this.horizontalSetting.getValue().floatValue());
            double var2 = MC.options.keyJump.isDown() ? (double)this.verticalSetting.getValue().floatValue() : 0.0;
            if (MC.options.keyShift.isDown()) {
               var2 = (double)(-this.verticalSetting.getValue());
            }

            Vec3 var4 = MC.player.getDeltaMovement();
            MC.player.setDeltaMovement(var4.x, var2, var4.z);
         }
      }
   }

   private boolean method_418__boolean() {
      if (!this.isEnabled()) {
         return false;
      } else if (MC.player != null && MC.level != null && MC.gameMode != null) {
         String var1 = this.modeSetting.getSelectedOption().getName();
         if (!this.н.equals(var1) || this.Щ != MC.player || this.field_430__Object_yenjub != MC.level) {
            this.уЬ();
            this.Щ = MC.player;
            this.field_430__Object_yenjub = MC.level;
            this.н = var1;
            if (this.modeSetting.is(ЗжI)) {
               AirStuckModule var2 = DimasikClient.getInstance().getManagers().getModules().getAirStuck();
               if (var2.isEnabled()) {
                  var2.disable();
               }

               this.field_417__Bkxny7ZP0PfLiWbD_17gk5a7.Тз();
            } else if (this.modeSetting.is(Зжы)) {
               this.field_417__I1CDNRlBoZBz8J4y_t10qcz.нс();
            }
         }

         return true;
      } else {
         this.уЬ();
         this.Щ = this.field_430__Object_yenjub = null;
         return false;
      }
   }

   public double method_49__double() {
      return (double)Math.max(this.horizontalSpeedSetting.getValue(), this.verticalSpeedSetting.getValue());
   }
}
