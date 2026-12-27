package sg.ec;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.joml.Vector4i;
import sg.ec.render.HudModule;

/**
 * Pill-style Keybinds HUD matching the attached layout while sharing Watermark's
 * theme shader backdrop (Blur / Glass / LiquidGlass / Darkness / accent tint).
 */
public class KeybindsHud extends HudElement implements HudInteractionHandler {
   private static final String ELEMENT_ID = "Keybinds";
   private static final String ELEMENT_OPTION = "Горячие клавиши";
   private static final String TITLE_TEXT = "Keybinds";
   private static final String KEYBOARD_ICON = "@";
   private static final String EMPTY_KEY_LABEL = "None";
   private static final String ELLIPSIS = "...";
   private static final String EDIT_HINT_TEXT = "Двойной клик — настроить заголовок";

   // Match WatermarkLayout's 4x reference space so SDF glyphs and rounded corners stay crisp.
   private static final float HUD_SCALE = 0.25F;
   private static final float HEADER_HEIGHT = 112.0F;
   private static final float ICON_PANEL_WIDTH = 120.0F;
   private static final float HEADER_RADIUS = 32.0F;
   private static final float ROW_HEIGHT = 96.0F;
   private static final float ROW_RADIUS = 28.0F;
   private static final float ROW_GAP = 20.0F;
   private static final float COLUMN_GAP = 22.0F;
   private static final float ROW_STEP = ROW_HEIGHT + ROW_GAP;

   private static final int TITLE_FONT_SIZE = 54;
   private static final int ROW_FONT_SIZE = 48;
   private static final int ICON_FONT_SIZE = 58;

   private static final float TITLE_PAD_X = 56.0F;
   private static final float TITLE_MIN_WIDTH = 440.0F;
   private static final float TITLE_MAX_AUTO_WIDTH = 560.0F;
   private static final float NAME_PAD_X = 48.0F;
   private static final float NAME_MIN_WIDTH = 188.0F;
   private static final float NAME_MAX_TEXT_WIDTH = 336.0F;
   private static final float KEY_PAD_X = 36.0F;
   private static final float KEY_MIN_WIDTH = 104.0F;

   private static final float ROW_SLIDE_OFFSET = 40.0F;
   private static final float HINT_FONT_SIZE = 12.0F;
   private static final float HINT_HEIGHT = 20.0F;
   private static final float HINT_MARGIN = 6.0F;
   private static final float HINT_EDGE_PADDING = 2.0F;
   private static final int FALLBACK_RGB = 0x101218;
   private static final int TITLE_COLOR = 0xFFFFFFFF;
   private static final int ICON_COLOR = 0xFFFFFFFF;
   private static final int NAME_COLOR = 0xFFE2E6EC;
   private static final int KEY_COLOR = 0xFFFFFFFF;
   private static final long DOUBLE_CLICK_MS = 450L;

   private final TimedAnimation widthAnim = new TimedAnimation(0.0F, 15.0F);
   private final TimedAnimation heightAnim = new TimedAnimation(0.0F, 15.0F);
   private final TimedAnimation visibilityAnim = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation editAnim = new TimedAnimation(0.0F, 12.0F);
   private final TimedAnimation hintAnim = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation bottomAnim = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation headerHoverAnim = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation rowCountAnim = new TimedAnimation(0.0F, 15.0F);
   private final ThemePanelPlacementEditor placementEditor = new ThemePanelPlacementEditor();

   private final Map<DisplayBinding, RowAnim> rowMap = new HashMap<>();
   private final List<RowAnim> rowList = new ArrayList<>();
   private final List<DisplayBinding> visibleBindings = new ArrayList<>();
   private final List<BindingSource> cachedSources = new ArrayList<>();
   private final Map<Module, Integer> settingCounts = new IdentityHashMap<>();
   private List<Module> lastModules = List.of();
   private long lastRevision = Long.MIN_VALUE;

   private final Matrix4f renderMatrix = new Matrix4f();
   private final Vector4f radii = new Vector4f();
   private final Vector4i fillColor = new Vector4i();
   private final SdfFont[] contentFonts = new SdfFont[2];
   private final SdfFont[] overlayFonts = new SdfFont[1];

