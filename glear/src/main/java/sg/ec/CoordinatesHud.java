package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class CoordinatesHud extends HudElement {
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::и;
   private static final String З诶2 = new String("Coordinates");
   private static final float З诶6 = 41.0F;
   private static final float З诶8 = 92.0F;
   private static final float З诶ю = 100.0F;
   private static final float З诶м = 100.0F;
   private static final String З诶ь = new String("Координаты");
   private static final String З诶и = new String("$");
   private static final float З诶е = 16.0F;
   private static final float З诶М = 28.0F;
   private static final float З诶ч = 14.0F;
   private static final float З诶п = 33.0F;
   private static final float З诶Ы = 35.0F;
   private static final float З诶诶 = 12.0F;
   private static final String З诶Б = new String("$");
   private static final float З诶西 = 10.0F;
   private static final float З诶К = 7.0F;
   private static final float З诶弟 = 18.0F;
   private static final float З诶О = 8.0F;

   public void и(HudRenderEvent var1) {
      if (!DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected(З诶ь)) {
         this.п(0.0F);
         this.О(0.0F);
      } else {
         String var2 = "XYZ: " + (int)MC.player.getX() + ", " + (int)MC.player.getY() + ", " + (int)MC.player.getZ();
         float sx = SdfFonts.icons().getRenderer().getWidth(З诶и, 16.0F, 0.0F);
         float sxx = 28.0F + sx + SdfFonts.medium().getRenderer().getWidth(var2, 14.0F, 0.0F);
         this.п(sxx);
         this.О(33.0F);
         float sxxx = this.method_435__float();
         float sxxxx = this.method_41c__float();
         this.зШ();
         GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());

         try {
            GuiDrawing.drawThemedPanel(sxxx, sxxxx - 1.0F, sxx, 35.0F, 12.0F);
            GuiDrawing.drawText(SdfFonts.icons(), З诶Б, sxxx + 10.0F, sxxxx + 7.0F, 16, ThemePanels.getAccentColor(3));
            GuiDrawing.drawText(SdfFonts.medium(), var2, sxxx + 18.0F + sx, sxxxx + 8.0F, 14, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
            this.зЯ();
         }
      }
   }

   public CoordinatesHud() {
      super(З诶2, 41.0F, 92.0F, 100.0F, 100.0F);
   }
}
