package sg.ec;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;
import sg.ec.render.HudModule;

/**
 * Pill-style ArrayList HUD sharing Watermark's shader backdrop
 * (Blur / Glass / LiquidGlass / Darkness / accent tint).
 * Each enabled module renders in its own rounded pill separated by the configured gap.
 */
public class ArrayListHud extends HudElement {
   private static final String ELEMENT_ID = "ArrayList";
   private static final String ELEMENT_OPTION = "ArrayList";
   private static final String PREVIEW_LABEL = "ArrayList";
   private static final String ELLIPSIS = "...";

   // Match WatermarkLayout and KeybindsHud 4x reference units for crisp SDF glyphs and radii.
   private static final float HUD_SCALE = 0.25F;
   private static final float REF_PER_PX = 1.0F / HUD_SCALE;
   private static final float DEFAULT_SPACING_PX = 5.0F;
   private static final float ROW_HEIGHT = 96.0F;
   private static final float ROW_RADIUS = 28.0F;
   private static final int ROW_FONT_SIZE = 48;

   private static final float NAME_PAD_X = 44.0F;
   private static final float ACCENT_INSET = 24.0F;
   private static final float ACCENT_WIDTH = 10.0F;
   private static final float ACCENT_HEIGHT = 48.0F;
   private static final float ACCENT_RADIUS = 5.0F;
   private static final float ACCENT_TEXT_GAP = 26.0F;
   private static final float MAX_TEXT_WIDTH = 720.0F;
   private static final float MIN_PANEL_WIDTH = 160.0F;
   private static final float SLIDE_OFFSET = 48.0F;

   private static final int FALLBACK_RGB = 0x101218;
   private static final int TEXT_COLOR = 0xFFFFFFFF;
   private static final int ACCENT_STEP_OFFSET = 120;

   private final TimedAnimation widthAnim = new TimedAnimation(0.0F, 15.0F);
   private final TimedAnimation heightAnim = new TimedAnimation(0.0F, 15.0F);
   private final TimedAnimation visibilityAnim = new TimedAnimation(0.0F, 10.0F);

   private final Map<Module, RowAnim> rowMap = new HashMap<>();
   private final List<RowAnim> rowList = new ArrayList<>();
   private final List<RowAnim> sortedRows = new ArrayList<>();

   private final Matrix4f renderMatrix = new Matrix4f();
   private final Vector4f radii = new Vector4f();
   private final Vector4i fillColor = new Vector4i();
   private final SdfFont[] contentFonts = new SdfFont[1];

   private SdfFont measuredFont;
   private float verticalCenter;
   private float ellipsisWidth;
   private float previewTextWidth;
   private float previewPanelWidth;

   private boolean alignRight = true;
   private float rightAnchorX = Float.NaN;
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::onHudRender;

   public ArrayListHud() {
      super(ELEMENT_ID, 1740.0F, 44.0F, 92.0F, ROW_HEIGHT * HUD_SCALE);
   }

