package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.joml.Vector4f;
import org.joml.Vector4i;
public final class DropdownModuleSearch implements MinecraftAccess {
   private static final int Н5 = 5;
   private static final float Нф = 0.0F;
   private final DropdownGuiScreen screen;
   private final List<DropdownCategoryPanel> panels;
   private final List<DropdownModuleEntry> results = new ArrayList<>();
   private GuiBlurRenderer blurRenderer;
   private final TimedAnimation visibilityAnimation = new TimedAnimation(0.0F, 9.0F, DoubleEasings.CUBIC_OUT);
   private final Map<DropdownModuleEntry, TimedAnimation> rowAnimations = new IdentityHashMap<>();
   private final TimedAnimation heightAnimation = new TimedAnimation(252.0F, 14.0F, DoubleEasings.CUBIC_OUT);
   private boolean open;
   private boolean querySelected;
   private String query = "";
   private int selectedIndex;
   private int scrollOffset;
   private float x;
   private float resultsY;
   private float width;
   private float inputY;
   private float resultsHeight;
   private float lastMouseX = Float.NaN;
   private float lastMouseY = Float.NaN;
   private static final float VISIBILITY_SPEED = 9.0F;
   private static final float INITIAL_RESULTS_HEIGHT = 252.0F;
   private static final float HEIGHT_ANIMATION_SPEED = 14.0F;
   private static final String SPACE = new String(" ");
   private static final String UNDERSCORE = new String("_");
   private static final String HYPHEN = new String("-");
   private static final float CLOSED_WIDTH = 230.0F;
   private static final float OPEN_EXTRA_WIDTH = 160.0F;
   private static final float HORIZONTAL_CENTER_FACTOR = 0.5F;
   private static final float RESULTS_HEADER_HEIGHT = 52.0F;
   private static final float RESULT_ROW_HEIGHT = 40.0F;
   private static final float INPUT_HEIGHT = 38.0F;
   private static final float SHADOW_RADIUS = 24.0F;
   private static final float GLASS_SHADOW_OPACITY = 0.5F;
   private static final float GLASS_BLUR_RADIUS = 22.0F;
   private static final float SOLID_BLUR_RADIUS = 30.0F;
   private static final float BLUR_CORNER_RADIUS = 12.0F;
   private static final float GLASS_CORNER_RADIUS = 12.0F;
   private static final float GLASS_SHINE_RADIUS = 12.0F;
   private static final float SOLID_CORNER_RADIUS = 12.0F;
   private static final float SOLID_SHINE_RADIUS = 12.0F;
   private static final float RESULTS_DRAW_THRESHOLD = 0.01F;
   private static final float OUTER_CLIP_X = 8.0F;
   private static final float OUTER_CLIP_Y = 6.0F;
   private static final float OUTER_CLIP_WIDTH_INSET = 16.0F;
   private static final float OUTER_CLIP_BOTTOM_INSET = 6.0F;
   private static final String EMPTY_QUERY_TITLE = new String("Быстрый переход");
   private static final String RESULTS_TITLE = new String("Результаты поиска");
   private static final float TITLE_X = 17.0F;
   private static final float TITLE_Y = 14.0F;
   private static final float HOVER_PROGRESS_THRESHOLD = 0.9F;
   private static final float HOVER_X_INSET = 8.0F;
   private static final float HOVER_TOP_OFFSET = 34.0F;
   private static final float HOVER_WIDTH_INSET = 16.0F;
   private static final float HOVER_BOTTOM_INSET = 52.0F;
   private static final float HOVER_ROW_HEIGHT = 40.0F;
   private static final float HOVER_INDEX_TOP_OFFSET = 34.0F;
   private static final float HOVER_INDEX_ROW_HEIGHT = 40.0F;
   private static final float RESULT_CLIP_X = 8.0F;
   private static final float RESULT_CLIP_Y = 34.0F;
   private static final float RESULT_CLIP_WIDTH_INSET = 16.0F;
   private static final float RESULT_CLIP_BOTTOM_INSET = 52.0F;
   private static final float SELECTED_TEXT_MIX = 0.8F;
   private static final float ROW_TOP_OFFSET = 34.0F;
   private static final float ROW_STRIDE = 40.0F;
   private static final float ROW_ICON_X = 19.0F;
   private static final float ROW_ICON_Y = 12.0F;
   private static final float ROW_NAME_X = 42.0F;
   private static final float ROW_NAME_Y = 6.0F;
   private static final float ROW_NAME_WIDTH_INSET = 62.0F;
   private static final float ROW_CATEGORY_X = 42.0F;
   private static final float ROW_CATEGORY_Y = 22.0F;
   private static final String NO_RESULTS_TEXT = new String("Ничего не найдено");
   private static final float NO_RESULTS_X = 18.0F;
   private static final float NO_RESULTS_Y = 49.0F;
   private static final String KEYBOARD_HINT = new String("Enter — открыть  /  ПКМ — вкл/выкл");
   private static final float KEYBOARD_HINT_X = 17.0F;
   private static final float KEYBOARD_HINT_BOTTOM = 13.0F;
   private static final String SEARCH_ICON = new String("t");
   private static final float SEARCH_ICON_X = 18.0F;
   private static final float SEARCH_ICON_Y = 13.0F;
   private static final String QUERY_PLACEHOLDER = new String("Найти модуль...");
   private static final float QUERY_WIDTH_INSET = 116.0F;
   private static final float QUERY_CLIP_X = 39.0F;
   private static final float QUERY_CLIP_Y = 7.0F;
   private static final float QUERY_CLIP_HEIGHT = 25.0F;
   private static final float QUERY_FONT_SIZE = 13.0F;
   private static final float QUERY_TEXT_X = 40.0F;
   private static final float QUERY_SCROLL_PADDING = 5.0F;
   private static final float SELECTION_Y = 10.0F;
   private static final float SELECTION_HEIGHT = 18.0F;
   private static final float SELECTION_RADIUS = 3.0F;
   private static final float SELECTION_OPACITY = 0.25F;
   private static final float QUERY_TEXT_Y = 12.0F;
   private static final long CARET_PERIOD_MILLIS = 1000L;
   private static final long CARET_VISIBLE_MILLIS = 500L;
   private static final float EMPTY_CARET_X = 40.0F;
   private static final float CARET_Y = 11.0F;
   private static final float CARET_HEIGHT = 16.0F;
   private static final float CARET_RADIUS = 0.5F;
   private static final String CLEAR_ICON = new String("s");
   private static final float CLEAR_ICON_RIGHT_OFFSET = 29.0F;
   private static final float CLEAR_ICON_Y = 14.0F;
   private static final float SHORTCUT_BADGE_RIGHT_OFFSET = 65.0F;
   private static final float SHORTCUT_BADGE_Y = 10.0F;
   private static final float SHORTCUT_BADGE_WIDTH = 49.0F;
   private static final float SHORTCUT_BADGE_HEIGHT = 19.0F;
   private static final float SHORTCUT_BADGE_RADIUS = 5.0F;
   private static final float SHORTCUT_BADGE_OPACITY = 0.08F;
   private static final String SHORTCUT_TEXT = new String("Ctrl + F");
   private static final float SHORTCUT_TEXT_RIGHT_OFFSET = 58.0F;
   private static final float SHORTCUT_TEXT_Y = 14.0F;
   private static final float CLICK_INPUT_HEIGHT = 38.0F;
   private static final float CLEAR_BUTTON_RIGHT_OFFSET = 40.0F;
   private static final double CLEAR_BUTTON_WIDTH = 40.0;
   private static final double CLEAR_BUTTON_HEIGHT = 38.0;
   private static final float CLICK_PROGRESS_THRESHOLD = 0.9F;
   private static final float CLICK_RESULTS_X = 8.0F;
   private static final float CLICK_RESULTS_TOP = 34.0F;
   private static final float CLICK_RESULTS_WIDTH_INSET = 16.0F;
   private static final float CLICK_RESULTS_BOTTOM_INSET = 52.0F;
   private static final float CLICK_RESULT_ROW_HEIGHT = 40.0F;
   private static final float CLICK_INDEX_TOP = 34.0F;
   private static final float CLICK_INDEX_ROW_HEIGHT = 40.0F;
   private static final String CONTROL_CHARACTER_REGEX = new String("\\p{Cntrl}");
   private static final float SCROLL_INPUT_HEIGHT = 38.0F;
   private static final float ROW_ANIMATION_SPEED = 14.0F;

