package sg.ec.render;

import java.util.function.IntToDoubleFunction;

/** Collision/visible-column fixtures, without starting Minecraft. */
public final class AuraSurfaceHarness {
   private static int checks;

   public static void main(String[] args) {
      IntToDoubleFunction fullBlock = y -> y == 63 ? 64.0 : Double.NEGATIVE_INFINITY;
      for (double feetY : new double[]{64.0, 64.1, 64.75, 65.25, 64.9, 64.0}) {
         near(AuraSurface.findY(feetY, -64, 319, fullBlock), 64.0, "ground stays put during jump and landing");
      }
      near(AuraSurface.findY(64.0, -64, 319, y -> y == 63 ? 63.5 : Double.NEGATIVE_INFINITY), 63.5, "bottom slab collision top");
      near(AuraSurface.findY(64.0, -64, 319, fullBlock), 64.0, "top slab collision top");
      near(AuraSurface.findY(65.0, -64, 319, y -> y == 63 ? 64.5 : Double.NEGATIVE_INFINITY), 64.5, "tall collision shape, e.g. fence");
      near(AuraSurface.findY(64.0, -64, 319, y -> y == 63 ? 63.125 : Double.NEGATIVE_INFINITY), 63.125, "thin collision top");
      near(AuraSurface.findY(63.5, -64, 319, fullBlock), Double.NaN, "ignore collision top above feet");
      near(AuraSurface.findY(63.5, -64, 319, y -> y == 63 ? 64.0 : y == 60 ? 61.0 : Double.NEGATIVE_INFINITY), 61.0, "find lower eligible top");
      near(AuraSurface.findY(200.0, -64, 319, fullBlock), 64.0, "no arbitrary projection distance cutoff");
      near(AuraSurface.findY(1000.0, -64, 319, fullBlock), 64.0, "start lookup within build height");
      near(AuraSurface.findY(-63.0, -64, 319, y -> y == -64 ? -63.0 : Double.NEGATIVE_INFINITY), -63.0, "bottom block included");
      near(AuraSurface.findY(64.0, -64, 319, y -> Double.NEGATIVE_INFINITY), Double.NaN, "empty column has no support");
      near(AuraSurface.findY(64.0, -64, 319, y -> Double.NaN), Double.NaN, "invalid collision top ignored");
      near(AuraSurface.findY(-65.0, -64, 319, y -> { throw new AssertionError("queried below world"); }), Double.NaN, "below world has no support");
      near(AuraSurface.findY(Double.NaN, -64, 319, fullBlock), Double.NaN, "invalid player height");
      // At stairs/ledges, XZ selects a different collision column each frame.
      for (double x : new double[]{0.25, 0.75, 1.25}) {
         IntToDoubleFunction column = y -> y == 63 && x < 1.0 ? (x < 0.5 ? 63.5 : 64.0) : Double.NEGATIVE_INFINITY;
         near(AuraSurface.findY(65.0, -64, 319, column), x < 0.5 ? 63.5 : x < 1.0 ? 64.0 : Double.NaN, "XZ follows stairs then leaves ledge");
      }
      IntToDoubleFunction voidColumn = y -> Double.NEGATIVE_INFINITY;
      double anchor = AuraSurface.renderY(64, -64, 319, fullBlock, Double.NaN);
      near(anchor, 64, "takeoff");
      near(AuraSurface.renderY(65.25, -64, 319, voidColumn, anchor), 64, "jump across a void holds the ledge");
      near(AuraSurface.renderY(65, -64, 319, y -> y == 9 ? 10 : Double.NaN, anchor), 64, "ignore distant ravine floor");
      near(AuraSurface.renderY(65, -64, 319, voidColumn, Double.NaN), 64, "enable midair");
      for (int y = 63; y >= -70; y--) {
         anchor = AuraSurface.renderY(y, -64, 319, voidColumn, anchor);
         near(anchor, y, "stay with player even below build limit");
      }
      near(AuraSurface.renderY(65, -64, 319, fullBlock, anchor), 64, "reacquire ground");
      near(AuraSurface.renderY(90, -64, 319, voidColumn, 64), 88, "bounded after teleport");
      near(AuraSurface.renderY(Double.NaN, -64, 319, voidColumn, 64), Double.NaN, "invalid coordinates");
      int[] queried = {0};
      near(AuraSurface.findY(65.0, -64, 319, y -> { queried[0]++; return fullBlock.applyAsDouble(y); }), 64.0, "nearest support");
      if (queried[0] != 3) throw new AssertionError("must stop at the nearest support");

      for (int layers = 1; layers <= 8; layers++) {
         double collisionY = 64 + (layers - 1) / 8.0;
         double visibleY = 64 + layers / 8.0;
         boolean emptyCollision = layers == 1;
         IntToDoubleFunction collision = y -> y == 64 && !emptyCollision ? collisionY : fullBlock.applyAsDouble(y);
         IntToDoubleFunction covering = y -> y == 64 ? visibleY : Double.NEGATIVE_INFINITY;
         for (double feetY : new double[]{collisionY, collisionY + 0.5, collisionY + 1.25, collisionY}) {
            near(AuraSurface.findY(feetY, -64, 319, collision, covering), visibleY, "snow outline stays above collision during jump/landing");
         }
         double takeoff = AuraSurface.renderY(collisionY, -64, 319, collision, covering, Double.NaN);
         near(takeoff, visibleY, "snow takeoff uses visible surface");
         near(AuraSurface.renderY(collisionY + 1.25, -64, 319, voidColumn, voidColumn, takeoff), visibleY, "snow jump over void holds visible plane");
         near(AuraSurface.renderY(collisionY - 1, -64, 319, voidColumn, voidColumn, takeoff), collisionY - 1, "snow anchor follows a fall");
      }
      near(AuraSurface.findY(64.0625, -64, 319, y -> y == 64 ? 64.0625 : fullBlock.applyAsDouble(y),
         y -> y == 64 ? 64.0625 : Double.NaN), 64.0625, "carpet upper surface");
      near(AuraSurface.findY(64, -64, 319, fullBlock, y -> y == 64 ? 64.5 : Double.NaN), 64, "do not climb a non-colliding tall outline");
      near(AuraSurface.findY(64, -64, 319, y -> y == 64 ? 64.0625 : fullBlock.applyAsDouble(y),
         y -> y == 64 ? 64.0625 : Double.NaN), 64, "do not lift onto a collision above feet");
      near(AuraSurface.findY(63.875, -64, 319, fullBlock, fullBlock), Double.NaN, "snow allowance does not admit a solid ceiling");
      near(AuraSurface.findY(64.25, -64, 319, y -> y == 64 ? 64.125 : fullBlock.applyAsDouble(y),
         y -> y == 64 ? 65 : Double.NaN), 64.125, "large outline mismatch does not pull aura through an overhead surface");
      near(AuraSurface.findY(64, -64, 319, fullBlock, y -> Double.NaN), 64, "invalid covering ignored");
      if (!(AuraSurface.HEIGHT > 0 && AuraSurface.HEIGHT <= 0.002)) throw new AssertionError("surface lift must be at most 2 mm");
      checks++;
      System.out.println("PASS AuraSurface: " + checks + " checks; snow 1-8, carpet, ceilings, jump, landing, slabs, thin/tall shapes, XZ columns, ledge, void, build limits");
   }

   private static void near(double actual, double expected, String label) {
      checks++;
      if (Double.isNaN(expected) ? !Double.isNaN(actual) : !Double.isFinite(actual) || Math.abs(actual - expected) > 1.0E-9) {
         throw new AssertionError(label + ": " + actual + " != " + expected);
      }
   }
}
