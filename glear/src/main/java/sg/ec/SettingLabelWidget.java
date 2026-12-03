package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class SettingLabelWidget extends SettingsWidget<SettingLabel> {
   private static final float ЗЦл = 22.0F;
   private static final float ЗЦД = 22.0F;

   @Override
   public void tickAnimations() {
   }

   @Override
   public void charTyped(String text, int codePoint, int modifiers) {
   }

   public SettingLabelWidget(SettingLabel var1) {
      super(var1, 22.0F);
   }

   @Override
   public void keyPressed(int keyCode) {
   }

   @Override
   public void render(float mouseX, float mouseY, float delta) {
      GuiRenderContext.drawText(
         SdfFonts.medium(), Localization.translate(this.setting.getName()), this.x, this.y + 1.0F, 13, WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT)
      );
      this.height = 22.0F;
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
   }
}