   private SdfFont measuredTextFont;
   private SdfFont measuredIconFont;
   private float titleTextWidth;
   private float titleVerticalCenter;
   private float rowVerticalCenter;
   private float ellipsisWidth;
   private float iconWidth;
   private float iconVerticalCenter;

   private boolean editingHeader;
   private boolean draggingHeader;
   private boolean headerAtBottom;
   private float bottomAnchorY = Float.NaN;
   private int activeRowCount;
   private long lastClickMs;
   private final EventListener<HudRenderEvent> hudRenderEventListener = this::method_34_427;

   public KeybindsHud() {
      super(ELEMENT_ID, 239.0F, 820.0F, (ICON_PANEL_WIDTH + COLUMN_GAP + TITLE_MIN_WIDTH) * HUD_SCALE, HEADER_HEIGHT * HUD_SCALE);
   }

   public void method_34_427(HudRenderEvent event) {
      if (MC.player == null || MC.level == null || MC.gui == null) {
         this.resetWhenHidden();
         return;
      }

      HudModule hud = DimasikClient.getInstance().getManagers().getModules().getHud();
      if (hud == null || !hud.getElementsSetting().isSelected(ELEMENT_OPTION)) {
         this.resetWhenHidden();
         return;
      }

      List<DisplayBinding> bindings = this.collectActiveBindings();
      boolean shouldShow = MC.gui.screen() instanceof ChatScreen || !bindings.isEmpty();
      this.visibilityAnim.update(shouldShow ? 1.0F : 0.0F);
      float visibility = this.visibilityAnim.getValue();
      if (!shouldShow && visibility <= 0.001F) {
         this.resetWhenHidden();
         return;
      }

      SdfFont textFont = MessengerFonts.get(600);
      SdfFont iconFont = SdfFonts.icons();
      this.ensureMetrics(textFont, iconFont);

      this.syncRows(bindings, textFont);

      int rowCount = bindings.size();
      float maxRowWidth = 0.0F;
      for (int i = 0; i < this.rowList.size(); i++) {
         RowAnim row = this.rowList.get(i);
         if (row.seen) {
            float rowTotalWidth = row.namePanelWidth + COLUMN_GAP + row.keyPanelWidth;
            if (rowTotalWidth > maxRowWidth) {
               maxRowWidth = rowTotalWidth;
            }
         }
      }

      float baseTitleWidth = Math.max(TITLE_MIN_WIDTH, this.titleTextWidth + TITLE_PAD_X * 2.0F);
      float desiredTitleWidth = maxRowWidth - ICON_PANEL_WIDTH - COLUMN_GAP;
      float titlePanelWidth = Math.max(baseTitleWidth, Math.min(desiredTitleWidth, TITLE_MAX_AUTO_WIDTH));
      float headerTotalWidth = ICON_PANEL_WIDTH + COLUMN_GAP + titlePanelWidth;
      float targetWidthRef = Math.max(headerTotalWidth, maxRowWidth);
      float targetHeightRef = rowCount == 0
         ? HEADER_HEIGHT
         : HEADER_HEIGHT + ROW_GAP + rowCount * ROW_STEP - ROW_GAP;

      this.activeRowCount = rowCount;
      this.widthAnim.update(targetWidthRef * HUD_SCALE);
      this.heightAnim.update(targetHeightRef * HUD_SCALE);
      this.п(this.widthAnim.getValue());
      this.О(this.heightAnim.getValue());

      float screenX = this.method_435__float();
      float screenY = this.method_41c__float();
      float hudScale = this.method_419__float();
      float renderScale = hudScale * HUD_SCALE;
      boolean allowInteract = MC.gui.screen() == null || MC.gui.screen() instanceof ChatScreen;
      boolean hovered = allowInteract && ScreenProjection.containsPoint(
         event.getMouseX(), event.getMouseY(), screenX, screenY, this.уе(), this.у诶()
      );

      if (this.draggingHeader && allowInteract) {
         float thresholdY = screenY + this.у诶() * 0.5F + (this.headerAtBottom ? -4.0F : 4.0F) * hudScale;
         boolean wantBottom = event.getMouseY() > thresholdY;
         if (wantBottom != this.headerAtBottom) {
            this.setHeaderAtBottom(wantBottom);
         }
      }

      this.bottomAnim.update(rowCount > 0 && this.headerAtBottom ? 1.0F : 0.0F);
      this.rowCountAnim.update((float)rowCount);
      this.headerHoverAnim.update(hovered && this.editingHeader && this.isPointInHeader(event.getMouseY(), screenY) ? 1.0F : 0.0F);
      this.editAnim.update(this.editingHeader ? 1.0F : 0.0F);
      HudLayout hudLayout = DimasikClient.getInstance().getManagers().getHudLayout();
      boolean beingDragged = hudLayout != null && hudLayout.method_49__boolean(this);
      this.hintAnim.update(hovered && !this.editingHeader && !beingDragged && !this.draggingHeader ? 1.0F : 0.0F);

      float bottomFactor = rowCount == 0 ? 0.0F : this.bottomAnim.getValue();
      float headerYRef = bottomFactor * (this.rowCountAnim.getValue() * ROW_STEP);
      float rowsStartYRef = (1.0F - bottomFactor) * (HEADER_HEIGHT + ROW_GAP);
      float headerHover = this.headerHoverAnim.getValue();
      float headerWobbleY = (float)Math.sin((double)System.currentTimeMillis() / 300.0) * 4.8F * headerHover;

      GuiRenderContext.setMatrix(this.renderMatrix.identity());
      this.drawPanels(hud.getWatermark(), screenX, screenY, renderScale, visibility, headerYRef + headerWobbleY, titlePanelWidth, rowsStartYRef);

      this.contentFonts[0] = textFont;
      this.contentFonts[1] = iconFont;
      GuiRenderContext.pushScale(screenX, screenY, renderScale);
      GuiDrawing.beginBatch(this.contentFonts);
      try {
         this.drawHeaderContent(textFont, iconFont, screenX, screenY + headerYRef + headerWobbleY, visibility);
         this.drawRowContents(textFont, screenX, screenY + rowsStartYRef, visibility);
      } finally {
         GuiDrawing.endBatch(this.contentFonts);
         GuiRenderContext.resetOpacity();
         GuiRenderContext.popTransform();
      }

      if (this.editAnim.getValue() > 0.01F || this.hintAnim.getValue() > 0.01F) {
         this.overlayFonts[0] = SdfFonts.medium();
         this.зШ();
         GuiDrawing.beginBatch(this.overlayFonts);
         try {
            if (this.editAnim.getValue() > 0.01F) {
               ThemePanelPlacementEditor.и(
                  screenX,
                  screenY + headerYRef * HUD_SCALE,
                  headerTotalWidth * HUD_SCALE,
                  this.editAnim.getValue(),
                  headerHover,
                  this.draggingHeader
               );
            }
            this.drawHint(screenX, screenY, this.widthAnim.getValue(), this.heightAnim.getValue(), visibility);
         } finally {
            GuiDrawing.endBatch(this.overlayFonts);
            GuiRenderContext.resetOpacity();
            this.зЯ();
         }
      }
   }

