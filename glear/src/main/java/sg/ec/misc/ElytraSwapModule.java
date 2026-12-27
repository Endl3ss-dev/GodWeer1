package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

public class ElytraSwapModule extends Module {
   private final ModeSetting fireworkLaunchModeSetting;
   private final MultiToggleSetting otherOptionsSetting;
   private final KeybindSetting elytraKeybindSetting;
   private final KeybindSetting fireworkKeybindSetting;
   private final ActionScheduler actionScheduler;
   private boolean swapRequested;
   private boolean fireworkRequested;
   private boolean equipmentSwapCompleted;
   private int equipmentMenuSlot;
   private int fireworkMenuSlot;
   private String scheduledActionName;
   private final EventListener<PlayerTickEvent> playerTickListener;
   private final EventListener<InputKeyEvent> inputKeyListener;
   private static final String MODULE_NAME = new String("ElytraSwap");
   private static final String MODULE_DESCRIPTION = new String("Помощник элитр");
   private static final String FIREWORK_MODE_LABEL = new String("Мод запуска фейверка");
   private static final String IMMEDIATE_MODE_OPTION = new String("Рейджовый");
   private static final String SCHEDULED_MODE_OPTION = new String("Легитный");
   private static final String OTHER_OPTIONS_LABEL = new String("Прочие настройки");
   private static final String AUTO_TAKEOFF_OPTION = new String("Авто взлет");
   private static final String ELYTRA_KEY_LABEL = new String("Клавиша элитр");
   private static final String FIREWORK_KEY_LABEL = new String("Клавиша фейерверка");
   private static final String SCHEDULED_INVENTORY_MODE = new String("Легитный");
   private static final String SCHEDULED_FIREWORK_MODE = new String("Легитный");
   private static final String CHESTPLATE_ACTION = new String("chestplate");
   private static final String ELYTRA_ACTION = new String("elytra");
   private static final String FIREWORK_ACTION = new String("firework");
   private static final String AUTO_TAKEOFF_OPTION_ID = new String("Авто взлет");

