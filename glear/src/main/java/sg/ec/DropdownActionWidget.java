package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class DropdownActionWidget extends DropdownComponent {
   private final ActionSetting setting;
   private final TimedAnimation hoverAnimation = new TimedAnimation(0.0F, 12.0F);
   private static final float до = 12.0F;
   private static final float дЪ = 26.0F;
   private static final float дй = 10.0F;
   private static final float дЯ = 20.0F;
   private static final float дЦ = 10.0F;
   private static final float д4 = 20.0F;
   private static final float дя = 6.0F;
   private static final double д5 = 5.1;
   private static final float дэ = 0.12F;
   private static final float д2 = 10.0F;
   private static final float д6 = 20.0F;
   private static final float д8 = 6.0F;
   private static final double дю = 15.3;
   private static final float дм = 0.24F;
   private static final float дь = 36.0F;
   private static final float ди = 0.5F;
   private static final float де = 0.5F;
   private static final float дМ = 12.0F;
   private static final double дч = 122.4;
   private static final double дп = 132.6;
   private static final float дЫ = 10.0F;
   private static final float д诶 = 20.0F;

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (button == 0
         && this.isVisible()
         && ScreenProjection.containsPoint(
            (double)mouseX, (double)mouseY, (double)(this.getX() + 10.0F), (double)this.getY(), (double)(this.getWidth() - 20.0F), (double)this.getHeight()
         )
         && this.setting.getAction() != null) {
         this.setting.getAction().run();
      }
   }

   @Override
   public boolean isVisible() {
      return this.setting.getVisibility().getAsBoolean();
   }

   public DropdownActionWidget(ActionSetting setting) {
      this.setting = setting;
      this.setHeight(26.0F);
   }

   @Override
   public void render(float mouseX, float mouseY, float opacity) {
      this.hoverAnimation
         .update(
            ScreenProjection.containsPoint(
                  (double)mouseX,
                  (double)mouseY,
                  (double)(this.getX() + 10.0F),
                  (double)this.getY(),
                  (double)(this.getWidth() - 20.0F),
                  (double)this.getHeight()
               )
               ? 1.0F
               : 0.0F
         );
      int accentColor = ThemeEditor.Я(ThemeColorRole.MAIN);
      GuiRenderContext.drawRoundedRect(
         this.getX() + 10.0F,
         this.getY(),
         this.getWidth() - 20.0F,
         this.getHeight(),
         6.0F,
         ColorUtils.lerpRgbaVector(ThemeAlphaColors.outline(5.1), ColorUtils.withOpacity(accentColor, 0.12F), this.hoverAnimation.getValue())
      );
      GuiRenderContext.drawOutline(
         this.getX() + 10.0F,
         this.getY(),
         this.getWidth() - 20.0F,
         this.getHeight(),
         1.0F,
         6.0F,
         ColorUtils.lerpRgbaVector(ThemeAlphaColors.outline(15.3), ColorUtils.withOpacity(accentColor, 0.24F), this.hoverAnimation.getValue())
      );
      String label = this.setting.getName();
      float labelWidth = Math.min(GuiRenderContext.getTextWidth(SdfFonts.suisseIntl(), label, 12), Math.max(0.0F, this.getWidth() - 36.0F));
      GuiRenderContext.drawMarqueeText(
         SdfFonts.suisseIntl(),
         label,
         this.getX() + (this.getWidth() - labelWidth) * 0.5F,
         GuiRenderContext.getTextCenteredY(SdfFonts.suisseIntl(), label, this.getY() + this.getHeight() * 0.5F, 12.0F),
         12,
         ThemeAlphaColors.text(122.4 + 132.6 * (double)opacity),
         this.contains(mouseX, mouseY),
         labelWidth
      );
   }
}
