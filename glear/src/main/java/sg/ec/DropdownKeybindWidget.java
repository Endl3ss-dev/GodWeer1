package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class DropdownKeybindWidget extends DropdownComponent {
   private final KeybindSetting setting;
   private final TimedAnimation bindingAnimation = new TimedAnimation(0.0F, 10.0F);
   private boolean listening;
   private static final float аЬО = 10.0F;
   private static final float аЬВ = 16.0F;
   private static final String аЬЬ = new String("...");
   private static final String аЬУ = new String("None");
   private static final float аЬб = 12.0F;
   private static final float аЬС = 12.0F;
   private static final double аЬд = 122.4;
   private static final double аЬИ = 132.6;
   private static final double аЬ9 = 91.8;
   private static final double аЬк = 91.8;
   private static final float аЬ3 = 10.0F;
   private static final float аЬ衣 = 30.0F;
   private static final float аЬХ = 10.0F;
   private static final String аЬ1 = new String("None");
   private static final float аЬн = 16.0F;
   private static final float аЬ_ = 12.0F;
   private static final float аЬ0 = 10.0F;

   @Override
   public boolean captureBinding(int keyOrButton) {
      if (!this.listening) {
         return false;
      } else {
         this.setting.setValue(Integer.valueOf(keyOrButton));
         this.listening = false;
         return true;
      }
   }

   @Override
   public void render(float mouseX, float mouseY, float opacity) {
      this.bindingAnimation.update(this.listening ? 1.0F : 0.0F);
      String keyLabel = this.listening ? аЬЬ : (this.setting.getValue() == -1 ? аЬУ : KeyDisplayNames.getLabel(this.setting.getValue()));
      float keyWidth = SdfFonts.suisseIntl().getRenderer().getWidth(keyLabel, 12.0F, 0.0F);
      float textY = this.getY() + this.getHeight() / 2.0F - SdfFonts.suisseIntl().getRenderer().getLineBoxHeight(12.0F) / 2.0F;
      int labelColor = ThemeAlphaColors.text(122.4 + 132.6 * (double)opacity);
      int valueColor = ColorUtils.lerpRgbaVector(
         ThemeAlphaColors.text(91.8 + 91.8 * (double)opacity), ThemeEditor.Я(ThemeColorRole.MAIN), this.bindingAnimation.getValue() * opacity
      );
      GuiRenderContext.drawMarqueeText(
         SdfFonts.suisseIntl(),
         this.setting.getName(),
         this.getX() + 10.0F,
         textY,
         12,
         labelColor,
         this.contains(mouseX, mouseY),
         Math.max(0.0F, this.getWidth() - keyWidth - 30.0F)
      );
      GuiRenderContext.drawText(SdfFonts.suisseIntl(), keyLabel, this.getX() + this.getWidth() - keyWidth - 10.0F, textY, 12, valueColor);
   }

   @Override
   public boolean isVisible() {
      return this.setting.getVisibility().getAsBoolean();
   }

   public DropdownKeybindWidget(KeybindSetting setting) {
      this.setting = setting;
      this.setHeight(16.0F);
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      String keyLabel = this.setting.getValue() == -1 ? аЬ1 : KeyDisplayNames.getLabel(this.setting.getValue());
      float keyWidth = Math.max(16.0F, SdfFonts.suisseIntl().getRenderer().getWidth(keyLabel, 12.0F, 0.0F));
      if (button == 0
         && this.isVisible()
         && ScreenProjection.containsPoint(
            (double)mouseX,
            (double)mouseY,
            (double)(this.getX() + this.getWidth() - keyWidth - 10.0F),
            (double)this.getY(),
            (double)keyWidth,
            (double)this.getHeight()
         )) {
         this.listening = true;
      }
   }

   @Override
   public void clearFocus() {
      this.listening = false;
   }

   @Override
   public boolean keyPressed(int key, int scancode, int modifiers) {
      if (!this.listening) {
         return false;
      } else {
         if (key != 256) {
            this.setting.setValue(Integer.valueOf(key == 261 ? -1 : key));
         }

         this.listening = false;
         return true;
      }
   }
}
