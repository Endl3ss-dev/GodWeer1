package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
public final class CarriedStackSlotFinder {
   private CarriedStackSlotFinder() {
   }

   static int find(AbstractContainerMenu menu) {
      ItemStack carried = menu.getCarried();
      if (carried.isEmpty()) {
         return -1;
      } else {
         for (int index = 9; index <= 44 && index < menu.slots.size(); index++) {
            Slot slot = menu.getSlot(index);
            ItemStack existing = slot.getItem();
            if (slot.mayPlace(carried)
               && (existing.isEmpty() || ItemStack.isSameItemSameComponents(existing, carried) && existing.getCount() < slot.getMaxStackSize(carried))) {
               return index;
            }
         }

         return -1;
      }
   }
}
