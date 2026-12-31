package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import dimasik.script.api.ContainerView;
import dimasik.script.api.Item;
import dimasik.script.api.ItemDetails;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.state.BlockState;
public final class ScriptInventoryAccess {
   private static AbstractContainerMenu observedContainer;
   private static boolean transferring;
   private static final String NAMESPACED_ID_PATTERN = new String("[a-z0-9_.-]+:[a-z0-9_./-]+");
   private static final String INVALID_ID_MESSAGE = new String("Use a namespaced item/block ID");
   private static final String INVALID_SLOT_MESSAGE = new String("Inventory slot must be non-negative");
   private static final float INITIAL_TOOL_SPEED = -1.0F;
   private static final String EFFICIENCY_ID = new String("minecraft:efficiency");
   private static final String INVALID_TRANSFER_COUNT_MESSAGE = new String("Transfer count must be 1..64");
   private static final String INVENTORY_TITLE = new String("Inventory");
   private static final String ACTION_REQUIRED_MESSAGE = new String("Container action is required");
   private static final String PICKUP_ACTION = new String("pickup");
   private static final String QUICK_MOVE_ACTION = new String("quick_move");
   private static final String SWAP_ACTION = new String("swap");
   private static final String THROW_ACTION = new String("throw");
   private static final String PICKUP_ALL_ACTION = new String("pickup_all");
   private static final String INVALID_ACTION_MESSAGE = new String("Action: pickup, quick_move, swap, throw or pickup_all");
   private static final String INVALID_BUTTON_MESSAGE = new String("Invalid button for container action");

   static ContainerView findObservedContainer(String title) {
      LocalPlayer player = Minecraft.getInstance().player;
      if (player != null && player.containerMenu == observedContainer && player.containerMenu != player.inventoryMenu) {
         if (Minecraft.getInstance().gui.screen() instanceof AbstractContainerScreen screen && screen.getMenu() == observedContainer) {
            ContainerView container = containerView();
            return !title.isEmpty() && !container.title().equals(title) ? null : container;
         }

         return null;
      } else {
         return null;
      }
   }

   private static Item itemView(int slot, ItemStack stack) {
      return new Item(
         slot,
         BuiltInRegistries.ITEM.getKey(stack.getItem()).toString(),
         stack.getHoverName().getString(),
         stack.getCount(),
         stack.getDamageValue(),
         stack.getMaxDamage()
      );
   }

