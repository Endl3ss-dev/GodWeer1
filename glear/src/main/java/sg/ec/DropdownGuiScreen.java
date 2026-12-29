package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import sg.ec.compat.CharacterEvent;
import sg.ec.compat.KeyEvent;
import sg.ec.compat.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.joml.Matrix4f;
import org.joml.Vector2f;

public class DropdownGuiScreen extends Screen implements GuiViewportContext, MinecraftAccess {
   private static final float Рш = 210.0F;
   private static final float Рц = 0.0F;
   private static final float зЕ = 0.0F;
   private static final float зЗ = 0.0F;
   private final List<DropdownCategoryPanel> panels = new ArrayList<>();
   private final DropdownModuleSearch searchPanel = new DropdownModuleSearch(this, this.panels);
   private final DropdownModuleTooltip moduleTooltip = new DropdownModuleTooltip();
   private final SmoothAnimation visibilityAnimation = new SmoothAnimation();
   private final EntityEspEditorPanel entityEspEditor = new EntityEspEditorPanel(this);
   private final ModuleKeybindPopup keybindPopup = new ModuleKeybindPopup();
   private final TimedAnimation previewAnimation = new TimedAnimation(0.0F, 7.0F, DoubleEasings.CUBIC_OUT);
   private boolean previewRequested;
   private boolean open = true;
   private GuiGraphics frameContext;
   private DropdownModuleEntry previewModuleEntry;
   private final GuiRevealRenderer revealRenderer = new GuiRevealRenderer();
   private final TimedAnimation backdropAnimation = new TimedAnimation(0.0F, 7.0F, DoubleEasings.CUBIC_OUT);
   private final PanelBackgroundRenderer panelBackground = new PanelBackgroundRenderer();
   private final TimedAnimation backgroundAnimation = new TimedAnimation(0.0F, 7.0F, DoubleEasings.CUBIC_OUT);
   private boolean revealInitialized;
   private static final String SCREEN_TITLE = new String("DropDown");
   private static final float PREVIEW_ANIMATION_SPEED = 7.0F;
   private static final float BACKDROP_ANIMATION_SPEED = 7.0F;
   private static final float BACKGROUND_ANIMATION_SPEED = 7.0F;
   private static final float LAYOUT_PANEL_WIDTH = 210.0F;
   private static final float LAYOUT_PANEL_GAP = 12.0F;
   private static final float PREVIEW_LAYOUT_WIDTH = 278.0F;
   private static final float SCALED_LAYOUT_HEIGHT = 490.0F;
   private static final float MIN_UI_SCALE = 0.1F;
   private static final float PREVIEW_PANEL_GAP = 18.0F;
   private static final float MAX_OPACITY = 255.0F;
   private static final float PANEL_WIDTH = 210.0F;
   private static final float PANEL_HEIGHT = 440.0F;
   private static final float PANEL_STRIDE = 222.0F;
   private static final float DISABLED_MOUSE_X = -10000.0F;
   private static final float DISABLED_MOUSE_Y = -10000.0F;
   private static final float PANEL_OPACITY = 255.0F;
   private static final float PREVIEW_RENDER_THRESHOLD = 0.01F;
   private static final float SEARCH_CENTER_FACTOR = 0.5F;
   private static final float SEARCH_PANEL_HEIGHT = 440.0F;
   private static final float SEARCH_OFFSET_Y = 12.0F;
   private static final float TOOLTIP_CENTER_FACTOR = 0.5F;
   private static final double MODULE_HOVER_HEIGHT = 32.0;
   private static final float PREVIEW_SCALE_PIVOT_Y = 220.0F;
   private static final float PREVIEW_CARD_WIDTH = 260.0F;
   private static final float PREVIEW_CARD_HEIGHT = 440.0F;
   private static final float PREVIEW_CARD_RADIUS = 12.0F;
   private static final String PREVIEW_TITLE = new String("Entity ESP");
   private static final float PREVIEW_TITLE_X = 14.0F;
   private static final float PREVIEW_TITLE_Y = 16.0F;
   private static final String PREVIEW_ROTATION_HINT = new String("ПКМ — вращать");
   private static final float PREVIEW_HINT_X = 14.0F;
   private static final float PREVIEW_HINT_CARD_HEIGHT = 440.0F;
   private static final float PREVIEW_HINT_BOTTOM_OFFSET = 27.0F;
   private static final String PREVIEW_CLOSE_ICON = new String("s");
   private static final float PREVIEW_ICON_CARD_WIDTH = 260.0F;
   private static final float PREVIEW_ICON_RIGHT_OFFSET = 28.0F;
   private static final float PREVIEW_ICON_Y = 17.0F;
   private static final float PREVIEW_ENTITY_Y = 35.0F;
   private static final float PREVIEW_ENTITY_WIDTH = 260.0F;
   private static final float PREVIEW_ENTITY_HEIGHT = 370.0F;
   private static final float PREVIEW_CLOSE_THRESHOLD = 0.005F;
   private static final float OPEN_ANIMATION_DURATION = 0.22F;
   private static final float CLOSE_ANIMATION_DURATION = 0.16F;
   private static final float BACKDROP_ALPHA = 48.0F;
   private static final float REVEAL_PADDING_X = 32.0F;
   private static final float REVEAL_PADDING_TOP = 45.0F;
   private static final float REVEAL_EXTRA_WIDTH = 64.0F;
   private static final float REVEAL_HEIGHT = 565.0F;
   private static final float INITIAL_OPEN_DURATION = 0.22F;
   private static final float SCREEN_CLOSE_THRESHOLD = 0.1F;
   private static final double MODULE_BIND_HIT_HEIGHT = 32.0;
   private static final float PREVIEW_CLICK_PIVOT_Y = 220.0F;
   private static final float PREVIEW_CLICK_THRESHOLD = 0.8F;
   private static final float PREVIEW_CLICK_WIDTH = 260.0F;
   private static final float PREVIEW_CLICK_HEIGHT = 440.0F;
   private static final float PREVIEW_CLOSE_CARD_WIDTH = 260.0F;
   private static final float PREVIEW_CLOSE_RIGHT_OFFSET = 38.0F;
   private static final float PREVIEW_CLOSE_TOP_OFFSET = 8.0F;
   private static final double PREVIEW_CLOSE_HIT_WIDTH = 30.0;
   private static final double PREVIEW_CLOSE_HIT_HEIGHT = 30.0;
   private static final float LAYOUT_CENTER_X = 0.5F;
   private static final float CENTERED_PANEL_HEIGHT = 440.0F;
   private static final float LAYOUT_BOTTOM_SPACE = 50.0F;
   private static final float LAYOUT_CENTER_Y = 0.5F;
   private static final float GUI_HEIGHT = 440.0F;
   private static final float MODULE_VIEWPORT_OFFSET_Y = 51.0F;
   private static final float MODULE_VIEWPORT_HEIGHT = 381.0F;

