package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.block.state.BlockState;

public final class TrackedInventoryActions implements MinecraftAccess {
   private static final String DRAKONID_NAME_FRAGMENT = new String("драконид");
   private static final String UTILITY_CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");
   private static final List<TrackedInventoryActions.SwapSnapshot> swapHistory = new ArrayList<>();
   private static int trackedSelectedSlot = -1;

   private TrackedInventoryActions() {
      throw new UnsupportedOperationException(UTILITY_CONSTRUCTOR_MESSAGE);
   }

   public static int findPotionMenuSlot(Holder<MobEffect> effect) {
      int match = -1;
      if (MC.player != null) {
         for (int slot = 0; slot < MC.player.getInventory().getNonEquipmentItems().size(); slot++) {
            if (((ItemStack)MC.player.getInventory().getNonEquipmentItems().get(slot)).has(DataComponents.POTION_CONTENTS)) {
               PotionContents contents = (PotionContents)((ItemStack)MC.player.getInventory().getNonEquipmentItems().get(slot))
                  .get(DataComponents.POTION_CONTENTS);

               for (MobEffectInstance instance : contents.getAllEffects()) {
                  if (instance.getEffect().equals(effect)) {
                     match = slot;
                     break;
                  }
               }
            }
         }
      }

      if (match != -1 && match < 9) {
         match += 36;
      }

      return match;
   }

   public static ItemStack getStackFromMenuSlot(int slot) {
      if (slot > 36) {
         slot -= 36;
      }

      if (MC.player != null) {
         for (int index = 0; index < MC.player.getInventory().getNonEquipmentItems().size(); index++) {
            if (index == slot) {
               return MC.player.getInventory().getItem(index);
            }
         }
      }

      return null;
   }

   public static void setTrackedSelectedSlot(int slot) {
      trackedSelectedSlot = slot;
   }

   public static int findItemMenuSlot(Item item) {
      int match = -1;
      if (MC.player != null) {
         for (int slot = 0; slot < MC.player.getInventory().getNonEquipmentItems().size(); slot++) {
            if (((ItemStack)MC.player.getInventory().getNonEquipmentItems().get(slot)).getItem().equals(item)) {
               match = slot;
               break;
            }
         }
      }

      if (match != -1 && match < 9) {
         match += 36;
      }

      return match;
   }

   public static void swapWithHotbar(int hotbarOrOffhandSlot, int menuSlot) {
      if (MC.player != null
         && MC.gameMode != null
         && MC.player.isAlive()
         && MC.player.containerMenu == MC.player.inventoryMenu
         && MC.player.inventoryMenu.getCarried().isEmpty()
         && (hotbarOrOffhandSlot == 40 || hotbarOrOffhandSlot >= 0 && hotbarOrOffhandSlot <= 8)
         && menuSlot >= 0
         && menuSlot < MC.player.inventoryMenu.slots.size()) {
         MC.gameMode.handleContainerInput(0, menuSlot, hotbarOrOffhandSlot, ContainerInput.SWAP, MC.player);
         int otherMenuSlot = hotbarOrOffhandSlot == 40 ? 45 : hotbarOrOffhandSlot + 36;
         swapHistory.removeIf(var0x -> var0x.getTimer().hasElapsed(60));
         swapHistory.add(
            new TrackedInventoryActions.SwapSnapshot(
               menuSlot,
               otherMenuSlot,
               MC.player.inventoryMenu.getSlot(menuSlot).getItem().copy(),
               MC.player.inventoryMenu.getSlot(otherMenuSlot).getItem().copy()
            )
         );
      }
   }

   public static void swapAndCloseContainer(int hotbarOrOffhandSlot, int menuSlot) {
      swapWithHotbar(hotbarOrOffhandSlot, menuSlot);
      SilentPacketSender.sendSilently(new ServerboundContainerClosePacket(0));
   }

   public static boolean isHotbarMenuSlot(int slot) {
      return slot >= 36 && slot <= 44;
   }

