package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class FloatEasings {
   public static final double BACK_OVERSHOOT = 1.70158;
   public static final double НЗ = 0.0;
   public static final double НН = 0.0;
   public static final double НЩ = 0.0;
   public static final double На = 0.0;
   public static final FloatEasings.Function SINE_IN = var0 -> (float)(1.0 - Math.cos((double)var0 * Math.PI / 2.0));
   public static final FloatEasings.Function SINE_OUT = var0 -> (float)Math.sin((double)var0 * Math.PI / 2.0);
   public static final FloatEasings.Function SINE_IN_OUT = var0 -> (float)(-(Math.cos(Math.PI * (double)var0) - 1.0) / 2.0);
   public static final FloatEasings.Function CIRC_IN = var0 -> (float)(1.0 - Math.sqrt(1.0 - Math.pow((double)var0, 2.0)));
   public static final FloatEasings.Function CIRC_OUT = var0 -> (float)Math.sqrt(1.0 - Math.pow((double)var0 - 1.0, 2.0));
   public static final FloatEasings.Function CIRC_IN_OUT = var0 -> (float)(
         (double)var0 < 0.5
            ? (1.0 - Math.sqrt(1.0 - Math.pow(2.0 * (double)var0, 2.0))) / 2.0
            : (Math.sqrt(1.0 - Math.pow(-2.0 * (double)var0 + 2.0, 2.0)) + 1.0) / 2.0
      );
   public static final FloatEasings.Function ELASTIC_IN = var0 -> (double)var0 != 0.0 && (double)var0 != 1.0
         ? (float)(Math.pow(-2.0, 10.0 * (double)var0 - 10.0) * Math.sin(((double)var0 * 10.0 - 10.75) * (Math.PI * 2.0 / 3.0)))
         : var0;
   public static final FloatEasings.Function ELASTIC_OUT = var0 -> (double)var0 != 0.0 && (double)var0 != 1.0
         ? (float)(Math.pow(2.0, -10.0 * (double)var0) * Math.sin(((double)var0 * 10.0 - 0.75) * (Math.PI * 2.0 / 3.0)) + 1.0)
         : var0;
   public static final FloatEasings.Function ELASTIC_IN_OUT = var0 -> (double)var0 != 0.0 && (double)var0 != 1.0
         ? (float)(
            (double)var0 < 0.5
               ? -(Math.pow(2.0, 20.0 * (double)var0 - 10.0) * Math.sin((20.0 * (double)var0 - 11.125) * (Math.PI * 4.0 / 9.0))) / 2.0
               : Math.pow(2.0, -20.0 * (double)var0 + 10.0) * Math.sin((20.0 * (double)var0 - 11.125) * (Math.PI * 4.0 / 9.0)) / 2.0 + 1.0
         )
         : var0;
   public static final FloatEasings.Function EXPO_IN = var0 -> (double)var0 != 0.0 ? (float)Math.pow(2.0, 10.0 * (double)var0 - 10.0) : var0;
   public static final FloatEasings.Function EXPO_OUT = var0 -> (double)var0 != 1.0 ? (float)(1.0 - Math.pow(2.0, -10.0 * (double)var0)) : var0;
   public static final FloatEasings.Function EXPO_IN_OUT = var0 -> (double)var0 != 0.0 && (double)var0 != 1.0
         ? (float)((double)var0 < 0.5 ? Math.pow(2.0, 20.0 * (double)var0 - 10.0) / 2.0 : (2.0 - Math.pow(2.0, -20.0 * (double)var0 + 10.0)) / 2.0)
         : var0;
   public static final FloatEasings.Function BACK_IN = var0 -> (float)(2.70158 * Math.pow((double)var0, 3.0) - 1.70158 * Math.pow((double)var0, 2.0));
   public static final FloatEasings.Function BACK_OUT = var0 -> (float)(
         1.0 + 2.70158 * Math.pow((double)var0 - 1.0, 3.0) + 1.70158 * Math.pow((double)var0 - 1.0, 2.0)
      );
   public static final FloatEasings.Function LINEAR = var0 -> var0;
   public static final FloatEasings.Function BACK_IN_OUT = var0 -> (float)(
         (double)var0 < 0.5
            ? Math.pow(2.0 * (double)var0, 2.0) * (7.189819 * (double)var0 - 2.5949095) / 2.0
            : (Math.pow(2.0 * (double)var0 - 2.0, 2.0) * (3.5949095 * ((double)var0 * 2.0 - 2.0) + 2.5949095) + 2.0) / 2.0
      );
   public static final FloatEasings.Function BOUNCE_OUT = var0 -> {
      float var1 = 7.5625F;
      float sx = 2.75F;
      if ((double)var0 < 1.0 / (double)sx) {
         return (float)((double)var1 * Math.pow((double)var0, 2.0));
      } else {
         return (double)var0 < 2.0 / (double)sx
            ? (float)((double)var1 * Math.pow((double)var0 - 1.5 / (double)sx, 2.0) + 0.75)
            : (float)(
               (double)var0 < 2.5 / (double)sx
                  ? (double)var1 * Math.pow((double)var0 - 2.25 / (double)sx, 2.0) + 0.9375
                  : (double)var1 * Math.pow((double)var0 - 2.625 / (double)sx, 2.0) + 0.984375
            );
      }
   };
   public static final FloatEasings.Function BOUNCE_IN = var0 -> (float)(1.0 - (double)BOUNCE_OUT.Б0((float)(1.0 - (double)var0)));
   public static final FloatEasings.Function BOUNCE_IN_OUT = var0 -> (float)(
         (double)var0 < 0.5
            ? (1.0 - (double)BOUNCE_OUT.Б0((float)(1.0 - 2.0 * (double)var0))) / 2.0
            : (1.0 + (double)BOUNCE_OUT.Б0((float)(2.0 * (double)var0 - 1.0))) / 2.0
      );
   public static final FloatEasings.Function QUINT_IN_OUT = var0 -> (double)var0 < 0.5
         ? 16.0F * var0 * var0 * var0 * var0 * var0
         : (float)(1.0 - Math.pow((double)(-2.0F * var0 + 2.0F), 5.0) / 2.0);
   public static final FloatEasings.Function CUBIC_IN_OUT = var0 -> (float)(
         (double)var0 < 0.5
            ? 4.0 * (double)var0 * (double)var0 * (double)var0
            : ((double)var0 - 1.0) * (2.0 * (double)var0 - 2.0) * (2.0 * (double)var0 - 2.0) + 1.0
      );
   private static final double ЗВъ = 0.5;
   private static final double ЗВЛ = 4.0;
   private static final double ЗВO = 2.0;
   private static final double ЗВТ = 2.0;
   private static final double ЗВЧ = 2.0;
   private static final double ЗВв = 2.0;
   private static final double ЗВж = 0.5;
   private static final float ЗВщ = 16.0F;
   private static final float ЗВ7 = -2.0F;
   private static final double ЗВl = 5.0;
   private static final double ЗВо = 2.0;
   private static final double ЗВЪ = 0.5;
   private static final double ЗВй = 2.0;
   private static final double ЗВЯ = 2.0;
   private static final double ЗВЦ = 2.0;
   private static final double ЗВ4 = 2.0;
   private static final float ЗВя = 7.5625F;
   private static final float ЗВ5 = 2.75F;
   private static final double ЗВэ = 2.0;
   private static final double ЗВ2 = 2.0;
   private static final double ЗВ6 = 1.5;
   private static final double ЗВ8 = 2.0;
   private static final double ЗВю = 0.75;
   private static final double ЗВм = 2.5;
   private static final double ЗВь = 2.25;
   private static final double ЗВи = 2.0;
   private static final double ЗВе = 0.9375;
   private static final double ЗВМ = 2.625;
   private static final double ЗВч = 2.0;
   private static final double ЗВп = 0.984375;
   private static final double ЗВЫ = 0.5;
   private static final double ЗВ诶 = 2.0;
   private static final double ЗВБ = 2.0;
   private static final double ЗВ西 = 7.189819;
   private static final double ЗВК = 2.5949095;
   private static final double ЗВ弟 = 2.0;
   private static final double ЗВО = 2.0;
   private static final double ЗВВ = 2.0;
   private static final double ЗВЬ = 2.0;
   private static final double ЗВУ = 3.5949095;
   private static final double ЗВб = 2.0;
   private static final double ЗВС = 2.0;
   private static final double ЗВд = 2.5949095;
   private static final double ЗВИ = 2.0;
   private static final double ЗВ9 = 2.0;
   private static final double ЗВк = 2.70158;
   private static final double ЗВ3 = 3.0;
   private static final double ЗВ衣 = 1.70158;
   private static final double ЗВХ = 2.0;
   private static final double ЗВ1 = 2.70158;
   private static final double ЗВн = 3.0;
   private static final double ЗВ_ = 1.70158;
   private static final double ЗВ0 = 2.0;
   private static final double ЗВу = 0.5;
   private static final double ЗВI = 2.0;
   private static final double ЗВы = 20.0;
   private static final double ЗВш = 10.0;
   private static final double ЗВц = 2.0;
   private static final double ЗЬЕ = 2.0;
   private static final double ЗЬЗ = 2.0;
   private static final double ЗЬН = -20.0;
   private static final double ЗЬЩ = 10.0;
   private static final double ЗЬа = 2.0;
   private static final double ЗЬс = 2.0;
   private static final double ЗЬх = -10.0;
   private static final double ЗЬ必 = 2.0;
   private static final double ЗЬП = 10.0;
   private static final double ЗЬф = 10.0;
   private static final double ЗЬл = 0.5;
   private static final double ЗЬД = 2.0;
   private static final double ЗЬШ = 20.0;
   private static final double ЗЬР = 10.0;
   private static final double ЗЬз = 20.0;
   private static final double ЗЬр = 11.125;
   private static final double ЗЬГ = Math.PI * 4.0 / 9.0;
   private static final double ЗЬт = 2.0;
   private static final double ЗЬА = 2.0;
   private static final double ЗЬг = -20.0;
   private static final double ЗЬЖ = 10.0;
   private static final double ЗЬЭ = 20.0;
   private static final double ЗЬЙ = 11.125;
   private static final double ЗЬФ = Math.PI * 4.0 / 9.0;
   private static final double ЗЬЮ = 2.0;
   private static final double ЗЬъ = 2.0;
   private static final double ЗЬЛ = -10.0;
   private static final double ЗЬO = 10.0;
   private static final double ЗЬТ = 0.75;
   private static final double ЗЬЧ = Math.PI * 2.0 / 3.0;
   private static final double ЗЬв = -2.0;
   private static final double ЗЬж = 10.0;
   private static final double ЗЬщ = 10.0;
   private static final double ЗЬ7 = 10.0;
   private static final double ЗЬl = 10.75;
   private static final double ЗЬо = Math.PI * 2.0 / 3.0;
   private static final double ЗЬЪ = 0.5;
   private static final double ЗЬй = 2.0;
   private static final double ЗЬЯ = 2.0;
   private static final double ЗЬЦ = 2.0;
   private static final double ЗЬ4 = -2.0;
   private static final double ЗЬя = 2.0;
   private static final double ЗЬ5 = 2.0;
   private static final double ЗЬэ = 2.0;
   private static final double ЗЬ2 = 2.0;
   private static final double ЗЬ6 = 2.0;
   private static final double ЗЬ8 = Math.PI;
   private static final double ЗЬю = 2.0;
   private static final double ЗЬм = Math.PI;
   private static final double ЗЬь = 2.0;
   private static final double ЗЬи = Math.PI;
   private static final double ЗЬе = 2.0;

   @FunctionalInterface
   public interface Function {
      float Б0(float var1);
   }
}