   private void releasePanels() {
      for (DropdownCategoryPanel panel : this.panels) {
         panel.clearFocus();
         panel.mouseReleased(0.0F, 0.0F, 0);
      }
   }

   public void renderGui(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      Vector2f mouse = this.mouse((double)mouseX, (double)mouseY);
      Matrix4f previousMatrix = new Matrix4f(GuiRenderContext.getMatrix());
      float previousOpacity = GuiRenderContext.getOpacity();
      ScreenProjection.scaleAroundRect(0.0F, 0.0F, 0.0F, 0.0F, this.uiScale());
      GuiRenderContext.setOpacity(255.0F * Math.clamp(this.visibilityAnimation.getEasedValue(), 0.0F, 1.0F));

      try {
         float guiX = this.getGuiX();
         float guiY = this.getGuiY();
         this.searchPanel.captureBackground();

         for (int panelIndex = 0; panelIndex < this.panels.size(); panelIndex++) {
            DropdownCategoryPanel panel = this.panels.get(panelIndex);
            panel.setWidth(210.0F);
            panel.setHeight(440.0F);
            panel.setX(guiX + (float)panelIndex * 222.0F);
            panel.setY(guiY);
            panel.render(this.revealRenderer.isActive() ? -10000.0F : mouse.x, this.revealRenderer.isActive() ? -10000.0F : mouse.y, 255.0F);
         }

         if (this.entityEspEditor.isOpen() && this.previewAnimation.getValue() > 0.01F) {
            this.renderPreview(graphics, mouse.x, mouse.y);
         }

         GuiRenderContext.disableScissor();
         this.searchPanel.render(guiX + this.panelsWidth() * 0.5F, guiY + 440.0F + 12.0F, mouse.x, mouse.y);
         this.moduleTooltip.render(this.hoveredModule(mouse.x, mouse.y), guiX + this.panelsWidth() * 0.5F, guiY);
         DropdownColorWidget.renderActive(mouse.x, mouse.y);
         this.keybindPopup.render(mouse.x, mouse.y, this.uiScale());
      } finally {
         GuiRenderContext.disableScissor();
         GuiRenderContext.setMatrix(previousMatrix);
         GuiRenderContext.setOpacity(previousOpacity);
      }
   }

