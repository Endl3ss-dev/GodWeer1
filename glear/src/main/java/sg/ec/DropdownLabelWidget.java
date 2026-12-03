package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class DropdownLabelWidget extends DropdownComponent {
   private final SettingLabel setting;
   private static final float х诶ф = 22.0F;
   private static final float х诶л = 12.0F;
   private static final float х诶Д = 4.0F;
   private static final float х诶Ш = 0.6F;
   private static final float х诶Р = 0.4F;

   public DropdownLabelWidget(SettingLabel setting) {
      this.setting = setting;
      this.setHeight(22.0F);
   }

   @Override
   public void render(float mouseX, float mouseY, float opacity) {
      GuiRenderContext.drawText(
         SdfFonts.suisseIntl(),
         this.setting.getName(),
         this.getX() + this.getWidth() / 2.0F - SdfFonts.suisseIntl().getRenderer().getWidth(this.setting.getName(), 12.0F, 0.0F) / 2.0F,
         this.getY() + 4.0F,
         12,
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.6F + 0.4F * opacity)
      );
   }

   @Override
   public boolean isVisible() {
      return this.setting.getVisibility().getAsBoolean();
   }
}
