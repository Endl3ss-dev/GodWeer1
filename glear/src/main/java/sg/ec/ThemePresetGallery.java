package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Vector4i;

public class ThemePresetGallery {
   private static final float Ем = 420.0F;
   private static final float Еь = 0.0F;
   private static final float Еи = 0.0F;
   private static final float Ее = 0.0F;
   private static final float ЕМ = 0.0F;
   private static final float Еч = 0.0F;
   private static final int Е必 = 0;
   private final ThemeEditor themeEditor;
   private final TimedAnimation timedAnimation = new TimedAnimation(0.0F, 10.0F);
   private final Map<String, TimedAnimation> Ш = new HashMap<>();
   private float Еп;
   private static final float хХ2 = 10.0F;
   private static final float хХ6 = 210.0F;
   private static final float хХ8 = 180.0F;
   private static final float хХю = 15.0F;
   private static final float хХм = 20.0F;
   private static final double хХь = 255.0;
   private static final float хХи = 420.0F;
   private static final float хХе = 360.0F;
   private static final float хХМ = 12.0F;
   private static final float хХч = 420.0F;
   private static final float хХп = 360.0F;
   private static final float хХЫ = 12.0F;
   private static final String хХ诶 = new String("Готовые темы");
   private static final float хХБ = 14.0F;
   private static final float хХ西 = 14.0F;
   private static final double хХК = 255.0;
   private static final String хХ弟 = new String("Выбери стиль и примени");
   private static final float хХО = 14.0F;
   private static final float хХВ = 34.0F;
   private static final float хХЬ = 420.0F;
   private static final float хХУ = 34.0F;
   private static final float хХб = 10.0F;
   private static final float хХС = 24.0F;
   private static final float хХд = 10.0F;
   private static final String хХИ = new String("s");
   private static final float хХ9 = 12.0F;
   private static final float хХк = 10.0F;
   private static final float хХ3 = 24.0F;
   private static final float хХ衣 = 24.0F;
   private static final float хХХ = 8.0F;
   private static final String хХ1 = new String("s");
   private static final float хХн = 14.0F;
   private static final float хХ_ = 58.0F;
   private static final float хХ0 = 288.0F;
   private static final float хХу = 396.0F;
   private static final float хХI = 12.0F;
   private static final float хХы = 20.0F;
   private static final float хХш = 132.0F;
   private static final float хХц = 66.0F;
   private static final double х1Е = 122.0;
   private static final double х1З = 56.0;
   private static final float х1Н = 10.0F;
   private static final float х1Щ = 16.0F;
   private static final float х1а = 122.0F;
   private static final float х1с = 56.0F;
   private static final float х1х = 10.0F;
   private static final float х1必 = 0.01F;
   private static final float х1П = 0.08F;
   private static final float х1ф = 0.65F;
   private static final float х1л = 0.25F;
   private static final float х1Д = 122.0F;
   private static final float х1Ш = 56.0F;
   private static final float х1Р = 10.0F;
   private static final float х1з = 10.0F;
   private static final float х1р = 34.0F;
   private static final double х1Г = 255.0;
   private static final float х1т = 66.0F;
   private static final float х1А = 10.0F;
   private static final float х1г = 10.0F;
   private static final float х1Ж = 36.0F;
   private static final float х1Э = 16.0F;
   private static final float х1Й = 4.0F;
   private static final float х1Ф = 0.22F;
   private static final float х1Ю = 0.66F;
   private static final float х1ъ = 0.44F;
   private static final float х1Л = 16.0F;
   private static final float х1O = 16.0F;
   private static final float х1Т = 4.0F;
   private static final float х1Ч = 12.0F;
   private static final float х1в = 6.0F;
   private static final float х1ж = 16.0F;
   private static final float х1щ = 16.0F;
   private static final float х17 = 4.0F;
   private static final float х1l = 20.0F;
   private static final float х1о = 66.0F;
   private static final float х1Ъ = 12.0F;
   private static final float х1й = 12.0F;
   private static final float х1Я = 210.0F;
   private static final float х1Ц = 180.0F;
   private static final float х14 = 420.0F;
   private static final float х1я = 34.0F;
   private static final float х15 = 10.0F;
   private static final double х1э = 24.0;
   private static final double х12 = 24.0;
   private static final float х16 = 14.0F;
   private static final float х18 = 58.0F;
   private static final float х1ю = 288.0F;
   private static final double х1м = 396.0;
   private static final double х1ь = 420.0;
   private static final double х1и = 360.0;
   private static final float х1е = 20.0F;
   private static final float х1М = 66.0F;
   private static final float х1ч = 12.0F;
   private static final float х1п = 20.0F;
   private static final float х1Ы = 132.0F;
   private static final float х1诶 = 66.0F;
   private static final double х1Б = 122.0;
   private static final double х1西 = 56.0;
   private static final float х1К = 210.0F;
   private static final float х1弟 = 180.0F;
   private static final double х1О = 420.0;
   private static final double х1В = 360.0;
   private static final float х1Ь = 288.0F;
   private static final float х1У = 42.0F;
   private static final float х1б = 14.0F;

