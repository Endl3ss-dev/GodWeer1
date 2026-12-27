package sg.ec;

import static sg.ec.WatermarkLayout.*;

/** [+] Gesture ownership is decided once: motion drags the HUD, a quiet hold lifts one item. */
final class WatermarkEditor {
   static final long HOLD = 420_000_000L;
   private final int[] original = new int[COUNT];
   private final int[] panelRole = {-1, -1, -1};
   final WatermarkLayout previewLayout = new WatermarkLayout();
   final float[] drawX = new float[COUNT];
   final float[] drawY = new float[COUNT];
   final float[] panelLeft = new float[3];
   final float[] panelWidth = new float[3];
   private float oldX, oldY, oldScale, grabX, grabY;
   private long pressed, lastFrame;
   private boolean dropping;
   float pressX, pressY, progress, liftAlpha, ghostAlpha;
   float floatX, floatY, previewX, previewY;
   int previewIndex = -1, previewRow = -1;
   int item = -1;
   boolean detached, previewValid, blocked;
   private boolean moved;
   private float compactX, compactY;
   private int originalSplit;

   boolean press(WatermarkLayout l, float x, float y, float scale, float px, float py, long now) {
      int id = l.hitItem((px - x) / scale, (py - y) / scale);
      if (id < 0) return false;
      item = id;
      detached = dropping = moved = previewValid = blocked = false;
      previewIndex = previewRow = -1;
      progress = liftAlpha = ghostAlpha = 0;
      pressX = px;
      pressY = py;
      floatX = l.x[id];
      floatY = l.y[id];
      pressed = now;
      grabX = ((px - x) / scale - l.x[id]) / l.size[id];
      grabY = (py - y) / scale - l.y[id];
      for (int i = 0; i < COUNT; i++) original[i] = l.ids[i];
      originalSplit = l.split;
      return true;
   }

