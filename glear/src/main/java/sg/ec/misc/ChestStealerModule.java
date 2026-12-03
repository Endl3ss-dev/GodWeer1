package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class ChestStealerModule extends Module {
   private final ModeSetting modeSetting;
   private final SliderSetting delaySetting;
   private final Set<Identifier> selectedItems;
   private final ElapsedTimer transferTimer;
   private final EventListener<PlayerTickEvent> tickListener;
   private int containerId;
   private static final String MODULE_NAME = new String("ChestStealer");
   private static final String MODULE_DESCRIPTION = new String("Автоматически забирает предметы из контейнера");
   private static final String MODE_LABEL = new String("Режим");
   private static final String ALL_OPTION = new String("Все");
   private static final String CUSTOM_OPTION = new String("Кастом");
   private static final String DELAY_LABEL = new String("Задержка");
   private static final float DEFAULT_DELAY_MILLIS = 100.0F;
   private static final float MAX_DELAY_MILLIS = 1000.0F;
   private static final float DELAY_STEP_MILLIS = 10.0F;
   private static final String ALL_MODE = new String("Все");

   private boolean hasInventoryCapacity(ItemStack stack) {
      for (int slot = 0; slot < 36; slot++) {
         ItemStack inventoryStack = MC.player.getInventory().getItem(slot);
         if (inventoryStack.isEmpty()) {
            return true;
         }

         if (ItemStack.isSameItemSameComponents(stack, inventoryStack) && inventoryStack.getCount() < inventoryStack.getMaxStackSize()) {
            return true;
         }
      }

      return false;
   }

   public ChestStealerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.modeSetting = new ModeSetting(MODE_LABEL, new SettingOption(ALL_OPTION), new SettingOption(CUSTOM_OPTION));
      this.delaySetting = new SliderSetting(DELAY_LABEL, 100.0F, 0.0F, 1000.0F).withStep(10.0F);
      this.selectedItems = new LinkedHashSet<>();
      this.transferTimer = new ElapsedTimer();
      this.tickListener = this::onPlayerTick;
      this.containerId = -1;
      this.addSettings(new Setting[]{this.modeSetting, this.delaySetting});
   }

   public void clearSelectedItems() {
      this.selectedItems.clear();
   }

   public boolean containsSelectedItem(Identifier itemId) {
      return this.selectedItems.contains(itemId);
   }

   @Override
   public void onDisable() {
      this.resetTransferState();
      super.onDisable();
   }

   public boolean removeSelectedItem(Identifier itemId) {
      return itemId != null && this.selectedItems.remove(itemId);
   }

   private void resetTransferState() {
      this.containerId = -1;
      this.transferTimer.reset();
   }

   private boolean shouldTransfer(ItemStack stack) {
      if (this.modeSetting.is(ALL_MODE)) {
         return true;
      } else {
         Identifier itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());
         return this.selectedItems.contains(itemId);
      }
   }

   public List<Identifier> getSelectedItems() {
      return List.copyOf(this.selectedItems);
   }

   public void setSelectedItems(Collection<Identifier> items) {
      this.selectedItems.clear();
      if (items != null) {
         this.selectedItems.addAll(items);
      }
   }

   public boolean addSelectedItem(Identifier itemId) {
      return itemId != null && this.selectedItems.add(itemId);
   }

   @Override
   public void onEnable() {
      this.transferTimer.reset();
      this.containerId = -1;
      super.onEnable();
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player == null || MC.gameMode == null) {
         this.resetTransferState();
      } else if (!(MC.gui.screen() instanceof ContainerScreen)) {
         this.resetTransferState();
      } else if (MC.player.containerMenu instanceof ChestMenu menu) {
         if (menu.containerId != this.containerId) {
            this.containerId = menu.containerId;
            this.transferTimer.reset();
         } else if (this.transferTimer.hasElapsed(this.delaySetting.getValue().longValue())) {
            int chestSlotCount = menu.getRowCount() * 9;

            for (int slotIndex = 0; slotIndex < chestSlotCount; slotIndex++) {
               Slot slot = menu.getSlot(slotIndex);
               if (slot.hasItem() && slot.mayPickup(MC.player)) {
                  ItemStack stack = slot.getItem();
                  if (this.shouldTransfer(stack) && this.hasInventoryCapacity(stack)) {
                     MC.gameMode.handleContainerInput(menu.containerId, slotIndex, 0, ContainerInput.QUICK_MOVE, MC.player);
                     this.transferTimer.reset();
                     return;
                  }
               }
            }
         }
      } else {
         this.resetTransferState();
      }
   }
}
