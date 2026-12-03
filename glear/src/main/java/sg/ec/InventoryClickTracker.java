package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BiPredicate;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
public final class InventoryClickTracker {
   private final BiPredicate<ItemStack, ItemStack> stacksEqual;
   private AbstractContainerMenu pendingMenu;
   private int sourceSlot;
   private int secondarySlot = -1;
   private int stableChecks;
   private long deadlineNanos;
   private ItemStack expectedSourceStack;
   private ItemStack expectedSecondaryStack;
   private boolean failed;
   private static final long CONFIRM_TIMEOUT_NANOS = 10000000000L;

   InventoryClickTracker(BiPredicate<ItemStack, ItemStack> stacksEqual) {
      this.stacksEqual = stacksEqual;
   }

   private void beginTracking(AbstractContainerMenu menu, int sourceSlot, int secondarySlot, ItemStack expectedSourceStack, ItemStack expectedSecondaryStack) {
      this.pendingMenu = menu;
      this.sourceSlot = sourceSlot;
      this.secondarySlot = secondarySlot;
      this.expectedSourceStack = expectedSourceStack;
      this.expectedSecondaryStack = expectedSecondaryStack;
      this.stableChecks = 0;
      this.deadlineNanos = System.nanoTime() + 10000000000L;
   }

   void reset() {
      this.pendingMenu = null;
      this.failed = false;
      this.deadlineNanos = 0L;
      this.stableChecks = 0;
   }

   InventoryClickTracker() {
      this(InventoryClickTracker::sameStack);
   }

   private static boolean sameStack(ItemStack first, ItemStack second) {
      return first.isEmpty() && second.isEmpty() || first.getCount() == second.getCount() && ItemStack.isSameItemSameComponents(first, second);
   }

   boolean isPending(AbstractContainerMenu menu) {
      if (this.pendingMenu == null) {
         return false;
      } else if (menu == this.pendingMenu && System.nanoTime() < this.deadlineNanos) {
         ItemStack secondaryStack = this.secondarySlot < 0 ? this.pendingMenu.getCarried() : this.pendingMenu.getSlot(this.secondarySlot).getItem();
         if (this.stacksEqual.test(this.pendingMenu.getSlot(this.sourceSlot).getItem(), this.expectedSourceStack)
            && this.stacksEqual.test(secondaryStack, this.expectedSecondaryStack)) {
            if (++this.stableChecks >= 3) {
               this.pendingMenu = null;
               return false;
            }
         } else {
            this.stableChecks = 0;
         }

         return true;
      } else {
         this.pendingMenu = null;
         this.failed = true;
         return false;
      }
   }

   boolean tryPickup(AbstractContainerMenu menu, int slotIndex, int button) {
      if (this.pendingMenu == null && !this.failed) {
         Slot slot = menu.getSlot(slotIndex);
         ItemStack slotStack = slot.getItem();
         ItemStack carriedStack = menu.getCarried();
         ItemStack expectedSlot = slotStack.copy();
         ItemStack expectedCarried = carriedStack.copy();
         if (carriedStack.isEmpty()) {
            if (slotStack.isEmpty()) {
               return false;
            }

            int pickedCount = button == 1 ? (slotStack.getCount() + 1) / 2 : slotStack.getCount();
            expectedCarried = slotStack.copyWithCount(pickedCount);
            expectedSlot.shrink(pickedCount);
         } else {
            if (!slot.mayPlace(carriedStack) || !slotStack.isEmpty() && !ItemStack.isSameItemSameComponents(slotStack, carriedStack)) {
               return false;
            }

            int placedCount = Math.min(button == 1 ? 1 : carriedStack.getCount(), slot.getMaxStackSize(carriedStack) - slotStack.getCount());
            if (placedCount <= 0) {
               return false;
            }

            expectedSlot = carriedStack.copyWithCount(slotStack.getCount() + placedCount);
            expectedCarried.shrink(placedCount);
         }

         this.beginTracking(menu, slotIndex, -1, expectedSlot, expectedCarried);
         InventoryMenuActions.sendClickPacket(menu, slotIndex, button, ContainerInput.PICKUP);
         return true;
      } else {
         return false;
      }
   }

   boolean hasFailed() {
      return this.failed;
   }

   boolean trySwapHotbar(AbstractContainerMenu menu, int slotIndex, int hotbarIndex) {
      if (this.pendingMenu == null && !this.failed && menu.getCarried().isEmpty()) {
         int hotbarSlot = 36 + hotbarIndex;
         if (slotIndex == hotbarSlot) {
            return false;
         } else {
            this.beginTracking(menu, slotIndex, hotbarSlot, menu.getSlot(hotbarSlot).getItem().copy(), menu.getSlot(slotIndex).getItem().copy());
            InventoryMenuActions.sendClickPacket(menu, slotIndex, hotbarIndex, ContainerInput.SWAP);
            return true;
         }
      } else {
         return false;
      }
   }
}
