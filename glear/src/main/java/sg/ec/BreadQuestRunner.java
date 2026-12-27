package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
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

public class BreadQuestRunner implements MinecraftAccess {
   private static final int РТ = 8;
   private static final int РЧ = 0;
   private static final int Рв = 0;
   private static final int Рж = 0;
   private static final int Рщ = 0;
   private static final int Р7 = 0;
   private static final int Рl = 0;
   private static final int Ро = 0;
   private static final int РЪ = 0;
   private static final int Рй = 0;
   private static final int РЯ = 0;
   private static final int РЦ = 0;
   private static final int Р4 = 0;
   private static final String х6ш = new String("?");
   private static final int Ря = 0;
   private static final int Р5 = 0;
   private BreadQuestRunner.CraftPhase З = BreadQuestRunner.CraftPhase.IDLE;
   private int Рэ;
   private int Р2;
   private int Р6;
   private BlockPos Я;
   private BotNavigationFacade botNavigationFacade;
   private boolean 必и;
   private boolean 必е;
   private int Р8;
   private int Рю;
   private int Рм;
   private int Рь;
   private int Ри;
   private int Ре;
   private int РМ = -1;
   private final BotMarketSeller field_429__WXhJyfCKHsaoyeYq_g48re3 = new BotMarketSeller();
   private BreadQuestRunner.CraftPhase Н = BreadQuestRunner.CraftPhase.SEARCH_WHEAT;
   private BreadQuestRunner.CraftPhase field_429__jYzIIvLyXq7oEvne_ouXgMrNqnSoEol2p_6m474g = BreadQuestRunner.CraftPhase.SEARCH_WHEAT;
   private long сы;
   private Runnable г;
   private Runnable Ж;
   private static final String х6ц = new String("Мало монет и нечего продать (стекло/брёвна/еда/уголь)");
   private static final String х8Е = new String("Мало монет и нечего продать (стекло/брёвна/еда/уголь)");
   private static final String х8З = new String("§7Лот купили раньше — ищем заново");
   private static final String х8Н = new String("§7Инв полный — освобождаем слот");
   private static final String х8Щ = new String("§aКвест выполнен §7— Хлеб");
   private static final String х8а = new String("скрафтить");
   private static final String х8с = new String("хлеб");
   private static final String х8х = new String("не выполнено");
   private static final String х8必 = new String("выполнено");
   private static final String х8П = new String("выполнено");
   private static final String х8ф = new String("не выполнено");
   private static final String х8л = new String("§aКвест выполнен §7— Хлеб");
   private static final String х8Д = new String("выполнено");
   private static final String х8Ш = new String("скрафтить");
   private static final String х8Р = new String("хлеб");
   private static final String х8з = new String("купили");
   private static final String х8р = new String("предмет");
   private static final String х8Г = new String("подали предметов");
   private static final String х8т = new String("опыт работы");
   private static final String х8А = new String("уровень работы");
   private static final String х8г = new String("не выполнено");
   private static final String х8Ж = new String("выполнено");
   private static final String х8Э = new String("хлеб");
   private static final String х8Й = new String("Не удалось открыть /sellmine");
   private static final String х8Ф = new String("/sellmine");
   private static final String х8Ю = new String("/market search Пшеница");
   private static final String х8ъ = new String("§cНет места в инвентаре для покупки");
   private static final String х8Л = new String("Нет места в инвентаре");
   private static final String х8O = new String("пшениц");
   private static final String х8Т = new String("пшениц");
   private static final String х8Ч = new String("пшениц");
   private static final String х8в = new String("пшениц");
   private static final String х8ж = new String("/spawn");
   private static final String х8й = new String("Нет пшеницы для хлеба");
   private static final float х8щ = 32.0F;
   private static final double х87 = 0.5;
   private static final double х8l = 0.5;
   private static final double х8о = 0.5;
   private static final double х8Ъ = 16.0;
   private static final String х8Я = new String("минимальная цена");
   private static final String х8Ц = new String("купить больше");
   private static final String х82 = new String("§[0-9a-fk-or]");
   private static final double х84 = 2.0;
   private static final double х8я = 0.5;
   private static final double х85 = 0.5;
   private static final double х8э = 0.5;
   private static final String х86 = new String("скрафтить");
   private static final String х88 = new String("хлеб");
   private static final String х8ю = new String("Не удалось набрать монеты продажей");
   private static final int[] и = new int[]{4, 5, 6};

