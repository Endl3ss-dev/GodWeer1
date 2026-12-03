package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class ActionSettingWidget extends SettingsWidget<ActionSetting> {
   private final Runnable Ш;
   private static final float Зе必 = 32.0F;
   private static final float ЗеП = 32.0F;
   private static final double Зеф = 5.0;
   private static final float Зел = 0.12F;
   private static final float ЗеД = 8.0F;
   private static final float ЗеШ = 8.0F;
   private static final float ЗеР = 10.0F;
   private static final float Зез = 10.0F;
   private static final String Зер = new String("}");
   private static final float ЗеГ = 20.0F;
   private static final float Зет = 11.0F;

   @Override
   public void tickAnimations() {
   }

   @Override
   public void render(float mouseX, float mouseY, float delta) {
      this.height = 32.0F;
      boolean var4 = ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)this.y, (double)this.width, (double)this.height);
      int var5 = ColorUtils.lerpRgbaVector(ColorUtils.packArgb(38, 38, 38, 5.0), WindowThemePalette.getColor(ThemeColorRole.MAIN), var4 ? 0.12F : 0.0F);
      int var6 = var4 ? WindowThemePalette.getColor(ThemeColorRole.MAIN) : WindowThemePalette.getColor(ThemeColorRole.OUTLINE);
      int var7 = var4 ? WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT) : WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT);
      GuiRenderContext.drawRoundedRect(this.x, this.y, this.width, this.height, 8.0F, var5);
      GuiRenderContext.drawOutline(this.x, this.y, this.width, this.height, 1.0F, 8.0F, var6);
      GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(this.setting.getName()), this.x + 10.0F, this.y + 10.0F, 12, var7);
      GuiRenderContext.drawText(SdfFonts.icons(), Зер, this.x + this.width - 20.0F, this.y + 11.0F, 11, var7);
   }

   public ActionSettingWidget(ActionSetting var1, Runnable var2) {
      super(var1, 32.0F);
      this.Ш = var2;
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (button == 0
         && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)this.y, (double)this.width, (double)this.height)) {
         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BUTTON);
         this.Ш.run();
      }
   }
}
