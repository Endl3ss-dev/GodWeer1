package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Arrays;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
public final class CraftingInventoryHelper implements MinecraftAccess {
   private static final int Аш = 0;
   private static final int Ац = 0;
   private static final int гЕ = 0;
   private static final int гЗ = 0;
   private static final int гН = 0;
   private static final Map<LocalPlayer, CraftingInventoryHelper.PlayerState> playerStates = new IdentityHashMap<>();

   static void forgetPlayer(LocalPlayer player) {
      playerStates.remove(player);
   }

   static boolean fillFreeSlots(Item... protectedItems) {
      if (!isCraftingMenuOpen()) {
         resetFillState();
         return false;
      } else {
         AbstractContainerMenu menu = MC.player.containerMenu;
         HashSet protectedItemSet = new HashSet<>(Arrays.asList(protectedItems));
         if (isRangeFull(menu, 10, 45)) {
            if (!MC.player.containerMenu.getCarried().isEmpty()) {
               int returnSlot = currentState().returnSlot >= 0
                  ? currentState().returnSlot
                  : findMergeDestination(menu, MC.player.containerMenu.getCarried(), 10, 45);
               if (returnSlot == -1) {
                  returnSlot = findEmptySlot(menu, 10, 45);
               }

               if (returnSlot != -1) {
                  click(menu, returnSlot, 0, ContainerInput.PICKUP);
                  return true;
               }
            }

            if (++currentState().fullInventoryChecks < 2) {
               return true;
            } else {
               resetFillState();
               return false;
            }
         } else {
            currentState().fullInventoryChecks = 0;
            ItemStack carriedStack = MC.player.containerMenu.getCarried();
            if (carriedStack.isEmpty()) {
               int sourceSlot = findLargestUnprotectedStack(menu, 10, 45, protectedItemSet);
               if (sourceSlot == -1) {
                  resetFillState();
                  return false;
               } else {
                  currentState().returnSlot = sourceSlot;
                  click(menu, sourceSlot, 0, ContainerInput.PICKUP);
                  return true;
               }
            } else {
               int emptySlot = findEmptySlot(menu, 10, 45);
               if (emptySlot == -1) {
                  return true;
               } else {
                  click(menu, emptySlot, 1, ContainerInput.PICKUP);
                  return true;
               }
            }
         }
      }
   }

   static void resetClickTracker() {
      currentState().clickTracker.reset();
   }

   static void returnCarriedItem(AbstractContainerMenu menu, Item item) {
      returnCarriedItem(menu, item, 10, 45);
   }

   private static boolean isRangeFull(AbstractContainerMenu menu, int firstSlot, int lastSlot) {
      for (int slot = firstSlot; slot <= lastSlot; slot++) {
         if (menu.getSlot(slot).getItem().isEmpty()) {
            return false;
         }
      }

      return true;
   }

   static void returnCarriedItem(AbstractContainerMenu menu, Item item, int firstSlot, int lastSlot) {
      if (MC.player != null && !MC.player.containerMenu.getCarried().isEmpty()) {
         ItemStack carriedStack = MC.player.containerMenu.getCarried();
         if (carriedStack.getItem() == item) {
            int destinationSlot = findMergeDestination(menu, carriedStack, firstSlot, lastSlot);
            if (destinationSlot == -1) {
               destinationSlot = findEmptySlot(menu, firstSlot, lastSlot);
            }

            if (destinationSlot != -1) {
               click(menu, destinationSlot, 0, ContainerInput.PICKUP);
            }
         }
      }
   }

   static boolean consolidateCraftingInventory() {
      return !isCraftingMenuOpen() ? false : consolidateRange(MC.player.containerMenu, 10, 45);
   }

   private static void click(AbstractContainerMenu menu, int slot, int button, ContainerInput input) {
      InventoryMenuActions.clickSlot(menu, slot, button, input);
   }

   private static boolean consolidateRange(AbstractContainerMenu menu, int firstSlot, int lastSlot) {
      if (MC.player == null || menu == null) {
         return false;
      } else if (currentState().clickTracker.isPending(menu)) {
         return true;
      } else if (currentState().clickTracker.hasFailed()) {
         return false;
      } else {
         ItemStack carriedStack = menu.getCarried();
         if (!carriedStack.isEmpty()) {
            int destinationSlot = findMergeDestination(menu, carriedStack, firstSlot, lastSlot);
            if (destinationSlot < 0) {
               destinationSlot = findEmptySlot(menu, firstSlot, lastSlot);
            }

            return destinationSlot >= 0 && currentState().clickTracker.tryPickup(menu, destinationSlot, 0);
         } else {
            int mergeSourceSlot = findMergeSource(menu, firstSlot, lastSlot);
            return mergeSourceSlot >= 0 && currentState().clickTracker.tryPickup(menu, mergeSourceSlot, 0);
         }
      }
   }

