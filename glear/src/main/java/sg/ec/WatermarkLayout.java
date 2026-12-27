package sg.ec;

/** [+] Geometry in the supplied shadowpro.html's 54px type / 129px pill units. */
final class WatermarkLayout {
   static final float HUD_SCALE = 0.25F;
   static final float HEIGHT = 129.0F;
   static final float ROW_GAP = 36.0F;
   static final float LOGO_WIDTH = 159.0F;
   static final float LOGO_GAP = 35.0F;
   static final float LOGO_RADIUS = 38.0F;
   static final float PANEL_RADIUS = 42.0F;
   static final float PADDING = 67.0F;
   static final float GAP = 60.0F;
   static final float DOT = 12.0F;
   static final float UNIT_GAP = 17.0F;
   static final int LOGO = 6;
   static final int COUNT = 7;
   static final String DEFAULT = "60123|45";
   static final float STEP = HEIGHT + ROW_GAP;
   static final float SPACE = GAP * 2 + DOT;
   final int[] ids = {LOGO, 0, 1, 2, 3, 4, 5};
   final int[] visibleIds = new int[COUNT];
   final float[] size = new float[COUNT];
   final float[] x = new float[COUNT];
   final float[] y = new float[COUNT];
   final boolean[] separator = new boolean[COUNT];
   final float[] rowWidth = new float[2];
   final float[] panelX = new float[3];
   final float[] panelY = new float[3];
   final float[] panelWidth = new float[3];
   final float[] radius = new float[3];
   int panels;
   int visibleCount = COUNT;
   int visibleSplit = 5;
   int split = 5;
   float topWidth;
   float bottomWidth;
   float width;

   static boolean valid(String order) {
      if (order == null || order.length() != COUNT + 1) return false;
      int mask = 0;
      for (int i = 0; i <= COUNT; i++) {
         char c = order.charAt(i);
         if (c == '|' && i > 0 && i < COUNT) continue;
         int id = c - '0';
         if (id < 0 || id >= COUNT || (mask & (1 << id)) != 0) return false;
         mask |= 1 << id;
      }
      return mask == (1 << COUNT) - 1;
   }

   void restore(String order) {
      if (!valid(order)) order = DEFAULT;
      split = order.indexOf('|');
      for (int i = 0; i < COUNT; i++) ids[i] = order.charAt(i < split ? i : i + 1) - '0';
      arrange();
   }

   String encode() {
      char[] result = new char[COUNT + 1];
      result[split] = '|';
      for (int i = 0; i < COUNT; i++) result[i < split ? i : i + 1] = (char)('0' + ids[i]);
      return new String(result);
   }

   void measure(float name, float fps, float ping, float clock, float coords, float tps) {
      size[0] = 88 + name;
      size[1] = 94 + fps;
      size[2] = 91 + ping;
      size[3] = 92 + clock;
      size[4] = 89 + coords;
      size[5] = 85 + tps;
      size[LOGO] = LOGO_WIDTH;
      arrange();
   }

   void arrange() {
      arrangeExcluding(-1);
   }

   void arrangeExcluding(int excludedId) {
      visibleCount = 0;
      visibleSplit = 0;
      for (int i = 0; i < COUNT; i++) {
         int id = ids[i];
         if (id == excludedId) continue;
         visibleIds[visibleCount++] = id;
         if (i < split) visibleSplit++;
      }
      for (int id = 0; id < COUNT; id++) separator[id] = false;
      topWidth = measureRow(0, 0, visibleSplit);
      bottomWidth = measureRow(1, visibleSplit, visibleCount);
      width = Math.max(rowWidth[0], rowWidth[1]);
      panels = 0;
      placeRow(0, 0, visibleSplit, topWidth);
      placeRow(1, visibleSplit, visibleCount, bottomWidth);
   }

   private float measureRow(int row, int start, int end) {
      if (start >= end) {
         rowWidth[row] = 0;
         return 0;
      }
      boolean separate = visibleIds[start] == LOGO;
      if (separate) start++;
      float body = start == end ? 0 : PADDING * 2 + (end - start - 1) * SPACE;
      for (int i = start; i < end; i++) body += size[visibleIds[i]];
      rowWidth[row] = body + (separate ? LOGO_WIDTH + (body > 0 ? LOGO_GAP : 0) : 0);
      return body;
   }

   private void placeRow(int row, int start, int end, float body) {
      if (start >= end) return;
      float cursor = (width - rowWidth[row]) * .5F;
      float top = row * STEP;
      if (visibleIds[start] == LOGO) {
         x[LOGO] = cursor;
         y[LOGO] = top;
         separator[LOGO] = false;
         addPanel(cursor, top, LOGO_WIDTH, LOGO_RADIUS);
         cursor += LOGO_WIDTH + LOGO_GAP;
         start++;
      }
      if (start == end) return;
      addPanel(cursor, top, body, PANEL_RADIUS);
      cursor += PADDING;
      for (int i = start; i < end; i++) {
         int id = visibleIds[i];
         x[id] = cursor;
         y[id] = top;
         separator[id] = i > start;
         cursor += size[id] + SPACE;
      }
   }

   private void addPanel(float left, float top, float w, float r) {
      panelX[panels] = left;
      panelY[panels] = top;
      panelWidth[panels] = w;
      radius[panels++] = r;
   }

   float topX() { return (width - rowWidth[0]) * .5F; }
   float bottomX() { return (width - rowWidth[1]) * .5F; }

   boolean containsPoint(float px, float py) {
      for (int i = 0; i < panels; i++) {
         if (roundedContains(px - panelX[i], py - panelY[i], panelWidth[i], radius[i])) return true;
      }
      return false;
   }

   boolean overlapsRect(float left, float top, float width, float height) {
      for (int i = 0; i < panels; i++) {
         if (left < panelX[i] + panelWidth[i] && left + width > panelX[i]
            && top < panelY[i] + HEIGHT && top + height > panelY[i]) {
            return true;
         }
      }
      return false;
   }

   int hitItem(float px, float py) {
      if (containsPoint(px, py)) {
         for (int i = 0; i < visibleCount; i++) {
            int id = visibleIds[i];
            if (py >= y[id] && py <= y[id] + HEIGHT && px >= x[id] - 12 && px <= x[id] + size[id] + 12) return id;
         }
      }
      return -1;
   }

   private static boolean roundedContains(float x, float y, float width, float radius) {
      if (!(x >= 0.0F && x <= width && y >= 0.0F && y <= HEIGHT)) {
         return false;
      }
      float r = Math.min(radius, Math.min(width, HEIGHT) * 0.5F);
      float dx = x - Math.clamp(x, r, width - r);
      float dy = y - Math.clamp(y, r, HEIGHT - r);
      return dx * dx + dy * dy <= r * r;
   }

   static int digitCount(int value) {
      long number = Math.abs((long)value);
      int digits = 1;
      while (number >= 10) {
         number /= 10;
         digits++;
      }
      return digits;
   }

   static int blockCoordinate(double value) {
      return (int)Math.floor(value);
   }
}