   private void resetWhenHidden() {
      this.rowList.clear();
      this.rowMap.clear();
      this.activeRowCount = 0;
      this.п(0.0F);
      this.О(0.0F);
   }

   private void ensureMetrics(SdfFont textFont, SdfFont iconFont) {
      if (this.measuredTextFont != textFont) {
         this.measuredTextFont = textFont;
         this.titleTextWidth = textFont.getRenderer().getWidth(TITLE_TEXT, TITLE_FONT_SIZE, 0.0F);
         this.titleVerticalCenter = textFont.getRenderer().getTextVerticalCenter(TITLE_TEXT, TITLE_FONT_SIZE);
         this.rowVerticalCenter = textFont.getRenderer().getVerticalCenter(ROW_FONT_SIZE);
         this.ellipsisWidth = textFont.getRenderer().getWidth(ELLIPSIS, ROW_FONT_SIZE, 0.0F);
         for (int i = 0; i < this.rowList.size(); i++) {
            this.rowList.get(i).layoutDirty = true;
         }
      }
      if (this.measuredIconFont != iconFont) {
         this.measuredIconFont = iconFont;
         this.iconWidth = iconFont.getRenderer().getGlyphWidth(KEYBOARD_ICON.charAt(0), ICON_FONT_SIZE);
         this.iconVerticalCenter = iconFont.getRenderer().getTextVerticalCenter(KEYBOARD_ICON, ICON_FONT_SIZE);
      }
   }

