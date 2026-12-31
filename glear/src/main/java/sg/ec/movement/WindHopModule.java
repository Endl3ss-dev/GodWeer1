package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;

public class WindHopModule extends Module {
   private static final int Ш弟 = 4;
   private final BooleanSetting autoSwapSetting;
   private final BooleanSetting swingHandSetting;
   private final BooleanSetting autoJumpSetting;
   private final RateLimitedRotationStrategy rateLimitedRotationStrategy;
   private final ActionScheduler actionScheduler;
   private WindHopModule.HopPhase З;
   private int ШО;
   private int ШВ;
   private int ШЬ;
   private int ШУ;
   private int Шб;
   private boolean 必Г;
   private boolean 必т;
   private boolean 必А;
   private boolean 必г;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<PlayerSyncEvent> playerSyncEventListener;
   private static final String MODULE_NAME = new String("WindHop");
   private static final String MODULE_DESCRIPTION = new String("Прыгает и использует заряд ветра под игрока");
   private static final String Е1я = new String("Авто Свап");
   private static final String Е15 = new String("Взмах рукой");
   private static final String Е1э = new String("Авто прыжок");
   private static final float Е12 = 90.0F;
   private static final float Е16 = 4.0F;
   private static final float Е18 = 90.0F;
   private static final float Е1ю = 4.0F;
   private static final float Е1м = 90.0F;
   private static final float Е1ь = 90.0F;
   private static final float Е1и = 4.0F;
   private static final String Е1е = new String("Легитный");

   public boolean l2() {
      return this.З != WindHopModule.HopPhase.IDLE
         || MC.player != null && DimasikClient.getInstance().getServices().getPlayerStateHistory().getTicks() - this.Шб <= 2 && this.isEnabled();
   }

   private void Ьш() {
      if (this.必А) {
         MC.options.keyJump.setDown(false);
         this.必А = false;
      }
   }

   public void Е(MovementInputEvent var1) {
      if (this.lч() && this.必Г && (this.З == WindHopModule.HopPhase.EQUIP || this.З == WindHopModule.HopPhase.RETURN_ITEM)) {
         var1.setForwardPressed(false);
         var1.setBackwardPressed(false);
         var1.setLeftPressed(false);
         var1.setRightPressed(false);
         var1.setJumping(false);
         var1.setSneaking(false);
         var1.setSprinting(false);
         var1.setForwardImpulse(0.0F);
         var1.setLeftImpulse(0.0F);
      }
   }

   private void Ь7() {
      if (!MC.player.onGround()) {
         this.З = WindHopModule.HopPhase.RESTORE;
      } else {
         MC.options.keyJump.setDown(true);
         this.必А = true;
         this.ШУ = 0;
         this.З = WindHopModule.HopPhase.RESTORE;
      }
   }

   @Override
   public void onDisable() {
      if (!this.必т && MC.player != null && MC.gameMode != null) {
         if (this.ШО >= 0) {
            this.method_35_38(this.ШО);
         }

         if (this.必Г && this.ШВ >= 0 && this.ШЬ >= 0) {
            this.actionScheduler.Е(this.ШЬ, this.ШВ);
            this.actionScheduler.е1();
         }
      }

      this.Ьш();
      this.Ьl();
      this.ЬЯ();
      super.onDisable();
   }

   private boolean lц() {
      return MC.player != null && MC.level != null && MC.gameMode != null && MC.getConnection() != null;
   }

   public WindHopModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.autoSwapSetting = new BooleanSetting(Е1я, true);
      this.swingHandSetting = new BooleanSetting(Е15, true);
      this.autoJumpSetting = new BooleanSetting(Е1э, true);
      this.rateLimitedRotationStrategy = new RateLimitedRotationStrategy();
      this.actionScheduler = new ActionScheduler();
      this.З = WindHopModule.HopPhase.IDLE;
      this.ШО = -1;
      this.ШВ = -1;
      this.ШЬ = -1;
      this.Шб = -1000;
      this.playerTickEventListener = this::method_35_42d;
      this.movementInputEventListener = this::Е;
      this.playerSyncEventListener = new EventListener<PlayerSyncEvent>() {
         {
            Objects.requireNonNull(WindHopModule.this);
         }

         public void onEvent(PlayerSyncEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(PlayerSyncEvent event) {
            WindHopModule.this.и(event);
         }

         @Override
         public int getPriority() {
            return -1000;
         }
      };
      this.addSettings(new Setting[]{this.autoSwapSetting, this.swingHandSetting, this.autoJumpSetting});
   }

   private void Ьй() {
      this.method_35_38(this.ШЬ);
      this.З = WindHopModule.HopPhase.USE;
   }

