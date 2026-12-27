package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.state.BlockState;
import sg.mx.MultiPlayerGameModeAccessor;

public final class InventoryActions implements MinecraftAccess {
   private static final String UTILITY_CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");

   public static int findBestChestplateSlot() {
      int bestSlot = -1;
      int bestPriority = -1;

      for (int slot = 0; slot < MC.player.getInventory().getNonEquipmentItems().size(); slot++) {
         ItemStack stack = (ItemStack)MC.player.getInventory().getNonEquipmentItems().get(slot);
         if (!stack.isEmpty() && !stack.is(Items.ELYTRA)) {
            Equippable equippable = (Equippable)stack.get(DataComponents.EQUIPPABLE);
            if (equippable != null && equippable.slot() == EquipmentSlot.CHEST) {
               int priority = getChestplatePriority(stack);
               if (priority > bestPriority) {
                  bestPriority = priority;
                  bestSlot = slot;
               }
            }
         }
      }

      return bestSlot >= 0 && bestSlot < 9 ? bestSlot + 36 : bestSlot;
   }

   public static void selectSlot(InventoryActions.SwitchMode mode, int targetSlot, int previousSlot) {
      if (targetSlot != -1 && previousSlot != -1 && targetSlot != DimasikClient.getInstance().getServices().getOutgoingPlayerState().getSelectedSlot()) {
         switch (mode) {
            case Normal:
               MC.player.getInventory().selected = targetSlot;
               ((MultiPlayerGameModeAccessor)MC.gameMode).syncSelectedSlot$drug();
               break;
            case Silent:
               MC.getConnection().send(new ServerboundSetCarriedItemPacket(targetSlot));
               break;
            case Alternative:
               swapSlots(InventoryActions.SwapMode.Swap, targetSlot, previousSlot);
         }
      }
   }

   public static int toMenuSlot(int slot) {
      return slot >= 0 && slot <= 8 ? 36 + slot : slot;
   }

   public static void sendSelectedSlot(int slot) {
      if (slot != -1 && slot != DimasikClient.getInstance().getServices().getOutgoingPlayerState().getSelectedSlot()) {
         MC.getConnection().send(new ServerboundSetCarriedItemPacket(slot));
      }
   }

   public static void restoreSlot(InventoryActions.SwitchMode mode, int targetSlot, int previousSlot) {
      if (targetSlot != -1 && previousSlot != -1 && targetSlot != DimasikClient.getInstance().getServices().getOutgoingPlayerState().getSelectedSlot()) {
         switch (mode) {
            case Normal:
               MC.player.getInventory().selected = previousSlot;
               ((MultiPlayerGameModeAccessor)MC.gameMode).syncSelectedSlot$drug();
               break;
            case Silent:
               MC.getConnection().send(new ServerboundSetCarriedItemPacket(previousSlot));
               break;
            case Alternative:
               swapSlots(InventoryActions.SwapMode.Swap, targetSlot, previousSlot);
         }
      }
   }

   private static void useHotbarItemAndRestore(int slot, int previousSlot) {
      if (MC.player != null) {
         if (MC.player.isUsingItem() && !MC.player.isBlocking()) {
            swapViaHotbar(slot, 45);
            MC.getConnection()
               .send(
                  new ServerboundUseItemPacket(
                     InteractionHand.OFF_HAND,
                     MC.level.getBlockStatePredictionHandler().startPredicting().currentSequence(),
                     MC.player.getYRot(),
                     MC.player.getXRot()
                  )
               );
            swapViaHotbar(slot, 45);
         } else {
            MC.getConnection().send(new ServerboundSetCarriedItemPacket(slot));
            MC.getConnection()
               .send(
                  new ServerboundUseItemPacket(
                     InteractionHand.MAIN_HAND,
                     MC.level.getBlockStatePredictionHandler().startPredicting().currentSequence(),
                     MC.player.getYRot(),
                     MC.player.getXRot()
                  )
               );
            MC.getConnection().send(new ServerboundSetCarriedItemPacket(previousSlot));
         }
      }
   }

   public static int countItems(Item item) {
      if (MC.player == null) {
         return 0;
      } else {
         int count = 0;

         for (ItemStack stack : MC.player.getInventory().getNonEquipmentItems()) {
            if (!stack.isEmpty() && stack.getItem().equals(item)) {
               count += stack.getCount();
            }
         }

         return count;
      }
   }

   public static int findLastItemSlot(Item item, int firstSlot, int lastSlot) {
      for (int slot = lastSlot; slot >= firstSlot; slot--) {
         if (MC.player.getInventory().getItem(slot).getItem() == item) {
            return slot;
         }
      }

      return -1;
   }

   public static void swapViaHotbar(int firstSlot, int secondSlot) {
      if (firstSlot != secondSlot) {
         firstSlot = firstSlot < 9 ? firstSlot + 36 : firstSlot;
         MC.gameMode.handleContainerInput(0, firstSlot, 0, ContainerInput.SWAP, MC.player);
         MC.gameMode.handleContainerInput(0, secondSlot, 0, ContainerInput.SWAP, MC.player);
         MC.gameMode.handleContainerInput(0, firstSlot, 0, ContainerInput.SWAP, MC.player);
      }
   }

   public static void swapInventorySlotWithHotbar(int slot, int hotbarSlot) {
      if (slot != -1 && hotbarSlot != -1) {
         MC.gameMode.handleContainerInput(MC.player.inventoryMenu.containerId, slot, hotbarSlot, ContainerInput.SWAP, MC.player);
         MC.getConnection().send(new ServerboundContainerClosePacket(0));
      }
   }

   public static int findLastItemSlot(Item item) {
      return findLastItemSlot(item, 0, 35);
   }

