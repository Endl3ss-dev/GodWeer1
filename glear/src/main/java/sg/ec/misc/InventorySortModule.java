package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringUtil;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.equipment.Equippable;

public final class InventorySortModule extends Module {
   public static final int Нр = 41;
   public static final int НГ = 0;
   public static final int Нт = 0;
   public static final int НА = 0;
   public static final int Нг = 0;
   public static final int НЖ = 0;
   public static final String Еи = null;
   public static final String Ее = null;
   public static final String ЕМ = null;
   public static final String Еч = null;
   public static final String Еп = null;
   public static final String ЕЫ = null;
   private static final int[] ф = method_43b__intArray1();
   private final InventorySortModule.InventoryEntry[] field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1 = new InventorySortModule.InventoryEntry[41];
   private InventoryPresetStore field_417__YpFAxwQEeLbbtQjm_yf68aq = new InventoryPresetStore();
   private volatile JsonObject field_5fc5__JsonObject_76xh9f = this.field_417__YpFAxwQEeLbbtQjm_yf68aq.method_42a__JsonObject_76xh9f();
   private BooleanSupplier field_41d__BooleanSupplier_rfnif1 = () -> false;
   private boolean ЕС;
   private boolean Ед = true;
   private final SliderSetting delaySetting;
   private final ActionSetting openPanelSetting;
   private final ElapsedTimer elapsedTimer;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private boolean ЕИ;
   private int НЭ;
   private int НЙ;
   private int НФ;
   private int НЮ;
   private static final String MODULE_NAME = new String("InventorySort");
   private static final String MODULE_DESCRIPTION = new String("Сортирует инвентарь по выбранному шаблону");
   private static final String ЗЦз = new String("Задержка");
   private static final float ЗЦр = 50.0F;
   private static final float ЗЦГ = 250.0F;
   private static final float ЗЦт = 10.0F;
   private static final String ЗЦА = new String("Открыть панель");
   private static final String ЗЦг = new String("H");
   private static final String ЗЦЖ = new String("Инвентарь отсортирован");
   private static final String ЗЦЭ = new String("I");
   private static final String ЗЦЙ = new String("Сначала расставь предметы в шаблоне");
   private static final String ЗЦФ = new String("Тыква");
   private static final String ЗЦЮ = new String("Голова Джека");
   private static final String ЗЦъ = new String("Шар");
   private static final String ЗЦЛ = new String("Головы");
   private static final String ЗЦO = new String("Хорус");
   private static final String ЗЦТ = new String("Силка");
   private static final String ЗЦЧ = new String("Зелье силы");
   private static final String ЗЦв = new String("Скорка");
   private static final String ЗЦж = new String("Зелье скорости");
   private static final String ЗЦщ = new String("Огнестойка");
   private static final String ЗЦ7 = new String("Огнестойкость");
   private static final String ЗЦl = new String("Чарка");
   private static final String ЗЦо = new String("Золотое яблоко");
   private static final String ЗЦЪ = new String("Обсидиан");
   private static final String ЗЦй = new String("Кристалл Края");
   private static final String ЗЦЯ = new String("Эндер-жемчуг");
   private static final String ЗЦЦ = new String("Фейерверк");
   private static final String ЗЦ4 = new String("Тотем");
   private static final String ЗЦя = new String("Щит");
   private static final String ЗЦ5 = new String("Элитры");
   private static final String ЗЦэ = new String("Шлем");
   private static final String ЗЦ2 = new String("Нагрудник");
   private static final String ЗЦ6 = new String("Поножи");
   private static final String ЗЦ8 = new String("Ботинки");
   private static final String ЗЦю = new String("Меч");
   private static final String ЗЦм = new String("Кирка");
   private static final String ЗЦь = new String("Топор");
   private static final String ЗЦи = new String("Лопата");
   private static final String ЗЦе = new String("Funtime");
   private static final String ЗЦМ = new String("Эндер-жемчуг");
   private static final String ЗЦч = new String("Фейерверк");
   private static final String ЗЦп = new String("Хорус");
   private static final String ЗЦЫ = new String("Обсидиан");
   private static final String ЗЦ诶 = new String("Кристалл Края");
   private static final String ЗЦБ = new String("Тотем");
   private static final String ЗЦ西 = new String("Щит");
   private static final String ЗЦК = new String("[★]");
   private static final String ЗЦ弟 = new String("[⚡]");
   private static final String ЗЦО = new String("xxx");
   private static final int ЗЦВ = Integer.MIN_VALUE;
   private static final String ЗЦЬ = new String("Шар");
   private static final String ЗЦУ = new String("Тыква");
   private static final String ЗЦб = new String("Голова Джека");
   private static final String ЗЦС = new String("голова джека");
   private static final String ЗЦд = new String("джека");
   private static final String ЗЦИ = new String("\\s+");
   private static final String ЗЦ9 = new String(" ");
   private static final String ЗЦк = new String("Силка");
   private static final String ЗЦ3 = new String("Скорка");
   private static final String ЗЦ衣 = new String("Огнестойка");
   private static final String ЗЦХ = new String("Силка");
   private static final String ЗЦ1 = new String("Скорка");
   private static final String ЗЦн = new String("Огнестойка");
   private static final String ЗЦ_ = new String("Силка");
   private static final String ЗЦ0 = new String("Скорка");
   private static final String ЗЦу = new String("Огнестойка");

