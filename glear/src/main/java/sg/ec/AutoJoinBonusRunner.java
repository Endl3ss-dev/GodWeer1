package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Locale;
import java.util.function.BiConsumer;
import java.util.function.IntSupplier;
import java.util.regex.Pattern;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public final class AutoJoinBonusRunner implements MinecraftAccess {
   private static final String ъ6 = "выбор сервера";
   private static final int т西 = 0;
   private final IntSupplier field_417__IntSupplier_c4z8ec;
   private final BiConsumer<String, Boolean> Щ;
   private final Runnable O;
   private final Deque<Integer> П = new ArrayDeque<>();
   private AutoJoinBonusRunner.JoinPhase field_417__sxwEacHVfXEcYbdl_XO7mcOSNhrQ2EiqB_19xyece = AutoJoinBonusRunner.JoinPhase.IDLE;
   private int тК;
   private int т弟;
   private Vec3 Еи;
   private static final String аЫ_ = new String("добро пожаловать на сервер");
   private static final String аЫ0 = new String("Зашёл на гриф.");
   private static final String аЫу = new String("получили бонус");
   private static final String аЫI = new String("Бонус получен.");
   private static final String аЫы = new String("rtp safe");
   private static final String аЫш = new String("/rtp safe");
   private static final String аЫц = new String("bonus");
   private static final String а诶Е = new String("/bonus");
   private static final String а诶З = new String("spawn");
   private static final String а诶Н = new String("/spawn");
   private static final String а诶Щ = new String("Готово, выключаюсь.");
   private static final String а诶а = new String("выбор сервера");
   private static final String а诶с = new String("Не нашёл в хотбаре предмет «Выбор сервера».");
   private static final String а诶х = new String("Меню выбора сервера не открывается.");
   private static final String а诶必 = new String("выбор сервера");
   private static final String а诶П = new String("Похоже, я уже на грифе.");
   private static final String а诶ф = new String("Не получилось зайти на гриф.");
   private static final double а诶л = 900.0;
   private static final String а诶Д = new String("Не дождался телепорта, выбрасываю вещи тут.");
   private static final String а诶Ш = new String("Вещи выброшены.");
   private static final String а诶Р = new String("Меню /bonus не открылось.");
   private static final String а诶з = new String("Посередине меню /bonus пусто.");
   private static final String а诶р = new String("недоступ");
   private static final String а诶Г = new String("Бонус недоступен (уже получен).");
   private static final String а诶т = new String("Забираю бонус.");
   private static final String а诶А = new String("выбор сервера");

   public void method_38_39() {
      if (this.field_417__sxwEacHVfXEcYbdl_XO7mcOSNhrQ2EiqB_19xyece != AutoJoinBonusRunner.JoinPhase.IDLE
         && MC.player != null
         && MC.gameMode != null
         && MC.getConnection() != null) {
         this.тК++;
         switch (this.field_417__sxwEacHVfXEcYbdl_XO7mcOSNhrQ2EiqB_19xyece) {
            case OPEN_SELECTOR:
               this.method_38_448();
               break;
            case PICK_SERVER:
               this.Но();
               break;
            case WAIT_GRIEF:
               this.НФ();
               break;
            case RTP:
               if (this.тК >= 40) {
                  this.Еи = MC.player.position();
                  MC.getConnection().sendCommand(аЫы);
                  this.Щ.accept(аЫш, false);
                  this.Ф(AutoJoinBonusRunner.JoinPhase.WAIT_RTP);
               }
               break;
            case WAIT_RTP:
               this.Н_();
               break;
            case DROP:
               this.Не();
               break;
            case BONUS_OPEN:
               if (this.тК >= 20) {
                  MC.getConnection().sendCommand(аЫц);
                  this.Щ.accept(а诶Е, false);
                  this.Ф(AutoJoinBonusRunner.JoinPhase.BONUS_CLICK);
               }
               break;
            case BONUS_CLICK:
               this.Н1();
               break;
            case BONUS_WAIT:
               if (this.тК >= 40) {
                  if (MC.gui.screen() instanceof AbstractContainerScreen) {
                     MC.player.closeContainer();
                  }

                  this.Ф(AutoJoinBonusRunner.JoinPhase.SPAWN);
               }
               break;
            case SPAWN:
               if (this.тК >= 20) {
                  MC.getConnection().sendCommand(а诶З);
                  this.Щ.accept(а诶Н, false);
                  this.Ф(AutoJoinBonusRunner.JoinPhase.FINISH);
               }
               break;
            case FINISH:
               if (this.тК >= 60) {
                  this.field_417__sxwEacHVfXEcYbdl_XO7mcOSNhrQ2EiqB_19xyece = AutoJoinBonusRunner.JoinPhase.IDLE;
                  this.Щ.accept(а诶Щ, false);
                  this.O.run();
               }
         }
      }
   }

   public void method_38_416() {
      this.т弟 = 0;
      this.П.clear();
      this.Ф(AutoJoinBonusRunner.JoinPhase.OPEN_SELECTOR);
      this.Щ.accept("Захожу на гриф №" + this.field_417__IntSupplier_c4z8ec.getAsInt() + "...", false);
   }

   private void ФР(String var1) {
      this.field_417__sxwEacHVfXEcYbdl_XO7mcOSNhrQ2EiqB_19xyece = AutoJoinBonusRunner.JoinPhase.IDLE;
      this.Щ.accept(var1, true);
   }

   private void Но() {
      if (!this.о弟(а诶必)) {
         if (this.тК > 60) {
            this.Ф(AutoJoinBonusRunner.JoinPhase.OPEN_SELECTOR);
         }
      } else if (this.тК >= 10) {
         AbstractContainerMenu var1 = MC.player.containerMenu;
         int var2 = Ф(var1, this.field_417__IntSupplier_c4z8ec.getAsInt());
         if (var2 < 0) {
            if (this.тК > 60) {
               this.ФР("Не нашёл гриф №" + this.field_417__IntSupplier_c4z8ec.getAsInt() + " в меню.");
            }
         } else {
            MC.gameMode.handleContainerInput(var1.containerId, var2, 0, ContainerInput.PICKUP, MC.player);
            this.Ф(AutoJoinBonusRunner.JoinPhase.WAIT_GRIEF);
         }
      }
   }

   private void method_38_448() {
      if (this.тК >= 30) {
         if (this.о弟(а诶а)) {
            this.Ф(AutoJoinBonusRunner.JoinPhase.PICK_SERVER);
         } else if (this.тК % 60 == 30) {
            int var1 = this._В();
            if (var1 < 0) {
               this.ФР(а诶с);
            } else if (++this.т弟 > 5) {
               this.ФР(а诶х);
            } else {
               MC.player.getInventory().setSelectedSlot(var1);
               MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
            }
         }
      }
   }

   public void Фй(String var1) {
      if (this.field_417__sxwEacHVfXEcYbdl_XO7mcOSNhrQ2EiqB_19xyece == AutoJoinBonusRunner.JoinPhase.WAIT_GRIEF && var1.contains(аЫ_)) {
         this.Щ.accept(аЫ0, false);
         this.Ф(AutoJoinBonusRunner.JoinPhase.RTP);
      } else if ((
            this.field_417__sxwEacHVfXEcYbdl_XO7mcOSNhrQ2EiqB_19xyece == AutoJoinBonusRunner.JoinPhase.BONUS_CLICK
               || this.field_417__sxwEacHVfXEcYbdl_XO7mcOSNhrQ2EiqB_19xyece == AutoJoinBonusRunner.JoinPhase.BONUS_WAIT
         )
         && var1.contains(аЫу)) {
         this.Щ.accept(аЫI, false);
         if (MC.player != null && MC.gui.screen() instanceof AbstractContainerScreen) {
            MC.player.closeContainer();
         }

         this.Ф(AutoJoinBonusRunner.JoinPhase.SPAWN);
      }
   }

   private void Н1() {
      if (MC.gui.screen() instanceof AbstractContainerScreen && MC.player.containerMenu != MC.player.inventoryMenu) {
         if (this.тК >= 15) {
            AbstractContainerMenu var1 = MC.player.containerMenu;
            int var2 = var1.slots.size() - 36;
            if (var2 > 0) {
               int var3 = var2 / 2;
               ItemStack var4 = var1.getSlot(var3).getItem();
               String var5 = var4.getHoverName().getString().toLowerCase(Locale.ROOT);
               if (var4.isEmpty()) {
                  if (this.тК > 60) {
                     this.Щ.accept(а诶з, true);
                     this.Ф(AutoJoinBonusRunner.JoinPhase.BONUS_WAIT);
                  }
               } else {
                  if (var5.contains(а诶р)) {
                     this.Щ.accept(а诶Г, true);
                  } else {
                     MC.gameMode.handleContainerInput(var1.containerId, var3, 0, ContainerInput.PICKUP, MC.player);
                     this.Щ.accept(а诶т, false);
                  }

                  this.Ф(AutoJoinBonusRunner.JoinPhase.BONUS_WAIT);
               }
            }
         }
      } else if (this.тК > 200) {
         if (++this.т弟 > 7) {
            this.Щ.accept(а诶Р, true);
            this.Ф(AutoJoinBonusRunner.JoinPhase.SPAWN);
         } else {
            this.Ф(AutoJoinBonusRunner.JoinPhase.BONUS_OPEN);
         }
      }
   }

   private boolean о弟(String var1) {
      if (MC.gui.screen() instanceof AbstractContainerScreen var2 && var2.getTitle().getString().toLowerCase(Locale.ROOT).contains(var1)) {
         return true;
      }

      return false;
   }

   private void Не() {
      if (this.тК == 1) {
         if (MC.gui.screen() instanceof AbstractContainerScreen) {
            MC.player.closeContainer();
         }

         this.П.clear();
         InventoryMenu var5 = MC.player.inventoryMenu;
         Inventory var6 = MC.player.getInventory();

         for (Slot var4 : var5.slots) {
            if (var4.container == var6 && var4.hasItem()) {
               this.П.addLast(var4.index);
            }
         }
      } else {
         InventoryMenu var1 = MC.player.inventoryMenu;

         for (int var2 = 0; var2 < 4 && !this.П.isEmpty(); var2++) {
            int var3 = this.П.removeFirst();
            if (var1.getSlot(var3).hasItem()) {
               MC.gameMode.handleContainerInput(var1.containerId, var3, 1, ContainerInput.THROW, MC.player);
            }
         }

         if (this.П.isEmpty()) {
            this.Щ.accept(а诶Ш, false);
            this.Ф(AutoJoinBonusRunner.JoinPhase.BONUS_OPEN);
         }
      }
   }

   private void НФ() {
      if (this.тК >= 300) {
         if (this._В() < 0) {
            this.Щ.accept(а诶П, false);
            this.Ф(AutoJoinBonusRunner.JoinPhase.RTP);
         } else if (++this.т弟 > 5) {
            this.ФР(а诶ф);
         } else {
            if (MC.gui.screen() instanceof AbstractContainerScreen) {
               MC.player.closeContainer();
            }

            this.Ф(AutoJoinBonusRunner.JoinPhase.OPEN_SELECTOR);
         }
      }
   }

   private int _В() {
      Inventory var1 = MC.player.getInventory();

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var1.getItem(var2);
         if (!var3.isEmpty() && var3.getHoverName().getString().toLowerCase(Locale.ROOT).contains(а诶А)) {
            return var2;
         }
      }

      return -1;
   }

   private static int Ф(AbstractContainerMenu var0, int var1) {
      int var2 = var0.slots.size() - 36;
      Pattern var3 = Pattern.compile("№\\s*" + var1 + "(?!\\d)");
      int var4 = 0;
      int var5 = -1;

      for (int var6 = 0; var6 < var2; var6++) {
         ItemStack var7 = var0.getSlot(var6).getItem();
         if (!var7.isEmpty()) {
            String var8 = var7.getHoverName().getString();
            if (var3.matcher(var8).find()) {
               return var6;
            }

            if (var7.is(Items.GRASS_BLOCK)) {
               if (++var4 == var1) {
                  var5 = var6;
               }
            }
         }
      }

      return var5;
   }

   public void method_38_33() {
      this.field_417__sxwEacHVfXEcYbdl_XO7mcOSNhrQ2EiqB_19xyece = AutoJoinBonusRunner.JoinPhase.IDLE;
      this.П.clear();
   }

   public AutoJoinBonusRunner(IntSupplier var1, BiConsumer<String, Boolean> var2, Runnable var3) {
      this.field_417__IntSupplier_c4z8ec = var1;
      this.Щ = var2;
      this.O = var3;
   }

   private void Ф(AutoJoinBonusRunner.JoinPhase var1) {
      if (var1 == AutoJoinBonusRunner.JoinPhase.RTP
         || var1 == AutoJoinBonusRunner.JoinPhase.BONUS_OPEN && this.field_417__sxwEacHVfXEcYbdl_XO7mcOSNhrQ2EiqB_19xyece == AutoJoinBonusRunner.JoinPhase.DROP
         )
       {
         this.т弟 = 0;
      }

      this.field_417__sxwEacHVfXEcYbdl_XO7mcOSNhrQ2EiqB_19xyece = var1;
      this.тК = 0;
   }

   private void Н_() {
      if (this.Еи != null && MC.player.position().distanceToSqr(this.Еи) > 900.0) {
         if (this.тК >= 20) {
            this.Ф(AutoJoinBonusRunner.JoinPhase.DROP);
         }
      } else if (this.тК > 400) {
         this.Щ.accept(а诶Д, true);
         this.Ф(AutoJoinBonusRunner.JoinPhase.DROP);
      }
   }

   public boolean кЬ() {
      return this.field_417__sxwEacHVfXEcYbdl_XO7mcOSNhrQ2EiqB_19xyece != AutoJoinBonusRunner.JoinPhase.IDLE;
   }

   private static enum JoinPhase {
      IDLE,
      OPEN_SELECTOR,
      PICK_SERVER,
      WAIT_GRIEF,
      RTP,
      WAIT_RTP,
      DROP,
      BONUS_OPEN,
      BONUS_CLICK,
      BONUS_WAIT,
      SPAWN,
      FINISH;
   }
}
