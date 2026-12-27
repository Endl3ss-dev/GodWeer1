package sg.ec;

import java.util.TimeZone;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;

/** [~] Two-row watermark from the supplied HTML, using client telemetry, not its demo values. */
public class WatermarkHud extends HudElement implements HudInteractionHandler {
   private static final String CUSTOM = "Кастом";
   private static final String TOP_LEFT = "Сверху слева";
   private static final String TOP_CENTER = "Сверху по центру";
   private static final String TOP_RIGHT = "Сверху справа";
   private static final String BOTTOM_LEFT = "Снизу слева";
   private static final String BOTTOM_CENTER = "Снизу по центру";
   private static final String BOTTOM_RIGHT = "Снизу справа";
   private static final String[] DIGITS = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};
   private static final int FONT_SIZE = 54;
   private static final int TEXT = 0xFFFFFFFF;
   final WatermarkEditor editor = new WatermarkEditor();
   private String appliedOrder;
   private final Vector4f corners = new Vector4f();
   private final Vector4i fill = new Vector4i();
   private final WatermarkSprites sprites = new WatermarkSprites();
   private final ModeSetting watermarkPositionSetting;
   private final TimedAnimation timedAnimation = new TimedAnimation(0, 10, DoubleEasings.QUAD_OUT);
   private final WatermarkLayout layout = new WatermarkLayout();
   private final Matrix4f renderMatrix = new Matrix4f();
   private final SdfFont[] batchFonts = new SdfFont[1];
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::method_37_418;
   private final TimeZone clockZone = TimeZone.getDefault();
   private long lastMinute = Long.MIN_VALUE;
   private int hour;
   private int minute;
   private float digitWidth;
   private float minusWidth;
   private float decimalWidth;
   private float colonWidth;
   private float fpsUnitWidth;
   private float pingUnitWidth;
   private float tpsUnitWidth;
   private float xLabelWidth;
   private float yLabelWidth;
   private float zLabelWidth;

   public WatermarkHud() {
      super("WaterMark", 41, 44, 480, 73.5F);
      this.watermarkPositionSetting = new ModeSetting(
         "Расположение ватермарки", new SettingOption(CUSTOM), new SettingOption(TOP_LEFT),
         new SettingOption(TOP_CENTER), new SettingOption(TOP_RIGHT), new SettingOption(BOTTOM_LEFT),
         new SettingOption(BOTTOM_CENTER), new SettingOption(BOTTOM_RIGHT)
      );
      // [-] The former full/compact skin is replaced; position/scale config keys stay unchanged.
      this.у(this.watermarkPositionSetting);
   }

   public void method_37_418(HudRenderEvent event) {
      if (MC.player == null || MC.level == null || MC.getConnection() == null
         || !DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected("Логотип")) {
         editor.finish(layout, false);
         WatermarkBackdrop.release();
         this.timedAnimation.reset(0);
         this.п(0);
         this.О(0);
         return;
      }

      WatermarkStyle style = style();
      String order = style.order.getValue();
      if (appliedOrder != order) {
         editor.finish(layout, false);
         layout.restore(order);
         appliedOrder = order;
      }
      SdfFont font = MessengerFonts.get(600);
      this.batchFonts[0] = font;
      this.measureType(font);
      int fps = style.fps(Math.max(0, MC.getFps()));
      int ping = Math.max(0, ClientDisplayInfo.getLatency(MC.player));
      int xBlock = WatermarkLayout.blockCoordinate(MC.player.getX());
      int yBlock = WatermarkLayout.blockCoordinate(MC.player.getY());
      int zBlock = WatermarkLayout.blockCoordinate(MC.player.getZ());
      float measuredTps = ServerTickRateEstimator.getRecentTicksPerSecond();
      int tpsTenths = Float.isFinite(measuredTps) ? Math.round(Math.clamp(measuredTps, 0, 20) * 10) : -1;
      String name = style.nickname(NameProtectText.getProtectedPlayerName(MC.player));
      this.updateClock();
      int clock = style.minuteOfDay(hour * 60 + minute);
      float coordsWidth = this.numberWidth(xBlock) + 15 + this.xLabelWidth + 13
         + this.numberWidth(yBlock) + 15 + this.yLabelWidth + 13
         + this.numberWidth(zBlock) + 15 + this.zLabelWidth;
      float tpsWidth = tpsTenths < 0 ? this.minusWidth : this.numberWidth(tpsTenths / 10) + this.decimalWidth + this.digitWidth;
      this.layout.measure(
         font.getRenderer().getWidth(name, FONT_SIZE, 0), this.numberWidth(fps) + 17 + this.fpsUnitWidth,
         this.numberWidth(ping) + 17 + this.pingUnitWidth, 4 * this.digitWidth + this.colonWidth,
         coordsWidth, tpsWidth + 17 + this.tpsUnitWidth
      );
      this.п(this.layout.width * WatermarkLayout.HUD_SCALE);
      this.О((2 * WatermarkLayout.HEIGHT + WatermarkLayout.ROW_GAP) * WatermarkLayout.HUD_SCALE);
      this.timedAnimation.update(HudObstacleAvoidance.getBossBarVerticalOffset(
         this.method_435__float(), this.method_49__float(), this.уе(), this.у诶()));
      float x = this.method_435__float();
      float y = this.method_41c__float();
      GuiRenderContext.setMatrix(this.renderMatrix.identity());
      // Work in reference units; the usual HUD scale still owns drag bounds and persistence.
      float scale = this.method_419__float() * WatermarkLayout.HUD_SCALE;
      int accent = ColorUtils.animatedAccent(0) | 0xFF000000;
      editor.animate(layout, x, y, scale, System.nanoTime());
      drawPanels(style, x, y, scale, accent);
      this.sprites.prepare(scale);
      GuiRenderContext.pushScale(x, y, scale);
      GuiDrawing.beginBatch(this.batchFonts);
      try {
         int lifted = editor.detached ? editor.item : -1;
         drawGuide(x, y, accent);
         for (int i = 0; i < WatermarkLayout.COUNT; i++) {
            if (layout.separator[i]) {
               float sx = i == lifted ? layout.x[i] : editor.drawX[i];
               float sy = i == lifted ? layout.y[i] : editor.drawY[i];
               sprites.icon(WatermarkSprites.SEPARATOR, x + sx - WatermarkLayout.SPACE * .5F, y + sy);
            }
         }
         // Draw the detached item last, so its label never goes under its neighbours.
         for (int i = 0; i <= WatermarkLayout.COUNT; i++) {
            if (i == lifted || (i == WatermarkLayout.COUNT && lifted < 0)) continue;
            int id = i == WatermarkLayout.COUNT ? lifted : i;
            float cursor = x + editor.drawX[id];
            float row = y + editor.drawY[id];
            if (id == lifted) {
               float pad = 14 + 12 * editor.lift;
               rect(cursor - pad, row + 15, layout.size[id] + pad * 2, 116, 36, 0x50000000);
               rect(cursor - pad, row + 6, layout.size[id] + pad * 2, 116, 36, 0xFA161923);
               rect(cursor, row + 112, layout.size[id], 4, 2, accent);
            }
            switch (id) {
               case WatermarkLayout.LOGO -> sprites.logo(cursor, row, accent, style.themedLogo());
               case 0 -> {
                  sprites.icon(WatermarkSprites.PERSON, cursor + 23, row);
                  text(font, name, cursor + 88, row);
               }
               case 1 -> {
                  sprites.icon(WatermarkSprites.MONITOR, cursor + 26, row);
                  cursor = number(font, fps, cursor + 94, row);
                  text(font, "FPS", cursor + 17, row);
               }
               case 2 -> {
                  sprites.icon(WatermarkSprites.WIFI, cursor + 24.5F, row);
                  cursor = number(font, ping, cursor + 91, row);
                  text(font, "ms", cursor + 17, row);
               }
               case 3 -> {
                  sprites.icon(WatermarkSprites.CLOCK, cursor + 25, row);
                  cursor = twoDigits(font, clock / 60, cursor + 92, row);
                  text(font, ":", cursor, row);
                  twoDigits(font, clock % 60, cursor + colonWidth, row);
               }
               case 4 -> {
                  sprites.icon(WatermarkSprites.PIN, cursor + 21.5F, row);
                  cursor = number(font, xBlock, cursor + 89, row);
                  text(font, "x", cursor + 15, row);
                  cursor = number(font, yBlock, cursor + 15 + xLabelWidth + 13, row);
                  text(font, "y", cursor + 15, row);
                  cursor = number(font, zBlock, cursor + 15 + yLabelWidth + 13, row);
                  text(font, "z", cursor + 15, row);
               }
               case 5 -> {
                  sprites.icon(WatermarkSprites.SERVER, cursor + 19.5F, row);
                  cursor += 85;
                  if (tpsTenths < 0) {
                     text(font, "-", cursor, row);
                     cursor += minusWidth;
                  } else {
                     cursor = number(font, tpsTenths / 10, cursor, row);
                     text(font, ".", cursor, row);
                     cursor += decimalWidth;
                     text(font, DIGITS[tpsTenths % 10], cursor, row);
                     cursor += digitWidth;
                  }
                  text(font, "TPS", cursor + 17, row);
               }
            }
         }
      } finally {
         GuiDrawing.endBatch(this.batchFonts);
         GuiRenderContext.popTransform();
      }
   }

   private void measureType(SdfFont font) {
      // Re-measuring the existing font also handles resource-pack / font reloads.
      this.digitWidth = 0;
      for (int i = 0; i < 10; i++) {
         this.digitWidth = Math.max(this.digitWidth, font.getRenderer().getWidth(DIGITS[i], FONT_SIZE, 0));
      }
      this.minusWidth = font.getRenderer().getWidth("-", FONT_SIZE, 0);
      this.decimalWidth = font.getRenderer().getWidth(".", FONT_SIZE, 0);
      this.colonWidth = font.getRenderer().getWidth(":", FONT_SIZE, 0);
      this.fpsUnitWidth = font.getRenderer().getWidth("FPS", FONT_SIZE, 0);
      this.pingUnitWidth = font.getRenderer().getWidth("ms", FONT_SIZE, 0);
      this.tpsUnitWidth = font.getRenderer().getWidth("TPS", FONT_SIZE, 0);
      this.xLabelWidth = font.getRenderer().getWidth("x", FONT_SIZE, 0);
      this.yLabelWidth = font.getRenderer().getWidth("y", FONT_SIZE, 0);
      this.zLabelWidth = font.getRenderer().getWidth("z", FONT_SIZE, 0);
   }

   private float numberWidth(int value) {
      return WatermarkLayout.digitCount(value) * this.digitWidth + (value < 0 ? this.minusWidth : 0);
   }

   private float number(SdfFont font, int value, float x, float y) {
      long number = value;
      if (number < 0) {
         this.text(font, "-", x, y);
         x += this.minusWidth;
         number = -number;
      }
      long divisor = 1;
      while (number / divisor >= 10) {
         divisor *= 10;
      }
      do {
         String digit = DIGITS[(int)(number / divisor % 10)];
         this.text(font, digit, x + (this.digitWidth - font.getRenderer().getWidth(digit, FONT_SIZE, 0)) * 0.5F, y);
         x += this.digitWidth;
         divisor /= 10;
      } while (divisor > 0);
      return x;
   }

   private float twoDigits(SdfFont font, int value, float x, float y) {
      this.text(font, DIGITS[value / 10], x, y);
      this.text(font, DIGITS[value % 10], x + this.digitWidth, y);
      return x + 2 * this.digitWidth;
   }

   private void updateClock() {
      long now = System.currentTimeMillis();
      long currentMinute = Math.floorDiv(now, 60000);
      if (currentMinute != this.lastMinute) {
         long localMinute = Math.floorDiv(now + this.clockZone.getOffset(now), 60000);
         int dayMinute = (int)Math.floorMod(localMinute, 1440);
         this.hour = dayMinute / 60;
         this.minute = dayMinute % 60;
         this.lastMinute = currentMinute;
      }
   }

   private void text(SdfFont font, String text, float x, float y) {
      float textY = y + (129 - font.getRenderer().getMetrics().getLineHeight() * FONT_SIZE) * 0.5F;
      GuiDrawing.drawText(font, text, x, textY, FONT_SIZE, TEXT);
   }

   private static WatermarkStyle style() {
      return DimasikClient.getInstance().getManagers().getModules().getHud().getWatermark();
   }

   private void rect(float x, float y, float w, float h, float r, int color) {
      GuiDrawing.drawRoundedRect(x, y, w, h, corners.set(r), fill.set(color));
   }

   private void drawPanels(WatermarkStyle style, float x, float y, float scale, int accent) {
      // [!] A single continuous surface per tile. No independently rounded atlas slices.
      float blur = style.blur(), glass = style.glass(), liquid = style.liquid(), dark = style.darkness();
      boolean shader = false;
      if (blur > 0 || glass > 0 || liquid > 0 || dark > 0 || style.rim() > 0 || style.tint() > 0) {
         GuiDrawing.flushPending();
         float start = editor.panelLeft[0], end = start + editor.panelWidth[0];
         for (int i = 1; i < layout.panels; i++) {
            start = Math.min(start, editor.panelLeft[i]);
            end = Math.max(end, editor.panelLeft[i] + editor.panelWidth[i]);
         }
         shader = WatermarkBackdrop.begin(blur, glass, liquid, dark, style.rim(), style.speed(), style.tint(), accent,
            x + start * scale, y, x + end * scale, y + (WatermarkLayout.STEP + WatermarkLayout.HEIGHT) * scale);
      } else {
         WatermarkBackdrop.release();
      }
      float h = WatermarkLayout.HEIGHT * scale;
      for (int i = 0; i < layout.panels; i++) {
         float left = x + editor.panelLeft[i] * scale, top = y + layout.panelY[i] * scale;
         float w = editor.panelWidth[i] * scale, r = layout.radius[i] * scale;
         if (shader) {
            shader = WatermarkBackdrop.panel(left, top, w, h, r);
         }
         if (!shader) {
            int alpha = Math.round(150 + 100 * dark);
            rect(left, top, w, h, r, (alpha << 24) | 0x101218);
         }
      }
   }

   private void drawGuide(float x, float y, int accent) {
      int id = editor.item;
      if (id < 0 || editor.progress <= 0) return;
      float left = x + layout.x[id], top = y + layout.y[id], width = layout.size[id];
      float progress = editor.progress * editor.progress * (3 - 2 * editor.progress);
      int rgb = accent & 0xFFFFFF;
      if (editor.detached && !editor.validDrop) return;
      float pulse = editor.detached ? (float)Math.sin(System.nanoTime() * 8e-9) * 10 : 0;
      rect(left - 10, top + 11, width + 20, 107, 30, (Math.round(44 * progress + pulse) << 24) | rgb);
      rect(left, top + 111, width * progress, 5, 2.5F, accent);
   }

   boolean pressItem(float x, float y) {
      if (editor.item >= 0) editor.finish(layout, false);
      return editor.press(layout, method_435__float(), method_41c__float(),
         method_419__float() * WatermarkLayout.HUD_SCALE, x, y, System.nanoTime());
   }

   boolean moveItem(HudRenderEvent event) {
      if (editor.item < 0) return false;
      if (MC.level == null || MC.player == null || MC.getConnection() == null
         || !DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected("Логотип")) {
         editor.finish(layout, false);
         return false;
      }
      return editor.move(layout, event.getMouseX(), event.getMouseY(), System.nanoTime());
   }

   @Override
   public float method_41c__float() {
      return this.必(this.method_49__float()
         + Math.max(HudObstacleAvoidance.getElementYOffset(this), this.timedAnimation.getValue()));
   }

   @Override
   public float method_49__float() {
      if (this.watermarkPositionSetting.is(CUSTOM)) {
         return super.method_49__float();
      }
      float margin = 5 * (float)MC.getWindow().getGuiScale();
      boolean bottom = this.watermarkPositionSetting.is(BOTTOM_LEFT)
         || this.watermarkPositionSetting.is(BOTTOM_CENTER) || this.watermarkPositionSetting.is(BOTTOM_RIGHT);
      return this.必(bottom ? MC.getWindow().getScreenHeight() - this.у诶() - margin : margin);
   }

   @Override
   public float уЖ() {
      if (this.watermarkPositionSetting.is(CUSTOM)) {
         return super.уЖ();
      }
      float margin = 5 * (float)MC.getWindow().getGuiScale();
      if (this.watermarkPositionSetting.is(TOP_CENTER) || this.watermarkPositionSetting.is(BOTTOM_CENTER)) {
         return this.衣((MC.getWindow().getScreenWidth() - this.уе()) * 0.5F);
      }
      return this.衣(this.watermarkPositionSetting.is(TOP_RIGHT) || this.watermarkPositionSetting.is(BOTTOM_RIGHT)
         ? MC.getWindow().getScreenWidth() - this.уе() - margin : margin);
   }

   void drawPlacementPreview(float x, float y, int fill, int stroke) {
      float scale = this.method_419__float() * WatermarkLayout.HUD_SCALE;
      for (int i = 0; i < layout.panels; i++) {
         previewPanel(x + layout.panelX[i] * scale, y + layout.panelY[i] * scale,
            layout.panelWidth[i] * scale, WatermarkLayout.HEIGHT * scale, layout.radius[i] * scale, fill, stroke);
      }
   }

   private static void previewPanel(float x, float y, float width, float height, float radius, int fill, int stroke) {
      GuiDrawing.drawRoundedRect(x, y, width, height, radius, fill);
      GuiDrawing.drawOutline(x, y, width, height, 1.25F, radius, stroke);
   }

   @Override
   public boolean containsHudPoint(float mouseX, float mouseY) {
      if (!super.мБ()) {
         return false;
      }
      float scale = this.method_419__float() * WatermarkLayout.HUD_SCALE;
      return this.layout.containsPoint((mouseX - this.method_435__float()) / scale,
         (mouseY - this.method_41c__float()) / scale);
   }

   @Override
   public void onHudDragStarted() {
      // [!] Presets are starting positions, not a drag lock. Keep the current anchor.
      if (!this.watermarkPositionSetting.is(CUSTOM)) {
         float x = this.уЖ();
         float y = this.method_49__float();
         this.watermarkPositionSetting.selectByName(CUSTOM);
         this.method_39_35(x);
         this.о(y);
      }
   }

   @Override
   public boolean mouseClicked(float x, float y, int button) {
      if (this.getSettingsPopup() == null) {
         return false;
      }
      if (button == 1 && this.containsHudPoint(x, y)) {
         this.getSettingsPopup().toggleAt(x, y);
         return true;
      }
      return this.getSettingsPopup().mouseClicked(x, y, button);
   }

   @Override
   public void closeInteractions() {
      editor.finish(layout, false);
      if (this.getSettingsPopup() != null) {
         this.getSettingsPopup().close();
      }
   }

   @Override
   public void releaseMouse() {
      if (editor.detached) {
         // The release can occur between two render events.
         editor.move(layout, (float)MC.mouseHandler.xpos(), (float)MC.mouseHandler.ypos(), System.nanoTime());
      }
      if (editor.finish(layout, true)) {
         appliedOrder = layout.encode();
         style().order.setValue(appliedOrder);
      }
      if (this.getSettingsPopup() != null) {
         this.getSettingsPopup().releaseMouse();
      }
   }
}