   public void onHudRender(HudRenderEvent event) {
      if (MC.player == null || MC.level == null || MC.gui == null) {
         this.resetWhenHidden();
         return;
      }

      HudModule hud = DimasikClient.getInstance().getManagers().getModules().getHud();
      if (hud == null || !hud.getElementsSetting().isSelected(ELEMENT_OPTION)) {
         this.resetWhenHidden();
         return;
      }

      SdfFont font = MessengerFonts.get(600);
      this.ensureMetrics(font);

      MultiToggleSetting hiddenCategories = hud.getArrayListHiddenCategoriesSetting();
      float spacingRef = safeSpacingPx(hud.getArrayListSpacingSetting()) * REF_PER_PX;
      float rowStep = ROW_HEIGHT + spacingRef;

      this.syncRows(font, hiddenCategories, rowStep);

      boolean hasVisibleRows = !this.sortedRows.isEmpty();
      boolean previewOnly = this.rowList.isEmpty();
      boolean shouldShow = hasVisibleRows || MC.gui.screen() instanceof ChatScreen;
      this.visibilityAnim.update(shouldShow ? 1.0F : 0.0F);
      float visibility = this.visibilityAnim.getValue();
      if (!shouldShow && visibility <= 0.001F) {
         this.resetWhenHidden();
         return;
      }

      float targetWidthRef;
      float targetHeightRef;
      if (previewOnly) {
         targetWidthRef = this.previewPanelWidth;
         targetHeightRef = ROW_HEIGHT;
      } else if (hasVisibleRows) {
         targetWidthRef = this.sortedRows.get(0).panelWidth;
         targetHeightRef = this.sortedRows.size() * rowStep - spacingRef;
      } else {
         float widestExiting = 0.0F;
         for (int i = 0; i < this.rowList.size(); i++) {
            float width = this.rowList.get(i).panelWidth;
            if (width > widestExiting) {
               widestExiting = width;
            }
         }
         targetWidthRef = widestExiting > 0.0F ? widestExiting : this.previewPanelWidth;
         targetHeightRef = ROW_HEIGHT;
      }

      this.widthAnim.update(targetWidthRef * HUD_SCALE);
      this.heightAnim.update(targetHeightRef * HUD_SCALE);
      this.п(this.widthAnim.getValue());
      this.О(this.heightAnim.getValue());
      this.updateAlignment();

      float screenX = this.method_435__float();
      float screenY = this.method_41c__float();
      float renderScale = this.method_419__float() * HUD_SCALE;
      float widthRef = this.widthAnim.getValue() * REF_PER_PX;

      GuiRenderContext.setMatrix(this.renderMatrix.identity());
      this.drawPanels(hud.getWatermark(), screenX, screenY, renderScale, widthRef, visibility, previewOnly);

      this.contentFonts[0] = font;
      GuiRenderContext.pushScale(screenX, screenY, renderScale);
      GuiDrawing.beginBatch(this.contentFonts);
      try {
         if (previewOnly) {
            this.drawSingleContent(font, screenX, screenY, widthRef, this.previewPanelWidth, PREVIEW_LABEL, 0.0F, visibility, 0);
         } else {
            for (int i = 0; i < this.rowList.size(); i++) {
               RowAnim row = this.rowList.get(i);
               float effectiveAlpha = visibility * row.alpha.getValue();
               if (effectiveAlpha <= 0.001F) {
                  continue;
               }
               float rowY = screenY + row.offsetY.getValue();
               this.drawSingleContent(
                  font,
                  screenX,
                  rowY,
                  widthRef,
                  row.panelWidth,
                  row.displayName,
                  row.slideX.getValue(),
                  effectiveAlpha,
                  row.sortIndex
               );
            }
         }
      } finally {
         GuiDrawing.endBatch(this.contentFonts);
         GuiRenderContext.resetOpacity();
         GuiRenderContext.popTransform();
      }
   }

   private void resetWhenHidden() {
      this.rowList.clear();
      this.rowMap.clear();
      this.sortedRows.clear();
      this.п(0.0F);
      this.О(0.0F);
   }

   private void ensureMetrics(SdfFont font) {
      if (this.measuredFont == font) {
         return;
      }
      this.measuredFont = font;
      this.verticalCenter = font.getRenderer().getVerticalCenter(ROW_FONT_SIZE);
      this.ellipsisWidth = font.getRenderer().getWidth(ELLIPSIS, ROW_FONT_SIZE, 0.0F);
      this.previewTextWidth = font.getRenderer().getWidth(PREVIEW_LABEL, ROW_FONT_SIZE, 0.0F);
      this.previewPanelWidth = computePanelWidth(this.previewTextWidth);
      for (int i = 0; i < this.rowList.size(); i++) {
         this.rowList.get(i).layoutDirty = true;
      }
   }

