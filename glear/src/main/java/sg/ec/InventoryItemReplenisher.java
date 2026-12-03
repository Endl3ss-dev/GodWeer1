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
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
public final class InventoryItemReplenisher implements MinecraftAccess {
   private static final Map<LocalPlayer, InventoryItemReplenisher.InventorySlotState> Еы = new IdentityHashMap<>();

   static boolean з(Item var0, int var1) {
      return Ч(var0) >= var1;
   }

   private static boolean Х(Item var0) {
      return var0 == Items.ARROW
         || var0 == Items.COBBLESTONE
         || var0 == Items.DIRT
         || var0 == Items.NETHERRACK
         || var0 == Items.WHEAT_SEEDS
         || var0 == Items.MELON_SEEDS
         || var0 == Items.PUMPKIN_SEEDS
         || var0 == Items.BEETROOT_SEEDS
         || var0 == Items.BONE_MEAL
         || var0 == Items.ANDESITE
         || var0 == Items.GRANITE
         || var0 == Items.DIORITE
         || var0 == Items.STONE;
   }

   private static boolean з(ItemStack var0, int var1) {
      if (!var0.isEmpty() && var1 >= 0 && var1 <= 35) {
         ItemStack var2 = MC.player.getInventory().getItem(var1);
         return !var2.isEmpty() && ItemStack.isSameItem(var2, var0) && ItemStack.isSameItemSameComponents(var2, var0);
      } else {
         return false;
      }
   }

   private static int зс() {
      for (int var0 = 0; var0 < 36; var0++) {
         if (MC.player.getInventory().getItem(var0).isEmpty()) {
            return var0;
         }
      }

      return -1;
   }

   private static int method_410__int(Set<Item> var0) {
      for (int var1 = 0; var1 < 36; var1++) {
         ItemStack var2 = MC.player.getInventory().getItem(var1);
         if (!var2.isEmpty() && var2.isStackable()) {
            for (int var3 = 0; var3 < 36; var3++) {
               if (var1 != var3) {
                  ItemStack var4 = MC.player.getInventory().getItem(var3);
                  if (!var4.isEmpty() && ItemStack.isSameItem(var2, var4) && ItemStack.isSameItemSameComponents(var2, var4)) {
                     return var2.getCount() >= var4.getCount() ? var1 : var3;
                  }
               }
            }
         }
      }

      return -1;
   }

   static void А(LocalPlayer var0) {
      Еы.remove(var0);
   }

   private static int method_36(int var0) {
      if (var0 < 0) {
         return -1;
      } else {
         return var0 < 9 ? 36 + var0 : var0;
      }
   }

   private static int о(ItemStack var0) {
      if (var0.isEmpty()) {
         return -1;
      } else {
         int var1 = -1;
         int var2 = -1;

         for (int var3 = 0; var3 < 36; var3++) {
            ItemStack var4 = MC.player.getInventory().getItem(var3);
            if (!var4.isEmpty() && ItemStack.isSameItem(var4, var0) && ItemStack.isSameItemSameComponents(var4, var0) && var4.getCount() > var2) {
               var2 = var4.getCount();
               var1 = var3;
            }
         }

         return var1;
      }
   }

   static void чю() {
      method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().Ащ = -1;
      method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().ля = false;
      method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().л5 = false;
   }

   private static void method_410__void(Set<Item> var0) {
      var0.add(Items.IRON_SWORD);
      var0.add(Items.LEATHER_HELMET);
      var0.add(Items.LEATHER_CHESTPLATE);
      var0.add(Items.LEATHER_LEGGINGS);
      var0.add(Items.LEATHER_BOOTS);
      var0.add(Items.FLINT_AND_STEEL);
      var0.add(Items.BOW);
      var0.add(Items.SHIELD);
      var0.add(Items.FURNACE);
      var0.add(Items.FLETCHING_TABLE);
      var0.add(Items.CARTOGRAPHY_TABLE);
      var0.add(Items.IRON_INGOT);
   }

   static boolean иФ() {
      return зы() > 0;
   }

   private static InventoryItemReplenisher.InventorySlotState method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm() {
      return Еы.computeIfAbsent(MC.player, var0 -> new InventoryItemReplenisher.InventorySlotState());
   }

   private InventoryItemReplenisher() {
   }

   private static int method_35(Set<Item> var0) {
      int var1 = -1;

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = MC.player.getInventory().getItem(var2);
         if (!var3.isEmpty() && !var0.contains(var3.getItem()) && var3.isStackable() && var3.getCount() == 1) {
            if (Х(var3.getItem())) {
               return var2;
            }

            if (var1 < 0) {
               var1 = var2;
            }
         }
      }

