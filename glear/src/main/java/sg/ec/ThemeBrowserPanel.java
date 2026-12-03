package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class ThemeBrowserPanel {
   private final ThemeEditor themeEditor;
   private final GuiViewportContext guiViewportContext;
   private final TimedAnimation timedAnimation = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
   private final Map<String, TimedAnimation> field_35 = new HashMap<>();
   private final List<ThemeBrowserPanel.ThemeCard> ч = new ArrayList<>();
   private ThemePalette themePalette;
   private float Нп;
   private float НЫ;
   private static final float Н诶 = 126.0F;
   private final ThemePaletteRenderer paletteRenderer = new ThemePaletteRenderer();
   private static final float ЗК4 = 12.0F;
   private static final float ЗКя = 16.0F;
   private static final float ЗК5 = 58.0F;
   private static final float ЗКэ = 32.0F;
   private static final float ЗК2 = 16.0F;
   private static final String ЗК6 = new String("Все темы");
   private static final String ЗК8 = new String("All available themes");
   private static final float ЗКю = 5.0F;
   private static final String ЗКм = new String("Создать тему");
   private static final String ЗКь = new String("+ Create theme");
   private static final float ЗКи = 116.0F;
   private static final float ЗКе = 116.0F;
   private static final String ЗКМ = new String("create");
   private static final float ЗКч = 43.0F;
   private static final float ЗКп = -0.1F;
   private static final float ЗКЫ = 14.0F;
   private static final float ЗК诶 = 0.1F;
   private static final float ЗКБ = 14.0F;
   private static final float ЗК西 = 14.0F;
   private static final float ЗКК = 118.0F;
   private static final float ЗК弟 = 118.0F;
   private static final float ЗКО = 134.0F;
   private static final String ЗКВ = new String("Мои темы");
   private static final String ЗКЬ = new String("Custom themes");
   private static final String ЗКУ = new String("Палитры");
   private static final String ЗКб = new String("Palettes");
   private static final float ЗКС = 46.0F;
   private static final float ЗКд = 40.0F;
   private static final String ЗКИ = new String("Создай свою тему на основе текущей палитры");
   private static final String ЗК9 = new String("Create your own theme from the current palette");
   private static final float ЗКк = 14.0F;
   private static final float ЗК3 = 17.0F;
   private static final float ЗК衣 = 62.0F;
   private static final float ЗКХ = 24.0F;
   private static final float ЗК1 = 470.0F;
   private static final float ЗКн = 10.0F;
   private static final float ЗК_ = 136.0F;
   private static final float ЗК0 = 126.0F;
   private static final float ЗКу = 43.0F;
   private static final float ЗКI = 126.0F;
   private static final float ЗКы = 126.0F;
   private static final float ЗКш = 136.0F;
   private static final float ЗКц = 8.0F;
   private static final String З弟Е = new String("featured:");
   private static final String З弟З = new String("card:");
   private static final float З弟Н = 40.0F;
   private static final float З弟Щ = 0.96F;
   private static final float З弟а = 0.04F;
   private static final float З弟с = 0.1F;
   private static final float З弟х = 40.0F;
   private static final float З弟必 = 0.18F;
   private static final float З弟П = 0.6F;
   private static final float З弟ф = 0.8F;
   private static final float З弟л = 0.2F;
   private static final float З弟Д = 14.0F;
   private static final float З弟Ш = 15.0F;
   private static final float З弟Р = 0.53F;
   private static final float З弟з = 0.48F;
   private static final float З弟р = 14.0F;
   private static final float З弟Г = 43.0F;
   private static final String З弟т = new String("Твоя палитра");
   private static final String З弟А = new String("Your palette");
   private static final String З弟г = new String("Текущая тема");
   private static final String З弟Ж = new String("Current theme");
   private static final float З弟Э = 14.0F;
   private static final float З弟Й = 65.0F;
   private static final float З弟Ф = 40.0F;
   private static final float З弟Ю = 12.0F;
   private static final float З弟ъ = 12.0F;
   private static final String З弟Л = new String("Выбрана");
   private static final String З弟O = new String("Selected");
   private static final String З弟Т = new String("Нажми для выбора");
   private static final String З弟Ч = new String("Click to apply");
   private static final float З弟в = 12.0F;
   private static final float З弟ж = 32.0F;
   private static final float З弟щ = 12.0F;
   private static final float З弟7 = 53.0F;
   private static final float З弟l = 24.0F;
   private static final String З弟о = new String("Изменить");
   private static final String З弟Ъ = new String("Customize");
   private static final float З弟й = 12.0F;
   private static final float З弟Я = 21.0F;
   private static final String З弟Ц = new String("#%06X");
   private static final int З弟4 = 16777215;
   private static final float З弟я = 12.0F;
   private static final float З弟5 = 4.0F;
   private static final float З弟э = 4.0F;
   private static final int З弟2 = -16777216;
   private static final float З弟6 = 7.0F;
   private static final int З弟8 = -16777216;
   private static final float З弟ю = 0.9F;
   private static final float З弟м = 17.0F;
   private static final float З弟ь = 200.0F;
   private static final float З弟и = 68.0F;
   private static final float З弟е = 5.0F;
   private static final String З弟М = new String("Назад");
   private static final String З弟ч = new String("Back");
   private static final float З弟п = 58.0F;
   private static final String З弟Ы = new String("back");
   private static final String З弟诶 = new String("Удалить");
   private static final String З弟Б = new String("Delete");
   private static final float З弟西 = 76.0F;
   private static final float З弟К = 76.0F;
   private static final String З弟弟 = new String("delete");
   private static final float З弟О = 215.0F;
   private static final float З弟В = 0.38F;
   private static final float З弟Ь = 48.0F;
   private static final float З弟У = 146.0F;
   private static final String З弟б = new String("Живое превью");
   private static final String З弟С = new String("Live preview");
   private static final float З弟д = 163.0F;
   private static final String З弟И = new String("Цвета сохраняются сразу");
   private static final String З弟9 = new String("Colors save automatically");
   private static final float З弟к = 185.0F;
   private static final float З弟3 = 16.0F;
   private static final float З弟衣 = 16.0F;
   private static final float З弟Х = 9.0F;
   private static final float З弟1 = 10.0F;
   private static final double З弟н = 58.0;
   private static final double З弟_ = 28.0;
   private static final float З弟0 = 76.0F;
   private static final double З弟у = 76.0;
   private static final double З弟I = 28.0;
   private static final float З弟ы = 48.0F;
   private static final float З弟ш = 48.0F;
   private static final float З弟ц = 48.0F;
   private static final float ЗОЕ = 116.0F;
   private static final double ЗОЗ = 116.0;
   private static final double ЗОН = 28.0;
   private static final float ЗОЩ = 43.0F;
   private static final float ЗОа = 43.0F;
   private static final float ЗОс = 28.0F;
   private static final float ЗОх = 40.0F;
   private static final float ЗО必 = 40.0F;
   private static final float ЗОП = 42.0F;
   private static final double ЗОф = 28.0;
   private static final float ЗОл = 28.0F;
   private static final float ЗОД = 7.0F;
   private static final float ЗОШ = 0.13F;
   private static final float ЗОР = 0.14F;
   private static final float ЗОз = 0.5F;
   private static final float ЗОр = 8.0F;
   private static final float ЗОГ = 24.0F;
   private static final float ЗОт = 3.0F;
   private static final float ЗОА = 3.0F;
   private static final float ЗОг = 1.5F;
   private static final float ЗОЖ = 14.0F;

   private float ф(String var1, boolean var2) {
      TimedAnimation var3 = this.field_35.computeIfAbsent(var1, var0 -> new TimedAnimation(0.0F, 14.0F, DoubleEasings.CUBIC_OUT));
      var3.update(var2 ? 1.0F : 0.0F);
      return Math.clamp(var3.getValue(), 0.0F, 1.0F);
   }

   void и(float var1, float var2) {
      this.ч.clear();
      this.Нп = Math.clamp(this.Нп, -this.НЫ, 0.0F);
      this.timedAnimation.update(this.Нп);
      if (this.themePalette != null) {
         this.衣(var1, var2);
      } else {
         this.ф(Localization.choose(ЗК6, ЗК8), this.Чб(), this.Чг() + 5.0F, 15, this.ф(ThemeColorRole.TEXT));
         this.л(Localization.choose(ЗКм, ЗКь), this.Чб() + this.ЧЛ() - 116.0F, this.Чг(), 116.0F, var1, var2, ЗКМ);
         float var3 = this.Чг() + 43.0F;
         GuiRenderContext.pushScissor(this.Чб(), var3, this.ЧЛ(), this.Че() - var3);
         GuiRenderContext.pushVerticalFade(
            this.timedAnimation.getValue() < -0.1F ? var3 : var3 - 14.0F,
            this.НЫ > 0.0F && -this.timedAnimation.getValue() < this.НЫ - 0.1F ? this.Че() : this.Че() + 14.0F,
            14.0F
         );
         float var4 = var3 + this.timedAnimation.getValue();
         ArrayList var5 = new ArrayList();
         ArrayList var6 = new ArrayList();
         ThemePalette var7 = this.themeEditor.method_425__ThemeRegistry_n6eyj0().getCurrent();
         ThemeBrowserPanel.ThemeEntry var8 = var7 == null ? null : new ThemeBrowserPanel.ThemeEntry(var7.getName(), var7.getColors(), var7, null);

         for (ThemePalette var10 : this.themeEditor.method_425__ThemeRegistry_n6eyj0()) {
            ThemeBrowserPanel.ThemeEntry var11 = new ThemeBrowserPanel.ThemeEntry(var10.getName(), var10.getColors(), var10, null);
            if (var10 == var7) {
               var8 = var11;
            }

            if (var10.isEditable()) {
               var6.add(var11);
            } else {
               var5.add(var11);
            }
         }

         for (ThemePresets.Preset var14 : ThemePresets.getAll()) {
            ThemeBrowserPanel.ThemeEntry var15 = new ThemeBrowserPanel.ThemeEntry(var14.getName(), var14.getColors(), null, var14);
            var5.add(var15);
            if (var7 != null && var7.getName().equals(var14.getName())) {
               var8 = var15;
            }
         }

         if (var8 != null) {
            this.л(var8, this.Чб(), var4, this.ЧЛ(), 118.0F, true, var1, var2);
            this.ч.add(new ThemeBrowserPanel.ThemeCard(var8, this.Чб(), var4, this.ЧЛ(), 118.0F));
            var4 += 134.0F;
         }

         if (!var6.isEmpty()) {
            var4 = this.л(Localization.choose(ЗКВ, ЗКЬ), var6, var4, var1, var2);
         }

         var4 = this.л(Localization.choose(ЗКУ, ЗКб), var5, var4, var1, var2);
         if (var6.isEmpty()) {
            GuiRenderContext.drawRoundedRect(
               this.Чб(), var4, this.ЧЛ(), 46.0F, WindowThemePalette.negativeRadius(40.0F), WindowThemePalette.getTranslucentBackground()
            );
            this.ф(Localization.choose(ЗКИ, ЗК9), this.Чб() + 14.0F, var4 + 17.0F, 11, this.ф(ThemeColorRole.SUR_TEXT));
            var4 += 62.0F;
         }

         this.НЫ = Math.max(0.0F, var4 - this.timedAnimation.getValue() - this.Че());
         GuiRenderContext.popVerticalFade();
         GuiRenderContext.popScissor();
         this.К(var3, this.Че() - var3);
      }
   }

   boolean ч(float var1, float var2, double var3) {
      if (!ScreenProjection.containsPoint(
         (double)var1, (double)var2, (double)this.Чб(), (double)(this.Чг() + 40.0F), (double)this.ЧЛ(), (double)(this.Че() - this.Чг() - 40.0F)
      )) {
         return false;
      } else {
         ColorSettingWidget.ДО();
         this.Нп = Math.clamp(this.Нп + (float)var3 * 42.0F, -this.НЫ, 0.0F);
         return true;
      }
   }

   private void л(String var1, float var2, float var3, float var4, float var5, float var6, String var7) {
      float var8 = this.ф(var7, ScreenProjection.containsPoint((double)var5, (double)var6, (double)var2, (double)var3, (double)var4, 28.0));
      int var9 = this.ф(ThemeColorRole.MAIN);
      GuiRenderContext.drawRoundedRect(var2, var3, var4, 28.0F, 7.0F, ColorUtils.withOpacity(var9, 0.13F + 0.14F * var8));
      this.ф(var1, var2 + (var4 - GuiRenderContext.getTextWidth(SdfFonts.medium(), var1, 11)) * 0.5F, var3 + 8.0F, 11, var9);
   }

   private void л(ThemeBrowserPanel.ThemeEntry var1, float var2, float var3, float var4, float var5, boolean var6, float var7, float var8) {
      ThemePalette var9 = this.themeEditor.method_425__ThemeRegistry_n6eyj0().getCurrent();
      boolean var10 = var9 != null && var9.getName().equals(var1.name());
      boolean var11 = var1.theme() != null && var1.theme().isEditable();
      String var12 = (var6 ? З弟Е : З弟З) + var1.name();
      float var13 = this.ф(var12, ScreenProjection.containsPoint((double)var7, (double)var8, (double)var2, (double)var3, (double)var4, (double)var5));
      float var14 = this.ф("selected:" + var12, var10);
      int var15 = this.л(var1.colors(), ThemeColorRole.MAIN);
      int var16 = this.л(var1.colors(), ThemeColorRole.MAIN_TWO);
      GuiRenderContext.drawRoundedRect(var2, var3, var4, var5, WindowThemePalette.negativeRadius(40.0F), WindowThemePalette.getTranslucentBackground());
      this.paletteRenderer.draw(var2, var3, var4, var5, var15, var16, 0.96F + var13 * 0.04F, (float)(var1.name().hashCode() & 0xFF) * 0.1F, var6);
      GuiRenderContext.drawOutline(
         var2,
         var3,
         var4,
         var5,
         1.0F,
         WindowThemePalette.negativeRadius(40.0F),
         ColorUtils.lerpRgbaVector(WindowThemePalette.getOutlineColor(), ColorUtils.withOpacity(var15, 0.18F), Math.max(var13 * 0.6F, var14))
      );
      float var17 = GuiRenderContext.getOpacity();
      GuiRenderContext.setOpacity(var17 * (var10 ? 1.0F : 0.8F + 0.2F * var13));
      if (var6) {
         this.л(var1.colors(), var2 + 14.0F, var3 + 15.0F, var4 * 0.53F);
         this.ф(this.ф(var1.name(), var4 * 0.48F, 16), var2 + 14.0F, var3 + 43.0F, 16, this.ф(ThemeColorRole.TEXT));
         this.ф(var11 ? Localization.choose(З弟т, З弟А) : Localization.choose(З弟г, З弟Ж), var2 + 14.0F, var3 + 65.0F, 11, this.ф(ThemeColorRole.SUR_TEXT));
      } else {
         this.ф(this.ф(var1.name(), var4 - 40.0F, 13), var2 + 12.0F, var3 + 12.0F, 13, this.ф(ThemeColorRole.TEXT));
         this.ф(var10 ? Localization.choose(З弟Л, З弟O) : Localization.choose(З弟Т, З弟Ч), var2 + 12.0F, var3 + 32.0F, 11, this.ф(ThemeColorRole.SUR_TEXT));
         this.л(var1.colors(), var2 + 12.0F, var3 + 53.0F, var4 - 24.0F);
      }

      if (var11) {
         String var18 = Localization.choose(З弟о, З弟Ъ);
         float var19 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var18, 10);
         this.ф(var18, var2 + var4 - var19 - 12.0F, var3 + var5 - 21.0F, 10, -1);
      }

      GuiRenderContext.setOpacity(var17);
   }

   private float Че() {
      return this.guiViewportContext.getGuiY() + this.guiViewportContext.getGuiHeight() - 16.0F;
   }

   private float Чг() {
      return this.guiViewportContext.getGuiY() + 58.0F;
   }

   private int ф(ThemeColorRole var1) {
      return WindowThemePalette.getColor(var1);
   }

   private void К(float var1, float var2) {
      if (!(this.НЫ <= 0.0F)) {
         float var3 = Math.max(24.0F, var2 * var2 / (var2 + this.НЫ));
         float var4 = (var2 - var3) * Math.clamp(-this.timedAnimation.getValue() / this.НЫ, 0.0F, 1.0F);
         GuiRenderContext.drawRoundedRect(this.Чб() + this.ЧЛ() - 3.0F, var1 + var4, 3.0F, var3, 1.5F, this.ф(ThemeColorRole.MAIN));
      }
   }

   private float ЧЛ() {
      return this.guiViewportContext.getGuiWidth() - this.guiViewportContext.getSidebarWidth() - 32.0F;
   }

   void н(float var1, float var2, int var3) {
      if (this.themePalette != null) {
         for (ColorSettingWidget var5 : this.themeEditor.кМ()) {
            var5.mouseReleased(var1, var2, var3);
         }

         this.themeEditor.method_425__ThemeRegistry_n6eyj0().commitEdits();
      }
   }

   private void 衣(float var1, float var2) {
      this.ф(this.ф(this.themePalette.getName(), this.ЧЛ() - 200.0F, 15), this.Чб() + 68.0F, this.Чг() + 5.0F, 15, this.ф(ThemeColorRole.TEXT));
      this.л(Localization.choose(З弟М, З弟ч), this.Чб(), this.Чг(), 58.0F, var1, var2, З弟Ы);
      this.л(Localization.choose(З弟诶, З弟Б), this.Чб() + this.ЧЛ() - 76.0F, this.Чг(), 76.0F, var1, var2, З弟弟);
      float var3 = Math.min(215.0F, this.ЧЛ() * 0.38F);
      float var4 = this.Чг() + 48.0F;
      this.л(this.themeEditor.method_425__ThemeRegistry_n6eyj0().getColors(), this.Чб(), var4, var3, 146.0F);
      this.ф(Localization.choose(З弟б, З弟С), this.Чб(), var4 + 163.0F, 13, this.ф(ThemeColorRole.TEXT));
      this.ф(Localization.choose(З弟И, З弟9), this.Чб(), var4 + 185.0F, 10, this.ф(ThemeColorRole.SUR_TEXT));
      float var5 = this.Чб() + var3 + 16.0F;
      float var6 = this.ЧЛ() - var3 - 16.0F;
      float var7 = var4 + this.timedAnimation.getValue();
      GuiRenderContext.pushScissor(var5, var4, var6, this.Че() - var4);

      for (ColorSettingWidget var9 : this.themeEditor.кМ()) {
         var9.setX(var5);
         var9.setY(var7);
         var9.setWidth(var6 - 9.0F);
         if (var7 + var9.getHeight() >= var4 && var7 <= this.Че()) {
            var9.render(var1, var2, 0.0F);
         }

         var7 += var9.getHeight() + 10.0F;
      }

      this.НЫ = Math.max(0.0F, var7 - this.timedAnimation.getValue() - this.Че());
      GuiRenderContext.popScissor();

      for (ColorSettingWidget var11 : this.themeEditor.кМ()) {
         if (var11.getY() + var11.getHeight() >= var4 && var11.getY() <= this.Че()) {
            var11.renderOverlay(var1, var2, 0.0F);
         }
      }

      this.К(var4, this.Че() - var4);
   }

   private String ф(String var1, float var2, int var3) {
      if (var2 <= 0.0F) {
         return "";
      } else if (GuiRenderContext.getTextWidth(SdfFonts.medium(), var1, var3) <= var2) {
         return var1;
      } else {
         while (!var1.isEmpty() && GuiRenderContext.getTextWidth(SdfFonts.medium(), var1 + "…", var3) > var2) {
            var1 = var1.substring(0, var1.offsetByCodePoints(var1.length(), -1));
         }

         return var1 + "…";
      }
   }

   private void л(int[] var1, float var2, float var3, float var4) {
      ThemeColorRole[] var5 = new ThemeColorRole[]{ThemeColorRole.MAIN, ThemeColorRole.MAIN_TWO, ThemeColorRole.WINDOW_TEXT};
      float var6 = var2;

      for (ThemeColorRole var10 : var5) {
         int var11 = this.л(var1, var10);
         String var12 = String.format(З弟Ц, var11 & 16777215);
         float var13 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var12, 9);
         if (var6 + var13 + 12.0F > var2 + var4) {
            break;
         }

         GuiRenderContext.drawRoundedRect(var6, var3 + 2.0F, 4.0F, 4.0F, 2.0F, var11 | 0xFF000000);
         this.ф(var12, var6 + 7.0F, var3, 10, ColorUtils.withOpacity(var11 | 0xFF000000, 0.9F));
         var6 += var13 + 17.0F;
      }
   }

   private float л(String var1, List<ThemeBrowserPanel.ThemeEntry> var2, float var3, float var4, float var5) {
      this.ф(var1, this.Чб(), var3, 14, this.ф(ThemeColorRole.TEXT));
      var3 += 24.0F;
      int var6 = this.ЧЛ() >= 470.0F ? 3 : 2;
      float var7 = (this.ЧЛ() - (float)((var6 - 1) * 10)) / (float)var6;

      for (int var8 = 0; var8 < var2.size(); var8++) {
         float var9 = this.Чб() + (float)(var8 % var6) * (var7 + 10.0F);
         float var10 = var3 + (float)(var8 / var6) * 136.0F;
         if (!(var10 + 126.0F < this.Чг() + 43.0F) && !(var10 > this.Че())) {
            ThemeBrowserPanel.ThemeEntry var11 = var2.get(var8);
            this.л(var11, var9, var10, var7, 126.0F, false, var4, var5);
            this.ч.add(new ThemeBrowserPanel.ThemeCard(var11, var9, var10, var7, 126.0F));
         }
      }

      return var3 + (float)((var2.size() + var6 - 1) / var6) * 136.0F + 8.0F;
   }

   void л(ThemePalette themePalette) {
      if (themePalette != null && themePalette.isEditable()) {
         ColorSettingWidget.ДО();
         this.themePalette = themePalette;
         this.Нп = 0.0F;
         this.timedAnimation.reset(0.0F);
      }
   }

   boolean 衣(float var1, float var2, int var3) {
      if (this.themeEditor.У7()) {
         return this.themeEditor.method_43c__C_6WVxGzMk1YfyQXIe_m0svvs().У(var1, var2, var3);
      } else if (this.themePalette != null) {
         for (ColorSettingWidget var10 : this.themeEditor.кМ()) {
            if (var10.handleOverlayClick(var1, var2, var3)) {
               return true;
            }
         }

         if (var3 == 0 && ScreenProjection.containsPoint((double)var1, (double)var2, (double)this.Чб(), (double)this.Чг(), 58.0, 28.0)) {
            ColorSettingWidget.ДО();
            this.themePalette = null;
            this.Нп = 0.0F;
            this.timedAnimation.reset(0.0F);
            return true;
         } else if (var3 == 0
            && ScreenProjection.containsPoint((double)var1, (double)var2, (double)(this.Чб() + this.ЧЛ() - 76.0F), (double)this.Чг(), 76.0, 28.0)) {
            ColorSettingWidget.ДО();
            this.themeEditor.method_425__ThemeRegistry_n6eyj0().delete(this.themePalette);
            this.themePalette = null;
            this.Нп = 0.0F;
            this.timedAnimation.reset(0.0F);
            return true;
         } else {
            if (ScreenProjection.containsPoint(
               (double)var1, (double)var2, (double)this.Чб(), (double)(this.Чг() + 48.0F), (double)this.ЧЛ(), (double)(this.Че() - this.Чг() - 48.0F)
            )) {
               for (ColorSettingWidget var11 : this.themeEditor.кМ()) {
                  if (var11.getY() + var11.getHeight() >= this.Чг() + 48.0F && var11.getY() <= this.Че()) {
                     var11.mouseClicked(var1, var2, var3);
                  }
               }
            }

            return true;
         }
      } else if (var3 == 0
         && ScreenProjection.containsPoint((double)var1, (double)var2, (double)(this.Чб() + this.ЧЛ() - 116.0F), (double)this.Чг(), 116.0, 28.0)) {
         this.themeEditor.ку(true);
         return true;
      } else if (!ScreenProjection.containsPoint(
         (double)var1, (double)var2, (double)this.Чб(), (double)(this.Чг() + 43.0F), (double)this.ЧЛ(), (double)(this.Че() - this.Чг() - 43.0F)
      )) {
         return false;
      } else {
         for (ThemeBrowserPanel.ThemeCard var5 : this.ч) {
            if (ScreenProjection.containsPoint((double)var1, (double)var2, (double)var5.x(), (double)var5.y(), (double)var5.width(), (double)var5.height())) {
               ThemeBrowserPanel.ThemeEntry var6 = var5.entry();
               boolean var7 = var6.theme() != null && var6.theme().isEditable() && (var3 == 1 || var3 == 0 && var2 >= var5.y() + var5.height() - 28.0F);
               if (var3 != 0 && !var7) {
                  return true;
               }

               if (var6.theme() != null) {
                  this.themeEditor.кЕ(var6.name());
               } else {
                  this.themeEditor.м(var6.ready(), var1, var2);
               }

               if (var7) {
                  this.л(var6.theme());
               }

               return true;
            }
         }

         return true;
      }
   }

   private void л(int[] var1, float var2, float var3, float var4, float var5) {
      if (this.guiViewportContext instanceof ModuleBrowserScreen var6) {
         var6.renderThemePreview(var1, var2, var3, var4, var5);
      }
   }

   private int л(int[] var1, ThemeColorRole var2) {
      return var2.ordinal() < var1.length ? var1[var2.ordinal()] : this.ф(var2);
   }

   private void ф(String var1, float var2, float var3, int var4, int var5) {
      GuiRenderContext.drawText(SdfFonts.medium(), var1, var2, var3, var4, var5);
   }

   ThemeBrowserPanel(ThemeEditor themeEditor, GuiViewportContext guiViewportContext) {
      this.themeEditor = themeEditor;
      this.guiViewportContext = guiViewportContext;
   }

   private float Чб() {
      return this.guiViewportContext.getGuiX() + this.guiViewportContext.getSidebarWidth() + 16.0F;
   }

   private static record ThemeCard(ThemeBrowserPanel.ThemeEntry entry, float x, float y, float width, float height) {
   }

   private static record ThemeEntry(String name, int[] colors, ThemePalette theme, ThemePresets.Preset ready) {
   }
}
