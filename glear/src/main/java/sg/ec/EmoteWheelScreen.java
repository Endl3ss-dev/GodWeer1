package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.lwjgl.glfw.GLFW;

public final class EmoteWheelScreen extends Screen implements MinecraftAccess {
   private static final int Щ4 = 8;
   private static final float Щж = 0.0F;
   private final PlayerEmotesModule module;
   private final int activationKey;
   private final PotionWheelRenderer renderer = new PotionWheelRenderer();
   private final float[] sectorHover = new float[8];
   private float centerX;
   private float centerY;
   private float outerRadius;
   private float scale;
   private float openProgress;
   private float deltaSeconds;
   private float titleOpacity;
   private float selectionProgress = 1.0F;
   private int previousSelection = -1;
   private String selectedTitle = "";
   private int selectedSector = -1;
   private int page;
   private boolean closing;
   private boolean activateOnClose;
   private long lastFrameNanos = System.nanoTime();
   private static final String SCREEN_TITLE = new String("Эмоции");
   private static final float REFERENCE_HEIGHT = 720.0F;
   private static final float MIN_SCALE = 0.85F;
   private static final float MAX_SCALE = 1.55F;
   private static final float CENTER_X_FRACTION = 0.5F;
   private static final float CENTER_Y_FRACTION = 0.5F;
   private static final float BASE_OUTER_RADIUS = 174.0F;
   private static final float CLOSE_PROGRESS_THRESHOLD = 0.008F;
   private static final float OPEN_OPACITY_SCALE = 255.0F;
   private static final double BACKGROUND_ALPHA = 60.0;
   private static final float OUTER_RADIUS_BASE_SCALE = 0.78F;
   private static final float OUTER_RADIUS_ANIMATION_SCALE = 0.22F;
   private static final float BASE_INNER_RADIUS = 72.0F;
   private static final float SECTOR_ANGLE = (float) (Math.PI / 4);
   private static final float SECTOR_STAGGER = 0.16F;
   private static final float STAGGER_DIVISOR = 7.0F;
   private static final float MIN_SECTOR_VISIBILITY = 0.002F;
   private static final float HOVER_RESPONSE = 16.0F;
   private static final float SECTOR_BASE_SCALE = 0.7F;
   private static final float SECTOR_ANIMATION_SCALE = 0.3F;
   private static final float HOVER_RADIUS_EXPANSION = 6.0F;
   private static final float START_ANGLE = (float) (-Math.PI / 2);
   private static final float OPEN_ANGLE_OFFSET = 0.34F;
   private static final float ACCENT_OPACITY = 0.8F;
   private static final float BLUR_SECTOR_GAP = 6.5F;
   private static final float BLUR_SECTOR_FEATHER = 2.2F;
   private static final float FILL_SECTOR_GAP = 6.5F;
   private static final float FILL_SECTOR_FEATHER = 2.2F;
   private static final float ICON_ANGLE_FRACTION = 0.5F;
   private static final float ICON_RADIUS_FRACTION = 0.5F;
   private static final float ICON_HOVER_RADIUS = 4.0F;
   private static final float ICON_BASE_SIZE = 31.0F;
   private static final float ICON_HOVER_GROWTH = 5.0F;
   private static final float ICON_BASE_SCALE = 0.48F;
   private static final float ICON_ANIMATION_SCALE = 0.52F;
   private static final float ICON_X_CENTERING = 0.5F;
   private static final float ICON_Y_CENTERING = 0.5F;
   private static final float ICON_CORNER_RADIUS = 6.0F;
   private static final float ICON_ACCENT_HOVER_THRESHOLD = 0.25F;
   private static final long SPINNER_PERIOD_MILLIS = 5000L;
   private static final float SPINNER_PERIOD_SCALE = 5000.0F;
   private static final float SPINNER_FULL_ANGLE = (float) (Math.PI * 2);
   private static final float SPINNER_INNER_RADIUS_SCALE = 0.7F;
   private static final float SPINNER_SPAN = 0.55F;
   private static final float SPINNER_FEATHER = 26.0F;
   private static final double SPINNER_ALPHA = 20.0;
   private static final float CENTER_BASE_RADIUS = 46.0F;
   private static final float CENTER_BASE_SCALE = 0.82F;
   private static final float CENTER_ANIMATION_SCALE = 0.18F;
   private static final float CENTER_BLUR_RADIUS = 14.0F;
   private static final double CENTER_BLUR_ALPHA = 200.0;
   private static final double CENTER_FILL_ALPHA = 150.0;
   private static final float SELECTION_RESPONSE = 12.0F;
   private static final float TITLE_OPACITY_RESPONSE = 14.0F;
   private static final float SELECTED_ICON_SIZE = 39.0F;
   private static final float SELECTED_ICON_BASE_SCALE = 0.75F;
   private static final float SELECTED_ICON_ANIMATION_SCALE = 0.25F;
   private static final float SELECTED_ICON_X_CENTERING = 0.5F;
   private static final float SELECTED_ICON_Y_OFFSET = 0.62F;
   private static final float SELECTED_ICON_CORNER_RADIUS = 8.0F;
   private static final float CENTER_TEXT_SIZE = 11.0F;
   private static final String CENTER_TITLE = new String("Эмоции");
   private static final float CENTER_TEXT_X_CENTERING = 0.5F;
   private static final float CENTER_TEXT_Y_OFFSET = 8.0F;
   private static final float PAGE_TEXT_SIZE = 8.0F;
   private static final float PAGE_TEXT_X_CENTERING = 0.5F;
   private static final float PAGE_TEXT_Y_OFFSET = 25.0F;
   private static final float TITLE_VISIBILITY_THRESHOLD = 0.02F;
   private static final float TITLE_TEXT_SIZE = 10.0F;
   private static final float TITLE_HORIZONTAL_PADDING = 28.0F;
   private static final float TITLE_HEIGHT = 24.0F;
   private static final float TITLE_X_CENTERING = 0.5F;
   private static final float TITLE_Y_GAP = 14.0F;
   private static final float TITLE_BLUR_RADIUS = 12.0F;
   private static final float TITLE_BLUR_CORNER_FRACTION = 0.5F;
   private static final double TITLE_BLUR_ALPHA = 230.0;
   private static final float TITLE_FILL_CORNER_FRACTION = 0.5F;
   private static final double TITLE_FILL_ALPHA = 100.0;
   private static final float TITLE_TEXT_X_CENTERING = 0.5F;
   private static final float TITLE_TEXT_Y_CENTERING = 0.5F;
   private static final float TITLE_FONT_Y_CENTERING = 0.5F;
   private static final float SELECTION_INNER_RADIUS = 24.0F;
   private static final float SELECTION_OUTER_MARGIN = 18.0F;
   private static final float SELECTION_ANGLE_OFFSET = (float) (Math.PI / 2);
   private static final float SELECTION_WRAP_ANGLE = (float) (Math.PI * 2);
   private static final float SELECTION_FULL_ANGLE = (float) (Math.PI * 2);
   private static final float SELECTION_SECTOR_COUNT = 8.0F;
   private static final float CURSOR_OUTER_MARGIN = 12.0F;
   private static final float NANOS_PER_SECOND = 1.0E9F;
   private static final float MAX_FRAME_SECONDS = 0.05F;
   private static final float CLOSE_RESPONSE = 12.0F;
   private static final float OPEN_RESPONSE = 8.5F;
   private static final float HUD_CLOSE_PROGRESS_THRESHOLD = 0.008F;
   private static final float CLOSING_OPACITY_SCALE = 255.0F;
   private static final float SMOOTH_CUBIC_COEFFICIENT = 3.0F;
   private static final float OUT_BACK_CUBIC_COEFFICIENT = 2.70158F;
   private static final float OUT_BACK_QUADRATIC_COEFFICIENT = 1.70158F;

