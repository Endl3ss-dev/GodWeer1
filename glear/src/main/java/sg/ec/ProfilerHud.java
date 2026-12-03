package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import net.minecraft.client.gui.screens.ChatScreen;

public class ProfilerHud extends HudElement {
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::I;
   private static final String Щюс = new String("Profiler");
   private static final float Щюх = 40.0F;
   private static final float Щю必 = 190.0F;
   private static final float ЩюП = 210.0F;
   private static final float Щюф = 78.0F;
   private static final String Щюл = new String("Профайлер");
   private static final String ЩюД = new String("HUD %.1f ms");
   private static final float ЩюШ = 218.0F;
   private static final float ЩюР = 96.0F;
   private static final float Щюз = 78.0F;
   private static final float Щюр = 12.0F;
   private static final String ЩюГ = new String("U");
   private static final float Щют = 10.0F;
   private static final float ЩюА = 8.0F;
   private static final float Щюг = 32.0F;
   private static final float ЩюЖ = 7.0F;
   private static final float ЩюЭ = 118.0F;
   private static final float ЩюЙ = 8.0F;
   private static final float ЩюФ = 14.0F;
   private static final float ЩюЮ = 12.0F;
   private static final float Щюъ = 8.0F;
   private static final float ЩюЛ = 12.0F;
   private static final float ЩюO = 30.0F;
   private static final float ЩюТ = 24.0F;
   private static final float ЩюЧ = 22.0F;
   private static final float Щюв = 12.0F;
   private static final float Щюж = 56.0F;
   private static final float Щющ = 108.0F;
   private static final float Щю7 = 56.0F;
   private static final float Щюl = 14.0F;
   private static final float Щюо = 11.0F;
   private static final float ЩюЪ = 56.0F;
   private static final float Щюй = 12.0F;
   private static final float ЩюЯ = 74.0F;
   private static final float ЩюЦ = 14.0F;
   private static final float Щю4 = 11.0F;
   private static final float Щюя = 74.0F;
   private static final float Щю5 = 6.0F;
   private static final float Щюэ = 0.55F;
   private static final float Щю2 = 8.0F;
   private static final float Щю6 = 3.0F;
   private static final float Щю8 = 6.0F;
   private static final float Щюю = 3.0F;
   private static final float Щюм = 6.0F;
   private static final float Щюь = 1.4F;
   private static final float Щюи = 1.6F;
   private static final float Щюе = 1.2F;
   private static final float ЩюМ = 0.6F;
   private static final String Щюч = new String("OPT off");
   private static final String Щюп = new String("OPT on");