   private void syncRows(List<DisplayBinding> bindings, SdfFont textFont) {
      for (int i = 0; i < this.rowList.size(); i++) {
         this.rowList.get(i).seen = false;
      }

      float exitSlide = this.headerAtBottom ? ROW_SLIDE_OFFSET : -ROW_SLIDE_OFFSET;
      for (int i = 0; i < bindings.size(); i++) {
         DisplayBinding binding = bindings.get(i);
         RowAnim row = this.rowMap.get(binding);
         if (row == null) {
            row = new RowAnim(binding, exitSlide, i * ROW_STEP);
            this.rowMap.put(binding, row);
            this.rowList.add(row);
         }
         if (row.layoutDirty) {
            row.measure(textFont, this.ellipsisWidth);
         }
         row.seen = true;
         row.alpha.update(1.0F);
         row.slide.update(0.0F);
         row.offsetY.update(i * ROW_STEP);
      }

      for (int i = this.rowList.size() - 1; i >= 0; i--) {
         RowAnim row = this.rowList.get(i);
         if (!row.seen) {
            if (row.layoutDirty) {
               row.measure(textFont, this.ellipsisWidth);
            }
            row.alpha.update(0.0F);
            row.slide.update(exitSlide);
            if (row.alpha.isFinished() && row.slide.isFinished()) {
               this.rowMap.remove(row.binding);
               this.rowList.remove(i);
            }
         }
      }
   }

