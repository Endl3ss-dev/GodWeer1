package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
public final class BotMarketSeller implements MinecraftAccess {
   private static final String сЭф = new String("§7Не выставилось — пробуем другое");
   private static final String сЭл = new String("Не удалось выставить лот и нечего продать");
   private static final String сЭД = new String("вы получили");
   private static final String сЭШ = new String("маркет");
   private static final int ГИ = 8;
   private static final int Г9 = 0;
   private static final int Гк = 0;
   private static final int Г3 = 0;
   private static final int Г衣 = 0;
   private static final int ГХ = 0;
   private static final int Г1 = 0;
   private BotMarketSeller.SellPhase field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.IDLE;
   private int Гн;
   private int Г_;
   private int Г0;
   private int Гу;
   private int ГI;
   private int Гы = -1;
   private long 必Ж;
   private long 必Э;
   private long 必Й;
   private long 必Ф;
   private boolean фю;
   private int Гш;
   private BotMarketSeller.SellItem field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi;
   private Runnable ъ;
   private Runnable Л;
   private final InventoryClickTracker inventoryClickTracker = new InventoryClickTracker();
   private int Гц;
   private static final String сЭР = new String("монет");
   private static final String сЭз = new String("подали предметов");
   private static final String сЭр = new String("опыт работы");
   private static final String сЭГ = new String("уровень работы");
   private static final String сЭт = new String("на сумму");
   private static final String сЭА = new String("Сервер не подтвердил стекло в руке для продажи");
   private static final String сЭг = new String("Не удалось прочитать цену и нечего продать");
   private static final String сЭЖ = new String("Сервер не подтвердил стекло в руке для продажи");
   private static final String сЭЭ = new String("§7Лот не подтвердился — пробуем другое");
   private static final String сЭЙ = new String("Не удалось выставить лот и нечего продать");
   private static final String сЭФ = new String("Не удалось открыть /sellmine");
   private static final String сЭЮ = new String("§7Добор монет §7— /sellmine");
   private static final String сЭъ = new String("/sellmine");
   private static final long сЭЛ = -1L;
   private static final long сЭO = -1L;
   private static final String сЭТ = new String("общая стоимость");
   private static final long сЭЧ = -1L;
   private static final long сЭв = -1L;
   private static final String сЭж = new String("вы получили");
   private static final long сЭщ = -1L;
   private static final long сЭ7 = -1L;
   private static final long сЭl = -1L;
   private static final String сЭо = new String("[^0-9]");
   private static final long сЭЪ = -1L;
   private static final long сЭй = -1L;
   private static final String сЭЯ = new String("не удалось выставить");
   private static final String сЭЦ = new String("нельзя выставить");
   private static final String сЭ4 = new String("ошибка при выставлении");
   private static final String сЭя = new String("недостаточно");
   private static final String сЭ5 = new String("предмет");
   private static final String сЭэ = new String("пусто в руке");
   private static final long сЭ2 = -1L;
   private static final long сЭ6 = -1L;
   private static final String сЭ8 = new String("стекло");
   private static final String сЭю = new String("стекло");
   private static final String сЭм = new String("стекло");
   private static final String сЭь = new String("дубовое бревно");
   private static final String сЭи = new String("дубов");
   private static final String сЭе = new String("дубовые брёвна");
   private static final String сЭМ = new String("_");
   private static final String сЭч = new String("печь");
   private static final String сЭп = new String("печь");
   private static final String сЭЫ = new String("печь");
   private static final String сЭ诶 = new String("стол лучника");
   private static final String сЭБ = new String("лучник");
   private static final String сЭ西 = new String("стол лучника");
   private static final String сЭК = new String("стол картографа");
   private static final String сЭ弟 = new String("картограф");
   private static final String сЭО = new String("стол картографа");
   private static final String сЭВ = new String("железный слиток");
   private static final String сЭЬ = new String("железн");
   private static final String сЭУ = new String("железный слиток");
   private static final String сЭб = new String("жареная баранина");
   private static final String сЭС = new String("баран");
   private static final String сЭд = new String("жареная баранина");
   private static final String сЭИ = new String("жареная говядина");
   private static final String сЭ9 = new String("говяд");
   private static final String сЭк = new String("жареная говядина");
   private static final String сЭ3 = new String("жареная свинина");
   private static final String сЭ衣 = new String("свинин");
   private static final String сЭХ = new String("жареная свинина");
   private static final String сЭ1 = new String("жареная курица");
   private static final String сЭн = new String("куриц");
   private static final String сЭ_ = new String("жареная курица");
   private static final String сЭ0 = new String("жареный кролик");
   private static final String сЭу = new String("кролик");
   private static final String сЭI = new String("жареный кролик");
   private static final String сЭы = new String("жареный лосось");
   private static final String сЭш = new String("лосос");
   private static final String сЭц = new String("жареный лосось");
   private static final String сЙЕ = new String("жареная треска");
   private static final String сЙЗ = new String("треск");
   private static final String сЙН = new String("жареная треска");
   private static final String сЙЩ = new String("сырая баранина");
   private static final String сЙа = new String("баран");
   private static final String сЙс = new String("сырая баранина");
   private static final String сЙх = new String("сырая говядина");
   private static final String сЙ必 = new String("говяд");
   private static final String сЙП = new String("сырая говядина");
   private static final String сЙф = new String("сырая свинина");
   private static final String сЙл = new String("свинин");
   private static final String сЙД = new String("сырая свинина");
   private static final String сЙШ = new String("сырая курица");
   private static final String сЙР = new String("куриц");
   private static final String сЙз = new String("сырая курица");
   private static final long сЙр = -1L;
   private static final long сЙГ = -1L;
   private static final String сЙт = new String("итого");
   private static final String сЙА = new String("стоимость");
   private static final String сЙг = new String("цена");
   private static final String сЙЖ = new String("товар по");
   private static final String сЙЭ = new String("монет");
   private static final String сЙЙ = new String("[^0-9]");
   private static final String сЙФ = new String("недостаточно средств");
   private static final String сЙЮ = new String("не хватает");
   private static final String сЙъ = new String("монет");
   private static final String сЙЛ = new String("мало денег");
   private static final String сЙO = new String("недостаточно монет");
   private static final String сЙТ = new String("_log");
   private static final String сЙЧ = new String("_stem");
   private static final String сЙв = new String("_wood");
   private static final String сЙж = new String("_hyphae");
   private static final String сЙщ = new String("минимальная цена");
   private static final String сЙ7 = new String("количество предметов на маркете");
   private static final String сЙl = new String("товар по");
   private static final String сЙо = new String("итого");
   private static final String сЙЪ = new String("минимальная цена");
   private static final String сЙй = new String("мин. цена");
   private static final String сЙЯ = new String("мин цена");
   private static final String сЙЦ = new String("цена от");
   private static final String сЙ4 = new String("цена");
   private static final String сЙя = new String("минимал");
   private static final String сЙ5 = new String("[^0-9]");
   private static final String сЙэ = new String("§[0-9a-fk-or]");
   private static final String сЙ2 = new String("(\\d[\\d\\s,]*)");
   private static final String сЙ6 = new String("на сумму[:\\s]*([\\d\\s,  ]+)");
   private static final String сЙ8 = new String("общая стоимость[:\\s]*([\\d\\s,  ]+)");
   private static final String сЙю = new String("вы получили[:\\s]*([\\d\\s,  ]+)");
   private static final Pattern ЕЕ = Pattern.compile(сЙ2);
   private static final Pattern ЕЗ = Pattern.compile(сЙ6, 66);
   private static final Pattern ЕН = Pattern.compile(сЙ8, 66);
   private static final Pattern ЕЩ = Pattern.compile(сЙю, 66);

