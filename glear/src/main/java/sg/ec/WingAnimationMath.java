package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;

public final class WingAnimationMath {
   private static final float Зеl = (float) (Math.PI / 180.0);
   private static final double Зео = 360.0;
   private static final double ЗеЪ = 2.0;
   private static final double Зей = 2.0;
   private static final float ЗеЯ = (float) Math.PI;
   private static final float ЗеЦ = (float) (180.0 / Math.PI);

   public static float lerpClamped(float start, float end, float delta) {
      return delta <= 0.0F ? start : (delta >= 1.0F ? end : start + (end - start) * delta);
   }

   public static float easeInOutSine(float progress) {
      return -(Mth.cos((double)((float) Math.PI * progress)) - 1.0F) / 2.0F;
   }

   public static float radiansToDegrees(float radians) {
      return radians * (float) (180.0 / Math.PI);
   }

   public static double lerpAngle(double start, double end, double delta) {
      return start + delta * shortestDelta(start, end, 360.0);
   }

   public static double wrapModulo(double value, double period) {
      return (value % period + period) % period;
   }

   private WingAnimationMath() {
   }

   public static float degreesToRadians(float degrees) {
      return degrees * (float) (Math.PI / 180.0);
   }

   private static double shortestDelta(double start, double end, double period) {
      return wrapModulo(end - start + period / 2.0, period) - period / 2.0;
   }
}
