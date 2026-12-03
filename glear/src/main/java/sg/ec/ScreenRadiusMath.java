package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class ScreenRadiusMath {
   private static final double 西6 = 0.5;
   private static final float 西8 = 179.9F;
   private static final double 西ю = 0.5;
   private static final double 西м = 0.5;
   private static final double 西ь = 4.0;
   private static final double 西и = 0.5;
   private static final double 西е = 0.5;

   public static boolean contains(double x, double y, int width, int height, double radius) {
      double dx = x - (double)width * 0.5;
      double dy = y - (double)height * 0.5;
      return radius > 0.0 && dx * dx + dy * dy <= radius * radius;
   }

   private ScreenRadiusMath() {
   }

   public static float projectRadius(int width, int height, float scale, float fieldOfView) {
      double radius = (double)height * 0.5 * (double)Math.abs(scale) * Math.tan(Math.toRadians((double)Math.clamp(fieldOfView, 1.0F, 179.9F) * 0.5));
      return (float)Math.min(radius, Math.hypot((double)width, (double)height) * 0.5 + 4.0);
   }
}
