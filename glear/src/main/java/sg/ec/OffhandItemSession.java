package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.Predicate;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;

public final class OffhandItemSession implements MinecraftAccess {
   private static OffhandItemSession З;
   private final boolean Ею;
   private final boolean Ем;
   private final ActionScheduler actionScheduler = new ActionScheduler();
   private ItemStack а = ItemStack.EMPTY;
   private ItemStack с = ItemStack.EMPTY;
   private Object р;
   private Object Г;
   private Object т;
   private int ЗХ = -1;
   private boolean Еь;
   private boolean Еи;
   private static final String сОр = new String("offhand-restore");

   public void е(ItemStack var1) {
      if (this.Ею && this.а9() && !ItemStack.isSameItemSameComponents(var1, this.с)) {
         this.Р9();
      }
   }

   public static boolean аЧ() {
      return З != null;
   }

   public static OffhandItemSession method_435__HtL7Kc9qyxSPuUto_15op9ro() {
      return new OffhandItemSession(false, true);
   }

   public void Рй() {
      this.Еь = true;
      this.РЪ();
   }

   private void Р9() {
      if (З == this) {
         З = null;
      }

      this.а = this.с = ItemStack.EMPTY;
      this.ЗХ = -1;
      this.р = this.Г = this.т = null;
      this.Еь = this.Еи = false;
   }

   private boolean аП() {
      return MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && MC.getConnection() != null
         && MC.player.containerMenu == MC.player.inventoryMenu
         && MC.player.inventoryMenu.getCarried().isEmpty();
   }

   private void е(int var1, boolean var2) {
      if (this.Ею) {
         this.actionScheduler.ь(40, var1);
         if (!var2) {
            this.actionScheduler.е1();
         }
      } else if (this.Ем) {
         this.actionScheduler.Е(40, var1);
         if (!var2) {
            this.actionScheduler.е1();
         }
      } else if (var2) {
         TrackedInventoryActions.swapWithHotbar(40, var1);
      } else {
         this.actionScheduler.Е(40, var1);
         this.actionScheduler.е1();
      }
   }

   public boolean а9() {
      return this.ЗХ >= 0;
   }

   private boolean с(boolean var1) {
      if (!this.а9()) {
         this.Еь = this.Еи = false;
         return false;
      } else if (!this.аГ()) {
         this.Р9();
         return false;
      } else {
         ItemStack var2 = MC.player.getOffhandItem();
         if (!var2.isEmpty() && !ItemStack.isSameItemSameComponents(var2, this.с)) {
            this.Р9();
            return false;
         } else if (!this.Еь || !this.аП()) {
            return false;
         } else if (this.а.isEmpty() && var2.isEmpty()) {
            this.Р9();
            return false;
         } else {
            int var3 = -1;
            if (this.А(MC.player.inventoryMenu.getSlot(this.ЗХ).getItem())) {
               var3 = this.ЗХ;
            } else {
               for (int var4 = 9; var4 <= 44; var4++) {
                  if (this.А(MC.player.inventoryMenu.getSlot(var4).getItem())) {
                     var3 = var4;
                     break;
                  }
               }
            }

            if (var3 >= 0) {
               this.е(var3, var1);
            }

            this.Р9();
            return var3 >= 0;
         }
      }
   }

   public void Р2() {
      this.Еи = true;
      this.Рй();
   }

   public boolean Р(Predicate<ItemStack> var1) {
      return this.е(var1, false);
   }

   private boolean А(ItemStack var1) {
      return this.а.isEmpty() ? var1.isEmpty() : ItemStack.isSameItemSameComponents(this.а, var1);
   }

   private void РЪ() {
      if (this.Еь && this.Еи && this.а9() && this.аП() && this.аГ()) {
         LocalPlayer var1 = MC.player;
         ClientLevel var2 = MC.level;
         boolean[] var3 = new boolean[]{false};
         this.actionScheduler.З(сОр, () -> {
            if (var1 == MC.player && var2 == MC.level) {
               var3[0] = this.с(true);
            }
         }, () -> {
            if (var3[0] && var1 == MC.player && var2 == MC.level && this.аП()) {
               this.actionScheduler.е1();
            }
         });
      } else {
         this.с(false);
      }
   }

   public boolean е(Predicate<ItemStack> var1, boolean var2) {
      if (З != null && З != this) {
         return false;
      } else if (this.аП() && !this.Еь) {
         if (var1.test(MC.player.getOffhandItem())) {
            return true;
         } else if (this.а9()) {
            this.Рй();
            return false;
         } else {
            for (int var3 = 9; var3 <= 44; var3++) {
               ItemStack var4 = MC.player.inventoryMenu.getSlot(var3).getItem();
               if (var1.test(var4)) {
                  this.а = MC.player.getOffhandItem().copy();
                  this.с = var4.copy();
                  this.ЗХ = var3;
                  this.р = MC.player;
                  this.Г = MC.level;
                  this.т = MC.getConnection();
                  З = this;
                  this.е(var3, var2);
                  if (ItemStack.isSameItemSameComponents(MC.player.getOffhandItem(), this.с)) {
                     return true;
                  }

                  this.Рй();
                  return false;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private boolean аГ() {
      return this.р == MC.player && this.Г == MC.level && this.т == MC.getConnection();
   }

   public OffhandItemSession() {
      this(false);
   }

   public OffhandItemSession(boolean var1) {
      this(var1, false);
   }

   private OffhandItemSession(boolean var1, boolean var2) {
      this.Ею = var1;
      this.Ем = var2;
   }

   public static boolean и(int var0) {
      return З != null && З.Ею && (var0 == 45 || var0 == З.ЗХ);
   }

   static {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> {
         if (З != null) {
            З.РЪ();
         }
      });
   }
}
