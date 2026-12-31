package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class AngleStatisticsMath {
   private static final double ANGLE_PERIOD = 360.0;
   private static final double HALF_PERIOD = 180.0;
   private static final double UPPER_WRAP_PERIOD = 360.0;
   private static final double LOWER_BOUND = -180.0;
   private static final double LOWER_WRAP_PERIOD = 360.0;
   private static final double NEGATIVE_SIGN = -1.0;
   private static final double ERF_P = 0.3275911;
   private static final double ERF_A5 = 1.061405429;
   private static final double ERF_A4_MAGNITUDE = 1.453152027;
   private static final double ERF_A3 = 1.421413741;
   private static final double ERF_A2_MAGNITUDE = 0.284496736;
   private static final double ERF_A1 = 0.254829592;

   static double sigmoid(double value) {
      return 1.0 / (1.0 + Math.exp(-value));
   }

   public static double[] directionAngles(double x, double y, double z) {
      double azimuthDegrees = Math.toDegrees(Math.atan2(z, x));
      double horizontalDistance = Math.sqrt(x * x + z * z);
      double elevationDegrees = Math.toDegrees(Math.atan2(y, horizontalDistance));
      return new double[]{azimuthDegrees, elevationDegrees};
   }

   private AngleStatisticsMath() {
   }

   public static double clamp(double value, double minimum, double maximum) {
      return value < minimum ? minimum : (value > maximum ? maximum : value);
   }

   public static double wrapDegrees(double degrees) {
      degrees %= 360.0;
      if (degrees >= 180.0) {
         degrees -= 360.0;
      }

      if (degrees < -180.0) {
         degrees += 360.0;
      }

      return degrees;
   }

   static double erf(double value) {
      double sign = value < 0.0 ? -1.0 : 1.0;
      value = Math.abs(value);
      double t = 1.0 / (1.0 + 0.3275911 * value);
      double approximation = 1.0 - ((((1.061405429 * t - 1.453152027) * t + 1.421413741) * t - 0.284496736) * t + 0.254829592) * t * Math.exp(-value * value);
      return sign * approximation;
   }
}
