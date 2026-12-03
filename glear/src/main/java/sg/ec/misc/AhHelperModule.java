package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;

public final class AhHelperModule extends Module {
   private static final long ЩЫ = 60100L;
   private static AhHelperModule Н;
   private final KeybindSetting searchHeldItemSetting;
   private final BooleanSetting fourCheapestSetting;
   private final BooleanSetting fourBestUnitPricesSetting;
   private final BooleanSetting unitPriceSetting;
   private final BooleanSetting relistItemsSetting;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private Set<Integer> В;
   private Set<Integer> Ь;
   private long Щ诶;
   private long ЩБ;
   private static final String MODULE_NAME = new String("AhHelper");
   private static final String MODULE_DESCRIPTION = new String("Помощник аукциона");
   private static final String ч3 = new String("Поиск предмета в руке");
   private static final String ч衣 = new String("Четыре самых дешёвых");
   private static final String чХ = new String("Четыре выгодных за штуку");
   private static final String ч1 = new String("Цена за 1 предмет");
   private static final String чн = new String("Перевыставление предметов");
   private static final long ч_ = -1L;
   private static final long ч0 = 300L;
   private static final long чу = 4L;
   private static final long чI = 4L;
   private static final String чы = new String("хранилище");
   private static final String чш = new String("storage");
   private static final long чц = -1L;
   private static final long пЕ = 60100L;
   private static final String пЗ = new String("причин");
   private static final String пН = new String("reason");
   private static final String пЩ = new String("продано");
   private static final String па = new String("sold");
   private static final double пс = Double.MAX_VALUE;
   private static final double пх = Double.MAX_VALUE;
   private static final String п必 = new String("Цена за 1 шт:");
   private static final String пП = new String("Цена");
   private static final String пф = new String(".*\\$\\s*[\\d,.]+.*");
   private static final String пл = new String("аукцион");
   private static final String пД = new String("аукционы");
   private static final String пШ = new String("auction");
   private static final String пР = new String("поиск");
   private static final String пз = new String("search");
   private static final String пр = new String("п:");
   private static final String пГ = new String("0a2z");
   private static final String пт = new String("^\\[★\\]\\s*");
   private static final String пА = new String("[★]");
   private static final String пг = new String("^\\[.*?]\\s*");
   private static final String пЖ = new String("\\s+");
   private static final String пЭ = new String(" ");
   private static final String пЙ = new String("(?i)§[0-9A-FK-OR]");
   private static final String пФ = new String("(?i)&[0-9A-FK-OR]");
   private static final String пЮ = new String("\\[[^]]*]");
   private static final String пъ = new String("\\s+");
   private static final String пЛ = new String(" ");

   private static boolean method_432__boolean(AbstractContainerScreen<?> var0) {
      String var1 = Oу(var0.getTitle().getString());
      return var1.contains(пл) || var1.contains(пД) || var1.contains(пШ) || var1.contains(пР) || var1.contains(пз) || var1.contains(пр) || var1.contains(пГ);
   }

   private void Э西() {
      if (MC.gui.screen() instanceof AbstractContainerScreen var1 && method_432__boolean(var1)) {
         List<Slot> var6 = this.method_432__List_1wvunsu(var1);
         if (this.fourCheapestSetting.getValue()) {
            this.В = var6.stream()
               .filter(this::method_44e__boolean)
               .map(var1x -> new AhHelperModule.AuctionOffer(var1x.index, AuctionLorePriceParser.parse(var1x.getItem()), this.method_432__double(var1x)))
               .sorted(Comparator.comparingInt(AhHelperModule.AuctionOffer::price))
               .limit(4L)
               .map(AhHelperModule.AuctionOffer::id)
               .collect(Collectors.toUnmodifiableSet());
         } else {
            this.В = Set.of();
         }

         if (this.fourBestUnitPricesSetting.getValue()) {
            this.Ь = var6.stream()
               .filter(this::method_44e__boolean)
               .filter(var0 -> var0.getItem().getCount() > 1)
               .map(var1x -> new AhHelperModule.AuctionOffer(var1x.index, AuctionLorePriceParser.parse(var1x.getItem()), this.method_432__double(var1x)))
               .sorted(Comparator.comparingDouble(AhHelperModule.AuctionOffer::unitPrice))
               .limit(4L)
               .map(AhHelperModule.AuctionOffer::id)
               .collect(Collectors.toUnmodifiableSet());
         } else {
            this.Ь = Set.of();
         }

         if (this.unitPriceSetting.getValue()) {
            for (Slot var4 : var6) {
               ItemStack var5 = var4.getItem();
               if (var5 != null && !var5.isEmpty() && var5.getCount() > 1) {
                  this.з(var5);
               }
            }
         }

         return;
      }

      this.В = Set.of();
      this.Ь = Set.of();
   }

   public static boolean Е(int var0) {
      return Н != null && Н.isEnabled() && Н.fourBestUnitPricesSetting.getValue() && Н.Ь.contains(var0);
   }

   private void э(InputKeyEvent var1) {
      if ((MC.gui.screen() == null || MC.gui.screen() instanceof AbstractContainerScreen)
         && var1.getAction() == 1
         && var1.getKeyCode() == this.searchHeldItemSetting.getValue()
         && System.currentTimeMillis() - this.Щ诶 >= 300L
         && MC.player != null) {
         ItemStack var2 = MC.player.getMainHandItem();
         if (var2 != null && !var2.isEmpty()) {
            String var3 = method_33(var2);
            if (!var3.isBlank()) {
               MC.player.connection.sendCommand("ah search " + var3);
               this.Щ诶 = System.currentTimeMillis();
            }
         }
      }
   }

