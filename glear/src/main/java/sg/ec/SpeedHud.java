package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class SpeedHud extends HudElement {
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::必ъ;
   private static final String ЗъТ = new String("Speed");
   private static final float ЗъЧ = 40.0F;
   private static final float Зъв = 133.0F;
   private static final float Зъж = 100.0F;
   private static final float Зъщ = 100.0F;
   private static final String Зъ7 = new String("Скорость");
   private static final String Зъl = new String("c");
   private static final float Зъо = 16.0F;
   private static final float ЗъЪ = 28.0F;
   private static final float Зъй = 14.0F;
   private static final float ЗъЯ = 33.0F;
   private static final float ЗъЦ = 35.0F;
   private static final float Зъ4 = 12.0F;
   private static final String Зъя = new String("c");
   private static final float Зъ5 = 10.0F;
   private static final float Зъэ = 8.0F;
   private static final float Зъ2 = 18.0F;
   private static final float Зъ6 = 8.0F;

   public void 必ъ(HudRenderEvent var1) {
      if (!DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected(Зъ7)) {
         this.п(0.0F);
         this.О(0.0F);
      } else {
         String var2 = ClientDisplayInfo.getSpeedText() + " BPS";
         float sx = SdfFonts.icons().getRenderer().getWidth(Зъl, 16.0F, 0.0F);
         float sxx = 28.0F + sx + SdfFonts.medium().getRenderer().getWidth(var2, 14.0F, 0.0F);
         this.п(sxx);
         this.О(33.0F);
         float sxxx = this.method_435__float();
         float sxxxx = this.method_41c__float();
         this.зШ();
         GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());

         try {
            GuiDrawing.drawThemedPanel(sxxx, sxxxx - 1.0F, sxx, 35.0F, 12.0F);
            GuiDrawing.drawText(SdfFonts.icons(), Зъя, sxxx + 10.0F, sxxxx + 8.0F, 16, ThemePanels.getAccentColor(11));
            GuiDrawing.drawText(SdfFonts.medium(), var2, sxxx + 18.0F + sx, sxxxx + 8.0F, 14, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
            this.зЯ();
         }
      }
   }

   public SpeedHud() {
      super(ЗъТ, 40.0F, 133.0F, 100.0F, 100.0F);
   }
}