   public void ЮА(String var1) {
      if (this.йА()) {
         if (this.иO(var1)) {
            BotTaskContext.log(х8Щ);
            this.必и = false;
            this.щя();
         } else {
            if (var1.contains(х8а) && var1.contains(х8с) && !var1.contains(х8х) && !var1.contains(х8必)) {
               this.必е = true;
            } else {
               if (this.必е && var1.contains(х8П) && !var1.contains(х8ф)) {
                  this.必е = false;
                  BotTaskContext.log(х8л);
                  this.必и = false;
                  this.щя();
                  return;
               }

               if (!var1.contains(х8Д) && (!var1.contains(х8Ш) || !var1.contains(х8Р))) {
                  this.必е = false;
               }
            }

            if (this.field_429__WXhJyfCKHsaoyeYq_g48re3.Iу()) {
               this.field_429__WXhJyfCKHsaoyeYq_g48re3.method_30_42e(var1);
            } else if (this.必и) {
               if (this.З != BreadQuestRunner.CraftPhase.SELLMINE_WAIT_CHAT) {
                  if (this.З == BreadQuestRunner.CraftPhase.WAIT_BUY_WHEAT) {
                     if (BotMarketSeller.Х弟(var1)) {
                        this.Ю(Math.max(this.сы, 1L), BreadQuestRunner.CraftPhase.SEARCH_WHEAT);
                        return;
                     }

                     if (MarketListingText.isPurchaseRaceMessage(var1)) {
                        this.Ю(BreadQuestRunner.CraftPhase.SEARCH_WHEAT);
                        return;
                     }

                     if (var1.contains(х8з) && var1.contains(х8р)) {
                        this.必и = false;
                        this.щ0();
                        this.щП();
                        this.З = this.йм() ? BreadQuestRunner.CraftPhase.SPAWN : BreadQuestRunner.CraftPhase.SEARCH_WHEAT;
                        this.Рэ = 5;
                     }
                  }
               } else if (var1.contains(х8Г) || var1.contains(х8т) || var1.contains(х8А)) {
                  this.必и = false;
                  this.Р8 = 0;
                  this.щП();
                  this.З = this.method_42e__jYzIIvLyXq7oEvne_ouXgMrNqnSoEol2p_6m474g();
                  this.Рэ = 5;
               }
            }
         }
      }
   }