   private void УШ() {
      if (MC.player.onGround() && MC.gui.screen() == null && MC.player.containerMenu == MC.player.inventoryMenu) {
         this.ШО = MC.player.getInventory().getSelectedSlot();
         boolean var1 = MC.player.getMainHandItem().is(Items.WIND_CHARGE);
         this.ШВ = var1 ? this.ШО + 36 : TrackedInventoryActions.findItemMenuSlot(Items.WIND_CHARGE);
         if (this.ШВ >= 0 && (this.autoSwapSetting.getValue() || var1)) {
            this.必Г = !var1 && !TrackedInventoryActions.isHotbarMenuSlot(this.ШВ);
            this.ШЬ = this.必Г ? this.actionScheduler.Яе() : TrackedInventoryActions.toInventorySlot(this.ШВ);
            this.必т = false;
            this.rateLimitedRotationStrategy.setAngles(MC.player.getYRot(), 90.0F);
            if (DimasikClient.getInstance().getManagers().getRotationRequests().request(this.rateLimitedRotationStrategy, 20, 10)) {
               this.必г = true;
               this.З = WindHopModule.HopPhase.ROTATING;
            }
         }
      }
   }

   private void Уф() {
      RotationRequestManager var1 = DimasikClient.getInstance().getManagers().getRotationRequests();
      if (var1.getActiveStrategy() != this.rateLimitedRotationStrategy) {
         this.disable();
      } else if (!(Math.abs(90.0F - MC.player.getXRot()) > 4.0F)) {
         if (MC.player.getMainHandItem().is(Items.WIND_CHARGE)) {
            this.З = WindHopModule.HopPhase.USE;
         } else if (!this.必Г) {
            this.method_35_38(this.ШЬ);
            this.З = WindHopModule.HopPhase.USE;
         } else {
            this.З = WindHopModule.HopPhase.EQUIP;
         }
      }
   }

   private void method_35_42d(PlayerTickEvent var1) {
      if (this.lц()) {
         switch (this.З) {
            case IDLE:
               this.УШ();
               break;
            case ROTATING:
               this.Уф();
               break;
            case EQUIP:
               this.Ь5();
               break;
            case SELECT:
               this.Ьй();
               break;
            case USE:
               if (Math.abs(90.0F - MC.player.getXRot()) > 4.0F) {
                  this.З = WindHopModule.HopPhase.ROTATING;
               }
               break;
            case JUMP:
               this.Ь7();
               break;
            case RESTORE:
               this.Ь6();
               break;
            case RETURN_ITEM:
               this.Ь9();
         }
      }
   }

   private void Ьь() {
      this.必т = true;
      this.disable();
   }

   private void Ь9() {
      if (!this.lч() || !FlightMovementHelper.method_37_42d()) {
         this.actionScheduler.Е(this.ШЬ, this.ШВ);
         this.actionScheduler.е1();
         this.Ьь();
      }
   }

   private void Ь6() {
      if (this.必А) {
         this.ШУ++;
         if (MC.player.onGround() && this.ШУ <= 4) {
            return;
         }

         this.Ьш();
      }

      if (this.ШО >= 0 && this.ШО != MC.player.getInventory().getSelectedSlot()) {
         this.method_35_38(this.ШО);
      }

      this.З = this.必Г ? WindHopModule.HopPhase.RETURN_ITEM : WindHopModule.HopPhase.IDLE;
      if (!this.必Г) {
         this.Ьь();
      }
   }

   private void method_35_38(int var1) {
      if (var1 >= 0 && var1 <= 8 && MC.player != null && MC.player.getInventory().getSelectedSlot() != var1) {
         MC.player.getInventory().setSelectedSlot(var1);
      }
   }

   private void и(PlayerSyncEvent var1) {
      if (this.З == WindHopModule.HopPhase.USE && this.lц() && !(Math.abs(var1.getPitch() - 90.0F) > 4.0F) && MC.player.getMainHandItem().is(Items.WIND_CHARGE)
         )
       {
         MC.player.setYRot(var1.getYaw());
         MC.player.setXRot(var1.getPitch());
         MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         if (this.swingHandSetting.getValue()) {
            MC.player.swing(InteractionHand.MAIN_HAND);
         }

         this.Шб = DimasikClient.getInstance().getServices().getPlayerStateHistory().getTicks();
         this.Ьl();
         this.З = this.autoJumpSetting.getValue() ? WindHopModule.HopPhase.JUMP : WindHopModule.HopPhase.RESTORE;
      }
   }

   private void ЬЯ() {
      this.З = WindHopModule.HopPhase.IDLE;
      this.ШО = -1;
      this.ШВ = -1;
      this.ШЬ = -1;
      this.ШУ = 0;
      this.必Г = false;
      this.必т = false;
      this.必А = false;
      this.必г = false;
      this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().clear();
   }

   private void Ьl() {
      if (this.必г) {
         DimasikClient.getInstance().getManagers().getRotationRequests().complete(this.rateLimitedRotationStrategy);
         this.必г = false;
      }
   }

   private void Ь5() {
      if (!this.lч() || !FlightMovementHelper.method_37_42d()) {
         this.actionScheduler.Е(this.ШЬ, this.ШВ);
         this.actionScheduler.е1();
         this.З = WindHopModule.HopPhase.SELECT;
      }
   }

   private boolean lч() {
      return DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(Е1е);
   }

   private static enum HopPhase {
      IDLE,
      ROTATING,
      EQUIP,
      SELECT,
      USE,
      JUMP,
      RESTORE,
      RETURN_ITEM;
   }
}
