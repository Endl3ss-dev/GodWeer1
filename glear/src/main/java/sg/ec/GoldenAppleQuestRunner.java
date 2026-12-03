package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class GoldenAppleQuestRunner implements MinecraftAccess {
   private static final String ЕЙЭ = new String("?");
   private static final int Шф = 8;
   private static final int Шл = 0;
   private static final int ШД = 0;
   private static final int ШШ = 0;
   private static final int ШР = 0;
   private static final int Шз = 0;
   private static final int Шр = 0;
   private static final int ШГ = 0;
   private static final int Шт = 0;
   private static final int ША = 0;
   private static final int Шг = 0;
   private static final int ШЖ = 0;
   private static final int ШЭ = 0;
   private static final int ШЙ = 0;
   private static final int ШФ = 0;
   private static final String ЕЙЙ = new String("Мало монет и нечего продать (стекло/брёвна/еда/уголь)");
   private static final String ЕЙФ = new String("Мало монет и нечего продать (стекло/брёвна/еда/уголь)");
   private static final int Шъ = 0;
   private static final int ШЛ = 0;
   private GoldenAppleQuestRunner.CraftPhase З = GoldenAppleQuestRunner.CraftPhase.IDLE;
   private int ШO;
   private int ШТ;
   private int ШЧ;
   private int Шв = -1;
   private BlockPos о;
   private BotNavigationFacade botNavigationFacade;
   private boolean 必ф;
   private boolean 必л;
   private int Шж;
   private int Шщ;
   private int Ш7;
   private int Шl;
   private int Шо;
   private int ШЪ;
   private int Шй;
   private int ШЯ = -1;
   private final BotMarketSeller field_41d__WXhJyfCKHsaoyeYq_g48re3 = new BotMarketSeller();
   private GoldenAppleQuestRunner.CraftPhase field_41d__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4 = GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE;
   private GoldenAppleQuestRunner.CraftPhase field_429__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4 = GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD;
   private long со;
   private Runnable т;
   private Runnable А;
   private static final String ЕЙЮ = new String("§7Лот купили раньше — ищем заново");
   private static final String ЕЙъ = new String("§7Инв полный — освобождаем слот");
   private static final String ЕЙЛ = new String("§aКвест выполнен §7— Золотые яблоки");
   private static final String ЕЙO = new String("скрафтить");
   private static final String ЕЙТ = new String("золот");
   private static final String ЕЙЧ = new String("яблок");
   private static final String ЕЙв = new String("не выполнено");
   private static final String ЕЙж = new String("выполнено");
   private static final String ЕЙщ = new String("выполнено");
   private static final String ЕЙ7 = new String("не выполнено");
   private static final String ЕЙl = new String("§aКвест выполнен §7— Золотые яблоки");
   private static final String ЕЙо = new String("выполнено");
   private static final String ЕЙЪ = new String("скрафтить");
   private static final String ЕЙй = new String("яблок");
   private static final String ЕЙЯ = new String("купили");
   private static final String ЕЙЦ = new String("предмет");
   private static final String ЕЙ4 = new String("вы получили");
   private static final String ЕЙя = new String("маркет");
   private static final String ЕЙ5 = new String("купили");
   private static final String ЕЙэ = new String("предмет");
   private static final String ЕЙ2 = new String("подали предметов");
   private static final String ЕЙ6 = new String("опыт работы");
   private static final String ЕЙ8 = new String("уровень работы");
   private static final String ЕЙю = new String("не выполнено");
   private static final String ЕЙм = new String("выполнено");
   private static final String ЕЙь = new String("золот");
   private static final String ЕЙи = new String("яблок");
   private static final String ЕЙе = new String("скрафтить");
   private static final String ЕЙМ = new String("яблок");
   private static final String ЕЙч = new String("Не удалось открыть /sellmine");
   private static final String ЕЙп = new String("/sellmine");
   private static final String ЕЙЫ = new String("/market search Яблоко");
   private static final String ЕЙ诶 = new String("яблоко");
   private static final String ЕЙБ = new String("яблоко");
   private static final String ЕЙ西 = new String("яблоко");
   private static final String ЕЙК = new String("яблоко");
   private static final String ЕЙ弟 = new String("/market search стекло");
   private static final String ЕЙО = new String("стекло");
   private static final String ЕЙВ = new String("Не удалось прочитать цену стекла");
   private static final String ЕЙЬ = new String("Сервер не подтвердил стекло в руке для продажи");
   private static final String ЕЙУ = new String("/market search золотой слиток");
   private static final String ЕЙб = new String("§cНет места в инвентаре для покупки");
   private static final String ЕЙС = new String("Нет места в инвентаре");
   private static final String ЕЙд = new String("золот");
   private static final String ЕЙИ = new String("золот");
   private static final String ЕЙ9 = new String("золот");
   private static final String ЕЙк = new String("золот");
   private static final String ЕЙ3 = new String("/spawn");
   private static final String ЕЙ0 = new String("Нет яблока или слитков для крафта");
   private static final String ЕЙу = new String("минимальная цена");
   private static final String ЕЙI = new String("купить");
   private static final float ЕЙ衣 = 32.0F;
   private static final double ЕЙХ = 0.5;
   private static final double ЕЙ1 = 0.5;
   private static final double ЕЙн = 0.5;
   private static final double ЕЙ_ = 16.0;
   private static final String ЕЙы = new String("товар");
   private static final String ЕЙш = new String("минимальная цена");
   private static final String ЕЙц = new String("количество предметов на маркете");
   private static final String ЕФЕ = new String("товар по");
   private static final String ЕФЗ = new String("итого");
   private static final String ЕФН = new String("купить больше");
   private static final String ЕФЩ = new String("минимальная цена");
   private static final String ЕФа = new String("[^0-9]");
   private static final String ЕФф = new String("§[0-9a-fk-or]");
   private static final String ЕФл = new String("скрафтить");
   private static final String ЕФД = new String("золот");
   private static final double ЕФс = 2.0;
   private static final double ЕФх = 0.5;
   private static final double ЕФ必 = 0.5;
   private static final double ЕФП = 0.5;
   private static final String ЕФШ = new String("яблок");
   private static final String ЕФР = new String("Не удалось набрать монеты продажей");
   private static final String ЕФз = new String("(\\d[\\d\\s,]*)");
   private static final Pattern У = Pattern.compile(ЕФз);
   private static final int[] я = new int[]{1, 2, 3, 4, 6, 7, 8, 9};
   private static final int ШЮ = я.length;

   private int ь(ItemStack var1) {
      for (Component var3 : BotTaskContext.getTooltip(var1)) {
         String sx = this.ЫП(var3.getString()).toLowerCase();
         if (sx.contains(ЕФЩ)) {
            Matcher sxx = У.matcher(sx);
            if (sxx.find()) {
               try {
                  return Integer.parseInt(sxx.group(1).replaceAll(ЕФа, ""));
               } catch (NumberFormatException var7) {
               }
            }
         }
      }

      return -1;
   }

   private int л(Item var1) {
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

   private void Ш西() {
      if (MC.player != null && MC.player.containerMenu != MC.player.inventoryMenu) {
         MC.player.closeContainer();
      }
   }

   private void ъ(BlockPos var1) {
      if (!BotTaskContext.comeWithin(var1, 2.0)) {
         BotNavigationFacade var2 = this.method_42d__x9Q0Kd2hVnY8zBNv_10qgqdo();
         if (var2 != null) {
            var2.getGoals().comeWithin(new BotNavigationFacade.GoalWithin(var1, 2));
         }
      }
   }

   private void Шм() {
      this.ШЪ = 0;
      this.Шй = 0;
      this.ШЯ = -1;
   }

   private int Цо() {
      return Math.max(0, ШЮ - InventoryItemReplenisher.Ч(Items.GOLD_INGOT));
   }

   private int l(Item var1, String var2) {
      AbstractContainerMenu var3 = MC.player.containerMenu;
      int var4 = Math.max(0, var3.slots.size() - 36);
      String var5 = var2 == null ? "" : var2.toLowerCase();
      int var6 = -1;
      int var7 = -1;

      for (int var8 = 0; var8 < var4; var8++) {
         ItemStack var9 = var3.getSlot(var8).getItem();
         if (!var9.isEmpty() && (var1 == null || var9.getItem() == var1) && (var1 != Items.APPLE || var9.getItem() != Items.GOLDEN_APPLE)) {
            String var10 = this.Ь(var9).toLowerCase();
            if ((var5.isEmpty() || var10.contains(var5) || var9.getItem() == var1) && MarketListingText.isMarketEntry(var9)) {
               if (var1 != Items.GOLD_INGOT) {
                  return var8;
               }

               int var11 = var9.getCount();
               if (var11 > var7) {
                  var7 = var11;
                  var6 = var8;
               }
            }
         }
      }

      return var6;
   }

   private boolean В(ItemStack var1) {
      return MarketListingText.hasBuyPrompt(var1);
   }

   public void ШП() {
      this.ШД();
      this.field_41d__WXhJyfCKHsaoyeYq_g48re3.щГ();
      CraftingInventoryHelper.resetFillState();
      CraftingInventoryHelper.resetClickTracker();
      this.З = GoldenAppleQuestRunner.CraftPhase.IDLE;
      this.ШO = 0;
      this.ШТ = 0;
      this.Шв = -1;
      this.о = null;
      this.必ф = false;
      this.必л = false;
      this.Шж = 0;
      this.Шщ = 0;
      this.Ш7 = 0;
      this.Шl = 0;
      this.Шо = 0;
      this.ШЧ = 0;
      this.field_41d__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4 = GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE;
      this.field_429__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4 = GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD;
      this.со = 0L;
      InventoryItemReplenisher.чю();
      this.Шм();
   }

   private boolean б(boolean var1) {
      if (this.еТ()) {
         return false;
      } else {
         return !var1 && !BotMarketItemParser.фШ() ? BotMarketItemParser.фо() : false;
      }
   }

   private void ЦЙ(String var1) {
      BotTaskContext.log("§c" + var1);
      this.ШД();
      this.З = GoldenAppleQuestRunner.CraftPhase.IDLE;
      this.必ф = false;
      if (this.А != null) {
         this.А.run();
      }
   }

   public void а(Runnable var1, Runnable var2) {
      this.а(var1, var2, false);
   }

   private boolean Л(Item var1) {
      return this.field_41d__WXhJyfCKHsaoyeYq_g48re3.I(var1);
   }

   private String Ь(ItemStack var1) {
      StringBuilder var2 = new StringBuilder();

      for (Component var4 : BotTaskContext.getTooltip(var1)) {
         var2.append(this.ЫП(var4.getString())).append(' ');
      }

      return var2.toString();
   }

   private boolean а(int var1, Item var2, String var3) {
      if (MC.player == null || MC.player.containerMenu == null) {
         return false;
      } else if (var1 >= 0 && var1 < MC.player.containerMenu.slots.size()) {
         ItemStack var4 = MC.player.containerMenu.getSlot(var1).getItem();
         if (var4.isEmpty()) {
            return false;
         } else if (var2 != null && var4.getItem() != var2) {
            return false;
         } else if (var2 == Items.APPLE && var4.getItem() == Items.GOLDEN_APPLE) {
            return false;
         } else {
            String var5 = this.Ь(var4).toLowerCase();
            return var3 == null || var3.isEmpty() || var5.contains(var3.toLowerCase()) || var2 != null && var4.getItem() == var2 ? this.В(var4) : false;
         }
      } else {
         return false;
      }
   }

   public void Ш4() {
      this.ШД();
      this.field_41d__WXhJyfCKHsaoyeYq_g48re3.щO();
      this.З = GoldenAppleQuestRunner.CraftPhase.IDLE;
      this.必ф = false;
      this.必л = false;
   }

   private GoldenAppleQuestRunner.CraftPhase method_426__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4() {
      return !this.еТ() ? GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE : this.method_430__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4();
   }

   private BotNavigationFacade method_42d__x9Q0Kd2hVnY8zBNv_10qgqdo() {
      if (this.botNavigationFacade == null && MC.player != null) {
         this.botNavigationFacade = BotNavigationFacade.create().forPlayer(MC.player);
      }

      return this.botNavigationFacade;
   }

   private String ЫП(String var1) {
      String var2 = ChatFormatting.stripFormatting(var1);
      return var2 == null ? "" : var2.replaceAll(ЕФф, "");
   }

   private void л(BlockPos var1) {
      Vec3 var2 = new Vec3((double)var1.getX() + 0.5, (double)var1.getY() + 0.5, (double)var1.getZ() + 0.5);
      BlockHitResult var3 = new BlockHitResult(var2, Direction.UP, var1, false);
      MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, var3);
      MC.player.swing(InteractionHand.MAIN_HAND);
   }

   public static boolean Ы7(String var0) {
      return var0.contains(ЕФл) && var0.contains(ЕФД) && var0.contains(ЕФШ);
   }

   public boolean е4() {
      return this.З != GoldenAppleQuestRunner.CraftPhase.IDLE && this.З != GoldenAppleQuestRunner.CraftPhase.DONE;
   }

   private int Цв() {
      AbstractContainerMenu var1 = MC.player.containerMenu;
      int var2 = Math.max(0, var1.slots.size() - 36);

      for (int var3 = 0; var3 < var2; var3++) {
         ItemStack var4 = var1.getSlot(var3).getItem();
         if (!var4.isEmpty()) {
            String var5 = this.Ь(var4).toLowerCase();
            if (var5.contains(ЕФН)) {
               return var3;
            }
         }
      }

      return -1;
   }

   private boolean а(Item var1, String var2) {
      int var3 = this.Х(var1, var2);
      if (var3 == -1) {
         return false;
      } else {
         this.у(var3, 0);
         this.ШЯ = var3;
         this.ШЪ++;
         return true;
      }
   }

   private boolean ец() {
      return InventoryItemReplenisher.з(Items.GOLD_INGOT, ШЮ);
   }

   private boolean еу() {
      AbstractContainerMenu var1 = MC.player.containerMenu;

      for (int var2 = 1; var2 <= 9; var2++) {
         if (!var1.getSlot(var2).getItem().isEmpty()) {
            this.l(var2, 0, ContainerInput.QUICK_MOVE);
         }
      }

      int var8 = this.Н(Items.APPLE);
      if (var8 == -1) {
         return false;
      } else {
         this.у(var8, 0);
         this.у(5, 1);
         CraftingInventoryHelper.returnCarriedItem(var1, Items.APPLE);

         for (int var6 : я) {
            int var7 = this.Н(Items.GOLD_INGOT);
            if (var7 == -1) {
               return false;
            }

            this.у(var7, 0);
            this.у(var6, 1);
            CraftingInventoryHelper.returnCarriedItem(var1, Items.GOLD_INGOT);
         }

         return !var1.getSlot(0).getItem().isEmpty() || var1.getSlot(5).getItem().getItem() == Items.APPLE;
      }
   }

   private void Ш衣() {
      this.ШД();
      this.必л = false;
      this.З = GoldenAppleQuestRunner.CraftPhase.DONE;
      this.必ф = false;
      if (this.т != null) {
         this.т.run();
      }

      this.З = GoldenAppleQuestRunner.CraftPhase.IDLE;
   }

   private void ШД() {
      if (!BotTaskContext.stop()) {
         BotNavigationFacade var1 = this.method_42d__x9Q0Kd2hVnY8zBNv_10qgqdo();
         if (var1 != null) {
            try {
               var1.getGoals().setGoal(null);
               var1.getPathing().stop();
            } catch (Exception var3) {
            }
         }
      }
   }

   private void а(GoldenAppleQuestRunner.CraftPhase var1) {
      this.Ш西();
      this.必ф = false;
      this.field_429__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4 = var1;
      InventoryItemReplenisher.чю();
      BotTaskContext.log(ЕЙъ);
      this.З = GoldenAppleQuestRunner.CraftPhase.ENSURE_BUY_SPACE;
      this.ШO = 2;
   }

   private void Ц(GoldenAppleQuestRunner.CraftPhase var1) {
      BotTaskContext.log(ЕЙЮ);
      this.必ф = false;
      this.Шм();
      this.Шц();
      this.Ш西();
      this.З = var1;
      this.ШO = 5;
   }

   private void Шц() {
      this.Шо = 0;
   }

   private int Ц(Item var1, String var2, boolean var3) {
      AbstractContainerMenu var4 = MC.player.containerMenu;
      int var5 = Math.max(0, var4.slots.size() - 36);
      String var6 = var2.toLowerCase();

      for (int var7 = 0; var7 < var5; var7++) {
         ItemStack var8 = var4.getSlot(var7).getItem();
         if (!var8.isEmpty() && (var1 == null || var8.getItem() == var1) && (var1 != Items.APPLE || var8.getItem() != Items.GOLDEN_APPLE)) {
            String var9 = this.Ь(var8).toLowerCase();
            if (!MarketListingText.isLoading(var8)
               && (var9.contains(var6) || var1 != null && var8.getItem() == var1)
               && (!var3 || var9.contains(ЕЙI) || var9.contains(ЕЙы) || MarketListingText.hasBuyPrompt(var8))
               && (
                  var9.contains(ЕЙш)
                     || var9.contains(ЕЙц)
                     || MarketListingText.hasBuyPrompt(var8)
                     || var9.contains(ЕФЕ)
                     || var9.contains(ЕФЗ)
                     || var8.getItem() == var1
               )) {
               return var7;
            }
         }
      }

      for (int var10 = 0; var10 < var5; var10++) {
         ItemStack var11 = var4.getSlot(var10).getItem();
         if (!var11.isEmpty() && var11.getItem() == var1 && !MarketListingText.isLoading(var11)) {
            return var10;
         }
      }

      return -1;
   }

   private boolean еТ() {
      return InventoryItemReplenisher.з(Items.APPLE, 1);
   }

   private void l(int var1, int var2, ContainerInput var3) {
      if (MC.player != null && MC.player.containerMenu != null) {
         InventoryMenuActions.clickSlot(MC.player.containerMenu, var1, var2, var3);
      }
   }

   private boolean Ц(Item var1, String var2, GoldenAppleQuestRunner.CraftPhase var3) {
      int var4 = this.l(var1, var2);
      return var4 == -1 ? false : this.Ц(MC.player.containerMenu.getSlot(var4).getItem(), var3);
   }

   private void ШТ() {
      this.Шl = 0;
   }

   public void Ць(String var1) {
      if (this.е4()) {
         if (this.ЫO(var1)) {
            BotTaskContext.log(ЕЙЛ);
            this.必ф = false;
            this.Шг();
         } else {
            if (var1.contains(ЕЙO) && var1.contains(ЕЙТ) && var1.contains(ЕЙЧ) && !var1.contains(ЕЙв) && !var1.contains(ЕЙж)) {
               this.必л = true;
            } else {
               if (this.必л && var1.contains(ЕЙщ) && !var1.contains(ЕЙ7)) {
                  this.必л = false;
                  BotTaskContext.log(ЕЙl);
                  this.必ф = false;
                  this.Шг();
                  return;
               }

               if (!var1.contains(ЕЙо) && (!var1.contains(ЕЙЪ) || !var1.contains(ЕЙй))) {
                  this.必л = false;
               }
            }

            if (this.field_41d__WXhJyfCKHsaoyeYq_g48re3.Iу()) {
               this.field_41d__WXhJyfCKHsaoyeYq_g48re3.method_30_42e(var1);
            } else if (this.必ф) {
               if (this.З != GoldenAppleQuestRunner.CraftPhase.SELLMINE_WAIT_CHAT) {
                  if (this.З == GoldenAppleQuestRunner.CraftPhase.WAIT_BUY_APPLE) {
                     if (BotMarketSeller.Х弟(var1)) {
                        this.Ц(Math.max(this.со, 1L), GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE);
                     } else if (MarketListingText.isPurchaseRaceMessage(var1)) {
                        this.Ц(GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE);
                     } else if (var1.contains(ЕЙЯ) && var1.contains(ЕЙЦ)) {
                        this.必ф = false;
                        this.Шм();
                        this.Ш西();
                        this.З = this.method_430__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4();
                        this.ШO = 5;
                     }
                  } else if (this.З == GoldenAppleQuestRunner.CraftPhase.WAIT_SELL_GLASS) {
                     if (var1.contains(ЕЙ4) && var1.contains(ЕЙя)) {
                        this.必ф = false;
                        this.З = this.ец() ? GoldenAppleQuestRunner.CraftPhase.SPAWN : GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD;
                        this.ШO = 5;
                     }
                  } else if (this.З == GoldenAppleQuestRunner.CraftPhase.WAIT_BUY_GOLD) {
                     if (BotMarketSeller.Х弟(var1)) {
                        this.Ц(Math.max(this.со, 1L), GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD);
                        return;
                     }

                     if (MarketListingText.isPurchaseRaceMessage(var1)) {
                        this.Ц(GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD);
                        return;
                     }

                     if (var1.contains(ЕЙ5) && var1.contains(ЕЙэ)) {
                        this.必ф = false;
                        this.Шм();
                        this.Ш西();
                        this.З = this.ец() ? GoldenAppleQuestRunner.CraftPhase.SPAWN : GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD;
                        this.ШO = 5;
                     }
                  }
               } else if (var1.contains(ЕЙ2) || var1.contains(ЕЙ6) || var1.contains(ЕЙ8)) {
                  this.必ф = false;
                  this.Шж = 0;
                  this.Ш西();
                  this.З = this.method_426__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4();
                  this.ШO = 5;
               }
            }
         }
      }
   }

   private void Ц(Item var1, String var2, GoldenAppleQuestRunner.CraftPhase var3, GoldenAppleQuestRunner.CraftPhase var4) {
      if (this.必ф) {
         this.Шй++;
         if (this.Шй >= 40) {
            if (this.ШЪ < 2 && MC.player.containerMenu != MC.player.inventoryMenu) {
               int var5 = this.ШЯ;
               if (var5 < 0 || !this.а(var5, var1, var2)) {
                  var5 = this.Х(var1, var2);
               }

               if (var5 != -1) {
                  this.у(var5, 0);
                  this.ШЯ = var5;
                  this.ШЪ++;
                  this.Шй = 0;
                  this.ШO = 5;
               } else {
                  this.必ф = false;
                  this.Шй = 0;
                  this.З = var4;
                  this.ШO = 2;
               }
            } else {
               this.必ф = false;
               this.Шм();
               this.Ш西();
               this.З = var3;
               this.ШO = 5;
            }
         }
      }
   }

   private void Шу() {
      this.Ш西();
      this.必ф = false;
      this.Шж = 0;
      this.Шщ = 0;
      this.З = this.method_426__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4();
      this.ШO = 5;
   }

   private boolean Ц(ItemStack var1, GoldenAppleQuestRunner.CraftPhase var2) {
      long var3 = BotMarketSeller.х(var1);
      if (var3 < 0L) {
         return false;
      } else {
         long var5 = BotMarketSeller.Ч(var1);
         if (var5 > 0L) {
            this.со = var5;
         }

         long var7 = BotMarketItemParser.method_434__long();
         BotTaskContext.log("§7Баланс §f" + var7 + "§7 < §f" + (var5 > 0L ? var5 : ЕЙЭ) + "§7 — продаём стекло на маркете");
         this.Ц(Math.max(var3, Math.max(this.со, 1L)), var2);
         return true;
      }
   }

   private GoldenAppleQuestRunner.CraftPhase method_430__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4() {
      return this.ец() ? GoldenAppleQuestRunner.CraftPhase.SPAWN : GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD;
   }

   private int Х(Item var1, String var2) {
      AbstractContainerMenu var3 = MC.player.containerMenu;
      int var4 = Math.max(0, var3.slots.size() - 36);
      String var5 = var2 == null ? "" : var2.toLowerCase();
      int var6 = -1;
      int var7 = -1;

      for (int var8 = 0; var8 < var4; var8++) {
         ItemStack var9 = var3.getSlot(var8).getItem();
         if (!var9.isEmpty() && (var1 == null || var9.getItem() == var1) && (var1 != Items.APPLE || var9.getItem() != Items.GOLDEN_APPLE)) {
            String var10 = this.Ь(var9).toLowerCase();
            if ((var5.isEmpty() || var10.contains(var5) || var9.getItem() == var1) && this.В(var9)) {
               if (var1 != Items.GOLD_INGOT) {
                  return var8;
               }

               int var11 = var9.getCount();
               if (var11 > var7) {
                  var7 = var11;
                  var6 = var8;
               }
            }
         }
      }

      return var6;
   }

   private boolean ЫO(String var1) {
      if (var1.contains(ЕЙю)) {
         return false;
      } else {
         return !var1.contains(ЕЙм) ? false : var1.contains(ЕЙь) && var1.contains(ЕЙи) || var1.contains(ЕЙе) && var1.contains(ЕЙМ);
      }
   }

   public void Шш() {
      if (this.е4() && MC.player != null) {
         if (this.field_41d__WXhJyfCKHsaoyeYq_g48re3.Iу()) {
            this.field_41d__WXhJyfCKHsaoyeYq_g48re3.щк();
         } else if (this.ШO > 0) {
            this.ШO--;
         } else {
            switch (this.З) {
               case SELLMINE_OPEN:
                  if (!this.б(false)) {
                     this.Шу();
                     return;
                  }

                  if (this.Шщ >= 6) {
                     if (!BotMarketItemParser.фо()) {
                        this.Шу();
                     } else {
                        this.ЦЙ(ЕЙч);
                     }

                     return;
                  }

                  this.Шж = 0;
                  if (MC.player.containerMenu != MC.player.inventoryMenu) {
                     MC.player.closeContainer();
                     this.ШO = 3;
                     return;
                  }

                  BotTaskContext.sendCommand(ЕЙп);
                  this.Шщ++;
                  this.З = GoldenAppleQuestRunner.CraftPhase.SELLMINE_CLICK_COAL;
                  this.ШO = 8;
                  break;
               case SELLMINE_CLICK_COAL:
                  if (this.еТ()) {
                     this.Шу();
                     return;
                  }

                  if (!BotMarketItemParser.фу()) {
                     this.Шж++;
                     if (this.Шж >= 100) {
                        this.Ш西();
                        this.必ф = false;
                        this.Шж = 0;
                        this.З = GoldenAppleQuestRunner.CraftPhase.SELLMINE_OPEN;
                        this.ШO = 5;
                     }

                     return;
                  }

                  if (!BotMarketItemParser.фо()) {
                     this.Шу();
                     return;
                  }

                  int var1 = BotMarketItemParser.ЪЭ();
                  if (var1 == -1) {
                     this.Шж++;
                     if (this.Шж >= 100) {
                        this.Ш西();
                        this.必ф = false;
                        this.Шж = 0;
                        this.З = GoldenAppleQuestRunner.CraftPhase.SELLMINE_OPEN;
                        this.ШO = 5;
                     }

                     return;
                  }

                  this.у(var1, 0);
                  this.Ш西();
                  this.必ф = true;
                  this.Шж = 0;
                  this.Шщ = 0;
                  this.З = GoldenAppleQuestRunner.CraftPhase.SELLMINE_WAIT_CHAT;
                  this.ШO = 5;
                  break;
               case SELLMINE_WAIT_CHAT:
                  this.Шж++;
                  if (this.Шж >= 100) {
                     this.必ф = false;
                     this.Шж = 0;
                     this.Ш西();
                     if (BotMarketItemParser.фо() && !BotMarketItemParser.фШ()) {
                        this.З = GoldenAppleQuestRunner.CraftPhase.SELLMINE_OPEN;
                        this.ШO = 5;
                     } else {
                        this.Шу();
                     }
                  }
                  break;
               case SEARCH_APPLE:
                  if (this.еТ()) {
                     this.З = this.method_430__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4();
                     this.ШO = 3;
                     return;
                  }

                  if (!InventoryItemReplenisher.иФ()) {
                     this.а(GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE);
                     return;
                  }

                  this.Шм();
                  this.ШТ();
                  BotTaskContext.sendCommand(ЕЙЫ);
                  this.З = GoldenAppleQuestRunner.CraftPhase.BUY_APPLE;
                  this.ШO = 8;
                  break;
               case BUY_APPLE:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     if (!this.еП()) {
                        this.ШТ();
                        this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE;
                        this.ШO = 5;
                     } else {
                        this.ШO = 5;
                     }

                     return;
                  }

                  int var2 = this.Э(Items.APPLE, ЕЙ诶);
                  if (var2 == -1) {
                     if (!this.еП()) {
                        this.ШТ();
                        this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE;
                        this.ШO = 5;
                     } else {
                        this.ШO = 5;
                     }

                     return;
                  }

                  ItemStack var3 = ((Slot)MC.player.containerMenu.slots.get(var2)).getItem();
                  if (!MarketListingText.isLoading(var3) && this.Ц(var3, GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE)) {
                     return;
                  }

                  this.ШТ();
                  this.у(var2, 0);
                  this.Шм();
                  this.Шц();
                  this.З = GoldenAppleQuestRunner.CraftPhase.CONFIRM_APPLE;
                  this.ШO = 8;
                  break;
               case CONFIRM_APPLE:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     if (!this.еП()) {
                        this.ШТ();
                        this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE;
                        this.ШO = 5;
                     } else {
                        this.ШO = 5;
                     }

                     return;
                  }

                  this.Шо++;
                  if (this.Ц(Items.APPLE, ЕЙБ, GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE)) {
                     return;
                  }

                  if (!this.а(Items.APPLE, ЕЙ西)) {
                     if (this.Шо >= 80) {
                        this.Шц();
                        this.Ш西();
                        this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE;
                        this.ШO = 5;
                        return;
                     }

                     this.ШO = 2;
                     return;
                  }

                  this.Шц();
                  this.ШТ();
                  this.必ф = true;
                  this.Шй = 0;
                  this.З = GoldenAppleQuestRunner.CraftPhase.WAIT_BUY_APPLE;
                  this.ШO = 5;
                  break;
               case WAIT_BUY_APPLE:
                  this.Ц(Items.APPLE, ЕЙК, GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE, GoldenAppleQuestRunner.CraftPhase.CONFIRM_APPLE);
                  break;
               case HOLD_GLASS:
                  this.З = this.ец() ? GoldenAppleQuestRunner.CraftPhase.SPAWN : GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD;
                  this.ШO = 3;
                  break;
               case SEARCH_GLASS:
                  this.ШТ();
                  BotTaskContext.sendCommand(ЕЙ弟);
                  this.З = GoldenAppleQuestRunner.CraftPhase.READ_GLASS_PRICE;
                  this.ШO = 8;
                  break;
               case READ_GLASS_PRICE:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     if (!this.еП()) {
                        this.ШТ();
                        this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_GLASS;
                        this.ШO = 5;
                     } else {
                        this.ШO = 5;
                     }

                     return;
                  }

                  int var4 = this.Ц(Items.GLASS, ЕЙО, false);
                  if (var4 == -1) {
                     if (!this.еП()) {
                        this.ШТ();
                        this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_GLASS;
                        this.ШO = 5;
                     } else {
                        this.ШO = 5;
                     }

                     return;
                  }

                  if (MarketListingText.isLoading(((Slot)MC.player.containerMenu.slots.get(var4)).getItem())) {
                     if (!this.еП()) {
                        this.ШТ();
                        this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_GLASS;
                        this.ШO = 5;
                     } else {
                        this.ШO = 2;
                     }

                     return;
                  }

                  this.ШТ();
                  this.Шв = this.ь(((Slot)MC.player.containerMenu.slots.get(var4)).getItem());
                  if (this.Шв <= 1) {
                     this.ЦЙ(ЕЙВ);
                     return;
                  }

                  this.Ш西();
                  this.З = GoldenAppleQuestRunner.CraftPhase.SELL_GLASS;
                  this.ШO = 3;
                  break;
               case SELL_GLASS:
                  if (!this.Л(Items.GLASS)) {
                     if (this.field_41d__WXhJyfCKHsaoyeYq_g48re3.Iс() || ++this.Ш7 > 200) {
                        this.ЦЙ(ЕЙЬ);
                     }

                     return;
                  }

                  int var5 = this.Шв - 1;
                  BotTaskContext.sendCommand("/market sell " + var5);
                  this.必ф = true;
                  this.Ш7 = 0;
                  this.З = GoldenAppleQuestRunner.CraftPhase.WAIT_SELL_GLASS;
                  this.ШO = 5;
                  break;
               case WAIT_SELL_GLASS:
                  this.Ш7++;
                  if (this.Ш7 >= 100) {
                     this.必ф = false;
                     this.Ш7 = 0;
                     this.Ш西();
                     this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD;
                     this.ШO = 5;
                  }
                  break;
               case SEARCH_GOLD:
                  if (this.ец()) {
                     this.З = GoldenAppleQuestRunner.CraftPhase.SPAWN;
                     this.ШO = 3;
                     return;
                  }

                  if (!InventoryItemReplenisher.иФ()) {
                     this.а(GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD);
                     return;
                  }

                  this.Шм();
                  this.ШТ();
                  int var6 = this.Цо();
                  BotTaskContext.log("§7Золото §f" + InventoryItemReplenisher.Ч(Items.GOLD_INGOT) + "§7/§f" + ШЮ + "§7 — докуем §f" + var6);
                  BotTaskContext.sendCommand(ЕЙУ);
                  this.З = GoldenAppleQuestRunner.CraftPhase.CLICK_GOLD;
                  this.ШO = 8;
                  break;
               case ENSURE_BUY_SPACE:
                  if (InventoryItemReplenisher.з(Items.APPLE, Items.GOLD_INGOT, Items.GOLDEN_APPLE)) {
                     this.ШO = 1;
                     return;
                  }

                  if (!InventoryItemReplenisher.иФ()) {
                     BotTaskContext.log(ЕЙб);
                     this.ЦЙ(ЕЙС);
                     return;
                  }

                  this.З = this.field_429__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4;
                  this.ШO = 3;
                  break;
               case CLICK_GOLD:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     if (!this.еП()) {
                        this.ШТ();
                        this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD;
                        this.ШO = 5;
                     } else {
                        this.ШO = 5;
                     }

                     return;
                  }

                  int var7 = this.Э(Items.GOLD_INGOT, ЕЙд);
                  if (var7 == -1) {
                     if (!this.еП()) {
                        this.ШТ();
                        this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD;
                        this.ШO = 5;
                     } else {
                        this.ШO = 5;
                     }

                     return;
                  }

                  this.ШТ();
                  this.у(var7, 0);
                  this.ШТ = Math.max(0, this.Цо() - 1);
                  this.З = GoldenAppleQuestRunner.CraftPhase.BUY_MORE;
                  this.ШO = 8;
                  break;
               case BUY_MORE:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     this.ШO = 5;
                     return;
                  }

                  if (this.ШТ > 0) {
                     int var10 = this.Цв();
                     if (var10 == -1) {
                        this.ШO = 3;
                        return;
                     }

                     this.у(var10, 0);
                     this.ШТ--;
                     this.ШO = 1;
                     return;
                  }

                  this.Шм();
                  this.Шц();
                  this.З = GoldenAppleQuestRunner.CraftPhase.CONFIRM_GOLD;
                  this.ШO = 1;
                  break;
               case CONFIRM_GOLD:
                  if (MC.player.containerMenu == MC.player.inventoryMenu) {
                     if (!this.еП()) {
                        this.ШТ();
                        this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD;
                        this.ШO = 5;
                     } else {
                        this.ШO = 5;
                     }

                     return;
                  }

                  this.Шо++;
                  if (this.Ц(Items.GOLD_INGOT, ЕЙИ, GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD)) {
                     return;
                  }

                  if (!this.а(Items.GOLD_INGOT, ЕЙ9)) {
                     if (this.Шо >= 80) {
                        this.Шц();
                        this.Ш西();
                        this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD;
                        this.ШO = 5;
                        return;
                     }

                     this.ШO = 2;
                     return;
                  }

                  this.Шц();
                  this.ШТ();
                  this.必ф = true;
                  this.Шй = 0;
                  this.З = GoldenAppleQuestRunner.CraftPhase.WAIT_BUY_GOLD;
                  this.ШO = 5;
                  break;
               case WAIT_BUY_GOLD:
                  this.Ц(Items.GOLD_INGOT, ЕЙк, GoldenAppleQuestRunner.CraftPhase.SEARCH_GOLD, GoldenAppleQuestRunner.CraftPhase.CONFIRM_GOLD);
                  break;
               case SPAWN:
                  BotTaskContext.sendCommand(ЕЙ3);
                  this.З = GoldenAppleQuestRunner.CraftPhase.FIND_TABLE;
                  this.ШO = 40;
                  break;
               case FIND_TABLE:
                  this.о = BotTaskContext.findNearestBlock(32.0F, Blocks.CRAFTING_TABLE);
                  if (this.о == null) {
                     this.ШO = 20;
                     return;
                  }

                  this.З = GoldenAppleQuestRunner.CraftPhase.PATH_TABLE;
                  this.ШO = 2;
                  break;
               case PATH_TABLE:
                  if (this.о == null) {
                     this.З = GoldenAppleQuestRunner.CraftPhase.FIND_TABLE;
                     return;
                  }

                  if (MC.player.distanceToSqr((double)this.о.getX() + 0.5, (double)this.о.getY() + 0.5, (double)this.о.getZ() + 0.5) <= 16.0) {
                     this.ШД();
                     this.З = GoldenAppleQuestRunner.CraftPhase.OPEN_TABLE;
                     this.ШO = 5;
                     return;
                  }

                  this.ъ(this.о);
                  this.ШO = 10;
                  break;
               case OPEN_TABLE:
                  if (MC.player.containerMenu instanceof CraftingMenu) {
                     this.З = GoldenAppleQuestRunner.CraftPhase.DROP_GOLDEN_APPLES;
                     this.ШO = 2;
                     return;
                  }

                  if (this.о == null) {
                     this.З = GoldenAppleQuestRunner.CraftPhase.FIND_TABLE;
                     return;
                  }

                  this.л(this.о);
                  this.ШO = 10;
                  break;
               case DROP_GOLDEN_APPLES:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.З = GoldenAppleQuestRunner.CraftPhase.OPEN_TABLE;
                     this.ШO = 5;
                     return;
                  }

                  int var8 = this.Н(Items.GOLDEN_APPLE);
                  if (var8 != -1) {
                     this.l(var8, 1, ContainerInput.THROW);
                     this.ШO = 1;
                     return;
                  }

                  this.З = GoldenAppleQuestRunner.CraftPhase.CRAFT_PLACE;
                  this.ШO = 2;
                  break;
               case CRAFT_PLACE:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.З = GoldenAppleQuestRunner.CraftPhase.OPEN_TABLE;
                     this.ШO = 5;
                     return;
                  }

                  if (!this.еу()) {
                     this.ЦЙ(ЕЙ0);
                     return;
                  }

                  CraftingInventoryHelper.resetFillState();
                  this.З = GoldenAppleQuestRunner.CraftPhase.CRAFT_FILL;
                  this.ШO = 3;
                  break;
               case CRAFT_FILL:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.З = GoldenAppleQuestRunner.CraftPhase.OPEN_TABLE;
                     return;
                  }

                  if (CraftingInventoryHelper.fillFreeSlots(Items.APPLE, Items.GOLD_INGOT, Items.GOLDEN_APPLE)) {
                     this.ШO = 1;
                     return;
                  }

                  this.З = GoldenAppleQuestRunner.CraftPhase.CRAFT_SPAM;
                  this.ШO = 3;
                  break;
               case CRAFT_SPAM:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.З = GoldenAppleQuestRunner.CraftPhase.OPEN_TABLE;
                     this.ШO = 5;
                     return;
                  }

                  if (!MC.player.containerMenu.getSlot(5).getItem().isEmpty() && !MC.player.containerMenu.getSlot(0).getItem().isEmpty()) {
                     if (!CraftingInventoryHelper.isCraftingInventoryFull()) {
                        CraftingInventoryHelper.resetFillState();
                        this.З = GoldenAppleQuestRunner.CraftPhase.CRAFT_FILL;
                        this.ШO = 1;
                        return;
                     }

                     for (int var9 = 0; var9 < 12; var9++) {
                        this.l(0, 1, ContainerInput.QUICK_MOVE);
                     }

                     this.ШO = 1;
                     break;
                  }

                  if (!this.еу()) {
                     this.ШO = 20;
                     return;
                  }

                  this.ШO = 2;
                  return;
               case CLEANUP:
                  if (CraftingInventoryHelper.isCraftingMenuOpen()) {
                     if (this.ШЧ <= 10) {
                        if (CraftingInventoryHelper.quickMoveCraftingSlot(this.ШЧ)) {
                           this.ШЧ++;
                           this.ШO = 1;
                           return;
                        }

                        this.ШЧ = 11;
                     }

                     if (CraftingInventoryHelper.consolidateCraftingInventory()) {
                        this.ШO = 1;
                        return;
                     }
                  } else if (CraftingInventoryHelper.consolidatePlayerInventory()) {
                     this.ШO = 1;
                     return;
                  }

                  CraftingInventoryHelper.resetClickTracker();
                  this.З = GoldenAppleQuestRunner.CraftPhase.CLEANUP_CLOSE;
                  this.ШO = 1;
                  break;
               case CLEANUP_CLOSE:
                  this.Ш西();
                  if (MC.player.containerMenu != MC.player.inventoryMenu) {
                     this.ШO = 2;
                     return;
                  }

                  this.Ш衣();
            }
         }
      }
   }

   private void у(int var1, int var2) {
      this.l(var1, var2, ContainerInput.PICKUP);
   }

   private boolean еП() {
      this.Шl++;
      return this.Шl < 100;
   }

   private void Шг() {
      this.必л = false;
      this.ШД();
      this.ШЧ = 0;
      CraftingInventoryHelper.resetClickTracker();
      this.З = GoldenAppleQuestRunner.CraftPhase.CLEANUP;
      this.ШO = 1;
   }

   public void а(Runnable var1, Runnable var2, boolean var3) {
      this.ШП();
      this.т = var1;
      this.А = var2;
      if (this.еТ() && this.ец()) {
         this.З = GoldenAppleQuestRunner.CraftPhase.SPAWN;
      } else if (this.еТ()) {
         this.З = this.method_430__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4();
      } else {
         this.З = GoldenAppleQuestRunner.CraftPhase.SEARCH_APPLE;
      }

      this.ШO = 2;
   }

   private int Э(Item var1, String var2) {
      AbstractContainerMenu var3 = MC.player.containerMenu;
      int var4 = Math.max(0, var3.slots.size() - 36);
      String var5 = var2 == null ? "" : var2.toLowerCase();

      for (int var6 = 0; var6 < var4; var6++) {
         ItemStack var7 = var3.getSlot(var6).getItem();
         if (!var7.isEmpty() && (var1 == null || var7.getItem() == var1) && (var1 != Items.APPLE || var7.getItem() != Items.GOLDEN_APPLE)) {
            String var8 = this.Ь(var7).toLowerCase();
            if (!MarketListingText.hasBuyPrompt(var7) && !var8.contains(ЕЙу)) {
               if (!var5.isEmpty() && var8.contains(var5)) {
                  return var6;
               }

               if (var1 != null && var7.getItem() == var1) {
                  return var6;
               }
            }
         }
      }

      return this.л(var1);
   }

   private int Н(Item var1) {
      AbstractContainerMenu var2 = MC.player.containerMenu;

      for (int var3 = 10; var3 <= 45; var3++) {
         ItemStack var4 = var2.getSlot(var3).getItem();
         if (!var4.isEmpty() && var4.getItem() == var1) {
            return var3;
         }
      }

      return -1;
   }

   private void Ц(long var1, GoldenAppleQuestRunner.CraftPhase var3) {
      this.必ф = false;
      this.Шм();
      this.Шц();
      this.Ш西();
      this.field_41d__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4 = var3;
      this.со = Math.max(this.со, var1);
      if (!BotMarketSeller.I2()) {
         this.ЦЙ(ЕЙЙ);
      } else {
         boolean var4 = this.field_41d__WXhJyfCKHsaoyeYq_g48re3.method_30(var1, () -> {
            this.З = this.field_41d__C_2wMHyCqutNfhqyHJ_eLu9uFnuX3TRalwB_1el67e4;
            this.ШO = 5;
         }, () -> this.ЦЙ(ЕФР));
         if (!var4) {
            this.ЦЙ(ЕЙФ);
         }
      }
   }

   public static enum CraftPhase {
      IDLE,
      SELLMINE_OPEN,
      SELLMINE_CLICK_COAL,
      SELLMINE_WAIT_CHAT,
      SEARCH_APPLE,
      BUY_APPLE,
      CONFIRM_APPLE,
      WAIT_BUY_APPLE,
      HOLD_GLASS,
      SEARCH_GLASS,
      READ_GLASS_PRICE,
      SELL_GLASS,
      WAIT_SELL_GLASS,
      SEARCH_GOLD,
      ENSURE_BUY_SPACE,
      CLICK_GOLD,
      BUY_MORE,
      CONFIRM_GOLD,
      WAIT_BUY_GOLD,
      SPAWN,
      FIND_TABLE,
      PATH_TABLE,
      OPEN_TABLE,
      DROP_GOLDEN_APPLES,
      CRAFT_PLACE,
      CRAFT_FILL,
      CRAFT_SPAM,
      CLEANUP,
      CLEANUP_CLOSE,
      DONE;
   }
}