   boolean isOpen() {
      return this.open;
   }

   private void rebuildResults() {
      String normalizedQuery = this.normalizeQuery(this.query);
      this.results.clear();

      for (DropdownCategoryPanel panel : this.panels) {
         for (DropdownModuleEntry entry : panel.getModules()) {
            Module module = entry.getModule();
            if (this.normalizeQuery(module.getName()).contains(normalizedQuery)
               || this.normalizeQuery(Localization.translate(module.getCategory().getDisplayName())).contains(normalizedQuery)) {
               this.results.add(entry);
            }
         }
      }

      this.results
         .sort(
            Comparator.<DropdownModuleEntry>comparingInt(
                  candidate -> {
                     String normalizedName = this.normalizeQuery(candidate.getModule().getName());
                     return normalizedQuery.isEmpty()
                        ? (candidate.getModule().isEnabled() ? 0 : 1)
                        : (normalizedName.equals(normalizedQuery) ? 0 : (normalizedName.startsWith(normalizedQuery) ? 1 : 2));
                  }
               )
               .thenComparing(var0 -> var0.getModule().getName(), String.CASE_INSENSITIVE_ORDER)
         );
      this.selectedIndex = this.scrollOffset = 0;
   }

   DropdownModuleSearch(DropdownGuiScreen screen, List<DropdownCategoryPanel> panels) {
      this.screen = screen;
      this.panels = panels;
   }

