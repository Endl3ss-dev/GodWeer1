package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.KeyEvent;

public class ThemePresetCreateDialog {
   private final ThemeEditor themeEditor;
   private String сЮ = "";
   private final boolean Щ1 = true;
   private static final float ЩЯС = 15.0F;
   private static final float ЩЯд = 20.0F;
   private static final double ЩЯИ = 255.0;
   private static final float ЩЯ9 = 300.0F;
   private static final float ЩЯк = 100.0F;
   private static final float ЩЯ3 = 10.0F;
   private static final float ЩЯ衣 = 300.0F;
   private static final float ЩЯХ = 100.0F;
   private static final float ЩЯ1 = 10.0F;
   private static final String ЩЯн = new String("s");
   private static final float ЩЯ_ = 300.0F;
   private static final float ЩЯ0 = 30.0F;
   private static final float ЩЯу = 10.0F;
   private static final float ЩЯI = 10.0F;
   private static final String ЩЯы = new String("Создайте свой пресет");
   private static final float ЩЯш = 12.0F;
   private static final float ЩЯц = 12.0F;
   private static final double ЩЦЕ = 255.0;
   private static final float ЩЦЗ = 10.0F;
   private static final float ЩЦН = 50.0F;
   private static final float ЩЦЩ = 230.0F;
   private static final float ЩЦа = 40.0F;
   private static final float ЩЦс = 10.0F;
   private static final float ЩЦх = 10.0F;
   private static final float ЩЦ必 = 50.0F;
   private static final float ЩЦП = 230.0F;
   private static final float ЩЦф = 40.0F;
   private static final float ЩЦл = 10.0F;
   private static final float ЩЦД = 300.0F;
   private static final float ЩЦШ = 50.0F;
   private static final float ЩЦР = 50.0F;
   private static final float ЩЦз = 40.0F;
   private static final float ЩЦр = 40.0F;
   private static final float ЩЦГ = 10.0F;
   private static final float ЩЦт = 300.0F;
   private static final float ЩЦА = 50.0F;
   private static final float ЩЦг = 50.0F;
   private static final float ЩЦЖ = 40.0F;
   private static final float ЩЦЭ = 40.0F;
   private static final float ЩЦЙ = 10.0F;
   private static final String ЩЦФ = new String("{");
   private static final float ЩЦЮ = 22.0F;
   private static final float ЩЦъ = 65.0F;
   private static final long ЩЦЛ = 500L;
   private static final long ЩЦO = 2L;
   private static final String ЩЦТ = new String("|");
   private static final float ЩЦЧ = 40.0F;
   private static final float ЩЦв = 63.0F;
   private static final String ЩЦж = new String("r");
   private static final float ЩЦщ = 300.0F;
   private static final float ЩЦ7 = 50.0F;
   private static final float ЩЦl = 13.0F;
   private static final float ЩЦо = 65.0F;
   private static final float ЩЦЪ = 0.5F;
   private static final float ЩЦй = 150.0F;
   private static final float ЩЦЯ = 0.5F;
   private static final float ЩЦЦ = 75.0F;
   private static final float ЩЦ4 = 300.0F;
   private static final float ЩЦя = 30.0F;
   private static final double ЩЦ5 = 30.0;
   private static final double ЩЦэ = 30.0;
   private static final float ЩЦ2 = 300.0F;
   private static final float ЩЦ6 = 50.0F;
   private static final float ЩЦ8 = 50.0F;
   private static final double ЩЦю = 40.0;
   private static final double ЩЦм = 40.0;

