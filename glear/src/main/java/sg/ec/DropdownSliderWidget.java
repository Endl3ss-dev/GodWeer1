package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.math.BigDecimal;
import java.math.RoundingMode;

public class DropdownSliderWidget extends DropdownComponent {
   private final SliderSetting setting;
   private float displayedValue;
   private long lastRenderNanos;
   private boolean dragging;
   private boolean editing;
   private boolean selectAll;
   private String inputText = "";
   private double scrollRemainder;
   private static final float ЩАO = 24.0F;
   private static final float ЩАТ = 20.0F;
   private static final float ЩАЧ = 0.016666668F;
   private static final float ЩАв = 0.05F;
   private static final float ЩАж = 1.0E9F;
   private static final float ЩАщ = -26.0F;
   private static final double ЩА7 = 122.4;
   private static final double ЩАl = 132.6;
   private static final double ЩАо = 61.2;
   private static final double ЩАЪ = 122.4;
   private static final double ЩАй = 61.2;
   private static final double ЩАЯ = 193.8;
   private static final double ЩАЦ = 30.6;
   private static final double ЩА4 = 5.1;
   private static final double ЩАя = 5.1;
   private static final float ЩА5 = 10.0F;
   private static final float ЩАэ = 18.0F;
   private static final float ЩА2 = 4.0F;
   private static final float ЩА6 = 10.0F;
   private static final float ЩА8 = 18.0F;
   private static final float ЩАю = 8.0F;
   private static final float ЩАм = 2.5F;
   private static final float ЩАь = 4.0F;
   private static final float ЩАи = 10.0F;
   private static final float ЩАе = 8.0F;
   private static final float ЩАМ = 18.0F;
   private static final float ЩАч = 8.0F;
   private static final float ЩАп = 4.0F;
   private static final float ЩАЫ = 12.0F;
   private static final float ЩА诶 = 14.0F;
   private static final float ЩАБ = 8.0F;
   private static final float ЩА西 = 16.0F;
   private static final float ЩАК = 3.0F;
   private static final double ЩА弟 = 35.0;
   private static final double ЩАО = 15.0;
   private static final float ЩАВ = 10.0F;
   private static final float ЩАЬ = 30.0F;
   private static final float ЩАУ = 10.0F;
   private static final long ЩАб = 1000L;
   private static final long ЩАС = 500L;
   private static final float ЩАд = 9.0F;
   private static final float ЩАИ = 11.0F;
   private static final float ЩА9 = 12.0F;
   private static final float ЩАк = 14.0F;
   private static final float ЩА3 = 8.0F;
   private static final double ЩА衣 = 14.0;
   private static final float ЩАХ = 5.0F;
   private static final float ЩА1 = 14.0F;
   private static final float ЩАн = 10.0F;
   private static final double ЩА_ = 10.0;
   private static final float ЩА0 = 20.0F;
   private static final float ЩАу = 10.0F;
   private static final float ЩАI = 20.0F;
   private static final float ЩАы = 100.0F;
   private static final String ЩАш = new String("-?\\d*(\\.\\d*)?");
   private static final String ЩАц = new String("-");
   private static final String ЩгЕ = new String(".");
   private static final String ЩгЗ = new String("-.");
   private static final String ЩгН = new String("-?\\d*(\\.\\d*)?");

   @Override
   public boolean charTyped(char character, int modifiers) {
      if (!this.editing) {
         return false;
      } else {
         char characterValue = character == ',' ? 46 : character;
         if ((characterValue < '0' || characterValue > '9') && characterValue != '.' && characterValue != '-') {
            return true;
         } else {
            String candidate = (this.selectAll ? "" : this.inputText) + characterValue;
            int decimalPlaces = this.setting.getStep() > 0.0F
               ? Math.max(0, new BigDecimal(Float.toString(this.setting.getStep())).stripTrailingZeros().scale())
               : 3;
            if (candidate.length() <= 24 && candidate.matches(ЩАш)) {
               int decimalIndex = candidate.indexOf(46);
               if (decimalIndex < 0 || decimalPlaces > 0 && candidate.length() - decimalIndex - 1 <= decimalPlaces) {
                  this.inputText = candidate;
                  this.selectAll = false;
               }
            }

            return true;
         }
      }
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (this.isVisible() && this.contains(mouseX, mouseY)) {
         String valueText = new BigDecimal(Float.toString(this.setting.getValue())).stripTrailingZeros().toPlainString();
         float textWidth = SdfFonts.suisseIntl().getRenderer().getWidth(valueText, 12.0F, 0.0F);
         if (button == 0
            && this.isVisible()
            && ScreenProjection.containsPoint(
               (double)mouseX,
               (double)mouseY,
               (double)(this.getX() + this.getWidth() - textWidth - 14.0F),
               (double)this.getY(),
               (double)(textWidth + 8.0F),
               14.0
            )) {
            this.editing = true;
            this.selectAll = true;
            this.inputText = valueText;
            this.dragging = false;
         } else if (button == 0
            && this.isVisible()
            && ScreenProjection.containsPoint(
               (double)mouseX, (double)mouseY, (double)(this.getX() + 5.0F), (double)(this.getY() + 14.0F), (double)(this.getWidth() - 10.0F), 10.0
            )) {
            if (this.editing) {
               this.keyPressed(257, 0, 0);
            }

            this.dragging = true;
            this.updateFromMouse(mouseX);
         }
      }
   }

