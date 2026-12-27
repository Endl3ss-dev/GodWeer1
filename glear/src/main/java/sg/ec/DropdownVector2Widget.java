package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.math.BigDecimal;
import java.math.RoundingMode;
import org.joml.Vector2f;

public class DropdownVector2Widget extends DropdownComponent {
   private final Vector2Setting setting;
   private float displayedLower;
   private float displayedUpper;
   private long lastRenderNanos;
   private int dragHandle = -1;
   private int scrollHandle = -1;
   private double scrollRemainder;
   private static final float оо = 26.0F;
   private static final float оЪ = 0.016666668F;
   private static final float ой = 0.05F;
   private static final float оЯ = 1.0E9F;
   private static final float оЦ = -26.0F;
   private static final float о4 = 20.0F;
   private static final float оя = 12.0F;
   private static final float о5 = 10.0F;
   private static final double оэ = 122.4;
   private static final double о2 = 132.6;
   private static final float о6 = 10.0F;
   private static final float о8 = 10.0F;
   private static final double ою = 61.2;
   private static final double ом = 122.4;
   private static final float оь = 10.0F;
   private static final float ои = 19.0F;
   private static final float ое = 4.0F;
   private static final double оМ = 10.2;
   private static final float оч = 10.0F;
   private static final float оп = 19.0F;
   private static final float оЫ = 4.0F;
   private static final float о诶 = 0.4F;
   private static final float оБ = 0.6F;
   private static final float о西 = 10.0F;
   private static final float оК = 8.0F;
   private static final float о弟 = 18.0F;
   private static final float оО = 8.0F;
   private static final float оВ = 6.0F;
   private static final float оЬ = 3.0F;
   private static final double оУ = 122.4;
   private static final double об = 132.6;
   private static final float оС = 20.0F;
   private static final float од = 10.0F;
   private static final float оИ = 20.0F;
   private static final float о9 = 5.0F;
   private static final float ок = 16.0F;
   private static final float о3 = 10.0F;
   private static final double о衣 = 10.0;
   private static final float оХ = 10.0F;
   private static final float о1 = 20.0F;
   private static final float он = 20.0F;
   private static final float о_ = 10.0F;
   private static final float о0 = 20.0F;
   private static final float оу = 0.5F;
   private static final float оI = 100.0F;

   private void updateFromMouse(float mouseX) {
      float minimum = this.setting.getBounds().x;
      float maximum = this.setting.getBounds().y;
      if (!(this.getWidth() <= 20.0F) && !(maximum <= minimum)) {
         float value = minimum + Math.clamp((mouseX - this.getX() - 10.0F) / (this.getWidth() - 20.0F), 0.0F, 1.0F) * (maximum - minimum);
         this.setHandleValue(this.dragHandle, value);
      }
   }

   @Override
   public boolean isVisible() {
      return this.setting.getVisibility().getAsBoolean();
   }

   @Override
   public void clearFocus() {
      this.dragHandle = -1;
      this.scrollRemainder = 0.0;
      this.scrollHandle = -1;
   }

   @Override
   public void render(float mouseX, float mouseY, float opacity) {
      long nowNanos = System.nanoTime();
      float elapsedSeconds = this.lastRenderNanos == 0L ? 0.016666668F : Math.min(0.05F, (float)(nowNanos - this.lastRenderNanos) / 1.0E9F);
      this.lastRenderNanos = nowNanos;
      float smoothingFactor = 1.0F - (float)Math.exp((double)(-26.0F * elapsedSeconds));
      this.displayedLower = this.displayedLower + (this.setting.getValue().x - this.displayedLower) * smoothingFactor;
      this.displayedUpper = this.displayedUpper + (this.setting.getValue().y - this.displayedUpper) * smoothingFactor;
      float minimum = this.setting.getBounds().x;
      float range = this.setting.getBounds().y - minimum;
      float lowerFraction = range > 0.0F ? Math.clamp((this.displayedLower - minimum) / range, 0.0F, 1.0F) : 0.0F;
      float upperFraction = range > 0.0F ? Math.clamp((this.displayedUpper - minimum) / range, 0.0F, 1.0F) : 0.0F;
      float trackWidth = Math.max(0.0F, this.getWidth() - 20.0F);
      String valueText = new BigDecimal(Float.toString(this.setting.getValue().x)).stripTrailingZeros().toPlainString()
         + " - "
         + new BigDecimal(Float.toString(this.setting.getValue().y)).stripTrailingZeros().toPlainString();
      float textWidth = SdfFonts.suisseIntl().getRenderer().getWidth(valueText, 12.0F, 0.0F);
      GuiRenderContext.drawMarqueeText(
         SdfFonts.suisseIntl(),
         this.setting.getName(),
         this.getX() + 10.0F,
         this.getY(),
         12,
         ThemeAlphaColors.text(122.4 + 132.6 * (double)opacity),
         this.contains(mouseX, mouseY),
         Math.max(0.0F, trackWidth - textWidth - 10.0F)
      );
      GuiRenderContext.drawText(
         SdfFonts.suisseIntl(),
         valueText,
         this.getX() + this.getWidth() - textWidth - 10.0F,
         this.getY(),
         12,
         ThemeAlphaColors.text(61.2 + 122.4 * (double)opacity)
      );
      GuiRenderContext.drawRoundedRect(this.getX() + 10.0F, this.getY() + 19.0F, trackWidth, 4.0F, 2.0F, ThemeAlphaColors.outline(10.2));
      GuiRenderContext.drawRoundedRect(
         this.getX() + 10.0F + trackWidth * lowerFraction,
         this.getY() + 19.0F,
         Math.max(0.0F, trackWidth * (upperFraction - lowerFraction)),
         4.0F,
         2.0F,
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.4F + 0.6F * opacity)
      );