   private void syncRows(SdfFont font, MultiToggleSetting hiddenCategories, float rowStep) {
      for (int i = 0; i < this.rowList.size(); i++) {
         this.rowList.get(i).seen = false;
      }
      this.sortedRows.clear();

      float exitSlide = this.alignRight ? SLIDE_OFFSET : -SLIDE_OFFSET;
      ModuleRegistry modules = DimasikClient.getInstance().getManagers().getModules();
      for (int i = 0; i < modules.size(); i++) {
         Module module = modules.get(i);
         if (module == null || !module.isEnabled() || isCategoryHidden(hiddenCategories, module.getCategory())) {
            continue;
         }
         RowAnim row = this.rowMap.get(module);
         if (row == null) {
            row = new RowAnim(module, exitSlide, this.sortedRows.size() * rowStep);
            this.rowMap.put(module, row);
            this.rowList.add(row);
         }
         if (row.layoutDirty) {
            row.measure(font, this.ellipsisWidth);
         }
         row.seen = true;
         this.sortedRows.add(row);
      }

      // Insertion sort by descending pill width (then name) with zero allocations.
      for (int i = 1; i < this.sortedRows.size(); i++) {
         RowAnim current = this.sortedRows.get(i);
         int j = i - 1;
         while (j >= 0 && compareRows(current, this.sortedRows.get(j)) < 0) {
            this.sortedRows.set(j + 1, this.sortedRows.get(j));
            j--;
         }
         this.sortedRows.set(j + 1, current);
      }

      for (int i = 0; i < this.sortedRows.size(); i++) {
         RowAnim row = this.sortedRows.get(i);
         row.sortIndex = i;
         row.alpha.update(1.0F);
         row.slideX.update(0.0F);
         row.offsetY.update(i * rowStep);
      }

      for (int i = this.rowList.size() - 1; i >= 0; i--) {
         RowAnim row = this.rowList.get(i);
         if (!row.seen) {
            if (row.layoutDirty) {
               row.measure(font, this.ellipsisWidth);
            }
            row.alpha.update(0.0F);
            row.slideX.update(exitSlide);
            if (row.alpha.isFinished() && row.slideX.isFinished()) {
               this.rowMap.remove(row.module);
               this.rowList.remove(i);
            }
         }
      }
   }

   private void updateAlignment() {
      if (MC.getWindow() == null) {
         return;
      }
      // Do not flip left/right anchor mid-drag or pills teleport across the cursor.
      HudLayout hudLayout = DimasikClient.getInstance().getManagers().getHudLayout();
      if (hudLayout != null && hudLayout.method_49__boolean(this)) {
         if (this.alignRight) {
            this.rightAnchorX = super.уЖ() + this.уе();
         }
         return;
      }
      float screenWidth = (float)MC.getWindow().getScreenWidth();
      float currentX = this.уЖ();
      float center = currentX + this.уе() * 0.5F;
      boolean wantRight = center >= screenWidth * 0.5F;
      if (wantRight != this.alignRight) {
         if (wantRight) {
            super.method_39_35(currentX);
            this.rightAnchorX = currentX + this.уе();
         } else {
            super.method_39_35(currentX);
            this.rightAnchorX = Float.NaN;
         }
         this.alignRight = wantRight;
      } else if (wantRight && Float.isNaN(this.rightAnchorX)) {
         this.rightAnchorX = currentX + this.уе();
      }
   }