   private static long 诶(String var0) {
      if (var0 == null) {
         return -1L;
      } else {
         String var1 = var0.replaceAll(сЭо, "");
         if (var1.isEmpty()) {
            return -1L;
         } else {
            try {
               return Long.parseLong(var1);
            } catch (NumberFormatException var3) {
               return -1L;
            }
         }
      }
   }

   boolean method_30(long var1, Runnable var3, Runnable var4) {
      this.щГ();
      this.必Ж = Math.max(0L, var1);
      this.ъ = var3;
      this.Л = var4;
      long var5 = BotMarketItemParser.method_434__long();
      this.必Э = Math.max(0L, var5);
      this.必Й = 0L;
      this.必Ф = 0L;
      this.фю = false;
      return this.Iй();
   }

   static boolean Х5(ItemStack var0) {
      return var0 != null && !var0.isEmpty() ? Х弟(MarketListingText.tooltipText(var0).toLowerCase()) : false;
   }

   private void щ必() {
      this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.BALANCE_SYNC;
      this.Гн = 20;
   }

   void method_30_42e(String var1) {
      if (this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb == BotMarketSeller.SellPhase.WAIT) {
         long var6 = Щ(var1);
         if (var6 > 0L) {
            this.必Ф = Math.max(this.必Ф, var6);
            this.фю = true;
            BotTaskContext.log("§7Лот выставлен на §f" + var6 + "§7 — ждём покупки");
         } else if (Х4(var1)) {
            BotTaskContext.log(сЭф);
            this.必Ф = 0L;
            this.фю = false;
            if (!this.Iй()) {
               this.method_30_42c(сЭл);
            }
         } else if (var1.contains(сЭД) && (var1.contains(сЭШ) || var1.contains(сЭР))) {
            long var4 = Я(var1);
            if (var4 <= 0L) {
               var4 = д(var1);
            }

            if (var4 > 0L) {
               this.必Й += var4;
            }

            this.必Ф = 0L;
            this.фю = false;
            this.щэ();
            this.щ必();
         }
      } else if (this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb == BotMarketSeller.SellPhase.SELLMINE_WAIT
         && (var1.contains(сЭз) || var1.contains(сЭр) || var1.contains(сЭГ) || var1.contains(сЭт))) {
         long var2 = д(var1);
         if (var2 > 0L) {
            this.必Й += var2;
         }

         this.щэ();
         this.щ必();
      }
   }

