package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.AbstractSkullBlock;
public final class BlockFlyItemSession implements MinecraftAccess {
   private final ActionScheduler actionScheduler = new ActionScheduler();
   private Object Ъ;
   private Object й;
   private Object Я;
   private int ПД = -1;
   private int ПШ = -1;
   private int ПР = -1;
   private ItemStack з = ItemStack.EMPTY;
   private ItemStack р = ItemStack.EMPTY;
   private boolean ая;
   private boolean а5;
   private static final String ЩИР = new String("§.");
   private static final String ЩИз = new String("шар");
   private static final String ЩИр = new String("сфер");
   private static final String ЩИГ = new String("blockfly-equip");
   private static final String ЩИт = new String("blockfly-restore");

   private void юж() {
      this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().clear();
      this.Ъ = this.й = this.Я = null;
      this.ПД = this.ПШ = this.ПР = -1;
      this.з = this.р = ItemStack.EMPTY;
      this.ая = this.а5 = false;
   }

   private void ел(int var1) {
      MC.player.getInventory().selected = var1;
      MC.gameMode.ensureHasSentCarriedItem();
   }

   static boolean l(ItemStack var0) {
      if (var0.isEmpty() || var0.is(Items.PLAYER_HEAD) || !(var0.getItem() instanceof BlockItem var1)) {
         return false;
      } else if (!(var1.getBlock() instanceof AbstractSkullBlock)) {
         return true;
      } else {
         String var3 = var0.getHoverName().getString().replaceAll(ЩИР, "").toLowerCase(Locale.ROOT);
         return !var3.contains(ЩИз) && !var3.contains(ЩИр);
      }
   }

   private boolean Ув() {
      return MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && MC.getConnection() != null
         && MC.player.isAlive()
         && MC.gui.screen() == null
         && MC.player.containerMenu == MC.player.inventoryMenu
         && MC.player.inventoryMenu.getCarried().isEmpty();
   }

   int лД() {
      if (MC.player == null) {
         return -1;
      } else if (l(MC.player.getOffhandItem())) {
         return 40;
      } else if (l(MC.player.getMainHandItem())) {
         return MC.player.getInventory().selected;
      } else {
         int var1 = -1;

         for (int var2 = 0; var2 < 36; var2++) {
            ItemStack var3 = MC.player.getInventory().getItem(var2);
            if (l(var3)) {
               if (((BlockItem)var3.getItem()).getBlock().defaultBlockState().isSolid()) {
                  return var2;
               }

               if (var1 == -1) {
                  var1 = var2;
               }
            }
         }

         return var1;
      }
   }

   private void юЧ() {
      if (this.Ъ == null || this.У衣() && MC.player != null && MC.player.isAlive()) {
         if (this.а5 && !this.ая && this.Ув()) {
            this.ая = true;
            this.actionScheduler.З(ЩИт, 1, () -> this.ая = false, new Runnable[]{() -> {
               if (this.У衣() && this.Ув()) {
                  if (this.ПШ >= 0) {
                     ItemStack var1 = MC.player.getInventory().getItem(this.ПШ);
                     ItemStack var2 = MC.player.getInventory().getItem(this.ПР);
                     if (ItemStack.matches(var1, this.з) && (var2.isEmpty() || ItemStack.isSameItemSameComponents(var2, this.р))) {
                        this.actionScheduler.Е(this.ПР, this.ПШ);
                        this.actionScheduler.е1();
                     }
                  }

                  if (this.ПД >= 0) {
                     this.ел(this.ПД);
                  }

                  this.ПШ = this.ПР = this.ПД = -1;
                  this.з = this.р = ItemStack.EMPTY;
                  this.а5 = false;
               }
            }});
         }
      } else {
         this.юж();
      }
   }

   boolean УЙ() {
      return this.ая || this.а5;
   }

   BlockFlyItemSession() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1 -> this.юЧ());
   }

   private boolean У衣() {
      return this.Ъ == MC.player && this.й == MC.level && this.Я == MC.getConnection();
   }

   void юь() {
      this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().clear();
      this.ая = false;
      this.а5 = this.ПД >= 0 || this.ПШ >= 0;
   }

   boolean УЭ() {
      if (this.Ъ != null && !this.У衣()) {
         this.юж();
      }

      if (!this.Ув() || this.УЙ()) {
         return false;
      } else if (l(MC.player.getOffhandItem()) || l(MC.player.getMainHandItem())) {
         return true;
      } else if (this.ПШ >= 0) {
         this.юь();
         return false;
      } else {
         int var1 = this.лД();
         if (var1 < 0) {
            return false;
         } else {
            this.Ъ = MC.player;
            this.й = MC.level;
            this.Я = MC.getConnection();
            if (var1 < 9) {
               this.ю6();
               this.ел(var1);
               return true;
            } else {
               int var2 = this.actionScheduler.Яе();
               this.ая = true;
               this.actionScheduler.З(ЩИГ, 1, () -> this.ая = false, new Runnable[]{() -> {
                  if (this.У衣() && this.Ув() && !this.а5 && l(MC.player.getInventory().getItem(var1))) {
                     this.ю6();
                     this.з = MC.player.getInventory().getItem(var2).copy();
                     this.р = MC.player.getInventory().getItem(var1).copy();
                     this.ПШ = var1;
                     this.ПР = var2;
                     this.actionScheduler.Е(var2, var1);
                     this.actionScheduler.е1();
                     this.ел(var2);
                  }
               }});
               return false;
            }
         }
      }
   }

   private void ю6() {
      if (this.ПД == -1) {
         this.ПД = MC.player.getInventory().selected;
      }
   }
}