   public static int findItemSlot(Item item) {
      if (MC != null && MC.player != null) {
         for (int slot = 0; slot < 36; slot++) {
            ItemStack stack = MC.player.getInventory().getItem(slot);
            if (!stack.isEmpty() && stack.getItem() == item) {
               return slot;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static void swapSlots(InventoryActions.SwapMode mode, int firstSlot, int secondSlot) {
      if (firstSlot != -1 && secondSlot != -1) {
         switch (mode) {
            case Pickup:
               MC.gameMode.handleContainerInput(MC.player.containerMenu.containerId, toMenuSlot(firstSlot), 0, ContainerInput.PICKUP, MC.player);
               MC.gameMode.handleContainerInput(MC.player.containerMenu.containerId, toMenuSlot(secondSlot), 0, ContainerInput.PICKUP, MC.player);
               MC.gameMode.handleContainerInput(MC.player.containerMenu.containerId, toMenuSlot(firstSlot), 0, ContainerInput.PICKUP, MC.player);
               break;
            case Swap:
               MC.gameMode.handleContainerInput(MC.player.containerMenu.containerId, firstSlot, secondSlot, ContainerInput.SWAP, MC.player);
         }
      }
   }

   public static void useItem(Item item) {
      if (MC.player != null && MC.gameMode != null) {
         int slot = findItemSlot(item);
         if (slot != -1) {
            int selectedSlot = MC.player.getInventory().selected;
            boolean inHotbar = slot < 9;
            if (inHotbar && slot == selectedSlot) {
               if (MC.player.isUsingItem() && !MC.player.isBlocking()) {
                  MC.getConnection()
                     .send(
                        new ServerboundUseItemPacket(
                           InteractionHand.OFF_HAND,
                           MC.level.getBlockStatePredictionHandler().startPredicting().currentSequence(),
                           MC.player.getYRot(),
                           MC.player.getXRot()
                        )
                     );
               } else {
                  MC.getConnection()
                     .send(
                        new ServerboundUseItemPacket(
                           InteractionHand.MAIN_HAND,
                           MC.level.getBlockStatePredictionHandler().startPredicting().currentSequence(),
                           MC.player.getYRot(),
                           MC.player.getXRot()
                        )
                     );
               }
            } else if (inHotbar) {
               useHotbarItemAndRestore(slot, selectedSlot);
            } else {
               int temporarySlot = selectedSlot % 8 + 1;
               MC.gameMode.handleContainerInput(0, slot, temporarySlot, ContainerInput.SWAP, MC.player);
               useHotbarItemAndRestore(temporarySlot, selectedSlot);
               MC.gameMode.handleContainerInput(0, slot, temporarySlot, ContainerInput.SWAP, MC.player);
            }
         }
      }
   }

   public static boolean isHolding(Item item) {
      return MC.player == null ? false : MC.player.getMainHandItem().is(item) || MC.player.getOffhandItem().is(item);
   }

   public static void swing(InventoryActions.SwingMode mode) {
      switch (mode) {
         case MainHand:
            MC.player.swing(InteractionHand.MAIN_HAND);
            break;
         case OffHand:
            MC.player.swing(InteractionHand.OFF_HAND);
            break;
         case Packet:
            MC.getConnection().send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
      }
   }

   public static int findBestToolSlot(BlockState state, boolean hotbarOnly) {
      if (MC.player == null) {
         return -1;
      } else {
         int bestSlot = -1;
         float bestSpeed = 1.0F;
         int limit = hotbarOnly ? 9 : 36;

         for (int slot = 0; slot < limit; slot++) {
            ItemStack stack = MC.player.getInventory().getItem(slot);
            if (!stack.isEmpty()) {
               float speed = stack.getDestroySpeed(state);
               if (speed > bestSpeed) {
                  bestSpeed = speed;
                  bestSlot = slot;
               }
            }
         }

         return bestSlot;
      }
   }

   public static int findAxeSlot() {
      for (int slot = 0; slot < 45; slot++) {
         ItemStack stack = MC.player.getInventory().getItem(slot);
         if (!stack.isEmpty() && stack.getItem() instanceof AxeItem) {
            return slot;
         }
      }

      return -1;
   }

   private static int getChestplatePriority(ItemStack stack) {
      if (stack.is(Items.NETHERITE_CHESTPLATE)) {
         return 5;
      } else if (stack.is(Items.DIAMOND_CHESTPLATE)) {
         return 4;
      } else if (stack.is(Items.IRON_CHESTPLATE)) {
         return 3;
      } else if (stack.is(Items.CHAINMAIL_CHESTPLATE)) {
         return 2;
      } else if (stack.is(Items.GOLDEN_CHESTPLATE)) {
         return 1;
      } else {
         return stack.is(Items.LEATHER_CHESTPLATE) ? 0 : -1;
      }
   }

   private InventoryActions() {
      throw new UnsupportedOperationException(UTILITY_CONSTRUCTOR_MESSAGE);
   }

   public static enum SwapMode {
      Pickup,
      Swap;
   }

   public static enum SwingMode implements TranslationKeyProvider {
      MainHand("settings.swing.mainhand"),
      OffHand("settings.swing.offhand"),
      Packet("settings.packet"),
      None("settings.none");

      private final String translationKey;

      @Override
      public String getTranslationKey() {
         return this.translationKey;
      }

      private SwingMode(String translationKey) {
         this.translationKey = translationKey;
      }
   }

   public static enum SwitchMode implements TranslationKeyProvider {
      Normal("settings.normal"),
      Silent("settings.switch.silent"),
      Alternative("settings.switch.alternative"),
      None("settings.none");

      private final String translationKey;

      @Override
      public String getTranslationKey() {
         return this.translationKey;
      }

      private SwitchMode(String translationKey) {
         this.translationKey = translationKey;
      }
   }
}
