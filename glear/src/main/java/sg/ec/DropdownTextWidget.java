package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class DropdownTextWidget extends DropdownComponent {
   private final TextSetting setting;
   private final TimedAnimation focusAnimation = new TimedAnimation(0.0F, 10.0F);
   private boolean focused;
   private boolean selectAll;
   private static final float сЪП = 10.0F;
   private static final float сЪф = 26.0F;
   private static final double сЪл = 5.1;
   private static final double сЪД = 5.1;
   private static final double сЪШ = 5.1;
   private static final double сЪР = 2.55;
   private static final double сЪз = 2.55;
   private static final double сЪр = 5.1;
   private static final double сЪГ = 91.8;
   private static final double сЪт = 91.8;
   private static final double сЪА = 30.6;
   private static final double сЪг = 30.6;
   private static final double сЪЖ = 122.4;
   private static final double сЪЭ = 132.6;
   private static final float сЪЙ = 10.0F;
   private static final float сЪФ = 20.0F;
   private static final float сЪЮ = 4.0F;
   private static final float сЪъ = 10.0F;
   private static final float сЪЛ = 20.0F;
   private static final float сЪO = 4.0F;
   private static final float сЪТ = 12.0F;
   private static final float сЪЧ = 36.0F;
   private static final float сЪв = 18.0F;
   private static final float сЪж = 12.0F;
   private static final float сЪщ = 18.0F;
   private static final float сЪ7 = 18.0F;
   private static final float сЪl = 13.0F;
   private static final double сЪо = 30.0;
   private static final long сЪЪ = 1000L;
   private static final long сЪй = 500L;
   private static final float сЪЯ = 12.0F;
   private static final float сЪЦ = 8.0F;
   private static final float сЪ4 = 18.0F;
   private static final float сЪя = 12.0F;
   private static final float сЪ5 = 12.0F;
   private static final float сЪэ = 18.0F;
   private static final float сЪ2 = 10.0F;
   private static final float сЪ6 = 20.0F;
   private static final String сЪ8 = new String("-?\\d*(\\.\\d*)?");

   @Override
   public boolean charTyped(char character, int modifiers) {
      if (!this.focused) {
         return false;
      } else if (character >= ' ' && character != 127 && character != 167 && !Character.isSurrogate(character)) {
         if (this.setting.getInputMode() == TextInputMode.STRING_WITHOUT_SPACE && Character.isWhitespace(character)) {
            return true;
         } else {
            String candidate = (this.selectAll ? "" : this.setting.getValue()) + character;
            if (candidate.length() <= 1024 && (this.setting.getInputMode() != TextInputMode.NUMBER || candidate.matches(сЪ8))) {
               this.setting.setValue(candidate);
               this.selectAll = false;
            }

            return true;
         }
      } else {
         return true;
      }
   }

   public DropdownTextWidget(TextSetting setting) {
      this.setting = setting;
      this.setHeight(26.0F);
   }

   @Override
   public void render(float mouseX, float mouseY, float opacity) {
      this.focusAnimation.update(this.focused ? 1.0F : 0.0F);
      float x = this.getX();
      float y = this.getY();
      float width = this.getWidth();
      float height = this.getHeight();
      int outlineColor = ThemeAlphaColors.outline(5.1 + 5.1 * (double)opacity + 5.1 * (double)this.focusAnimation.getValue());
      int fillColor = ThemeAlphaColors.outline(2.55 + 2.55 * (double)opacity + 5.1 * (double)this.focusAnimation.getValue());
      int labelColor = ThemeAlphaColors.text(91.8 + 91.8 * (double)opacity);
      int valueColor = ThemeAlphaColors.text(30.6 + 30.6 * (double)opacity);
      int focusedColor = ThemeAlphaColors.text(122.4 + 132.6 * (double)opacity);
      GuiRenderContext.drawRoundedRect(x + 10.0F, y, width - 20.0F, height, 4.0F, fillColor);
      GuiRenderContext.drawOutline(x + 10.0F, y, width - 20.0F, height, 1.0F, 4.0F, outlineColor);
      float textY = y + height / 2.0F - SdfFonts.suisseIntl().getRenderer().getLineBoxHeight(12.0F) / 2.0F;
      float availableWidth = Math.max(0.0F, width - 36.0F);
      if (this.focused) {
         GuiRenderContext.pushScissor(x + 18.0F, y, availableWidth, height);
         float fullTextWidth = SdfFonts.suisseIntl().getRenderer().getWidth(this.setting.getValue(), 12.0F, 0.0F);
         float textX = x + 18.0F - Math.max(0.0F, fullTextWidth - availableWidth + 2.0F);
         if (this.selectAll) {
            GuiRenderContext.drawRoundedRect(x + 18.0F, textY, Math.min(fullTextWidth, availableWidth), 13.0F, 2.0F, ThemeAlphaColors.text(30.0));
         }

         GuiRenderContext.drawText(SdfFonts.suisseIntl(), this.setting.getValue(), textX, textY, 12, focusedColor);
         if (System.currentTimeMillis() % 1000L < 500L) {
            GuiRenderContext.drawRoundedRect(textX + fullTextWidth + 1.0F, textY, 1.0F, 12.0F, 0.0F, focusedColor);
         }

         GuiRenderContext.popScissor();
      } else {
         float columnWidth = Math.max(0.0F, (availableWidth - 8.0F) / 2.0F);
         GuiRenderContext.drawMarqueeText(
            SdfFonts.suisseIntl(), this.setting.getName(), x + 18.0F, textY, 12, labelColor, this.contains(mouseX, mouseY), columnWidth
         );
         String visibleText = this.setting.getValue();

         while (!visibleText.isEmpty() && SdfFonts.suisseIntl().getRenderer().getWidth(visibleText, 12.0F, 0.0F) > columnWidth) {
            visibleText = visibleText.substring(0, visibleText.offsetByCodePoints(visibleText.length(), -1));
         }

         float visibleWidth = SdfFonts.suisseIntl().getRenderer().getWidth(visibleText, 12.0F, 0.0F);
         GuiRenderContext.drawText(SdfFonts.suisseIntl(), visibleText, x + width - visibleWidth - 18.0F, textY, 12, valueColor);
      }
   }

   @Override
   public boolean isVisible() {
      return this.setting.getVisibility().getAsBoolean();
   }

   @Override
   public boolean keyPressed(int key, int scancode, int modifiers) {
      if (!this.focused) {
         return false;
      } else {
         if (key == 257 || key == 335 || key == 256 || key == 258) {
            this.clearFocus();
         } else if (key == 259 || key == 261) {
            String text = this.setting.getValue();
            this.setting.setValue(!this.selectAll && key != 261 && !text.isEmpty() ? text.substring(0, text.offsetByCodePoints(text.length(), -1)) : "");
            this.selectAll = false;
         } else if ((modifiers & 2) != 0 && key == 65) {
            this.selectAll = true;
         } else if ((modifiers & 2) != 0 && key == 67) {
            if (this.selectAll) {
               MinecraftAccess.MC.keyboardHandler.setClipboard(this.setting.getValue());
            }
         } else if ((modifiers & 2) != 0 && key == 86) {
            String clipboard = MinecraftAccess.MC.keyboardHandler.getClipboard();

            for (int index = 0; index < clipboard.length(); index++) {
               this.charTyped(clipboard.charAt(index), modifiers);
            }
         }

         return true;
      }
   }

   @Override
   public void clearFocus() {
      this.focused = this.selectAll = false;
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (button == 0
         && this.isVisible()
         && ScreenProjection.containsPoint(
            (double)mouseX, (double)mouseY, (double)(this.getX() + 10.0F), (double)this.getY(), (double)(this.getWidth() - 20.0F), (double)this.getHeight()
         )) {
         this.focused = true;
         this.selectAll = false;
      }
   }
}
