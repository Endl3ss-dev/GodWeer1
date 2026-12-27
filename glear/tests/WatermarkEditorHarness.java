package sg.ec;

/** [+] Run with WatermarkLayout.java + WatermarkEditor.java, no game or test framework. */
public final class WatermarkEditorHarness {
   private static int permutations;
   private static void check(boolean ok) { if (!ok) throw new AssertionError(); }

   private static void allOrders(WatermarkLayout l, int pos) {
      if (pos == WatermarkLayout.COUNT) {
         for (l.split = 1; l.split < WatermarkLayout.COUNT; l.split++) {
            l.arrange();
            String order = l.encode();
            check(WatermarkLayout.valid(order));
            l.restore(order);
            check(order.equals(l.encode()));
            float previous = 0;
            for (int i = 0; i < WatermarkLayout.COUNT; i++) {
               int id = l.ids[i];
               if (i == l.split) previous = 0;
               check(l.x[id] >= previous && l.x[id] + l.size[id] <= l.width);
               check(l.hitItem(l.x[id] + l.size[id] * 0.5F, l.y[id] + 64) == id);
               previous = l.x[id] + l.size[id];
            }
            check(!l.containsPoint(l.width / 2, 146));
            permutations++;
         }
         return;
      }
      for (int i = pos; i < WatermarkLayout.COUNT; i++) {
         int old = l.ids[pos]; l.ids[pos] = l.ids[i]; l.ids[i] = old;
         allOrders(l, pos + 1);
         l.ids[i] = l.ids[pos]; l.ids[pos] = old;
      }
   }

   private static void collisionSweep() {
      WatermarkLayout l = new WatermarkLayout();
      WatermarkEditor e = new WatermarkEditor();
      l.measure(400, 210, 175, 160, 500, 230);
      int id = 0;
      float px = l.x[id] + l.size[id] * 0.5F;
      float py = l.y[id] + WatermarkLayout.HEIGHT * 0.5F;
      check(e.press(l, 0, 0, 1, px, py, 0));
      check(!e.move(l, 0, 0, 1, px, py, WatermarkEditor.HOLD));
      check(e.detached && !e.previewValid);
      check(!l.overlapsRect(e.floatX, e.floatY, l.size[id], WatermarkLayout.HEIGHT));
      boolean stoppedAtEdge = false;
      for (int i = 0; i < l.panels; i++) {
         float left = l.panelX[i], right = left + l.panelWidth[i];
         if (e.floatX + l.size[id] <= left || e.floatX >= right) continue;
         float top = l.panelY[i];
         if (e.floatY + WatermarkLayout.HEIGHT <= top) {
            float targetY = top + WatermarkLayout.HEIGHT + 10;
            e.move(l, 0, 0, 1, e.floatX + l.size[id] * 0.5F,
               targetY + WatermarkLayout.HEIGHT * 0.5F, WatermarkEditor.HOLD + 1);
            check(e.floatY + WatermarkLayout.HEIGHT <= top);
            stoppedAtEdge = true;
            break;
         }
         if (e.floatY >= top + WatermarkLayout.HEIGHT) {
            float targetY = top - WatermarkLayout.HEIGHT - 10;
            e.move(l, 0, 0, 1, e.floatX + l.size[id] * 0.5F,
               targetY + WatermarkLayout.HEIGHT * 0.5F, WatermarkEditor.HOLD + 1);
            check(e.floatY >= top + WatermarkLayout.HEIGHT);
            stoppedAtEdge = true;
            break;
         }
      }
      check(stoppedAtEdge && e.blocked && !l.overlapsRect(e.floatX, e.floatY, l.size[id], WatermarkLayout.HEIGHT));
      check(!e.finish(l, false) && WatermarkLayout.DEFAULT.equals(l.encode()));
   }

   private static void compactedWidth() {
      WatermarkLayout l = new WatermarkLayout();
      WatermarkEditor e = new WatermarkEditor();
      l.measure(800, 210, 175, 160, 500, 230);
      e.animate(l, 0, 0, 1, 1);
      float beforePanel = e.panelWidth[1];
      float before = l.width;
      int id = 0;
      float px = l.x[id] + l.size[id] * 0.5F;
      float py = l.y[id] + WatermarkLayout.HEIGHT * 0.5F;
      check(e.press(l, 0, 0, 1, px, py, 0));
      e.move(l, 0, 0, 1, px, py, WatermarkEditor.HOLD);
      check(e.detached && l.visibleCount == WatermarkLayout.COUNT - 1 && l.width < before);
      e.animate(l, 0, 0, 1, WatermarkEditor.HOLD);
      check(e.panelWidth[1] < beforePanel && e.panelWidth[1] > l.panelWidth[1]);
      check(!l.overlapsRect(e.drawX[id], e.drawY[id], l.size[id], WatermarkLayout.HEIGHT));
      e.move(l, 0, 0, 1, px + 10, py, WatermarkEditor.HOLD + 1);
      check(e.previewValid && e.previewIndex >= 0);
      e.animate(e.previewLayout, 0, 0, 1, WatermarkEditor.HOLD + 16_000_000);
      check(e.ghostAlpha > 0 && e.ghostAlpha < 1);
      check(e.finish(l, true) && WatermarkLayout.valid(l.encode()));
      check(e.drawX[id] == l.x[id]);
   }

