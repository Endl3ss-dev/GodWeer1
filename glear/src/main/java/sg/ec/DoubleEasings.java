package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class DoubleEasings {
   public static final double BACK_OVERSHOOT = 1.70158;
   public static final double Щ必 = 0.0;
   public static final double ЩП = 0.0;
   public static final double Щф = 0.0;
   public static final double Щл = 0.0;
   private static final String НХн = new String("This is a utility class and cannot be instantiated");
   public static final EasingFunction LINEAR = var0 -> var0;
   public static final EasingFunction QUAD_IN = powerIn(2);
   public static final EasingFunction QUAD_OUT = powerOut(2);
   public static final EasingFunction QUAD_IN_OUT = powerInOut(2.0);
   public static final EasingFunction CUBIC_IN = powerIn(3);
   public static final EasingFunction CUBIC_OUT = powerOut(3);
   public static final EasingFunction CUBIC_IN_OUT = powerInOut(3.0);
   public static final EasingFunction QUART_IN = powerIn(4);
   public static final EasingFunction QUART_OUT = powerOut(4);
   public static final EasingFunction QUART_IN_OUT = powerInOut(4.0);
   public static final EasingFunction QUINT_IN = powerIn(5);
   public static final EasingFunction QUINT_OUT = powerOut(5);
   public static final EasingFunction QUINT_IN_OUT = powerInOut(5.0);
   public static final EasingFunction SINE_IN = var0 -> 1.0 - Math.cos(var0 * Math.PI / 2.0);
   public static final EasingFunction SINE_OUT = var0 -> Math.sin(var0 * Math.PI / 2.0);
   public static final EasingFunction SINE_IN_OUT = var0 -> -(Math.cos(Math.PI * var0) - 1.0) / 2.0;
   public static final EasingFunction CIRC_IN = var0 -> 1.0 - Math.sqrt(1.0 - Math.pow(var0, 2.0));
   public static final EasingFunction CIRC_OUT = var0 -> Math.sqrt(1.0 - Math.pow(var0 - 1.0, 2.0));
   public static final EasingFunction CIRC_IN_OUT = var0 -> var0 < 0.5
         ? (1.0 - Math.sqrt(1.0 - Math.pow(2.0 * var0, 2.0))) / 2.0
         : (Math.sqrt(1.0 - Math.pow(-2.0 * var0 + 2.0, 2.0)) + 1.0) / 2.0;
   public static final EasingFunction ELASTIC_IN = var0 -> var0 != 0.0 && var0 != 1.0
         ? Math.pow(-2.0, 10.0 * var0 - 10.0) * Math.sin((var0 * 10.0 - 10.75) * (Math.PI * 2.0 / 3.0))
         : var0;
   public static final EasingFunction ELASTIC_OUT = var0 -> var0 != 0.0 && var0 != 1.0
         ? Math.pow(2.0, -10.0 * var0) * Math.sin((var0 * 10.0 - 0.75) * (Math.PI * 2.0 / 3.0)) + 1.0
         : var0;
   public static final EasingFunction ELASTIC_IN_OUT = var0 -> {
      if (var0 != 0.0 && var0 != 1.0) {
         return var0 < 0.5
            ? -(Math.pow(2.0, 20.0 * var0 - 10.0) * Math.sin((20.0 * var0 - 11.125) * (Math.PI * 4.0 / 9.0))) / 2.0
            : Math.pow(2.0, -20.0 * var0 + 10.0) * Math.sin((20.0 * var0 - 11.125) * (Math.PI * 4.0 / 9.0)) / 2.0 + 1.0;
      } else {
         return var0;
      }
   };
   public static final EasingFunction EXPO_IN = var0 -> var0 != 0.0 ? Math.pow(2.0, 10.0 * var0 - 10.0) : var0;
   public static final EasingFunction EXPO_OUT = var0 -> var0 != 1.0 ? 1.0 - Math.pow(2.0, -10.0 * var0) : var0;
   public static final EasingFunction EXPO_IN_OUT = var0 -> {
      if (var0 != 0.0 && var0 != 1.0) {
         return var0 < 0.5 ? Math.pow(2.0, 20.0 * var0 - 10.0) / 2.0 : (2.0 - Math.pow(2.0, -20.0 * var0 + 10.0)) / 2.0;
      } else {
         return var0;
      }
   };
   public static final EasingFunction BACK_IN = var0 -> 2.70158 * Math.pow(var0, 3.0) - 1.70158 * Math.pow(var0, 2.0);
   public static final EasingFunction BACK_OUT = var0 -> 1.0 + 2.70158 * Math.pow(var0 - 1.0, 3.0) + 1.70158 * Math.pow(var0 - 1.0, 2.0);
   public static final EasingFunction BACK_IN_OUT = var0 -> var0 < 0.5
         ? Math.pow(2.0 * var0, 2.0) * (7.189819 * var0 - 2.5949095) / 2.0
         : (Math.pow(2.0 * var0 - 2.0, 2.0) * (3.5949095 * (var0 * 2.0 - 2.0) + 2.5949095) + 2.0) / 2.0;
   public static final EasingFunction BOUNCE_OUT = var0 -> {
      double var2 = 7.5625;
      double var4 = 2.75;
      if (var0 < 1.0 / var4) {
         return var2 * Math.pow(var0, 2.0);
      } else if (var0 < 2.0 / var4) {
         return var2 * Math.pow(var0 - 1.5 / var4, 2.0) + 0.75;
      } else {
         return var0 < 2.5 / var4 ? var2 * Math.pow(var0 - 2.25 / var4, 2.0) + 0.9375 : var2 * Math.pow(var0 - 2.625 / var4, 2.0) + 0.984375;
      }
   };
   public static final EasingFunction BOUNCE_IN = var0 -> 1.0 - BOUNCE_OUT.к(1.0 - var0);
   public static final EasingFunction BOUNCE_IN_OUT = var0 -> var0 < 0.5
         ? (1.0 - BOUNCE_OUT.к(1.0 - 2.0 * var0)) / 2.0
         : (1.0 + BOUNCE_OUT.к(2.0 * var0 - 1.0)) / 2.0;
   private static final double НХ_ = 0.5;
   private static final double НХ0 = 2.0;
   private static final double НХу = -2.0;
   private static final double НХI = 2.0;
   private static final double НХы = 2.0;
   private static final double НХш = 0.5;
   private static final double НХц = 2.0;
   private static final double Н1Е = 2.0;
   private static final double Н1З = 2.0;
   private static final double Н1Н = 2.0;
   private static final double Н1Щ = 7.5625;
   private static final double Н1а = 2.75;
   private static final double Н1с = 2.0;
   private static final double Н1х = 2.0;
   private static final double Н1必 = 1.5;
   private static final double Н1П = 2.0;
   private static final double Н1ф = 0.75;
   private static final double Н1л = 2.5;
   private static final double Н1Д = 2.25;
   private static final double Н1Ш = 2.0;
   private static final double Н1Р = 0.9375;
   private static final double Н1з = 2.625;
   private static final double Н1р = 2.0;
   private static final double Н1Г = 0.984375;
   private static final double Н1т = 0.5;
   private static final double Н1А = 2.0;
   private static final double Н1г = 2.0;
   private static final double Н1Ж = 7.189819;
   private static final double Н1Э = 2.5949095;
   private static final double Н1Й = 2.0;
   private static final double Н1Ф = 2.0;
   private static final double Н1Ю = 2.0;
   private static final double Н1ъ = 2.0;
   private static final double Н1Л = 3.5949095;
   private static final double Н1O = 2.0;
   private static final double Н1Т = 2.0;
   private static final double Н1Ч = 2.5949095;
   private static final double Н1в = 2.0;
   private static final double Н1ж = 2.0;
   private static final double Н1щ = 2.70158;
   private static final double Н17 = 3.0;
   private static final double Н1l = 1.70158;
   private static final double Н1о = 2.0;
   private static final double Н1Ъ = 2.70158;
   private static final double Н1й = 3.0;
   private static final double Н1Я = 1.70158;
   private static final double Н1Ц = 2.0;
   private static final double Н14 = 0.5;
   private static final double Н1я = 2.0;
   private static final double Н15 = 20.0;
   private static final double Н1э = 10.0;
   private static final double Н12 = 2.0;
   private static final double Н16 = 2.0;
   private static final double Н18 = 2.0;
   private static final double Н1ю = -20.0;
   private static final double Н1м = 10.0;
   private static final double Н1ь = 2.0;
   private static final double Н1и = 2.0;
   private static final double Н1е = -10.0;
   private static final double Н1М = 2.0;
   private static final double Н1ч = 10.0;
   private static final double Н1п = 10.0;
   private static final double Н1Ы = 0.5;
   private static final double Н1诶 = 2.0;
   private static final double Н1Б = 20.0;
   private static final double Н1西 = 10.0;
   private static final double Н1К = 20.0;
   private static final double Н1弟 = 11.125;
   private static final double Н1О = Math.PI * 4.0 / 9.0;
   private static final double Н1В = 2.0;
   private static final double Н1Ь = 2.0;
   private static final double Н1У = -20.0;
   private static final double Н1б = 10.0;
   private static final double Н1С = 20.0;
   private static final double Н1д = 11.125;
   private static final double Н1И = Math.PI * 4.0 / 9.0;
   private static final double Н19 = 2.0;
   private static final double Н1к = 2.0;
   private static final double Н13 = -10.0;
   private static final double Н1衣 = 10.0;
   private static final double Н1Х = 0.75;
   private static final double Н11 = Math.PI * 2.0 / 3.0;
   private static final double Н1н = -2.0;
   private static final double Н1_ = 10.0;
   private static final double Н10 = 10.0;
   private static final double Н1у = 10.0;
   private static final double Н1I = 10.75;
   private static final double Н1ы = Math.PI * 2.0 / 3.0;
   private static final double Н1ш = 0.5;
   private static final double Н1ц = 2.0;
   private static final double НнЕ = 2.0;
   private static final double НнЗ = 2.0;
   private static final double НнН = -2.0;
   private static final double НнЩ = 2.0;
   private static final double Нна = 2.0;
   private static final double Ннс = 2.0;
   private static final double Ннх = 2.0;
   private static final double Нн必 = 2.0;
   private static final double НнП = Math.PI;
   private static final double Ннф = 2.0;
   private static final double Ннл = Math.PI;
   private static final double НнД = 2.0;
   private static final double НнШ = Math.PI;
   private static final double НнР = 2.0;
   private static final double Ннз = 2.0;
   private static final double Ннр = 3.0;
   private static final double НнГ = 4.0;
   private static final double Ннт = 5.0;

   public static EasingFunction powerOut(double exponent) {
      return var2 -> 1.0 - Math.pow(1.0 - var2, exponent);
   }

   public static EasingFunction powerIn(int exponent) {
      return powerIn((double)exponent);
   }

   public static EasingFunction powerInOut(double exponent) {
      return var2 -> var2 < 0.5 ? Math.pow(2.0, exponent - 1.0) * Math.pow(var2, exponent) : 1.0 - Math.pow(-2.0 * var2 + 2.0, exponent) / 2.0;
   }

   public static EasingFunction powerIn(double exponent) {
      return var2 -> Math.pow(var2, exponent);
   }

   public static EasingFunction powerOut(int exponent) {
      return powerOut((double)exponent);
   }

   private DoubleEasings() {
      throw new UnsupportedOperationException(НХн);
   }
}