   private static String method_31(String var0) {
      return var0.replace(ЗЦК, "").replace(ЗЦ弟, "").replace(ЗЦО, "").trim();
   }

   private boolean л(ItemStack var1, Holder<MobEffect> var2) {
      if (var2 != null && var1 != null && !var1.isEmpty()) {
         if (!var1.is(Items.POTION) && !var1.is(Items.SPLASH_POTION) && !var1.is(Items.LINGERING_POTION)) {
            return false;
         } else {
            PotionContents var3 = (PotionContents)var1.get(DataComponents.POTION_CONTENTS);
            if (var3 == null) {
               return false;
            } else {
               for (MobEffectInstance var5 : var3.getAllEffects()) {
                  if (var5.getEffect().equals(var2)) {
                     return true;
                  }
               }

               return false;
            }
         }
      } else {
         return false;
      }
   }

   private boolean ы(int var1, ItemStack var2) {
      EquipmentSlot var3 = this.л(var1);
      if (var3 == null) {
         return true;
      } else if (var3 == EquipmentSlot.HEAD && var2.is(Items.PLAYER_HEAD)) {
         return true;
      } else {
         Equippable var4 = (Equippable)var2.get(DataComponents.EQUIPPABLE);
         return var4 != null && var4.slot() == var3;
      }
   }