   boolean Iс() {
      return this.inventoryClickTracker.hasFailed();
   }

   private static BotMarketSeller.SellItem method_445__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi() {
      for (BotMarketSeller.SellItem var4 : new BotMarketSeller.SellItem[]{
         new BotMarketSeller.SellItem(Items.COOKED_MUTTON, сЭб, сЭС, сЭд),
         new BotMarketSeller.SellItem(Items.COOKED_BEEF, сЭИ, сЭ9, сЭк),
         new BotMarketSeller.SellItem(Items.COOKED_PORKCHOP, сЭ3, сЭ衣, сЭХ),
         new BotMarketSeller.SellItem(Items.COOKED_CHICKEN, сЭ1, сЭн, сЭ_),
         new BotMarketSeller.SellItem(Items.COOKED_RABBIT, сЭ0, сЭу, сЭI),
         new BotMarketSeller.SellItem(Items.COOKED_SALMON, сЭы, сЭш, сЭц),
         new BotMarketSeller.SellItem(Items.COOKED_COD, сЙЕ, сЙЗ, сЙН),
         new BotMarketSeller.SellItem(Items.MUTTON, сЙЩ, сЙа, сЙс),
         new BotMarketSeller.SellItem(Items.BEEF, сЙх, сЙ必, сЙП),
         new BotMarketSeller.SellItem(Items.PORKCHOP, сЙф, сЙл, сЙД),
         new BotMarketSeller.SellItem(Items.CHICKEN, сЙШ, сЙР, сЙз)
      }) {
         if (InventoryItemReplenisher.з(var4.с, 1)) {
            return var4;
         }
      }

      return null;
   }

   private static String method_30_8bf6(String var0) {
      String var1 = ChatFormatting.stripFormatting(var0);
      return var1 == null ? "" : var1.replaceAll(сЙэ, "");
   }

   private int Я(Item var1, String var2) {
      AbstractContainerMenu var5 = MC.player.containerMenu;
      int var6 = Math.max(0, var5.slots.size() - 36);
      String var7 = var2 == null ? "" : var2.toLowerCase();

      for (int var4 = 0; var4 < var6; var4++) {
         ItemStack var3 = var5.getSlot(var4).getItem();
         if (!var3.isEmpty() && (var1 == null || var3.getItem() == var1)) {
            String var8 = MarketListingText.tooltipText(var3).toLowerCase();
            if (!MarketListingText.isLoading(var3)
               && (var7.isEmpty() || var8.contains(var7) || var3.getItem() == var1)
               && (
                  var8.contains(сЙщ)
                     || var8.contains(сЙ7)
                     || MarketListingText.hasBuyPrompt(var3)
                     || var8.contains(сЙl)
                     || var8.contains(сЙо)
                     || var3.getItem() == var1
               )) {
               return var4;
            }
         }
      }

      for (int var10 = 0; var10 < var6; var10++) {
         ItemStack var9 = var5.getSlot(var10).getItem();
         if (!var9.isEmpty() && var9.getItem() == var1 && !MarketListingText.isLoading(var9)) {
            return var10;
         }
      }

      return -1;
   }