   public void Й(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6) {
      GuiRenderContext.drawBlur(
         this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiX(),
         this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiY(),
         this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiWidth(),
         this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiHeight(),
         15.0F,
         20.0F,
         ColorUtils.packArgb(255, 255, 255, 255.0)
      );
      GuiRenderContext.drawRoundedRect(var5, var6, 300.0F, 100.0F, 10.0F, ThemeEditor.Я(ThemeColorRole.BACKGROUND));
      GuiRenderContext.drawOutline(var5, var6, 300.0F, 100.0F, 1.0F, 10.0F, ThemeEditor.Я(ThemeColorRole.OUTLINE));
      GuiRenderContext.drawText(SdfFonts.icons(), ЩЯн, var5 + 300.0F - 30.0F + 10.0F, var6 + 10.0F, 10, ThemeEditor.Я(ThemeColorRole.DEACTIVE_TEXT));
      GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(ЩЯы), var5 + 12.0F, var6 + 12.0F, 14, ColorUtils.packArgb(255, 255, 255, 255.0));
      GuiRenderContext.drawRoundedRect(var5 + 10.0F, var6 + 50.0F, 230.0F, 40.0F, 10.0F, ThemeEditor.Я(ThemeColorRole.BACKGROUND));
      GuiRenderContext.drawOutline(var5 + 10.0F, var6 + 50.0F, 230.0F, 40.0F, 1.0F, 10.0F, ThemeEditor.Я(ThemeColorRole.OUTLINE));
      GuiRenderContext.drawRoundedRect(var5 + 300.0F - 50.0F, var6 + 50.0F, 40.0F, 40.0F, 10.0F, ThemeEditor.Я(ThemeColorRole.BACKGROUND));
      GuiRenderContext.drawOutline(var5 + 300.0F - 50.0F, var6 + 50.0F, 40.0F, 40.0F, 1.0F, 10.0F, ThemeEditor.Я(ThemeColorRole.OUTLINE));
      GuiRenderContext.drawText(SdfFonts.icons(), ЩЦФ, var5 + 22.0F, var6 + 65.0F, 10, ThemeEditor.Я(ThemeColorRole.DEACTIVE_TEXT));
      String var7 = this.сЮ + (System.currentTimeMillis() / 500L % 2L == 0L ? ЩЦТ : "");
      GuiRenderContext.drawText(
         SdfFonts.medium(),
         var7,
         var5 + 40.0F,
         var6 + 63.0F,
         12,
         this.сЮ.isEmpty() ? ThemeEditor.Я(ThemeColorRole.DEACTIVE_TEXT) : ThemeEditor.Я(ThemeColorRole.ACTIVE_TEXT)
      );
      GuiRenderContext.drawText(SdfFonts.icons(), ЩЦж, var5 + 300.0F - 50.0F + 13.0F, var6 + 65.0F, 12, ThemeEditor.Я(ThemeColorRole.DEACTIVE_TEXT));
   }

   public ThemePresetCreateDialog(ThemeEditor themeEditor) {
      this.themeEditor = themeEditor;
   }

   public boolean Э(KeyEvent var1) {
      switch (var1.key()) {
         case 257:
         case 335:
            if (!this.сЮ.trim().isEmpty()) {
               this.themeEditor.method_37__ThemePalette_zqeciz(this.сЮ.trim());
               this.сЮ = "";
               this.themeEditor.ку(false);
            }

            return true;
         case 259:
            if (!this.сЮ.isEmpty()) {
               this.сЮ = this.сЮ.substring(0, this.сЮ.offsetByCodePoints(this.сЮ.length(), -1));
            }

            return true;
         default:
            return false;
      }
   }

   public boolean Кl(String var1) {
      if (this.сЮ.codePointCount(0, this.сЮ.length()) >= 32) {
         return true;
      } else {
         char var2 = var1.charAt(0);
         if (Character.isISOControl(var2)) {
            return false;
         } else {
            this.сЮ = this.сЮ + var1;
            return true;
         }
      }
   }

   public boolean У(float var1, float var2, int var3) {
      float var4 = this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiX();
      float var5 = this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiY();
      float var6 = var4 + this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiWidth() * 0.5F - 150.0F;
      float var7 = var5 + this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiHeight() * 0.5F - 75.0F;
      if (ScreenProjection.containsPoint((double)var1, (double)var2, (double)(var6 + 300.0F - 30.0F), (double)var7, 30.0, 30.0)) {
         this.themeEditor.ку(false);
         this.сЮ = "";
         return true;
      } else if (ScreenProjection.containsPoint((double)var1, (double)var2, (double)(var6 + 300.0F - 50.0F), (double)(var7 + 50.0F), 40.0, 40.0)) {
         if (!this.сЮ.trim().isEmpty()) {
            this.themeEditor.method_37__ThemePalette_zqeciz(this.сЮ.trim());
            this.сЮ = "";
            this.themeEditor.ку(false);
         }

         return true;
      } else {
         return true;
      }
   }
}