   public void К(int var1) {
      this.Нш();
      if (var1 >= 0 && var1 < 41 && this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var1] != null) {
         this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var1] = null;
         this.Н西();
      }
   }

   public void НН() {
      if (this.field_417__YpFAxwQEeLbbtQjm_yf68aq.method_38_43b()) {
         this.Нй();
      }
   }

   private void Нд() {
      this.НЭ = -1;
      this.НЙ = -1;
      this.НЮ = 0;
      this.НФ = 8;
   }

   private void Нл() {
      if (MC.player != null) {
         if (!this.isEnabled()) {
            this.enable();
         } else {
            this.Нд();
            this.ЕИ = false;
            MC.gui.setScreen(new InventorySortScreen(this));
         }
      }
   }

   private boolean а(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && var1.is(Items.PLAYER_HEAD)) {
         String var2 = this.method_32(var1.getHoverName().getString());
         return var2.contains(ЗЦС) || var2.contains(ЗЦд);
      } else {
         return false;
      }
   }

   public void Ны() {
      if (MC.player != null) {
         this.Нш();
         if (!this.ла()) {
            NotificationOverlay.З(ЗЦЭ, ЗЦЙ, -1);
         } else {
            this.НО();
            this.Нд();
            this.ЕИ = true;
            this.elapsedTimer.reset();
         }
      }
   }

   public void НЙ() {
      if (this.field_417__YpFAxwQEeLbbtQjm_yf68aq.method_38_427()) {
         this.Нй();
      }
   }

   private void л(int var1, Identifier var2, String var3, int var4, InventorySortModule.ItemKind var5) {
      if (var1 >= 0 && var1 < 41 && var2 != null && BuiltInRegistries.ITEM.containsKey(var2)) {
         Item var6 = (Item)BuiltInRegistries.ITEM.getValue(var2);
         ItemStack var7 = this.method_43b__ItemStack_1batz4a(var5, var3, new ItemStack(var6));
         String var8 = this.method_43b__String_10kvj7p(var5, var3, var7);
         if (!var7.isEmpty()) {
            this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var1] = new InventorySortModule.InventoryEntry(
               var7.copyWithCount(1), var8, Math.max(1, var4), var5
            );
         }
      }
   }

   public void method_31(int var1, int var2) {
      if (this.Н(var1, var2)) {
         InventorySortModule.InventoryEntry var3 = this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var2];
         this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var2] = this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var1];
         this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var1] = var3;
         this.Н西();
      }
   }

   private int л(int var1, InventorySortModule.InventoryEntry var2) {
      int var3 = -1;
      int var4 = Integer.MIN_VALUE;

      for (int var5 = 0; var5 < 41; var5++) {
         if (var5 != var1) {
            ItemStack var6 = this.ы(var5);
            if (this.л(var2, var6) && this.ы(var1, var6)) {
               InventorySortModule.InventoryEntry var7 = this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var5];
               if (var7 == null || !this.л(var7, var6) || var7.count() > 1 && var6.getCount() != var7.count()) {
                  int var8 = var7 == null ? 200 : 80;
                  if (var5 >= 0 && var5 < 9) {
                     var8 += 25;
                  }

                  var8 -= Math.abs(var6.getCount() - var2.count());
                  if (var8 > var4) {
                     var4 = var8;
                     var3 = var5;
                  }
               }
            }
         }
      }

      return var3;
   }

   private InventorySortModule.ItemKind method_43b__InventorySortModule_gO9c67I43SAA72h8_1lcw3xo(ItemStack var1) {
      if (this.а(var1)) {
         return InventorySortModule.ItemKind.PUMPKIN;
      } else if (var1.is(Items.PLAYER_HEAD)) {
         return InventorySortModule.ItemKind.BALL;
      } else {
         return this.ы(var1) != null ? InventorySortModule.ItemKind.POTION : InventorySortModule.ItemKind.NORMAL;
      }
   }

   public void ф(int var1, int var2) {
      if (var1 >= 0 && var1 < 41) {
         this.Нш();
         InventorySortModule.InventoryEntry var3 = this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var1];
         if (var3 != null) {
            int var4 = Math.clamp((long)(var3.count() + var2), 1, var3.stack().getMaxStackSize());
            if (var4 != var3.count()) {
               this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var1] = new InventorySortModule.InventoryEntry(
                  var3.stack(), var3.name(), var4, var3.kind()
               );
               this.Н西();
            }
         }
      }
   }

   private boolean лЗ() {
      if (this.НЭ >= 0) {
         this.Н3();
         this.elapsedTimer.reset();
         return true;
      } else {
         for (int var4 : ф) {
            InventorySortModule.InventoryEntry var5 = this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var4];
            if (var5 != null && !var5.stack().isEmpty()) {
               ItemStack var6 = this.ы(var4);
               if (!this.л(var5, var6) || var5.count() > 1 && var6.getCount() != var5.count()) {
                  int var7 = this.л(var4, var5);
                  if (var7 >= 0) {
                     this.Я(var4, var7);
                     this.elapsedTimer.reset();
                     return true;
                  }
               }
            }
         }

         return false;
      }
   }

   private boolean л(InventorySortModule.InventoryEntry var1, ItemStack var2) {
      if (var1 != null && var2 != null && !var2.isEmpty()) {
         return switch (var1.kind()) {
            case NORMAL -> var2.getItem() == var1.stack().getItem();
            case BALL -> var2.is(Items.PLAYER_HEAD) && !this.а(var2);
            case PUMPKIN -> this.а(var2);
            case POTION -> this.л(var2, this.method_43b__Holder_1g4bwmg(var1.name()));
            case FUNTIME -> {
               SpecialItemCatalog.CatalogItem var3 = method_43b__R9qDeQhsD3Okzlwl_vM1kCBlOh69Tu815_zj1szy(var1.name());
               yield var3 != null && var3.matches(var2);
            }
         };
      } else {
         return false;
      }
   }

   public void У(String var1) {
      if (this.field_417__YpFAxwQEeLbbtQjm_yf68aq.Ач(var1)) {
         this.Нд();
         this.ЕИ = false;
         this.ЕС = true;
         this.Нш();
         this.На();
      }
   }

   public boolean лЙ() {
      return this.Ед;
   }

   public void л(int var1, ItemStack var2, String var3, InventorySortModule.ItemKind var4) {
      if (this.л(var1, var2) && var4 != null) {
         this.Нш();
         String var5 = this.method_43b__String_10kvj7p(var4, var3, var2);
         this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var1] = new InventorySortModule.InventoryEntry(
            this.method_43b__ItemStack_1batz4a(var4, var5, var2), var5, Math.max(1, var2.getCount()), var4
         );
         this.Н西();
      }
   }

   @Override
   public void onEnable() {
      this.Нл();
   }

   public void Н(BooleanSupplier var1) {
      this.field_41d__BooleanSupplier_rfnif1 = var1;
   }

   public void НЗ() {
      this.На();
   }

   private void Нй() {
      this.Нд();
      this.ЕИ = false;
      this.ЕС = true;
      this.Нш();
      this.На();
   }

   public boolean лй() {
      return this.field_417__YpFAxwQEeLbbtQjm_yf68aq.method_38_39();
   }

   private void Нш() {
      if (this.ЕС && MC.player != null) {
         Arrays.fill(this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1, null);

         for (InventoryPresetStore.PresetSlot var2 : this.field_417__YpFAxwQEeLbbtQjm_yf68aq.АК()) {
            this.л(var2.index(), Identifier.tryParse(var2.item()), var2.name(), var2.count(), InventorySortModule.ItemKind.valueOf(var2.kind()));
         }

         this.ЕС = false;
      }
   }

   @Override
   public void onDisable() {
      this.Нд();
      this.ЕИ = false;
      this.НО();
   }

   public boolean л(int var1, ItemStack var2) {
      return var1 >= 0 && var1 < 41 && var2 != null && !var2.isEmpty() && this.ы(var1, var2);
   }

   public List<InventorySortModule.CatalogEntry> method_424__List_1wvunsu() {
      if (this.method_43b__YpFAxwQEeLbbtQjm_W10Mz4pc0Yw631MK_1qz02zu() == InventoryPresetStore.ServerKind.FUNTIME) {
         return this.method_42a__List_1wvunsu();
      } else {
         ArrayList var1 = new ArrayList();
         this.л(var1, ЗЦФ, ЗЦЮ, this.method_43b__ItemStack_1batz4a(), InventorySortModule.ItemKind.PUMPKIN);
         this.л(var1, ЗЦъ, ЗЦЛ, this.method_44b__ItemStack_1batz4a(), InventorySortModule.ItemKind.BALL);
         this.л(var1, ЗЦO, "", new ItemStack(Items.CHORUS_FRUIT), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦТ, ЗЦЧ, this.л(Potions.STRENGTH), InventorySortModule.ItemKind.POTION);
         this.л(var1, ЗЦв, ЗЦж, this.л(Potions.SWIFTNESS), InventorySortModule.ItemKind.POTION);
         this.л(var1, ЗЦщ, ЗЦ7, this.л(Potions.FIRE_RESISTANCE), InventorySortModule.ItemKind.POTION);
         this.л(var1, ЗЦl, "", new ItemStack(Items.ENCHANTED_GOLDEN_APPLE), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦо, "", new ItemStack(Items.GOLDEN_APPLE), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦЪ, "", new ItemStack(Items.OBSIDIAN), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦй, "", new ItemStack(Items.END_CRYSTAL), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦЯ, "", new ItemStack(Items.ENDER_PEARL), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦЦ, "", new ItemStack(Items.FIREWORK_ROCKET), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦ4, "", new ItemStack(Items.TOTEM_OF_UNDYING), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦя, "", new ItemStack(Items.SHIELD), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦ5, "", new ItemStack(Items.ELYTRA), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦэ, "", new ItemStack(Items.NETHERITE_HELMET), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦ2, "", new ItemStack(Items.NETHERITE_CHESTPLATE), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦ6, "", new ItemStack(Items.NETHERITE_LEGGINGS), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦ8, "", new ItemStack(Items.NETHERITE_BOOTS), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦю, "", new ItemStack(Items.NETHERITE_SWORD), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦм, "", new ItemStack(Items.NETHERITE_PICKAXE), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦь, "", new ItemStack(Items.NETHERITE_AXE), InventorySortModule.ItemKind.NORMAL);
         this.л(var1, ЗЦи, "", new ItemStack(Items.NETHERITE_SHOVEL), InventorySortModule.ItemKind.NORMAL);
         return var1;
      }
   }

   private int л(int var1, int var2) {
      for (int var3 = 8; var3 >= 0; var3--) {
         if (var3 != var1 && var3 != var2) {
            InventorySortModule.InventoryEntry var4 = this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var3];
            if (var4 == null && this.ы(var3).isEmpty()) {
               return var3;
            }
         }
      }

      for (int var5 = 8; var5 >= 0; var5--) {
         if (var5 != var1 && var5 != var2) {
            return var5;
         }
      }

      return 8;
   }

   private ItemStack method_43b__ItemStack_1batz4a(InventorySortModule.ItemKind var1, String var2, ItemStack var3) {
      return switch (var1) {
         case NORMAL -> var3.copyWithCount(1);
         case BALL -> this.method_44b__ItemStack_1batz4a();
         case PUMPKIN -> this.method_43b__ItemStack_1batz4a();
         case POTION -> this.method_41d__ItemStack_1batz4a(var2);
         case FUNTIME -> {
            SpecialItemCatalog.CatalogItem var4 = method_43b__R9qDeQhsD3Okzlwl_vM1kCBlOh69Tu815_zj1szy(var2);
            yield var4 == null ? var3.copyWithCount(1) : л(var4);
         }
      };
   }

   private List<InventorySortModule.CatalogEntry> method_42a__List_1wvunsu() {
      ArrayList var1 = new ArrayList();

      for (SpecialItemCatalog.CatalogItem var3 : SpecialItemCatalog.З0) {
         this.л(var1, var3.name(), ЗЦе, л(var3), InventorySortModule.ItemKind.FUNTIME);
      }

      this.л(var1, ЗЦМ, "", new ItemStack(Items.ENDER_PEARL), InventorySortModule.ItemKind.NORMAL);
      this.л(var1, ЗЦч, "", new ItemStack(Items.FIREWORK_ROCKET), InventorySortModule.ItemKind.NORMAL);
      this.л(var1, ЗЦп, "", new ItemStack(Items.CHORUS_FRUIT), InventorySortModule.ItemKind.NORMAL);
      this.л(var1, ЗЦЫ, "", new ItemStack(Items.OBSIDIAN), InventorySortModule.ItemKind.NORMAL);
      this.л(var1, ЗЦ诶, "", new ItemStack(Items.END_CRYSTAL), InventorySortModule.ItemKind.NORMAL);
      this.л(var1, ЗЦБ, "", new ItemStack(Items.TOTEM_OF_UNDYING), InventorySortModule.ItemKind.NORMAL);
      this.л(var1, ЗЦ西, "", new ItemStack(Items.SHIELD), InventorySortModule.ItemKind.NORMAL);
      return var1;
   }

   public void НШ() {
      if (MC.player != null) {
         this.Нш();

         for (int var1 = 0; var1 < 41; var1++) {
            ItemStack var2 = this.ы(var1);
            this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var1] = var2.isEmpty()
               ? null
               : this.method_43b__InventorySortModule_cecScndIg9tEJpgs_yx66e2(var2);
         }

         this.Н西();
      }
   }

   public List<String> method_38() {
      return this.field_417__YpFAxwQEeLbbtQjm_yf68aq.АХ();
   }

   private void На() {
      this.field_5fc5__JsonObject_76xh9f = this.field_417__YpFAxwQEeLbbtQjm_yf68aq.method_42a__JsonObject_76xh9f();
      this.Ед = this.field_41d__BooleanSupplier_rfnif1.getAsBoolean();
   }

   private String method_32(String var1) {
      return StringUtil.stripColor(var1 == null ? "" : var1).toLowerCase(Locale.ROOT).replaceAll(ЗЦИ, ЗЦ9).trim();
   }

   public void method_44c__void(String var1) {
      this.field_417__YpFAxwQEeLbbtQjm_yf68aq.зш(var1);
      this.На();
   }

   private String ы(ItemStack var1) {
      if (this.л(var1, MobEffects.STRENGTH)) {
         return ЗЦХ;
      } else if (this.л(var1, MobEffects.SPEED)) {
         return ЗЦ1;
      } else {
         return this.л(var1, MobEffects.FIRE_RESISTANCE) ? ЗЦн : null;
      }
   }

   private boolean ы(ItemStack var1, boolean var2) {
      return var1.is(Items.PLAYER_HEAD) && this.а(var1) == var2;
   }

   private void Н3() {
      int var1 = MC.player.inventoryMenu.containerId;
      int var2 = З(this.НЭ);
      int var3 = З(this.НЙ);
      if (this.НЮ == 0) {
         this.л(var1, var3, this.НФ);
      } else if (this.НЮ == 1) {
         this.л(var1, var2, this.НФ);
      } else {
         this.л(var1, var3, this.НФ);
      }

      this.НЮ++;
      if (this.НЮ > 2) {
         this.Нд();
      }
   }

   public JsonObject method_448__JsonObject_76xh9f() {
      return this.field_5fc5__JsonObject_76xh9f.deepCopy();
   }

   private Holder<MobEffect> method_43b__Holder_1g4bwmg(String var1) {
      if (ЗЦ_.equals(var1)) {
         return MobEffects.STRENGTH;
      } else if (ЗЦ0.equals(var1)) {
         return MobEffects.SPEED;
      } else {
         return ЗЦу.equals(var1) ? MobEffects.FIRE_RESISTANCE : null;
      }
   }

   public InventoryPresetStore.ServerKind method_43b__YpFAxwQEeLbbtQjm_W10Mz4pc0Yw631MK_1qz02zu() {
      return this.field_417__YpFAxwQEeLbbtQjm_yf68aq.method_424__YpFAxwQEeLbbtQjm_W10Mz4pc0Yw631MK_1qz02zu();
   }

   public boolean ла() {
      this.Нш();

      for (InventorySortModule.InventoryEntry var4 : this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1) {
         if (var4 != null && !var4.stack().isEmpty()) {
            return true;
         }
      }

      return false;
   }

   private void Я(int var1, int var2) {
      int var3 = З(var1);
      int var4 = З(var2);
      if (var3 >= 0 && var4 >= 0 && var3 != var4) {
         int var5 = MC.player.inventoryMenu.containerId;
         if (var1 >= 0 && var1 < 9) {
            this.л(var5, var4, var1);
         } else if (var2 >= 0 && var2 < 9) {
            this.л(var5, var3, var2);
         } else if (var1 == 40) {
            this.л(var5, var4, 40);
         } else if (var2 == 40) {
            this.л(var5, var3, 40);
         } else {
            this.НЭ = var1;
            this.НЙ = var2;
            this.НФ = this.л(var1, var2);
            this.НЮ = 0;
            this.Н3();
         }
      }
   }

   public String method_35_411() {
      return this.field_417__YpFAxwQEeLbbtQjm_yf68aq.method_35_410();
   }

   private static ItemStack л(SpecialItemCatalog.CatalogItem var0) {
      ItemStack var1 = FuntimeItemCatalog.getHeadStack(method_31(var0.name()));
      return var1 == null ? var0.stack() : var1.copyWithCount(1);
   }

   public void л(InventoryPresetStore var1) {
      this.field_417__YpFAxwQEeLbbtQjm_yf68aq = var1;
      this.ЕС = true;
      this.field_5fc5__JsonObject_76xh9f = this.field_417__YpFAxwQEeLbbtQjm_yf68aq.method_42a__JsonObject_76xh9f();
      this.Ед = true;
   }

   private static int[] method_43b__intArray1() {
      int[] var0 = new int[41];
      int var1 = 0;
      var0[var1++] = 39;
      var0[var1++] = 38;
      var0[var1++] = 37;
      var0[var1++] = 36;
      var0[var1++] = 40;
      int var2 = 0;

      while (var2 < 9) {
         var0[var1++] = var2++;
      }

      var2 = 9;

      while (var2 < 36) {
         var0[var1++] = var2++;
      }

      return var0;
   }

   private ItemStack method_41d__ItemStack_1batz4a(String var1) {
      if (ЗЦк.equals(var1)) {
         return this.л(Potions.STRENGTH);
      } else if (ЗЦ3.equals(var1)) {
         return this.л(Potions.SWIFTNESS);
      } else {
         return ЗЦ衣.equals(var1) ? this.л(Potions.FIRE_RESISTANCE) : this.л(Potions.STRENGTH);
      }
   }

   private void л(int var1, int var2, int var3) {
      MC.gameMode.handleContainerInput(var1, var2, var3, ContainerInput.SWAP, MC.player);
   }

   private ItemStack ы(int var1) {
      if (MC.player == null) {
         return ItemStack.EMPTY;
      } else if (var1 >= 0 && var1 < 36) {
         return MC.player.getInventory().getItem(var1);
      } else {
         return switch (var1) {
            case 36 -> MC.player.getItemBySlot(EquipmentSlot.FEET);
            case 37 -> MC.player.getItemBySlot(EquipmentSlot.LEGS);
            case 38 -> MC.player.getItemBySlot(EquipmentSlot.CHEST);
            case 39 -> MC.player.getItemBySlot(EquipmentSlot.HEAD);
            case 40 -> MC.player.getOffhandItem();
            default -> ItemStack.EMPTY;
         };
      }
   }

   public void Нl() {
      this.field_417__YpFAxwQEeLbbtQjm_yf68aq.ме();
      this.Нд();
      this.ЕИ = false;
      this.ЕС = true;
      this.Нш();
      this.На();
   }

   public boolean лl() {
      return this.field_417__YpFAxwQEeLbbtQjm_yf68aq.method_38_5f();
   }

   private ItemStack method_43b__ItemStack_1batz4a() {
      ItemStack var1 = this.л(true);
      if (!var1.isEmpty()) {
         return var1;
      } else {
         ItemStack var2 = new ItemStack(Items.PLAYER_HEAD);
         var2.set(DataComponents.CUSTOM_NAME, Component.literal(ЗЦб));
         return var2;
      }
   }

   private String method_43b__String_10kvj7p(InventorySortModule.ItemKind var1, String var2, ItemStack var3) {
      return switch (var1) {
         case NORMAL, FUNTIME -> var2 != null && !var2.isBlank() ? var2 : var3.getHoverName().getString();
         case BALL -> ЗЦЬ;
         case PUMPKIN -> ЗЦУ;
         case POTION -> {
            String var4 = this.ы(var3);
            yield var4 != null ? var4 : var2;
         }
      };
   }

   public void л(InventoryPresetStore.ServerKind var1) {
      if (var1 != this.field_417__YpFAxwQEeLbbtQjm_yf68aq.method_424__YpFAxwQEeLbbtQjm_W10Mz4pc0Yw631MK_1qz02zu()) {
         this.field_417__YpFAxwQEeLbbtQjm_yf68aq.Ф(var1);
         this.На();
      }
   }

   private static SpecialItemCatalog.CatalogItem method_43b__R9qDeQhsD3Okzlwl_vM1kCBlOh69Tu815_zj1szy(String var0) {
      return SpecialItemCatalog.З0.stream().filter(var1 -> var1.name().equals(var0)).findFirst().orElse(null);
   }

   public void л(int var1, ItemStack var2, String var3) {
      this.л(var1, var2, var3, this.method_43b__InventorySortModule_gO9c67I43SAA72h8_1lcw3xo(var2));
   }

   public void Н诶() {
      this.Нш();

      for (int var1 = 0; var1 < this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1.length; var1++) {
         this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var1] = null;
      }

      this.Н西();
   }

   private void Ъ(PlayerTickEvent var1) {
      if (this.ЕИ) {
         if (MC.player == null || MC.level == null || MC.gameMode == null) {
            this.ЕИ = false;
         } else if (!(MC.gui.screen() instanceof InventorySortScreen)) {
            if (!(MC.player.containerMenu instanceof InventoryMenu)) {
               this.ЕИ = false;
            } else if (this.elapsedTimer.hasElapsed(this.delaySetting.getValue().longValue())) {
               if (!MC.player.inventoryMenu.getCarried().isEmpty()) {
                  this.НО();
                  this.elapsedTimer.reset();
               } else if (!this.лЗ()) {
                  this.НО();
                  this.Нд();
                  this.ЕИ = false;
                  NotificationOverlay.З(ЗЦг, ЗЦЖ, -1);
               }
            }
         }
      }
   }

   public InventorySortModule.InventoryEntry[] method_43b__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1() {
      this.Нш();
      return this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1;
   }

   private static int З(int var0) {
      if (var0 >= 0 && var0 < 9) {
         return 36 + var0;
      } else if (var0 >= 9 && var0 < 36) {
         return var0;
      } else {
         return switch (var0) {
            case 36 -> 8;
            case 37 -> 7;
            case 38 -> 6;
            case 39 -> 5;
            case 40 -> 45;
            default -> -1;
         };
      }
   }

   private ItemStack л(Holder<Potion> var1) {
      return PotionContents.createItemStack(Items.SPLASH_POTION, var1);
   }

   public boolean Н(int var1, int var2) {
      this.Нш();
      if (var1 >= 0 && var1 < 41 && var1 != var2 && this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var1] != null) {
         return !this.л(var2, this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var1].stack())
            ? false
            : this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var2] == null
               || this.л(var1, this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var2].stack());
      } else {
         return false;
      }
   }

   private InventorySortModule.InventoryEntry method_43b__InventorySortModule_cecScndIg9tEJpgs_yx66e2(ItemStack var1) {
      if (this.method_43b__YpFAxwQEeLbbtQjm_W10Mz4pc0Yw631MK_1qz02zu() == InventoryPresetStore.ServerKind.FUNTIME) {
         SpecialItemCatalog.CatalogItem var4 = SpecialItemCatalog.method_35(var1);
         return var4 != null
            ? new InventorySortModule.InventoryEntry(л(var4), var4.name(), var1.getCount(), InventorySortModule.ItemKind.FUNTIME)
            : new InventorySortModule.InventoryEntry(
               var1.copyWithCount(1), var1.getHoverName().getString(), var1.getCount(), InventorySortModule.ItemKind.NORMAL
            );
      } else {
         InventorySortModule.ItemKind var2 = this.method_43b__InventorySortModule_gO9c67I43SAA72h8_1lcw3xo(var1);
         String var3 = this.method_43b__String_10kvj7p(var2, var1.getHoverName().getString(), var1);
         return new InventorySortModule.InventoryEntry(this.method_43b__ItemStack_1batz4a(var2, var3, var1), var3, var1.getCount(), var2);
      }
   }

   public InventorySortModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.delaySetting = new SliderSetting(ЗЦз, 50.0F, 0.0F, 250.0F).withStep(10.0F);
      this.openPanelSetting = new ActionSetting(ЗЦА).onAction(this::Нл).method_418__ActionSetting_1k40qf3();
      this.elapsedTimer = new ElapsedTimer();
      this.playerTickEventListener = this::Ъ;
      this.НЭ = -1;
      this.НЙ = -1;
      this.НФ = 8;
      this.addSettings(new Setting[]{this.delaySetting, this.openPanelSetting});
   }

   private void Н西() {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1.length; var2++) {
         InventorySortModule.InventoryEntry var3 = this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1[var2];
         if (var3 != null && !var3.stack().isEmpty()) {
            var1.add(
               new InventoryPresetStore.PresetSlot(
                  var2, BuiltInRegistries.ITEM.getKey(var3.stack().getItem()).toString(), var3.name(), var3.count(), var3.kind().name()
               )
            );
         }
      }

      this.field_417__YpFAxwQEeLbbtQjm_yf68aq.诶(var1);
      this.На();
   }

   private void л(List<InventorySortModule.CatalogEntry> var1, String var2, String var3, ItemStack var4, InventorySortModule.ItemKind var5) {
      if (var4 != null && !var4.isEmpty()) {
         var1.add(new InventorySortModule.CatalogEntry(var2, var3, var4.copyWithCount(1), var5));
      }
   }

   public void Э(String var1) {
      this.field_417__YpFAxwQEeLbbtQjm_yf68aq.зO(var1);
      this.На();
   }

   private ItemStack method_44b__ItemStack_1batz4a() {
      ItemStack var1 = this.л(false);
      return var1.isEmpty() ? new ItemStack(Items.PLAYER_HEAD) : var1;
   }

   private EquipmentSlot л(int var1) {
      return switch (var1) {
         case 36 -> EquipmentSlot.FEET;
         case 37 -> EquipmentSlot.LEGS;
         case 38 -> EquipmentSlot.CHEST;
         case 39 -> EquipmentSlot.HEAD;
         default -> null;
      };
   }

   private void НО() {
      if (MC.player != null && MC.gameMode != null) {
         ItemStack var1 = MC.player.inventoryMenu.getCarried();
         if (!var1.isEmpty()) {
            int var2 = -1;

            for (int var3 = 9; var3 < 36; var3++) {
               if (this.ы(var3).isEmpty()) {
                  var2 = var3;
                  break;
               }
            }

            if (var2 < 0) {
               for (int var4 = 0; var4 < 9; var4++) {
                  if (this.ы(var4).isEmpty()) {
                     var2 = var4;
                     break;
                  }
               }
            }

            if (var2 >= 0) {
               MC.gameMode.handleContainerInput(MC.player.inventoryMenu.containerId, З(var2), 0, ContainerInput.PICKUP, MC.player);
            }
         }
      }
   }

   private ItemStack л(boolean var1) {
      if (MC.player == null) {
         return ItemStack.EMPTY;
      } else {
         ItemStack var2 = MC.player.getItemBySlot(EquipmentSlot.HEAD);
         if (this.ы(var2, var1)) {
            return var2.copyWithCount(1);
         } else {
            ItemStack var3 = MC.player.getOffhandItem();
            if (this.ы(var3, var1)) {
               return var3.copyWithCount(1);
            } else {
               for (int var4 = 0; var4 < 36; var4++) {
                  ItemStack var5 = MC.player.getInventory().getItem(var4);
                  if (this.ы(var5, var1)) {
                     return var5.copyWithCount(1);
                  }
               }

               return ItemStack.EMPTY;
            }
         }
      }
   }

   public static record CatalogEntry(String name, String subtitle, ItemStack stack, InventorySortModule.ItemKind kind) {
      public String label() {
         return this.kind == InventorySortModule.ItemKind.FUNTIME ? InventorySortModule.method_31(this.name) : this.name;
      }
   }

   public static record InventoryEntry(ItemStack stack, String name, int count, InventorySortModule.ItemKind kind) {
      public String label() {
         return this.kind == InventorySortModule.ItemKind.FUNTIME ? InventorySortModule.method_31(this.name) : this.name;
      }
   }

   public static enum ItemKind {
      NORMAL,
      BALL,
      PUMPKIN,
      POTION,
      FUNTIME;
   }
}