   private static String OЩ(String var0) {
      return var0 == null ? "" : var0.replaceAll(пЙ, "").replaceAll(пФ, "").replaceAll(пЮ, "").replaceAll(пъ, пЛ).trim();
   }

   private void з(ItemStack var1) {
      int var2 = AuctionLorePriceParser.parse(var1);
      if (var2 > 0) {
         int var3 = var1.getCount();
         if (var3 > 1) {
            int var4 = var2 / var3;
            String var5 = "§a$ §fЦена за 1 шт: §a$" + и(var4);
            ItemLore var6 = (ItemLore)var1.get(DataComponents.LORE);
            ArrayList<Component> var7 = new ArrayList<>();
            if (var6 != null) {
               for (Component var9 : var6.lines()) {
                  if (var9.getString().contains(п必)) {
                     return;
                  }

                  var7.add(var9);
               }
            }

            boolean var13 = false;
            ArrayList var14 = new ArrayList();

            for (Component var11 : var7) {
               var14.add(var11);
               if (!var13) {
                  String var12 = var11.getString();
                  if (var12.contains(пП) || var12.matches(пф)) {
                     var14.add(Component.literal(var5));
                     var13 = true;
                  }
               }
            }

            if (!var13) {
               var14.add(Component.literal(var5));
            }

            var1.set(DataComponents.LORE, new ItemLore(var14));
         }
      }
   }

   private static String Oу(String var0) {
      return var0 == null ? "" : var0.toLowerCase(Locale.ROOT).replace(' ', ' ').trim();
   }

   private boolean method_44e__boolean(Slot var1) {
      if (var1 != null && var1.hasItem()) {
         return this.б(var1.getItem()) ? false : AuctionLorePriceParser.parse(var1.getItem()) > 0;
      } else {
         return false;
      }
   }

   private boolean б(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         ItemLore var2 = (ItemLore)var1.get(DataComponents.LORE);
         if (var2 == null) {
            return false;
         } else {
            for (Component var4 : var2.lines()) {
               String var5 = Oу(var4.getString());
               boolean var6 = var5.contains(пЗ) || var5.contains(пН);
               boolean var7 = var5.contains(пЩ) || var5.contains(па);
               if (var6 && var7) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean method_35(int var0) {
      return Н != null && Н.isEnabled() && Н.fourCheapestSetting.getValue() && Н.В.contains(var0);
   }

   private void ЭЫ() {
      this.Э西();
      this.Э5();
   }

   private static String method_33(ItemStack var0) {
      String var1 = OЩ(var0.getHoverName().getString());
      if (var1.isBlank()) {
         var1 = OЩ(var0.getItemName().getString());
      }

      return var1.replaceAll(пт, "").replace(пА, "").replaceAll(пг, "").replaceAll(пЖ, пЭ).trim();
   }

   private void Э5() {
      if (this.relistItemsSetting.getValue() && MC.gui.screen() instanceof AbstractContainerScreen var1 && MC.player != null && MC.gameMode != null) {
         String var7 = Oу(var1.getTitle().getString());
         if (var7.contains(чы) || var7.contains(чш)) {
            long var3 = System.currentTimeMillis();
            if (this.ЩБ == -1L || var3 - this.ЩБ >= 60100L) {
               NonNullList var5 = var1.getMenu().slots;
               if (var5.size() > 52) {
                  Slot var6 = (Slot)var5.get(52);
                  if (var6 != null && var6.hasItem()) {
                     MC.gameMode.handleContainerInput(var1.getMenu().containerId, 52, 0, ContainerInput.QUICK_MOVE, MC.player);
                     this.ЩБ = var3;
                  }
               }
            }
         }
      }
   }

   public AhHelperModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.searchHeldItemSetting = new KeybindSetting(ч3);
      this.fourCheapestSetting = new BooleanSetting(ч衣, true);
      this.fourBestUnitPricesSetting = new BooleanSetting(чХ, true);
      this.unitPriceSetting = new BooleanSetting(ч1, true);
      this.relistItemsSetting = new BooleanSetting(чн, false);
      this.inputKeyEventListener = this::э;
      this.playerTickEventListener = var1 -> this.ЭЫ();
      this.В = Set.of();
      this.Ь = Set.of();
      this.ЩБ = -1L;
      Н = this;
      this.addSettings(
         new Setting[]{this.searchHeldItemSetting, this.fourCheapestSetting, this.fourBestUnitPricesSetting, this.unitPriceSetting, this.relistItemsSetting}
      );
   }

   private double method_432__double(Slot var1) {
      if (var1 != null && var1.hasItem()) {
         int var2 = AuctionLorePriceParser.parse(var1.getItem());
         if (var2 <= 0) {
            return Double.MAX_VALUE;
         } else {
            int var3 = Math.max(1, var1.getItem().getCount());
            return (double)var2 / (double)var3;
         }
      } else {
         return Double.MAX_VALUE;
      }
   }

   private static String и(int var0) {
      String var1 = Integer.toString(var0);
      StringBuilder var2 = new StringBuilder();
      int var3 = 0;

      for (int var4 = var1.length() - 1; var4 >= 0; var4--) {
         if (var3 > 0 && var3 % 3 == 0) {
            var2.insert(0, '.');
         }

         var2.insert(0, var1.charAt(var4));
         var3++;
      }

      return var2.toString();
   }

   private List<Slot> method_432__List_1wvunsu(AbstractContainerScreen<?> var1) {
      NonNullList var2 = var1.getMenu().slots;
      return var2 != null && !var2.isEmpty() ? var2.subList(0, Math.min(54, var2.size())) : List.of();
   }

   private static record AuctionOffer(int id, int price, double unitPrice) {
   }
}
