package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class NotificationCard extends NotificationEntry {
   private static final float а必 = 32.0F;
   private static final float аП = 0.0F;
   private static final float аф = 0.0F;
   private static final float ал = 0.0F;
   private static final String НП诶 = new String("H");
   private static final String НПБ = new String("I");
   private static final float аД = 0.0F;
   private static final float аШ = 0.0F;
   private final String typeCode;
   private final Integer accentColor;
   private final ItemStack item;
   private final BatchedItemAtlas.Handle itemHandle = new BatchedItemAtlas.Handle();
   private static final long НПи = 1500L;
   private static final float НПе = 10.0F;
   private static final float НПМ = 25.0F;
   private static final float НПч = 20.0F;
   private static final float НПп = 30.0F;
   private static final float НПЫ = 32.0F;
   private static final String НП西 = new String("M");
   private static final String НфЗ = new String("H");
   private static final String НфН = new String("I");
   private static final float НПК = 255.0F;
   private static final float НП弟 = 9.0F;
   private static final float НПО = 10.0F;
   private static final float НПВ = 6.0F;
   private static final float НПЬ = 20.0F;
   private static final float НПУ = 20.0F;
   private static final float НПб = 25.0F;
   private static final float НПС = 15.5F;
   private static final float НПд = 15.0F;
   private static final float НПИ = 20.0F;
   private static final float НП9 = 15.5F;
   private static final float НПк = 16.0F;
   private static final float НП3 = 17.0F;
   private static final float НП衣 = 14.5F;
   private static final float НПХ = 0.28F;
   private static final float НП1 = 0.72F;
   private static final float НПн = 5.75F;
   private static final float НП_ = 5.75F;
   private static final float НП0 = 13.5F;
   private static final float НПу = 1.65F;
   private static final float НПI = 0.001F;
   private static final float НПы = 5.75F;
   private static final float НПш = 5.75F;
   private static final float НПц = 13.5F;
   private static final float НфЕ = 1.65F;
   private static final String НфЩ = new String("r");
   private static final String Нфа = new String("s");
   private static final Vector4f ITEM_RADII = new Vector4f(0.0F);
   private static final Vector4i ITEM_TINTS = new Vector4i(-1);

   public Integer getAccentColor() {
      return this.accentColor;
   }

   public ItemStack getItem() {
      return this.item;
   }

   @Override
   public void render(float var1, float var2, float var3) {
      this.initializePosition(var3);
      boolean var4 = this.isExpired();
      this.visibilityAnimation.update(var4 ? 0.0F : 1.0F);
      this.positionAnimation.update(this.dismissed && var4 ? var3 - 2.0F : var3);
      float var5 = var2 + this.positionAnimation.getValue();
      float var6 = this.visibilityAnimation.getValue();
      float var7 = this.getWidth();
      String typeStr = this.typeCode;

      int var8 = switch (typeStr) {
         case "H" -> ColorUtils.opaqueRgb(22, 251, 27);
         case "I" -> ColorUtils.opaqueRgb(251, 22, 22);
         case "M" -> ColorUtils.opaqueRgb(255, 165, 0);
         default -> this.accentColor;
      };
      float var17 = Mth.clamp(1.0F - (float)this.timer.getElapsedMillis() / (float)this.durationMillis, 0.0F, 1.0F);
      GuiRenderContext.setOpacity(255.0F * var6);
      GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());
      GuiDrawing.drawThemedPanel(var1, var5 - 1.0F, var7, this.getHeight(), 9.0F);
      float var18 = var1 + 10.0F;
      if (this.hasItem()) {
         GuiDrawing.drawItemTexture(var18, var5 - 1.0F + 6.0F, 20.0F, 20.0F, ITEM_RADII, ITEM_TINTS, this.item, this.itemHandle);
         var18 += 25.0F;
      }

      String var11 = this.iconGlyph();
      if (!var11.isEmpty()) {
         float var12 = GuiRenderContext.getTextCenteredY(SdfFonts.icons(), var11, var5 + 15.5F, 15.0F);
         GuiDrawing.drawText(SdfFonts.icons(), var11, var18 + 1.0F, var12 + 1.0F, 12, var8);
         var18 += 20.0F;
      }

      float var19 = GuiRenderContext.getCenteredY(SdfFonts.medium(), var5 + 15.5F, 16.0F);
      GuiDrawing.drawText(SdfFonts.medium(), this.message, var18, var19, 14, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
      float var13 = var1 + var7 - 17.0F;
      float var14 = var5 + 14.5F;
      int var15 = ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT), 0.28F);
      int var16 = ColorUtils.lerpRgba(var8, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT), 0.72F);
      GuiDrawing.drawProgressRing(var13 - 5.75F, var14 - 5.75F, 13.5F, 1.65F, 1.0F, var15);
      if (var17 > 0.001F) {
         GuiDrawing.drawProgressRing(var13 - 5.75F, var14 - 5.75F, 13.5F, 1.65F, var17, ThemeEditor.Я(ThemeColorRole.MAIN));
      }

      GuiRenderContext.resetOpacity();
      GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
   }

   private boolean hasItem() {
      return !this.item.isEmpty();
   }

   public NotificationCard(String typeCode, String message, int color) {
      this(typeCode, Component.literal(message), color, ItemStack.EMPTY);
   }

   private boolean hasIcon() {
      return !this.iconGlyph().isEmpty();
   }

   public NotificationCard(String typeCode, Component message, int color, ItemStack item, long durationMillis) {
      super(message, durationMillis);
      this.typeCode = typeCode;
      this.accentColor = color;
      this.item = item != null && !item.isEmpty() ? item.copy() : ItemStack.EMPTY;
   }

   public BatchedItemAtlas.Handle getItemHandle() {
      return this.itemHandle;
   }

   public NotificationCard(String typeCode, Component message, int color, ItemStack item) {
      this(typeCode, message, color, item, 1500L);
   }

   @Override
   public float getWidth() {
      return GuiRenderContext.getTextWidth(SdfFonts.medium(), this.message.getString(), 14)
         + 10.0F
         + (this.hasItem() ? 25.0F : 0.0F)
         + (this.hasIcon() ? 20.0F : 0.0F)
         + 30.0F;
   }

   private String iconGlyph() {
      String var1 = this.typeCode;

      return switch (var1) {
         case "H" -> НфЩ;
         case "I" -> Нфа;
         default -> "";
      };
   }

   @Override
   public float getHeight() {
      return 32.0F;
   }

   public NotificationCard(String typeCode, Component message, int color) {
      this(typeCode, message, color, ItemStack.EMPTY);
   }

   public String getTypeCode() {
      return this.typeCode;
   }
}