   static long х(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         long var1 = Ч(var0);
         boolean var3 = Х5(var0);
         if (var3 || var1 > 0L && !Ъ(var1)) {
            return var1 > 0L ? var1 : 1L;
         } else {
            return -1L;
         }
      } else {
         return -1L;
      }
   }

   void щГ() {
      this.inventoryClickTracker.reset();
      this.Гц = 0;
      this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.IDLE;
      this.Гн = 0;
      this.Г_ = 0;
      this.Г0 = 0;
      this.Гш = 0;
      this.Гу = 0;
      this.ГI = 0;
      this.Гы = -1;
      this.必Ж = 0L;
      this.必Э = 0L;
      this.必Й = 0L;
      this.必Ф = 0L;
      this.фю = false;
      this.field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi = null;
      this.ъ = null;
      this.Л = null;
   }

   boolean I(Item var1) {
      if (MC.player.containerMenu != MC.player.inventoryMenu) {
         MC.player.closeContainer();
         return false;
      } else {
         InventoryMenu var2 = MC.player.inventoryMenu;
         if (!this.inventoryClickTracker.isPending(var2) && !this.inventoryClickTracker.hasFailed()) {
            if (!var2.getCarried().isEmpty()) {
               return false;
            } else {
               int var3 = -1;
               int var4 = 0;

               for (int var5 = 0; var5 < 36; var5++) {
                  ItemStack var6 = MC.player.getInventory().getItem(var5);
                  if (var6.is(var1) && var6.getCount() > var4) {
                     var3 = var5;
                     var4 = var6.getCount();
                  }
               }

               if (var3 < 0) {
                  return false;
               } else if (var3 >= 9) {
                  this.inventoryClickTracker.trySwapHotbar(var2, var3, MC.player.getInventory().selected);
                  return false;
               } else {
                  MC.player.getInventory().selected = var3;
                  MC.player.connection.send(new ServerboundSetCarriedItemPacket(var3));
                  this.Гц = 0;
                  return MC.player.getMainHandItem().is(var1);
               }
            }
         } else {
            return false;
         }
      }
   }

   private static long д(String var0) {
      if (var0 == null) {
         return -1L;
      } else {
         Matcher var1 = ЕЗ.matcher(var0);
         return !var1.find() ? -1L : 诶(var1.group(1));
      }
   }

   private int а(ItemStack var1) {
      int var2 = -1;

      for (Component var4 : BotTaskContext.getTooltip(var1)) {
         String var6 = method_30_8bf6(var4.getString()).toLowerCase();
         boolean var7 = var6.contains(сЙЪ) || var6.contains(сЙй) || var6.contains(сЙЯ) || var6.contains(сЙЦ) || var6.contains(сЙ4) && var6.contains(сЙя);
         Matcher var5;
         if (var7 && (var5 = ЕЕ.matcher(var6)).find()) {
            try {
               int var8 = Integer.parseInt(var5.group(1).replaceAll(сЙ5, ""));
               if (var8 > var2) {
                  var2 = var8;
               }
            } catch (NumberFormatException var9) {
            }
         }
      }

      return var2;
   }

   private boolean Iй() {
      long var1 = this.method_42d__long();
      long var3 = Math.max(0L, this.必Ж - var1);
      if (this.必Ф > 0L && this.必Ф >= var3 && var3 > 0L) {
         this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.WAIT;
         this.Г0 = 0;
         this.Гн = 5;
         return true;
      } else {
         this.field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi = method_30__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi();
         if (this.field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi != null) {
            this.Гы = -1;
            this.Г_ = 0;
            this.Г0 = 0;
            this.фю = false;
            this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.HOLD;
            this.Гн = 2;
            return true;
         } else if (BotMarketItemParser.фо()) {
            this.field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi = null;
            this.Гу = 0;
            this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.SELLMINE_OPEN;
            this.Гн = 2;
            return true;
         } else {
            return false;
         }
      }
   }

   static boolean Ъ(long var0) {
      if (var0 <= 0L) {
         return true;
      } else {
         long var2 = BotMarketItemParser.method_434__long();
         return var2 < 0L || var2 >= var0;
      }
   }

   private static boolean Х4(String var0) {
      return var0 == null
         ? false
         : var0.contains(сЭЯ) || var0.contains(сЭЦ) || var0.contains(сЭ4) || var0.contains(сЭя) && var0.contains(сЭ5) || var0.contains(сЭэ);
   }

   private static long Я(String var0) {
      if (var0 != null && var0.contains(сЭж)) {
         Matcher var1 = ЕЩ.matcher(var0);
         if (var1.find()) {
            return 诶(var1.group(1));
         } else {
            Matcher var2 = ЕЕ.matcher(var0);
            return var2.find() ? 诶(var2.group(1)) : -1L;
         }
      } else {
         return -1L;
      }
   }

   private static Item method_423__Item_14b9q8u() {
      if (MC.player == null) {
         return null;
      } else {
         for (int var0 = 0; var0 < 36; var0++) {
            ItemStack var1 = MC.player.getInventory().getItem(var0);
            if (!var1.isEmpty() && 诶(var1.getItem())) {
               return var1.getItem();
            }
         }

         ItemStack var2 = MC.player.getOffhandItem();
         return !var2.isEmpty() && 诶(var2.getItem()) ? var2.getItem() : null;
      }
   }

   void щк() {
      if (this.Iу() && MC.player != null) {
         if (this.Гн > 0) {
            this.Гн--;
         } else {
            switch (this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb) {
               case HOLD:
                  if (!this.I(this.field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi.с)) {
                     if (this.inventoryClickTracker.hasFailed() || ++this.Гц > 200) {
                        this.method_30_42c(сЭА);
                     }

                     return;
                  }

                  this.Г_ = 0;
                  BotTaskContext.sendCommand("/market search " + this.field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi.必д);
                  this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.SEARCH;
                  this.Гн = 8;
                  break;
               case SEARCH:
                  this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.READ;
                  this.Гн = 1;
                  break;
               case READ:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     if (++this.Г_ >= 100) {
                        this.Г_ = 0;
                        this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.HOLD;
                        this.Гн = 5;
                     } else {
                        this.Гн = 5;
                     }

                     return;
                  }

                  int var9 = this.Я(this.field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi.с, this.field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi.必И);
                  if (var9 == -1) {
                     if (++this.Г_ >= 100) {
                        this.method_30_42c("Нет лотов: " + this.field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi.必9);
                     } else {
                        this.Гн = 5;
                     }

                     return;
                  }

                  ItemStack var11 = ((Slot)MC.player.containerMenu.slots.get(var9)).getItem();
                  if (MarketListingText.isLoading(var11)) {
                     if (++this.Г_ >= 100) {
                        this.Г_ = 0;
                        this.щэ();
                        this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.HOLD;
                        this.Гн = 5;
                     } else {
                        this.Гн = 2;
                     }

                     return;
                  }

                  this.Г_ = 0;
                  this.Гы = this.а(var11);
                  if (this.Гы <= 1) {
                     BotTaskContext.log("§7Не прочитали цену: §f" + this.field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi.必9 + "§7 — дальше");
                     this.щэ();
                     if (!this.Iй()) {
                        this.method_30_42c(сЭг);
                     }

                     return;
                  }

                  this.щэ();
                  this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.SELL;
                  this.Гн = 3;
                  break;
               case SELL:
                  if (!this.I(this.field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi.с)) {
                     if (this.inventoryClickTracker.hasFailed() || ++this.Гц > 200) {
                        this.method_30_42c(сЭЖ);
                     }

                     return;
                  }

                  int var8 = Math.max(1, this.Гы - 1);
                  int var10 = Math.max(1, MC.player.getMainHandItem().getCount());
                  this.必Ф = (long)var8 * (long)var10;
                  this.фю = false;
                  BotTaskContext.log(
                     "§7Продаём §f"
                        + this.field_417__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi.必9
                        + " §7по §f"
                        + var8
                        + "§7 (ждём покупки ~§f"
                        + this.必Ф
                        + "§7)"
                  );
                  BotTaskContext.sendCommand("/market sell " + var8);
                  this.Г0 = 0;
                  this.Гш = 0;
                  this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.WAIT;
                  this.Гн = 5;
                  break;
               case WAIT:
                  this.Г0++;
                  this.Гш++;
                  long var2 = this.method_42d__long();
                  if (this.必Ж > 0L && var2 >= this.必Ж) {
                     this.щэ();
                     this.щ必();
                  } else {
                     long var4 = Math.max(0L, this.必Ж - var2);
                     boolean var7 = this.必Ф > 0L && this.必Ф >= var4;
                     if (this.Гш >= 300) {
                        this.Гш = 0;
                        BotTaskContext.log("§7Ждём покупки лота §f" + var2 + "§7/§f" + this.必Ж + (this.必Ф > 0L ? " §8(выставлено ~" + this.必Ф + ")" : ""));
                     }

                     if (this.Г0 >= 6000) {
                        if (!var7 && !this.фю) {
                           BotTaskContext.log(сЭЭ);
                           this.必Ф = 0L;
                           if (!this.Iй()) {
                              this.method_30_42c(сЭЙ);
                           }
                        } else {
                           this.method_30_42c("Лот не купили за 5 мин (§f" + var2 + "§7/§f" + this.必Ж + "§7)");
                        }
                     }
                  }
                  break;
               case SELLMINE_OPEN:
                  if (!BotMarketItemParser.фо()) {
                     this.щл();
                     return;
                  }

                  if (this.ГI >= 4) {
                     this.method_30_42c(сЭФ);
                     return;
                  }

                  if (MC.player.containerMenu != MC.player.inventoryMenu) {
                     MC.player.closeContainer();
                     this.Гн = 3;
                     return;
                  }

                  BotTaskContext.log(сЭЮ);
                  BotTaskContext.sendCommand(сЭъ);
                  this.ГI++;
                  this.Гу = 0;
                  this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.SELLMINE_CLICK;
                  this.Гн = 8;
                  break;
               case SELLMINE_CLICK:
                  if (!BotMarketItemParser.фу()) {
                     this.Гу++;
                     if (this.Гу >= 100) {
                        this.щэ();
                        this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.SELLMINE_OPEN;
                        this.Гн = 5;
                     }

                     return;
                  }

                  int var1 = BotMarketItemParser.ЪЭ();
                  if (var1 == -1) {
                     this.щэ();
                     this.щл();
                     return;
                  }

                  InventoryMenuActions.clickSlot(MC.player.containerMenu, var1, 0, ClickType.PICKUP);
                  this.щэ();
                  this.Гу = 0;
                  this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.SELLMINE_WAIT;
                  this.Гн = 5;
                  break;
               case SELLMINE_WAIT:
                  this.Гу++;
                  if (this.Гу >= 100) {
                     this.щэ();
                     this.щ必();
                  }
                  break;
               case BALANCE_SYNC:
                  this.щл();
            }
         }
      }
   }

   static long Ч(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         long var1 = -1L;

         for (Component var4 : BotTaskContext.getTooltip(var0)) {
            String var7 = method_30_8bf6(var4.getString()).toLowerCase().trim();
            Matcher var5;
            if (!var7.isEmpty()
               && (var7.contains(сЙт) || var7.contains(сЙА) || var7.contains(сЙг) || var7.contains(сЙЖ) || var7.contains(сЙЭ))
               && (var5 = ЕЕ.matcher(var7)).find()) {
               try {
                  long var8 = Long.parseLong(var5.group(1).replaceAll(сЙЙ, ""));
                  if (var8 > var1) {
                     var1 = var8;
                  }
               } catch (NumberFormatException var9) {
               }
            }
         }

         return var1;
      } else {
         return -1L;
      }
   }

   private void щэ() {
      if (MC.player != null && MC.player.containerMenu != MC.player.inventoryMenu) {
         MC.player.closeContainer();
      }
   }

   private void method_30_42c(String var1) {
      Runnable var2 = this.Л;
      this.щГ();
      BotTaskContext.log("§c" + var1);
      if (var2 != null) {
         var2.run();
      }
   }

   void щO() {
      this.щГ();
   }

   static boolean I2() {
      return method_30__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi() != null || BotMarketItemParser.фо();
   }

   private static long Щ(String var0) {
      if (var0 != null && var0.contains(сЭТ)) {
         Matcher var1 = ЕН.matcher(var0);
         return !var1.find() ? -1L : 诶(var1.group(1));
      } else {
         return -1L;
      }
   }

   static BotMarketSeller.SellItem method_30__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi() {
      if (InventoryItemReplenisher.з(Items.GLASS, 1)) {
         return new BotMarketSeller.SellItem(Items.GLASS, сЭ8, сЭю, сЭм);
      } else if (InventoryItemReplenisher.з(Items.OAK_LOG, 1)) {
         return new BotMarketSeller.SellItem(Items.OAK_LOG, сЭь, сЭи, сЭе);
      } else {
         Item var0 = method_423__Item_14b9q8u();
         if (var0 != null) {
            String var3 = х(var0);
            String var4 = var3.replace('_', ' ');
            return new BotMarketSeller.SellItem(var0, var4, var3.split(сЭМ)[0], var3);
         } else {
            BotMarketSeller.SellItem var1 = method_412__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi();
            if (var1 != null) {
               return var1;
            } else {
               BotMarketSeller.SellItem var2 = method_445__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi();
               return var2 != null ? var2 : null;
            }
         }
      }
   }

   boolean Iу() {
      return this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb != BotMarketSeller.SellPhase.IDLE;
   }

   private long method_42d__long() {
      long var1 = BotMarketItemParser.method_434__long();
      long var3 = this.必Э + this.必Й;
      return var1 < 0L ? var3 : Math.max(var1, var3);
   }

   static boolean Х弟(String var0) {
      return var0 != null && (var0.contains(сЙФ) || var0.contains(сЙЮ) && var0.contains(сЙъ) || var0.contains(сЙЛ) || var0.contains(сЙO));
   }

   private void щл() {
      long var2 = this.method_42d__long();
      boolean var1 = this.必Ж > 0L && var2 < this.必Ж;
      if (var1) {
         long var7 = this.必Ж - var2;
         if (this.必Ф >= var7 && this.必Ф > 0L) {
            BotTaskContext.log("§7Ждём покупки выставленного лота §f" + var2 + "§7/§f" + this.必Ж);
            this.field_417__WXhJyfCKHsaoyeYq_Z8hFGhFt4KxV1QIW_1up38vb = BotMarketSeller.SellPhase.WAIT;
            this.Г0 = 0;
            this.Гш = 0;
            this.Гн = 10;
         } else {
            BotTaskContext.log("§7Ещё мало монет §f" + var2 + "§7/§f" + this.必Ж + "§7 — ещё продажа");
            if (!this.Iй()) {
               this.method_30_42c("Мало монет §f" + var2 + "§7/§f" + this.必Ж + "§7 и нечего продать");
            }
         }
      } else {
         Runnable var5 = this.ъ;
         this.щГ();
         if (var5 != null) {
            var5.run();
         }
      }
   }

   private static String х(Item var0) {
      ResourceLocation var1 = BuiltInRegistries.ITEM.getKey(var0);
      return var1 == null ? "" : var1.getPath();
   }

   private static BotMarketSeller.SellItem method_412__WXhJyfCKHsaoyeYq_jOUrhcVuF3OARH5M_o2hfwi() {
      for (BotMarketSeller.SellItem var4 : new BotMarketSeller.SellItem[]{
         new BotMarketSeller.SellItem(Items.FURNACE, сЭч, сЭп, сЭЫ),
         new BotMarketSeller.SellItem(Items.FLETCHING_TABLE, сЭ诶, сЭБ, сЭ西),
         new BotMarketSeller.SellItem(Items.CARTOGRAPHY_TABLE, сЭК, сЭ弟, сЭО),
         new BotMarketSeller.SellItem(Items.IRON_INGOT, сЭВ, сЭЬ, сЭУ)
      }) {
         if (InventoryItemReplenisher.з(var4.с, 1)) {
            return var4;
         }
      }

      return null;
   }

   private static boolean 诶(Item var0) {
      String var1 = х(var0);
      return var1.endsWith(сЙТ) || var1.endsWith(сЙЧ) || var1.endsWith(сЙв) || var1.endsWith(сЙж);
   }

   static final class SellItem {
      final Item с;
      final String 必д;
      final String 必И;
      final String 必9;

      SellItem(Item var1, String var2, String var3, String var4) {
         this.с = var1;
         this.必д = var2;
         this.必И = var3;
         this.必9 = var4;
      }
   }

   static enum SellPhase {
      IDLE,
      HOLD,
      SEARCH,
      READ,
      SELL,
      WAIT,
      SELLMINE_OPEN,
      SELLMINE_CLICK,
      SELLMINE_WAIT,
      BALANCE_SYNC;
   }
}