   public void onPlayerTick(PlayerTickEvent event) {
      if (this.prepareEquipmentSwap()) {
         if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(SCHEDULED_INVENTORY_MODE)) {
            this.scheduleEquipmentSwap();
         } else {
            this.swapEquipmentImmediately();
         }
      } else if (this.prepareFireworkUse()) {
         if (this.fireworkLaunchModeSetting.is(SCHEDULED_FIREWORK_MODE)) {
            this.scheduleFireworkUse();
         } else {
            this.useFireworkImmediately();
         }
      } else if (this.shouldTakeOff()) {
         this.startTakeoff();
      }
   }

   private void swapEquipmentImmediately() {
      if (TrackedInventoryActions.isHotbarMenuSlot(this.equipmentMenuSlot)) {
         this.actionScheduler.Е(TrackedInventoryActions.toInventorySlot(this.equipmentMenuSlot), 6);
      } else {
         this.actionScheduler.Е(this.actionScheduler.Яе(), this.equipmentMenuSlot);
         this.actionScheduler.Е(this.actionScheduler.Яе(), 6);
         this.actionScheduler.Е(this.actionScheduler.Яе(), this.equipmentMenuSlot);
      }

      this.equipmentSwapCompleted = true;
      this.equipmentMenuSlot = -1;
   }

   private void startTakeoff() {
      if (MC.player.onGround()) {
         MC.player.jumpFromGround();
      } else {
         MC.player.startFallFlying();
         SilentPacketSender.sendSilently(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
      }
   }

   private void useFireworkImmediately() {
      if (MC.player.isUsingItem() && !MC.player.isBlocking()) {
         this.actionScheduler.Е(40, this.fireworkMenuSlot);
         MC.gameMode.useItem(MC.player, InteractionHand.OFF_HAND);
         this.actionScheduler.Е(40, this.fireworkMenuSlot);
      } else if (TrackedInventoryActions.isHotbarMenuSlot(this.fireworkMenuSlot)) {
         TrackedInventoryActions.sendSelectedSlot(TrackedInventoryActions.toInventorySlot(this.fireworkMenuSlot));
         MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
      } else {
         this.actionScheduler.Е(this.actionScheduler.Яе(), this.fireworkMenuSlot);
         TrackedInventoryActions.sendSelectedSlot(this.actionScheduler.Яе());
         MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
         this.actionScheduler.Е(this.actionScheduler.Яе(), this.fireworkMenuSlot);
      }
   }

   private boolean shouldTakeOff() {
      return this.otherOptionsSetting.isSelected(AUTO_TAKEOFF_OPTION_ID)
         && this.equipmentSwapCompleted
         && MC.player.getItemBySlot(EquipmentSlot.CHEST).getItem().equals(Items.ELYTRA)
         && !MC.player.isFallFlying();
   }

   private boolean prepareEquipmentSwap() {
      if (!this.swapRequested) {
         return false;
      } else {
         if (MC.player.getItemBySlot(EquipmentSlot.CHEST).getItem().equals(Items.ELYTRA)) {
            this.equipmentMenuSlot = InventoryActions.findBestChestplateSlot();
            this.scheduledActionName = CHESTPLATE_ACTION;
         } else {
            this.equipmentMenuSlot = TrackedInventoryActions.findItemMenuSlot(Items.ELYTRA);
            this.scheduledActionName = ELYTRA_ACTION;
         }

         this.swapRequested = false;
         return this.equipmentMenuSlot >= 0;
      }
   }

   public ElytraSwapModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.fireworkLaunchModeSetting = new ModeSetting(FIREWORK_MODE_LABEL, new SettingOption(IMMEDIATE_MODE_OPTION), new SettingOption(SCHEDULED_MODE_OPTION));
      this.otherOptionsSetting = new MultiToggleSetting(OTHER_OPTIONS_LABEL, new SettingOption(AUTO_TAKEOFF_OPTION));
      this.elytraKeybindSetting = new KeybindSetting(ELYTRA_KEY_LABEL, -1);
      this.fireworkKeybindSetting = new KeybindSetting(FIREWORK_KEY_LABEL, -1);
      this.actionScheduler = new ActionScheduler();
      this.equipmentMenuSlot = -1;
      this.fireworkMenuSlot = -1;
      this.scheduledActionName = null;
      this.playerTickListener = this::onPlayerTick;
      this.inputKeyListener = this::onInputKey;
      this.addSettings(new Setting[]{this.fireworkLaunchModeSetting, this.otherOptionsSetting, this.elytraKeybindSetting, this.fireworkKeybindSetting});
   }

   public void onInputKey(InputKeyEvent event) {
      int var2 = TrackedInventoryActions.findItemMenuSlot(Items.FIREWORK_ROCKET);
      if (MC.gui.screen() == null && event.getAction() == 1) {
         if (event.getKeyCode() == this.elytraKeybindSetting.getValue()) {
            this.equipmentSwapCompleted = false;
            this.swapRequested = true;
         } else if (event.getKeyCode() == this.fireworkKeybindSetting.getValue()
            && MC.player.isFallFlying()
            && MC.player.getItemBySlot(EquipmentSlot.CHEST).getItem().equals(Items.ELYTRA)
            && var2 >= 0) {
            this.fireworkRequested = true;
         }
      }
   }

   @Override
   public void onDisable() {
      this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().clear();
   }

   private boolean prepareFireworkUse() {
      if (!this.fireworkRequested) {
         return false;
      } else {
         this.fireworkMenuSlot = TrackedInventoryActions.findItemMenuSlot(Items.FIREWORK_ROCKET);
         this.scheduledActionName = FIREWORK_ACTION;
         this.fireworkRequested = false;
         return this.fireworkMenuSlot >= 0;
      }
   }

   private void scheduleEquipmentSwap() {
      int var1 = this.equipmentMenuSlot;
      if (TrackedInventoryActions.isHotbarMenuSlot(var1)) {
         this.actionScheduler.З(this.scheduledActionName, () -> this.actionScheduler.Е(TrackedInventoryActions.toInventorySlot(var1), 6), () -> {
            this.actionScheduler.е1();
            this.equipmentSwapCompleted = true;
         });
      } else {
         this.actionScheduler.З(this.scheduledActionName, () -> {
            this.actionScheduler.Е(this.actionScheduler.Яе(), var1);
            this.actionScheduler.Е(this.actionScheduler.Яе(), 6);
            this.actionScheduler.Е(this.actionScheduler.Яе(), var1);
         }, () -> {
            this.actionScheduler.е1();
            this.equipmentSwapCompleted = true;
         });
      }

      this.equipmentMenuSlot = -1;
   }

   private void scheduleFireworkUse() {
      int var1 = this.fireworkMenuSlot;
      if (TrackedInventoryActions.isHotbarMenuSlot(var1)) {
         Runnable var2 = () -> {
            TrackedInventoryActions.sendSelectedSlot(TrackedInventoryActions.toInventorySlot(var1));
            MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         };
         Runnable var3 = () -> TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
         this.actionScheduler.З(this.scheduledActionName, 1, var2, new Runnable[]{var3});
      } else {
         Runnable var4 = () -> {
            this.actionScheduler.Е(MC.player.getInventory().selected, var1);
            this.actionScheduler.е1();
            MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         };
         Runnable var5 = () -> {
            this.actionScheduler.Е(MC.player.getInventory().selected, var1);
            this.actionScheduler.е1();
         };
         this.actionScheduler.method_36(this.scheduledActionName, 1, var4, var5);
      }

      this.fireworkMenuSlot = -1;
   }
}