   public void I(HudRenderEvent var1) {
      if (!DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected(Щюл)) {
         this.п(0.0F);
         this.О(0.0F);
      } else {
         FrameTimingService var2 = FrameTimingService.method_449__s8YpgJe8Tuu3xZqN_1olpydi();
         boolean sx = MC.gui.screen() instanceof ChatScreen;
         float[] sxx = var2.method_42d__floatArray1();
         String sxxx = var2.method_41d__int() + " FPS";
         String sxxxx = "1% " + Math.round(var2.Вя());
         String sxxxxx = var2.method_436__int() + " ms";
         String sxxxxxx = String.format(Locale.ROOT, ЩюД, var2.ВС());
         String sxxxxxxx = "ENT " + var2.method_31();
         String sxxxxxxxx = var2.method_418__long() + "/" + var2.method_44e__long() + "M";
         String sxxxxxxxxx = sx ? "IN " + var2.method_444__int() + "  OUT " + var2.method_433__int() : "";
         float sxxxxxxxxxx = 218.0F;
         float sxxxxxxxxxxx = sx ? 96.0F : 78.0F;
         this.п(sxxxxxxxxxx);
         this.О(sxxxxxxxxxxx);
         float sxxxxxxxxxxxx = this.method_435__float();
         float sxxxxxxxxxxxxx = this.method_41c__float();
         this.зШ();
         GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());

         try {
            GuiDrawing.drawThemedPanel(sxxxxxxxxxxxx, sxxxxxxxxxxxxx - 1.0F, sxxxxxxxxxx, sxxxxxxxxxxx, 12.0F);
            GuiDrawing.drawText(SdfFonts.icons(), ЩюГ, sxxxxxxxxxxxx + 10.0F, sxxxxxxxxxxxxx + 8.0F, 16, ThemePanels.getAccentColor(11));
            GuiDrawing.drawText(SdfFonts.medium(), sxxx, sxxxxxxxxxxxx + 32.0F, sxxxxxxxxxxxxx + 7.0F, 14, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
            GuiDrawing.drawText(SdfFonts.medium(), sxxxx, sxxxxxxxxxxxx + 118.0F, sxxxxxxxxxxxxx + 8.0F, 12, ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT));
            GuiDrawing.drawText(
               SdfFonts.medium(),
               sxxxxx,
               sxxxxxxxxxxxx + sxxxxxxxxxx - 14.0F - SdfFonts.medium().getRenderer().getWidth(sxxxxx, 12.0F, 0.0F),
               sxxxxxxxxxxxxx + 8.0F,
               12,
               ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT)
            );
            this.у(sxxxxxxxxxxxx + 12.0F, sxxxxxxxxxxxxx + 30.0F, sxxxxxxxxxx - 24.0F, 22.0F, sxx);
            GuiDrawing.drawText(SdfFonts.medium(), sxxxxxx, sxxxxxxxxxxxx + 12.0F, sxxxxxxxxxxxxx + 56.0F, 11, ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT));
            GuiDrawing.drawText(SdfFonts.medium(), sxxxxxxx, sxxxxxxxxxxxx + 108.0F, sxxxxxxxxxxxxx + 56.0F, 11, ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT));
            GuiDrawing.drawText(
               SdfFonts.medium(),
               sxxxxxxxx,
               sxxxxxxxxxxxx + sxxxxxxxxxx - 14.0F - SdfFonts.medium().getRenderer().getWidth(sxxxxxxxx, 11.0F, 0.0F),
               sxxxxxxxxxxxxx + 56.0F,
               11,
               ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT)
            );
            if (sx) {
               String sxxxxxxxxxxxxxx = this.у9();
               GuiDrawing.drawText(
                  SdfFonts.medium(), sxxxxxxxxx, sxxxxxxxxxxxx + 12.0F, sxxxxxxxxxxxxx + 74.0F, 11, ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT)
               );
               GuiDrawing.drawText(
                  SdfFonts.medium(),
                  sxxxxxxxxxxxxxx,
                  sxxxxxxxxxxxx + sxxxxxxxxxx - 14.0F - SdfFonts.medium().getRenderer().getWidth(sxxxxxxxxxxxxxx, 11.0F, 0.0F),
                  sxxxxxxxxxxxxx + 74.0F,
                  11,
                  ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT)
               );
            }
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
            this.зЯ();
         }
      }
   }

   private String у9() {
      try {
         OptimizationModule var1 = DimasikClient.getInstance().getManagers().getModules().getOptimization();
         return var1 != null && var1.isEnabled() ? Щюп : Щюч;
      } catch (Throwable var21) {
         return "";
      }
   }

   public ProfilerHud() {
      super(Щюс, 40.0F, 190.0F, 210.0F, 78.0F);
   }

   private void у(float var1, float var2, float var3, float var4, float[] var5) {
      GuiDrawing.drawRoundedRect(var1, var2, var3, var4, 6.0F, ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND_TWO), 0.55F));
      if (var5.length >= 2) {
         float var6 = 8.0F;

         for (float var10 : var5) {
            var6 = Math.max(var6, var10);
         }

         float var14 = var3 / (float)Math.max(1, var5.length - 1);
         int var15 = ThemePanels.getAccentColor(11);

         for (int var16 = 1; var16 < var5.length; var16++) {
            float var17 = var1 + (float)(var16 - 1) * var14;
            float var11 = var1 + (float)var16 * var14;
            float var12 = var2 + var4 - 3.0F - var5[var16 - 1] / var6 * (var4 - 6.0F);
            float var13 = var2 + var4 - 3.0F - var5[var16] / var6 * (var4 - 6.0F);
            GuiDrawing.drawRoundedRect(
               var17, Math.min(var12, var13), Math.max(1.4F, var11 - var17), Math.max(1.6F, Math.abs(var13 - var12) + 1.2F), 0.6F, var15
            );
         }
      }
   }
}
