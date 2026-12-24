package sg.ec.render;

import java.util.function.IntToDoubleFunction;

/** Finds the nearest collision top below the feet; NaN means there is no ground. */
final class AuraSurface {
   static final double HEIGHT = 0.035;
   private static final double SURFACE_EPSILON = 0.0001;

   private AuraSurface() {
   }

   // Keep the takeoff plane across a gap, but never leave it above a falling player
   // or project onto a distant ravine floor. A normal jump fits inside two blocks.
   static double renderY(double feetY, int minY, int maxY, IntToDoubleFunction collisionTop, double lastY) {
      if (!Double.isFinite(feetY)) return Double.NaN;
      double lowest = feetY - 2.0;
      // Include taller collision shapes (e.g. fences) rooted below the search window.
      int firstBlock = Math.max(minY, (int)Math.floor(lowest - 2.0));
      double ground = findY(feetY, firstBlock, maxY, collisionTop);
      if (ground >= lowest) return ground;
      double anchor = Double.isFinite(lastY) ? lastY : feetY - 1.0;
      return Math.clamp(anchor, lowest, feetY);
   }

   /** The column returns each block's absolute collision top at the player's XZ. */
   static double findY(double feetY, int minY, int maxY, IntToDoubleFunction collisionTop) {
      if (!Double.isFinite(feetY) || feetY < minY || maxY < minY) return Double.NaN;
      int startY = (int)Math.min(Math.floor(feetY + SURFACE_EPSILON), maxY);
      for (int blockY = startY; blockY >= minY; blockY--) {
         double top = collisionTop.applyAsDouble(blockY);
         if (Double.isFinite(top) && top <= feetY + SURFACE_EPSILON && top >= minY) return top;
      }
      return Double.NaN;
   }
}
