package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
public final class ThemePanelPlacementEditor {
   private static final float Гж = 244.0F;
   private static final float Гщ = 0.0F;
   private final TimedAnimation Е0 = new TimedAnimation(0.0F, 10.0F, DoubleEasings.BACK_OUT);
   private final TimedAnimation Еу = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation ЕI = new TimedAnimation(0.0F, 14.0F);
   private float Г7;
   private float Гl;
   private float Го = 1.0F;
   private float ГЪ;
   private boolean фй;
   private static final float жК = 10.0F;
   private static final float ж弟 = 12.0F;
   private static final float жО = 14.0F;
   private static final float жВ = 0.01F;
   private static final float жЬ = 24.0F;
   private static final float жУ = 4.0F;
   private static final float жб = 3.0F;
   private static final float жС = 8.0F;
   private static final float жд = 28.0F;
   private static final float жИ = 9.0F;
   private static final float ж9 = 0.15F;
   private static final float жк = 0.12F;
   private static final float ж3 = 0.5F;
   private static final float ж衣 = 5.0F;
   private static final float жХ = 25.0F;
   private static final float ж1 = 0.01F;
   private static final float жн = 12.0F;
   private static final float ж_ = 16.0F;
   private static final float ж0 = 244.0F;
   private static final float жу = 16.0F;
   private static final float жI = 224.0F;
   private static final float жы = 0.1F;
   private static final float жш = 244.0F;
   private static final float жц = 224.0F;
   private static final float щЕ = 14.0F;
   private static final float щЗ = 8.0F;
   private static final float щН = 8.0F;
   private static final float щЩ = 0.5F;
   private static final float ща = 8.0F;
   private static final float щс = 8.0F;
   private static final float щх = 8.0F;
   private static final float щ必 = 8.0F;
   private static final float щП = 8.0F;
   private static final float щф = 8.0F;
   private static final float щл = 8.0F;
   private static final float щД = 14.0F;
   private static final float щШ = 184.0F;
   private static final float щР = 216.0F;
   private static final float щз = 28.0F;
   private static final float щр = 255.0F;
   private static final float щГ = 244.0F;
   private static final float щт = 224.0F;
   private static final float щА = 18.0F;
   private static final float щг = 14.0F;
   private static final float щЖ = 14.0F;
   private static final float щЭ = 39.0F;
   private static final float щЙ = 18.0F;
   private static final float щФ = 7.0F;
   private static final String щЮ = new String("EDIT");
   private static final float щъ = 23.5F;
   private static final float щЛ = 18.0F;
   private static final float щO = 166.0F;
   private static final float щТ = 62.0F;
   private static final float щЧ = 17.0F;
   private static final String щв = new String("Где будет заголовок?");
   private static final float щж = 14.0F;
   private static final float щщ = 45.0F;
   private static final float щ7 = 14.0F;
   private static final float щl = 112.0F;
   private static final float що = 65.0F;
   private static final float щЪ = 104.0F;
   private static final float щй = 69.0F;
   private static final float щЯ = 12.0F;
   private static final float щЦ = 14.0F;
   private static final float щ4 = 65.0F;
   private static final float щя = 126.0F;
   private static final float щ5 = 65.0F;
   private static final String щэ = new String("Отпусти — заголовок на месте");
   private static final String щ2 = new String("Отпусти — панель на месте");
   private static final String щ6 = new String("За заголовок — вверх или вниз");
   private static final float щ8 = 216.0F;
   private static final float щю = 14.0F;
   private static final float щм = 145.0F;
   private static final float щь = 0.4F;
   private static final String щи = new String("За фон — переместить всю панель");
   private static final float ще = 216.0F;
   private static final float щМ = 14.0F;
   private static final float щч = 163.0F;
   private static final float щп = 14.0F;
   private static final float щЫ = 184.0F;
   private static final float щ诶 = 216.0F;
   private static final float щБ = 28.0F;
   private static final float щ西 = 10.0F;
   private static final float щК = 0.16F;
   private static final String щ弟 = new String("Готово");
   private static final float щО = 122.0F;
   private static final float щВ = 192.0F;
   private static final float щЬ = 0.99F;
   private static final float щУ = 100.0F;
   private static final float щб = 65.0F;
   private static final float щС = 10.0F;
   private static final double щд = 104.0;
   private static final double щИ = 69.0;
   private static final float щ9 = 0.07F;
   private static final float щк = 0.03F;
   private static final float щ3 = 31.0F;
   private static final float щ衣 = 10.0F;
   private static final float щХ = 42.0F;
   private static final float щ1 = 31.0F;
   private static final float щн = 6.0F;
   private static final float щ_ = 0.18F;
   private static final float щ0 = 35.0F;
   private static final float щу = 34.0F;
   private static final float щI = 7.0F;
   private static final float щы = 3.0F;
   private static final float щш = 35.0F;
   private static final float щц = 26.0F;
   private static final float field_37_415 = 0.5F;
   private static final float field_37_417 = 35.0F;
   private static final float field_37_41d = 19.0F;
   private static final float field_37_429 = 0.3F;
   private static final String field_37_430 = new String("Снизу");
   private static final String field_37_441 = new String("Сверху");
   private static final float field_37_445 = 52.0F;
   private static final float field_37_5fc5 = 49.0F;
   private static final float field_37_41f = 244.0F;
   private static final float field_37_444 = 224.0F;
   private static final float field_37_43b = 14.0F;
   private static final float field_37_414 = 65.0F;
   private static final float field_37_428 = 104.0F;
   private static final float field_37_420 = 69.0F;
   private static final float field_37_437 = 126.0F;
   private static final float field_37_440 = 65.0F;
   private static final float field_37_413 = 104.0F;
   private static final float field_37_442 = 69.0F;
   private static final float field_37_410 = 14.0F;
   private static final float field_37_433 = 184.0F;
   private static final float field_37_416 = 216.0F;
   private static final float field_37_42d = 28.0F;
   private static final float field_37_419 = 0.299F;
   private static final float field_37_424 = 0.587F;
   private static final float field_37_42e = 0.114F;
   private static final float field_37_44a = 150.0F;
   private static final float field_37_41b = 0.5F;

