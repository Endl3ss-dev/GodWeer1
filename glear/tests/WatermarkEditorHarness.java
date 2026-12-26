package sg.ec;

/** [+] Run with WatermarkLayout.java + WatermarkEditor.java, no game or test framework. */
public final class WatermarkEditorHarness {
   private static int permutations;
   private static void check(boolean ok) { if (!ok) throw new AssertionError(); }

   private static void allOrders(WatermarkLayout l, int pos) {
      if (pos == 7) {
         for (l.split = 1; l.split < 7; l.split++) {
            l.arrange();
            String order = l.encode();
            check(WatermarkLayout.valid(order));
            l.restore(order);
            check(order.equals(l.encode()));
            float previous = 0;
            for (int i = 0; i < 7; i++) {
               int id = l.ids[i];
               if (i == l.split) previous = 0;
               check(l.x[id] >= previous && l.x[id] + l.size[id] <= l.width);
               check(l.hitItem(l.x[id] + l.size[id] * .5F, l.y[id] + 64) == id);
               previous = l.x[id] + l.size[id];
            }
            check(!l.containsPoint(l.width / 2, 146));
            permutations++;
         }
         return;
      }
      for (int i = pos; i < 7; i++) {
         int old = l.ids[pos]; l.ids[pos] = l.ids[i]; l.ids[i] = old;
         allOrders(l, pos + 1);
         l.ids[i] = l.ids[pos]; l.ids[pos] = old;
      }
   }

   public static void main(String[] args) {
      WatermarkLayout l = new WatermarkLayout();
      WatermarkEditor e = new WatermarkEditor();
      l.measure(400, 210, 175, 160, 500, 230);
      allOrders(l, 0);
      check(permutations == 30240);
      for (String invalid : new String[]{null, "", "01234|55", "0123456|", "|0123456", "01||3456", "60123|47"}) {
         l.restore(invalid);
         check(l.encode().equals(WatermarkLayout.DEFAULT));
      }
      for (float s : new float[]{.125F, .25F, .75F}) {
         for (String order : new String[]{WatermarkLayout.DEFAULT, "4|601235", "543210|6", "354|2016"}) {
            for (int id = 0; id < 7; id++) {
               for (int row = 0; row < 2; row++) {
                  for (int slot = 0; slot <= 10; slot++) {
                     l.restore(order);
                     l.arrange();
                     float px = 17 + (l.x[id] + l.size[id] / 2) * s;
                     float py = 23 + (l.y[id] + 64) * s;
                     float destX = 17 + ((l.width - l.rowWidth[row]) / 2 + l.rowWidth[row] * slot / 10) * s;
                     float destY = 23 + (64 + 165 * row) * s;
                     check(e.press(l, 17, 23, s, px, py, 0));
                     check(!e.move(l, px, py, WatermarkEditor.HOLD - 1) && !e.detached);
                     check(!e.move(l, px, py, WatermarkEditor.HOLD) && e.detached);
                     check(!e.move(l, destX, destY, WatermarkEditor.HOLD + 1));
                     check(e.finish(l, true) && WatermarkLayout.valid(l.encode()) && l.y[id] == 165 * row);
                  }
               }
            }
         }
      }
      l.restore(WatermarkLayout.DEFAULT); l.arrange();
      float x = l.x[0] + 40;
      check(e.press(l, 0, 0, 1, x, 40, 0));
      check(e.move(l, x + 5, 40, 100) && e.item == -1); // Normal HUD drag.
      check(e.press(l, 0, 0, 1, x, 40, 0));
      e.move(l, x + 1, 40, WatermarkEditor.HOLD);
      e.move(l, l.width - 10, 40, WatermarkEditor.HOLD + 1);
      check("61230|45".equals(l.encode()));
      e.move(l, -9999, -9999, WatermarkEditor.HOLD + 2);
      check(!e.finish(l, true) && WatermarkLayout.DEFAULT.equals(l.encode()));
      check(e.press(l, 0, 0, 1, x, 40, 0));
      e.move(l, x, 40, WatermarkEditor.HOLD);
      e.move(l, l.width / 2, 220, WatermarkEditor.HOLD + 1);
      check(!e.finish(l, false) && WatermarkLayout.DEFAULT.equals(l.encode()));
      System.out.println("PASS: 30240 arrangements, 1848 drops, hold vs motion, cancel and invalid configs");
   }
}