   private void Х(BlockPos var1) {
      Vec3 var2 = new Vec3((double)var1.getX() + 0.5, (double)var1.getY() + 0.5, (double)var1.getZ() + 0.5);
      BlockHitResult var3 = new BlockHitResult(var2, Direction.UP, var1, false);
      MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, var3);
      MC.player.swing(InteractionHand.MAIN_HAND);
   }

   private void пц() {
      this.пЮ();
      this.必е = false;
      this.З = BreadQuestRunner.CraftPhase.DONE;
      this.必и = false;
      if (this.г != null) {
         this.г.run();
      }

      this.З = BreadQuestRunner.CraftPhase.IDLE;
   }

   private int ЮП() {
      AbstractContainerMenu var1 = MC.player.containerMenu;
      int var2 = Math.max(0, var1.slots.size() - 36);

      for (int var3 = 0; var3 < var2; var3++) {
         ItemStack var4 = var1.getSlot(var3).getItem();
         if (!var4.isEmpty()) {
            String var5 = this.г(var4).toLowerCase();
            if (var5.contains(х8Ц)) {
               return var3;
            }
         }
      }

      return -1;
   }

   public void щЯ() {
      this.пЮ();
      this.field_429__WXhJyfCKHsaoyeYq_g48re3.щГ();
      CraftingInventoryHelper.resetFillState();
      this.З = BreadQuestRunner.CraftPhase.IDLE;
      this.Рэ = 0;
      this.Р2 = 0;
      this.Я = null;
      this.必и = false;
      this.必е = false;
      this.Р8 = 0;
      this.Рю = 0;
      this.Рм = 0;
      this.Рь = 0;
      this.Р6 = 0;
      this.Н = BreadQuestRunner.CraftPhase.SEARCH_WHEAT;
      this.field_429__jYzIIvLyXq7oEvne_ouXgMrNqnSoEol2p_6m474g = BreadQuestRunner.CraftPhase.SEARCH_WHEAT;
      this.сы = 0L;
      InventoryItemReplenisher.чю();
      this.щ0();
   }

   private int М(Item var1) {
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

   private void Ъ(int var1, int var2, ContainerInput var3) {
      if (MC.player != null && MC.player.containerMenu != null) {
         InventoryMenuActions.clickSlot(MC.player.containerMenu, var1, var2, var3);
      }
   }

   public boolean йА() {
      return this.З != BreadQuestRunner.CraftPhase.IDLE && this.З != BreadQuestRunner.CraftPhase.DONE;
   }

   private int Юя() {
      return Math.max(0, 3 - InventoryItemReplenisher.Ч(Items.WHEAT));
   }

   private void щя() {
      this.必е = false;
      this.пЮ();
      this.Р6 = 0;
      CraftingInventoryHelper.resetClickTracker();
      this.З = BreadQuestRunner.CraftPhase.CLEANUP;
      this.Рэ = 1;
   }

   private void ц(BreadQuestRunner.CraftPhase var1) {
      this.щП();
      this.必и = false;
      this.field_429__jYzIIvLyXq7oEvne_ouXgMrNqnSoEol2p_6m474g = var1;
      InventoryItemReplenisher.чю();
      BotTaskContext.log(х8Н);
      this.З = BreadQuestRunner.CraftPhase.ENSURE_BUY_SPACE;
      this.Рэ = 2;
   }

   public void щж() {
      this.пЮ();
      this.field_429__WXhJyfCKHsaoyeYq_g48re3.щO();
      this.З = BreadQuestRunner.CraftPhase.IDLE;
      this.必и = false;
      this.必е = false;
   }

   private void Ю(long var1, BreadQuestRunner.CraftPhase var3) {
      this.必и = false;
      this.щ0();
      this.щН();
      this.щП();
      this.Н = var3;
      this.сы = Math.max(this.сы, var1);
      if (!BotMarketSeller.I2()) {
         this.Юъ(х6ц);
      } else {
         boolean var4 = this.field_429__WXhJyfCKHsaoyeYq_g48re3.method_30(var1, () -> {
            this.З = this.Н;
            this.Рэ = 5;
         }, () -> this.Юъ(х8ю));
         if (!var4) {
            this.Юъ(х8Е);
         }
      }
   }

   private int method_38(Item var1, String var2) {
      AbstractContainerMenu var3 = MC.player.containerMenu;
      int var4 = Math.max(0, var3.slots.size() - 36);
      String var5 = var2 == null ? "" : var2.toLowerCase();
      int var6 = -1;
      int var7 = -1;

      for (int var8 = 0; var8 < var4; var8++) {
         ItemStack var9 = var3.getSlot(var8).getItem();
         if (!var9.isEmpty() && (var1 == null || var9.getItem() == var1)) {
            String var10 = this.г(var9).toLowerCase();
            if ((var5.isEmpty() || var10.contains(var5) || var9.getItem() == var1) && MarketListingText.isMarketEntry(var9) && var9.getCount() > var7) {
               var7 = var9.getCount();
               var6 = var8;
            }
         }
      }

      return var6;
   }

   private boolean Ю(Item var1, String var2, BreadQuestRunner.CraftPhase var3) {
      int var4 = this.method_38(var1, var2);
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
               this.сы = var8;
            }

            long var10 = BotMarketItemParser.method_434__long();
            BotTaskContext.log("§7Баланс §f" + var10 + "§7 < §f" + (var8 > 0L ? var8 : х6ш) + "§7 — продаём лишнее");
            this.Ю(Math.max(var6, Math.max(this.сы, 1L)), var3);
            return true;
         }
      }
   }

   private void Ю(Item var1, String var2, BreadQuestRunner.CraftPhase var3, BreadQuestRunner.CraftPhase var4) {
      if (this.必и) {
         this.Ре++;
         if (this.Ре >= 40) {
            if (this.Ри < 2 && MC.player.containerMenu != MC.player.inventoryMenu) {
               int var5 = this.РМ;
               if (var5 < 0 || !this.西(var5, var1, var2)) {
                  var5 = this.у(var1, var2);
               }

               if (var5 != -1) {
                  this.х(var5, 0);
                  this.РМ = var5;
                  this.Ри++;
                  this.Ре = 0;
                  this.Рэ = 5;
               } else {
                  this.必и = false;
                  this.Ре = 0;
                  this.З = var4;
                  this.Рэ = 2;
               }
            } else {
               this.必и = false;
               this.щ0();
               this.щП();
               this.З = var3;
               this.Рэ = 5;
            }
         }
      }
   }

   private boolean йэ() {
      AbstractContainerMenu var1 = MC.player.containerMenu;

      for (int var2 = 1; var2 <= 9; var2++) {
         if (!var1.getSlot(var2).getItem().isEmpty()) {
            this.Ъ(var2, 0, ContainerInput.QUICK_MOVE);
         }
      }

      for (int var5 : и) {
         int var6 = this.У(Items.WHEAT);
         if (var6 == -1) {
            return false;
         }

         this.х(var6, 0);
         this.х(var5, 1);
         CraftingInventoryHelper.returnCarriedItem(var1, Items.WHEAT);
      }

      return !var1.getSlot(0).getItem().isEmpty() || var1.getSlot(и[0]).getItem().getItem() == Items.WHEAT;
   }

   private void У(BlockPos var1) {
      if (!BotTaskContext.comeWithin(var1, 2.0)) {
         BotNavigationFacade var2 = this.method_38();
         if (var2 != null) {
            var2.getGoals().comeWithin(new BotNavigationFacade.GoalWithin(var1, 2));
         }
      }
   }

   private void щ0() {
      this.Ри = 0;
      this.Ре = 0;
      this.РМ = -1;
   }

   private void х(int var1, int var2) {
      this.Ъ(var1, var2, ContainerInput.PICKUP);
   }

   private boolean иЮ(ItemStack var1) {
      return MarketListingText.hasBuyPrompt(var1);
   }

   private boolean 西(int var1, Item var2, String var3) {
      if (MC.player == null || MC.player.containerMenu == null) {
         return false;
      } else if (var1 >= 0 && var1 < MC.player.containerMenu.slots.size()) {
         ItemStack var4 = MC.player.containerMenu.getSlot(var1).getItem();
         if (var4.isEmpty()) {
            return false;
         } else {
            return var2 != null && var4.getItem() != var2 ? false : this.иЮ(var4);
         }
      } else {
         return false;
      }
   }

   private void щз() {
      this.Рм = 0;
   }

   private String г(ItemStack var1) {
      StringBuilder var2 = new StringBuilder();

      for (Component var4 : BotTaskContext.getTooltip(var1)) {
         var2.append(this.иЬ(var4.getString())).append(' ');
      }

      return var2.toString();
   }

   private void щш() {
      this.щП();
      this.必и = false;
      this.Р8 = 0;
      this.Рю = 0;
      this.З = this.method_42e__jYzIIvLyXq7oEvne_ouXgMrNqnSoEol2p_6m474g();
      this.Рэ = 5;
   }

   private int у(Item var1, String var2) {
      AbstractContainerMenu var3 = MC.player.containerMenu;
      int var4 = Math.max(0, var3.slots.size() - 36);
      String var5 = var2 == null ? "" : var2.toLowerCase();
      int var6 = -1;
      int var7 = -1;

      for (int var8 = 0; var8 < var4; var8++) {
         ItemStack var9 = var3.getSlot(var8).getItem();
         if (!var9.isEmpty() && (var1 == null || var9.getItem() == var1)) {
            String var10 = this.г(var9).toLowerCase();
            if ((var5.isEmpty() || var10.contains(var5) || var9.getItem() == var1) && this.иЮ(var9) && var9.getCount() > var7) {
               var7 = var9.getCount();
               var6 = var8;
            }
         }
      }

      return var6;
   }

   public void 西(Runnable var1, Runnable var2) {
      this.西(var1, var2, false);
   }

   public void 西(Runnable var1, Runnable var2, boolean var3) {
      this.щЯ();
      this.г = var1;
      this.Ж = var2;
      this.З = this.йм() ? BreadQuestRunner.CraftPhase.SPAWN : BreadQuestRunner.CraftPhase.SEARCH_WHEAT;
      this.Рэ = 2;
   }

   private void Юъ(String var1) {
      BotTaskContext.log("§c" + var1);
      this.пЮ();
      this.З = BreadQuestRunner.CraftPhase.IDLE;
      this.必и = false;
      if (this.Ж != null) {
         this.Ж.run();
      }
   }

   private void щП() {
      if (MC.player != null && MC.player.containerMenu != MC.player.inventoryMenu) {
         MC.player.closeContainer();
      }
   }

   private boolean йм() {
      return InventoryItemReplenisher.з(Items.WHEAT, 3);
   }

   private boolean иO(String var1) {
      return !var1.contains(х8г) && var1.contains(х8Ж) ? var1.contains(х8Э) : false;
   }

   public void щ4() {
      if (this.йА() && MC.player != null) {
         if (this.field_429__WXhJyfCKHsaoyeYq_g48re3.Iу()) {
            this.field_429__WXhJyfCKHsaoyeYq_g48re3.щк();
         } else if (this.Рэ > 0) {
            this.Рэ--;
         } else {
            switch (this.З) {
               case SELLMINE_OPEN:
                  if (!this.о(false)) {
                     this.щш();
                     return;
                  }

                  if (this.Рю >= 6) {
                     if (!BotMarketItemParser.фо()) {
                        this.щш();
                     } else {
                        this.Юъ(х8Й);
                     }

                     return;
                  }

                  this.Р8 = 0;
                  if (MC.player.containerMenu != MC.player.inventoryMenu) {
                     MC.player.closeContainer();
                     this.Рэ = 3;
                     return;
                  }

                  BotTaskContext.sendCommand(х8Ф);
                  this.Рю++;
                  this.З = BreadQuestRunner.CraftPhase.SELLMINE_CLICK_COAL;
                  this.Рэ = 8;
                  break;
               case SELLMINE_CLICK_COAL:
                  if (this.йм()) {
                     this.щш();
                     return;
                  }

                  if (!BotMarketItemParser.фу()) {
                     this.Р8++;
                     if (this.Р8 >= 100) {
                        this.щП();
                        this.必и = false;
                        this.Р8 = 0;
                        this.З = BreadQuestRunner.CraftPhase.SELLMINE_OPEN;
                        this.Рэ = 5;
                     }

                     return;
                  }

                  if (!BotMarketItemParser.фо()) {
                     this.щш();
                     return;
                  }

                  int var1 = BotMarketItemParser.ЪЭ();
                  if (var1 == -1) {
                     this.Р8++;
                     if (this.Р8 >= 100) {
                        this.щП();
                        this.必и = false;
                        this.Р8 = 0;
                        this.З = BreadQuestRunner.CraftPhase.SELLMINE_OPEN;
                        this.Рэ = 5;
                     }

                     return;
                  }

                  this.х(var1, 0);
                  this.щП();
                  this.必и = true;
                  this.Р8 = 0;
                  this.Рю = 0;
                  this.З = BreadQuestRunner.CraftPhase.SELLMINE_WAIT_CHAT;
                  this.Рэ = 5;
                  break;
               case SELLMINE_WAIT_CHAT:
                  this.Р8++;
                  if (this.Р8 >= 100) {
                     this.必и = false;
                     this.Р8 = 0;
                     this.щП();
                     if (BotMarketItemParser.фо() && !BotMarketItemParser.фШ()) {
                        this.З = BreadQuestRunner.CraftPhase.SELLMINE_OPEN;
                        this.Рэ = 5;
                     } else {
                        this.щш();
                     }
                  }
                  break;
               case SEARCH_WHEAT:
                  if (this.йм()) {
                     this.З = BreadQuestRunner.CraftPhase.SPAWN;
                     this.Рэ = 3;
                     return;
                  }

                  if (!InventoryItemReplenisher.иФ()) {
                     this.ц(BreadQuestRunner.CraftPhase.SEARCH_WHEAT);
                     return;
                  }

                  this.щ0();
                  this.щз();
                  int var2 = this.Юя();
                  BotTaskContext.log("§7Пшеница §f" + InventoryItemReplenisher.Ч(Items.WHEAT) + "§7/§f3§7 — докуем §f" + var2);
                  BotTaskContext.sendCommand(х8Ю);
                  this.З = BreadQuestRunner.CraftPhase.CLICK_WHEAT;
                  this.Рэ = 8;
                  break;
               case ENSURE_BUY_SPACE:
                  if (InventoryItemReplenisher.з(Items.WHEAT, Items.BREAD)) {
                     this.Рэ = 1;
                     return;
                  }

                  if (!InventoryItemReplenisher.иФ()) {
                     BotTaskContext.log(х8ъ);
                     this.Юъ(х8Л);
                     return;
                  }

                  this.З = this.field_429__jYzIIvLyXq7oEvne_ouXgMrNqnSoEol2p_6m474g;
                  this.Рэ = 3;
                  break;
               case CLICK_WHEAT:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     if (!this.йъ()) {
                        this.щз();
                        this.З = BreadQuestRunner.CraftPhase.SEARCH_WHEAT;
                        this.Рэ = 5;
                     } else {
                        this.Рэ = 5;
                     }

                     return;
                  }

                  int var3 = this.й(Items.WHEAT, х8O);
                  if (var3 == -1) {
                     if (!this.йъ()) {
                        this.щз();
                        this.З = BreadQuestRunner.CraftPhase.SEARCH_WHEAT;
                        this.Рэ = 5;
                     } else {
                        this.Рэ = 5;
                     }

                     return;
                  }

                  this.щз();
                  this.х(var3, 0);
                  this.Р2 = Math.max(0, this.Юя() - 1);
                  this.З = BreadQuestRunner.CraftPhase.BUY_MORE;
                  this.Рэ = 8;
                  break;
               case BUY_MORE:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     this.Рэ = 5;
                     return;
                  }

                  if (this.Р2 > 0) {
                     int var5 = this.ЮП();
                     if (var5 == -1) {
                        this.Рэ = 3;
                        return;
                     }

                     this.х(var5, 0);
                     this.Р2--;
                     this.Рэ = 1;
                     return;
                  }

                  this.щ0();
                  this.щН();
                  this.З = BreadQuestRunner.CraftPhase.CONFIRM_WHEAT;
                  this.Рэ = 1;
                  break;
               case CONFIRM_WHEAT:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     if (!this.йъ()) {
                        this.щз();
                        this.З = BreadQuestRunner.CraftPhase.SEARCH_WHEAT;
                        this.Рэ = 5;
                     } else {
                        this.Рэ = 5;
                     }

                     return;
                  }

                  this.Рь++;
                  if (this.Ю(Items.WHEAT, х8Т, BreadQuestRunner.CraftPhase.SEARCH_WHEAT)) {
                     return;
                  }

                  if (!this.西(Items.WHEAT, х8Ч)) {
                     if (this.Рь >= 80) {
                        this.щН();
                        this.щП();
                        this.З = BreadQuestRunner.CraftPhase.SEARCH_WHEAT;
                        this.Рэ = 5;
                        return;
                     }

                     this.Рэ = 2;
                     return;
                  }

                  this.щН();
                  this.щз();
                  this.必и = true;
                  this.Ре = 0;
                  this.З = BreadQuestRunner.CraftPhase.WAIT_BUY_WHEAT;
                  this.Рэ = 5;
                  break;
               case WAIT_BUY_WHEAT:
                  this.Ю(Items.WHEAT, х8в, BreadQuestRunner.CraftPhase.SEARCH_WHEAT, BreadQuestRunner.CraftPhase.CONFIRM_WHEAT);
                  break;
               case SPAWN:
                  BotTaskContext.sendCommand(х8ж);
                  this.З = BreadQuestRunner.CraftPhase.FIND_TABLE;
                  this.Рэ = 40;
                  break;
               case FIND_TABLE:
                  this.Я = BotTaskContext.findNearestBlock(32.0F, Blocks.CRAFTING_TABLE);
                  if (this.Я == null) {
                     this.Рэ = 20;
                     return;
                  }

                  this.З = BreadQuestRunner.CraftPhase.PATH_TABLE;
                  this.Рэ = 2;
                  break;
               case PATH_TABLE:
                  if (this.Я == null) {
                     this.З = BreadQuestRunner.CraftPhase.FIND_TABLE;
                     return;
                  }

                  if (MC.player.distanceToSqr((double)this.Я.getX() + 0.5, (double)this.Я.getY() + 0.5, (double)this.Я.getZ() + 0.5) <= 16.0) {
                     this.пЮ();
                     this.З = BreadQuestRunner.CraftPhase.OPEN_TABLE;
                     this.Рэ = 5;
                     return;
                  }

                  this.У(this.Я);
                  this.Рэ = 10;
                  break;
               case OPEN_TABLE:
                  if (MC.player.containerMenu instanceof CraftingMenu) {
                     this.З = BreadQuestRunner.CraftPhase.CRAFT_PLACE;
                     this.Рэ = 3;
                     return;
                  }

                  if (this.Я == null) {
                     this.З = BreadQuestRunner.CraftPhase.FIND_TABLE;
                     return;
                  }

                  this.Х(this.Я);
                  this.Рэ = 10;
                  break;
               case CRAFT_PLACE:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.З = BreadQuestRunner.CraftPhase.OPEN_TABLE;
                     this.Рэ = 5;
                     return;
                  }

                  if (!this.йэ()) {
                     this.Юъ(х8й);
                     return;
                  }

                  CraftingInventoryHelper.resetFillState();
                  this.З = BreadQuestRunner.CraftPhase.CRAFT_FILL;
                  this.Рэ = 3;
                  break;
               case CRAFT_FILL:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.З = BreadQuestRunner.CraftPhase.OPEN_TABLE;
                     return;
                  }

                  if (CraftingInventoryHelper.fillFreeSlots(Items.WHEAT, Items.BREAD)) {
                     this.Рэ = 1;
                     return;
                  }

                  this.З = BreadQuestRunner.CraftPhase.CRAFT_SPAM;
                  this.Рэ = 3;
                  break;
               case CRAFT_SPAM:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.З = BreadQuestRunner.CraftPhase.OPEN_TABLE;
                     this.Рэ = 5;
                     return;
                  }

                  if (!MC.player.containerMenu.getSlot(0).getItem().isEmpty() && !MC.player.containerMenu.getSlot(и[0]).getItem().isEmpty()) {
                     if (!CraftingInventoryHelper.isCraftingInventoryFull()) {
                        CraftingInventoryHelper.resetFillState();
                        this.З = BreadQuestRunner.CraftPhase.CRAFT_FILL;
                        this.Рэ = 1;
                        return;
                     }

                     for (int var4 = 0; var4 < 12; var4++) {
                        this.Ъ(0, 1, ContainerInput.QUICK_MOVE);
                     }

                     this.Рэ = 1;
                     break;
                  }

                  if (!this.йэ()) {
                     this.Рэ = 20;
                     return;
                  }

                  this.Рэ = 2;
                  return;
               case CLEANUP:
                  if (CraftingInventoryHelper.isCraftingMenuOpen()) {
                     if (this.Р6 <= 10) {
                        if (CraftingInventoryHelper.quickMoveCraftingSlot(this.Р6)) {
                           this.Р6++;
                           this.Рэ = 1;
                           return;
                        }

                        this.Р6 = 11;
                     }

                     if (CraftingInventoryHelper.consolidateCraftingInventory()) {
                        this.Рэ = 1;
                        return;
                     }
                  } else if (CraftingInventoryHelper.consolidatePlayerInventory()) {
                     this.Рэ = 1;
                     return;
                  }

                  CraftingInventoryHelper.resetClickTracker();
                  this.З = BreadQuestRunner.CraftPhase.CLEANUP_CLOSE;
                  this.Рэ = 1;
                  break;
               case CLEANUP_CLOSE:
                  this.щП();
                  if (MC.player.containerMenu != MC.player.inventoryMenu) {
                     this.Рэ = 2;
                     return;
                  }

                  this.пц();
            }
         }
      }
   }

   private boolean о(boolean var1) {
      if (this.йм()) {
         return false;
      } else {
         return !var1 && !BotMarketItemParser.фШ() ? BotMarketItemParser.фо() : false;
      }
   }

   public static boolean иГ(String var0) {
      return var0.contains(х86) && var0.contains(х88);
   }

   private void щН() {
      this.Рь = 0;
   }

   private boolean йъ() {
      this.Рм++;
      return this.Рм < 100;
   }

   private void пЮ() {
      if (!BotTaskContext.stop()) {
         BotNavigationFacade var1 = this.method_38();
         if (var1 != null) {
            try {
               var1.getGoals().setGoal(null);
               var1.getPathing().stop();
            } catch (Exception var3) {
            }
         }
      }
   }

   private int У(Item var1) {
      AbstractContainerMenu var2 = MC.player.containerMenu;

      for (int var3 = 10; var3 <= 45; var3++) {
         ItemStack var4 = var2.getSlot(var3).getItem();
         if (!var4.isEmpty() && var4.getItem() == var1) {
            return var3;
         }
      }

      return -1;
   }

   private String иЬ(String var1) {
      String var2 = ChatFormatting.stripFormatting(var1);
      return var2 == null ? "" : var2.replaceAll(х82, "");
   }

   private BotNavigationFacade method_38() {
      if (this.botNavigationFacade == null && MC.player != null) {
         this.botNavigationFacade = BotNavigationFacade.create().forPlayer(MC.player);
      }

      return this.botNavigationFacade;
   }

   private int й(Item var1, String var2) {
      AbstractContainerMenu var3 = MC.player.containerMenu;
      int var4 = Math.max(0, var3.slots.size() - 36);
      String var5 = var2 == null ? "" : var2.toLowerCase();

      for (int var6 = 0; var6 < var4; var6++) {
         ItemStack var7 = var3.getSlot(var6).getItem();
         if (!var7.isEmpty() && (var1 == null || var7.getItem() == var1)) {
            String var8 = this.г(var7).toLowerCase();
            if (!MarketListingText.hasBuyPrompt(var7) && !var8.contains(х8Я)) {
               if (!var5.isEmpty() && var8.contains(var5)) {
                  return var6;
               }

               if (var1 != null && var7.getItem() == var1) {
                  return var6;
               }
            }
         }
      }

      return this.М(var1);
   }

   private boolean 西(Item var1, String var2) {
      int var3 = this.у(var1, var2);
      if (var3 == -1) {
         return false;
      } else {
         this.х(var3, 0);
         this.РМ = var3;
         this.Ри++;
         return true;
      }
   }

   private BreadQuestRunner.CraftPhase method_42e__jYzIIvLyXq7oEvne_ouXgMrNqnSoEol2p_6m474g() {
      return this.йм() ? BreadQuestRunner.CraftPhase.SPAWN : BreadQuestRunner.CraftPhase.SEARCH_WHEAT;
   }

   private void Ю(BreadQuestRunner.CraftPhase var1) {
      BotTaskContext.log(х8З);
      this.必и = false;
      this.щ0();
      this.щН();
      this.щП();
      this.З = var1;
      this.Рэ = 5;
   }

   public static enum CraftPhase {
      IDLE,
      SELLMINE_OPEN,
      SELLMINE_CLICK_COAL,
      SELLMINE_WAIT_CHAT,
      SEARCH_WHEAT,
      ENSURE_BUY_SPACE,
      CLICK_WHEAT,
      BUY_MORE,
      CONFIRM_WHEAT,
      WAIT_BUY_WHEAT,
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