   public void clearFocus() {
   }

   float backgroundOpacity() {
      return this.backgroundAnimation.getValue();
   }

   protected void extractMenuBackground(GuiGraphics var1, int var2, int var3, int var4, int var5) {
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      if (this.revealRenderer.isActive()) {
         return true;
      } else {
         Vector2f mouse = this.mouse(mouseX, mouseY);
         if (this.keybindPopup.consumeScroll(mouse.x, mouse.y)) {
            return true;
         } else if (DropdownColorWidget.scrollActive(mouse.x, mouse.y, verticalAmount)) {
            return true;
         } else if (this.searchPanel.mouseScrolled(mouse.x, mouse.y, verticalAmount)) {
            return true;
         } else {
            for (DropdownCategoryPanel panel : this.panels) {
               if (panel.mouseScrolled((double)mouse.x, (double)mouse.y, verticalAmount)) {
                  return true;
               }
            }

            return true;
         }
      }
   }

   @Override
   public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
      return this.mouseDraggedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), dragX, dragY);
   }

   public boolean mouseDraggedOriginalCompat(MouseButtonEvent event, double dragX, double dragY) {
      if (this.revealRenderer.isActive()) {
         return true;
      } else if (this.keybindPopup.isOpen()) {
         return true;
      } else {
         Vector2f mouse = this.mouse(event.x(), event.y());
         if (DropdownColorWidget.dragActive(mouse.x, mouse.y, event.button())) {
            return true;
         } else if (this.searchPanel.isOpen()) {
            return true;
         } else {
            float dragScale = (float)MC.getWindow().getGuiScale() / this.uiScale();

            for (DropdownCategoryPanel panel : this.panels) {
               panel.mouseDragged((double)mouse.x, (double)mouse.y, event.button(), dragX * (double)dragScale, dragY * (double)dragScale);
            }

            return true;
         }
      }
   }

   private Module hoveredModule(float mouseX, float mouseY) {
      if (this.open && !this.revealRenderer.isActive() && !this.searchPanel.isOpen() && !this.keybindPopup.isOpen() && !DropdownColorWidget.hasActivePicker()) {
         for (DropdownCategoryPanel panel : this.panels) {
            if (panel.containsViewport(mouseX, mouseY)) {
               for (DropdownModuleEntry entry : panel.getModules()) {
                  if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)entry.getX(), (double)entry.getY(), (double)entry.getWidth(), 32.0)
                     )
                   {
                     return entry.getModule();
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public void removed() {
      this.revealInitialized = false;
      this.backgroundAnimation.reset(0.0F);
      this.backdropAnimation.reset(0.0F);
      this.revealRenderer.release();
      this.searchPanel.close(true);
      this.moduleTooltip.reset();

      for (DropdownCategoryPanel panel : this.panels) {
         if (panel instanceof DropdownThemePanel themePanel) {
            themePanel.finishDeletions();
         }
      }

      this.keybindPopup.close(true);
      DropdownColorWidget.closeActive(true);
      this.previewRequested = false;
      this.previewAnimation.reset(0.0F);
      this.entityEspEditor.close();
      this.releasePanels();
      this.previewModuleEntry = null;
      this.frameContext = null;
      super.removed();
   }

   @Override
   public float getModuleViewportHeight() {
      return 381.0F;
   }

   @Override
   public float getGuiHeight() {
      return 440.0F;
   }

   float backdropOpacity() {
      return this.backdropAnimation.getValue();
   }

   public DropdownGuiScreen() {
      super(Component.literal(SCREEN_TITLE));

      for (ModuleCategory category : ModuleCategory.values()) {
         if (category.hasDropdownModulePanel()) {
            this.panels.add(new DropdownCategoryPanel(category));
         }
      }

      this.panels.add(new DropdownThemePanel());
   }

   private float layoutWidth() {
      return this.panelsWidth() + 278.0F * this.previewAnimation.getValue();
   }

   public void openEntityEsp1Editor(EntityESPModule module) {
      this.searchPanel.close(false);
      if (this.previewRequested) {
         this.previewRequested = false;
      } else {
         this.releasePanels();

         for (DropdownCategoryPanel panel : this.panels) {
            for (DropdownModuleEntry entry : panel.getModules()) {
               if (entry.getModule() == module) {
                  entry.expanded = true;
                  this.previewModuleEntry = entry;
               }
            }
         }

         this.entityEspEditor.open(module);
         this.previewRequested = this.entityEspEditor.isOpen();
         if (this.previewModuleEntry != null) {
            this.entityEspEditor.selectSettings(this.previewModuleEntry.getSelectedCategory());
         }

         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.EDITOR);
      }
   }

   private float uiScale() {
      float horizontalScale = (float)(MC.getWindow().getScreenWidth() - 40) / Math.max(1.0F, this.layoutWidth());
      float verticalScale = (float)(MC.getWindow().getScreenHeight() - 188) / 490.0F;
      return Math.clamp(Math.min(horizontalScale, verticalScale), 0.1F, 1.0F);
   }

   private float previewX() {
      return this.getGuiX() + this.panelsWidth() + 18.0F * this.previewAnimation.getValue();
   }

   private float panelsWidth() {
      return (float)this.panels.size() * 210.0F + (float)(this.panels.size() - 1) * 12.0F;
   }

   @Override
   public float getModuleViewportY() {
      return this.getGuiY() + 51.0F;
   }

   @Override
   public float getGuiX() {
      return ((float)MC.getWindow().getScreenWidth() / this.uiScale() - this.layoutWidth()) * 0.5F;
   }

   @Override
   public float getGuiWidth() {
      return this.layoutWidth();
   }

   @Override
   public boolean keyPressed(int keyCode, int scancode, int modifiers) {
      return this.keyPressedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 1, modifiers));
   }

   public boolean keyPressedOriginalCompat(KeyEvent event) {
      if (this.keybindPopup.keyPressed(event.key())) {
         return true;
      } else if (DropdownColorWidget.keyPressedActive(event.key(), event.modifiers())) {
         return true;
      } else if (event.key() == 70 && (event.modifiers() & 2) != 0) {
         this.openSearch();
         return true;
      } else if (this.searchPanel.keyPressed(event.key(), event.modifiers())) {
         return true;
      } else {
         for (DropdownCategoryPanel panel : this.panels) {
            if (panel.keyPressed(event.key(), event.scancode(), event.modifiers())) {
               return true;
            }
         }

         if (event.key() == 256 && this.previewRequested) {
            this.previewRequested = false;
            return true;
         } else {
            return super.keyPressed(event.key(), event.scancode(), event.modifiers());
         }
      }
   }

   public void onClose() {
      if (this.open) {
         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.CLOSE);
      }

      this.open = false;
      this.searchPanel.close(false);
      this.keybindPopup.close(false);
      DropdownColorWidget.closeActive(false);
      this.releasePanels();
   }

   private void renderPreview(GuiGraphics graphics, float mouseX, float mouseY) {
      float x = this.previewX();
      float y = this.getGuiY();
      float progress = this.previewAnimation.getValue();
      Matrix4f previousMatrix = new Matrix4f(GuiRenderContext.getMatrix());
      float previousOpacity = GuiRenderContext.getOpacity();
      ScreenProjection.scaleAroundRect(x, y + 220.0F, 0.0F, 0.0F, progress);
      GuiRenderContext.setOpacity(previousOpacity * progress);

      try {
         if (this.previewModuleEntry != null) {
            this.entityEspEditor.selectSettings(this.previewModuleEntry.getSelectedCategory());
         }

         ThemePanels.drawGlassCard(x, y, 260.0F, 440.0F, 12.0F);
         GuiRenderContext.drawText(SdfFonts.medium(), PREVIEW_TITLE, x + 14.0F, y + 16.0F, 15, ThemeEditor.Я(ThemeColorRole.TEXT));
         GuiRenderContext.drawText(
            SdfFonts.medium(), Localization.translate(PREVIEW_ROTATION_HINT), x + 14.0F, y + 440.0F - 27.0F, 11, ThemeEditor.Я(ThemeColorRole.SUR_TEXT)
         );
         GuiRenderContext.drawText(SdfFonts.icons(), PREVIEW_CLOSE_ICON, x + 260.0F - 28.0F, y + 17.0F, 10, ThemeEditor.Я(ThemeColorRole.TEXT));
         float previewMouseX = x + (mouseX - x) / progress;
         this.entityEspEditor.renderAnimatedPreview(graphics, x, y + 35.0F, 260.0F, 370.0F, previewMouseX, progress);
      } finally {
         GuiRenderContext.setMatrix(previousMatrix);
         GuiRenderContext.setOpacity(previousOpacity);
      }
   }

   @Override
   public boolean charTyped(char codePoint, int modifiers) {
      return this.charTypedOriginalCompat(new sg.ec.compat.CharacterEvent(codePoint, modifiers));
   }

   public boolean charTypedOriginalCompat(CharacterEvent event) {
      if (this.keybindPopup.isOpen()) {
         return true;
      } else if (DropdownColorWidget.typeActive(event.codepointAsString())) {
         return true;
      } else if (this.searchPanel.typeText(event.codepointAsString())) {
         return true;
      } else {
         for (DropdownCategoryPanel panel : this.panels) {
            if (panel.charTyped((char)event.codepoint(), 0)) {
               return true;
            }
         }

         return super.charTyped((char) event.codepoint(), event.modifiers());
      }
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      return this.mouseClickedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), false);
   }

   public boolean mouseClickedOriginalCompat(MouseButtonEvent event, boolean doubleClick) {
      if (!this.open) {
         return true;
      } else if (this.revealRenderer.isActive()) {
         return true;
      } else {
         Vector2f mouse = this.mouse(event.x(), event.y());
         if (event.button() == 2 && this.keybindPopup.isOpen()) {
            for (DropdownCategoryPanel panel : this.panels) {
               if (panel.containsViewport(mouse.x, mouse.y)) {
                  for (DropdownModuleEntry entry : panel.getModules()) {
                     if (this.keybindPopup.isOpenFor(entry.getModule())
                        && ScreenProjection.containsPoint(
                           (double)mouse.x, (double)mouse.y, (double)entry.getX(), (double)entry.getY(), (double)entry.getWidth(), 32.0
                        )) {
                        this.keybindPopup.close(false);
                        return true;
                     }
                  }
               }
            }
         }

         if (this.keybindPopup.mouseClicked(mouse.x, mouse.y, event.button())) {
            return true;
         } else if (DropdownColorWidget.clickActive(mouse.x, mouse.y, event.button())) {
            return true;
         } else {
            for (DropdownCategoryPanel bindingPanel : this.panels) {
               if (bindingPanel.captureBinding(event.button())) {
                  return true;
               }
            }

            if (this.searchPanel.mouseClicked(mouse.x, mouse.y, event.button())) {
               return true;
            } else {
               float previewProgress = this.previewAnimation.getValue();
               float previewTop = this.getGuiY() + 220.0F * (1.0F - previewProgress);
               if (this.previewRequested
                  && previewProgress > 0.8F
                  && ScreenProjection.containsPoint(
                     (double)mouse.x,
                     (double)mouse.y,
                     (double)this.previewX(),
                     (double)previewTop,
                     (double)(260.0F * previewProgress),
                     (double)(440.0F * previewProgress)
                  )) {
                  float previewMouseX = this.previewX() + (mouse.x - this.previewX()) / previewProgress;
                  float previewMouseY = this.getGuiY() + (mouse.y - previewTop) / previewProgress;
                  if (event.button() == 0
                     && ScreenProjection.containsPoint(
                        (double)previewMouseX, (double)previewMouseY, (double)(this.previewX() + 260.0F - 38.0F), (double)(this.getGuiY() + 8.0F), 30.0, 30.0
                     )) {
                     this.previewRequested = false;
                  } else if (event.button() == 1) {
                     this.entityEspEditor.startPreviewDrag(previewMouseX);
                  }

                  return true;
               } else {
                  for (DropdownCategoryPanel focusPanel : this.panels) {
                     boolean insidePanel = ScreenProjection.containsPoint(
                        (double)mouse.x,
                        (double)mouse.y,
                        (double)focusPanel.getX(),
                        (double)focusPanel.getY(),
                        (double)focusPanel.getWidth(),
                        (double)focusPanel.getHeight()
                     );
                     if (!insidePanel || !(focusPanel instanceof DropdownThemePanel)) {
                        focusPanel.clearFocus();
                     }
                  }

                  for (DropdownCategoryPanel clickedPanel : this.panels) {
                     if (ScreenProjection.containsPoint(
                        (double)mouse.x,
                        (double)mouse.y,
                        (double)clickedPanel.getX(),
                        (double)clickedPanel.getY(),
                        (double)clickedPanel.getWidth(),
                        (double)clickedPanel.getHeight()
                     )) {
                        clickedPanel.mouseClicked(mouse.x, mouse.y, event.button());
                        break;
                     }
                  }

                  return true;
               }
            }
         }
      }
   }

   @Override
   public float getModuleViewportWidth() {
      return this.panelsWidth();
   }

   public void tick() {
      this.visibilityAnimation.tick(this.open);
      DimasikClient.getInstance().getManagers().getThemes().commitIfChanged();
      if (!this.open && this.visibilityAnimation.getEasedValue() < 0.1F) {
         super.onClose();
      }
   }

   protected void extractPanorama(GuiGraphics var1, float var2) {
   }

   public boolean isPauseScreen() {
      return false;
   }

   @Override
   public Vector2f toScreenPosition(float x, float y) {
      return new Vector2f(x, y).mul(this.uiScale());
   }

   @Override
   public GuiGraphics getFrameContext() {
      return this.frameContext;
   }

   void openSearch() {
      this.releasePanels();
      this.keybindPopup.close(false);
      DropdownColorWidget.closeActive(false);
      this.searchPanel.open();
   }

   protected void init() {
      if (!this.revealInitialized) {
         this.revealInitialized = true;
         this.revealRenderer.start((float)MC.mouseHandler.xpos(), (float)MC.mouseHandler.ypos());
         this.visibilityAnimation.setCurrent(1.0F);
         this.visibilityAnimation.setPrevious(1.0F);
         this.visibilityAnimation.setEasedValue(1.0F);
         this.visibilityAnimation.configure(0.0F, 1.0F, 0.22F, FloatEasings.SINE_OUT, 1.0F);
      }

      this.open = true;
      ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.OPEN);
   }

   public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
      this.frameContext = graphics;
      this.previewAnimation.update(this.previewRequested ? 1.0F : 0.0F);
      if (!this.previewRequested && this.previewAnimation.getValue() < 0.005F && this.entityEspEditor.isOpen()) {
         this.entityEspEditor.close();
      }

      DimasikClient.getInstance().getManagers().getModules().getClickGui().applyLanguage();
      this.visibilityAnimation.configure(0.0F, 1.0F, this.open ? 0.22F : 0.16F, FloatEasings.SINE_OUT, MC.getDeltaTracker().getGameTimeDeltaPartialTick(true));
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.resetOpacity();
      GuiRenderContext.disableScissor();
      boolean backgroundEnabled = DimasikClient.getInstance().getManagers().getModules().getClickGui().isBackgroundShaderEnabled()
         && ClickGuiConfig.getQuality() > 0;
      this.backgroundAnimation.update(this.open && backgroundEnabled ? 1.0F : 0.0F);
      this.panelBackground.draw(this.backgroundAnimation.getValue(), ThemeEditor.Я(ThemeColorRole.MAIN), ThemeEditor.Я(ThemeColorRole.MAIN_TWO));
      this.backdropAnimation.update(this.open ? 1.0F : 0.0F);
      GuiRenderContext.drawRoundedRect(
         0.0F,
         0.0F,
         (float)MC.getWindow().getScreenWidth(),
         (float)MC.getWindow().getScreenHeight(),
         0.0F,
         ColorUtils.packArgb(0, 0, 0, (double)(48.0F * this.backdropAnimation.getValue()))
      );
      this.revealRenderer.captureBackground();
      ThemeWaveRenderer.INSTANCE.beginFrame();
      this.renderGui(graphics, mouseX, mouseY, partialTick);
      ThemeWaveRenderer.INSTANCE.renderFrame();
      float scale = this.uiScale();
      this.revealRenderer
         .render(
            (this.getGuiX() - 32.0F) * scale,
            (this.getGuiY() - 45.0F) * scale,
            (this.layoutWidth() + 64.0F) * scale,
            565.0F * scale,
            ThemeEditor.Я(ThemeColorRole.MAIN)
         );
   }

   @Override
   public float getModuleViewportX() {
      return this.getGuiX();
   }

   @Override
   public boolean mouseReleased(double mouseX, double mouseY, int button) {
      return this.mouseReleasedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 0, 0));
   }

   public boolean mouseReleasedOriginalCompat(MouseButtonEvent event) {
      Vector2f mouse = this.mouse(event.x(), event.y());
      DropdownColorWidget.releaseActive(event.button());
      if (this.entityEspEditor.isOpen()) {
         this.entityEspEditor.mouseReleased((double)mouse.x, (double)mouse.y, event.button());
      }

      for (DropdownCategoryPanel panel : this.panels) {
         panel.mouseReleased(mouse.x, mouse.y, event.button());
      }

      return true;
   }

   protected void extractBlurredBackground(GuiGraphics var1) {
   }

   @Override
   public float getGuiY() {
      return ((float)MC.getWindow().getScreenHeight() / this.uiScale() - 440.0F - 50.0F) * 0.5F;
   }

   @Override
   public float getSidebarWidth() {
      return 0.0F;
   }

   void restoreBackdrop(float backgroundOpacity, float backdropOpacity) {
      this.backgroundAnimation.reset(backgroundOpacity);
      this.backdropAnimation.reset(backdropOpacity);
   }

   private Vector2f mouse(double mouseX, double mouseY) {
      return ScreenProjection.guiToPixels(mouseX, mouseY).div(this.uiScale());
   }

   void revealModule(DropdownModuleEntry entry) {
      this.releasePanels();
      entry.getPanel().highlight(entry);
      ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.EDITOR);
   }

   public void openModuleBind(Module module, float x, float y) {
      this.searchPanel.close(false);
      if (this.keybindPopup.isOpenFor(module)) {
         this.keybindPopup.close(false);
      } else {
         this.releasePanels();
         DropdownColorWidget.closeActive(true);
         this.keybindPopup.open(module, x, y, this.uiScale());
      }
   }
}
