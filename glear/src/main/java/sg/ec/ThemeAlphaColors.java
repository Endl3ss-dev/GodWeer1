package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class ThemeAlphaColors {
   private static final double ЗОЛ = 255.0;
   private static final double ЗОO = 255.0;

   public static int text(double alpha) {
      return ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.TEXT), (float)(alpha / 255.0));
   }

   public static int outline(double alpha) {
      return ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.OUTLINE), (float)(alpha / 255.0));
   }

   private ThemeAlphaColors() {
   }
}
