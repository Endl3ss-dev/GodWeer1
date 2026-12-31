package sg.ec;

/** [+] No game or external test framework required. */
public final class WatermarkLayoutHarness {
   private static void equal(float expected, float actual) {
      if (Math.abs(expected - actual) > 0.001F) {
         throw new AssertionError("Expected " + expected + ", got " + actual);
      }
   }

   private static void hit(boolean expected, WatermarkLayout layout, float x, float y) {
      if (layout.containsPoint(x, y) != expected) {
         throw new AssertionError("Hit mismatch at " + x + ", " + y);
      }
   }

   private static void hitGeometry(WatermarkLayout layout) {
      float top = layout.topX();
      float bottom = layout.bottomX();
      hit(true, layout, top + 79.5F, 64.5F);
      hit(true, layout, top + 194 + layout.topWidth * 0.5F, 64.5F);
      hit(true, layout, bottom + layout.bottomWidth * 0.5F, 229.5F);
      hit(false, layout, top + 176.5F, 64.5F); // Logo/main gap.
      hit(false, layout, layout.width * 0.5F, 147); // Row gap.
      hit(false, layout, top, 0); // Transparent rounded corner.
      hit(false, layout, top + 194, 0);
      hit(false, layout, bottom, 165);
      hit(true, layout, top + 38, 0); // Rounded edge, not a rectangular inset.
      hit(true, layout, top + 194 + 42, 0);
      hit(true, layout, bottom + 42, 165);
      hit(false, layout, -1, 64.5F); // Shadow/outside.
      hit(false, layout, layout.width + 1, 64.5F);
      hit(false, layout, Float.NaN, 64.5F);
      hit(false, layout, Float.POSITIVE_INFINITY, 64.5F);
      if (bottom > 0) {
         hit(false, layout, bottom * 0.5F, 229.5F); // Short lower row's blank side.
      }
      if (top > 0) {
         hit(false, layout, top * 0.5F, 64.5F); // Short upper row's blank side.
      }
   }

   public static void main(String[] args) {
      WatermarkLayout layout = new WatermarkLayout();
      hit(false, layout, 79.5F, 64.5F); // No rendered measurements yet.
      layout.measure(420, 200, 140, 160, 480, 220);
      equal(1815, layout.topWidth);
      equal(1140, layout.bottomWidth);
      equal(2009, layout.width);
      equal(0, layout.topX());
      equal(434.5F, layout.bottomX());
      hitGeometry(layout);
      equal(73.5F, (2 * WatermarkLayout.HEIGHT + WatermarkLayout.ROW_GAP) * WatermarkLayout.HUD_SCALE);
      // Wide negative coordinates must not escape the drag bounds.
      layout.measure(10, 20, 20, 20, 4000, 20);
      equal(layout.bottomWidth, layout.width);
      equal(0, layout.bottomX());
      equal(layout.width, 2 * layout.topX() + 194 + layout.topWidth);
      hitGeometry(layout);
      int[] values = {0, 1, 9, 10, 99, 100, -1, -10, Integer.MAX_VALUE, Integer.MIN_VALUE};
      for (int value : values) {
         equal(Long.toString(Math.abs((long)value)).length(), WatermarkLayout.digitCount(value));
      }
      equal(-1, WatermarkLayout.blockCoordinate(-0.01));
      equal(-60, WatermarkLayout.blockCoordinate(-59.2));
      equal(-59, WatermarkLayout.blockCoordinate(-59));
      equal(508, WatermarkLayout.blockCoordinate(508.99));
      System.out.println("PASS: reference geometry, centered rows, tight rounded hits, gaps, HUD bounds, signed integers, negative block coordinates");
   }
}