   private static int pageCount() {
      return (EmoteDefinition.ALL.size() + 8 - 1) / 8;
   }

   private void activateSelected() {
      int emoteIndex = this.page * 8 + this.selectedSector;
      if (this.selectedSector >= 0 && emoteIndex >= 0 && emoteIndex < EmoteDefinition.ALL.size()) {
         EmotePoseAnimator.Э(EmoteDefinition.ALL.get(emoteIndex));
      }
   }

   public EmoteWheelScreen(PlayerEmotesModule module, int activationKey) {
      super(Component.literal(Localization.translate(SCREEN_TITLE)));
      this.module = module;
      this.activationKey = activationKey;
   }

   private void renderWheel(GuiGraphicsExtractor graphics, float progress) {
      float screenWidth = (float)this.minecraft.getWindow().getScreenWidth();
      float screenHeight = (float)this.minecraft.getWindow().getScreenHeight();
      int accentColor = ThemeEditor.Я(ThemeColorRole.MAIN);
      int pageStart = this.page * 8;
      int availableSectors = Math.min(8, EmoteDefinition.ALL.size() - pageStart);
      GuiRenderContext.drawRoundedRect(0.0F, 0.0F, screenWidth, screenHeight, 0.0F, ColorUtils.packArgb(6, 9, 16, 60.0));
      float expansion = this.outBack(progress);
      float animatedOuterRadius = this.outerRadius * (0.78F + 0.22F * expansion);
      float innerRadius = 72.0F * this.scale;
      float sectorAngle = (float) (Math.PI / 4);
      this.renderer.captureBackground();

      for (int sector = 0; sector < 8; sector++) {
         float delay = 0.16F * (float)sector / 7.0F;
         float sectorProgress = Math.clamp((this.openProgress - delay) / (1.0F - delay), 0.0F, 1.0F);
         float visibility = this.smooth(sectorProgress);
         if (!(visibility < 0.002F)) {
            float sectorExpansion = this.outBack(sectorProgress);
            float hoverTarget = sector == this.selectedSector ? 1.0F : 0.0F;
            this.sectorHover[sector] = this.sectorHover[sector]
               + (hoverTarget - this.sectorHover[sector]) * (1.0F - (float)Math.exp((double)(-this.deltaSeconds * 16.0F)));
            float hover = this.sectorHover[sector];
            float sectorScale = 0.7F + 0.3F * sectorExpansion;
            float sectorInnerRadius = innerRadius * sectorScale;
            float sectorOuterRadius = animatedOuterRadius * sectorScale + hover * 6.0F * this.scale;
            float startAngle = (float) (-Math.PI / 2) + (float)sector * sectorAngle - (1.0F - visibility) * 0.34F;
            boolean available = sector < availableSectors;
            int blurColor = ColorUtils.lerpRgbaVector(
               available ? this.animatedColor(222, 229, 242, 230, visibility) : this.animatedColor(150, 158, 174, 150, visibility),
               this.animatedColor(248, 251, 255, 245, visibility),
               hover
            );
            int fillColor = ColorUtils.lerpRgbaVector(
               available ? this.animatedColor(7, 11, 19, 150, visibility) : this.animatedColor(7, 11, 19, 72, visibility),
               ColorUtils.withOpacity(accentColor, 0.8F * visibility),
               hover
            );
            this.renderer
               .drawBlurredSector(
                  this.centerX, this.centerY, sectorInnerRadius, sectorOuterRadius, startAngle, sectorAngle, 6.5F * this.scale, 2.2F * this.scale, blurColor
               );
            this.renderer
               .drawSector(
                  this.centerX, this.centerY, sectorInnerRadius, sectorOuterRadius, startAngle, sectorAngle, 6.5F * this.scale, 2.2F * this.scale, fillColor
               );
            if (available) {
               EmoteDefinition emote = EmoteDefinition.ALL.get(pageStart + sector);
               float iconAngle = startAngle + sectorAngle * 0.5F;
               float iconRadius = (sectorInnerRadius + sectorOuterRadius) * 0.5F + hover * 4.0F * this.scale;
               float iconSize = (31.0F + hover * 5.0F) * this.scale * (0.48F + 0.52F * sectorExpansion);
               float iconX = this.centerX + (float)Math.cos((double)iconAngle) * iconRadius - iconSize * 0.5F;
               float iconY = this.centerY + (float)Math.sin((double)iconAngle) * iconRadius - iconSize * 0.5F;
               GuiRenderContext.drawTexture(iconX, iconY, iconSize, iconSize, 6.0F * this.scale, hover > 0.25F ? accentColor : -1, emote.icon());
            }
         }
      }

      float spinnerAngle = (float)(System.currentTimeMillis() % 5000L) / 5000.0F * (float) (Math.PI * 2);
      this.renderer
         .drawSector(
            this.centerX,
            this.centerY,
            innerRadius * 0.7F,
            animatedOuterRadius,
            spinnerAngle,
            0.55F,
            0.0F,
            26.0F * this.scale,
            ColorUtils.packArgb(255, 255, 255, 20.0)
         );
      float centerRadius = 46.0F * this.scale * (0.82F + 0.18F * expansion);
      GuiRenderContext.drawBlur(
         this.centerX - centerRadius,
         this.centerY - centerRadius,
         centerRadius * 2.0F,
         centerRadius * 2.0F,
         14.0F,
         centerRadius,
         ColorUtils.packArgb(222, 229, 242, 200.0)
      );
      GuiRenderContext.drawRoundedRect(
         this.centerX - centerRadius,
         this.centerY - centerRadius,
         centerRadius * 2.0F,
         centerRadius * 2.0F,
         centerRadius,
         ColorUtils.packArgb(7, 11, 19, 150.0)
      );
      if (this.selectedSector != this.previousSelection) {
         this.previousSelection = this.selectedSector;
         if (this.selectedSector >= 0) {
            this.selectionProgress = 0.0F;
         }
      }

      this.selectionProgress = this.selectionProgress + (1.0F - this.selectionProgress) * (1.0F - (float)Math.exp((double)(-this.deltaSeconds * 12.0F)));
      EmoteDefinition selectedEmote = this.selectedSector >= 0 && this.selectedSector < availableSectors
         ? EmoteDefinition.ALL.get(pageStart + this.selectedSector)
         : null;
      if (selectedEmote != null) {
         this.selectedTitle = selectedEmote.title();
      }

      float titleTargetOpacity = selectedEmote == null ? 0.0F : 1.0F;
      this.titleOpacity = this.titleOpacity + (titleTargetOpacity - this.titleOpacity) * (1.0F - (float)Math.exp((double)(-this.deltaSeconds * 14.0F)));
      if (selectedEmote != null) {
         float selectionVisibility = this.smooth(this.selectionProgress);
         float selectedIconSize = 39.0F * this.scale * (0.75F + 0.25F * this.outBack(selectionVisibility));
         GuiRenderContext.drawTexture(
            this.centerX - selectedIconSize * 0.5F,
            this.centerY - selectedIconSize * 0.62F,
            selectedIconSize,
            selectedIconSize,
            8.0F * this.scale,
            accentColor,
            selectedEmote.icon()
         );
      } else {
         int centerFontSize = Math.max(10, Math.round(11.0F * this.scale));
         String centerTitle = Localization.translate(CENTER_TITLE);
         float centerTextWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), centerTitle, centerFontSize);
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            centerTitle,
            this.centerX - centerTextWidth * 0.5F,
            this.centerY - 8.0F * this.scale,
            centerFontSize,
            ThemeEditor.Я(ThemeColorRole.ACTIVE_TEXT)
         );
      }

      String pageText = this.page + 1 + " / " + pageCount();
      int pageFontSize = Math.max(8, Math.round(8.0F * this.scale));
      float pageTextWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), pageText, pageFontSize);
      GuiRenderContext.drawText(
         SdfFonts.medium(),
         pageText,
         this.centerX - pageTextWidth * 0.5F,
         this.centerY + 25.0F * this.scale,
         pageFontSize,
         ThemeEditor.Я(ThemeColorRole.DEACTIVE_TEXT)
      );
      if (this.titleOpacity > 0.02F && !this.selectedTitle.isEmpty()) {
         int titleFontSize = Math.max(9, Math.round(10.0F * this.scale));
         float titleTextWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), Localization.translate(this.selectedTitle), titleFontSize);
         float titleWidth = titleTextWidth + 28.0F * this.scale;
         float titleHeight = 24.0F * this.scale;
         float titleX = this.centerX - titleWidth * 0.5F;
         float titleY = this.centerY + this.outerRadius + 14.0F * this.scale;
         float previousOpacity = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(previousOpacity * this.titleOpacity);
         GuiRenderContext.drawBlur(titleX, titleY, titleWidth, titleHeight, 12.0F, titleHeight * 0.5F, ColorUtils.packArgb(222, 229, 242, 230.0));
         GuiRenderContext.drawRoundedRect(titleX, titleY, titleWidth, titleHeight, titleHeight * 0.5F, ColorUtils.packArgb(7, 11, 19, 100.0));
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            Localization.translate(this.selectedTitle),
            this.centerX - titleTextWidth * 0.5F,
            titleY + titleHeight * 0.5F - (float)titleFontSize * 0.5F - 1.0F,
            titleFontSize,
            ThemeEditor.Я(ThemeColorRole.ACTIVE_TEXT)
         );
         GuiRenderContext.setOpacity(previousOpacity);
      }
   }

   protected void extractMenuBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, int width, int height) {
   }

   public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
      if (event.button() == 0 && this.selectedSector >= 0) {
         this.finish(true);
         return true;
      } else if (event.button() == 1) {
         EmotePoseAnimator.Ев();
         this.finish(false);
         return true;
      } else {
         return true;
      }
   }

   private Vector2f clampMouse(Vector2f mouse) {
      float deltaX = mouse.x - this.centerX;
      float deltaY = mouse.y - this.centerY;
      float distance = (float)Math.sqrt((double)(deltaX * deltaX + deltaY * deltaY));
      float maxRadius = this.outerRadius + 12.0F * this.scale;
      if (!(distance <= maxRadius) && distance != 0.0F) {
         float clampedX = this.centerX + deltaX / distance * maxRadius;
         float clampedY = this.centerY + deltaY / distance * maxRadius;
         this.warpCursor(clampedX, clampedY);
         return new Vector2f(clampedX, clampedY);
      } else {
         return mouse;
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      if (!this.closing && verticalAmount != 0.0) {
         this.page = Math.floorMod(this.page + (verticalAmount < 0.0 ? 1 : -1), pageCount());
         this.selectedSector = -1;
         this.previousSelection = -1;
         this.titleOpacity = 0.0F;

         for (int sector = 0; sector < this.sectorHover.length; sector++) {
            this.sectorHover[sector] = 0.0F;
         }
      }

      return true;
   }

   public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.disableScissor();
      GuiRenderContext.resetOpacity();
      float screenWidth = (float)this.minecraft.getWindow().getScreenWidth();
      float screenHeight = (float)this.minecraft.getWindow().getScreenHeight();
      this.scale = Math.clamp(screenHeight / 720.0F, 0.85F, 1.55F);
      this.centerX = (float)Math.round(screenWidth * 0.5F);
      this.centerY = (float)Math.round(screenHeight * 0.5F);
      this.outerRadius = 174.0F * this.scale;
      Vector2f mouse = this.clampMouse(ScreenProjection.transformPixelPosition((float)mouseX, (float)mouseY));
      this.updateAnimation();
      if (this.closing && this.openProgress < 0.008F) {
         boolean activate = this.activateOnClose;
         this.minecraft.gui.setScreen(null);
         if (activate) {
            this.activateSelected();
         }
      } else {
         if (!this.closing) {
            this.selectedSector = this.selectedAt(mouse.x, mouse.y);
         }

         float visibility = this.smooth(this.openProgress);
         GuiRenderContext.setOpacity(255.0F * visibility);
         this.renderWheel(graphics, visibility);
         GuiRenderContext.resetOpacity();
      }
   }

   public boolean renderClosing(GuiGraphicsExtractor graphics) {
      GuiRenderContext.setMatrix(new Matrix4f());
      GuiRenderContext.disableScissor();
      GuiRenderContext.resetOpacity();
      this.updateAnimation();
      if (this.openProgress < 0.008F) {
         if (this.activateOnClose) {
            this.activateSelected();
         }

         return true;
      } else {
         float visibility = this.smooth(this.openProgress);
         GuiRenderContext.setOpacity(255.0F * visibility);
         this.renderWheel(graphics, visibility);
         GuiRenderContext.resetOpacity();
         return false;
      }
   }

   public boolean keyReleased(KeyEvent event) {
      if (event.key() == this.activationKey) {
         this.finish(true);
         return true;
      } else {
         return super.keyReleased(event);
      }
   }

   private void warpCursor(float pixelX, float pixelY) {
      double windowX = (double)(pixelX * (float)this.minecraft.getWindow().getScreenWidth()) / Math.max(1.0, (double)this.minecraft.getWindow().getWidth());
      double windowY = (double)(pixelY * (float)this.minecraft.getWindow().getScreenHeight()) / Math.max(1.0, (double)this.minecraft.getWindow().getHeight());
      GLFW.glfwSetCursorPos(this.minecraft.getWindow().handle(), windowX, windowY);
   }

   private int selectedAt(float mouseX, float mouseY) {
      float deltaX = mouseX - this.centerX;
      float deltaY = mouseY - this.centerY;
      float distance = (float)Math.sqrt((double)(deltaX * deltaX + deltaY * deltaY));
      if (!(distance < 24.0F * this.scale) && !(distance > this.outerRadius + 18.0F * this.scale)) {
         float angle = (float)Math.atan2((double)deltaY, (double)deltaX) + (float) (Math.PI / 2);
         if (angle < 0.0F) {
            angle += (float) (Math.PI * 2);
         }

         int sector = Math.min(7, (int)(angle / (float) (Math.PI * 2) * 8.0F));
         return this.page * 8 + sector < EmoteDefinition.ALL.size() ? sector : -1;
      } else {
         return -1;
      }
   }

   public void finish(boolean activate) {
      if (!this.closing) {
         this.closing = true;
         this.activateOnClose = activate;
         this.module.setClosingScreen(this);
         this.minecraft.gui.setScreen(null);
      }
   }

   public void onClose() {
      this.finish(false);
   }

   private float outBack(float progress) {
      float offset = Math.clamp(progress, 0.0F, 1.0F) - 1.0F;
      return 1.0F + 2.70158F * offset * offset * offset + 1.70158F * offset * offset;
   }

   public boolean keyPressed(KeyEvent event) {
      if (event.key() == 256) {
         this.finish(false);
         return true;
      } else {
         return super.keyPressed(event);
      }
   }

   private void updateAnimation() {
      long nowNanos = System.nanoTime();
      this.deltaSeconds = Math.clamp((float)(nowNanos - this.lastFrameNanos) / 1.0E9F, 0.0F, 0.05F);
      this.lastFrameNanos = nowNanos;
      float targetProgress = this.closing ? 0.0F : 1.0F;
      float response = this.closing ? 12.0F : 8.5F;
      this.openProgress = this.openProgress + (targetProgress - this.openProgress) * (1.0F - (float)Math.exp((double)(-this.deltaSeconds * response)));
   }

   protected void extractPanorama(GuiGraphicsExtractor graphics, float partialTick) {
   }

   private int animatedColor(int red, int green, int blue, int alpha, float opacity) {
      return ColorUtils.packArgb(red, green, blue, (double)((float)alpha * Math.clamp(opacity, 0.0F, 1.0F)));
   }

   public boolean isPauseScreen() {
      return false;
   }

   private float smooth(float progress) {
      float clampedProgress = Math.clamp(progress, 0.0F, 1.0F);
      return clampedProgress * clampedProgress * (3.0F - 2.0F * clampedProgress);
   }
}