   private static void dragAndDrop() {
      WatermarkLayout l = new WatermarkLayout();
      WatermarkEditor e = new WatermarkEditor();
      l.measure(400, 210, 175, 160, 500, 230);
      int drops = 0;
      for (float scale : new float[]{0.125F, 0.25F, 0.75F}) {
         for (String order : new String[]{WatermarkLayout.DEFAULT, "4|601235", "543210|6", "354|2016"}) {
            for (int id = 0; id < WatermarkLayout.COUNT; id++) {
               for (int requestedRow = 0; requestedRow < 2; requestedRow++) {
                  for (int slot = 0; slot <= 10; slot++) {
                     l.restore(order);
                     float fullWidth = l.width;
                     float px = 17 + (l.x[id] + l.size[id] * 0.5F) * scale;
                     float py = 23 + (l.y[id] + 64) * scale;
                     check(e.press(l, 17, 23, scale, px, py, 0));
                     check(!e.move(l, 17, 23, scale, px, py, WatermarkEditor.HOLD - 1) && !e.detached);
                     check(!e.move(l, 17, 23, scale, px, py, WatermarkEditor.HOLD) && e.detached);
                     check(l.visibleCount == WatermarkLayout.COUNT - 1 && l.width <= fullWidth);
                     check(!l.overlapsRect(e.floatX, e.floatY, l.size[id], WatermarkLayout.HEIGHT));

                     int targetRow = requestedRow;
                     if (l.visibleSplit == 0) targetRow = 1;
                     if (l.visibleSplit == l.visibleCount) targetRow = 0;
                     float rowLeft = (l.width - l.rowWidth[targetRow]) * 0.5F;
                     float destX = 17 + (rowLeft + l.rowWidth[targetRow] * slot / 10.0F) * scale;
                     float destY = 23 + (64 + WatermarkLayout.STEP * targetRow) * scale;
                     float outside = targetRow == 0 ? -400 : 700;
                     e.move(l, 17, 23, scale, -2000, py, WatermarkEditor.HOLD + 1);
                     e.move(l, 17, 23, scale, -2000, 23 + outside * scale, WatermarkEditor.HOLD + 2);
                     e.move(l, 17, 23, scale, destX, 23 + outside * scale, WatermarkEditor.HOLD + 3);
                     check(!e.previewValid);
                     e.move(l, 17, 23, scale, destX, destY, WatermarkEditor.HOLD + 4);
                     check(e.previewValid && e.previewRow == targetRow);
                     int finalRow = e.previewRow;
                     check(e.finish(l, true) && WatermarkLayout.valid(l.encode()));
                     check(l.y[id] == WatermarkLayout.STEP * finalRow && l.x[id] == e.previewX);
                     drops++;
                  }
               }
            }
         }
      }
      check(drops == 1848);
      l.restore(WatermarkLayout.DEFAULT);
      float x = l.x[0] + 40;
      check(e.press(l, 0, 0, 1, x, 40, 0));
      check(e.move(l, 0, 0, 1, x + 5, 40, 100) && e.item == -1); // Motion keeps whole-HUD drag.
      check(e.press(l, 0, 0, 1, x, 40, 0));
      e.move(l, 0, 0, 1, x, 40, WatermarkEditor.HOLD);
      e.move(l, 0, 0, 1, l.width / 2, 220, WatermarkEditor.HOLD + 1);
      check(!e.finish(l, false) && WatermarkLayout.DEFAULT.equals(l.encode())); // Cancel restores order.
   }

   public static void main(String[] args) {
      WatermarkLayout l = new WatermarkLayout();
      l.measure(400, 210, 175, 160, 500, 230);
      allOrders(l, 0);
      check(permutations == 30240);
      for (String invalid : new String[]{null, "", "01234|55", "0123456|", "|0123456", "01||3456", "60123|47"}) {
         l.restore(invalid);
         check(l.encode().equals(WatermarkLayout.DEFAULT));
      }
      dragAndDrop();
      collisionSweep();
      compactedWidth();
      System.out.println("PASS: 30240 layouts, 1848 drops, compact/reinsert, collision sweep, hold and cancel");
   }
}
