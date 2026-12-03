package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.VaultBlock;
import net.minecraft.world.level.block.entity.vault.VaultBlockEntity;
import net.minecraft.world.level.block.entity.vault.VaultState;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public final class AutoVaultModule extends Module {
   private static final String Д必 = "Трезубец";
   private static final String ДП = null;
   private static final String Дф = null;
   private static final String Дл = null;
   private final BooleanSetting normalVaultsSetting;
   private final BooleanSetting ominousVaultsSetting;
   private final BooleanSetting itemFilterSetting;
   private final MultiToggleSetting requiredItemsSetting;
   private final BooleanSetting windBurstOnlySetting;
   private final BooleanSetting showItemSetting;
   private final TextSetting customItemIdsSetting;
   private final SliderSetting delayTicksSetting;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private int рС;
   private static final String MODULE_NAME = new String("Auto Vault");
   private static final String MODULE_DESCRIPTION = new String("Автоматически открывает вольты, когда в них крутится нужный предмет");
   private static final String ТЙ = new String("Обычные вольты");
   private static final String ТФ = new String("Ominous вольты");
   private static final String ТЮ = new String("Фильтр по предмету");
   private static final String Тъ = new String("Нужные предметы");
   private static final String ТЛ = new String("Трезубец");
   private static final String ТO = new String("Булава");
   private static final String ТТ = new String("Тяжёлое ядро");
   private static final String ТЧ = new String("Зачарованная книга");
   private static final String Тв = new String("Только Wind Burst");
   private static final String Тж = new String("Показывать предмет");
   private static final String Тщ = new String("Свои предметы (id через запятую)");
   private static final String Т7 = new String("Задержка (тики)");
   private static final float Тl = 8.0F;
   private static final float То = 20.0F;
   private static final String ТЪ = new String("Трезубец");
   private static final String Тй = new String("Булава");
   private static final String ТЯ = new String("Тяжёлое ядро");
   private static final String ТЦ = new String("Зачарованная книга");
   private static final String Т4 = new String("[,;\\s]+");
   private static final String Тя = new String("Ominous: ");
   private static final String Т5 = new String("Вольт: ");
   private static final String Тэ = new String(" [Wind Burst]");
   private static final String Т2 = new String("Зачарованная книга");

   private void Ф(ItemStack var1, boolean var2, boolean var3) {
      if (MC.gui != null && MC.gui.hud != null) {
         ChatFormatting var4 = var3 ? ChatFormatting.GREEN : ChatFormatting.RED;
         MutableComponent sx = Component.literal(var2 ? Тя : Т5).withStyle(ChatFormatting.GRAY).append(var1.getHoverName().copy().withStyle(var4));
         if (var1.is(Items.ENCHANTED_BOOK) && this.Oи(var1)) {
            sx.append(Component.literal(Тэ).withStyle(ChatFormatting.LIGHT_PURPLE));
         }

         MC.gui.hud.setOverlayMessage(sx, false);
      }
   }

   private boolean OЦ(ItemStack var1) {
      if (this.requiredItemsSetting.isSelected(ТЪ) && var1.is(Items.TRIDENT)) {
         return true;
      } else if (this.requiredItemsSetting.isSelected(Тй) && var1.is(Items.MACE)) {
         return true;
      } else if (this.requiredItemsSetting.isSelected(ТЯ) && var1.is(Items.HEAVY_CORE)) {
         return true;
      } else {
         return this.requiredItemsSetting.isSelected(ТЦ) && var1.is(Items.ENCHANTED_BOOK) && (!this.windBurstOnlySetting.getValue() || this.Oи(var1))
            ? true
            : this.Oе(var1);
      }
   }

   private boolean Oи(ItemStack var1) {
      ItemEnchantments var2 = (ItemEnchantments)var1.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY);
      if (var2.isEmpty()) {
         return false;
      } else {
         for (Holder var4 : var2.keySet()) {
            if (var4.is(Enchantments.WIND_BURST)) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean Oе(ItemStack var1) {
      String var2 = this.customItemIdsSetting.getValue();
      if (var2 != null && !var2.isBlank()) {
         for (String var6 : var2.split(Т4)) {
            if (!var6.isBlank()) {
               Identifier var7 = Identifier.tryParse(var6.trim().toLowerCase(Locale.ROOT));
               if (var7 != null) {
                  Item var8 = (Item)BuiltInRegistries.ITEM.getOptional(var7).orElse(null);
                  if (var8 != null && var1.is(var8)) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public void onDisable() {
      this.рС = 0;
   }

   private InteractionHand Ф(boolean var1) {
      Item var2 = var1 ? Items.OMINOUS_TRIAL_KEY : Items.TRIAL_KEY;
      if (MC.player.getMainHandItem().is(var2)) {
         return InteractionHand.MAIN_HAND;
      } else {
         return MC.player.getOffhandItem().is(var2) ? InteractionHand.OFF_HAND : null;
      }
   }

   private void OЪ(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null && MC.gameMode != null) {
         if (this.рС > 0) {
            this.рС--;
         }

         if ((MC.gui == null || MC.gui.screen() == null)
            && !MC.player.isUsingItem()
            && !MC.player.isDeadOrDying()
            && MC.hitResult instanceof BlockHitResult var2) {
            BlockState var10 = MC.level.getBlockState(var2.getBlockPos());
            if (var10.getBlock() instanceof VaultBlock && var10.getValue(VaultBlock.STATE) == VaultState.ACTIVE) {
               boolean var4 = (Boolean)var10.getValue(VaultBlock.OMINOUS);
               if ((var4 ? this.ominousVaultsSetting.getValue() : this.normalVaultsSetting.getValue())
                  && MC.level.getBlockEntity(var2.getBlockPos()) instanceof VaultBlockEntity var5) {
                  ItemStack var11 = var5.getSharedData().getDisplayItem();
                  boolean var7;
                  if (this.itemFilterSetting.getValue()) {
                     if (var11.isEmpty()) {
                        return;
                     }

                     var7 = this.OЦ(var11);
                  } else {
                     var7 = true;
                  }

                  if (!var11.isEmpty() && this.showItemSetting.getValue()) {
                     this.Ф(var11, var4, var7);
                  }

                  if (this.рС <= 0 && var7) {
                     InteractionHand var8 = this.Ф(var4);
                     if (var8 != null) {
                        InteractionResult var9 = MC.gameMode.useItemOn(MC.player, var8, var2);
                        if (var9.consumesAction()) {
                           MC.player.swing(var8);
                           this.рС = Math.max(1, Math.round(this.delayTicksSetting.getValue()));
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public AutoVaultModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.normalVaultsSetting = new BooleanSetting(ТЙ, true);
      this.ominousVaultsSetting = new BooleanSetting(ТФ, true);
      this.itemFilterSetting = new BooleanSetting(ТЮ, true);
      this.requiredItemsSetting = new MultiToggleSetting(
            Тъ, new SettingOption(ТЛ, true), new SettingOption(ТO, true), new SettingOption(ТТ, true), new SettingOption(ТЧ, true)
         )
         .visibleWhen(this.itemFilterSetting::getValue);
      this.windBurstOnlySetting = new BooleanSetting(Тв, true).visibleWhen(() -> this.itemFilterSetting.getValue() && this.requiredItemsSetting.isSelected(Т2));
      this.showItemSetting = new BooleanSetting(Тж, true);
      this.customItemIdsSetting = new TextSetting(Тщ, "").visibleWhen(this.itemFilterSetting::getValue);
      this.delayTicksSetting = new SliderSetting(Т7, 8.0F, 2.0F, 20.0F).withStep(1.0F);
      this.playerTickEventListener = this::OЪ;
      this.addSettings(
         new Setting[]{
            this.normalVaultsSetting,
            this.ominousVaultsSetting,
            this.itemFilterSetting,
            this.requiredItemsSetting,
            this.windBurstOnlySetting,
            this.showItemSetting,
            this.customItemIdsSetting,
            this.delayTicksSetting
         }
      );
   }
}
