package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.joml.Vector2f;

public class Vector2SettingWidget extends SettingsWidget<Vector2Setting> {
   private static final float Га = 5.0F;
   private static final float Гс = 0.0F;
   private boolean фз;
   private boolean фр;
   private static final float Е2_ = 36.0F;
   private static final float Е20 = 5.0F;
   private static final float Е2у = 10.0F;
   private static final float Е2I = 26.0F;
   private static final float Е2ы = 2.5F;
   private static final float Е2ш = 5.0F;
   private static final float Е2ц = 2.5F;
   private static final double Е6Е = 110.0;
   private static final float Е6З = 26.0F;
   private static final float Е6Н = 2.5F;
   private static final float Е6Щ = 5.0F;
   private static final float Е6а = 2.5F;
   private static final float Е6с = 36.0F;
   private static final float Е6х = 17.0F;
   private static final float Е6必 = 16.0F;
   private static final float Е6П = 10.5F;
   private static final float Е6ф = 10.0F;
   private static final float Е6л = 26.0F;
   private static final float Е6Д = 17.0F;
   private static final double Е6Ш = 18.0;
   private static final float Е6Р = 5.0F;
   private static final float Е6з = 10.0F;
   private static final float Е6р = 0.5F;
   private static final float Е6Г = 5.0F;
   private static final float Е6т = 10.0F;

   private void К(float var1, boolean var2) {
      float var3 = var2 ? 17.0F : 16.0F;
      float sx = var2 ? 10.5F : 10.0F;
      GuiRenderContext.drawRoundedRect(var1 - var3 / 2.0F, this.y + 26.0F - sx / 2.0F, var3, sx, sx / 2.0F, ColorUtils.opaqueRgb(245, 245, 245));
   }

   public Vector2SettingWidget(Vector2Setting var1) {
      super(var1, 36.0F);
   }

   @Override
   public void render(float mouseX, float mouseY, float delta) {
      String var4 = this.setting.getValue().x + " - " + this.setting.getValue().y;
      GuiRenderContext.drawText(
         SdfFonts.medium(), Localization.translate(this.setting.getName()), this.x, this.y + 1.0F, 13, WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT)
      );
      GuiRenderContext.drawText(
         SdfFonts.medium(),
         var4,
         this.x + this.width - GuiRenderContext.getTextWidth(SdfFonts.medium(), var4, 12),
         this.y,
         12,
         WindowThemePalette.getColor(ThemeColorRole.MAIN)
      );
      float var5 = this.x + 5.0F;
      float var6 = Math.max(1.0F, this.width - 10.0F);
      Vector2f var7 = this.method_8863__Vector2f_j3d7p3();
      int var8 = WindowThemePalette.getColor(ThemeColorRole.MAIN);
      GuiRenderContext.drawRoundedRect(var5, this.y + 26.0F - 2.5F, var6, 5.0F, 2.5F, ColorUtils.packArgb(0, 0, 0, 110.0));
      GuiRenderContext.drawRoundedRect(var5 + var6 * var7.x, this.y + 26.0F - 2.5F, var6 * (var7.y - var7.x), 5.0F, 2.5F, var8);
      this.К(var5 + var6 * var7.x, this.фз);
      this.К(var5 + var6 * var7.y, this.фр);
      float var9 = this.setting.getValue().x;
      float var10 = this.setting.getValue().y;
      if (this.фз) {
         this.setting.getValue().x = Math.min(this.в(this.x, mouseX), this.setting.getValue().y - this.setting.getMinimumGap());
      } else if (this.фр) {
         this.setting.getValue().y = Math.max(this.в(this.x, mouseX), this.setting.getValue().x + this.setting.getMinimumGap());
      }

      if (Float.compare(var9, this.setting.getValue().x) != 0 || Float.compare(var10, this.setting.getValue().y) != 0) {
         ClientSoundsModule.playUiSound(
            ClientSoundsModule.UiSound.SLIDER, this.фз ? this.method_8863__Vector2f_j3d7p3().x : this.method_8863__Vector2f_j3d7p3().y
         );
      }

      this.height = 36.0F;
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (button == 0 && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)(this.y + 17.0F), (double)this.width, 18.0)) {
         Vector2f var4 = this.method_8863__Vector2f_j3d7p3();
         this.фз = mouseX - this.x - 5.0F <= Math.max(1.0F, this.width - 10.0F) * (var4.x + var4.y) * 0.5F;
         this.фр = !this.фз;
         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SLIDER_GRAB);
      }
   }

   @Override
   public void tickAnimations() {
   }

   @Override
   public void mouseReleased(float mouseX, float mouseY, int button) {
      if (this.фз || this.фр) {
         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SLIDER_RELEASE);
      }

      this.фз = false;
      this.фр = false;
   }

   private Vector2f method_8863__Vector2f_j3d7p3() {
      float var1 = this.setting.getBounds().y - this.setting.getBounds().x;
      return new Vector2f((this.setting.getValue().x - this.setting.getBounds().x) / var1, (this.setting.getValue().y - this.setting.getBounds().x) / var1);
   }

   private float в(float var1, float var2) {
      float var3 = (var2 - var1 - 5.0F) / Math.max(1.0F, this.width - 10.0F) * (this.setting.getBounds().y - this.setting.getBounds().x)
         + this.setting.getBounds().x;
      var3 = (float)MathUtils.roundToStep((double)var3, (double)this.setting.getStep());
      return Math.clamp(var3, this.setting.getBounds().x, this.setting.getBounds().y);
   }
}
