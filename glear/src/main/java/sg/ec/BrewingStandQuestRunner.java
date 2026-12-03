package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class BrewingStandQuestRunner implements MinecraftAccess {
   private static final int хц = 8;
   private static final int 必Е = 0;
   private static final int 必З = 0;
   private static final int 必Н = 0;
   private static final int 必Щ = 0;
   private static final int 必а = 0;
   private static final int 必с = 0;
   private static final int 必х = 0;
   private static final int 必必 = 0;
   private static final int 必П = 0;
   private static final int 必ф = 0;
   private static final int 必л = 0;
   private static final int 必Д = 0;
   private static final int 必Ш = 0;
   private static final int 必Р = 0;
   private static final String ЩЛO = new String("?");
   private static final int 必з = 0;
   private static final int 必р = 0;
   private BrewingStandQuestRunner.CraftPhase field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.IDLE;
   private int 必Г;
   private int 必т;
   private int 必А;
   private BlockPos Г;
   private BotNavigationFacade botNavigationFacade;
   private boolean аф;
   private boolean ал;
   private int 必г;
   private int 必Ж;
   private int 必Э;
   private int 必Й;
   private int 必Ф;
   private int 必Ю;
   private int 必ъ = -1;
   private final BotMarketSeller field_417__WXhJyfCKHsaoyeYq_g48re3 = new BotMarketSeller();
   private BrewingStandQuestRunner.CraftPhase field_41d__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE;
   private BrewingStandQuestRunner.CraftPhase Щ = BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE;
   private long Ню;
   private Runnable Р;
   private Runnable з;
   private static final String ЩЛТ = new String("Мало монет и нечего продать (стекло/брёвна/еда/уголь)");
   private static final String ЩЛЧ = new String("Мало монет и нечего продать (стекло/брёвна/еда/уголь)");
   private static final String ЩЛв = new String("§7Лот купили раньше — ищем заново");
   private static final String ЩЛж = new String("§7Инв полный — освобождаем слот");
   private static final String ЩЛщ = new String("§aКвест выполнен §7— Зельеварки");
   private static final String ЩЛ7 = new String("скрафтить");
   private static final String ЩЛl = new String("зельевар");
   private static final String ЩЛо = new String("зельеварок");
   private static final String ЩЛЪ = new String("не выполнено");
   private static final String ЩЛй = new String("выполнено");
   private static final String ЩЛЯ = new String("выполнено");
   private static final String ЩЛЦ = new String("не выполнено");
   private static final String ЩЛ4 = new String("§aКвест выполнен §7— Зельеварки");
   private static final String ЩЛя = new String("выполнено");
   private static final String ЩЛ5 = new String("скрафтить");
   private static final String ЩЛэ = new String("зельевар");
   private static final String ЩЛ2 = new String("купили");
   private static final String ЩЛ6 = new String("предмет");
   private static final String ЩЛ8 = new String("купили");
   private static final String ЩЛю = new String("предмет");
   private static final String ЩЛм = new String("подали предметов");
   private static final String ЩЛь = new String("опыт работы");
   private static final String ЩЛи = new String("уровень работы");
   private static final String ЩЛе = new String("не выполнено");
   private static final String ЩЛМ = new String("выполнено");
   private static final String ЩЛч = new String("зельевар");
   private static final String ЩЛп = new String("Не удалось открыть /sellmine");
   private static final String ЩЛЫ = new String("/sellmine");
   private static final String ЩЛ诶 = new String("/market search огненный стержень");
   private static final String ЩЛБ = new String("§cНет места в инвентаре для покупки");
   private static final String ЩЛ西 = new String("Нет места в инвентаре");
   private static final String ЩЛК = new String("огненн");
   private static final String ЩЛ弟 = new String("стерж");
   private static final String ЩЛО = new String("ифрит");
   private static final String ЩЛВ = new String("огненн");
   private static final String ЩЛЬ = new String("стерж");
   private static final String ЩЛУ = new String("ифрит");
   private static final String ЩЛб = new String("огненн");
   private static final String ЩЛС = new String("стерж");
   private static final String ЩЛд = new String("ифрит");
   private static final String ЩЛИ = new String("огненн");
   private static final String ЩЛ9 = new String("/market search булыжник");
   private static final String ЩЛк = new String("булыж");
   private static final String ЩЛ3 = new String("булыж");
   private static final String ЩЛ衣 = new String("булыж");
   private static final String ЩЛХ = new String("булыж");
   private static final String ЩЛ1 = new String("/spawn");
   private static final String ЩЛы = new String("Нет стержня ифрита или булыжника");
   private static final float ЩЛн = 32.0F;
   private static final double ЩЛ_ = 0.5;
   private static final double ЩЛ0 = 0.5;
   private static final double ЩЛу = 0.5;
   private static final double ЩЛI = 16.0;
   private static final String ЩЛш = new String("минимальная цена");
   private static final String ЩЛц = new String("купить больше");
   private static final String ЩOа = new String("скрафтить");
   private static final double ЩOЕ = 2.0;
   private static final double ЩOЗ = 0.5;
   private static final double ЩOН = 0.5;
   private static final double ЩOЩ = 0.5;
   private static final String ЩOс = new String("зельевар");
   private static final String ЩOх = new String("зельеварок");
   private static final String ЩO必 = new String("Не удалось набрать монеты продажей");
   private static final int[] Л = new int[]{7, 8, 9};

   private void ч2() {
      this.必Ф = 0;
      this.必Ю = 0;
      this.必ъ = -1;
   }

   private void П(BrewingStandQuestRunner.CraftPhase var1) {
      BotTaskContext.log(ЩЛв);
      this.аф = false;
      this.ч2();
      this.чУ();
      this.ча();
      this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = var1;
      this.必Г = 5;
   }

   public void еЯ(String var1) {
      if (this.к0()) {
         if (this.е4(var1)) {
            BotTaskContext.log(ЩЛщ);
            this.аф = false;
            this.чр();
         } else {
            if (var1.contains(ЩЛ7) && (var1.contains(ЩЛl) || var1.contains(ЩЛо)) && !var1.contains(ЩЛЪ) && !var1.contains(ЩЛй)) {
               this.ал = true;
            } else {
               if (this.ал && var1.contains(ЩЛЯ) && !var1.contains(ЩЛЦ)) {
                  this.ал = false;
                  BotTaskContext.log(ЩЛ4);
                  this.аф = false;
                  this.чр();
                  return;
               }

               if (!var1.contains(ЩЛя) && (!var1.contains(ЩЛ5) || !var1.contains(ЩЛэ))) {
                  this.ал = false;
               }
            }

            if (this.field_417__WXhJyfCKHsaoyeYq_g48re3.Iу()) {
               this.field_417__WXhJyfCKHsaoyeYq_g48re3.method_30_42e(var1);
            } else if (this.аф) {
               if (this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn != BrewingStandQuestRunner.CraftPhase.SELLMINE_WAIT_CHAT) {
                  if (this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn == BrewingStandQuestRunner.CraftPhase.WAIT_BUY_BLAZE) {
                     if (BotMarketSeller.Х弟(var1)) {
                        this.П(Math.max(this.Ню, 1L), BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE);
                     } else if (MarketListingText.isPurchaseRaceMessage(var1)) {
                        this.П(BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE);
                     } else if (var1.contains(ЩЛ2) && var1.contains(ЩЛ6)) {
                        this.аф = false;
                        this.ч2();
                        this.ча();
                        if (!this.кУ()) {
                           this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE;
                        } else {
                           this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = this.ко()
                              ? BrewingStandQuestRunner.CraftPhase.SPAWN
                              : BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE;
                        }

                        this.必Г = 5;
                     }
                  } else if (this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn == BrewingStandQuestRunner.CraftPhase.WAIT_BUY_COBBLE) {
                     if (BotMarketSeller.Х弟(var1)) {
                        this.П(Math.max(this.Ню, 1L), BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE);
                        return;
                     }

                     if (MarketListingText.isPurchaseRaceMessage(var1)) {
                        this.П(BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE);
                        return;
                     }

                     if (var1.contains(ЩЛ8) && var1.contains(ЩЛю)) {
                        this.аф = false;
                        this.ч2();
                        this.ча();
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = this.ко()
                           ? BrewingStandQuestRunner.CraftPhase.SPAWN
                           : BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE;
                        this.必Г = 5;
                     }
                  }
               } else if (var1.contains(ЩЛм) || var1.contains(ЩЛь) || var1.contains(ЩЛи)) {
                  this.аф = false;
                  this.必г = 0;
                  this.ча();
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = this.П();
                  this.必Г = 5;
               }
            }
         }
      }
   }

   public boolean к0() {
      return this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn != BrewingStandQuestRunner.CraftPhase.IDLE
         && this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn != BrewingStandQuestRunner.CraftPhase.DONE;
   }

   private void В(BrewingStandQuestRunner.CraftPhase var1) {
      this.ча();
      this.аф = false;
      this.Щ = var1;
      InventoryItemReplenisher.чю();
      BotTaskContext.log(ЩЛж);
      this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.ENSURE_BUY_SPACE;
      this.必Г = 2;
   }

   private int ы(Item var1, String var2) {
      AbstractContainerMenu var3 = MC.player.containerMenu;
      int var4 = Math.max(0, var3.slots.size() - 36);
      String var5 = var2 == null ? "" : var2.toLowerCase();

      for (int var6 = 0; var6 < var4; var6++) {
         ItemStack var7 = var3.getSlot(var6).getItem();
         if (!var7.isEmpty() && (var1 == null || var7.getItem() == var1)) {
            String var8 = MarketListingText.tooltipText(var7).toLowerCase();
            if (!MarketListingText.hasBuyPrompt(var7) && !var8.contains(ЩЛш)) {
               if (!var5.isEmpty() && var8.contains(var5)) {
                  return var6;
               }

               if (var1 != null && var7.getItem() == var1) {
                  return var6;
               }
            }
         }
      }

      return this.м(var1);
   }

   private void П(Item var1, String var2, BrewingStandQuestRunner.CraftPhase var3, BrewingStandQuestRunner.CraftPhase var4) {
      if (this.аф) {
         this.必Ю++;
         if (this.必Ю >= 40) {
            if (this.必Ф < 2 && MC.player.containerMenu != MC.player.inventoryMenu) {
               int var5 = this.必ъ;
               if (var5 < 0 || !this.П(var5, var1, var2)) {
                  var5 = this.В(var1, var2);
               }

               if (var5 != -1) {
                  this.И(var5, 0);
                  this.必ъ = var5;
                  this.必Ф++;
                  this.必Ю = 0;
                  this.必Г = 5;
               } else {
                  this.аф = false;
                  this.必Ю = 0;
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = var4;
                  this.必Г = 2;
               }
            } else {
               this.аф = false;
               this.ч2();
               this.ча();
               this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = var3;
               this.必Г = 5;
            }
         }
      }
   }

   private boolean кУ() {
      return InventoryItemReplenisher.з(Items.BLAZE_ROD, 1);
   }

   private int еС() {
      AbstractContainerMenu var1 = MC.player.containerMenu;
      int var2 = Math.max(0, var1.slots.size() - 36);

      for (int var3 = 0; var3 < var2; var3++) {
         ItemStack var4 = var1.getSlot(var3).getItem();
         if (!var4.isEmpty()) {
            String var5 = MarketListingText.tooltipText(var4).toLowerCase();
            if (var5.contains(ЩЛц)) {
               return var3;
            }
         }
      }

      return -1;
   }

   private boolean method_36(boolean var1) {
      if (this.кУ() && this.ко()) {
         return false;
      } else {
         return !var1 && !BotMarketItemParser.фШ() ? BotMarketItemParser.фо() : false;
      }
   }

   public void П(Runnable var1, Runnable var2, boolean var3) {
      this.ч0();
      this.Р = var1;
      this.з = var2;
      if (this.кУ() && this.ко()) {
         this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SPAWN;
      } else if (this.кУ()) {
         this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE;
      } else {
         this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE;
      }

      this.必Г = 2;
   }

   private void чо() {
      this.ча();
      this.аф = false;
      this.必г = 0;
      this.必Ж = 0;
      this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = this.П();
      this.必Г = 5;
   }

   private boolean П(Item var1, String var2, BrewingStandQuestRunner.CraftPhase var3) {
      int var4 = this.method_41f__int(var1, var2);
      if (var4 == -1) {
         return false;
      } else {
         ItemStack var5 = MC.player.containerMenu.getSlot(var4).getItem();
         long var6 = BotMarketSeller.х(var5);
         if (var6 < 0L) {
            return false;
         } else {
            long var8 = BotMarketSeller.Ч(var5);
            if (var8 > 0L) {
               this.Ню = var8;
            }

            long var10 = BotMarketItemParser.method_434__long();
            BotTaskContext.log("§7Баланс §f" + var10 + "§7 < §f" + (var8 > 0L ? var8 : ЩЛO) + "§7 — продаём лишнее");
            this.П(Math.max(var6, Math.max(this.Ню, 1L)), var3);
            return true;
         }
      }
   }

   private int В(Item var1, String var2) {
      AbstractContainerMenu var3 = MC.player.containerMenu;
      int var4 = Math.max(0, var3.slots.size() - 36);
      String var5 = var2 == null ? "" : var2.toLowerCase();

      for (int var6 = 0; var6 < var4; var6++) {
         ItemStack var7 = var3.getSlot(var6).getItem();
         if (!var7.isEmpty() && (var1 == null || var7.getItem() == var1)) {
            String var8 = MarketListingText.tooltipText(var7).toLowerCase();
            if ((var5.isEmpty() || var8.contains(var5) || var7.getItem() == var1) && MarketListingText.hasBuyPrompt(var7)) {
               return var6;
            }
         }
      }

      return -1;
   }

   private void чф() {
      this.чт();
      this.ал = false;
      this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.DONE;
      this.аф = false;
      if (this.Р != null) {
         this.Р.run();
      }

      this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.IDLE;
   }

   private void м(BlockPos var1) {
      if (!BotTaskContext.comeWithin(var1, 2.0)) {
         BotNavigationFacade var2 = this.method_36();
         if (var2 != null) {
            var2.getGoals().comeWithin(new BotNavigationFacade.GoalWithin(var1, 2));
         }
      }
   }

   private void ы(int var1, int var2, ContainerInput var3) {
      if (MC.player != null && MC.player.containerMenu != null) {
         InventoryMenuActions.clickSlot(MC.player.containerMenu, var1, var2, var3);
      }
   }

   private int К(Item var1) {
      AbstractContainerMenu var2 = MC.player.containerMenu;

      for (int var3 = 10; var3 <= 45; var3++) {
         ItemStack var4 = var2.getSlot(var3).getItem();
         if (!var4.isEmpty() && var4.getItem() == var1) {
            return var3;
         }
      }

      return -1;
   }

   private boolean П(int var1, Item var2, String var3) {
      if (MC.player == null || MC.player.containerMenu == null) {
         return false;
      } else if (var1 >= 0 && var1 < MC.player.containerMenu.slots.size()) {
         ItemStack var4 = MC.player.containerMenu.getSlot(var1).getItem();
         if (var4.isEmpty()) {
            return false;
         } else if (var2 != null && var4.getItem() != var2) {
            return false;
         } else {
            String var5 = MarketListingText.tooltipText(var4).toLowerCase();
            return var3 == null || var3.isEmpty() || var5.contains(var3.toLowerCase()) || var2 != null && var4.getItem() == var2
               ? MarketListingText.hasBuyPrompt(var4)
               : false;
         }
      } else {
         return false;
      }
   }

   private void чр() {
      this.ал = false;
      this.чт();
      this.必А = 0;
      CraftingInventoryHelper.resetClickTracker();
      this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.CLEANUP;
      this.必Г = 1;
   }

   private void П(long var1, BrewingStandQuestRunner.CraftPhase var3) {
      this.аф = false;
      this.ч2();
      this.чУ();
      this.ча();
      this.field_41d__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = var3;
      this.Ню = Math.max(this.Ню, var1);
      if (!BotMarketSeller.I2()) {
         this.еэ(ЩЛТ);
      } else {
         boolean var4 = this.field_417__WXhJyfCKHsaoyeYq_g48re3.method_30(var1, () -> {
            this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = this.field_41d__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn;
            this.必Г = 5;
         }, () -> this.еэ(ЩO必));
         if (!var4) {
            this.еэ(ЩЛЧ);
         }
      }
   }

   private void И(int var1, int var2) {
      this.ы(var1, var2, ContainerInput.PICKUP);
   }

   private void ча() {
      if (MC.player != null && MC.player.containerMenu != MC.player.inventoryMenu) {
         MC.player.closeContainer();
      }
   }

   private void чУ() {
      this.必Й = 0;
   }

   private void чт() {
      if (!BotTaskContext.stop()) {
         BotNavigationFacade var1 = this.method_36();
         if (var1 != null) {
            try {
               var1.getGoals().setGoal(null);
               var1.getPathing().stop();
            } catch (Exception var3) {
            }
         }
      }
   }

   private BotNavigationFacade method_36() {
      if (this.botNavigationFacade == null && MC.player != null) {
         this.botNavigationFacade = BotNavigationFacade.create().forPlayer(MC.player);
      }

      return this.botNavigationFacade;
   }

   private BrewingStandQuestRunner.CraftPhase П() {
      if (!this.кУ()) {
         return BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE;
      } else {
         return !this.ко() ? BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE : BrewingStandQuestRunner.CraftPhase.SPAWN;
      }
   }

   public void ч3() {
      this.чт();
      this.field_417__WXhJyfCKHsaoyeYq_g48re3.щO();
      this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.IDLE;
      this.аф = false;
      this.ал = false;
   }

   private int method_41f__int(Item var1, String var2) {
      AbstractContainerMenu var3 = MC.player.containerMenu;
      int var4 = Math.max(0, var3.slots.size() - 36);
      String var5 = var2 == null ? "" : var2.toLowerCase();

      for (int var6 = 0; var6 < var4; var6++) {
         ItemStack var7 = var3.getSlot(var6).getItem();
         if (!var7.isEmpty() && (var1 == null || var7.getItem() == var1)) {
            String var8 = MarketListingText.tooltipText(var7).toLowerCase();
            if ((var5.isEmpty() || var8.contains(var5) || var7.getItem() == var1) && MarketListingText.isMarketEntry(var7)) {
               return var6;
            }
         }
      }

      return -1;
   }

   public void ч0() {
      this.чт();
      this.field_417__WXhJyfCKHsaoyeYq_g48re3.щГ();
      CraftingInventoryHelper.resetFillState();
      this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.IDLE;
      this.必Г = 0;
      this.必т = 0;
      this.Г = null;
      this.аф = false;
      this.ал = false;
      this.必г = 0;
      this.必Ж = 0;
      this.必Э = 0;
      this.必Й = 0;
      this.必А = 0;
      this.field_41d__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE;
      this.Щ = BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE;
      this.Ню = 0L;
      InventoryItemReplenisher.чю();
      this.ч2();
   }

   private void еэ(String var1) {
      BotTaskContext.log("§c" + var1);
      this.чт();
      this.field_417__WXhJyfCKHsaoyeYq_g48re3.щO();
      this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.IDLE;
      this.аф = false;
      if (this.з != null) {
         this.з.run();
      }
   }

   public static boolean еб(String var0) {
      return var0.contains(ЩOа) && (var0.contains(ЩOс) || var0.contains(ЩOх));
   }

   private int е衣() {
      return Math.max(0, 1 - InventoryItemReplenisher.Ч(Items.BLAZE_ROD));
   }

   private boolean к诶() {
      this.必Э++;
      return this.必Э < 100;
   }

   private void Ф(BlockPos var1) {
      Vec3 var2 = new Vec3((double)var1.getX() + 0.5, (double)var1.getY() + 0.5, (double)var1.getZ() + 0.5);
      BlockHitResult var3 = new BlockHitResult(var2, Direction.UP, var1, false);
      MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, var3);
      MC.player.swing(InteractionHand.MAIN_HAND);
   }

   private boolean е4(String var1) {
      return !var1.contains(ЩЛе) && var1.contains(ЩЛМ) ? var1.contains(ЩЛч) : false;
   }

   public void П(Runnable var1, Runnable var2) {
      this.П(var1, var2, false);
   }

   private boolean к2() {
      AbstractContainerMenu var1 = MC.player.containerMenu;

      for (int var2 = 1; var2 <= 9; var2++) {
         if (!var1.getSlot(var2).getItem().isEmpty()) {
            this.ы(var2, 0, ContainerInput.QUICK_MOVE);
         }
      }

      int var8 = this.К(Items.BLAZE_ROD);
      if (var8 == -1) {
         return false;
      } else {
         this.И(var8, 0);
         this.И(5, 1);
         CraftingInventoryHelper.returnCarriedItem(var1, Items.BLAZE_ROD);

         for (int var6 : Л) {
            int var7 = this.К(Items.COBBLESTONE);
            if (var7 == -1) {
               return false;
            }

            this.И(var7, 0);
            this.И(var6, 1);
            CraftingInventoryHelper.returnCarriedItem(var1, Items.COBBLESTONE);
         }

         return !var1.getSlot(0).getItem().isEmpty() || var1.getSlot(5).getItem().getItem() == Items.BLAZE_ROD;
      }
   }

   private void ч诶() {
      this.必Э = 0;
   }

   private boolean ко() {
      return InventoryItemReplenisher.з(Items.COBBLESTONE, 3);
   }

   private int еГ() {
      return Math.max(0, 3 - InventoryItemReplenisher.Ч(Items.COBBLESTONE));
   }

   private int м(Item var1) {
      AbstractContainerMenu var2 = MC.player.containerMenu;
      int var3 = Math.max(0, var2.slots.size() - 36);

      for (int var4 = 0; var4 < var3; var4++) {
         ItemStack var5 = var2.getSlot(var4).getItem();
         if (!var5.isEmpty() && var5.getItem() == var1) {
            return var4;
         }
      }

      return -1;
   }

   private boolean method_41f__boolean(Item var1, String var2) {
      int var3 = this.В(var1, var2);
      if (var3 == -1) {
         return false;
      } else {
         this.И(var3, 0);
         this.必ъ = var3;
         this.必Ф++;
         return true;
      }
   }

   public void чя() {
      if (this.к0() && MC.player != null) {
         if (this.field_417__WXhJyfCKHsaoyeYq_g48re3.Iу()) {
            this.field_417__WXhJyfCKHsaoyeYq_g48re3.щк();
         } else if (this.必Г > 0) {
            this.必Г--;
         } else {
            switch (this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn) {
               case SELLMINE_OPEN:
                  if (!this.method_36(false)) {
                     this.чо();
                     return;
                  }

                  if (this.必Ж >= 6) {
                     if (!BotMarketItemParser.фо()) {
                        this.чо();
                     } else {
                        this.еэ(ЩЛп);
                     }

                     return;
                  }

                  this.必г = 0;
                  if (MC.player.containerMenu != MC.player.inventoryMenu) {
                     MC.player.closeContainer();
                     this.必Г = 3;
                     return;
                  }

                  BotTaskContext.sendCommand(ЩЛЫ);
                  this.必Ж++;
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SELLMINE_CLICK_COAL;
                  this.必Г = 8;
                  break;
               case SELLMINE_CLICK_COAL:
                  if (this.кУ() && this.ко()) {
                     this.чо();
                     return;
                  }

                  if (!BotMarketItemParser.фу()) {
                     this.必г++;
                     if (this.必г >= 100) {
                        this.ча();
                        this.аф = false;
                        this.必г = 0;
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SELLMINE_OPEN;
                        this.必Г = 5;
                     }

                     return;
                  }

                  if (!BotMarketItemParser.фо()) {
                     this.чо();
                     return;
                  }

                  int var1 = BotMarketItemParser.ЪЭ();
                  if (var1 == -1) {
                     this.必г++;
                     if (this.必г >= 100) {
                        this.ча();
                        this.аф = false;
                        this.必г = 0;
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SELLMINE_OPEN;
                        this.必Г = 5;
                     }

                     return;
                  }

                  this.И(var1, 0);
                  this.ча();
                  this.аф = true;
                  this.必г = 0;
                  this.必Ж = 0;
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SELLMINE_WAIT_CHAT;
                  this.必Г = 5;
                  break;
               case SELLMINE_WAIT_CHAT:
                  this.必г++;
                  if (this.必г >= 100) {
                     this.аф = false;
                     this.必г = 0;
                     this.ча();
                     if (BotMarketItemParser.фо() && !BotMarketItemParser.фШ()) {
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SELLMINE_OPEN;
                        this.必Г = 5;
                     } else {
                        this.чо();
                     }
                  }
                  break;
               case SEARCH_BLAZE:
                  if (this.кУ()) {
                     this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = this.ко()
                        ? BrewingStandQuestRunner.CraftPhase.SPAWN
                        : BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE;
                     this.必Г = 3;
                     return;
                  }

                  if (!InventoryItemReplenisher.иФ()) {
                     this.В(BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE);
                     return;
                  }

                  this.ч2();
                  this.ч诶();
                  BotTaskContext.log("§7Стержень §f" + InventoryItemReplenisher.Ч(Items.BLAZE_ROD) + "§7/§f1§7 — докуем §f" + this.е衣());
                  BotTaskContext.sendCommand(ЩЛ诶);
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.BUY_BLAZE;
                  this.必Г = 8;
                  break;
               case ENSURE_BUY_SPACE:
                  if (InventoryItemReplenisher.з(Items.BLAZE_ROD, Items.COBBLESTONE, Items.BREWING_STAND)) {
                     this.必Г = 1;
                     return;
                  }

                  if (!InventoryItemReplenisher.иФ()) {
                     BotTaskContext.log(ЩЛБ);
                     this.еэ(ЩЛ西);
                     return;
                  }

                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = this.Щ;
                  this.必Г = 3;
                  break;
               case BUY_BLAZE:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     if (!this.к诶()) {
                        this.ч诶();
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE;
                        this.必Г = 5;
                     } else {
                        this.必Г = 5;
                     }

                     return;
                  }

                  int var2 = this.ы(Items.BLAZE_ROD, ЩЛК);
                  if (var2 == -1) {
                     var2 = this.ы(Items.BLAZE_ROD, ЩЛ弟);
                  }

                  if (var2 == -1) {
                     var2 = this.ы(Items.BLAZE_ROD, ЩЛО);
                  }

                  if (var2 == -1) {
                     if (!this.к诶()) {
                        this.ч诶();
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE;
                        this.必Г = 5;
                     } else {
                        this.必Г = 5;
                     }

                     return;
                  }

                  this.ч诶();
                  this.И(var2, 0);
                  this.ч2();
                  this.чУ();
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.CONFIRM_BLAZE;
                  this.必Г = 8;
                  break;
               case CONFIRM_BLAZE:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     if (!this.к诶()) {
                        this.ч诶();
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE;
                        this.必Г = 5;
                     } else {
                        this.必Г = 5;
                     }

                     return;
                  }

                  this.必Й++;
                  if (this.П(Items.BLAZE_ROD, ЩЛВ, BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE)
                     || this.П(Items.BLAZE_ROD, ЩЛЬ, BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE)
                     || this.П(Items.BLAZE_ROD, ЩЛУ, BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE)) {
                     return;
                  }

                  if (!this.method_41f__boolean(Items.BLAZE_ROD, ЩЛб)
                     && !this.method_41f__boolean(Items.BLAZE_ROD, ЩЛС)
                     && !this.method_41f__boolean(Items.BLAZE_ROD, ЩЛд)) {
                     if (this.必Й >= 80) {
                        this.чУ();
                        this.ча();
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE;
                        this.必Г = 5;
                        return;
                     }

                     this.必Г = 2;
                     return;
                  }

                  this.чУ();
                  this.ч诶();
                  this.аф = true;
                  this.必Ю = 0;
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.WAIT_BUY_BLAZE;
                  this.必Г = 5;
                  break;
               case WAIT_BUY_BLAZE:
                  this.П(Items.BLAZE_ROD, ЩЛИ, BrewingStandQuestRunner.CraftPhase.SEARCH_BLAZE, BrewingStandQuestRunner.CraftPhase.CONFIRM_BLAZE);
                  break;
               case SEARCH_COBBLE:
                  if (this.ко()) {
                     this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SPAWN;
                     this.必Г = 3;
                     return;
                  }

                  if (!InventoryItemReplenisher.иФ()) {
                     this.В(BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE);
                     return;
                  }

                  this.ч2();
                  this.ч诶();
                  int var3 = this.еГ();
                  BotTaskContext.log("§7Булыжник §f" + InventoryItemReplenisher.Ч(Items.COBBLESTONE) + "§7/§f3§7 — докуем §f" + var3);
                  BotTaskContext.sendCommand(ЩЛ9);
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.CLICK_COBBLE;
                  this.必Г = 8;
                  break;
               case CLICK_COBBLE:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     if (!this.к诶()) {
                        this.ч诶();
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE;
                        this.必Г = 5;
                     } else {
                        this.必Г = 5;
                     }

                     return;
                  }

                  int var4 = this.ы(Items.COBBLESTONE, ЩЛк);
                  if (var4 == -1) {
                     if (!this.к诶()) {
                        this.ч诶();
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE;
                        this.必Г = 5;
                     } else {
                        this.必Г = 5;
                     }

                     return;
                  }

                  this.ч诶();
                  this.И(var4, 0);
                  this.必т = Math.max(0, this.еГ() - 1);
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.BUY_MORE_COBBLE;
                  this.必Г = 8;
                  break;
               case BUY_MORE_COBBLE:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     this.必Г = 5;
                     return;
                  }

                  if (this.必т > 0) {
                     int var6 = this.еС();
                     if (var6 == -1) {
                        this.必Г = 3;
                        return;
                     }

                     this.И(var6, 0);
                     this.必т--;
                     this.必Г = 1;
                     return;
                  }

                  this.ч2();
                  this.чУ();
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.CONFIRM_COBBLE;
                  this.必Г = 1;
                  break;
               case CONFIRM_COBBLE:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     if (!this.к诶()) {
                        this.ч诶();
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE;
                        this.必Г = 5;
                     } else {
                        this.必Г = 5;
                     }

                     return;
                  }

                  this.必Й++;
                  if (this.П(Items.COBBLESTONE, ЩЛ3, BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE)) {
                     return;
                  }

                  if (!this.method_41f__boolean(Items.COBBLESTONE, ЩЛ衣)) {
                     if (this.必Й >= 80) {
                        this.чУ();
                        this.ча();
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE;
                        this.必Г = 5;
                        return;
                     }

                     this.必Г = 2;
                     return;
                  }

                  this.чУ();
                  this.ч诶();
                  this.аф = true;
                  this.必Ю = 0;
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.WAIT_BUY_COBBLE;
                  this.必Г = 5;
                  break;
               case WAIT_BUY_COBBLE:
                  this.П(Items.COBBLESTONE, ЩЛХ, BrewingStandQuestRunner.CraftPhase.SEARCH_COBBLE, BrewingStandQuestRunner.CraftPhase.CONFIRM_COBBLE);
                  break;
               case SPAWN:
                  BotTaskContext.sendCommand(ЩЛ1);
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.FIND_TABLE;
                  this.必Г = 40;
                  break;
               case FIND_TABLE:
                  this.Г = BotTaskContext.findNearestBlock(32.0F, Blocks.CRAFTING_TABLE);
                  if (this.Г == null) {
                     this.必Г = 20;
                     return;
                  }

                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.PATH_TABLE;
                  this.必Г = 2;
                  break;
               case PATH_TABLE:
                  if (this.Г == null) {
                     this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.FIND_TABLE;
                     return;
                  }

                  if (MC.player.distanceToSqr((double)this.Г.getX() + 0.5, (double)this.Г.getY() + 0.5, (double)this.Г.getZ() + 0.5) <= 16.0) {
                     this.чт();
                     this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.OPEN_TABLE;
                     this.必Г = 5;
                     return;
                  }

                  this.м(this.Г);
                  this.必Г = 10;
                  break;
               case OPEN_TABLE:
                  if (MC.player.containerMenu instanceof CraftingMenu) {
                     this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.CRAFT_PLACE;
                     this.必Г = 3;
                     return;
                  }

                  if (this.Г == null) {
                     this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.FIND_TABLE;
                     return;
                  }

                  this.Ф(this.Г);
                  this.必Г = 10;
                  break;
               case CRAFT_PLACE:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.OPEN_TABLE;
                     this.必Г = 5;
                     return;
                  }

                  if (!this.к2()) {
                     this.еэ(ЩЛы);
                     return;
                  }

                  CraftingInventoryHelper.resetFillState();
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.CRAFT_FILL;
                  this.必Г = 3;
                  break;
               case CRAFT_FILL:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.OPEN_TABLE;
                     return;
                  }

                  if (CraftingInventoryHelper.fillFreeSlots(Items.BLAZE_ROD, Items.COBBLESTONE, Items.BREWING_STAND)) {
                     this.必Г = 1;
                     return;
                  }

                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.CRAFT_SPAM;
                  this.必Г = 3;
                  break;
               case CRAFT_SPAM:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.OPEN_TABLE;
                     this.必Г = 5;
                     return;
                  }

                  if (!MC.player.containerMenu.getSlot(5).getItem().isEmpty() && !MC.player.containerMenu.getSlot(0).getItem().isEmpty()) {
                     if (!CraftingInventoryHelper.isCraftingInventoryFull()) {
                        CraftingInventoryHelper.resetFillState();
                        this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.CRAFT_FILL;
                        this.必Г = 1;
                        return;
                     }

                     for (int var5 = 0; var5 < 12; var5++) {
                        this.ы(0, 1, ContainerInput.QUICK_MOVE);
                     }

                     this.必Г = 1;
                     break;
                  }

                  if (!this.к2()) {
                     this.必Г = 20;
                     return;
                  }

                  this.必Г = 2;
                  return;
               case CLEANUP:
                  if (CraftingInventoryHelper.isCraftingMenuOpen()) {
                     if (this.必А <= 10) {
                        if (CraftingInventoryHelper.quickMoveCraftingSlot(this.必А)) {
                           this.必А++;
                           this.必Г = 1;
                           return;
                        }

                        this.必А = 11;
                     }

                     if (CraftingInventoryHelper.consolidateCraftingInventory()) {
                        this.必Г = 1;
                        return;
                     }
                  } else if (CraftingInventoryHelper.consolidatePlayerInventory()) {
                     this.必Г = 1;
                     return;
                  }

                  CraftingInventoryHelper.resetClickTracker();
                  this.field_417__C_2VMwDXk1quXDkZUp_C_0sBb5Cic6wOqyk3Z_or65zn = BrewingStandQuestRunner.CraftPhase.CLEANUP_CLOSE;
                  this.必Г = 1;
                  break;
               case CLEANUP_CLOSE:
                  this.ча();
                  if (MC.player.containerMenu != MC.player.inventoryMenu) {
                     this.必Г = 2;
                     return;
                  }

                  this.чф();
            }
         }
      }
   }

   public static enum CraftPhase {
      IDLE,
      SELLMINE_OPEN,
      SELLMINE_CLICK_COAL,
      SELLMINE_WAIT_CHAT,
      SEARCH_BLAZE,
      ENSURE_BUY_SPACE,
      BUY_BLAZE,
      CONFIRM_BLAZE,
      WAIT_BUY_BLAZE,
      SEARCH_COBBLE,
      CLICK_COBBLE,
      BUY_MORE_COBBLE,
      CONFIRM_COBBLE,
      WAIT_BUY_COBBLE,
      SPAWN,
      FIND_TABLE,
      PATH_TABLE,
      OPEN_TABLE,
      CRAFT_PLACE,
      CRAFT_FILL,
      CRAFT_SPAM,
      CLEANUP,
      CLEANUP_CLOSE,
      DONE;
   }
}
