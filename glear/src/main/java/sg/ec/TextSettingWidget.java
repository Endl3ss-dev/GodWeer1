package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;

public class TextSettingWidget extends SettingsWidget<TextSetting> {
   private final SmoothAnimation smoothAnimation = new SmoothAnimation();
   private boolean Щы = false;
   private boolean Щш;
   private float 必ж;
   private long Нэ;
   private static final float сЖМ = 60.0F;
   private static final float сЖч = 0.2F;
   private static final String сЖп = new String("field");
   private static final float сЖЫ = 26.0F;
   private static final double сЖ诶 = 28.0;
   private static final String сЖБ = new String("focus");
   private static final float сЖ西 = 0.35F;
   private static final double сЖК = 255.0;
   private static final double сЖ弟 = 255.0;
   private static final float сЖО = 26.0F;
   private static final float сЖВ = 28.0F;
   private static final float сЖЬ = 10.0F;
   private static final float сЖУ = 26.0F;
   private static final float сЖб = 28.0F;
   private static final float сЖС = 10.0F;
   private static final float сЖд = 10.0F;
   private static final float сЖИ = 20.0F;
   private static final float сЖ9 = 26.0F;
   private static final double сЖк = 28.0;
   private static final float сЖ3 = 0.016666668F;
   private static final float сЖ衣 = 1.0E9F;
   private static final float сЖХ = 0.05F;
   private static final float сЖ1 = 38.0F;
   private static final float сЖн = 26.0F;
   private static final float сЖ_ = 20.0F;
   private static final float сЖ0 = 28.0F;
   private static final float сЖу = 32.0F;
   private static final float сЖI = 18.0F;
   private static final float сЖы = 14.0F;
   private static final float сЖш = 0.25F;
   private static final float сЖц = 32.0F;
   private static final float сЭЕ = 34.0F;
   private static final float сЭЗ = 34.0F;
   private static final float сЭН = 34.0F;
   private static final float сЭЩ = 60.0F;
   private static final float сЭа = 26.0F;
   private static final double сЭс = 28.0;

   public TextSettingWidget(TextSetting var1) {
      super(var1, 60.0F);
   }

   @Override
   public void tickAnimations() {
      this.smoothAnimation.tick(this.Щы);
   }

   @Override
   public void resetInteraction() {
      this.Щы = false;
      this.Щш = false;
   }

   @Override
   public void render(float mouseX, float mouseY, float delta) {
      this.smoothAnimation.configure(0.0F, 1.0F, 0.2F, FloatEasings.SINE_OUT, delta);
      float var4 = this.animateHover(
         сЖп, ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)(this.y + 26.0F), (double)this.width, 28.0)
      );
      float var5 = this.animateHover(сЖБ, this.Щы);
      int var6 = ColorUtils.lerpRgbaVector(
         WindowThemePalette.getColor(ThemeColorRole.OUTLINE), WindowThemePalette.getColor(ThemeColorRole.MAIN), Math.max(var5, var4 * 0.35F)
      );
      int var7 = ColorUtils.lerpRgbaVector(
         ColorUtils.packArgb(133, 136, 142, 255.0), ColorUtils.packArgb(236, 236, 237, 255.0), this.smoothAnimation.getEasedValue()
      );
      String var8 = Localization.translate(this.setting.getName());

      while (var8.length() > 1 && GuiRenderContext.getTextWidth(SdfFonts.medium(), var8, 13) > this.width) {
         var8 = var8.substring(0, var8.length() - 1);
      }

      GuiRenderContext.drawText(SdfFonts.medium(), var8, this.x, this.y + 1.0F, 13, WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT));
      GuiRenderContext.drawRoundedRect(this.x, this.y + 26.0F, this.width, 28.0F, 10.0F, WindowThemePalette.getInactiveStateColor());
      GuiRenderContext.drawOutline(this.x, this.y + 26.0F, this.width, 28.0F, 1.0F, 10.0F, var6);
      float var9 = this.x + 10.0F;
      float var10 = GuiRenderContext.getTextWidth(SdfFonts.medium(), this.setting.getValue(), 12);
      boolean var11 = var10 > this.width - 20.0F;
      boolean var12 = ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)(this.y + 26.0F), (double)this.width, 28.0);
      long var13 = System.nanoTime();
      float var15 = this.Нэ == 0L ? 0.016666668F : Math.clamp((float)(var13 - this.Нэ) / 1.0E9F, 0.0F, 0.05F);
      this.Нэ = var13;
      if (var11 && (var12 || this.Щы)) {
         this.必ж += var15 * 38.0F;
      } else {
         this.必ж = 0.0F;
      }

      GuiRenderContext.pushScissor(var9, this.y + 26.0F, this.width - 20.0F, 28.0F);
      if (this.Щы && this.Щш) {
         GuiRenderContext.drawRoundedRect(
            var9 - 1.0F,
            this.y + 32.0F,
            Math.min(var10 + 2.0F, this.width - 18.0F),
            14.0F,
            2.0F,
            ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.MAIN), 0.25F)
         );
      }

      if (var11 && (var12 || this.Щы)) {
         float var16 = var10 + 32.0F;
         float var17 = var9 - this.必ж % var16;
         GuiRenderContext.drawText(SdfFonts.medium(), this.setting.getValue(), var17, this.y + 34.0F, 12, var7);
         GuiRenderContext.drawText(SdfFonts.medium(), this.setting.getValue(), var17 + var16, this.y + 34.0F, 12, var7);
      } else {
         GuiRenderContext.drawText(SdfFonts.medium(), this.setting.getValue(), var9, this.y + 34.0F, 12, var7);
      }

      GuiRenderContext.popScissor();
      this.height = 60.0F;
   }

   @Override
   public void charTyped(String text, int codePoint, int modifiers) {
      if (this.Щы && this.setting.getVisibility().getAsBoolean() && (modifiers & 10) == 0) {
         this.эю(text);
      }
   }

   @Override
   public void keyPressed(int keyCode) {
      if (this.Щы && this.setting.getVisibility().getAsBoolean()) {
         if ((KeyboardModifiers.getMask() & 2) != 0) {
            switch (keyCode) {
               case 65:
                  this.Щш = true;
                  break;
               case 67:
                  Minecraft.getInstance().keyboardHandler.setClipboard(this.setting.getValue());
                  break;
               case 86:
                  this.эю(Minecraft.getInstance().keyboardHandler.getClipboard());
            }
         } else if (keyCode != 257 && keyCode != 335 && keyCode != 256) {
            if (!this.Щш || keyCode != 259 && keyCode != 261) {
               if (keyCode == 259 && !this.setting.getValue().isEmpty()) {
                  String var2 = this.setting.getValue();
                  this.setting.setValue(var2.substring(0, var2.offsetByCodePoints(var2.length(), -1)));
               }
            } else {
               this.setting.setValue("");
               this.Щш = false;
            }
         } else {
            this.Щы = false;
            this.Щш = false;
         }
      }
   }

   private void эю(String var1) {
      StringBuilder var2 = new StringBuilder();
      var1.codePoints().filter(var0 -> !Character.isISOControl(var0)).forEach(var2::appendCodePoint);
      if (!var2.isEmpty()) {
         this.setting.setValue((this.Щш ? "" : this.setting.getValue()) + var2);
         this.Щш = false;
         this.必ж = 0.0F;
      }
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      this.Щш = false;
      if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)(this.y + 26.0F), (double)this.width, 28.0) && button == 0) {
         this.Щы = !this.Щы;
      } else {
         this.Щы = false;
      }
   }
}