      if (var1 >= 0) {
         return var1;
      } else {
         int var6 = -1;
         int var7 = -1;

         for (int var4 = 0; var4 < 36; var4++) {
            ItemStack var5 = MC.player.getInventory().getItem(var4);
            if (!var5.isEmpty() && !var0.contains(var5.getItem()) && var5.isStackable()) {
               if (Х(var5.getItem())) {
                  return var4;
               }

               if (var5.getCount() > var7) {
                  var7 = var5.getCount();
                  var6 = var4;
               }
            }
         }

         return var6;
      }
   }

   static boolean з(Item... var0) {
      if (MC.player == null) {
         return false;
      } else if (иФ()
         && MC.player.containerMenu.getCarried().isEmpty()
         && !method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().ля
         && !method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().л5) {
         чю();
         return false;
      } else if (MC.player.containerMenu != MC.player.inventoryMenu) {
         MC.player.closeContainer();
         return true;
      } else {
         HashSet var3 = new HashSet<>(Arrays.asList(var0));
         method_410__void(var3);
         ItemStack var2 = MC.player.containerMenu.getCarried();
         if (method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().ля && !var2.isEmpty()) {
            int var4 = method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().Ащ;
            if (var4 < 0 || var4 > 35 || !MC.player.getInventory().getItem(var4).isEmpty()) {
               var4 = зс();
            }

            if (var4 >= 0) {
               InventoryMenuActions.clickInventorySlot(method_36(var4), 0, ContainerInput.PICKUP_ALL);
               method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().Ащ = var4;
               method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().ля = false;
               method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().л5 = true;
               return true;
            }

            method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().ля = false;
            method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().л5 = true;
         }

         if (method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().л5 || !var2.isEmpty() && !method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().ля) {
            var2 = MC.player.containerMenu.getCarried();
            if (var2.isEmpty()) {
               чю();
               return !иФ();
            } else {
               int var8 = method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().Ащ;
               if (var8 >= 0 && var8 <= 35) {
                  ItemStack var5 = MC.player.getInventory().getItem(var8);
                  if (!var5.isEmpty() && !з(var2, var8)) {
                     var8 = -1;
                  }
               } else {
                  var8 = -1;
               }

               if (var8 < 0) {
                  var8 = о(var2);
               }

               if (var8 < 0) {
                  var8 = зс();
               }

               if (var8 < 0) {
                  int var9 = method_36(Math.max(0, method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().Ащ));
                  InventoryMenuActions.clickInventorySlot(var9 >= 0 ? var9 : 36, 1, ContainerInput.THROW);
                  чю();
                  return true;
               } else {
                  InventoryMenuActions.clickInventorySlot(method_36(var8), 0, ContainerInput.PICKUP);
                  if (MC.player.containerMenu.getCarried().isEmpty()) {
                     чю();
                  } else {
                     method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().Ащ = var8;
                     method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().л5 = true;
                  }

                  return true;
               }
            }
         } else {
            int var7 = method_410__int(var3);
            if (var7 >= 0) {
               method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().Ащ = var7;
               InventoryMenuActions.clickInventorySlot(method_36(var7), 0, ContainerInput.PICKUP);
               if (MC.player.containerMenu.getCarried().isEmpty()) {
                  чю();
                  return true;
               } else {
                  method_437__To8AE4cOPbxnzW6Q_C_2BPz4o5GoPqirVju_v1hbmm().ля = true;
                  return true;
               }
            } else {
               int var1;
               if (!иФ() && (var1 = method_35(var3)) >= 0) {
                  InventoryMenuActions.clickInventorySlot(method_36(var1), 1, ContainerInput.THROW);
                  return true;
               } else {
                  чю();
                  return false;
               }
            }
         }
      }
   }

   static int Ч(Item var0) {
      if (MC.player != null && var0 != null) {
         int var1 = 0;

         for (int var2 = 0; var2 < 36; var2++) {
            ItemStack var3 = MC.player.getInventory().getItem(var2);
            if (!var3.isEmpty() && var3.getItem() == var0) {
               var1 += var3.getCount();
            }
         }

         ItemStack var4 = MC.player.getOffhandItem();
         if (!var4.isEmpty() && var4.getItem() == var0) {
            var1 += var4.getCount();
         }

         return var1;
      } else {
         return 0;
      }
   }

   static int зы() {
      if (MC.player == null) {
         return 0;
      } else {
         int var0 = 0;

         for (int var1 = 0; var1 < 36; var1++) {
            if (MC.player.getInventory().getItem(var1).isEmpty()) {
               var0++;
            }
         }

         return var0;
      }
   }

   private static final class InventorySlotState {
      int Ащ = -1;
      boolean ля;
      boolean л5;
   }
}
