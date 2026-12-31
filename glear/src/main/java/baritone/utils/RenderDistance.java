package baritone.utils;

public final class RenderDistance {
   public static final double MAX_DISTANCE = 20.0;
   public static final double FADE_START = 16.0;
   private static final double RADIUS_SQUARED = 400.0;
   private static double centerX;
   private static double centerY;
   private static double centerZ;
   private static double relativeX;
   private static double relativeY;
   private static double relativeZ;
   private static double clipStart;
   private static double clipEnd;
   private static boolean nearFade;

   public static boolean hasNearFade() {
      return nearFade;
   }

   public static float alphaRelative(double var0, double var2, double var4) {
      return alphaDistance(Math.sqrt(squaredDistance(var0 - relativeX, var2 - relativeY, var4 - relativeZ)));
   }

   private RenderDistance() {
   }

   public static boolean clipSegment(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = var6 - var0;
      double sx = var8 - var2;
      double sxx = var10 - var4;
      double sxxx = squaredDistance(var12, sx, sxx);
      if (Double.isFinite(sxxx) && !(sxxx < 1.0E-12)) {
         double sxxxx = var0 - relativeX;
         double sxxxxx = var2 - relativeY;
         double sxxxxxx = var4 - relativeZ;
         double sxxxxxxx = sxxxx * var12 + sxxxxx * sx + sxxxxxx * sxx;
         double sxxxxxxxx = squaredDistance(sxxxx, sxxxxx, sxxxxxx) - 400.0;
         double sxxxxxxxxx = sxxxxxxx * sxxxxxxx - sxxx * sxxxxxxxx;
         if (Double.isFinite(sxxxxxxxxx) && !(sxxxxxxxxx <= 0.0)) {
            double sxxxxxxxxxx = Math.sqrt(sxxxxxxxxx);
            clipStart = Math.max(0.0, (-sxxxxxxx - sxxxxxxxxxx) / sxxx);
            clipEnd = Math.min(1.0, (-sxxxxxxx + sxxxxxxxxxx) / sxxx);
            return clipEnd - clipStart > 1.0E-9;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static double centerX() {
      return centerX;
   }

   public static double clipEnd() {
      return clipEnd;
   }

   public static boolean boxVisible(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var12 = Math.max(Math.max(var0 - centerX, centerX - var6), 0.0);
      double sx = Math.max(Math.max(var2 - centerY, centerY - var8), 0.0);
      double sxx = Math.max(Math.max(var4 - centerZ, centerZ - var10), 0.0);
      return squaredDistance(var12, sx, sxx) < 400.0;
   }

   public static float alphaDistance(double var0) {
      if (Double.isFinite(var0) && !(var0 >= 20.0)) {
         double var2 = 1.0;
         if (var0 > 16.0) {
            double sx = (var0 - 16.0) / 4.0;
            var2 = 1.0 - sx * sx * (3.0 - 2.0 * sx);
         }

         if (nearFade) {
            double sx = Math.clamp((var0 - 0.35) / 1.4, 0.0, 1.0);
            var2 *= sx * sx * (3.0 - 2.0 * sx);
         }

         return (float)var2;
      } else {
         return 0.0F;
      }
   }

   public static double centerY() {
      return centerY;
   }

   public static float alphaAt(double var0, double var2, double var4) {
      return alphaDistance(Math.sqrt(squaredDistance(var0 - centerX, var2 - centerY, var4 - centerZ)));
   }

   private static double squaredDistance(double var0, double var2, double var4) {
      return var0 * var0 + var2 * var2 + var4 * var4;
   }

   public static double clipStart() {
      return clipStart;
   }

   public static double centerZ() {
      return centerZ;
   }

   public static void setFrame(double var0, double var2, double var4, double var6, double var8, double var10) {
      centerX = var0;
      centerY = var2;
      centerZ = var4;
      relativeX = var0 - var6;
      relativeY = var2 - var8;
      relativeZ = var4 - var10;
      nearFade = false;
   }

   public static void setNearFade(boolean var0) {
      nearFade = var0;
   }
}