   private void drawPanels(
      WatermarkStyle style,
      float x,
      float y,
      float scale,
      float visibility,
      float headerYRef,
      float titlePanelWidth,
      float rowsStartYRef
   ) {
      float headerLeft = x;
      float headerTop = y + headerYRef * scale;
      float headerHeight = HEADER_HEIGHT * scale;
      float iconWidthPx = ICON_PANEL_WIDTH * scale;
      float titleLeft = x + (ICON_PANEL_WIDTH + COLUMN_GAP) * scale;
      float titleWidthPx = titlePanelWidth * scale;
      float headerRadius = HEADER_RADIUS * scale;
      float rowHeight = ROW_HEIGHT * scale;
      float rowRadius = ROW_RADIUS * scale;

      float minX = headerLeft;
      float minY = headerTop;
      float maxX = titleLeft + titleWidthPx;
      float maxY = headerTop + headerHeight;

      for (int i = 0; i < this.rowList.size(); i++) {
         RowAnim row = this.rowList.get(i);
         float rowAlpha = row.alpha.getValue();
         if (rowAlpha <= 0.001F) {
            continue;
         }
         float rowTop = y + (rowsStartYRef + row.offsetY.getValue() + row.slide.getValue()) * scale;
         float rowEnd = x + (row.namePanelWidth + COLUMN_GAP + row.keyPanelWidth) * scale;
         if (rowTop < minY) {
            minY = rowTop;
         }
         if (rowTop + rowHeight > maxY) {
            maxY = rowTop + rowHeight;
         }
         if (rowEnd > maxX) {
            maxX = rowEnd;
         }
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
      shader = this.drawTile(shader, headerLeft, headerTop, iconWidthPx, headerHeight, headerRadius, dark, visibility);
      shader = this.drawTile(shader, titleLeft, headerTop, titleWidthPx, headerHeight, headerRadius, dark, visibility);

      for (int i = 0; i < this.rowList.size(); i++) {
         RowAnim row = this.rowList.get(i);
         float panelOpacity = visibility * row.alpha.getValue();
         if (panelOpacity <= 0.001F) {
            continue;
         }
         float rowTop = y + (rowsStartYRef + row.offsetY.getValue() + row.slide.getValue()) * scale;
         float nameWidthPx = row.namePanelWidth * scale;
         float keyLeft = x + (row.namePanelWidth + COLUMN_GAP) * scale;
         float keyWidthPx = row.keyPanelWidth * scale;
         shader = this.drawTile(shader, x, rowTop, nameWidthPx, rowHeight, rowRadius, dark, panelOpacity);
         shader = this.drawTile(shader, keyLeft, rowTop, keyWidthPx, rowHeight, rowRadius, dark, panelOpacity);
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

   private void drawHeaderContent(SdfFont textFont, SdfFont iconFont, float x, float headerY, float visibility) {
      GuiRenderContext.setOpacity(visibility * 255.0F);
      float iconX = x + (ICON_PANEL_WIDTH - this.iconWidth) * 0.5F;
      float iconY = headerY + HEADER_HEIGHT * 0.5F - this.iconVerticalCenter;
      GuiDrawing.drawText(iconFont, KEYBOARD_ICON, iconX, iconY, ICON_FONT_SIZE, ICON_COLOR);

      float titleX = x + ICON_PANEL_WIDTH + COLUMN_GAP + TITLE_PAD_X;
      float titleY = headerY + HEADER_HEIGHT * 0.5F - this.titleVerticalCenter;
      GuiDrawing.drawText(textFont, TITLE_TEXT, titleX, titleY, TITLE_FONT_SIZE, TITLE_COLOR);
   }

   private void drawRowContents(SdfFont textFont, float x, float rowsStartY, float visibility) {
      for (int i = 0; i < this.rowList.size(); i++) {
         RowAnim row = this.rowList.get(i);
         float effectiveAlpha = visibility * row.alpha.getValue();
         if (effectiveAlpha <= 0.001F) {
            continue;
         }
         float rowTop = rowsStartY + row.offsetY.getValue() + row.slide.getValue();
         float textY = rowTop + ROW_HEIGHT * 0.5F - this.rowVerticalCenter;
         float keyLeft = x + row.namePanelWidth + COLUMN_GAP;
         float keyTextX = keyLeft + (row.keyPanelWidth - row.keyTextWidth) * 0.5F;

         GuiRenderContext.setOpacity(effectiveAlpha * 255.0F);
         GuiDrawing.drawText(textFont, row.displayName, x + NAME_PAD_X, textY, ROW_FONT_SIZE, NAME_COLOR);
         GuiDrawing.drawText(textFont, row.keyLabel, keyTextX, textY, ROW_FONT_SIZE, KEY_COLOR);
      }
   }

   @Override
   public void о(float y) {
      if (this.headerAtBottom && !Float.isNaN(this.bottomAnchorY)) {
         this.bottomAnchorY = y + this.у诶();
      }
      super.о(y);
   }

   public boolean 衣_() {
      return this.editingHeader;
   }

   private void rebuildSources(List<Module> modules, long revision) {
      this.cachedSources.clear();
      this.settingCounts.clear();
      this.lastModules = List.copyOf(modules);
      this.lastRevision = revision;

      for (int i = 0; i < modules.size(); i++) {
         Module module = modules.get(i);
         List<Setting<?>> settings = module.getMutableSettings();
         this.settingCounts.put(module, settings.size());
         int moduleKey = module.getKeyBinding().getKeyCode();
         if (moduleKey != -1) {
            this.cachedSources.add(
               new BindingSource(
                  module,
                  null,
                  new DisplayBinding("module:" + module.getName(), module.getName(), module.getCategory().getIconGlyph(), moduleKey)
               )
            );
         }

         for (int j = 0; j < settings.size(); j++) {
            Setting<?> setting = settings.get(j);
            if (setting instanceof BooleanSetting booleanSetting) {
               int settingKey = booleanSetting.getBinding().getKeyCode();
               if (settingKey >= 0) {
                  this.cachedSources.add(
                     new BindingSource(
                        module,
                        booleanSetting,
                        new DisplayBinding(
                           "checkbox:" + module.getName() + ":" + booleanSetting.getName(),
                           booleanSetting.getName(),
                           module.getCategory().getIconGlyph(),
                           settingKey
                        )
                     )
                  );
               }
            }
         }
      }
   }

   @Override
   public float method_49__float() {
      return this.headerAtBottom && !Float.isNaN(this.bottomAnchorY)
         ? this.必(this.bottomAnchorY - this.у诶())
         : super.method_49__float();
   }

   private void setHeaderAtBottom(boolean bottom) {
      if (this.headerAtBottom != bottom) {
         if (bottom) {
            this.bottomAnchorY = this.method_49__float() + this.у诶();
         } else {
            super.о(this.method_49__float());
            this.bottomAnchorY = Float.NaN;
         }
         this.headerAtBottom = bottom;
      }
   }

   @Override
   public void releaseMouse() {
      this.draggingHeader = false;
   }

   @Override
   public boolean mouseClicked(float mouseX, float mouseY, int button) {
      if (button != 0 || !this.мБ()) {
         return false;
      }
      float x = this.method_435__float();
      float y = this.method_41c__float();
      float w = this.уе();
      float h = this.у诶();
      if (!ScreenProjection.containsPoint(mouseX, mouseY, x, y, w, h)) {
         return false;
      }

      long now = System.currentTimeMillis();
      if (this.editingHeader) {
         if (now - this.lastClickMs <= DOUBLE_CLICK_MS) {
            this.closeInteractions();
            return true;
         }
         if (this.isPointInHeader(mouseY, y)) {
            this.draggingHeader = true;
            this.lastClickMs = now;
            return true;
         }
         this.lastClickMs = now;
         return false;
      }

      if (now - this.lastClickMs <= DOUBLE_CLICK_MS) {
         DimasikClient.getInstance().getManagers().getHudLayout().method_49__void(this);
         this.editingHeader = true;
         this.lastClickMs = 0L;
         return true;
      }
      this.lastClickMs = now;
      return false;
   }

   private List<DisplayBinding> collectActiveBindings() {
      ModuleRegistry modules = DimasikClient.getInstance().getManagers().getModules();
      long revision = KeyBinding.getRevision();
      boolean stale = this.lastRevision != revision || !this.lastModules.equals(modules);
      if (!stale) {
         for (int i = 0; i < modules.size(); i++) {
            Module module = modules.get(i);
            Integer previousCount = this.settingCounts.get(module);
            if (previousCount == null || previousCount != module.getMutableSettings().size()) {
               stale = true;
               break;
            }
         }
      }

      if (stale) {
         this.rebuildSources(modules, revision);
      }

      this.visibleBindings.clear();
      for (int i = 0; i < this.cachedSources.size(); i++) {
         BindingSource source = this.cachedSources.get(i);
         if (source.module().isEnabled() && (source.setting() == null || source.setting().getValue())) {
            this.visibleBindings.add(source.item());
         }
      }
      return this.visibleBindings;
   }

   public void method_34_41e(HudRenderEvent event) {
      HudLayout hudLayout = DimasikClient.getInstance().getManagers().getHudLayout();
      this.placementEditor.必(
         event, this, ELEMENT_ID, this.editingHeader, this.draggingHeader, this.headerAtBottom,
         hudLayout != null && hudLayout.method_49__boolean(this)
      );
   }

   @Override
   public float method_41c__float() {
      return this.headerAtBottom && !Float.isNaN(this.bottomAnchorY)
         ? this.必(this.必(this.bottomAnchorY - this.у诶()) + HudObstacleAvoidance.getElementYOffset(this))
         : super.method_41c__float();
   }

   @Override
   public void closeInteractions() {
      this.editingHeader = false;
      this.draggingHeader = false;
      this.lastClickMs = 0L;
      this.placementEditor.ГI();
   }

   public boolean п(float mouseX, float mouseY, int button) {
      if (!this.editingHeader || !this.мБ()) {
         return false;
      }
      ThemePanelPlacementEditor.PlacementMode mode = this.placementEditor.必(mouseX, mouseY, button);
      if (mode == ThemePanelPlacementEditor.PlacementMode.NONE) {
         return false;
      }
      if (mode == ThemePanelPlacementEditor.PlacementMode.TOP || mode == ThemePanelPlacementEditor.PlacementMode.BOTTOM) {
         this.setHeaderAtBottom(mode == ThemePanelPlacementEditor.PlacementMode.BOTTOM);
         this.draggingHeader = false;
         this.lastClickMs = 0L;
      } else if (mode == ThemePanelPlacementEditor.PlacementMode.DONE) {
         this.closeInteractions();
      }
      return true;
   }

   private boolean isPointInHeader(float mouseY, float topY) {
      float localY = this.м(mouseY);
      float headerTop = topY + (this.headerAtBottom && this.activeRowCount > 0 ? this.activeRowCount * ROW_STEP * HUD_SCALE : 0.0F);
      float headerBottom = headerTop + HEADER_HEIGHT * HUD_SCALE;
      return localY >= headerTop && localY <= headerBottom;
   }

   private void drawHint(float x, float y, float width, float height, float visibility) {
      float hint = this.hintAnim.getValue();
      if (hint <= 0.01F || this.editingHeader) {
         return;
      }
      SdfFont medium = SdfFonts.medium();
      float textWidth = medium.getRenderer().getWidth(EDIT_HINT_TEXT, HINT_FONT_SIZE, 0.0F);
      float screenWidth = (float)MC.getWindow().getScreenWidth();
      float screenHeight = (float)MC.getWindow().getScreenHeight();
      float hintX = Math.clamp(x + width * 0.5F - textWidth * 0.5F, HINT_EDGE_PADDING, Math.max(HINT_EDGE_PADDING, screenWidth - textWidth - HINT_EDGE_PADDING));
      float hintY = y + height + HINT_MARGIN;
      if (hintY + HINT_HEIGHT > screenHeight) {
         hintY = y - HINT_HEIGHT - HINT_MARGIN;
      }
      hintY = Math.clamp(hintY, HINT_EDGE_PADDING, Math.max(HINT_EDGE_PADDING, screenHeight - HINT_HEIGHT - HINT_EDGE_PADDING));
      GuiRenderContext.setOpacity(hint * 255.0F * visibility);
      GuiDrawing.drawText(medium, EDIT_HINT_TEXT, hintX + 1.0F, hintY + 5.0F, (int)HINT_FONT_SIZE, ColorUtils.withOpacity(0, 0.55F));
      GuiDrawing.drawText(medium, EDIT_HINT_TEXT, hintX, hintY + 4.0F, (int)HINT_FONT_SIZE, ColorUtils.withOpacity(0xFFFFFF, 0.95F));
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
      final DisplayBinding binding;
      final TimedAnimation alpha;
      final TimedAnimation slide;
      final TimedAnimation offsetY;
      boolean seen;
      boolean layoutDirty = true;
      String displayName = "";
      String keyLabel = EMPTY_KEY_LABEL;
      float keyTextWidth;
      float namePanelWidth;
      float keyPanelWidth;

      RowAnim(DisplayBinding binding, float initialSlide, float initialY) {
         this.binding = binding;
         this.alpha = new TimedAnimation(0.0F, 15.0F);
         this.slide = new TimedAnimation(initialSlide, 15.0F);
         this.offsetY = new TimedAnimation(initialY, 15.0F);
      }

      void measure(SdfFont font, float ellipsisWidth) {
         this.displayName = truncateWithEllipsis(font, this.binding.name(), ROW_FONT_SIZE, NAME_MAX_TEXT_WIDTH, ellipsisWidth);
         float nameTextWidth = font.getRenderer().getWidth(this.displayName, ROW_FONT_SIZE, 0.0F);
         this.namePanelWidth = Math.max(NAME_MIN_WIDTH, nameTextWidth + NAME_PAD_X * 2.0F);

         String resolvedKey = KeyDisplayNames.getLabel(this.binding.key());
         this.keyLabel = resolvedKey == null || resolvedKey.isEmpty() ? EMPTY_KEY_LABEL : resolvedKey;
         this.keyTextWidth = font.getRenderer().getWidth(this.keyLabel, ROW_FONT_SIZE, 0.0F);
         this.keyPanelWidth = Math.max(KEY_MIN_WIDTH, this.keyTextWidth + KEY_PAD_X * 2.0F);
         this.layoutDirty = false;
      }
   }

   private static record BindingSource(Module module, BooleanSetting setting, DisplayBinding item) {
   }

   private static record DisplayBinding(String id, String name, String icon, int key) {
   }
}