   void ГI() {
      this.фй = false;
   }

   private static int 诶(ThemeColorRole var0) {
      return ColorUtils.withOpacity(ThemeEditor.Я(var0), 1.0F);
   }

   private static int Ф(int var0) {
      float var1 = (float)ColorUtils.red(var0) * 0.299F + (float)ColorUtils.green(var0) * 0.587F + (float)ColorUtils.blue(var0) * 0.114F;
      return var1 >= 150.0F ? ColorUtils.opaqueRgb(20, 20, 20) : ColorUtils.opaqueRgb(255, 255, 255);
   }

   private static void ш(String var0, float var1, float var2, int var3, int var4) {
      GuiDrawing.drawText(SdfFonts.medium(), var0, var1, var2, var3, var4);
   }

   private void Й(float var1, float var2, boolean var3, float var4, float var5, float var6) {
      int var7 = ColorUtils.lerpRgba(诶(ThemeColorRole.WINDOW_SUR_TEXT), Ф(诶(ThemeColorRole.MAIN)), var4);
      if (var4 < 0.99F) {
         GuiDrawing.drawRoundedRect(
            var1 + 2.0F,
            var2 + 2.0F,
            100.0F,
            65.0F,
            10.0F,
            ColorUtils.withOpacity(
               诶(ThemeColorRole.WINDOW_TEXT),
               ScreenProjection.containsPoint((double)var5, (double)var6, (double)var1, (double)var2, 104.0, 69.0) ? 0.07F : 0.03F
            )
         );
      }

      GuiDrawing.drawRoundedRect(var1 + 31.0F, var2 + 10.0F, 42.0F, 31.0F, 6.0F, ColorUtils.withOpacity(var7, 0.18F));
      GuiDrawing.drawRoundedRect(var1 + 35.0F, var2 + (float)(var3 ? 29 : 14), 34.0F, 7.0F, 3.0F, var7);
      GuiDrawing.drawRoundedRect(var1 + 35.0F, var2 + (float)(var3 ? 15 : 26), 26.0F, 2.0F, 1.0F, ColorUtils.withOpacity(var7, 0.5F));
      GuiDrawing.drawRoundedRect(var1 + 35.0F, var2 + (float)(var3 ? 21 : 32), 19.0F, 2.0F, 1.0F, ColorUtils.withOpacity(var7, 0.3F));
      诶(var3 ? field_37_430 : field_37_441, var1 + 52.0F, var2 + 49.0F, 11, var7);
   }