   @Override
   public boolean keyPressed(int key, int scancode, int modifiers) {
      if (!this.editing) {
         return false;
      } else {
         if (key == 256) {
            this.editing = false;
         } else if (key != 257 && key != 335 && key != 258) {
            if (key != 259 && key != 261) {
               if ((modifiers & 2) != 0 && key == 65) {
                  this.selectAll = true;
               } else if ((modifiers & 2) != 0 && key == 86) {
                  String clipboard = MinecraftAccess.MC.keyboardHandler.getClipboard().trim().replace(',', '.');
                  if (clipboard.matches(ЩгН)) {
                     for (int index = 0; index < clipboard.length(); index++) {
                        this.charTyped(clipboard.charAt(index), modifiers);
                     }
                  }
               }
            } else {
               this.inputText = !this.selectAll && key != 261 && !this.inputText.isEmpty() ? this.inputText.substring(0, this.inputText.length() - 1) : "";
               this.selectAll = false;
            }
         } else {
            if (!this.inputText.isEmpty() && !this.inputText.equals(ЩАц) && !this.inputText.equals(ЩгЕ) && !this.inputText.equals(ЩгЗ)) {
               BigDecimal decimalValue = new BigDecimal(this.inputText);
               if (this.setting.getStep() > 0.0F) {
                  BigDecimal stepDecimal = new BigDecimal(Float.toString(this.setting.getStep()));
                  decimalValue = decimalValue.divide(stepDecimal, 0, RoundingMode.HALF_UP).multiply(stepDecimal);
               }

               this.setting.setClampedValue(decimalValue.floatValue());
               if (this.setting instanceof DiscreteSliderSetting discreteSetting) {
                  discreteSetting.snapToStop();
               }
            }

            this.editing = false;
         }

         return true;
      }
   }

   public DropdownSliderWidget(SliderSetting setting) {
      this.setting = setting;
      this.setHeight(24.0F);
      this.displayedValue = setting.getValue();
   }

   @Override
   public void mouseReleased(float mouseX, float mouseY, int button) {
      if (button == 0) {
         if (this.dragging && this.setting instanceof DiscreteSliderSetting discreteSetting) {
            discreteSetting.snapToStop();
         }

         this.dragging = false;
      }
   }

   @Override
   public void clearFocus() {
      this.scrollRemainder = 0.0;
      this.keyPressed(257, 0, 0);
      this.mouseReleased(0.0F, 0.0F, 0);
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
      if (!this.isVisible() || !this.contains((float)mouseX, (float)mouseY) || amount == 0.0) {
         return false;
      } else if ((KeyboardModifiers.getMask() & 2) == 0) {
         this.scrollRemainder = 0.0;
         return false;
      } else {
         if (this.editing) {
            this.keyPressed(257, 0, 0);
         }

         float step = this.setting.getStep() > 0.0F ? this.setting.getStep() : (this.setting.getMaximum() - this.setting.getMinimum()) / 100.0F;
         if (step <= 0.0F) {
            return true;
         } else {
            if (Math.signum(this.scrollRemainder) != Math.signum(amount)) {
               this.scrollRemainder = 0.0;
            }

            this.scrollRemainder += amount;
            int wholeSteps = (int)this.scrollRemainder;
            if (wholeSteps == 0) {
               return true;
            } else {
               this.scrollRemainder -= (double)wholeSteps;
               BigDecimal stepDecimal = new BigDecimal(Float.toString(step));
               float nextValue = new BigDecimal(Float.toString(this.setting.getValue()))
                  .add(stepDecimal.multiply(BigDecimal.valueOf((long)wholeSteps)))
                  .divide(stepDecimal, 0, RoundingMode.HALF_UP)
                  .multiply(stepDecimal)
                  .floatValue();
               this.setting.setClampedValue(nextValue);
               return true;
            }
         }
      }
   }

