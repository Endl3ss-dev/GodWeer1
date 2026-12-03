package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import sg.mx.MultiPlayerGameModeAccessor;
public final class ElytraInventoryActions implements MinecraftAccess {
   private ElytraInventoryActions() {
   }

   static int findItemSlot(Item item, int limit) {
      for (int slot = 0; slot < limit; slot++) {
         if (MC.player.getInventory().getItem(slot).is(item)) {
            return slot;
         }
      }

      return -1;
   }

   static void useFirework() {
      if (canUseInventory() && !MC.player.isUsingItem()) {
         int slot = findItemSlot(Items.FIREWORK_ROCKET, 36);
         if (slot >= 0) {
            int selectedSlot = MC.player.getInventory().getSelectedSlot();
            int temporarySlot = slot < 9 ? slot : (selectedSlot + 1) % 9;
            boolean inventorySwap = slot >= 9;
            if (inventorySwap) {
               MC.gameMode.handleContainerInput(0, slot, temporarySlot, ContainerInput.SWAP, MC.player);
            }

            try {
               selectHotbarSlot(temporarySlot);
               MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
            } finally {
               selectHotbarSlot(selectedSlot);
               if (inventorySwap) {
                  MC.gameMode.handleContainerInput(0, slot, temporarySlot, ContainerInput.SWAP, MC.player);
               }
            }
         }
      }
   }

   public static boolean canUseInventory() {
      return MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && MC.player.containerMenu == MC.player.inventoryMenu
         && MC.player.containerMenu.getCarried().isEmpty();
   }

   static void swapChestSlot(int hotbarSlot) {
      MC.gameMode.handleContainerInput(0, 6, hotbarSlot, ContainerInput.SWAP, MC.player);
   }

   private static void selectHotbarSlot(int slot) {
      MC.player.getInventory().setSelectedSlot(slot);
      ((MultiPlayerGameModeAccessor)MC.gameMode).syncSelectedSlot$drug();
   }
}
