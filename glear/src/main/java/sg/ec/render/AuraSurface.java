package sg.ec.render;

import java.util.function.IntToDoubleFunction;

/** Finds the nearest support's visible top; NaN means there is no ground. */
final class AuraSurface {
   static final double HEIGHT = 0.002;
   private static final double SURFACE_EPSILON = 0.0001;
   // Snow's visible shape is one layer higher than its collision, including layer 1 (empty collision).
   private static final double MAX_COVERING_INSET = 1.0 / 8.0;
   private static final IntToDoubleFunction NO_COVERING = y -> Double.NaN;

   private AuraSurface() {
   }

   static double renderY(double feetY, int minY, int maxY, IntToDoubleFunction collisionTop, double lastY) {
      return renderY(feetY, minY, maxY, collisionTop, NO_COVERING, lastY);
   }

   // Keep the takeoff plane across a gap, but never leave it above a falling player
   // or project onto a distant ravine floor. A normal jump fits inside two blocks.
   static double renderY(
      double feetY, int minY, int maxY, IntToDoubleFunction collisionTop, IntToDoubleFunction coveringTop, double lastY
   ) {
      if (!Double.isFinite(feetY)) return Double.NaN;
      double lowest = feetY - 2.0;
      // Include taller collision shapes (e.g. fences) rooted below the search window.
      int firstBlock = Math.max(minY, (int)Math.floor(lowest - 2.0));
      double ground = findY(feetY, firstBlock, maxY, collisionTop, coveringTop);
      if (ground >= lowest) return ground;
      double anchor = Double.isFinite(lastY) ? lastY : feetY - 1.0;
      return Math.clamp(anchor, lowest, feetY);
   }

   static double findY(double feetY, int minY, int maxY, IntToDoubleFunction collisionTop) {
      return findY(feetY, minY, maxY, collisionTop, NO_COVERING);
   }

   /** Both columns return absolute tops at the player's XZ; coveringTop excludes non-occluding outlines (plants). */
   static double findY(
      double feetY, int minY, int maxY, IntToDoubleFunction collisionTop, IntToDoubleFunction coveringTop
   ) {
      if (!Double.isFinite(feetY) || feetY < minY || maxY < minY) return Double.NaN;
      int startY = (int)Math.min(Math.floor(feetY + SURFACE_EPSILON), maxY);
      for (int blockY = startY; blockY >= minY; blockY--) {
         double top = collisionTop.applyAsDouble(blockY);
         // Never use the snow allowance to climb a collision above the feet (walls/ceilings).
         if (Double.isFinite(top) && top > feetY + SURFACE_EPSILON) continue;
         double covering = coveringTop.applyAsDouble(blockY);
         double support = Double.isFinite(top) ? top : blockY;
         if (Double.isFinite(covering) && support <= feetY + SURFACE_EPSILON && support >= minY
            && covering >= support && covering <= support + MAX_COVERING_INSET + SURFACE_EPSILON) {
            return covering;
         }
         if (Double.isFinite(top) && top >= minY) return top;
      }
      return Double.NaN;
   }
}