   static boolean quickMoveCraftingSlot(int index) {
      if (MC.player != null && MC.player.containerMenu != null && MC.player.containerMenu instanceof CraftingMenu) {
         AbstractContainerMenu menu = MC.player.containerMenu;
         if (index >= 0 && index <= 8) {
            int gridSlot = 1 + index;
            if (!menu.getSlot(gridSlot).getItem().isEmpty()) {
               click(menu, gridSlot, 0, ContainerInput.QUICK_MOVE);
            }

            return true;
         } else if (index == 9) {
            if (!menu.getSlot(0).getItem().isEmpty()) {
               click(menu, 0, 0, ContainerInput.QUICK_MOVE);
            }

            return true;
         } else if (index == 10) {
            if (!MC.player.containerMenu.getCarried().isEmpty()) {
               int returnSlot = findMergeDestination(menu, MC.player.containerMenu.getCarried(), 10, 45);
               if (returnSlot == -1) {
                  returnSlot = findEmptySlot(menu, 10, 45);
               }

               if (returnSlot != -1) {
                  click(menu, returnSlot, 0, ContainerInput.PICKUP);
                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static int findLargestUnprotectedStack(AbstractContainerMenu menu, int firstSlot, int lastSlot, Set<Item> protectedItems) {
      int bestSlot = -1;
      int bestCount = 0;

      for (int slot = firstSlot; slot <= lastSlot; slot++) {
         ItemStack stack = menu.getSlot(slot).getItem();
         if (!stack.isEmpty() && stack.isStackable() && !protectedItems.contains(stack.getItem()) && stack.getCount() > bestCount) {
            bestCount = stack.getCount();
            bestSlot = slot;
         }
      }

      return bestSlot;
   }

   private static int findMergeSource(AbstractContainerMenu menu, int firstSlot, int lastSlot) {
      for (int firstIndex = firstSlot; firstIndex <= lastSlot; firstIndex++) {
         ItemStack firstStack = menu.getSlot(firstIndex).getItem();
         if (!firstStack.isEmpty() && firstStack.isStackable() && firstStack.getCount() < firstStack.getMaxStackSize()) {
            for (int secondIndex = firstSlot; secondIndex <= lastSlot; secondIndex++) {
               ItemStack secondStack;
               if (firstIndex != secondIndex
                  && !(secondStack = menu.getSlot(secondIndex).getItem()).isEmpty()
                  && secondStack.getCount() < secondStack.getMaxStackSize()
                  && ItemStack.isSameItem(firstStack, secondStack)
                  && ItemStack.isSameItemSameComponents(firstStack, secondStack)) {
                  return firstStack.getCount() >= secondStack.getCount() ? firstIndex : secondIndex;
               }
            }
         }
      }

      return -1;
   }

   static boolean hasClickFailed() {
      return currentState().clickTracker.hasFailed();
   }

   private static boolean canMerge(ItemStack destination, ItemStack source) {
      return ItemStack.isSameItem(destination, source)
         && ItemStack.isSameItemSameComponents(destination, source)
         && destination.isStackable()
         && destination.getCount() < destination.getMaxStackSize();
   }

   static void resetFillState() {
      currentState().returnSlot = -1;
      currentState().fullInventoryChecks = 0;
   }

   static boolean consolidatePlayerInventory() {
      return MC.player != null && MC.player.containerMenu != null ? consolidateRange(MC.player.containerMenu, 9, 44) : false;
   }

   private static CraftingInventoryHelper.PlayerState currentState() {
      return playerStates.computeIfAbsent(MC.player, player -> new CraftingInventoryHelper.PlayerState());
   }

   private static int findMergeDestination(AbstractContainerMenu menu, ItemStack carriedStack, int firstSlot, int lastSlot) {
      if (carriedStack.isEmpty()) {
         return -1;
      } else {
         int bestSlot = -1;
         int bestCount = 0;

         for (int slot = firstSlot; slot <= lastSlot; slot++) {
            ItemStack stack = menu.getSlot(slot).getItem();
            if (!stack.isEmpty() && canMerge(stack, carriedStack) && stack.getCount() < stack.getMaxStackSize() && stack.getCount() >= bestCount) {
               bestCount = stack.getCount();
               bestSlot = slot;
            }
         }

         return bestSlot;
      }
   }

   private static int findEmptySlot(AbstractContainerMenu menu, int firstSlot, int lastSlot) {
      for (int slot = firstSlot; slot <= lastSlot; slot++) {
         if (menu.getSlot(slot).getItem().isEmpty()) {
            return slot;
         }
      }

      return -1;
   }

   static boolean isCraftingMenuOpen() {
      return MC.player == null ? false : MC.player.containerMenu instanceof CraftingMenu;
   }

   static boolean isCraftingInventoryFull() {
      return !isCraftingMenuOpen() ? false : isRangeFull(MC.player.containerMenu, 10, 45);
   }

   private CraftingInventoryHelper() {
   }

   static {
      currentState().returnSlot = -1;
   }

   private static final class PlayerState {
      final InventoryClickTracker clickTracker = new InventoryClickTracker();
      int returnSlot;
      int fullInventoryChecks;
   }
}