   private void drawPanels(
      WatermarkStyle style,
      float x,
      float y,
      float scale,
      float widthRef,
      float visibility,
      boolean previewOnly
   ) {
      float rowHeightPx = ROW_HEIGHT * scale;
      float rowRadiusPx = ROW_RADIUS * scale;
      float minX = Float.POSITIVE_INFINITY;
      float minY = Float.POSITIVE_INFINITY;
      float maxX = Float.NEGATIVE_INFINITY;
      float maxY = Float.NEGATIVE_INFINITY;

      if (previewOnly) {
         float left = x + this.computePanelOffsetX(widthRef, this.previewPanelWidth, 0.0F) * scale;
         minX = left;
         minY = y;
         maxX = left + this.previewPanelWidth * scale;
         maxY = y + rowHeightPx;
      } else {
         for (int i = 0; i < this.rowList.size(); i++) {
            RowAnim row = this.rowList.get(i);
            if (row.alpha.getValue() <= 0.001F) {
               continue;
            }
            float left = x + this.computePanelOffsetX(widthRef, row.panelWidth, row.slideX.getValue()) * scale;
            float top = y + row.offsetY.getValue() * scale;
            float right = left + row.panelWidth * scale;
            float bottom = top + rowHeightPx;
            if (left < minX) minX = left;
            if (top < minY) minY = top;
            if (right > maxX) maxX = right;
            if (bottom > maxY) maxY = bottom;
         }
      }

      if (!(maxX > minX && maxY > minY)) {
         return;
      }

      float blur = style.blur();
      float glass = style.glass();
      float liquid = style.liquid();
      float dark = style.darkness();
      boolean shader = false;
      if (blur > 0.0F || glass > 0.0F || liquid > 0.0F || dark > 0.0F || style.rim() > 0.0F || style.tint() > 0.0F) {
         GuiDrawing.flushPending();
         int accent = ColorUtils.animatedAccent(0) | 0xFF000000;
         shader = WatermarkBackdrop.begin(
            blur, glass, liquid, dark, style.rim(), style.speed(), style.tint(), accent,
            minX, minY, maxX, maxY
         );
      }

      GuiRenderContext.resetOpacity();
      if (previewOnly) {
         float left = x + this.computePanelOffsetX(widthRef, this.previewPanelWidth, 0.0F) * scale;
         this.drawTile(shader, left, y, this.previewPanelWidth * scale, rowHeightPx, rowRadiusPx, dark, visibility);
      } else {
         for (int i = 0; i < this.rowList.size(); i++) {
            RowAnim row = this.rowList.get(i);
            float panelOpacity = visibility * row.alpha.getValue();
            if (panelOpacity <= 0.001F) {
               continue;
            }
            float left = x + this.computePanelOffsetX(widthRef, row.panelWidth, row.slideX.getValue()) * scale;
            float top = y + row.offsetY.getValue() * scale;
            shader = this.drawTile(shader, left, top, row.panelWidth * scale, rowHeightPx, rowRadiusPx, dark, panelOpacity);
         }
      }
   }

   private boolean drawTile(boolean shader, float x, float y, float w, float h, float r, float dark, float opacity) {
      if (opacity <= 0.001F) {
         return shader;
      }
      if (shader) {
         shader = WatermarkBackdrop.panel(x, y, w, h, r, opacity);
      }
      if (!shader) {
         int alpha = Math.round((150.0F + 100.0F * dark) * Math.clamp(opacity, 0.0F, 1.0F));
         if (alpha > 0) {
            GuiDrawing.drawRoundedRect(x, y, w, h, this.radii.set(r), this.fillColor.set((alpha << 24) | FALLBACK_RGB));
         }
      }
      return shader;
   }

   private void drawSingleContent(
      SdfFont font,
      float originX,
      float rowY,
      float widthRef,
      float panelWidth,
      String text,
      float slideX,
      float alpha,
      int accentIndex
   ) {
      float panelLeft = originX + this.computePanelOffsetX(widthRef, panelWidth, slideX);
      float accentBarY = rowY + (ROW_HEIGHT - ACCENT_HEIGHT) * 0.5F;
      float accentBarX;
      float textX;
      if (this.alignRight) {
         accentBarX = panelLeft + panelWidth - ACCENT_INSET - ACCENT_WIDTH;
         textX = panelLeft + NAME_PAD_X;
      } else {
         accentBarX = panelLeft + ACCENT_INSET;
         textX = accentBarX + ACCENT_WIDTH + ACCENT_TEXT_GAP;
      }
      float textY = rowY + ROW_HEIGHT * 0.5F - this.verticalCenter;
      int accentColor = ColorUtils.animatedAccent(accentIndex * ACCENT_STEP_OFFSET) | 0xFF000000;

      GuiRenderContext.setOpacity(alpha * 255.0F);
      GuiDrawing.drawRoundedRect(
         accentBarX, accentBarY, ACCENT_WIDTH, ACCENT_HEIGHT, this.radii.set(ACCENT_RADIUS), this.fillColor.set(accentColor)
      );
      GuiDrawing.drawText(font, text, textX, textY, ROW_FONT_SIZE, TEXT_COLOR);
   }

