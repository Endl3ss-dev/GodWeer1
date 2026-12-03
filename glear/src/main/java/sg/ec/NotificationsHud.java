package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;

public final class NotificationsHud extends HudElement implements HudInteractionHandler {
   private final MultiToggleSetting categories = NotificationCategory.createSetting();
   private final ArrayList<NotificationCategory> previewCategories = new ArrayList<>();
   private NotificationEntry preview;
   private NotificationEntry previousPreview;
   private NotificationCategory previewCategory;
   private long nextPreviewNanos;
   private static final String З西й = new String("Notifications");
   private static final float З西Я = -1.0F;
   private static final float З西Ц = 0.5F;
   private static final float З西4 = 0.5F;
   private static final float З西я = 42.0F;
   private static final long З西5 = 2000000000L;
   private static final String З西э = new String("Выберите уведомления через ПКМ");
   private static final String З西2 = new String("Скоро сломается: ");
   private static final String З西6 = new String(" — осталось ");
   private static final String З西8 = new String("Скоро закончится эффект: ");
   private static final String З西ю = new String(" — осталось 2 сек.");
   private static final String З西м = new String("Player");
   private static final String З西ь = new String(" съел ");
   private static final String З西и = new String("TNT рядом — взорвётся через 2 сек.");
   private static final String З西е = new String("H");
   private static final String З西М = new String("Модуль Beautiful включён");
   private static final String З西ч = new String("H");
   private static final String З西п = new String("Инвентарь отсортирован");
   private static final long З西Ы = 2000L;

   public void updatePreview() {
      if (MC.gui.screen() instanceof ChatScreen && MC.player != null) {
         long nowNanos = System.nanoTime();
         if (this.preview == null
            || nowNanos >= this.nextPreviewNanos
            || this.previewCategory != null && !this.previewCategory.isEnabled(this.categories)
            || this.previewCategory == null && !this.categories.getValue().stream().noneMatch(var0 -> var0.isSelected())) {
            this.previewCategories.clear();

            for (NotificationCategory sx : NotificationCategory.values()) {
               if (sx.isEnabled(this.categories)) {
                  this.previewCategories.add(sx);
               }
            }

            if (this.previewCategories.size() > 1) {
               this.previewCategories.remove(this.previewCategory);
            }

            NotificationCategory sxx = this.previewCategories.isEmpty()
               ? null
               : this.previewCategories.get(ThreadLocalRandom.current().nextInt(this.previewCategories.size()));
            this.previousPreview = this.preview;
            if (this.previousPreview != null) {
               this.previousPreview.dismiss();
            }

            this.preview = this.createPreview(sxx);
            this.previewCategory = sxx;
            this.nextPreviewNanos = nowNanos + 2000000000L;
         }
      } else {
         this.clearPreview();
      }
   }

   @Override
   public void closeInteractions() {
      this.getSettingsPopup().close();
      this.clearPreview();
   }

   @Override
   public float method_49__float() {
      float var1 = this.ША < 0.0F ? (float)MC.getWindow().getScreenHeight() * 0.5F + 42.0F : this.ША;
      return Math.clamp(var1, 0.0F, Math.max(0.0F, (float)MC.getWindow().getScreenHeight() - this.у诶()));
   }

   public MultiToggleSetting getCategories() {
      return this.categories;
   }

   @Override
   public void method_39_35(float var1) {
   }

   @Override
   public float IЮ() {
      return this.ША;
   }

   public void clearPreview() {
      this.preview = null;
      this.previousPreview = null;
      this.previewCategory = null;
      this.nextPreviewNanos = 0L;
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (MC.gui.screen() instanceof ChatScreen && this.мБ()) {
         if (this.getSettingsPopup().mouseClicked(var1, var2, var3)) {
            return true;
         } else if (var3 == 1
            && ScreenProjection.containsPoint(
               (double)var1, (double)var2, (double)this.method_435__float(), (double)this.method_41c__float(), (double)this.уе(), (double)this.у诶()
            )) {
            this.getSettingsPopup().toggleBeside(this.method_435__float(), this.method_41c__float(), this.уе());
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public void releaseMouse() {
      this.getSettingsPopup().releaseMouse();
   }

   public NotificationsHud() {
      super(З西й, 0.0F, -1.0F, 0.0F, 0.0F);
      this.у(new Setting[]{this.categories});
   }

   public NotificationEntry getPreviousPreview() {
      return this.previousPreview;
   }

   @Override
   public float method_41c__float() {
      return this.必(this.method_49__float() + HudObstacleAvoidance.getElementYOffset(this));
   }

   private NotificationEntry createPreview(NotificationCategory category) {
      ItemStack item = ItemStack.EMPTY;
      String typeCode = "";
      int color = ColorUtils.animatedAccent(0);
      String text;
      if (category == null) {
         text = Localization.translate(З西э);
      } else {
         switch (category) {
            case ARMOR:
               item = new ItemStack(ThreadLocalRandom.current().nextBoolean() ? Items.DIAMOND_HELMET : Items.DIAMOND_CHESTPLATE);
               int remainingPercent = ThreadLocalRandom.current().nextBoolean() ? 5 : 10;
               item.setDamageValue(item.getMaxDamage() - Math.max(1, item.getMaxDamage() * remainingPercent / 100));
               text = Localization.translate(З西2) + item.getHoverName().getString() + Localization.translate(З西6) + remainingPercent + "%";
               color = ColorUtils.opaqueRgb(255, 180, 65);
               break;
            case EFFECTS:
               item = new ItemStack(Items.POTION);
               item.set(DataComponents.POTION_CONTENTS, PotionContents.EMPTY.withEffectAdded(new MobEffectInstance(MobEffects.SPEED, 40)));
               text = Localization.translate(З西8) + PotionContents.getPotionDescription(MobEffects.SPEED, 0).getString() + Localization.translate(З西ю);
               break;
            case SELF_USE:
            case PLAYER_USE:
               item = new ItemStack(ThreadLocalRandom.current().nextBoolean() ? Items.GOLDEN_APPLE : Items.ENCHANTED_GOLDEN_APPLE);
               String playerName = category == NotificationCategory.SELF_USE ? MC.player.getName().getString() : З西м;
               text = playerName + Localization.translate(З西ь) + item.getHoverName().getString();
               break;
            case TNT:
               item = new ItemStack(Items.TNT);
               text = Localization.translate(З西и);
               color = ColorUtils.opaqueRgb(255, 70, 70);
               break;
            case MODULES:
               typeCode = З西е;
               text = Localization.translate(З西М);
               break;
            default:
               typeCode = З西ч;
               text = Localization.translate(З西п);
         }
      }

      return new NotificationCard(typeCode, Component.literal(text), color, item, 2000L);
   }

   public NotificationEntry getPreview() {
      return this.preview;
   }

   @Override
   public float уЖ() {
      return Math.max(0.0F, ((float)MC.getWindow().getScreenWidth() - this.уе()) * 0.5F);
   }
}
