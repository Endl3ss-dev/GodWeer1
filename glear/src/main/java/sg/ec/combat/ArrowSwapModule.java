package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.NonNullList;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ArrowSwapModule extends Module {
   public static final int х0 = 2;
   public static final int ху = 0;
   private static final int хI = 0;
   private static final int хы = 0;
   private final KeybindSetting activationKey;
   private final List<ItemStack> entries;
   private final List<String> entryNames;
   private final InventoryActionPause swapExecutor;
   private ArrowWheelScreen closingWheel;
   private int pendingSlot;
   private final EventListener<PlayerTickEvent> tickListener;
   private final EventListener<InputKeyEvent> keyListener;
   private final EventListener<HudRenderEvent> renderListener;
   private static final String MODULE_NAME = new String("ArrowSwap");
   private static final String MODULE_DESCRIPTION = new String("Колесо для свапа стрел в инвентаре");
   private static final String х_П = new String("Клавиша свапа");
   private static final String х_ф = new String("Легитный");
   private static final String х_л = new String("Рейджовый");
   private static final String х_Д = new String("M");
   private static final String х_Ш = new String("Стрела в инве");

   private int findArrowSlot() {
      if (MC.player == null) {
         return 9;
      } else {
         for (int index = 9; index < 36; index++) {
            if (isArrow(MC.player.getInventory().getItem(index))) {
               return index;
            }
         }

         return 9;
      }
   }

   public ArrowWheelScreen getClosingWheel() {
      return this.closingWheel;
   }

   public void setClosingWheel(ArrowWheelScreen wheel) {
      this.closingWheel = wheel;
   }

   private void onHudRender(HudRenderEvent event) {
      if (this.closingWheel != null && event.getGraphics() != null && this.closingWheel.renderClosing(event.getGraphics())) {
         this.closingWheel = null;
      }
   }

   private int getDestinationSlot() {
      return this.findArrowSlot();
   }

   private boolean matches(ItemStack candidate, ItemStack template, String name) {
      return ItemStack.isSameItemSameComponents(candidate, template) || !name.isBlank() && candidate.getHoverName().getString().equalsIgnoreCase(name);
   }

   public ArrowSwapModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.activationKey = new KeybindSetting(х_П, -1);
      this.entries = new ArrayList<>();
      this.entryNames = new ArrayList<>();
      this.swapExecutor = new InventoryActionPause();
      this.pendingSlot = -1;
      this.tickListener = this::onTick;
      this.keyListener = this::onKey;
      this.renderListener = this::onHudRender;
      this.addSettings(new Setting[]{this.activationKey});
      this.ensureEntries();
   }

   public void removeEntry(int index) {
      if (this.entries.size() > 2) {
         int removeIndex = index >= 0 && index < this.entries.size() ? index : this.entries.size() - 1;
         this.entries.remove(removeIndex);
         this.entryNames.remove(removeIndex);
      }
   }

   private void ensureEntries() {
      if (this.entries.isEmpty()) {
         for (int index = 0; index < 3; index++) {
            this.entries.add(ItemStack.EMPTY);
            this.entryNames.add("");
         }
      }
   }

   public ItemStack getEntry(int index) {
      return index >= 0 && index < this.entries.size() ? this.entries.get(index) : ItemStack.EMPTY;
   }

   private void runImmediateSwap() {
      if (this.pendingSlot != -1) {
         this.swapPending();
         this.notifySwap();
         this.pendingSlot = -1;
      }
   }

   public void selectEntry(int index) {
      if (index >= 0
         && index < this.entries.size()
         && !this.entries.get(index).isEmpty()
         && !this.isAlreadySelected(this.entries.get(index), this.entryNames.get(index))) {
         int slot = this.findMatchingSlot(this.entries.get(index), this.entryNames.get(index));
         if (slot != -1) {
            this.pendingSlot = slot;
         }
      }
   }

   private void swapPending() {
      int sourceSlot = this.pendingSlot;
      int destinationSlot = this.getDestinationSlot();
      if (sourceSlot >= 0 && destinationSlot >= 0 && sourceSlot != destinationSlot) {
         this.swapSlots(sourceSlot, destinationSlot);
      }
   }

   private int findMatchingSlot(ItemStack template, String name) {
      if (template != null && !template.isEmpty() && MC.player != null) {
         int destinationSlot = this.findArrowSlot();
         NonNullList inventory = MC.player.getInventory().getNonEquipmentItems();

         for (int index = 0; index < inventory.size(); index++) {
            int slot = this.toMenuSlot(index);
            if (slot != destinationSlot) {
               ItemStack candidate = (ItemStack)inventory.get(index);
               if (this.matches(candidate, template, name)) {
                  return slot;
               }
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private void notifySwap() {
      ItemStack stack = MC.player.getInventory().getItem(this.findArrowSlot());
      if (!stack.isEmpty()) {
         NotificationOverlay.З(х_Д, stack.getHoverName(), х_Ш, -1, stack);
      }
   }

   public void onKey(InputKeyEvent event) {
      if (event.getKeyCode() == this.activationKey.getValue() && this.activationKey.getValue() >= 0) {
         if (event.getAction() == 1 && MC.gui.screen() == null) {
            this.ensureEntries();
            MC.gui.setScreen(new ArrowWheelScreen(this, this.activationKey.getValue()));
         } else if (event.getAction() == 0 && MC.gui.screen() instanceof ArrowWheelScreen wheel) {
            wheel.finish(true);
         }
      }
   }

   private boolean isAlreadySelected(ItemStack template, String name) {
      if (MC.player != null && template != null && !template.isEmpty()) {
         ItemStack current = MC.player.getInventory().getItem(this.findArrowSlot());
         return current.isEmpty() ? false : this.matches(current, template, name);
      } else {
         return false;
      }
   }

   public void setEntry(int index, ItemStack stack) {
      if (index >= 0 && index < this.entries.size() && stack != null && !stack.isEmpty() && isArrow(stack)) {
         ItemStack copy = stack.copy();
         copy.setCount(1);
         this.entries.set(index, copy);
         this.entryNames.set(index, stack.getHoverName().getString());
      }
   }

   private int toMenuSlot(int inventoryIndex) {
      return inventoryIndex < 9 ? inventoryIndex + 36 : inventoryIndex;
   }

   private void swapSlots(int sourceSlot, int destinationSlot) {
      MultiPlayerGameMode gameMode = MC.gameMode;
      LocalPlayer player = MC.player;
      int containerId = player.inventoryMenu.containerId;
      gameMode.handleContainerInput(containerId, sourceSlot, 0, ContainerInput.PICKUP, player);
      gameMode.handleContainerInput(containerId, destinationSlot, 0, ContainerInput.PICKUP, player);
      gameMode.handleContainerInput(containerId, sourceSlot, 0, ContainerInput.PICKUP, player);
   }

   public int getEntryCount() {
      return this.entries.size();
   }

   public static boolean isArrow(ItemStack stack) {
      return stack != null && (stack.is(Items.ARROW) || stack.is(Items.SPECTRAL_ARROW) || stack.is(Items.TIPPED_ARROW));
   }

   public void onTick(PlayerTickEvent event) {
      if (MC.gui.screen() == null && this.pendingSlot != -1) {
         if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(х_ф)) {
            this.runManagedSwap();
         } else if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(х_л)) {
            this.runImmediateSwap();
         }
      }
   }

   private void runManagedSwap() {
      if (this.pendingSlot != -1 && this.swapExecutor.к(this::swapPending, true) == InventoryActionPause.ActionResult.SUCCESS) {
         this.notifySwap();
         this.pendingSlot = -1;
      }
   }

   public int addEntry() {
      if (this.entries.size() >= 6) {
         return Math.max(0, this.entries.size() - 1);
      } else {
         this.entries.add(ItemStack.EMPTY);
         this.entryNames.add("");
         return this.entries.size() - 1;
      }
   }

   @Override
   public void onDisable() {
      if (MC.gui.screen() instanceof ArrowWheelScreen wheel) {
         wheel.finish(false);
      }

      this.closingWheel = null;
      this.pendingSlot = -1;
   }

   public boolean isAvailable(int index) {
      return index >= 0
         && index < this.entries.size()
         && !this.entries.get(index).isEmpty()
         && (
            this.isAlreadySelected(this.entries.get(index), this.entryNames.get(index))
               || this.findMatchingSlot(this.entries.get(index), this.entryNames.get(index)) != -1
         );
   }
}