   public static int findNamedMenuSlot(String name) {
      int match = -1;
      if (MC.player != null) {
         for (int slot = 0; slot < MC.player.getInventory().getNonEquipmentItems().size(); slot++) {
            if (ChatFormatting.stripFormatting(((ItemStack)MC.player.getInventory().getNonEquipmentItems().get(slot)).getHoverName().getString())
               .equalsIgnoreCase(name)) {
               match = slot;
               break;
            }
         }
      }

      if (match != -1 && match < 9) {
         match += 36;
      }

      return match;
   }

   public static int toInventorySlot(int slot) {
      return slot >= 36 ? slot - 36 : slot;
   }

   public static int getAdjacentHotbarSlot() {
      return MC.player.getInventory().selected + 1 > 8 ? MC.player.getInventory().selected - 1 : MC.player.getInventory().selected + 1;
   }

   public static int findItemMenuSlot(Item item, boolean excludeDrakonid) {
      int match = -1;
      if (MC.player != null) {
         for (int slot = 0; slot < MC.player.getInventory().getNonEquipmentItems().size(); slot++) {
            if (((ItemStack)MC.player.getInventory().getNonEquipmentItems().get(slot)).getItem().equals(item)
               && (
                  !((ItemStack)MC.player.getInventory().getNonEquipmentItems().get(slot))
                        .getHoverName()
                        .getString()
                        .toLowerCase(Locale.ROOT)
                        .contains(DRAKONID_NAME_FRAGMENT)
                     || !excludeDrakonid
               )) {
               match = slot;
               break;
            }
         }
      }

      if (match != -1 && match < 9) {
         match += 36;
      }

      return match;
   }

   public static List<TrackedInventoryActions.SwapSnapshot> getSwapHistory() {
      return swapHistory;
   }

   public static void sendOffhandSwap() {
      SilentPacketSender.sendSilently(new ServerboundPlayerActionPacket(Action.SWAP_ITEM_WITH_OFFHAND, new BlockPos(0, 0, 0), Direction.DOWN));
   }

   public static int findBestHotbarToolSlot(BlockState state) {
      int bestSlot = -1;
      ItemStack bestStack = null;

      for (int slot = 0; slot < 9; slot++) {
         ItemStack stack = (ItemStack)MC.player.getInventory().getNonEquipmentItems().get(slot);
         if ((bestStack == null || bestStack.getDestroySpeed(state) < stack.getDestroySpeed(state)) && stack.getDestroySpeed(state) > 1.0F) {
            bestStack = stack;
            bestSlot = slot;
         }
      }

      return bestSlot;
   }

   public static int findAxeMenuSlot() {
      int match = -1;
      if (MC.player != null) {
         for (int slot = 0; slot < MC.player.getInventory().getNonEquipmentItems().size(); slot++) {
            if (((ItemStack)MC.player.getInventory().getNonEquipmentItems().get(slot)).getItem() instanceof AxeItem) {
               match = slot;
               break;
            }
         }
      }

      if (match != -1 && match < 9) {
         match += 36;
      }

      return match;
   }

   public static void sendSelectedSlot(int slot) {
      if (slot != trackedSelectedSlot && slot >= 0 && slot <= 9) {
         trackedSelectedSlot = slot;
         MC.player.connection.send(new ServerboundSetCarriedItemPacket(trackedSelectedSlot));
      }
   }

   public static class SwapSnapshot {
      private final int firstSlot;
      private final int secondSlot;
      private final ItemStack firstStack;
      private final ItemStack secondStack;
      private final PlayerTickTimer timer = new PlayerTickTimer();

      public ItemStack getSecondStack() {
         return this.secondStack;
      }

      public SwapSnapshot(int firstSlot, int secondSlot, ItemStack firstStack, ItemStack secondStack) {
         this.firstSlot = firstSlot;
         this.secondSlot = secondSlot;
         this.firstStack = firstStack;
         this.secondStack = secondStack;
      }

      public ItemStack getFirstStack() {
         return this.firstStack;
      }

      public int getSecondSlot() {
         return this.secondSlot;
      }

      public int getFirstSlot() {
         return this.firstSlot;
      }

      public PlayerTickTimer getTimer() {
         return this.timer;
      }
   }
}