   private float computePanelOffsetX(float widthRef, float panelWidth, float slideX) {
      return (this.alignRight ? widthRef - panelWidth : 0.0F) + slideX;
   }

   @Override
   public void method_39_35(float x) {
      if (this.alignRight && !Float.isNaN(this.rightAnchorX)) {
         this.rightAnchorX = x + this.уе();
      }
      super.method_39_35(x);
   }

   @Override
   public float уЖ() {
      return this.alignRight && !Float.isNaN(this.rightAnchorX)
         ? this.衣(this.rightAnchorX - this.уе())
         : super.уЖ();
   }

   @Override
   public float method_435__float() {
      return this.alignRight && !Float.isNaN(this.rightAnchorX)
         ? this.衣(this.衣(this.rightAnchorX - this.уе()) + HudObstacleAvoidance.getElementXOffset(this))
         : super.method_435__float();
   }

   private static boolean isCategoryHidden(MultiToggleSetting hiddenCategories, ModuleCategory category) {
      return hiddenCategories != null && category != null && hiddenCategories.isSelected(category.getDisplayName());
   }

   private static float safeSpacingPx(SliderSetting setting) {
      if (setting == null) {
         return DEFAULT_SPACING_PX;
      }
      float value = setting.getValue();
      return Float.isFinite(value) ? Math.clamp(value, setting.getMinimum(), setting.getMaximum()) : DEFAULT_SPACING_PX;
   }

   private static float computePanelWidth(float textWidth) {
      return Math.max(MIN_PANEL_WIDTH, NAME_PAD_X + textWidth + ACCENT_TEXT_GAP + ACCENT_WIDTH + ACCENT_INSET);
   }

   private static int compareRows(RowAnim a, RowAnim b) {
      int widthOrder = Float.compare(b.panelWidth, a.panelWidth);
      return widthOrder != 0 ? widthOrder : a.displayName.compareToIgnoreCase(b.displayName);
   }

   private static String truncateWithEllipsis(SdfFont font, String text, float size, float maxWidth, float ellipsisWidth) {
      if (text == null || text.isEmpty()) {
         return "";
      }
      if (font.getRenderer().getWidth(text, size, 0.0F) <= maxWidth) {
         return text;
      }
      float limit = Math.max(0.0F, maxWidth - ellipsisWidth);
      int end = text.length();
      while (end > 0 && font.getRenderer().getWidth(text.substring(0, end), size, 0.0F) > limit) {
         end--;
      }
      return end <= 0 ? ELLIPSIS : text.substring(0, end) + ELLIPSIS;
   }

   private static final class RowAnim {
      final Module module;
      final TimedAnimation alpha;
      final TimedAnimation slideX;
      final TimedAnimation offsetY;
      boolean seen;
      boolean layoutDirty = true;
      int sortIndex;
      String displayName = "";
      float panelWidth;

      RowAnim(Module module, float initialSlideX, float initialY) {
         this.module = module;
         this.alpha = new TimedAnimation(0.0F, 15.0F);
         this.slideX = new TimedAnimation(initialSlideX, 15.0F);
         this.offsetY = new TimedAnimation(initialY, 15.0F);
      }

      void measure(SdfFont font, float ellipsisWidth) {
         this.displayName = truncateWithEllipsis(font, this.module.getName(), ROW_FONT_SIZE, MAX_TEXT_WIDTH, ellipsisWidth);
         float textWidth = font.getRenderer().getWidth(this.displayName, ROW_FONT_SIZE, 0.0F);
         this.panelWidth = computePanelWidth(textWidth);
         this.layoutDirty = false;
      }
   }
}