      for (float handleFraction : new float[]{lowerFraction, upperFraction}) {
         GuiRenderContext.drawRoundedRect(
            this.getX() + 10.0F + Math.max(0.0F, trackWidth - 8.0F) * handleFraction,
            this.getY() + 18.0F,
            8.0F,
            6.0F,
            3.0F,
            ThemeAlphaColors.text(122.4 + 132.6 * (double)opacity)
         );
      }
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (button == 0
         && this.isVisible()
         && ScreenProjection.containsPoint(
            (double)mouseX, (double)mouseY, (double)(this.getX() + 5.0F), (double)(this.getY() + 16.0F), (double)(this.getWidth() - 10.0F), 10.0
         )) {
         float range = this.setting.getBounds().y - this.setting.getBounds().x;
         if (!(range <= 0.0F)) {
            float value = this.setting.getBounds().x + (mouseX - this.getX() - 10.0F) / (this.getWidth() - 20.0F) * range;
            this.dragHandle = value >= (this.setting.getValue().x + this.setting.getValue().y) / 2.0F ? 1 : 0;
            this.updateFromMouse(mouseX);
         }
      }
   }

   @Override
   public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
      if (this.dragHandle >= 0 && button == 0) {
         this.updateFromMouse((float)mouseX);
         return true;
      } else {
         return false;
      }
   }

   private void setHandleValue(int handle, float value) {
      float minimum = this.setting.getBounds().x;
      float maximum = this.setting.getBounds().y;
      if (this.setting.getStep() > 0.0F) {
         BigDecimal stepDecimal = new BigDecimal(Float.toString(this.setting.getStep()));
         value = new BigDecimal(Float.toString(value)).divide(stepDecimal, 0, RoundingMode.HALF_UP).multiply(stepDecimal).floatValue();
      }

      Vector2f currentValue = this.setting.getValue();
      float minimumGap = Math.clamp(this.setting.getMinimumGap(), 0.0F, maximum - minimum);
      float lower = Math.clamp(currentValue.x, minimum, maximum - minimumGap);
      float upper = Math.clamp(currentValue.y, lower + minimumGap, maximum);
      if (handle == 0) {
         lower = Math.clamp(value, minimum, upper - minimumGap);
      } else {
         upper = Math.clamp(value, lower + minimumGap, maximum);
      }

      this.setting.setValue(new Vector2f(lower, upper));
   }

   @Override
   public void mouseReleased(float mouseX, float mouseY, int button) {
      if (button == 0) {
         this.dragHandle = -1;
      }
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
      if (!this.isVisible() || !this.contains((float)mouseX, (float)mouseY) || amount == 0.0 || this.getWidth() <= 20.0F) {
         return false;
      } else if ((KeyboardModifiers.getMask() & 2) == 0) {
         this.scrollRemainder = 0.0;
         this.scrollHandle = -1;
         return false;
      } else {
         float minimum = this.setting.getBounds().x;
         float maximum = this.setting.getBounds().y;
         if (maximum <= minimum) {
            return true;
         } else {
            float mouseValue = minimum + Math.clamp(((float)mouseX - this.getX() - 10.0F) / (this.getWidth() - 20.0F), 0.0F, 1.0F) * (maximum - minimum);
            int handle = mouseValue >= (this.setting.getValue().x + this.setting.getValue().y) * 0.5F ? 1 : 0;
            if (this.scrollHandle != handle || Math.signum(this.scrollRemainder) != Math.signum(amount)) {
               this.scrollRemainder = 0.0;
            }

            this.scrollHandle = handle;
            this.scrollRemainder += amount;
            int wholeSteps = (int)this.scrollRemainder;
            if (wholeSteps == 0) {
               return true;
            } else {
               this.scrollRemainder -= (double)wholeSteps;
               float step = this.setting.getStep() > 0.0F ? this.setting.getStep() : (maximum - minimum) / 100.0F;
               float currentValue = handle == 0 ? this.setting.getValue().x : this.setting.getValue().y;
               this.setHandleValue(handle, currentValue + (float)wholeSteps * step);
               return true;
            }
         }
      }
   }

   public DropdownVector2Widget(Vector2Setting setting) {
      this.setting = setting;
      this.setHeight(26.0F);
      this.displayedLower = setting.getValue().x;
      this.displayedUpper = setting.getValue().y;
   }
}