   static void и(float var0, float var1, float var2, float var3, float var4, boolean var5) {
      if (!(var3 <= 0.01F) && !(var2 < 24.0F)) {
         int var6 = 诶(var5 ? ThemeColorRole.MAIN_TWO : ThemeColorRole.MAIN);
         GuiDrawing.drawRoundedRect(var0 + 4.0F, var1 + 3.0F, var2 - 8.0F, 28.0F, 9.0F, ColorUtils.withOpacity(var6, var3 * (0.15F + var4 * 0.12F)));

         for (int var7 = 0; var7 < 2; var7++) {
            for (int var8 = 0; var8 < 3; var8++) {
               GuiDrawing.drawRoundedRect(
                  var0 + var2 * 0.5F - 5.0F + (float)(var8 * 4), var1 + 25.0F + (float)(var7 * 3), 2.0F, 2.0F, 1.0F, ColorUtils.withOpacity(var6, var3)
               );
            }
         }
      }
   }

   void 必(HudRenderEvent var1, HudElement var2, String var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      this.фй = var4 && var2.мБ();
      this.Е0.update(this.фй ? 1.0F : 0.0F);
      this.Еу.update(var6 ? 1.0F : 0.0F);
      float var8 = this.Е0.getValue();
      if (!(var8 <= 0.01F)) {
         this.ГЪ = (1.0F - var8) * 12.0F;
         Minecraft var9 = Minecraft.getInstance();
         float var10 = (float)var9.getWindow().getScreenWidth();
         float var11 = (float)var9.getWindow().getScreenHeight();
         this.Го = Math.min(1.0F, Math.min((var10 - 16.0F) / 244.0F, (var11 - 16.0F) / 224.0F));
         this.Го = Math.max(0.1F, this.Го);
         float var12 = 244.0F * this.Го;
         float var13 = 224.0F * this.Го;
         float var14 = 14.0F;
         this.Г7 = var2.method_435__float() + var2.уе() + var14;
         this.Гl = var2.method_41c__float();
         if (this.Г7 + var12 > var10 - 8.0F) {
            this.Г7 = var2.method_435__float() - var12 - var14;
         }

         if (this.Г7 < 8.0F) {
            this.Г7 = var2.method_435__float() + (var2.уе() - var12) * 0.5F;
            this.Гl = var2.method_41c__float() + var2.у诶() + var14;
            if (this.Гl + var13 > var11 - 8.0F) {
               this.Гl = var2.method_41c__float() - var13 - var14;
            }
         }

         this.Г7 = Math.clamp(this.Г7, 8.0F, Math.max(8.0F, var10 - var12 - 8.0F));
         this.Гl = Math.clamp(this.Гl, 8.0F, Math.max(8.0F, var11 - var13 - 8.0F));
         float var15 = this.Г7 + (var1.getMouseX() - this.Г7) / this.Го;
         float var16 = this.Гl + (var1.getMouseY() - this.Гl) / this.Го;
         this.ЕI.update(this.фй && this.З(var15, var16 - this.ГЪ, 14.0F, 184.0F, 216.0F, 28.0F) ? 1.0F : 0.0F);
         GuiRenderContext.setMatrix(new Matrix4f());
         GuiRenderContext.pushScale(this.Г7, this.Гl, this.Го);
         GuiRenderContext.setOpacity(Math.clamp(var8, 0.0F, 1.0F) * 255.0F);
         GuiDrawing.beginBatch(SdfFonts.medium());

         try {
            int var17 = 诶(ThemeColorRole.WINDOW_BACKGROUND);
            int var18 = 诶(ThemeColorRole.MAIN);
            int var19 = 诶(ThemeColorRole.WINDOW_TEXT);
            int var20 = 诶(ThemeColorRole.WINDOW_SUR_TEXT);
            int var21 = Ф(var18);
            float var22 = this.Гl + this.ГЪ;
            GuiDrawing.drawThemedPanel(this.Г7, var22, 244.0F, 224.0F, 18.0F);
            GuiDrawing.drawRoundedRect(this.Г7 + 14.0F, var22 + 14.0F, 39.0F, 18.0F, 7.0F, var18);
            ш(щЮ, this.Г7 + 23.5F, var22 + 18.0F, 10, var21);
            ш(с(var3, 166.0F, 12), this.Г7 + 62.0F, var22 + 17.0F, 12, var19);
            ш(щв, this.Г7 + 14.0F, var22 + 45.0F, 12, var20);
            float var23 = this.Г7 + 14.0F + this.Еу.getValue() * 112.0F;
            GuiDrawing.drawRoundedRect(var23, var22 + 65.0F, 104.0F, 69.0F, 12.0F, var18);
            this.Й(this.Г7 + 14.0F, var22 + 65.0F, false, 1.0F - this.Еу.getValue(), var15, var16);
            this.Й(this.Г7 + 126.0F, var22 + 65.0F, true, this.Еу.getValue(), var15, var16);
            String var24 = var5 ? щэ : (var7 ? щ2 : щ6);
            ш(с(var24, 216.0F, 11), this.Г7 + 14.0F, var22 + 145.0F, 11, ColorUtils.lerpRgba(var18, var19, 0.4F));
            ш(с(щи, 216.0F, 11), this.Г7 + 14.0F, var22 + 163.0F, 11, var20);
            float var25 = this.ЕI.getValue();
            GuiDrawing.drawRoundedRect(this.Г7 + 14.0F, var22 + 184.0F - var25, 216.0F, 28.0F, 10.0F, ColorUtils.lerpRgba(var18, var19, var25 * 0.16F));
            诶(щ弟, this.Г7 + 122.0F, var22 + 192.0F - var25, 12, var21);
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium());
            ThemePanels.flushDeferredShine();
            GuiRenderContext.resetOpacity();
            GuiRenderContext.popTransform();
         }
      }
   }

   private static void 诶(String var0, float var1, float var2, int var3, int var4) {
      ш(var0, var1 - GuiRenderContext.getTextWidth(SdfFonts.medium(), var0, var3) * 0.5F, var2, var3, var4);
   }

   private boolean З(float var1, float var2, float var3, float var4, float var5, float var6) {
      return ScreenProjection.containsPoint((double)var1, (double)var2, (double)(this.Г7 + var3), (double)(this.Гl + var4), (double)var5, (double)var6);
   }

   private static String с(String var0, float var1, int var2) {
      if (GuiRenderContext.getTextWidth(SdfFonts.medium(), var0, var2) <= var1) {
         return var0;
      } else {
         int var3 = var0.length();

         while (var3 > 0 && GuiRenderContext.getTextWidth(SdfFonts.medium(), var0.substring(0, var3) + "…", var2) > var1) {
            var3--;
         }

         return var0.substring(0, var3) + "…";
      }
   }

   ThemePanelPlacementEditor.PlacementMode 必(float var1, float var2, int var3) {
      if (!this.фй) {
         return ThemePanelPlacementEditor.PlacementMode.NONE;
      } else {
         float var4 = this.Г7 + (var1 - this.Г7) / this.Го;
         float var5 = this.Гl + (var2 - this.Гl) / this.Го - this.ГЪ;
         if (!this.З(var4, var5, 0.0F, 0.0F, 244.0F, 224.0F)) {
            return ThemePanelPlacementEditor.PlacementMode.NONE;
         } else {
            if (var3 == 0) {
               if (this.З(var4, var5, 14.0F, 65.0F, 104.0F, 69.0F)) {
                  return ThemePanelPlacementEditor.PlacementMode.TOP;
               }

               if (this.З(var4, var5, 126.0F, 65.0F, 104.0F, 69.0F)) {
                  return ThemePanelPlacementEditor.PlacementMode.BOTTOM;
               }

               if (this.З(var4, var5, 14.0F, 184.0F, 216.0F, 28.0F)) {
                  return ThemePanelPlacementEditor.PlacementMode.DONE;
               }
            }

            return ThemePanelPlacementEditor.PlacementMode.BLOCK;
         }
      }
   }

   static enum PlacementMode {
      NONE,
      BLOCK,
      TOP,
      BOTTOM,
      DONE;
   }
}
