package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import org.lwjgl.glfw.GLFW;
import sg.mx.MultiPlayerGameModeAccessor;

public final class InventoryInputHelpers implements MinecraftAccess {
   private static final RateLimitedRotationStrategy Щ = new RateLimitedRotationStrategy();
   private static final double Ннй = 0.5;
   private static final double НнЯ = 0.5;
   private static final double НнЦ = 0.5;

   public static int Ч(Class<? extends Item> var0) {
      for (int var1 = 8; var1 >= 0; var1--) {
         if (var0.isInstance(MC.player.getInventory().getItem(var1).getItem())) {
            return var1;
         }
      }

      return -1;
   }

   public static void пТ(int var0) {
      MC.player.getInventory().setSelectedSlot(var0);
      ((MultiPlayerGameModeAccessor)MC.gameMode).syncSelectedSlot$drug();
   }

   public static void method_427__void(KeyMapping var0) {
      var0.setDown(method_427__boolean(var0));
   }

   public static boolean ЩЮ() {
      int var0 = -1;
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         int var3 = method_38(MC.player.getInventory().getItem(var2));
         if (var3 > var1) {
            var0 = var2;
            var1 = var3;
         }
      }

      if (var0 < 0) {
         return false;
      } else if (var0 < 9) {
         пТ(var0);
         return false;
      } else {
         int var4 = Чч();
         if (var4 >= 0 && MC.player.containerMenu == MC.player.inventoryMenu) {
            MC.gameMode.handleContainerInput(0, var0, var4, ContainerInput.SWAP, MC.player);
            пТ(var4);
            return true;
         } else {
            return true;
         }
      }
   }

   public static void т(BlockPos var0, int var1) {
      double var2 = (double)var0.getX() + 0.5 - MC.player.getX();
      double var4 = (double)var0.getY() + 0.5 - MC.player.getEyeY();
      double var6 = (double)var0.getZ() + 0.5 - MC.player.getZ();
      Щ.setAngles((float)Math.toDegrees(Math.atan2(-var2, var6)), (float)(-Math.toDegrees(Math.atan2(var4, Math.hypot(var2, var6)))));
      DimasikClient.getInstance().getManagers().getRotationRequests().request(Щ, var1, 1);
   }

   private static int Т(Item var0, boolean var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = MC.player.getInventory().getItem(var2);
         if (var3.is(var0) && (!var1 || method_38(var3) == 0)) {
            return var2;
         }
      }

      int var4 = var1 ? method_30(var0) : 必(var0);
      int var5 = Чч();
      if (var4 >= 0 && var5 >= 0 && MC.player.containerMenu == MC.player.inventoryMenu) {
         MC.gameMode.handleContainerInput(0, var4, var5, ContainerInput.SWAP, MC.player);
         return -2;
      } else {
         return -1;
      }
   }

   public static void чВ() {
      DimasikClient.getInstance().getManagers().getRotationRequests().cancel(Щ);
   }

   private InventoryInputHelpers() {
   }

   public static boolean method_427__boolean(KeyMapping var0) {
      Key var1 = InputConstants.getKey(var0.saveString());
      return var1.getType() == Type.MOUSE
         ? GLFW.glfwGetMouseButton(MC.getWindow().handle(), var1.getValue()) == 1
         : InputConstants.isKeyDown(MC.getWindow(), var1.getValue());
   }

   private static int Чч() {
      int var0 = MC.player.getInventory().getSelectedSlot();

      for (int var1 = 0; var1 < 9; var1++) {
         if (var1 != var0 && MC.player.getInventory().getItem(var1).isEmpty()) {
            return var1;
         }
      }

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var2 = MC.player.getInventory().getItem(var3);
         if (var3 != var0
            && method_38(var2) == 0
            && !(var2.getItem() instanceof HoeItem)
            && !var2.is(Items.PLAYER_HEAD)
            && !var2.is(Items.TOTEM_OF_UNDYING)
            && !var2.is(Items.WHEAT_SEEDS)
            && !var2.is(Items.BEETROOT_SEEDS)
            && !var2.is(Items.POTATO)
            && !var2.is(Items.CARROT)) {
            return var3;
         }
      }

      return -1;
   }

   public static int ъ(Item var0) {
      return Т(var0, true);
   }

   public static int Ч8() {
      int var0 = Ч(HoeItem.class);
      if (var0 >= 0) {
         return var0;
      } else {
         for (int var1 = 9; var1 < 36; var1++) {
            if (MC.player.getInventory().getItem(var1).getItem() instanceof HoeItem) {
               return Т(MC.player.getInventory().getItem(var1).getItem(), false);
            }
         }

         return -1;
      }
   }

   public static int method_38(ItemStack var0) {
      return MC.level != null && !var0.isEmpty()
         ? MC.level
            .registryAccess()
            .lookup(Registries.ENCHANTMENT)
            .flatMap(var0x -> var0x.get(Enchantments.FORTUNE))
            .map(var1 -> EnchantmentHelper.getItemEnchantmentLevel(var1, var0))
            .orElse(0)
         : 0;
   }

   public static int method_30(Item var0) {
      for (int var1 = 0; var1 < 36; var1++) {
         ItemStack var2 = MC.player.getInventory().getItem(var1);
         if (var2.is(var0) && method_38(var2) == 0) {
            return var1;
         }
      }

      return -1;
   }

   public static int 必(Item var0) {
      for (int var1 = 35; var1 >= 0; var1--) {
         if (MC.player.getInventory().getItem(var1).is(var0)) {
            return var1;
         }
      }

      return -1;
   }
}
