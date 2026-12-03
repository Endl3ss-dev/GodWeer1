package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.NonNullList;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class PotionSwapModule extends Module {
   private static final int ръ = 8;
   private final KeybindSetting wheelKeybindSetting;
   private final List<ItemStack> wheelSlots;
   private PotionSwapModule.ThrowStage throwStage;
   private int potionMenuSlot;
   private int previousHotbarSlot;
   private int delayTicks;
   private boolean potionAlreadyInHotbar;
   private boolean inventoryChanged;
   private PotionWheelScreen closingScreen;
   private final InventoryActionPause inventoryAction;
   private final EventListener<InputKeyEvent> keyListener;
   private final EventListener<PlayerTickEvent> tickListener;
   private final EventListener<HudRenderEvent> hudRenderListener;
   private static final String MODULE_NAME = new String("PotionSwap");
   private static final String MODULE_DESCRIPTION = new String("Колесо для быстрого выбора и броска зелий");
   private static final String WHEEL_KEY_LABEL = new String("Колесо");

   @Override
   public void onDisable() {
      if (MC.gui.screen() instanceof PotionWheelScreen screen) {
         screen.finish(false);
      }

      this.closingScreen = null;
      if (this.throwStage != PotionSwapModule.ThrowStage.IDLE && this.inventoryChanged && this.isGameReady()) {
         if (this.potionAlreadyInHotbar) {
            TrackedInventoryActions.sendSelectedSlot(this.previousHotbarSlot);
         } else if (this.potionMenuSlot >= 0) {
            TrackedInventoryActions.swapWithHotbar(8, this.potionMenuSlot);
         }
      }

      this.resetThrow();
   }

   public List<ItemStack> getAvailablePotions() {
      ArrayList potions = new ArrayList();
      if (!this.isGameReady()) {
         return potions;
      } else {
         for (ItemStack stack : MC.player.getInventory().getNonEquipmentItems()) {
            if (this.isThrowablePotion(stack) && !this.containsEquivalentStack(potions, stack)) {
               ItemStack copy = stack.copy();
               copy.setCount(1);
               potions.add(copy);
            }
         }

         return potions;
      }
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (this.throwStage != PotionSwapModule.ThrowStage.IDLE && this.isGameReady()) {
         if (this.delayTicks > 0) {
            this.delayTicks--;
         } else {
            switch (this.throwStage) {
               case EQUIP:
                  this.equipPotion();
                  break;
               case THROW:
                  this.throwPotion();
                  break;
               case RESTORE:
                  this.restoreInventory();
            }
         }
      }
   }

   public void setClosingScreen(PotionWheelScreen screen) {
      this.closingScreen = screen;
   }

   private boolean containsEquivalentStack(List<ItemStack> stacks, ItemStack stack) {
      for (ItemStack candidate : stacks) {
         if (ItemStack.isSameItemSameComponents(candidate, stack)) {
            return true;
         }
      }

      return false;
   }

   private void initializeWheelSlots() {
      if (this.wheelSlots.isEmpty()) {
         List potions = this.getAvailablePotions();

         for (int index = 0; index < 3; index++) {
            this.wheelSlots.add(index < potions.size() ? (ItemStack)potions.get(index) : ItemStack.EMPTY);
         }
      }
   }

   public List<ItemStack> getWheelSlots() {
      return this.wheelSlots;
   }

   public PotionWheelScreen getClosingScreen() {
      return this.closingScreen;
   }

   public boolean hasPotionInInventory(ItemStack stack) {
      return this.findPotionMenuSlot(stack) != -1;
   }

   private boolean isGameReady() {
      return MC.player != null && MC.level != null && MC.gameMode != null;
   }

   private void resetThrow() {
      this.throwStage = PotionSwapModule.ThrowStage.IDLE;
      this.potionMenuSlot = -1;
      this.previousHotbarSlot = -1;
      this.delayTicks = 0;
      this.potionAlreadyInHotbar = false;
      this.inventoryChanged = false;
   }

   private void throwPotion() {
      MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
      this.delayTicks = 1;
      this.throwStage = PotionSwapModule.ThrowStage.RESTORE;
   }

   private void equipPotion() {
      if (this.potionAlreadyInHotbar) {
         TrackedInventoryActions.sendSelectedSlot(TrackedInventoryActions.toInventorySlot(this.potionMenuSlot));
         this.inventoryChanged = true;
         this.delayTicks = 1;
         this.throwStage = PotionSwapModule.ThrowStage.THROW;
      } else if (this.inventoryAction.к(() -> TrackedInventoryActions.swapWithHotbar(8, this.potionMenuSlot), true)
         == InventoryActionPause.ActionResult.SUCCESS) {
         TrackedInventoryActions.sendSelectedSlot(8);
         this.inventoryChanged = true;
         this.delayTicks = 1;
         this.throwStage = PotionSwapModule.ThrowStage.THROW;
      }
   }

   public int addWheelSlot() {
      if (this.wheelSlots.size() >= 8) {
         return Math.max(0, this.wheelSlots.size() - 1);
      } else {
         this.wheelSlots.add(ItemStack.EMPTY);
         return this.wheelSlots.size() - 1;
      }
   }

   private void onInputKey(InputKeyEvent event) {
      if (event.getKeyCode() == this.wheelKeybindSetting.getValue() && this.wheelKeybindSetting.getValue() >= 0) {
         if (event.getAction() == 1 && MC.gui.screen() == null && this.isGameReady() && this.throwStage == PotionSwapModule.ThrowStage.IDLE) {
            this.initializeWheelSlots();
            MC.gui.setScreen(new PotionWheelScreen(this, this.wheelKeybindSetting.getValue()));
         } else if (event.getAction() == 0 && MC.gui.screen() instanceof PotionWheelScreen screen) {
            screen.finish(true);
         }
      }
   }

   private void restoreInventory() {
      if (this.potionAlreadyInHotbar) {
         TrackedInventoryActions.sendSelectedSlot(this.previousHotbarSlot);
         this.resetThrow();
      } else if (this.inventoryAction.к(() -> TrackedInventoryActions.swapWithHotbar(8, this.potionMenuSlot), true)
         == InventoryActionPause.ActionResult.SUCCESS) {
         TrackedInventoryActions.sendSelectedSlot(this.previousHotbarSlot);
         this.resetThrow();
      }
   }

   private boolean isThrowablePotion(ItemStack stack) {
      return stack != null && (stack.is(Items.SPLASH_POTION) || stack.is(Items.LINGERING_POTION));
   }

   public void startThrow(int wheelIndex) {
      if (this.isGameReady() && this.throwStage == PotionSwapModule.ThrowStage.IDLE && wheelIndex >= 0 && wheelIndex < this.wheelSlots.size()) {
         int menuSlot = this.findPotionMenuSlot(this.wheelSlots.get(wheelIndex));
         if (menuSlot != -1) {
            this.potionMenuSlot = menuSlot;
            this.previousHotbarSlot = MC.player.getInventory().getSelectedSlot();
            this.potionAlreadyInHotbar = TrackedInventoryActions.isHotbarMenuSlot(menuSlot);
            this.throwStage = PotionSwapModule.ThrowStage.EQUIP;
         }
      }
   }

   private void onHudRender(HudRenderEvent event) {
      if (this.closingScreen != null && event.getGraphics() != null && this.closingScreen.renderClosing(event.getGraphics())) {
         this.closingScreen = null;
      }
   }

   private int findPotionMenuSlot(ItemStack stack) {
      if (stack != null && !stack.isEmpty() && this.isGameReady()) {
         NonNullList inventory = MC.player.getInventory().getNonEquipmentItems();

         for (int slot = 0; slot < inventory.size(); slot++) {
            if (ItemStack.isSameItemSameComponents((ItemStack)inventory.get(slot), stack)) {
               return slot < 9 ? slot + 36 : slot;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public void removeWheelSlot(int wheelIndex) {
      if (wheelIndex >= 0 && wheelIndex < this.wheelSlots.size() && this.wheelSlots.size() > 2) {
         this.wheelSlots.remove(wheelIndex);
      }
   }

   public PotionSwapModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.wheelKeybindSetting = new KeybindSetting(WHEEL_KEY_LABEL, -1);
      this.wheelSlots = new ArrayList<>();
      this.throwStage = PotionSwapModule.ThrowStage.IDLE;
      this.potionMenuSlot = -1;
      this.previousHotbarSlot = -1;
      this.inventoryAction = new InventoryActionPause();
      this.keyListener = this::onInputKey;
      this.tickListener = this::onPlayerTick;
      this.hudRenderListener = this::onHudRender;
      this.addSettings(new Setting[]{this.wheelKeybindSetting});
   }

   public void setWheelSlot(int wheelIndex, ItemStack stack) {
      if (wheelIndex >= 0 && wheelIndex < this.wheelSlots.size() && this.isThrowablePotion(stack)) {
         ItemStack copy = stack.copy();
         copy.setCount(1);
         this.wheelSlots.set(wheelIndex, copy);
      }
   }

   private static enum ThrowStage {
      IDLE,
      EQUIP,
      THROW,
      RESTORE;
   }
}