   boolean mouseClicked(float mouseX, float mouseY, int button) {
      if (!ScreenProjection.containsPoint(
         (double)mouseX, (double)mouseY, (double)this.x, (double)this.resultsY, (double)this.width, (double)(this.resultsHeight + 38.0F)
      )) {
         this.close(false);
         return false;
      } else if (!this.open) {
         if (button == 0) {
            this.screen.openSearch();
         }

         return true;
      } else {
         if (button == 0
            && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(this.x + this.width - 40.0F), (double)this.inputY, 40.0, 38.0)) {
            if (this.query.isEmpty()) {
               this.close(false);
            } else {
               this.query = "";
               this.querySelected = false;
               this.rebuildResults();
            }
         } else if (this.visibilityAnimation.getValue() > 0.9F
            && ScreenProjection.containsPoint(
               (double)mouseX,
               (double)mouseY,
               (double)(this.x + 8.0F),
               (double)(this.resultsY + 34.0F),
               (double)(this.width - 16.0F),
               (double)Math.max(0.0F, Math.min(this.resultsHeight - 52.0F, (float)Math.min(5, this.results.size()) * 40.0F))
            )) {
            this.selectedIndex = this.scrollOffset + Math.min(4, (int)((mouseY - this.resultsY - 34.0F) / 40.0F));
            if (this.selectedIndex < this.results.size()) {
               if (button == 0) {
                  this.revealSelected();
               } else if (button == 1) {
                  this.results.get(this.selectedIndex).getModule().toggle();
               }
            }
         }

         return true;
      }
   }

   void close(boolean immediate) {
      this.open = false;
      this.querySelected = false;
      if (immediate) {
         this.visibilityAnimation.reset(0.0F);
      }
   }

   void open() {
      this.open = true;
      this.rebuildResults();
      this.querySelected = !this.query.isEmpty();
   }

   private void revealSelected() {
      if (!this.results.isEmpty()) {
         this.screen.revealModule(this.results.get(this.selectedIndex));
         this.close(false);
      }
   }

   boolean keyPressed(int key, int modifiers) {
      if (!this.open) {
         return false;
      } else {
         boolean control = (modifiers & 2) != 0;
         if (key == 256) {
            this.close(false);
         } else if (key == 257 || key == 335) {
            this.revealSelected();
         } else if (key == 264 || key == 265) {
            this.selectedIndex = Math.clamp((long)(this.selectedIndex + (key == 264 ? 1 : -1)), 0, Math.max(0, this.results.size() - 1));
            this.scrollOffset = Math.clamp((long)this.scrollOffset, Math.max(0, this.selectedIndex - 5 + 1), this.selectedIndex);
         } else if (control && key == 65) {
            this.querySelected = true;
         } else if (control && key == 67) {
            if (this.querySelected) {
               MC.keyboardHandler.setClipboard(this.query);
            }
         } else if (control && key == 86) {
            this.typeText(MC.keyboardHandler.getClipboard());
         } else if (key == 259 || key == 261) {
            if (this.querySelected || control || key == 261) {
               this.query = "";
            } else if (!this.query.isEmpty()) {
               this.query = this.query.substring(0, this.query.offsetByCodePoints(this.query.length(), -1));
            }

            this.querySelected = false;
            this.rebuildResults();
         }

         return true;
      }
   }

   private String normalizeQuery(String text) {
      return text.toLowerCase(Locale.ROOT).replace(SPACE, "").replace(UNDERSCORE, "").replace(HYPHEN, "");
   }

   boolean mouseScrolled(float mouseX, float mouseY, double amount) {
      if (!this.open
         || !ScreenProjection.containsPoint(
            (double)mouseX, (double)mouseY, (double)this.x, (double)this.resultsY, (double)this.width, (double)(this.resultsHeight + 38.0F)
         )) {
         return false;
      } else if (this.results.isEmpty()) {
         return true;
      } else {
         this.scrollOffset = Math.clamp((long)(this.scrollOffset - (int)Math.signum(amount)), 0, Math.max(0, this.results.size() - 5));
         this.selectedIndex = Math.clamp((long)this.selectedIndex, this.scrollOffset, Math.min(this.results.size() - 1, this.scrollOffset + 5 - 1));
         return true;
      }
   }

   void captureBackground() {
      if (ThemePanels.isGlassStyle() || DimasikClient.getInstance().getManagers().getModules().getHud().getBlurSetting().getValue()) {
         if (this.blurRenderer == null) {
            this.blurRenderer = new GuiBlurRenderer();
         }

         this.blurRenderer.captureBackground();
      }
   }

   boolean typeText(String text) {
      if (!this.open) {
         return false;
      } else {
         String filtered = text.replaceAll(CONTROL_CHARACTER_REGEX, "");
         this.query = (this.querySelected ? "" : this.query) + filtered;
         if (this.query.length() > 80) {
            this.query = this.query.substring(0, this.query.offsetByCodePoints(0, Math.min(80, this.query.codePointCount(0, this.query.length()))));
         }

         this.querySelected = false;
         this.rebuildResults();
         return true;
      }
   }

   void render(float centerX, float inputY, float mouseX, float mouseY) {
      this.visibilityAnimation.update(this.open ? 1.0F : 0.0F);
      float progress = this.visibilityAnimation.getValue();
      this.width = 230.0F + 160.0F * progress;
      this.x = centerX - this.width * 0.5F;
      this.inputY = inputY;
      this.heightAnimation.update(52.0F + (float)Math.max(1, Math.min(5, this.results.size())) * 40.0F);
      this.resultsHeight = this.heightAnimation.getValue() * progress;
      this.resultsY = this.inputY - this.resultsHeight;
      int accentColor = ThemeEditor.Я(ThemeColorRole.MAIN);
      int textColor = ThemeEditor.Я(ThemeColorRole.TEXT);
      int secondaryTextColor = ThemeEditor.Я(ThemeColorRole.SUR_TEXT);
      float totalHeight = this.resultsHeight + 38.0F;
      boolean glass = ThemePanels.isGlassStyle();
      HudModule hud = DimasikClient.getInstance().getManagers().getModules().getHud();
      if (glass || hud.getGlowSetting().getValue()) {
         GuiRenderContext.drawShadow(
            this.x, this.resultsY, this.width, totalHeight, 24.0F, ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.WINDOW_SHADOW), glass ? 0.5F : 1.0F)
         );
      }

      if (this.blurRenderer != null && (glass || hud.getBlurSetting().getValue())) {
         this.blurRenderer.drawCaptured(this.x, this.resultsY, this.width, totalHeight, glass ? 22.0F : 30.0F, new Vector4f(12.0F), new Vector4i(-1));
      }

      if (glass) {
         Vector4i gradient = ThemePanels.getPanelGradient(ThemeColorRole.WINDOW_BACKGROUND);
         GuiRenderContext.drawRoundedRect(this.x, this.resultsY, this.width, totalHeight, 12.0F, gradient);
         ThemePanels.drawShine(this.x, this.resultsY, this.width, totalHeight, 12.0F);
      } else {
         GuiRenderContext.drawRoundedRect(this.x, this.resultsY, this.width, totalHeight, 12.0F, ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND));
         ThemePanels.drawShine(this.x, this.resultsY, this.width, totalHeight, 12.0F);
      }

      if (progress > 0.01F) {
         float previousOpacity = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(previousOpacity * progress);
         GuiRenderContext.pushScissor(this.x + 8.0F, this.resultsY + 6.0F, this.width - 16.0F, Math.max(0.0F, this.resultsHeight - 6.0F));

         try {
            GuiRenderContext.drawText(
               SdfFonts.suisseIntl(),
               Localization.translate(this.query.isEmpty() ? EMPTY_QUERY_TITLE : RESULTS_TITLE),
               this.x + 17.0F,
               this.resultsY + 14.0F,
               11,
               secondaryTextColor
            );
            boolean mouseMoved = mouseX != this.lastMouseX || mouseY != this.lastMouseY;
            if (this.open
               && progress > 0.9F
               && mouseMoved
               && ScreenProjection.containsPoint(
                  (double)mouseX,
                  (double)mouseY,
                  (double)(this.x + 8.0F),
                  (double)(this.resultsY + 34.0F),
                  (double)(this.width - 16.0F),
                  (double)Math.max(0.0F, Math.min(this.resultsHeight - 52.0F, (float)Math.min(5, this.results.size()) * 40.0F))
               )) {
               this.selectedIndex = Math.min(this.results.size() - 1, this.scrollOffset + Math.min(4, (int)((mouseY - this.resultsY - 34.0F) / 40.0F)));
            }

            GuiRenderContext.pushScissor(this.x + 8.0F, this.resultsY + 34.0F, this.width - 16.0F, Math.max(0.0F, this.resultsHeight - 52.0F));
            if (!this.results.isEmpty()) {
               for (int resultIndex = this.scrollOffset; resultIndex < Math.min(this.scrollOffset + 5, this.results.size()); resultIndex++) {
                  DropdownModuleEntry entry = this.results.get(resultIndex);
                  Module module = entry.getModule();
                  TimedAnimation rowAnimation = this.rowAnimations.computeIfAbsent(entry, var0 -> new TimedAnimation(0.0F, 14.0F, DoubleEasings.CUBIC_OUT));
                  rowAnimation.update(resultIndex == this.selectedIndex ? 1.0F : 0.0F);
                  float enabledProgress = module.getAnimation().getValue();
                  int rowColor = ColorUtils.lerpRgbaVector(secondaryTextColor, accentColor, enabledProgress);
                  rowColor = ColorUtils.lerpRgbaVector(rowColor, textColor, rowAnimation.getValue() * 0.8F);
                  float rowY = this.resultsY + 34.0F + (float)(resultIndex - this.scrollOffset) * 40.0F;
                  GuiRenderContext.drawText(SdfFonts.icons(), module.getCategory().getIconGlyph(), this.x + 19.0F, rowY + 12.0F, 12, rowColor);
                  GuiRenderContext.drawMarqueeText(
                     SdfFonts.suisseIntl(), module.getName(), this.x + 42.0F, rowY + 6.0F, 13, rowColor, false, this.width - 62.0F
                  );
                  GuiRenderContext.drawText(
                     SdfFonts.suisseIntl(), Localization.translate(module.getCategory().getDisplayName()), this.x + 42.0F, rowY + 22.0F, 10, secondaryTextColor
                  );
               }
            } else {
               GuiRenderContext.drawText(SdfFonts.suisseIntl(), Localization.translate(NO_RESULTS_TEXT), this.x + 18.0F, this.resultsY + 49.0F, 13, textColor);
            }

            GuiRenderContext.popScissor();
            GuiRenderContext.drawText(SdfFonts.suisseIntl(), Localization.translate(KEYBOARD_HINT), this.x + 17.0F, this.inputY - 13.0F, 10, secondaryTextColor);
         } finally {
            GuiRenderContext.popScissor();
            GuiRenderContext.setOpacity(previousOpacity);
         }
      }

      GuiRenderContext.drawText(SdfFonts.icons(), SEARCH_ICON, this.x + 18.0F, this.inputY + 13.0F, 12, this.open ? accentColor : secondaryTextColor);
      String displayText = this.query.isEmpty() ? Localization.translate(QUERY_PLACEHOLDER) : this.query;
      float queryWidth = this.width - 116.0F;
      GuiRenderContext.pushScissor(this.x + 39.0F, this.inputY + 7.0F, queryWidth, 25.0F);

      try {
         float textWidth = SdfFonts.suisseIntl().getRenderer().getWidth(displayText, 13.0F, 0.0F);
         float textX = this.x + 40.0F - (this.open && !this.query.isEmpty() ? Math.max(0.0F, textWidth - queryWidth + 5.0F) : 0.0F);
         if (this.querySelected && !this.query.isEmpty()) {
            GuiRenderContext.drawRoundedRect(textX, this.inputY + 10.0F, textWidth, 18.0F, 3.0F, ColorUtils.withOpacity(accentColor, 0.25F));
         }

         GuiRenderContext.drawText(SdfFonts.suisseIntl(), displayText, textX, this.inputY + 12.0F, 13, this.query.isEmpty() ? secondaryTextColor : textColor);
         if (this.open && System.currentTimeMillis() % 1000L < 500L) {
            GuiRenderContext.drawRoundedRect(
               this.query.isEmpty() ? this.x + 40.0F : textX + textWidth + 2.0F, this.inputY + 11.0F, 1.0F, 16.0F, 0.5F, accentColor
            );
         }
      } finally {
         GuiRenderContext.popScissor();
      }

      if (this.open) {
         GuiRenderContext.drawText(SdfFonts.icons(), CLEAR_ICON, this.x + this.width - 29.0F, this.inputY + 14.0F, 10, secondaryTextColor);
      } else {
         GuiRenderContext.drawRoundedRect(
            this.x + this.width - 65.0F, this.inputY + 10.0F, 49.0F, 19.0F, 5.0F, ColorUtils.withOpacity(secondaryTextColor, 0.08F)
         );
         GuiRenderContext.drawText(SdfFonts.suisseIntl(), SHORTCUT_TEXT, this.x + this.width - 58.0F, this.inputY + 14.0F, 10, secondaryTextColor);
      }

      this.lastMouseX = mouseX;
      this.lastMouseY = mouseY;
   }
}
