package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;

public final class ArmorDurabilityModule extends Module {
   private static ArmorDurabilityModule instance;
   private final BooleanSetting onSelfSetting;
   private final BooleanSetting onEnemiesSetting;
   private static final String MODULE_NAME = new String("ArmorDurability");
   private static final String MODULE_DESCRIPTION = new String("Показывает прочность брони");
   private static final String SELF_LABEL = new String("На себе");
   private static final String ENEMIES_LABEL = new String("На врагах");
   private static final double OPAQUE_ALPHA = 255.0;
   private static final double PERCENT_SCALE = 100.0;
   private static final float BASE_FONT_SIZE = 9.0F;
   private static final float ITEM_CENTER_X = 8.0F;
   private static final float TEXT_CENTER_FACTOR = 0.5F;
   private static final float ITEM_HEIGHT = 16.0F;

   public int getDurabilityColor(ItemStack stack) {
      int barColor = stack.getBarColor();
      return ColorUtils.packArgb(barColor >> 16 & 0xFF, barColor >> 8 & 0xFF, barColor & 0xFF, 255.0);
   }

   public int getDurabilityPercent(ItemStack stack) {
      int maxDamage = stack.getMaxDamage();
      return maxDamage <= 0 ? 100 : (int)Math.round((double)(maxDamage - stack.getDamageValue()) * 100.0 / (double)maxDamage);
   }

   public ArmorDurabilityModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.onSelfSetting = new BooleanSetting(SELF_LABEL, true);
      this.onEnemiesSetting = new BooleanSetting(ENEMIES_LABEL, true);
      instance = this;
      this.addSettings(new Setting[]{this.onSelfSetting, this.onEnemiesSetting});
   }

   public static ArmorDurabilityModule getInstance() {
      return instance;
   }

   public void drawDurability(ItemStack stack, float x, float y, float scale, boolean above) {
      String text = this.getDurabilityPercent(stack) + "%";
      int fontSize = Math.max(7, Math.round(9.0F * scale));
      float textWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), text, fontSize);
      float textX = x + 8.0F * scale - textWidth * 0.5F;
      float textY = above ? y - (float)fontSize - 1.0F * scale : y + 16.0F * scale + 1.0F * scale;
      GuiRenderContext.drawText(SdfFonts.medium(), text, textX, textY, fontSize, this.getDurabilityColor(stack));
   }

   public boolean shouldDisplay(ItemStack stack, boolean self) {
      if (this.isEnabled() && stack != null && !stack.isEmpty()) {
         return !stack.is(ItemTags.DURABILITY_ENCHANTABLE) ? false : self ? this.onSelfSetting.getValue() : this.onEnemiesSetting.getValue();
      } else {
         return false;
      }
   }
}
