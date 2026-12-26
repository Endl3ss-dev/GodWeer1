package sg.ec;

import static sg.ec.WatermarkLayout.*;

/** [+] Gesture ownership is decided once: motion first moves the HUD, a quiet hold lifts one item. */
final class WatermarkEditor {
   static final long HOLD = 420_000_000L;
   private final int[] original = new int[COUNT];
   private final float[] centers = new float[COUNT];
   private final float[] left = new float[2];
   private final float[] right = new float[2];
   final float[] drawX = new float[COUNT];
   final float[] drawY = new float[COUNT];
   final float[] panelLeft = new float[3];
   final float[] panelWidth = new float[3];
   private final int[] panelRole = {-1, -1, -1};
   private float oldX, oldY, oldScale;
   private int originalSplit, from;
   private float originY, unit, grabX, grabY, mouseX, mouseY;
   private long pressed, lastFrame;
   private boolean dropping;
   float pressX, pressY, progress, lift;
   int item = -1;
   boolean detached, validDrop;

   boolean press(WatermarkLayout l, float x, float y, float scale, float px, float py, long now) {
      int id = l.hitItem((px - x) / scale, (py - y) / scale);
      if (id < 0) return false;
      item = id;
      detached = dropping = validDrop = false;
      progress = lift = 0;
      pressX = mouseX = px;
      pressY = mouseY = py;
      pressed = now;
      originY = y;
      unit = scale;
      grabX = ((px - x) / scale - l.x[id]) / l.size[id];
      grabY = (py - y) / scale - l.y[id];
      originalSplit = l.split;
      // Keep targets stable even when a long nickname makes the preview expand or recenter.
      for (int i = 0; i < COUNT; i++) {
         int slot = l.ids[i];
         original[i] = slot;
         centers[i] = x + (l.x[slot] + l.size[slot] * .5F) * scale;
         if (slot == id) from = i;
      }
      for (int row = 0; row < 2; row++) {
         left[row] = x + (l.width - l.rowWidth[row]) * .5F * scale;
         right[row] = left[row] + l.rowWidth[row] * scale;
      }
      return true;
   }

   // True hands this same press back to normal HUD dragging with its original grab offset.
   boolean move(WatermarkLayout l, float px, float py, long now) {
      if (item < 0) return false;
      float dx = px - pressX, dy = py - pressY;
      if (!detached) {
         if (dx * dx + dy * dy > 16) {
            item = -1;
            progress = 0;
            return true;
         }
         progress = Math.clamp((now - pressed) / (float)HOLD, 0, 1);
         if (now - pressed < HOLD) return false;
         detached = true;
      }
      mouseX = px;
      mouseY = py;
      int row = py < originY + (HEIGHT + ROW_GAP * .5F) * unit ? 0 : 1;
      float y = originY + row * STEP * unit;
      validDrop = py >= y - 12 * unit && py <= y + (HEIGHT + 12) * unit
         && px >= left[row] - 40 * unit && px <= right[row] + 40 * unit;
      // A preview can grow beyond the original row. Accept its visible ends, too.
      if (!validDrop && oldScale > 0 && l.containsPoint((px - oldX) / oldScale, (py - oldY) / oldScale)) {
         row = py < oldY + (HEIGHT + ROW_GAP * .5F) * oldScale ? 0 : 1;
         validDrop = true;
      }
      restore(l);
      if (validDrop) {
         int start = row == 0 ? 0 : originalSplit;
         int end = row == 0 ? originalSplit : COUNT;
         int to = start;
         while (to < end && centers[to] < px) to++;
         boolean cross = (from < originalSplit) != (row == 0);
         if (cross && end - start == COUNT - 1) {
            // Never strand the user with an empty row: exchange its last item with the nearest.
            int target = start;
            for (int i = start + 1; i < end; i++) {
               if (Math.abs(centers[i] - px) < Math.abs(centers[target] - px)) target = i;
            }
            l.ids[from] = original[target];
            l.ids[target] = item;
         } else {
            if (to > from) to--;
            if (to > from) System.arraycopy(original, from + 1, l.ids, from, to - from);
            if (to < from) System.arraycopy(original, to, l.ids, to + 1, from - to);
            l.ids[to] = item;
            if (cross) l.split += row == 0 ? 1 : -1;
         }
      }
      l.arrange();
      return false;
   }

   void animate(WatermarkLayout l, float x, float y, float scale, long now) {
      float dt = Math.clamp((now - lastFrame) / 1e9F, 0, .1F);
      float blend = lastFrame == 0 || !(detached || dropping) ? 1 : 1 - (float)Math.exp(-22 * dt);
      lastFrame = now;
      lift += ((detached ? 1 : 0) - lift) * blend;
      float distance = 0;
      // Interpolate in screen space so even a right-anchored preset stays smooth.
      float ratio = oldScale / scale, dx = (oldX - x) / scale, dy = (oldY - y) / scale;
      for (int i = 0; i < l.panels; i++) {
         int role = (l.panelY[i] == 0 ? 0 : 2) + (l.radius[i] == LOGO_RADIUS ? 1 : 0);
         if (blend < 1 && panelRole[i] == role) {
            float previousLeft = panelLeft[i] * ratio + dx;
            panelLeft[i] = previousLeft + (l.panelX[i] - previousLeft) * blend;
            panelWidth[i] = panelWidth[i] * ratio * (1 - blend) + l.panelWidth[i] * blend;
            distance = Math.max(distance, Math.abs(panelLeft[i] - l.panelX[i]) + Math.abs(panelWidth[i] - l.panelWidth[i]));
         } else {
            panelLeft[i] = l.panelX[i];
            panelWidth[i] = l.panelWidth[i];
         }
         panelRole[i] = role;
      }
      for (int i = l.panels; i < 3; i++) panelRole[i] = -1;
      oldX = x;
      oldY = y;
      oldScale = scale;
      for (int id = 0; id < COUNT; id++) {
         boolean floating = detached && id == item;
         float tx = floating ? (mouseX - x) / scale - grabX * l.size[id] : l.x[id];
         float ty = floating ? (mouseY - y) / scale - grabY - 24 * lift : l.y[id];
         float factor = floating ? 1 - (1 - blend) * (1 - blend) : blend;
         drawX[id] = (drawX[id] * ratio + dx) * (1 - factor) + tx * factor;
         drawY[id] = (drawY[id] * ratio + dy) * (1 - factor) + ty * factor;
         distance = Math.max(distance, Math.abs(tx - drawX[id]) + Math.abs(ty - drawY[id]));
      }
      if (distance < .25F) dropping = false;
   }

   private void restore(WatermarkLayout l) {
      System.arraycopy(original, 0, l.ids, 0, COUNT);
      l.split = originalSplit;
   }

   boolean finish(WatermarkLayout l, boolean commit) {
      boolean save = commit && detached && validDrop;
      if (detached) {
         if (!save) restore(l);
         l.arrange();
         dropping = true;
      }
      item = -1;
      detached = validDrop = false;
      progress = 0;
      return save;
   }
}