   // True hands this same press back to normal HUD dragging with its original grab offset.
   boolean move(WatermarkLayout l, float x, float y, float scale, float px, float py, long now) {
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
         // Lift outward, not through the other row. A stationary release is a no-op.
         floatY = l.y[item] == 0 ? -HEIGHT : STEP + HEIGHT;
         drawY[item] = floatY;
      }
      l.arrangeExcluding(item);
      if (!previewValid) {
         compactX = x;
         compactY = y;
      }
      moved |= dx * dx + dy * dy > 16;
      if (!moved) return false;
      // Hit targets stay compact even when previewing a wider row at a right anchor.
      float w = l.size[item];
      float wantedX = (px - compactX) / scale - grabX * w;
      float wantedY = (py - compactY) / scale - grabY;
      floatX = resolveX(l, floatX, floatY, wantedX, w);
      floatY = resolveY(l, floatX, floatY, wantedY, w);
      blocked = floatX != wantedX || floatY != wantedY;
      int previousRow = previewRow, previousIndex = previewIndex;
      previewValid = false;
      float best = 6;
      for (int row = 0; row < 2; row++) {
         if (l.rowWidth[row] == 0) continue;
         float left = (l.width - l.rowWidth[row]) / 2;
         float gapX = Math.max(left - floatX - w, floatX - left - l.rowWidth[row]);
         float gapY = Math.abs(floatY - row * STEP) - HEIGHT;
         float gap = Math.max(gapX, gapY);
         if (gap < best) {
            best = gap;
            previewValid = true;
            previewRow = row;
         }
      }
      if (previewValid) setPreview(l, previewRow, floatX + w * .5F);
      else previewIndex = previewRow = -1;
      if (previousRow != previewRow || previousIndex != previewIndex) ghostAlpha = 0;
      return false;
   }

   // Sweep the full displacement, including single-frame jumps across both rows.
   private float resolveX(WatermarkLayout l, float from, float y, float target, float w) {
      for (int row = 0; row < 2; row++) {
         if (l.rowWidth[row] == 0 || Math.abs(y - row * STEP) >= HEIGHT) continue;
         float left = (l.width - l.rowWidth[row]) / 2 - w;
         float right = l.width - left - w;
         if (from <= left || (from < right && from < (left + right) / 2)) target = Math.min(target, left);
         else target = Math.max(target, right);
      }
      return target;
   }

   private float resolveY(WatermarkLayout l, float x, float from, float target, float w) {
      for (int row = 0; row < 2; row++) {
         float left = (l.width - l.rowWidth[row]) / 2;
         if (l.rowWidth[row] == 0 || x + w <= left || x >= left + l.rowWidth[row]) continue;
         if (from <= row * STEP) target = Math.min(target, row * STEP - HEIGHT);
         else target = Math.max(target, row * STEP + HEIGHT);
      }
      return target;
   }

   private void setPreview(WatermarkLayout l, int row, float localX) {
      int start = row == 0 ? 0 : l.visibleSplit;
      int end = row == 0 ? l.visibleSplit : l.visibleCount;
      int insert = start;
      while (insert < end) {
         int id = l.visibleIds[insert];
         if (l.x[id] + l.size[id] * .5F >= localX) break;
         insert++;
      }
      if (end - start == COUNT - 1) {
         // Swap with the nearest neighbour rather than persisting an empty row.
         int nearest = 0;
         float best = Float.MAX_VALUE;
         for (int i = 0; i < COUNT; i++) {
            int id = original[i];
            if (id == item) continue;
            float d = Math.abs(l.x[id] + l.size[id] * .5F - localX);
            if (d < best) { best = d; nearest = i; }
         }
         System.arraycopy(original, 0, previewLayout.ids, 0, COUNT);
         previewLayout.split = originalSplit;
         previewLayout.ids[row == 0 ? COUNT - 1 : 0] = original[nearest];
         previewLayout.ids[nearest] = item;
         insert = nearest;
      } else {
         previewLayout.split = l.visibleSplit + (row == 0 ? 1 : 0);
         System.arraycopy(l.visibleIds, 0, previewLayout.ids, 0, insert);
         previewLayout.ids[insert] = item;
         System.arraycopy(l.visibleIds, insert, previewLayout.ids, insert + 1, l.visibleCount - insert);
      }
      System.arraycopy(l.size, 0, previewLayout.size, 0, COUNT);
      previewLayout.arrange();
      previewX = previewLayout.x[item];
      previewY = previewLayout.y[item];
      previewIndex = insert;
      previewRow = row;
   }

   void animate(WatermarkLayout l, float x, float y, float scale, long now) {
      float dt = Math.clamp((now - lastFrame) / 1e9F, 0, .1F);
      float blend = lastFrame == 0 || !(detached || dropping) ? 1 : 1 - (float)Math.exp(-22 * dt);
      lastFrame = now;
      if (detached) liftAlpha += (1 - liftAlpha) * blend;
      if (previewValid) ghostAlpha += (1 - ghostAlpha) * blend;

      float distance = 0;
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
         float tx = floating ? floatX + (compactX - x) / scale : l.x[id];
         float ty = floating ? floatY + (compactY - y) / scale : l.y[id];
         float factor = floating ? 1 - (1 - blend) * (1 - blend) : blend;
         drawX[id] = (drawX[id] * ratio + dx) * (1 - factor) + tx * factor;
         drawY[id] = (drawY[id] * ratio + dy) * (1 - factor) + ty * factor;
         distance = Math.max(distance, Math.abs(tx - drawX[id]) + Math.abs(ty - drawY[id]));
      }
      if (detached) {
         // Keep the eased sprite outside the actual animated surfaces, not just the target.
         float w = l.size[item];
         for (int i = 0; i < l.panels; i++) {
            float left = panelLeft[i], right = left + panelWidth[i], top = l.panelY[i];
            if (drawX[item] + w <= left || drawX[item] >= right || Math.abs(drawY[item] - top) >= HEIGHT) continue;
            if (floatY <= top - HEIGHT) drawY[item] = top - HEIGHT;
            else if (floatY >= top + HEIGHT) drawY[item] = top + HEIGHT;
            else if (floatX + w / 2 < l.width / 2) drawX[item] = left - w;
            else drawX[item] = right;
         }
      }
      if (distance < .25F) dropping = false;
   }

   private void restore(WatermarkLayout l) {
      System.arraycopy(original, 0, l.ids, 0, COUNT);
      l.split = originalSplit;
   }

   boolean finish(WatermarkLayout l, boolean commit) {
      boolean save = commit && detached && previewValid;
      if (detached) {
         if (save) {
            // Replace the ghost in place, without flying across the panel on release.
            drawX[item] = previewX;
            drawY[item] = previewY;
            System.arraycopy(previewLayout.ids, 0, l.ids, 0, COUNT);
            l.split = previewLayout.split;
         } else {
            restore(l);
         }
         l.arrange();
         dropping = true;
      }
      item = -1;
      detached = moved = previewValid = blocked = false;
      previewIndex = previewRow = -1;
      progress = 0;
      return save;
   }
}