   static boolean clickSlot(int containerId, int slot, int button, String action) {
      if (action == null) {
         throw new IllegalArgumentException(ACTION_REQUIRED_MESSAGE);
      } else {
         String actionName = action.toLowerCase(Locale.ROOT);

         ContainerInput input = switch (actionName) {
            case "pickup" -> ContainerInput.PICKUP;
            case "quick_move" -> ContainerInput.QUICK_MOVE;
            case "swap" -> ContainerInput.SWAP;
            case "throw" -> ContainerInput.THROW;
            case "pickup_all" -> ContainerInput.PICKUP_ALL;
            default -> throw new IllegalArgumentException(INVALID_ACTION_MESSAGE);
         };
         boolean validButton = input == ContainerInput.SWAP ? button >= 0 && button <= 8 || button == 40 : button == 0 || button == 1;
         if (!validButton) {
            throw new IllegalArgumentException(INVALID_BUTTON_MESSAGE);
         } else {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.player != null && minecraft.gameMode != null) {
               AbstractContainerMenu menu = minecraft.player.containerMenu;
               if (menu.containerId != containerId || slot < 0 || slot >= menu.slots.size()) {
                  return false;
               } else if (minecraft.gui.screen() != null && !(minecraft.gui.screen() instanceof AbstractContainerScreen)) {
                  return false;
               } else {
                  if (minecraft.gui.screen() instanceof AbstractContainerScreen screen && screen.getMenu() != menu) {
                     return false;
                  }

                  minecraft.gameMode.handleContainerInput(menu.containerId, slot, button, input, minecraft.player);
                  return true;
               }
            } else {
               return false;
            }
         }
      }
   }

   private static Map<String, Integer> enchantmentLevels(ItemEnchantments enchantments) {
      LinkedHashMap levels = new LinkedHashMap();

      for (Entry entry : enchantments.entrySet()) {
         levels.put(((Holder)entry.getKey()).getRegisteredName(), Integer.valueOf(entry.getIntValue()));
      }

      return levels;
   }

   static int countItems(String itemType) {
      return findItems(itemType).stream().mapToInt(Item::count).sum();
   }

   static void onContainerContentsReceived(int containerId) {
      LocalPlayer player = Minecraft.getInstance().player;
      if (player != null && player.containerMenu.containerId == containerId) {
         observedContainer = player.containerMenu;
      }
   }

   static boolean selectBestTool(int x, int y, int z) {
      if (Minecraft.getInstance().gui.screen() != null) {
         return false;
      } else {
         int slot = bestTool(x, y, z, true);
         return slot >= 0 && ScriptGameAccess.selectSlot(slot);
      }
   }

   static List<Item> findItems(String itemType) {
      validateNamespacedId(itemType);
      return ScriptGameAccess.inventory().stream().filter(item -> item.count() > 0 && item.type().equals(itemType)).toList();
   }

   static int bestTool(int x, int y, int z, boolean hotbarOnly) {
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.player != null && ScriptGameAccess.blockView(x, y, z).loaded()) {
         BlockState state = minecraft.level.getBlockState(new BlockPos(x, y, z));
         if (!state.isAir() && !(state.getDestroySpeed(minecraft.level, new BlockPos(x, y, z)) < 0.0F)) {
            Inventory inventory = minecraft.player.getInventory();
            int bestSlot = -1;
            float bestSpeed = -1.0F;
            boolean bestCanHarvest = false;

            for (int slot = 0; slot < (hotbarOnly ? 9 : 36); slot++) {
               ItemStack stack = inventory.getItem(slot);
               if (!stack.isEmpty() && !stack.isBroken()) {
                  boolean canHarvest = !state.requiresCorrectToolForDrops() || stack.isCorrectToolForDrops(state);
                  float speed = stack.getDestroySpeed(state);
                  int efficiencyLevel = 0;

                  for (Entry enchantment : stack.getEnchantments().entrySet()) {
                     if (((Holder)enchantment.getKey()).getRegisteredName().equals(EFFICIENCY_ID)) {
                        efficiencyLevel = enchantment.getIntValue();
                     }
                  }

                  if (speed > 1.0F && efficiencyLevel > 0) {
                     speed += (float)efficiencyLevel * (float)efficiencyLevel + 1.0F;
                  }

                  if (bestSlot < 0
                     || canHarvest && !bestCanHarvest
                     || canHarvest == bestCanHarvest && (speed > bestSpeed || speed == bestSpeed && slot == inventory.getSelectedSlot())) {
                     bestSlot = slot;
                     bestCanHarvest = canHarvest;
                     bestSpeed = speed;
                  }
               }
            }

            return bestSlot;
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   static ItemDetails itemDetails(int slot) {
      if (slot < 0) {
         throw new IllegalArgumentException(INVALID_SLOT_MESSAGE);
      } else {
         LocalPlayer player = Minecraft.getInstance().player;
         if (player != null && slot < player.getInventory().getContainerSize()) {
            ItemStack stack = player.getInventory().getItem(slot);
            return new ItemDetails(
               true,
               itemView(slot, stack),
               stack.isDamageableItem() ? Math.max(0, stack.getMaxDamage() - stack.getDamageValue()) : -1,
               enchantmentLevels(stack.getEnchantments()),
               enchantmentLevels((ItemEnchantments)stack.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY))
            );
         } else {
            return new ItemDetails(false, itemView(slot, ItemStack.EMPTY), -1, Map.of(), Map.of());
         }
      }
   }

   static int transferItems(int containerId, int sourceSlot, int targetSlot, int count) {
      if (count >= 1 && count <= 64) {
         Minecraft minecraft = Minecraft.getInstance();
         if (!transferring && minecraft.player != null && minecraft.gameMode != null && sourceSlot != targetSlot) {
            AbstractContainerMenu menu = minecraft.player.containerMenu;
            if (menu.containerId == containerId
               && sourceSlot >= 0
               && targetSlot >= 0
               && sourceSlot < menu.slots.size()
               && targetSlot < menu.slots.size()
               && menu.getCarried().isEmpty()) {
               if (minecraft.gui.screen() instanceof AbstractContainerScreen screen && screen.getMenu() == menu) {
                  Slot source = menu.getSlot(sourceSlot);
                  Slot target = menu.getSlot(targetSlot);
                  ItemStack sourceBefore = source.getItem().copy();
                  ItemStack targetBefore = target.getItem().copy();
                  if (source.getClass() == Slot.class
                     && target.getClass() == Slot.class
                     && !sourceBefore.isEmpty()
                     && source.isActive()
                     && target.isActive()
                     && source.mayPickup(minecraft.player)
                     && source.mayPlace(sourceBefore)
                     && target.mayPlace(sourceBefore)
                     && !sourceBefore.has(DataComponents.BUNDLE_CONTENTS)
                     && !targetBefore.has(DataComponents.BUNDLE_CONTENTS)
                     && (targetBefore.isEmpty() || ItemStack.isSameItemSameComponents(sourceBefore, targetBefore))) {
                     int transferCount = Math.min(count, Math.min(sourceBefore.getCount(), target.getMaxStackSize(sourceBefore) - targetBefore.getCount()));
                     if (transferCount <= 0) {
                        return 0;
                     }

                     transferring = true;

                     try {
                        minecraft.gameMode.handleContainerInput(containerId, sourceSlot, 0, ContainerInput.PICKUP, minecraft.player);
                        if (!ItemStack.matches(menu.getCarried(), sourceBefore)) {
                           return 0;
                        }

                        if (transferCount == sourceBefore.getCount()) {
                           minecraft.gameMode.handleContainerInput(containerId, targetSlot, 0, ContainerInput.PICKUP, minecraft.player);
                        } else {
                           for (int placedCount = 0;
                              placedCount < transferCount && minecraft.player.containerMenu == menu && !menu.getCarried().isEmpty();
                              placedCount++
                           ) {
                              minecraft.gameMode.handleContainerInput(containerId, targetSlot, 1, ContainerInput.PICKUP, minecraft.player);
                           }
                        }
                     } finally {
                        try {
                           if (minecraft.player != null
                              && minecraft.gameMode != null
                              && minecraft.player.containerMenu == menu
                              && !menu.getCarried().isEmpty()
                              && ItemStack.isSameItemSameComponents(menu.getCarried(), sourceBefore)
                              && (source.getItem().isEmpty() || ItemStack.isSameItemSameComponents(source.getItem(), sourceBefore))) {
                              minecraft.gameMode.handleContainerInput(containerId, sourceSlot, 0, ContainerInput.PICKUP, minecraft.player);
                           }
                        } finally {
                           transferring = false;
                        }
                     }

                     ItemStack targetAfter = target.getItem();
                     return ItemStack.isSameItemSameComponents(targetAfter, sourceBefore)
                        ? Math.max(0, Math.min(transferCount, targetAfter.getCount() - targetBefore.getCount()))
                        : 0;
                  }

                  return 0;
               }

               return 0;
            } else {
               return 0;
            }
         } else {
            return 0;
         }
      } else {
         throw new IllegalArgumentException(INVALID_TRANSFER_COUNT_MESSAGE);
      }
   }

   static void validateNamespacedId(String identifier) {
      if (identifier == null || !identifier.matches(NAMESPACED_ID_PATTERN)) {
         throw new IllegalArgumentException(INVALID_ID_MESSAGE);
      }
   }

   static ContainerView containerView() {
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.player == null) {
         return new ContainerView(false, false, -1, "", List.of(), itemView(-1, ItemStack.EMPTY));
      } else {
         AbstractContainerMenu menu = minecraft.player.containerMenu;
         ArrayList items = new ArrayList();

         for (int slot = 0; slot < menu.slots.size(); slot++) {
            items.add(itemView(slot, menu.getSlot(slot).getItem()));
         }

         String title = minecraft.gui.screen() instanceof AbstractContainerScreen screen ? screen.getTitle().getString() : INVENTORY_TITLE;
         return new ContainerView(true, menu != minecraft.player.inventoryMenu, menu.containerId, title, items, itemView(-1, menu.getCarried()));
      }
   }

   static boolean closeContainer(int containerId) {
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.player != null
         && minecraft.player.containerMenu.containerId == containerId
         && minecraft.gui.screen() instanceof AbstractContainerScreen screen
         && screen.getMenu() == minecraft.player.containerMenu) {
         minecraft.player.closeContainer();
         return true;
      } else {
         return false;
      }
   }

   static void discardStaleContainer() {
      LocalPlayer player = Minecraft.getInstance().player;
      if (player == null || player.containerMenu != observedContainer) {
         observedContainer = null;
      }
   }

   static List<Item> findContainerItems(int containerId, String itemType, boolean playerInventory) {
      validateNamespacedId(itemType);
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.player != null && minecraft.player.containerMenu.containerId == containerId) {
         AbstractContainerMenu menu = minecraft.player.containerMenu;
         ArrayList items = new ArrayList();

         for (int slotIndex = 0; slotIndex < menu.slots.size(); slotIndex++) {
            Slot slot = menu.getSlot(slotIndex);
            Item item = itemView(slotIndex, slot.getItem());
            if (slot.container == minecraft.player.getInventory() == playerInventory && item.count() > 0 && item.type().equals(itemType)) {
               items.add(item);
            }
         }

         return List.copyOf(items);
      } else {
         return List.of();
      }
   }
}
