package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.resources.ResourceLocation;

public class DropdownBooleanWidget extends DropdownComponent {
   private final BooleanSetting setting;
   private final TimedAnimation toggleAnimation = new TimedAnimation(0.0F, 8.0F, DoubleEasings.QUAD_IN_OUT);
   private boolean listening;
   private static final float х1I = 8.0F;
   private static final float х1ы = 20.0F;
   private static final double х1ш = 122.4;
   private static final double х1ц = 72.6;
   private static final double хнЕ = 60.0;
   private static final double хнЗ = 15.3;
   private static final float хнН = 0.12F;
   private static final double хнЩ = 30.6;
   private static final float хна = 0.24313726F;
   private static final float хнс = 122.0F;
   private static final float хнх = 132.0F;
   private static final float хн必 = 23.0F;
   private static final float хнП = 12.0F;
   private static final float хнф = 0.5F;
   private static final float хнл = 14.0F;
   private static final float хнД = 14.0F;
   private static final float хнШ = 3.0F;
   private static final float хнР = 23.0F;
   private static final float хнз = 12.0F;
   private static final float хнр = 0.5F;
   private static final float хнГ = 14.0F;
   private static final float хнт = 14.0F;
   private static final float хнА = 3.0F;
   private static final float хнг = 19.75F;
   private static final float хнЖ = 12.0F;
   private static final float хнЭ = 3.0F;
   private static final float хнЙ = 8.0F;
   private static final float хнФ = 8.0F;
   private static final String хнЮ = new String("dimasik");
   private static final String хнъ = new String("textures/gui/dropdown/checkmark.png");
   private static final float хнЛ = 10.0F;
   private static final float хнO = 12.0F;
   private static final float хнТ = 40.0F;

   @Override
   public void clearFocus() {
      this.listening = false;
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (this.contains(mouseX, mouseY)) {
         if (button == 0) {
            this.setting.setValue(Boolean.valueOf(!this.setting.getValue()));
         } else if (button == 1 || button == 2) {
            this.listening = true;
         }
      }
   }

   public DropdownBooleanWidget(BooleanSetting setting) {
      this.setting = setting;
      this.setHeight(20.0F);
      this.toggleAnimation.reset(setting.getValue() ? 1.0F : 0.0F);
   }

   @Override
   public void render(float mouseX, float mouseY, float opacity) {
      this.toggleAnimation.update(this.setting.getValue() ? 1.0F : 0.0F);
      float x = this.getX();
      float y = this.getY();
      float width = this.getWidth();
      float height = this.getHeight();
      int labelColor = ThemeAlphaColors.text(
         122.4 + 72.6 * (double)this.toggleAnimation.getValue() + 60.0 * (double)opacity * (double)this.toggleAnimation.getValue()
      );
      int accentColor = ThemeEditor.Я(ThemeColorRole.MAIN);
      int fillColor = ColorUtils.lerpRgbaVector(ThemeAlphaColors.outline(15.3), ColorUtils.withOpacity(accentColor, 0.12F), this.toggleAnimation.getValue());
      int outlineColor = ColorUtils.lerpRgbaVector(
         ThemeAlphaColors.text(30.6), ColorUtils.withOpacity(accentColor, 0.24313726F), this.toggleAnimation.getValue()
      );
      int checkColor = ThemeAlphaColors.text((double)(122.0F * this.toggleAnimation.getValue() + 132.0F * opacity * this.toggleAnimation.getValue()));
      GuiRenderContext.drawRoundedRect(
         x + width - 23.0F, y + height / 2.0F - SdfFonts.suisseIntl().getRenderer().getLineBoxHeight(12.0F) / 2.0F - 0.5F, 14.0F, 14.0F, 3.0F, fillColor
      );
      GuiRenderContext.drawOutline(
         x + width - 23.0F,
         y + height / 2.0F - SdfFonts.suisseIntl().getRenderer().getLineBoxHeight(12.0F) / 2.0F - 0.5F,
         14.0F,
         14.0F,
         1.0F,
         3.0F,
         outlineColor
      );
      GuiRenderContext.drawTexture(
         x + width - 19.75F,
         y + height / 2.0F - SdfFonts.suisseIntl().getRenderer().getLineBoxHeight(12.0F) / 2.0F + 3.0F,
         8.0F,
         8.0F,
         0.0F,
         checkColor,
         ResourceLocation.fromNamespaceAndPath(хнЮ, хнъ)
      );
      GuiRenderContext.drawMarqueeText(
         SdfFonts.suisseIntl(),
         this.listening ? this.setting.getName() + " : ..." : this.setting.getName(),
         x + 10.0F,
         y + height / 2.0F - SdfFonts.suisseIntl().getRenderer().getLineBoxHeight(12.0F) / 2.0F,
         12,
         labelColor,
         this.contains(mouseX, mouseY),
         Math.max(0.0F, width - 40.0F)
      );
   }

   @Override
   public boolean isVisible() {
      return this.setting.getVisibility().getAsBoolean();
   }

   @Override
   public boolean keyPressed(int key, int scancode, int modifiers) {
      if (!this.listening) {
         return false;
      } else {
         if (key != 256) {
            this.setting.getBinding().setKeyCode(key == 261 ? -1 : key);
         }

         this.listening = false;
         return true;
      }
   }

   @Override
   public boolean captureBinding(int keyOrButton) {
      if (!this.listening) {
         return false;
      } else {
         this.setting.getBinding().setKeyCode(keyOrButton);
         this.listening = false;
         return true;
      }
   }
}