   @Override
   public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
      if (this.dragging && button == 0) {
         this.updateFromMouse((float)mouseX);
         return true;
      } else {
         return false;
      }
   }

   private void updateFromMouse(float mouseX) {
      if (!(this.getWidth() <= 20.0F)) {
         float fraction = Math.clamp((mouseX - this.getX() - 10.0F) / (this.getWidth() - 20.0F), 0.0F, 1.0F);
         float value = this.setting.getMinimum() + (this.setting.getMaximum() - this.setting.getMinimum()) * fraction;
         if (this.setting.getStep() > 0.0F) {
            BigDecimal stepDecimal = new BigDecimal(Float.toString(this.setting.getStep()));
            value = new BigDecimal(Float.toString(value)).divide(stepDecimal, 0, RoundingMode.HALF_UP).multiply(stepDecimal).floatValue();
         }

         this.setting.setClampedValue(value);
      }
   }

   @Override
   public boolean isVisible() {
      return this.setting.getVisibility().getAsBoolean();
   }

   @Override
   public void render(float mouseX, float mouseY, float opacity) {
      float x = this.getX();
      float y = this.getY();
      float width = this.getWidth();
      float trackWidth = Math.max(0.0F, width - 20.0F);
      float minimum = this.setting.getMinimum();
      float maximum = this.setting.getMaximum();
      long nowNanos = System.nanoTime();
      float elapsedSeconds = this.lastRenderNanos == 0L ? 0.016666668F : Math.min(0.05F, (float)(nowNanos - this.lastRenderNanos) / 1.0E9F);
      this.lastRenderNanos = nowNanos;
      this.displayedValue = this.displayedValue + (this.setting.getValue() - this.displayedValue) * (1.0F - (float)Math.exp((double)(-26.0F * elapsedSeconds)));
      float fraction = maximum > minimum ? Math.clamp((this.displayedValue - minimum) / (maximum - minimum), 0.0F, 1.0F) : 0.0F;
      float visibility = this.getVisibilityAnimation().getValue();
      float activeOpacity = opacity * visibility;
      int labelColor = ThemeAlphaColors.text(122.4 + 132.6 * (double)activeOpacity);
      int valueColor = ThemeAlphaColors.text(61.2 + 122.4 * (double)activeOpacity);
      int handleColor = ThemeAlphaColors.text(61.2 + 193.8 * (double)activeOpacity);
      int fillColor = ColorUtils.lerpRgbaVector(ThemeAlphaColors.text(30.6), ThemeEditor.Я(ThemeColorRole.MAIN), activeOpacity);
      int trackColor = ThemeAlphaColors.outline(5.1 + 5.1 * (double)activeOpacity);
      GuiRenderContext.drawRoundedRect(x + 10.0F, y + 18.0F, trackWidth, 4.0F, 2.0F, trackColor);
      GuiRenderContext.drawRoundedRect(x + 10.0F, y + 18.0F, Math.min(trackWidth, Math.max(8.0F, trackWidth * fraction + 2.5F)), 4.0F, 2.0F, fillColor);
      GuiRenderContext.drawRoundedRect(x + 10.0F + Math.max(0.0F, trackWidth - 8.0F) * fraction, y + 18.0F, Math.min(8.0F, trackWidth), 4.0F, 2.0F, handleColor);
      String valueText = this.editing ? this.inputText : new BigDecimal(Float.toString(this.setting.getValue())).stripTrailingZeros().toPlainString();
      float textWidth = SdfFonts.suisseIntl().getRenderer().getWidth(valueText, 12.0F, 0.0F);
      if (this.editing) {
         GuiRenderContext.drawRoundedRect(
            x + width - textWidth - 14.0F, y - 2.0F, textWidth + 8.0F, 16.0F, 3.0F, ThemeAlphaColors.text(this.selectAll ? 35.0 : 15.0)
         );
      }

      GuiRenderContext.drawMarqueeText(
         SdfFonts.suisseIntl(), this.setting.getName(), x + 10.0F, y, 12, labelColor, this.contains(mouseX, mouseY), Math.max(0.0F, width - textWidth - 30.0F)
      );
      GuiRenderContext.drawText(SdfFonts.suisseIntl(), valueText, x + width - textWidth - 10.0F, y, 12, valueColor);
      if (this.editing && System.currentTimeMillis() % 1000L < 500L) {
         GuiRenderContext.drawRoundedRect(x + width - 9.0F, y + 1.0F, 1.0F, 11.0F, 0.0F, valueColor);
      }
   }
}
