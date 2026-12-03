package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
public final class PlayerWarningTracker {
   private static final String Ъ_ = new String("Скоро сломается: ");
   private final Map<EquipmentSlot, PlayerWarningTracker.DurabilityWarning> ЕН = new EnumMap<>(EquipmentSlot.class);
   private final Map<Holder<MobEffect>, PlayerWarningTracker.EffectWarning> ЕЩ = new HashMap<>();
   private final Set<Holder<MobEffect>> Ч = new HashSet<>();
   private Player 必;
   private Level Н;
   private static final double Ъ衣 = 100.0;
   private static final double ЪХ = 10.0;
   private static final double Ъ1 = 5.0;
   private static final double Ън = 5.0;
   private static final String Ъ0 = new String(" — осталось ");
   private static final String Ъы = new String("Скоро закончится эффект: ");
   private static final double Ъу = 200.0;
   private static final double ЪI = 100.0;
   private static final String Ъш = new String(" — осталось ");
   private static final String Ъц = new String(" сек.");
   private static final EquipmentSlot[] Щ = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

   void Ы(Player var1, boolean var2, boolean var3) {
      if (!var1.isAlive()) {
         this.ч必();
      } else {
         if (this.必 != var1 || this.Н != var1.level()) {
            this.ч必();
            this.必 = var1;
            this.Н = var1.level();
         }

         if (var2) {
            this.г(var1);
         } else {
            this.ЕН.clear();
         }

         if (var3) {
            this.п(var1);
         } else {
            this.ЕЩ.clear();
            this.Ч.clear();
         }
      }
   }

   private void п(Player var1) {
      this.Ч.clear();

      for (MobEffectInstance var3 : var1.getActiveEffects()) {
         if (!var3.isInfiniteDuration()
            && var3.getDuration() > 0
            && !var3.isAmbient()
            && var3.showIcon()
            && !((MobEffect)var3.getEffect().value()).isInstantaneous()) {
            Holder var4 = var3.getEffect();
            this.Ч.add(var4);
            PlayerWarningTracker.EffectWarning var5 = this.ЕЩ.get(var4);
            if (var5 == null || var5.ЩЛ != var3.getAmplifier()) {
               var5 = new PlayerWarningTracker.EffectWarning(var3.getAmplifier());
               this.ЕЩ.put(var4, var5);
            }

            if (var5.З.Й((double)var3.getDuration(), 200.0, 100.0)) {
               int var6 = (var3.getDuration() + 19) / 20;
               int var7 = var3.getDuration() <= 100 ? ColorUtils.opaqueRgb(255, 180, 65) : ColorUtils.opaqueRgb(115, 185, 255);
               MutableComponent var8 = Component.literal(Localization.translate(Ъы))
                  .append(PotionContents.getPotionDescription(var4, var3.getAmplifier()))
                  .append(Localization.translate(Ъш))
                  .append(Component.literal(var6 + Localization.translate(Ъц)).withColor(var7));
               ItemStack var9 = new ItemStack(Items.POTION);
               var9.set(
                  DataComponents.POTION_CONTENTS, PotionContents.EMPTY.withEffectAdded(new MobEffectInstance(var4, var3.getDuration(), var3.getAmplifier()))
               );
               NotificationOverlay.З(var8, var9, var7, NotificationCategory.EFFECTS);
            }
         }
      }

      this.ЕЩ.keySet().removeIf(var1x -> !this.Ч.contains(var1x));
   }

   void ч必() {
      this.ЕН.clear();
      this.ЕЩ.clear();
      this.Ч.clear();
      this.必 = null;
      this.Н = null;
   }

   private void г(Player var1) {
      for (EquipmentSlot var5 : Щ) {
         ItemStack var6 = var1.getItemBySlot(var5);
         if (!var6.isEmpty() && var6.isDamageableItem() && var6.getMaxDamage() > 0) {
            PlayerWarningTracker.DurabilityWarning var7 = this.ЕН.get(var5);
            if (var7 == null || !var7.Л(var6)) {
               var7 = new PlayerWarningTracker.DurabilityWarning(var6);
               this.ЕН.put(var5, var7);
            }

            int var8 = Math.max(0, var6.getMaxDamage() - var6.getDamageValue());
            double var9 = (double)var8 * 100.0 / (double)var6.getMaxDamage();
            if (var7.Н.Й(var9, 10.0, 5.0)) {
               int var11 = var9 <= 5.0 ? ColorUtils.opaqueRgb(255, 70, 70) : ColorUtils.opaqueRgb(255, 180, 65);
               MutableComponent var12 = Component.literal(Localization.translate(Ъ_))
                  .append(var6.getHoverName().copy())
                  .append(Localization.translate(Ъ0))
                  .append(Component.literal((int)Math.ceil(var9) + "%").withColor(var11));
               NotificationOverlay.З(var12, var6, var11, NotificationCategory.ARMOR);
            }
         } else {
            this.ЕН.remove(var5);
         }
      }
   }

   private static final class DurabilityWarning {
      private final ItemStack г;
      private final PlayerWarningTracker.WarningThreshold Н = new PlayerWarningTracker.WarningThreshold();

      private boolean Л(ItemStack var1) {
         if (this.г.getItem() != var1.getItem()) {
            return false;
         } else {
            this.г.setDamageValue(var1.getDamageValue());
            return ItemStack.isSameItemSameComponents(this.г, var1);
         }
      }

      private DurabilityWarning(ItemStack var1) {
         this.г = var1.copyWithCount(1);
      }
   }

   private static final class EffectWarning {
      private final int ЩЛ;
      private final PlayerWarningTracker.WarningThreshold З = new PlayerWarningTracker.WarningThreshold();

      private EffectWarning(int var1) {
         this.ЩЛ = var1;
      }
   }

   private static final class WarningThreshold {
      private int РО;

      private boolean Й(double var1, double var3, double var5) {
         int var7 = var1 <= var5 ? 2 : (var1 <= var3 ? 1 : 0);
         boolean sx = var7 > this.РО;
         this.РО = var7;
         return sx;
      }
   }
}
