package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import org.joml.Matrix4f;

public final class ModuleKeybindPopup {
   private static final float Еl = 174.0F;
   private static final float Ео = 0.0F;
   private final TimedAnimation visibilityAnimation = new TimedAnimation(0.0F, 9.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation captureAnimation = new TimedAnimation(0.0F, 6.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation keyWidthAnimation = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation keyBounceAnimation = new TimedAnimation(1.0F, 4.0F, DoubleEasings.ELASTIC_OUT);
   private final TimedAnimation confirmationRingAnimation = new TimedAnimation(1.0F, 2.5F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation confirmationFlashAnimation = new TimedAnimation(0.0F, 3.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation deleteHoverAnimation = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
   private Module module;
   private boolean open;
   private boolean capturingKey;
   private float anchorX;
   private float anchorY;
   private float x;
   private float y;
   private static final float VISIBILITY_SPEED = 9.0F;
   private static final float CAPTURE_SPEED = 6.0F;
   private static final float KEY_WIDTH_SPEED = 10.0F;
   private static final float KEY_BOUNCE_SPEED = 4.0F;
   private static final float CONFIRMATION_RING_SPEED = 2.5F;
   private static final float CONFIRMATION_FLASH_SPEED = 3.0F;
   private static final float DELETE_HOVER_SPEED = 12.0F;
   private static final float MIN_LAYOUT_SCALE_X = 0.1F;
   private static final float MIN_LAYOUT_SCALE_Y = 0.1F;
   private static final float SCALE_PADDING_WIDTH = 174.0F;
   private static final float SCALE_PADDING_FACTOR = 0.5F;
   private static final float ANCHOR_SIDE_FACTOR = 0.5F;
   private static final float LEFT_PLACEMENT_WIDTH = 174.0F;
   private static final float LEFT_PLACEMENT_GAP = 10.0F;
   private static final float RIGHT_PLACEMENT_GAP = 10.0F;
   private static final float MIN_X_MARGIN = 8.0F;
   private static final float NARROW_X_MARGIN = 8.0F;
   private static final float RIGHT_PLACEMENT_WIDTH = 174.0F;
   private static final float RIGHT_MARGIN = 8.0F;
   private static final float ANCHOR_Y_OFFSET = 4.0F;
   private static final float MIN_Y_MARGIN = 8.0F;
   private static final float NARROW_Y_MARGIN = 8.0F;
   private static final float LAYOUT_HEIGHT = 112.0F;
   private static final float BOTTOM_MARGIN = 20.0F;
   private static final float OPEN_Y_OFFSET = 12.0F;
   private static final float CLOSE_THRESHOLD = 0.005F;
   private static final float DRAW_PIVOT_X = 87.0F;
   private static final float DRAW_MOUSE_PIVOT_X = 87.0F;
   private static final float DRAW_PIVOT_Y = 56.0F;
   private static final float DRAW_MOUSE_PIVOT_Y = 56.0F;
   private static final float DRAW_SCALE_WIDTH = 174.0F;
   private static final float DRAW_SCALE_HEIGHT = 112.0F;
   private static final float GLASS_WIDTH = 174.0F;
   private static final float GLASS_HEIGHT = 112.0F;
   private static final float GLASS_RADIUS = 16.0F;
   private static final float SHADOW_WIDTH = 174.0F;
   private static final float SHADOW_HEIGHT = 112.0F;
   private static final float SHADOW_RADIUS = 24.0F;
   private static final float BLUR_WIDTH = 174.0F;
   private static final float BLUR_HEIGHT = 112.0F;
   private static final float BLUR_STRENGTH = 30.0F;
   private static final float BLUR_RADIUS = 16.0F;
   private static final float SOLID_WIDTH = 174.0F;
   private static final float SOLID_HEIGHT = 112.0F;
   private static final float SOLID_RADIUS = 16.0F;
   private static final float OUTLINE_WIDTH = 174.0F;
   private static final float OUTLINE_HEIGHT = 112.0F;
   private static final float OUTLINE_RADIUS = 16.0F;
   private static final double PULSE_TIME_DIVISOR = 240.0;
   private static final double PULSE_AMPLITUDE = 0.5;
   private static final double PULSE_OFFSET = 0.5;
   private static final String CAPTURE_WIDTH_TEXT = new String("...");
   private static final float MIN_KEY_WIDTH = 28.0F;
   private static final float KEY_HORIZONTAL_PADDING = 12.0F;
   private static final float CAPTURE_EXTRA_WIDTH = 10.0F;
   private static final float MIN_MODE_WIDTH = 40.0F;
   private static final float MODE_HORIZONTAL_PADDING = 14.0F;
   private static final float KEY_LAYOUT_WIDTH = 174.0F;
   private static final float KEY_RIGHT_MARGIN = 12.0F;
   private static final float MODE_LAYOUT_WIDTH = 174.0F;
   private static final float MODE_RIGHT_MARGIN = 12.0F;
   private static final float KEY_ROW_Y = 10.0F;
   private static final float MODE_ROW_Y = 40.0F;
   private static final float DELETE_ROW_Y = 74.0F;
   private static final String KEY_ICON = new String("*");
   private static final float KEY_ICON_X = 12.0F;
   private static final String KEY_CENTERING_ICON = new String("*");
   private static final float KEY_ICON_CENTER_Y = 10.0F;
   private static final float KEY_ICON_SIZE = 13.0F;
   private static final String KEY_LABEL = new String("Key");
   private static final float KEY_LABEL_X = 30.0F;
   private static final float KEY_LABEL_Y = 3.0F;
   private static final String MODE_ICON = new String("@");
   private static final float MODE_ICON_X = 12.0F;
   private static final String MODE_CENTERING_ICON = new String("@");
   private static final float MODE_ICON_CENTER_Y = 10.0F;
   private static final float MODE_ICON_SIZE = 13.0F;
   private static final String MODE_LABEL = new String("Mode");
   private static final float MODE_LABEL_X = 30.0F;
   private static final float MODE_LABEL_Y = 3.0F;
   private static final float BOUNCE_EXPANSION = 6.0F;
   private static final float CAPTURE_EXPANSION_BASE = 0.5F;
   private static final float KEY_VERTICAL_EXPANSION = 0.6F;
   private static final float KEY_BUTTON_HEIGHT = 20.0F;
   private static final float KEY_HEIGHT_EXPANSION = 1.2F;
   private static final float KEY_BUTTON_RADIUS = 5.0F;
   private static final float KEY_RADIUS_EXPANSION = 0.4F;
   private static final float CAPTURE_GLOW_BASE = 0.35F;
   private static final float CAPTURE_GLOW_PULSE = 0.4F;
   private static final float CONFIRMATION_GLOW = 0.7F;
   private static final float GLOW_THRESHOLD = 0.01F;
   private static final float KEY_GLOW_RADIUS = 10.0F;
   private static final float IDLE_KEY_OPACITY = 0.1F;
   private static final float CAPTURE_OUTLINE_THRESHOLD = 0.01F;
   private static final float CAPTURE_OUTLINE_BASE = 0.25F;
   private static final float CAPTURE_OUTLINE_PULSE = 0.45F;
   private static final float RING_EXPANSION = 5.0F;
   private static final float RING_THICKNESS = 1.5F;
   private static final float RING_OPACITY = 0.7F;
   private static final float FLASH_THRESHOLD = 0.01F;
   private static final double FLASH_ALPHA = 255.0;
   private static final float FLASH_OPACITY = 0.6F;
   private static final float KEY_TEXT_FADE_WIDTH = 10.0F;
   private static final float KEY_TEXT_LAYOUT_WIDTH = 174.0F;
   private static final float KEY_TEXT_RIGHT_MARGIN = 16.0F;
   private static final float CAPTURE_TEXT_BASE_ALPHA = 180.0F;
   private static final float CAPTURE_TEXT_PULSE_ALPHA = 75.0F;
   private static final float CAPTURE_ALPHA_SCALE = 255.0F;
   private static final float IDLE_ALPHA_SCALE = 255.0F;
   private static final float IDLE_TEXT_OPACITY = 0.8F;
   private static final float KEY_TEXT_Y = 3.0F;
   private static final float MODE_BUTTON_HEIGHT = 20.0F;
   private static final float MODE_BUTTON_RADIUS = 5.0F;
   private static final float MODE_BUTTON_OPACITY = 0.14F;
   private static final float MODE_TEXT_CENTER_FACTOR = 0.5F;
   private static final float MODE_TEXT_Y = 3.0F;
   private static final float DIVIDER_X = 10.0F;
   private static final float DIVIDER_Y = 66.0F;
   private static final float DIVIDER_WIDTH = 154.0F;
   private static final float DELETE_HOVER_X = 6.0F;
   private static final double DELETE_HOVER_WIDTH = 162.0;
   private static final double DELETE_HOVER_HEIGHT = 26.0;
   private static final float DELETE_HOVER_THRESHOLD = 0.01F;
   private static final float DELETE_BACKGROUND_X = 6.0F;
   private static final float DELETE_BACKGROUND_WIDTH = 162.0F;
   private static final float DELETE_BACKGROUND_HEIGHT = 26.0F;
   private static final float DELETE_BACKGROUND_RADIUS = 7.0F;
   private static final float DELETE_BACKGROUND_OPACITY = 0.1F;
   private static final double DELETE_TEXT_ALPHA = 255.0;
   private static final String DELETE_ICON = new String("\ue138");
   private static final float DELETE_ICON_X = 12.0F;
   private static final String DELETE_CENTERING_ICON = new String("\ue138");
   private static final float DELETE_ICON_CENTER_Y = 13.0F;
   private static final float DELETE_ICON_SIZE = 13.0F;
   private static final String DELETE_LABEL = new String("Удалить");
   private static final float DELETE_LABEL_X = 30.0F;
   private static final float DELETE_LABEL_Y = 6.0F;
   private static final float MAX_OPEN_SCALE = 1.25F;
   private static final float OPEN_SCALE_DIVISOR = 4.0F;
   private static final long CAPTURE_DOT_PERIOD_MILLIS = 280L;
   private static final long CAPTURE_DOT_COUNT = 3L;
   private static final String CAPTURE_DOT = new String(".");
   private static final String UNBOUND_TEXT = new String("None");
   private static final String SPACE_TEXT = new String("SPACE");
   private static final String LEFT_SHIFT_TEXT = new String("L-SHIFT");
   private static final String RIGHT_SHIFT_TEXT = new String("R-SHIFT");
   private static final String LEFT_CONTROL_TEXT = new String("L-CTRL");
   private static final String RIGHT_CONTROL_TEXT = new String("R-CTRL");
   private static final String LEFT_ALT_TEXT = new String("L-ALT");
   private static final String RIGHT_ALT_TEXT = new String("R-ALT");
   private static final String ENTER_TEXT = new String("ENTER");
   private static final String TAB_TEXT = new String("TAB");
   private static final String CAPS_LOCK_TEXT = new String("CAPS");
   private static final String UP_TEXT = new String("UP");
   private static final String DOWN_TEXT = new String("DOWN");
   private static final String LEFT_TEXT = new String("LEFT");
   private static final String RIGHT_TEXT = new String("RIGHT");
   private static final String HOME_TEXT = new String("HOME");
   private static final String END_TEXT = new String("END");
   private static final String INSERT_TEXT = new String("INSERT");
   private static final String PAGE_UP_TEXT = new String("PAGE UP");
   private static final String PAGE_DOWN_TEXT = new String("PAGE DOWN");
   private static final float CLICK_PIVOT_X = 87.0F;
   private static final float CLICK_MOUSE_PIVOT_X = 87.0F;
   private static final float CLICK_PIVOT_Y = 56.0F;
   private static final float CLICK_MOUSE_PIVOT_Y = 56.0F;
   private static final double CLICK_WIDTH = 174.0;
   private static final double CLICK_HEIGHT = 112.0;
   private static final float MIN_KEY_HIT_WIDTH = 28.0F;
   private static final float KEY_HIT_PADDING = 12.0F;
   private static final float MIN_MODE_HIT_WIDTH = 40.0F;
   private static final float MODE_HIT_PADDING = 14.0F;
   private static final float KEY_HIT_LAYOUT_WIDTH = 174.0F;
   private static final float KEY_HIT_RIGHT_MARGIN = 12.0F;
   private static final float KEY_HIT_Y = 10.0F;
   private static final double KEY_HIT_HEIGHT = 20.0;
   private static final float CAPTURE_BOUNCE_START = 0.72F;
   private static final float MODE_HIT_LAYOUT_WIDTH = 174.0F;
   private static final float MODE_HIT_RIGHT_MARGIN = 12.0F;
   private static final float MODE_HIT_Y = 40.0F;
   private static final double MODE_HIT_HEIGHT = 20.0;
   private static final float DELETE_HIT_X = 6.0F;
   private static final float DELETE_HIT_Y = 74.0F;
   private static final double DELETE_HIT_WIDTH = 162.0;
   private static final double DELETE_HIT_HEIGHT = 26.0;
   private static final double SCROLL_HIT_WIDTH = 174.0;
   private static final double SCROLL_HIT_HEIGHT = 112.0;
   private static final float CONFIRMATION_BOUNCE_START = 0.7F;

   public void close(boolean immediate) {
      this.open = false;
      this.capturingKey = false;
      if (immediate) {
         this.visibilityAnimation.reset(0.0F);
         this.module = null;
      }
   }

   private void saveBinding() {
      DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
   }

   private String getKeyLabel() {
      int keyCode = this.module.getKeyBinding().getKeyCode();
      if (keyCode == -1) {
         return UNBOUND_TEXT;
      } else if (keyCode >= 0 && keyCode <= 7) {
         return "MOUSE " + (keyCode + 1);
      } else {
         return switch (keyCode) {
            case 32 -> SPACE_TEXT;
            case 257 -> ENTER_TEXT;
            case 258 -> TAB_TEXT;
            case 260 -> INSERT_TEXT;
            case 262 -> RIGHT_TEXT;
            case 263 -> LEFT_TEXT;
            case 264 -> DOWN_TEXT;
            case 265 -> UP_TEXT;
            case 266 -> PAGE_UP_TEXT;
            case 267 -> PAGE_DOWN_TEXT;
            case 268 -> HOME_TEXT;
            case 269 -> END_TEXT;
            case 280 -> CAPS_LOCK_TEXT;
            case 340 -> LEFT_SHIFT_TEXT;
            case 341 -> LEFT_CONTROL_TEXT;
            case 342 -> LEFT_ALT_TEXT;
            case 344 -> RIGHT_SHIFT_TEXT;
            case 345 -> RIGHT_CONTROL_TEXT;
            case 346 -> RIGHT_ALT_TEXT;
            default -> {
               String keyName = KeyDisplayNames.getLabel(keyCode);
               yield !keyName.isEmpty() ? keyName.toUpperCase(Locale.ROOT) : "KEY " + keyCode;
            }
         };
      }
   }

   public void render(float mouseX, float mouseY, float uiScale) {
      if (this.module != null) {
         this.visibilityAnimation.update(this.open ? 1.0F : 0.0F);
         this.captureAnimation.update(this.capturingKey ? 1.0F : 0.0F);
         this.keyBounceAnimation.update(1.0F);
         this.confirmationFlashAnimation.update(0.0F);
         this.confirmationRingAnimation.update(1.0F);
         if (!this.open && this.visibilityAnimation.getValue() < 0.005F) {
            this.module = null;
         } else {
            this.updatePosition(uiScale);
            float previousOpacity = GuiRenderContext.getOpacity();
            Matrix4f previousMatrix = new Matrix4f(GuiRenderContext.getMatrix());
            float scale = this.getOpenScale();
            mouseX = this.x + 87.0F + (mouseX - this.x - 87.0F) / scale;
            mouseY = this.y + 56.0F + (mouseY - this.y - 56.0F) / scale;
            GuiRenderContext.setOpacity(previousOpacity * this.visibilityAnimation.getValue());
            ScreenProjection.scaleAroundRect(this.x, this.y, 174.0F, 112.0F, scale);

            try {
               if (ThemePanels.isGlassStyle()) {
                  ThemePanels.drawGlassWindow(this.x, this.y, 174.0F, 112.0F, 16.0F);
               } else {
                  HudModule hud = DimasikClient.getInstance().getManagers().getModules().getHud();
                  if (hud.getGlowSetting().getValue()) {
                     GuiRenderContext.drawShadow(this.x, this.y, 174.0F, 112.0F, 24.0F, ThemeEditor.Я(ThemeColorRole.WINDOW_SHADOW));
                  }

                  if (hud.getBlurSetting().getValue()) {
                     GuiRenderContext.drawBlur(this.x, this.y, 174.0F, 112.0F, 30.0F, 16.0F, -1);
                  }

                  ThemePanels.drawSolidPanel(this.x, this.y, 174.0F, 112.0F, 16.0F, false);
               }

               GuiRenderContext.drawOutline(this.x, this.y, 174.0F, 112.0F, 1.0F, 16.0F, ThemeEditor.Я(ThemeColorRole.OUTLINE));
               float captureProgress = this.captureAnimation.getValue();
               float pulse = (float)(Math.sin((double)System.currentTimeMillis() / 240.0) * 0.5 + 0.5);
               String keyLabel = this.capturingKey ? this.getCaptureDots() : this.getKeyLabel();
               String modeLabel = this.module.getKeyBinding().getMode().getLabel();
               float keyTextWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), this.capturingKey ? CAPTURE_WIDTH_TEXT : keyLabel, 12);
               float modeTextWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), modeLabel, 12);
               float targetKeyWidth = Math.max(28.0F, keyTextWidth + 12.0F) + captureProgress * 10.0F;
               if (this.keyWidthAnimation.getValue() <= 0.0F) {
                  this.keyWidthAnimation.reset(targetKeyWidth);
               }

               this.keyWidthAnimation.update(targetKeyWidth);
               float keyWidth = this.keyWidthAnimation.getValue();
               float modeWidth = Math.max(40.0F, modeTextWidth + 14.0F);
               float keyX = this.x + 174.0F - 12.0F - keyWidth;
               float modeX = this.x + 174.0F - modeWidth - 12.0F;
               float keyY = this.y + 10.0F;
               float modeY = this.y + 40.0F;
               float deleteY = this.y + 74.0F;
               int secondaryText = ThemeEditor.Я(ThemeColorRole.SUR_TEXT);
               int textColor = ThemeEditor.Я(ThemeColorRole.TEXT);
               GuiRenderContext.drawText(
                  SdfFonts.icons(),
                  KEY_ICON,
                  this.x + 12.0F,
                  GuiRenderContext.getTextCenteredY(SdfFonts.icons(), KEY_CENTERING_ICON, keyY + 10.0F, 13.0F),
                  13,
                  secondaryText
               );
               GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(KEY_LABEL), this.x + 30.0F, keyY + 3.0F, 12, textColor);
               GuiRenderContext.drawText(
                  SdfFonts.icons(),
                  MODE_ICON,
                  this.x + 12.0F,
                  GuiRenderContext.getTextCenteredY(SdfFonts.icons(), MODE_CENTERING_ICON, modeY + 10.0F, 13.0F),
                  13,
                  secondaryText
               );
               GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(MODE_LABEL), this.x + 30.0F, modeY + 3.0F, 12, textColor);
               float expansion = (this.keyBounceAnimation.getValue() - 1.0F) * 6.0F + captureProgress * (0.5F + pulse);
               float buttonX = keyX - expansion * 2.0F;
               float buttonY = keyY - expansion * 0.6F;
               float buttonWidth = keyWidth + expansion * 2.0F;
               float buttonHeight = 20.0F + expansion * 1.2F;
               float buttonRadius = 5.0F + expansion * 0.4F;
               int accentColor = ThemeEditor.Я(ThemeColorRole.MAIN);
               int keyTextColor = ThemeEditor.Я(ThemeColorRole.TEXT);
               float glowOpacity = Math.max(captureProgress * (0.35F + 0.4F * pulse), this.confirmationFlashAnimation.getValue() * 0.7F);
               if (glowOpacity > 0.01F) {
                  GuiRenderContext.drawShadow(buttonX, buttonY, buttonWidth, buttonHeight, 10.0F, ColorUtils.withOpacity(accentColor, glowOpacity));
               }

               int buttonColor = ColorUtils.lerpRgbaVector(ColorUtils.withOpacity(accentColor, 0.1F), accentColor, captureProgress);
               GuiRenderContext.drawRoundedRect(buttonX, buttonY, buttonWidth, buttonHeight, buttonRadius, buttonColor);
               if (captureProgress > 0.01F) {
                  GuiRenderContext.drawOutline(
                     buttonX,
                     buttonY,
                     buttonWidth,
                     buttonHeight,
                     1.0F,
                     buttonRadius,
                     ColorUtils.withOpacity(keyTextColor, (0.25F + 0.45F * pulse) * captureProgress)
                  );
               }

               float ringProgress = this.confirmationRingAnimation.getValue();
               if (ringProgress < 1.0F) {
                  float ringExpansion = 2.0F + ringProgress * 5.0F;
                  GuiRenderContext.drawOutline(
                     buttonX - ringExpansion,
                     buttonY - ringExpansion,
                     buttonWidth + ringExpansion * 2.0F,
                     buttonHeight + ringExpansion * 2.0F,
                     1.5F,
                     buttonRadius + ringExpansion,
                     ColorUtils.withOpacity(accentColor, (1.0F - ringProgress) * 0.7F)
                  );
               }

               float flashProgress = this.confirmationFlashAnimation.getValue();
               if (flashProgress > 0.01F) {
                  GuiRenderContext.drawRoundedRect(
                     buttonX,
                     buttonY,
                     buttonWidth,
                     buttonHeight,
                     buttonRadius,
                     ColorUtils.withOpacity(ColorUtils.packArgb(255, 255, 255, 255.0), flashProgress * 0.6F)
                  );
               }

               float textVisibility = Math.clamp((keyWidth - keyTextWidth) / 10.0F, 0.0F, 1.0F);
               float keyTextX = Math.min(keyX + keyWidth / 2.0F - keyTextWidth / 2.0F, this.x + 174.0F - 16.0F - keyTextWidth);
               int labelColor = ColorUtils.withOpacity(
                  keyTextColor,
                  this.capturingKey
                     ? (180.0F + 75.0F * pulse) / 255.0F * textVisibility
                     : ThemeEditor.method_37(ThemeColorRole.TEXT) / 255.0F * 0.8F * textVisibility
               );
               GuiRenderContext.drawText(SdfFonts.medium(), keyLabel, keyTextX, keyY + 3.0F, 12, labelColor);
               GuiRenderContext.drawRoundedRect(modeX, modeY, modeWidth, 20.0F, 5.0F, ColorUtils.withOpacity(accentColor, 0.14F));
               GuiRenderContext.drawText(SdfFonts.medium(), modeLabel, modeX + (modeWidth - modeTextWidth) * 0.5F, modeY + 3.0F, 12, keyTextColor);
               GuiRenderContext.drawRoundedRect(this.x + 10.0F, this.y + 66.0F, 154.0F, 1.0F, 0.0F, ThemeEditor.Я(ThemeColorRole.OUTLINE));
               this.deleteHoverAnimation
                  .update(ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(this.x + 6.0F), (double)deleteY, 162.0, 26.0) ? 1.0F : 0.0F);
               if (this.deleteHoverAnimation.getValue() > 0.01F) {
                  GuiRenderContext.drawRoundedRect(
                     this.x + 6.0F, deleteY, 162.0F, 26.0F, 7.0F, ColorUtils.withOpacity(accentColor, 0.1F * this.deleteHoverAnimation.getValue())
                  );
               }

               int deleteColor = ColorUtils.packArgb(255, 92, 92, 255.0);
               GuiRenderContext.drawText(
                  SdfFonts.icons(),
                  DELETE_ICON,
                  this.x + 12.0F,
                  GuiRenderContext.getTextCenteredY(SdfFonts.icons(), DELETE_CENTERING_ICON, deleteY + 13.0F, 13.0F),
                  13,
                  deleteColor
               );
               GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(DELETE_LABEL), this.x + 30.0F, deleteY + 6.0F, 12, deleteColor);
            } finally {
               GuiRenderContext.setMatrix(previousMatrix);
               GuiRenderContext.setOpacity(previousOpacity);
            }
         }
      }
   }

   public boolean isOpen() {
      return this.open && this.module != null;
   }

   public boolean mouseClicked(float mouseX, float mouseY, int button) {
      if (!this.isOpen()) {
         return false;
      } else if (this.capturingKey) {
         if (button != 0) {
            this.setBinding(button);
         }

         return true;
      } else {
         float scale = this.getOpenScale();
         mouseX = this.x + 87.0F + (mouseX - this.x - 87.0F) / scale;
         mouseY = this.y + 56.0F + (mouseY - this.y - 56.0F) / scale;
         if (!ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)this.y, 174.0, 112.0)) {
            this.close(false);
            return false;
         } else if (button != 0) {
            return true;
         } else {
            float keyWidth = Math.max(
               this.keyWidthAnimation.getValue(), Math.max(28.0F, GuiRenderContext.getTextWidth(SdfFonts.medium(), this.getKeyLabel(), 12) + 12.0F)
            );
            String modeLabel = this.module.getKeyBinding().getMode().getLabel();
            float modeWidth = Math.max(40.0F, GuiRenderContext.getTextWidth(SdfFonts.medium(), modeLabel, 12) + 14.0F);
            if (ScreenProjection.containsPoint(
               (double)mouseX, (double)mouseY, (double)(this.x + 174.0F - 12.0F - keyWidth), (double)(this.y + 10.0F), (double)keyWidth, 20.0
            )) {
               this.capturingKey = true;
               this.keyBounceAnimation.reset(0.72F);
               ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BIND_START);
            } else if (ScreenProjection.containsPoint(
               (double)mouseX, (double)mouseY, (double)(this.x + 174.0F - 12.0F - modeWidth), (double)(this.y + 40.0F), (double)modeWidth, 20.0
            )) {
               this.module.getKeyBinding().setMode(this.module.getKeyBinding().getMode() == KeyBindMode.TOGGLE ? KeyBindMode.HOLD : KeyBindMode.TOGGLE);
               ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.MODE);
               this.saveBinding();
            } else if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(this.x + 6.0F), (double)(this.y + 74.0F), 162.0, 26.0)) {
               this.setBinding(-1);
            }

            return true;
         }
      }
   }

   private float getOpenScale() {
      return Math.max(1.0F, 1.25F * (1.0F - this.visibilityAnimation.getValue() / 4.0F));
   }

   private void updatePosition(float uiScale) {
      float screenWidth = (float)MinecraftAccess.MC.getWindow().getScreenWidth() / Math.max(0.1F, uiScale);
      float screenHeight = (float)MinecraftAccess.MC.getWindow().getScreenHeight() / Math.max(0.1F, uiScale);
      float scalePadding = 174.0F * (this.getOpenScale() - 1.0F) * 0.5F;
      this.x = this.anchorX < screenWidth * 0.5F ? this.anchorX - 174.0F - 10.0F - scalePadding : this.anchorX + 10.0F + scalePadding;
      this.x = Math.clamp(this.x, 8.0F + scalePadding, Math.max(8.0F + scalePadding, screenWidth - 174.0F - 8.0F - scalePadding));
      this.y = Math.clamp(this.anchorY - 4.0F, 8.0F, Math.max(8.0F, screenHeight - 112.0F - 20.0F)) + (1.0F - this.visibilityAnimation.getValue()) * 12.0F;
   }

   public void open(Module module, float anchorX, float anchorY, float uiScale) {
      this.module = module;
      this.anchorX = anchorX;
      this.anchorY = anchorY;
      this.open = true;
      this.capturingKey = false;
      this.visibilityAnimation.reset(0.0F);
      this.captureAnimation.reset(0.0F);
      this.confirmationFlashAnimation.reset(0.0F);
      this.deleteHoverAnimation.reset(0.0F);
      this.keyWidthAnimation.reset(0.0F);
      this.keyBounceAnimation.reset(1.0F);
      this.confirmationRingAnimation.reset(1.0F);
      this.updatePosition(uiScale);
      ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.PICKER_OPEN);
   }

   private void setBinding(int keyCode) {
      this.module.getKeyBinding().setKeyCode(keyCode);
      this.capturingKey = false;
      this.confirmationFlashAnimation.reset(1.0F);
      this.confirmationRingAnimation.reset(0.0F);
      this.keyBounceAnimation.reset(0.7F);
      ClientSoundsModule.playUiSound(keyCode < 0 ? ClientSoundsModule.UiSound.BIND_RESET : ClientSoundsModule.UiSound.BIND_SET);
      this.saveBinding();
   }

   public boolean keyPressed(int keyCode) {
      if (!this.isOpen()) {
         return false;
      } else {
         if (keyCode == 256) {
            if (this.capturingKey) {
               this.capturingKey = false;
            } else {
               this.close(false);
            }
         } else if (this.capturingKey) {
            if (keyCode == 261 || keyCode == 259) {
               this.setBinding(-1);
            } else if (keyCode != -1) {
               this.setBinding(keyCode);
            }
         }

         return true;
      }
   }

   public boolean consumeScroll(float mouseX, float mouseY) {
      if (!this.isOpen()) {
         return false;
      } else if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)this.y, 174.0, 112.0)) {
         return true;
      } else {
         this.close(false);
         return false;
      }
   }

   private String getCaptureDots() {
      int count = (int)(System.currentTimeMillis() / 280L % 3L) + 1;
      return CAPTURE_DOT.repeat(count);
   }

   public boolean isOpenFor(Module module) {
      return this.isOpen() && this.module == module;
   }
}
