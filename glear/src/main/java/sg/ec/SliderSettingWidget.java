package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class SliderSettingWidget extends SettingsWidget<SliderSetting> {
   private static final float TRACK_PADDING = 5.0F;
   private static final float INITIAL_PROGRESS = 0.0F;
   private final TextEditController numberInput = new TextEditController(TextEditController.InputType.NUMBER);
   private final TimedAnimation valueAnimation = new TimedAnimation(0.0F, 14.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation hoverAnimation = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation dragAnimation = new TimedAnimation(0.0F, 16.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation caretAnimation = new TimedAnimation(0.0F, 6.0F, DoubleEasings.CUBIC_OUT);
   private boolean dragging;
   private double scrollRemainder;
   private static final float INITIAL_HEIGHT = 36.0F;
   private static final float VALUE_ANIMATION_SPEED = 14.0F;
   private static final float HOVER_ANIMATION_SPEED = 12.0F;
   private static final float DRAG_ANIMATION_SPEED = 16.0F;
   private static final float CARET_ANIMATION_SPEED = 6.0F;
   private static final float HOVER_TRACK_TOP = 17.0F;
   private static final double HOVER_TRACK_HEIGHT = 18.0;
   private static final long CARET_BLINK_PERIOD_MS = 800L;
   private static final long CARET_BLINK_ON_MS = 400L;
   private static final double TRACK_BACKGROUND_ALPHA = 110.0;
   private static final float CARET_HEIGHT = 12.0F;
   private static final float TRACK_START_PADDING = 5.0F;
   private static final float TRACK_HORIZONTAL_PADDING = 10.0F;
   private static final float BACKGROUND_TRACK_Y = 26.0F;
   private static final float BACKGROUND_TRACK_HALF_HEIGHT = 2.5F;
   private static final float BACKGROUND_TRACK_HEIGHT = 5.0F;
   private static final float BACKGROUND_TRACK_RADIUS = 2.5F;
   private static final float FILL_TRACK_Y = 26.0F;
   private static final float FILL_TRACK_HALF_HEIGHT = 2.5F;
   private static final float FILL_TRACK_HEIGHT = 5.0F;
   private static final float FILL_TRACK_RADIUS = 2.5F;
   private static final float KNOB_BASE_WIDTH = 16.0F;
   private static final float KNOB_BASE_HEIGHT = 10.0F;
   private static final float KNOB_DRAG_HEIGHT_BONUS = 0.5F;
   private static final float KNOB_Y = 26.0F;
   private static final float HEIGHT = 36.0F;
   private static final float CLICK_TRACK_TOP = 17.0F;
   private static final double CLICK_TRACK_HEIGHT = 18.0;
   private static final float TEXT_INPUT_HEIGHT = 12.0F;
   private static final float SCROLL_TRACK_TOP = 17.0F;
   private static final double SCROLL_TRACK_HEIGHT = 18.0;
   private static final float VALUE_TRACK_PADDING = 5.0F;
   private static final float VALUE_TRACK_HORIZONTAL_PADDING = 10.0F;
   private static final float DEFAULT_SCROLL_STEP_DIVISOR = 100.0F;

   private boolean isControlHeld() {
      long windowHandle = Minecraft.getInstance().getWindow().handle();
      return GLFW.glfwGetKey(windowHandle, 341) == 1 || GLFW.glfwGetKey(windowHandle, 345) == 1;
   }

   @Override
   public void keyReleased(int keyCode) {
      this.numberInput.keyReleased(keyCode);
   }

   private void applyValue(float value, boolean fromText) {
      float previousValue = ((SliderSetting)super.setting).getValue();
      if (fromText) {
         ((SliderSetting)super.setting).setClampedValue(value);
         if (super.setting instanceof DiscreteSliderSetting discrete) {
            discrete.snapToStop();
         }
      } else {
         ((SliderSetting)super.setting).setValue(value);
      }

      if (!fromText && Float.compare(previousValue, ((SliderSetting)super.setting).getValue()) != 0) {
         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SLIDER, this.getNormalizedValue());
      }
   }

   private float valueAtMouse(float left, float mouseX) {
      float value = (mouseX - left - 5.0F)
            / Math.max(1.0F, this.width - 10.0F)
            * (((SliderSetting)super.setting).getMaximum() - ((SliderSetting)super.setting).getMinimum())
         + ((SliderSetting)super.setting).getMinimum();
      value = (float)MathUtils.roundToStep((double)value, (double)((SliderSetting)super.setting).getStep());
      return Math.clamp(value, ((SliderSetting)super.setting).getMinimum(), ((SliderSetting)super.setting).getMaximum());
   }

   @Override
   public void charTyped(String text, int codePoint, int modifiers) {
      this.numberInput.typeText(text);
   }

   @Override
   public void tickAnimations() {
   }

   private float getScrollStep() {
      if (((SliderSetting)super.setting).getStep() > 0.0F) {
         return ((SliderSetting)super.setting).getStep();
      } else {
         float range = ((SliderSetting)super.setting).getMaximum() - ((SliderSetting)super.setting).getMinimum();
         return range > 0.0F ? range / 100.0F : 1.0F;
      }
   }

   @Override
   public void render(float mouseX, float mouseY, float delta) {
      if (this.dragging) {
         this.applyValue(this.valueAtMouse(this.x, mouseX), false);
      }

      boolean hovered = ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)(this.y + 17.0F), (double)this.width, 18.0);
      this.valueAnimation.update(this.getNormalizedValue());
      this.hoverAnimation.update(!hovered && !this.numberInput.isFocused() ? 0.0F : 1.0F);
      this.dragAnimation.update(this.dragging ? 1.0F : 0.0F);
      this.caretAnimation.update(this.numberInput.isFocused() && System.currentTimeMillis() % 800L <= 400L ? 1.0F : 0.0F);
      float progress = Math.clamp(this.valueAnimation.getValue(), 0.0F, 1.0F);
      float hover = this.hoverAnimation.getValue();
      float drag = this.dragAnimation.getValue();
      String valueText = this.numberInput.isFocused() ? this.numberInput.getText() : ((SliderSetting)super.setting).getValue() + "";
      int labelColor = ColorUtils.lerpRgbaVector(
         WindowThemePalette.getColor(ThemeColorRole.TEXT), WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT), hover
      );
      int valueColor = WindowThemePalette.getColor(this.numberInput.isFocused() ? ThemeColorRole.TEXT : ThemeColorRole.MAIN);
      int fillColor = WindowThemePalette.getColor(ThemeColorRole.MAIN);
      int backgroundColor = ColorUtils.packArgb(0, 0, 0, 110.0);
      GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(((SliderSetting)super.setting).getName()), this.x, this.y + 1.0F, 13, labelColor);
      GuiRenderContext.drawText(
         SdfFonts.medium(), valueText, this.x + this.width - GuiRenderContext.getTextWidth(SdfFonts.medium(), valueText, 12), this.y, 12, valueColor
      );
      GuiRenderContext.drawRoundedRect(
         this.x
            + this.width
            - GuiRenderContext.getTextWidth(SdfFonts.medium(), valueText, 12)
            + GuiRenderContext.getTextWidth(SdfFonts.medium(), valueText, 12),
         this.y,
         1.0F,
         12.0F,
         0.0F,
         ColorUtils.withOpacity(valueColor, this.caretAnimation.getValue())
      );
      float trackX = this.x + 5.0F;
      float trackWidth = Math.max(1.0F, this.width - 10.0F);
      GuiRenderContext.drawRoundedRect(trackX, this.y + 26.0F - 2.5F, trackWidth, 5.0F, 2.5F, backgroundColor);
      GuiRenderContext.drawRoundedRect(trackX, this.y + 26.0F - 2.5F, trackWidth * progress, 5.0F, 2.5F, fillColor);
      float knobWidth = 16.0F + drag;
      float knobHeight = 10.0F + 0.5F * drag;
      float knobX = trackX + trackWidth * progress - knobWidth / 2.0F;
      GuiRenderContext.drawRoundedRect(knobX, this.y + 26.0F - knobHeight / 2.0F, knobWidth, knobHeight, knobHeight / 2.0F, ColorUtils.opaqueRgb(245, 245, 245));
      this.height = 36.0F;
   }

   private float getNormalizedValue() {
      float range = ((SliderSetting)super.setting).getMaximum() - ((SliderSetting)super.setting).getMinimum();
      return range == 0.0F ? 0.0F : (((SliderSetting)super.setting).getValue() - ((SliderSetting)super.setting).getMinimum()) / range;
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (button == 0 && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)(this.y + 17.0F), (double)this.width, 18.0)) {
         this.dragging = true;
         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SLIDER_GRAB);
      }

      String valueText = this.numberInput.isFocused() ? this.numberInput.getText() : ((SliderSetting)super.setting).getValue() + "";
      this.numberInput.setCommitCallback(() -> this.applyValue(this.numberInput.parseFloatOr(((SliderSetting)super.setting).getValue()), true));
      this.numberInput
         .mouseClicked(
            mouseX,
            mouseY,
            this.x + this.width - GuiRenderContext.getTextWidth(SdfFonts.medium(), valueText, 12),
            this.y,
            GuiRenderContext.getTextWidth(SdfFonts.medium(), valueText, 12),
            12.0F,
            ((SliderSetting)super.setting).getValue() + "",
            button
         );
   }

   @Override
   public void mouseReleased(float mouseX, float mouseY, int button) {
      if (this.dragging) {
         if (super.setting instanceof DiscreteSliderSetting discrete) {
            discrete.snapToStop();
         }

         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SLIDER_RELEASE);
      }

      this.dragging = false;
   }

   @Override
   public void keyPressed(int keyCode) {
      this.numberInput.keyPressed(keyCode);
   }

   public SliderSettingWidget(SliderSetting value) {
      super(value, 36.0F);
   }

   @Override
   public boolean mouseScrolled(float mouseX, float mouseY, double amount) {
      if (this.isControlHeld()
         && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)(this.y + 17.0F), (double)this.width, 18.0)) {
         this.scrollRemainder += amount;
         int steps = (int)this.scrollRemainder;
         if (steps == 0) {
            return true;
         } else {
            this.scrollRemainder -= (double)steps;
            this.applyValue(((SliderSetting)super.setting).getValue() + this.getScrollStep() * (float)steps, false);
            return true;
         }
      } else {
         this.scrollRemainder = 0.0;
         return false;
      }
   }
}
