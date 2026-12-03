package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import org.joml.Matrix4f;

public class KitHelperModule extends Module {
   private static final int зф = 10;
   private static final int зл = 0;
   private static final int зД = 0;
   private static final int зШ = 0;
   private static final String MODULE_NAME = new String("KitHelper");
   private final MultiToggleSetting checksSetting;
   private final TimedAnimation timedAnimation;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private String лЧ;
   private static final String MODULE_DESCRIPTION = new String("Предупреждает, если нет тотема или мало гепла, перлов и бафов");
   private static final String аф1 = new String("Проверять");
   private static final String афн = new String("Тотем");
   private static final String аф_ = new String("Гепл");
   private static final String аф0 = new String("Перлы");
   private static final String афу = new String("Зелья");
   private static final String алх = new String("Тотем");
   private static final float афI = 12.0F;
   private static final float афы = 0.01F;
   private static final float афш = 0.82F;
   private static final float афц = 0.18F;
   private static final float алЕ = 280.0F;
   private static final float алЗ = 18.0F;
   private static final float алН = 11.0F;
   private static final float алЩ = 0.18F;
   private static final float ала = 200.0F;
   private static final float алс = 255.0F;
   private static final String ал必 = new String("тотем");
   private static final String алП = new String("Гепл");
   private static final String алф = new String("гепл");
   private static final String алл = new String("Перлы");
   private static final String алД = new String("перлы");
   private static final String алШ = new String("Зелья");
   private static final String алР = new String("бафы");
   private static final String алз = new String(", ");
   private static final EquipmentSlot[] П = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

   public KitHelperModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.checksSetting = new MultiToggleSetting(
         аф1, new SettingOption(афн, true), new SettingOption(аф_, true), new SettingOption(аф0, true), new SettingOption(афу, true)
      );
      this.timedAnimation = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
      this.playerTickEventListener = this::弟р;
      this.hudRenderEventListener = this::с;
      this.лЧ = "";
      this.addSettings(new Setting[]{this.checksSetting});
   }

   private boolean Ее() {
      if (MC.player == null || MC.level == null) {
         return false;
      } else if (!MC.player.isCreative() && !MC.player.isSpectator()) {
         return this.лЧ.isBlank() ? false : this.Е3() || this.Еп();
      } else {
         return false;
      }
   }

   private void с(HudRenderEvent var1) {
      this.лЧ = this.Сl();
      this.timedAnimation.update(this.Ее() ? 1.0F : 0.0F);
      float var2 = this.timedAnimation.getValue();
      if (!(var2 <= 0.01F) && !this.лЧ.isBlank()) {
         float var3 = 0.82F + 0.18F * Mth.sin((double)((float)System.currentTimeMillis() / 280.0F));
         float var4 = var2 * var3;
         float var5 = (float)MC.getWindow().getScreenWidth();
         float var6 = (float)MC.getWindow().getScreenHeight();
         byte var7 = 16;
         float var8 = SdfFonts.medium().getRenderer().getWidth(this.лЧ, (float)var7, 0.0F);
         float var9 = GuiRenderContext.getCapHeight(SdfFonts.medium(), (float)var7);
         float var10 = 18.0F;
         float var11 = 11.0F;
         float var12 = var8 + var10 * 2.0F;
         float var13 = var9 + var11 * 2.0F;
         float var14 = (var5 - var12) / 2.0F;
         float var15 = var6 * 0.18F;
         float var16 = var14 + var10;
         float var17 = GuiRenderContext.getTextCenteredY(SdfFonts.medium(), this.лЧ, var15 + var13 / 2.0F, (float)var7);
         GuiRenderContext.setMatrix(new Matrix4f());
         GuiDrawing.beginBatch(SdfFonts.medium());

         try {
            GuiDrawing.drawRoundedRect(var14, var15, var12, var13, var13 / 2.0F, ColorUtils.packArgb(28, 16, 4, (double)((int)(200.0F * var2))));
            GuiDrawing.drawText(SdfFonts.medium(), this.лЧ, var16, var17, var7, ColorUtils.packArgb(255, 196, 72, (double)((int)(255.0F * var4))));
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium());
         }
      }
   }

   @Override
   public void onDisable() {
      this.timedAnimation.reset(0.0F);
      this.лЧ = "";
   }

   private int method_38(Item... var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < MC.player.getInventory().getContainerSize(); var3++) {
         var2 += method_38(MC.player.getInventory().getItem(var3), var1);
      }

      return var2;
   }

   private boolean Е3() {
      for (EquipmentSlot var4 : П) {
         if (!this.弟O(MC.player.getItemBySlot(var4))) {
            return false;
         }
      }

      return true;
   }

   private boolean Еп() {
      return MC.gui.screen() instanceof InventoryScreen;
   }

   private boolean 弟O(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && А(var1.getItem()) ? this.Р(var1) >= 2 : false;
   }

   private String Сl() {
      if (MC.player == null) {
         return "";
      } else {
         ArrayList var1 = new ArrayList();
         if (this.checksSetting.isSelected(алх) && this.method_38(Items.TOTEM_OF_UNDYING) <= 0) {
            var1.add(ал必);
         }

         if (this.checksSetting.isSelected(алП) && this.method_38(Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE) < 10) {
            var1.add(алф);
         }

         if (this.checksSetting.isSelected(алл) && this.method_38(Items.ENDER_PEARL) < 3) {
            var1.add(алД);
         }

         if (this.checksSetting.isSelected(алШ) && this.method_38(Items.SPLASH_POTION, Items.LINGERING_POTION, Items.POTION) < 2) {
            var1.add(алР);
         }

         return var1.isEmpty() ? "" : "Проверьте кит: " + String.join(алз, var1);
      }
   }

   private static boolean А(Item var0) {
      return var0 == Items.DIAMOND_HELMET
         || var0 == Items.DIAMOND_CHESTPLATE
         || var0 == Items.DIAMOND_LEGGINGS
         || var0 == Items.DIAMOND_BOOTS
         || var0 == Items.NETHERITE_HELMET
         || var0 == Items.NETHERITE_CHESTPLATE
         || var0 == Items.NETHERITE_LEGGINGS
         || var0 == Items.NETHERITE_BOOTS;
   }

   private int Р(ItemStack var1) {
      if (MC.level == null) {
         return 0;
      } else {
         try {
            Reference var2 = MC.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PROTECTION);
            return EnchantmentHelper.getItemEnchantmentLevel(var2, var1);
         } catch (Throwable var31) {
            return 0;
         }
      }
   }

   private void 弟р(PlayerTickEvent var1) {
      this.лЧ = this.Сl();
      this.timedAnimation.update(this.Ее() ? 1.0F : 0.0F);
   }

   private static int method_38(ItemStack var0, Item... var1) {
      if (var0 != null && !var0.isEmpty()) {
         for (Item var5 : var1) {
            if (var0.is(var5)) {
               return var0.getCount();
            }
         }

         return 0;
      } else {
         return 0;
      }
   }
}
