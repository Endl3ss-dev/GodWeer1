package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.textures.GpuTextureView;
import offline.safety.LocalIdentity;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class WatermarkHud extends HudElement implements HudInteractionHandler {
   private final ModeSetting watermarkStyleSetting;
   private final ModeSetting watermarkPositionSetting;
   private final TimedAnimation timedAnimation;
   private final AnimatedIntegerTransition Н;
   private final AnimatedIntegerTransition Щ;
   private float р弟;
   private float рО;
   private long хн;
   private boolean фП;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private static final String сФБ = new String("WaterMark");
   private static final float сФ西 = 41.0F;
   private static final float сФК = 44.0F;
   private static final float сФ弟 = 120.0F;
   private static final float сФО = 35.0F;
   private static final String сФВ = new String("Вид ватермарки");
   private static final String сФЬ = new String("Полный");
   private static final String сФУ = new String("Компактный");
   private static final String сФб = new String("Расположение ватермарки");
   private static final String сФС = new String("Кастом");
   private static final String сФд = new String("Сверху слева");
   private static final String сФИ = new String("Сверху по центру");
   private static final String сФ9 = new String("Сверху справа");
   private static final String сФк = new String("Снизу слева");
   private static final String сФ3 = new String("Снизу по центру");
   private static final String сФ衣 = new String("Снизу справа");
   private static final float сФХ = 10.0F;
   private static final String сФ1 = new String("Кастом");
   private static final float сФн = 5.0F;
   private static final String сФ_ = new String("Сверху по центру");
   private static final String сФ0 = new String("Снизу по центру");
   private static final float сФу = 0.5F;
   private static final String сФI = new String("Сверху справа");
   private static final String сФы = new String("Снизу справа");
   private static final String сФш = new String("Кастом");
   private static final float сФц = 5.0F;
   private static final String сЮЕ = new String("Снизу слева");
   private static final String сЮЗ = new String("Снизу по центру");
   private static final String сЮН = new String("Снизу справа");
   private static final String сЮЩ = new String("Кастом");
   private static final String сЮа = new String("Логотип");
   private static final String сЮс = new String("Компактный");
   private static final String сЮх = new String("Dimasik");
   private static final float сЮ必 = 14.0F;
   private static final float сЮП = 28.0F;
   private static final String сЮф = new String("P");
   private static final float сЮл = 17.0F;
   private static final float сЮД = 130.0F;
   private static final float сЮШ = 8.0F;
   private static final String сЮР = new String("P");
   private static final float сЮз = 17.0F;
   private static final String сЮр = new String("U");
   private static final float сЮГ = 13.0F;
   private static final String сЮт = new String("|");
   private static final float сЮА = 13.0F;
   private static final float сЮг = 13.0F;
   private static final float сЮЖ = 34.0F;
   private static final float сЮЭ = 16.0F;
   private static final String сЮЙ = new String("P");
   private static final float сЮФ = 17.0F;
   private static final float сЮЮ = 34.0F;
   private static final float сЮъ = 12.0F;
   private static final float сЮЛ = 34.0F;
   private static final float сЮO = 12.0F;
   private static final float сЮТ = 34.0F;
   private static final float сЮЧ = 12.0F;
   private static final String сЮв = new String("P");
   private static final float сЮж = 10.0F;
   private static final float сЮщ = 6.0F;
   private static final float сЮ7 = 8.0F;
   private static final float сЮl = 18.0F;
   private static final String сЮо = new String("P");
   private static final float сЮЪ = 17.0F;
   private static final float сЮй = 14.0F;
   private static final float сЮЯ = 6.0F;
   private static final float сЮЦ = 6.0F;
   private static final float сЮ4 = 2.5F;
   private static final float сЮя = 14.0F;
   private static final float сЮ5 = 17.0F;
   private static final float сЮэ = 11.0F;
   private static final float сЮ2 = 20.0F;
   private static final float сЮ6 = 20.0F;
   private static final float сЮ8 = 9.0F;
   private static final float сЮю = 0.125F;
   private static final float сЮм = 28.0F;
   private static final float сЮь = 9.0F;
   private static final float сЮи = 13.0F;
   private static final float сЮе = 36.0F;
   private static final float сЮМ = 17.0F;
   private static final float сЮч = 3.0F;
   private static final float сЮп = 6.0F;
   private static final float сЮЫ = 6.0F;
   private static final float сЮ诶 = 2.5F;
   private static final float сЮБ = 14.0F;
   private static final String сЮ西 = new String("U");
   private static final float сЮК = 9.0F;
   private static final String сЮ弟 = new String("U");
   private static final float сЮО = 13.0F;
   private static final float сЮВ = 8.0F;
   private static final float сЮЬ = 16.0F;
   private static final String сЮУ = new String("U");
   private static final float сЮб = 13.0F;
   private static final float сЮС = 17.0F;
   private static final float сЮд = 3.0F;
   private static final float сЮИ = 6.0F;
   private static final float сЮ9 = 6.0F;
   private static final float сЮк = 2.5F;
   private static final float сЮ3 = 14.0F;
   private static final String сЮ衣 = new String("|");
   private static final float сЮХ = 9.0F;
   private static final String сЮ1 = new String("|");
   private static final float сЮн = 13.0F;
   private static final float сЮ_ = 8.0F;
   private static final float сЮ0 = 9.0F;
   private static final String сЮу = new String(" ms");
   private static final float сЮI = 9.0F;
   private static final long сЮы = 2000000000L;
   private static final float сЮш = 2.0E9F;
   private static final float сЮц = 0.5F;
   private static final float съЕ = 0.5F;
   private static final double съЗ = Math.PI;
   private static final float съН = 0.35F;
   private static final String съЩ = new String("Dimasik");
   private static final float съа = 8.0F;
   private static final float със = 14.0F;
   private static final float съх = 0.05F;
   private static final float съ必 = 1.0E9F;
   private static final String съП = new String(" fps");
   private static final float съф = 13.0F;
   private static final String съл = new String(" ms");
   private static final float съД = 13.0F;
   private static final float съШ = 9.0F;
   private static final String съР = new String(" fps");

   public WatermarkHud() {
      super(сФБ, 41.0F, 44.0F, 120.0F, 35.0F);
      this.watermarkStyleSetting = new ModeSetting(сФВ, new SettingOption(сФЬ), new SettingOption(сФУ));
      this.watermarkPositionSetting = new ModeSetting(
         сФб,
         new SettingOption(сФС),
         new SettingOption(сФд),
         new SettingOption(сФИ),
         new SettingOption(сФ9),
         new SettingOption(сФк),
         new SettingOption(сФ3),
         new SettingOption(сФ衣)
      );
      this.timedAnimation = new TimedAnimation(0.0F, 10.0F, DoubleEasings.QUAD_OUT);
      this.Н = new AnimatedIntegerTransition();
      this.Щ = new AnimatedIntegerTransition();
      this.hudRenderEventListener = this::method_37_418;
      this.у(new Setting[]{this.watermarkStyleSetting, this.watermarkPositionSetting});
   }

   private void method_37_41f(float var1) {
      float var2 = this.method_41c__float() + 9.0F;
      AnimatedIntegerRenderer.draw(SdfFonts.medium(), this.Н, var1, var2, 13, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT), false);
      GuiDrawing.drawText(
         SdfFonts.medium(), съР, var1 + AnimatedIntegerRenderer.width(SdfFonts.medium(), this.Н, 13), var2, 13, ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT)
      );
   }

   @Override
   public float method_41c__float() {
      return this.必(this.method_49__float() + Math.max(HudObstacleAvoidance.getElementYOffset(this), this.timedAnimation.getValue()));
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (this.getSettingsPopup() == null) {
         return false;
      } else if (var3 == 1
         && ScreenProjection.containsPoint(
            (double)var1, (double)var2, (double)this.method_435__float(), (double)this.method_41c__float(), (double)this.уе(), (double)this.у诶()
         )) {
         this.getSettingsPopup().toggleAt(var1, var2);
         return true;
      } else {
         return this.getSettingsPopup().mouseClicked(var1, var2, var3);
      }
   }

   public void method_37_418(HudRenderEvent var1) {
      if (!DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected(сЮа)) {
         this.хн = 0L;
         this.timedAnimation.reset(0.0F);
         this.п(0.0F);
         this.О(0.0F);
      } else {
         GuiRenderContext.setMatrix(new Matrix4f());
         this.цу();
         boolean var2 = this.watermarkStyleSetting.is(сЮс);
         float var3 = SdfFonts.medium().getRenderer().getWidth(сЮх, 14.0F, 0.0F);
         float var4 = 28.0F + SdfFonts.icons().getRenderer().getWidth(сЮф, 17.0F, 0.0F) + var3;
         float var5 = 2.0F;
         this.п(
            130.0F
               + (var2 ? var3 + 8.0F : 0.0F)
               + SdfFonts.icons().getRenderer().getWidth(сЮР, 17.0F, 0.0F)
               + SdfFonts.icons().getRenderer().getWidth(сЮр, 13.0F, 0.0F)
               + SdfFonts.icons().getRenderer().getWidth(сЮт, 13.0F, 0.0F)
               + this.р弟
               + this.рО
               + SdfFonts.medium().getRenderer().getWidth(LocalIdentity.model().getName(), 13.0F, 0.0F)
         );
         this.О(34.0F);
         this.timedAnimation.update(HudObstacleAvoidance.getBossBarVerticalOffset(this.method_435__float(), this.method_49__float(), this.уе(), this.у诶()));
         float var6 = this.method_435__float();
         float var7 = this.method_41c__float();
         float var8 = var6 + 16.0F + SdfFonts.icons().getRenderer().getWidth(сЮЙ, 17.0F, 0.0F);
         this.зШ();
         GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());

         try {
            if (var2) {
               GuiDrawing.drawThemedPanel(var6, var7 - 1.0F, var4, 34.0F, 12.0F);
               GuiDrawing.drawThemedPanel(var6 + var4 + var5, var7 - 1.0F, this.Шг - var4 - var5, 34.0F, 12.0F);
            } else {
               GuiDrawing.drawThemedPanel(var6, var7 - 1.0F, this.Шг, 34.0F, 12.0F);
            }

            GuiDrawing.drawText(SdfFonts.icons(), сЮв, var6 + 10.0F, var7 + 6.0F, 17, ThemeEditor.Я(ThemeColorRole.MAIN));
            if (var2) {
               var6 += var4 + var5 + 8.0F;
            } else {
               var6 += 18.0F + SdfFonts.icons().getRenderer().getWidth(сЮо, 17.0F, 0.0F);
               GuiDrawing.drawRoundedRect(var6, var7 + 14.0F, 6.0F, 6.0F, 2.5F, ColorUtils.opaqueRgb(108, 108, 108));
               var6 += 14.0F;
            }

            GpuTextureView var9 = RenderTextureUtils.getEntityTextureView(MC.player);
            GuiDrawing.drawFlippedTextureNearest(var6, var7 + 17.0F - 11.0F, 20.0F, 20.0F, new Vector4f(9.0F), new Vector4f(0.125F), new Vector4i(-1), var9);
            GuiDrawing.drawText(SdfFonts.medium(), LocalIdentity.model().getName(), var6 + 28.0F, var7 + 9.0F, 13, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
            var6 += SdfFonts.medium().getRenderer().getWidth(LocalIdentity.model().getName(), 13.0F, 0.0F) + 36.0F;
            GuiDrawing.drawRoundedRect(var6, var7 + 17.0F - 3.0F, 6.0F, 6.0F, 2.5F, ColorUtils.opaqueRgb(108, 108, 108));
            var6 += 14.0F;
            GuiDrawing.drawText(SdfFonts.icons(), сЮ西, var6, var7 + 9.0F, 13, ThemeEditor.Я(ThemeColorRole.MAIN));
            this.method_37_41f(var6 + SdfFonts.icons().getRenderer().getWidth(сЮ弟, 13.0F, 0.0F) + 8.0F);
            var6 += this.р弟 + 16.0F + SdfFonts.icons().getRenderer().getWidth(сЮУ, 13.0F, 0.0F);
            GuiDrawing.drawRoundedRect(var6, var7 + 17.0F - 3.0F, 6.0F, 6.0F, 2.5F, ColorUtils.opaqueRgb(108, 108, 108));
            var6 += 14.0F;
            GuiDrawing.drawText(SdfFonts.icons(), сЮ衣, var6, var7 + 9.0F, 13, ThemeEditor.Я(ThemeColorRole.MAIN));
            float var10 = var6 + SdfFonts.icons().getRenderer().getWidth(сЮ1, 13.0F, 0.0F) + 8.0F;
            AnimatedIntegerRenderer.draw(SdfFonts.medium(), this.Щ, var10, var7 + 9.0F, 13, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT), false);
            GuiDrawing.drawText(
               SdfFonts.medium(),
               сЮу,
               var10 + AnimatedIntegerRenderer.width(SdfFonts.medium(), this.Щ, 13),
               var7 + 9.0F,
               13,
               ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT)
            );
            if (var2) {
               GuiDrawing.flush(SdfFonts.medium(), SdfFonts.icons());
               float var11 = (float)(System.nanoTime() % 2000000000L) / 2.0E9F;
               float var12 = 0.5F - 0.5F * (float)Math.cos(Math.PI * (double)var11);
               int var13 = ThemeEditor.Я(ThemeColorRole.MAIN);
               int var14 = ColorUtils.lerpRgbaVector(var13, -1, 0.35F);
               GuiRenderContext.drawShinyText(SdfFonts.medium(), съЩ, var8, var7 + 8.0F, 14.0F, var13, var14, var12);
            }
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
            this.зЯ();
         }
      }
   }

   @Override
   public void closeInteractions() {
      if (this.getSettingsPopup() != null) {
         this.getSettingsPopup().close();
      }
   }

   @Override
   public float method_49__float() {
      if (this.watermarkPositionSetting.is(сФш)) {
         return super.method_49__float();
      } else {
         float var1 = 5.0F * (float)MC.getWindow().getGuiScale();
         boolean var2 = this.watermarkPositionSetting.is(сЮЕ) || this.watermarkPositionSetting.is(сЮЗ) || this.watermarkPositionSetting.is(сЮН);
         return this.必(var2 ? (float)MC.getWindow().getScreenHeight() - this.у诶() - var1 : var1);
      }
   }

   private void цу() {
      long var1 = System.nanoTime();
      float var3 = this.хн == 0L ? 0.0F : Math.min(0.05F, (float)(var1 - this.хн) / 1.0E9F);
      this.хн = var1;
      int var4 = Math.max(0, MC.getFps());
      int var5 = Math.max(0, ClientDisplayInfo.getLatency(MC.player));
      if (!this.фП) {
         this.Н.reset(var4);
         this.Щ.reset(var5);
         this.фП = true;
      } else {
         this.Н.update(var4, var3);
         this.Щ.update(var5, var3);
      }

      this.р弟 = AnimatedIntegerRenderer.width(SdfFonts.medium(), this.Н, 13) + SdfFonts.medium().getRenderer().getWidth(съП, 13.0F, 0.0F);
      this.рО = AnimatedIntegerRenderer.width(SdfFonts.medium(), this.Щ, 13) + SdfFonts.medium().getRenderer().getWidth(съл, 13.0F, 0.0F);
   }

   @Override
   public void releaseMouse() {
      if (this.getSettingsPopup() != null) {
         this.getSettingsPopup().releaseMouse();
      }
   }

   @Override
   public float уЖ() {
      if (this.watermarkPositionSetting.is(сФ1)) {
         return super.уЖ();
      } else {
         float var1 = 5.0F * (float)MC.getWindow().getGuiScale();
         if (!this.watermarkPositionSetting.is(сФ_) && !this.watermarkPositionSetting.is(сФ0)) {
            return !this.watermarkPositionSetting.is(сФI) && !this.watermarkPositionSetting.is(сФы)
               ? this.衣(var1)
               : this.衣((float)MC.getWindow().getScreenWidth() - this.уе() - var1);
         } else {
            return this.衣(((float)MC.getWindow().getScreenWidth() - this.уе()) * 0.5F);
         }
      }
   }

   @Override
   public boolean мБ() {
      return this.watermarkPositionSetting.is(сЮЩ) && super.мБ();
   }
}
