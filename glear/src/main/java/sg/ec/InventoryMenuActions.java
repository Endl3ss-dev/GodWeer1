package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import sg.ec.compat.HashedStack;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
public final class InventoryMenuActions implements MinecraftAccess {
   static final int CLICK_BATCH_LIMIT = 12;
   static final int ЕЗ = 0;

   static void clickInventorySlot(int slot, int button, ClickType input) {
      if (MC.player != null && MC.player.containerMenu == MC.player.inventoryMenu) {
         clickSlot(MC.player.inventoryMenu, slot, button, input);
      }
   }

   static void pauseNavigation() {
      BotTaskContext.stopNavigation(1);
   }

   static boolean canBatch(ClickType first, ClickType second) {
      return first == second || isPickup(first) && isPickup(second);
   }

   static void sendClickPacket(AbstractContainerMenu menu, int slot, int button, ClickType input) {
      if (MC.player != null && MC.getConnection() != null && menu == MC.player.containerMenu && slot >= 0 && slot < menu.slots.size()) {
         pauseNavigation();
         MC.player
            .connection
            .send(
               new ServerboundContainerClickPacket(
                  menu.containerId, menu.getStateId(), slot, button, input, menu.getCarried(), Int2ObjectMaps.emptyMap()
               )
            );
      }
   }

   static void clickSlot(AbstractContainerMenu menu, int slot, int button, ClickType input) {
      if (MC.player != null && MC.gameMode != null && menu == MC.player.containerMenu && slot >= 0 && slot < menu.slots.size()) {
         pauseNavigation();
         MC.gameMode.handleInventoryMouseClick(menu.containerId, slot, button, input, MC.player);
      }
   }

   static boolean isQuickMove(ClickType input) {
      return input == ClickType.QUICK_MOVE;
   }

   static boolean isPickup(ClickType input) {
      return input == ClickType.PICKUP || input == ClickType.PICKUP_ALL;
   }
}