   public void о(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      float var5 = this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiX();
      float sx = this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiY();
      float sxx = var5 + this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiWidth() / 2.0F - 210.0F;
      float sxxx = sx + this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiHeight() / 2.0F - 180.0F;
      GuiRenderContext.drawBlur(
         this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiX(),
         this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiY(),
         this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiWidth(),
         this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiHeight(),
         15.0F,
         20.0F,
         ColorUtils.packArgb(255, 255, 255, 255.0)
      );
      GuiRenderContext.drawRoundedRect(sxx, sxxx, 420.0F, 360.0F, 12.0F, ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.BACKGROUND), 1.0F));
      GuiRenderContext.drawOutline(sxx, sxxx, 420.0F, 360.0F, 1.0F, 12.0F, ThemeEditor.Я(ThemeColorRole.OUTLINE));
      GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(хХ诶), sxx + 14.0F, sxxx + 14.0F, 16, ColorUtils.packArgb(255, 255, 255, 255.0));
      GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(хХ弟), sxx + 14.0F, sxxx + 34.0F, 12, ThemeEditor.Я(ThemeColorRole.DEACTIVE_TEXT));
      float sxxxx = sxx + 420.0F - 34.0F;
      float sxxxxx = sxxx + 10.0F;
      SdfFont sxxxxxx = SdfFonts.icons();
      float sxxxxxxx = sxxxx + (24.0F - sxxxxxx.getRenderer().getGlyphWidth(115, 10.0F)) / 2.0F;
      float sxxxxxxxx = GuiRenderContext.getTextCenteredY(sxxxxxx, хХИ, sxxxxx + 12.0F, 10.0F);
      GuiRenderContext.drawOutline(sxxxx, sxxxxx, 24.0F, 24.0F, 1.0F, 8.0F, ThemeEditor.Я(ThemeColorRole.OUTLINE));
      GuiRenderContext.drawText(sxxxxxx, хХ1, sxxxxxxx, sxxxxxxxx, 10, ThemeEditor.Я(ThemeColorRole.DEACTIVE_TEXT));
      float sxxxxxxxxx = sxx + 14.0F;
      float sxxxxxxxxxx = sxxx + 58.0F;
      float sxxxxxxxxxxx = 288.0F;
      float sxxxxxxxxxxxx = this.必();
      float sxxxxxxxxxxxxx = Math.max(0.0F, sxxxxxxxxxxxx - sxxxxxxxxxxx);
      this.Еп = Math.clamp(this.Еп, -sxxxxxxxxxxxxx, 0.0F);
      this.timedAnimation.update(this.Еп);
      float sxxxxxxxxxxxxxx = this.timedAnimation.getValue();
      GuiRenderContext.setScissor(sxxxxxxxxx - 2.0F, sxxxxxxxxxx, 396.0F, sxxxxxxxxxxx);
      float sxxxxxxxxxxxxxxx = this.method_43e__float(ThemePresets.Kind.SOLID, sxxxxxxxxx, sxxxxxxxxxx + sxxxxxxxxxxxxxx, var2, var3);
      sxxxxxxxxxxxxxxx = this.method_43e__float(ThemePresets.Kind.DUAL, sxxxxxxxxx, sxxxxxxxxxxxxxxx + 12.0F, var2, var3);
      GuiRenderContext.disableScissor();
   }

   private String method_423__String_10kvj7p() {
      ThemePalette var1 = this.themeEditor.method_425__ThemeRegistry_n6eyj0().getCurrent();
      return var1 == null ? "" : var1.getName();
   }

   public boolean о(float var1, float var2, double var3) {
      float var5 = this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiX();
      float var6 = this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiY();
      float var7 = var5 + this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiWidth() / 2.0F - 210.0F;
      float var8 = var6 + this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiHeight() / 2.0F - 180.0F;
      if (!ScreenProjection.containsPoint((double)var1, (double)var2, (double)var7, (double)var8, 420.0, 360.0)) {
         return true;
      } else {
         float var9 = 288.0F;
         float var10 = Math.max(0.0F, this.必() - var9);
         if (var10 <= 0.0F) {
            this.Еп = 0.0F;
            return true;
         } else {
            this.Еп += (float)var3 * 42.0F;
            this.Еп = Math.clamp(this.Еп, -var10, 0.0F);
            return true;
         }
      }
   }

   public ThemePresetGallery(ThemeEditor themeEditor) {
      this.themeEditor = themeEditor;
   }

   private TimedAnimation о(String var1) {
      return this.Ш.computeIfAbsent(var1, var0 -> new TimedAnimation(0.0F, 14.0F, DoubleEasings.CUBIC_OUT));
   }

   private boolean method_43e__boolean(ThemePresets.Kind var1, float var2, float var3, float var4, float var5) {
      List<ThemePresets.Preset> var6 = ThemePresets.getByKind(var1);
      float var7 = var3 + 20.0F;
      int var8 = 0;

      for (ThemePresets.Preset var10 : var6) {
         int var11 = var8 % 3;
         int var12 = var8 / 3;
         float var13 = var2 + (float)var11 * 132.0F;
         float var14 = var7 + (float)var12 * 66.0F;
         if (ScreenProjection.containsPoint((double)var4, (double)var5, (double)var13, (double)var14, 122.0, 56.0)) {
            this.themeEditor.м(var10, var4, var5);
            this.themeEditor.к5(false);
            return true;
         }

         var8++;
      }

      return false;
   }

   public boolean Д(float var1, float var2, int var3) {
      float var4 = this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiX();
      float var5 = this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiY();
      float var6 = var4 + this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiWidth() / 2.0F - 210.0F;
      float var7 = var5 + this.themeEditor.method_43c__y0jn4J3pB7TdG2OE_nhabnu().getGuiHeight() / 2.0F - 180.0F;
      if (ScreenProjection.containsPoint((double)var1, (double)var2, (double)(var6 + 420.0F - 34.0F), (double)(var7 + 10.0F), 24.0, 24.0)) {
         this.themeEditor.к5(false);
         return true;
      } else {
         float var8 = var6 + 14.0F;
         float var9 = var7 + 58.0F;
         float var10 = 288.0F;
         float var11 = this.timedAnimation.getValue();
         if (!ScreenProjection.containsPoint((double)var1, (double)var2, (double)(var8 - 2.0F), (double)var9, 396.0, (double)var10)) {
            if (!ScreenProjection.containsPoint((double)var1, (double)var2, (double)var6, (double)var7, 420.0, 360.0)) {
               this.themeEditor.к5(false);
            }

            return true;
         } else {
            float var12 = var9 + var11;
            if (this.method_43e__boolean(ThemePresets.Kind.SOLID, var8, var12, var1, var2)) {
               return true;
            } else {
               List<ThemePresets.Preset> var13 = ThemePresets.getByKind(ThemePresets.Kind.SOLID);
               int var14 = (var13.size() + 3 - 1) / 3;
               var12 += 20.0F + (float)var14 * 66.0F + 12.0F;
               this.method_43e__boolean(ThemePresets.Kind.DUAL, var8, var12, var1, var2);
               return true;
            }
         }
      }
   }

   private float method_43e__float(ThemePresets.Kind var1, float var2, float var3, float var4, float var5) {
      List<ThemePresets.Preset> var6 = ThemePresets.getByKind(var1);
      GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(var1.getLabel()), var2, var3, 13, ThemeEditor.Я(ThemeColorRole.ACTIVE_TEXT));
      float var7 = var3 + 20.0F;
      int var8 = 0;
      String var9 = this.method_423__String_10kvj7p();

      for (ThemePresets.Preset var11 : var6) {
         int var12 = var8 % 3;
         int var13 = var8 / 3;
         float var14 = var2 + (float)var12 * 132.0F;
         float var15 = var7 + (float)var13 * 66.0F;
         boolean var16 = ScreenProjection.containsPoint((double)var4, (double)var5, (double)var14, (double)var15, 122.0, 56.0);
         boolean var17 = var9.equalsIgnoreCase(var11.getName());
         TimedAnimation var18 = this.о(var11.getName());
         var18.update(var16 ? 1.0F : 0.0F);
         float var19 = var18.getValue();
         int var20 = (int)(10.0F + 16.0F * var19 + (float)(var17 ? 10 : 0));
         GuiRenderContext.drawRoundedRect(var14, var15, 122.0F, 56.0F, 10.0F, ColorUtils.packArgb(255, 255, 255, (double)var20));
         if (var17 || var19 > 0.01F) {
            int var21 = var11.isRainbow() ? ThemePresets.rainbowColor(0.08F, 255) : var11.getPrimary();
            float var22 = var17 ? 0.65F : 0.25F * var19;
            GuiRenderContext.drawOutline(var14, var15, 122.0F, 56.0F, 1.0F, 10.0F, ColorUtils.withOpacity(var21, var22));
         }

         this.о(var11, var14, var15);
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            Localization.translate(var11.getName()),
            var14 + 10.0F,
            var15 + 34.0F,
            11,
            !var16 && !var17 ? ThemeEditor.Я(ThemeColorRole.TEXT) : ColorUtils.packArgb(255, 255, 255, 255.0)
         );
         var8++;
      }

      int var23 = (var6.size() + 3 - 1) / 3;
      return var7 + (float)var23 * 66.0F;
   }

   private void о(ThemePresets.Preset var1, float var2, float var3) {
      float var4 = var2 + 10.0F;
      float var5 = var3 + 10.0F;
      if (var1.isRainbow()) {
         GuiRenderContext.drawRoundedRect(
            var4,
            var5,
            36.0F,
            16.0F,
            4.0F,
            new Vector4i(
               ThemePresets.rainbowColor(0.0F, 255),
               ThemePresets.rainbowColor(0.22F, 255),
               ThemePresets.rainbowColor(0.66F, 255),
               ThemePresets.rainbowColor(0.44F, 255)
            )
         );
      } else {
         GuiRenderContext.drawRoundedRect(var4, var5, 16.0F, 16.0F, 4.0F, var1.getPrimary());
         if (var1.getKind() == ThemePresets.Kind.DUAL) {
            GuiRenderContext.drawRoundedRect(var4 + 12.0F, var5 + 6.0F, 16.0F, 16.0F, 4.0F, var1.getSecondary());
         }
      }
   }

   public void method_39_433() {
      this.Еп = 0.0F;
      this.timedAnimation.reset(0.0F);

      for (TimedAnimation var2 : this.Ш.values()) {
         var2.reset(0.0F);
      }
   }

   private float 必() {
      float var1 = 0.0F;

      for (ThemePresets.Kind var5 : ThemePresets.Kind.values()) {
         List<ThemePresets.Preset> var6 = ThemePresets.getByKind(var5);
         int var7 = (var6.size() + 3 - 1) / 3;
         var1 += 20.0F + (float)var7 * 66.0F + 12.0F;
      }

      return Math.max(0.0F, var1 - 12.0F);
   }
}
