package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.awt.Color;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.lwjgl.glfw.GLFW;

public class ColorSettingWidget extends SettingsWidget<ColorSetting> {
   private static ColorSettingWidget activePicker;
   private float сЖ;
   private boolean Н0;
   private boolean Ну;
   private boolean НI;
   private boolean Ны;
   private float сЭ;
   private float сЙ;
   private float сФ;
   private float сЮ;
   private int съ;
   private final TimedAnimation 衣 = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation Х = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation field_31 = new TimedAnimation(1.0F, 4.0F, DoubleEasings.ELASTIC_OUT);
   private final TimedAnimation н = new TimedAnimation(0.0F, 3.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation field_5f = new TimedAnimation(0.0F, 3.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation field_30 = new TimedAnimation(0.0F, 4.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation у = new TimedAnimation(0.0F, 4.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation I = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation ы = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation ш = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private static final float IO = 20.0F;
   private static final float IТ = 10.0F;
   private static final float IЧ = 10.0F;
   private static final float Iв = 4.0F;
   private static final float Iж = 3.0F;
   private static final float Iщ = 3.0F;
   private static final float I7 = 4.0F;
   private static final float Il = 4.0F;
   private static final float Iо = 8.0F;
   private static final float IЪ = 8.0F;
   private static final float Iй = 8.0F;
   private static final String IЯ = new String("#%02X%02X%02X%02X");
   private static final int IЦ = -16777216;
   private static final float I4 = 0.65F;
   private static final double Iя = 255.0;
   private static final float I5 = 0.8F;
   private static final float Iэ = 22.0F;
   private static final float I2 = 12.0F;
   private static final double I6 = 300.0;
   private static final double I8 = 0.5;
   private static final double Iю = 0.5;
   private static final float Iм = 1.5F;
   private static final float Iь = 5.0F;
   private static final float Iи = 16.0F;
   private static final float Iе = 7.0F;
   private static final float IМ = 0.3F;
   private static final float Iч = 0.35F;
   private static final float Iп = 0.3F;
   private static final float IЫ = 0.25F;
   private static final float I诶 = 0.55F;
   private static final float IБ = 0.01F;
   private static final float I西 = 8.0F;
   private static final float IК = 0.01F;
   private static final double I弟 = 255.0;
   private static final float IО = 0.7F;
   private static final float IВ = 20.0F;
   private static final float IЬ = 0.01F;
   private static final float IУ = 10.0F;
   private static final float Iб = 25.0F;
   private static final int IС = -16777216;
   private static final int Iд = 16777215;
   private static final int IИ = -16777216;
   private static final float I9 = 150.0F;
   private static final float Iк = 16.0F;
   private static final float I3 = 0.3F;
   private static final float I衣 = 150.0F;
   private static final float IХ = 6.0F;
   private static final float I1 = 150.0F;
   private static final float Iн = 6.0F;
   private static final float I_ = 0.35F;
   private static final float I0 = 6.0F;
   private static final float Iу = 6.0F;
   private static final float II = 138.0F;
   private static final float Iы = 80.0F;
   private static final float Iш = 3.0F;
   private static final int Iц = -16777216;
   private static final int ыЕ = -16777216;
   private static final float ыЗ = 6.0F;
   private static final float ыН = 6.0F;
   private static final float ыЩ = 92.0F;
   private static final float ыа = 6.0F;
   private static final float ыс = 138.0F;
   private static final double ых = 255.0;
   private static final String ы必 = new String("hud/hue");
   private static final int ыП = 16777215;
   private static final float ыф = 6.0F;
   private static final float ыл = 6.0F;
   private static final float ыД = 103.0F;
   private static final float ыШ = 6.0F;
   private static final float ыР = 138.0F;
   private static final float ыз = 6.0F;
   private static final float ыр = 138.0F;
   private static final float ыГ = 6.0F;
   private static final float ыт = 80.0F;
   private static final float ыА = 12.0F;
   private static final float ыг = 4.0F;
   private static final float ыЖ = 6.0F;
   private static final float ыЭ = 0.4F;
   private static final float ыЙ = 0.3F;
   private static final float ыФ = 4.0F;
   private static final float ыЮ = 4.0F;
   private static final float ыъ = 1.5F;
   private static final float ыЛ = 6.0F;
   private static final float ыO = 138.0F;
   private static final float ыТ = 3.0F;
   private static final float ыЧ = 10.0F;
   private static final float ыв = 0.01F;
   private static final float ыж = 90.0F;
   private static final float ыщ = 5.0F;
   private static final float ы7 = 0.6F;
   private static final float ыl = 90.0F;
   private static final float ыо = 6.0F;
   private static final float ыЪ = 138.0F;
   private static final float ый = 3.0F;
   private static final float ыЯ = 10.0F;
   private static final float ыЦ = 0.01F;
   private static final float ы4 = 101.0F;
   private static final float ыя = 5.0F;
   private static final float ы5 = 0.6F;
   private static final float ыэ = 101.0F;
   private static final float ы2 = 6.0F;
   private static final float ы6 = 66.0F;
   private static final String ы8 = new String("Копировать");
   private static final float ыю = 78.0F;
   private static final float ым = 66.0F;
   private static final String ыь = new String("Вставить");
   private static final float ыи = 0.72F;
   private static final float ые = 0.82F;
   private static final float ыМ = 6.0F;
   private static final float ыч = 6.0F;
   private static final double ып = 138.0;
   private static final double ыЫ = 80.0;
   private static final float ы诶 = 6.0F;
   private static final float ыБ = 92.0F;
   private static final double ы西 = 138.0;
   private static final double ыК = 6.0;
   private static final float ы弟 = 6.0F;
   private static final float ыО = 103.0F;
   private static final double ыВ = 138.0;
   private static final double ыЬ = 6.0;
   private static final float ыУ = 6.0F;
   private static final double ыб = 66.0;
   private static final double ыС = 18.0;
   private static final float ыд = 78.0F;
   private static final double ыИ = 66.0;
   private static final double ы9 = 18.0;
   private static final float ык = 16.0F;
   private static final double ы3 = 16.0;
   private static final double ы衣 = 16.0;
   private static final float ыХ = 6.0F;
   private static final float ы1 = 138.0F;
   private static final float ын = 6.0F;
   private static final float ы_ = 80.0F;
   private static final float ы0 = 6.0F;
   private static final float ыу = 138.0F;
   private static final float ыI = 6.0F;
   private static final float ыы = 138.0F;
   private static final int ыш = 16777215;
   private static final float ыц = 255.0F;
   private static final float шЕ = 255.0F;
   private static final float шЗ = 112.0F;
   private static final float шН = 150.0F;
   private static final float шЩ = 24.0F;
   private static final float ша = 25.0F;
   private static final float шс = 114.0F;
   private static final float шх = 103.0F;
   private static final double ш必 = 18.0;
   private static final float шП = 0.65F;
   private static final float шф = 0.8F;
   private static final float шл = 18.0F;
   private static final float шД = 4.0F;
   private static final float шШ = 4.0F;
   private static final String шР = new String("#%02X%02X%02X%02X");
   private static final String шз = new String("#%02X%02X%02X");
   private static final float шр = 0.88F;
   private static final String шГ = new String("_");
   private static final String шт = new String(" ");
   private static final String шА = new String("0X");
   private static final String шг = new String("[0-9A-F]{8}");
   private static final int шЖ = -16777216;
   private static final int шЭ = 16777215;
   private static final String шЙ = new String("#");
   private static final String шФ = new String("[0-9A-F]{6}|[0-9A-F]{8}");
   private static final double шЮ = 150.0;
   private static final float шъ = 25.0F;

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (this.弟(mouseX, mouseY)) {
         if (button == 0) {
            if (activePicker != null && activePicker != this) {
               activePicker.resetInteraction();
            }

            this.Н0 = !this.Н0;
            activePicker = this.Н0 ? this : null;
            ClientSoundsModule.playUiSound(this.Н0 ? ClientSoundsModule.UiSound.PICKER_OPEN : ClientSoundsModule.UiSound.PICKER_CLOSE);
            this.Ну = false;
            this.НI = false;
            this.Ны = false;
            this.field_31.reset(0.72F);
            if (this.Н0) {
               this.Дl();
            }
         } else if (button == 1) {
            ((ColorSetting)super.setting).setValue(Integer.valueOf(((ColorSetting)super.setting).getDefaultColor()));
            this.Дl();
            this.field_5f.reset(1.0F);
            this.field_31.reset(0.82F);
         }
      } else if (this.Н0 && !this.П(mouseX, mouseY)) {
         this.Н0 = false;
         if (activePicker == this) {
            activePicker = null;
         }

         this.Ну = false;
         this.НI = false;
         this.Ны = false;
      }
   }

   private void аа(float var1) {
      this.сЭ = Math.clamp((var1 - this.юТ() - 6.0F) / 138.0F, 0.0F, 1.0F);
      this.ДИ();
   }

   private void ДИ() {
      int var1 = Color.HSBtoRGB(this.сЭ, this.сЙ, this.сФ) & 16777215;
      int var2 = ((ColorSetting)super.setting).allowsAlpha() ? Math.round(this.сЮ * 255.0F) : 255;
      int var3 = ((ColorSetting)super.setting).getValue();
      ((ColorSetting)super.setting).setValue(Integer.valueOf(var2 << 24 | var1));
      if (var3 != ((ColorSetting)super.setting).getValue()) {
         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.COLOR, this.НI ? this.сЭ : (this.Ны ? 1.0F - this.сЮ : this.сЙ));
      }
   }

   public ColorSettingWidget(ColorSetting var1) {
      super(var1, 20.0F);
      this.Дl();
      this.съ = var1.getValue();
   }

   public static void ДО() {
      if (activePicker != null) {
         activePicker.resetInteraction();
      }
   }

   @Override
   public void tickAnimations() {
   }

   private float юЗ() {
      return this.clampPopupY(this.y + 24.0F, this.юн() + 25.0F);
   }

   private void Э(float var1, float var2) {
      this.сЙ = Math.clamp((var1 - this.юТ() - 6.0F) / 138.0F, 0.0F, 1.0F);
      this.сФ = 1.0F - Math.clamp((var2 - this.юЗ() - 6.0F) / 80.0F, 0.0F, 1.0F);
      this.ДИ();
   }

   private boolean method_39_6c() {
      long var1 = Minecraft.getInstance().getWindow().handle();
      return GLFW.glfwGetKey(var1, 341) == 1 || GLFW.glfwGetKey(var1, 345) == 1;
   }

   @Override
   public void render(float mouseX, float mouseY, float delta) {
      this.Х.update(!this.弟(mouseX, mouseY) && !this.Н0 ? 0.0F : 1.0F);
      this.field_31.update(1.0F);
      this.н.update(0.0F);
      this.field_5f.update(0.0F);
      this.field_30.update(0.0F);
      this.у.update(0.0F);
      if (((ColorSetting)super.setting).getValue() != this.съ) {
         this.съ = ((ColorSetting)super.setting).getValue();
         this.н.reset(1.0F);
      }

      GuiRenderContext.drawText(
         SdfFonts.medium(),
         Localization.translate(((ColorSetting)super.setting).getName()),
         this.x,
         this.y + 2.0F,
         12,
         WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT)
      );
      Color var4 = new Color(((ColorSetting)super.setting).getValue(), true);
      String var5 = String.format(IЯ, var4.getRed(), var4.getGreen(), var4.getBlue(), var4.getAlpha());
      int var6 = ((ColorSetting)super.setting).getValue() | 0xFF000000;
      int var7 = ColorUtils.lerpRgbaVector(WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT), var6, 0.65F * this.衣.getValue());
      var7 = ColorUtils.lerpRgbaVector(var7, ColorUtils.packArgb(255, 255, 255, 255.0), this.н.getValue() * 0.8F);
      GuiRenderContext.drawText(
         SdfFonts.medium(), var5, this.x + this.width - 22.0F - SdfFonts.medium().getRenderer().getWidth(var5, 12.0F, 0.0F), this.y + 2.0F, 12, var7
      );
      float var8 = (float)(Math.sin((double)System.currentTimeMillis() / 300.0) * 0.5 + 0.5);
      float var9 = this.Х.getValue() * 1.5F + (this.field_31.getValue() - 1.0F) * 5.0F;
      float var10 = 16.0F + var9 * 2.0F;
      float var11 = this.x + this.width - var10;
      float var12 = this.y + 1.0F - var9;
      float var13 = 7.0F + var9 * 0.3F;
      float var14 = Math.max(this.Х.getValue() * 0.35F, this.衣.getValue() * (0.3F + 0.25F * var8));
      var14 = Math.max(var14, this.н.getValue() * 0.55F);
      if (var14 > 0.01F) {
         GuiRenderContext.drawShadow(var11, var12, var10, var10, 8.0F, ColorUtils.withOpacity(var6, var14));
      }

      GuiRenderContext.drawRoundedRect(var11, var12, var10, var10, var13, ((ColorSetting)super.setting).getValue());
      if (this.field_5f.getValue() > 0.01F) {
         GuiRenderContext.drawRoundedRect(
            var11, var12, var10, var10, var13, ColorUtils.withOpacity(ColorUtils.packArgb(255, 255, 255, 255.0), this.field_5f.getValue() * 0.7F)
         );
      }

      this.height = 20.0F;
   }

   private float юТ() {
      return this.clampPopupX(this.x + this.width - 112.0F, 150.0F);
   }

   private void ю(float var1, float var2, float var3, float var4, float var5, String var6, float var7) {
      boolean var8 = ScreenProjection.containsPoint((double)var1, (double)var2, (double)var3, (double)var4, (double)var5, 18.0);
      float var9 = Math.max(var8 ? 0.65F : 0.0F, var7);
      int var10 = ColorUtils.lerpRgbaVector(
         WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_STATE), WindowThemePalette.getColor(ThemeColorRole.ACTIVE_STATE), var9
      );
      int var11 = ColorUtils.lerpRgbaVector(
         WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT), WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT), Math.max(var8 ? 0.8F : 0.0F, var7)
      );
      GuiRenderContext.drawRoundedRect(var3, var4, var5, 18.0F, 4.0F, var10);
      float var12 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var6, 9);
      GuiRenderContext.drawText(SdfFonts.medium(), var6, var3 + (var5 - var12) / 2.0F, var4 + 4.0F, 9, var11);
   }

   private boolean П(float var1, float var2) {
      return ScreenProjection.containsPoint((double)var1, (double)var2, (double)this.юТ(), (double)this.юЗ(), 150.0, (double)(this.юн() + 25.0F));
   }

   private void аю(float var1) {
      this.сЮ = 1.0F - Math.clamp((var1 - this.юТ() - 6.0F) / 138.0F, 0.0F, 1.0F);
      this.ДИ();
   }

   private float юн() {
      return ((ColorSetting)super.setting).allowsAlpha() ? 114.0F : 103.0F;
   }

   private void До() {
      String var1 = GLFW.glfwGetClipboardString(Minecraft.getInstance().getWindow().handle());
      Integer var2 = this.method_39(var1);
      if (var2 != null) {
         ((ColorSetting)super.setting).setValue(var2);
         this.Дl();
         this.съ = var2;
         this.н.reset(1.0F);
         this.у.reset(1.0F);
         this.field_31.reset(0.88F);
      }
   }

   @Override
   public boolean handleOverlayClick(float mouseX, float mouseY, int button) {
      if (!this.Н0) {
         return false;
      } else if (!this.П(mouseX, mouseY)) {
         this.resetInteraction();
         return true;
      } else if (button != 0) {
         return true;
      } else {
         float var4 = this.юТ();
         float var5 = this.юЗ();
         this.Ну = false;
         this.НI = false;
         this.Ны = false;
         if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(var4 + 6.0F), (double)(var5 + 6.0F), 138.0, 80.0)) {
            this.Ну = true;
            this.Э(mouseX, mouseY);
         } else if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(var4 + 6.0F), (double)(var5 + 92.0F), 138.0, 6.0)) {
            this.НI = true;
            this.аа(mouseX);
         } else if (((ColorSetting)super.setting).allowsAlpha()
            && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(var4 + 6.0F), (double)(var5 + 103.0F), 138.0, 6.0)) {
            this.Ны = true;
            this.аю(mouseX);
         } else if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(var4 + 6.0F), (double)(var5 + this.юн()), 66.0, 18.0)) {
            this.Дь();
         } else if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(var4 + 78.0F), (double)(var5 + this.юн()), 66.0, 18.0)) {
            this.До();
         }

         return true;
      }
   }

   private void Дl() {
      Color var1 = new Color(((ColorSetting)super.setting).getValue(), true);
      float[] var2 = Color.RGBtoHSB(var1.getRed(), var1.getGreen(), var1.getBlue(), null);
      this.сЭ = var2[0];
      this.сЙ = var2[1];
      this.сФ = var2[2];
      this.сЮ = ((ColorSetting)super.setting).allowsAlpha() ? (float)var1.getAlpha() / 255.0F : 1.0F;
   }

   public boolean 弟(float var1, float var2) {
      return ScreenProjection.containsPoint((double)var1, (double)var2, (double)(this.x + this.width - 16.0F), (double)(this.y + 1.0F), 16.0, 16.0);
   }

   @Override
   public void mouseReleased(float mouseX, float mouseY, int button) {
      if (this.Ну || this.НI || this.Ны) {
         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SLIDER_RELEASE);
      }

      if (button == 0) {
         this.Ну = false;
         this.НI = false;
         this.Ны = false;
      }
   }

   @Override
   public void keyPressed(int keyCode) {
      if (this.Н0 && this.method_39_6c()) {
         if (keyCode == 67) {
            this.Дь();
         } else if (keyCode == 86) {
            this.До();
         }
      }
   }

   private void Дь() {
      Color var1 = new Color(((ColorSetting)super.setting).getValue(), true);
      String var2 = ((ColorSetting)super.setting).allowsAlpha()
         ? String.format(шР, var1.getRed(), var1.getGreen(), var1.getBlue(), var1.getAlpha())
         : String.format(шз, var1.getRed(), var1.getGreen(), var1.getBlue());
      GLFW.glfwSetClipboardString(Minecraft.getInstance().getWindow().handle(), var2);
      this.field_30.reset(1.0F);
   }

   public static boolean ю(String var0, int var1, int var2) {
      return activePicker != null && activePicker.Н0;
   }

   @Override
   public void renderOverlay(float mouseX, float mouseY, float delta) {
      this.衣.update(this.Н0 ? 1.0F : 0.0F);
      float var4 = this.衣.getValue();
      if (!(var4 <= 0.01F)) {
         this.сЖ = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(this.сЖ * var4);
         if (this.Ну) {
            this.Э(mouseX, mouseY);
         }

         if (this.НI) {
            this.аа(mouseX);
         }

         if (this.Ны) {
            this.аю(mouseX);
         }

         this.I.update(this.Ну ? 1.0F : 0.0F);
         this.ы.update(this.НI ? 1.0F : 0.0F);
         this.ш.update(this.Ны ? 1.0F : 0.0F);
         float var5 = this.юТ();
         float var6 = this.юЗ() - 10.0F * (1.0F - var4);
         float var7 = var6 + this.юн();
         float var8 = this.юн() + 25.0F;
         int var9 = 0xFF000000 | Color.HSBtoRGB(this.сЭ, 1.0F, 1.0F) & 16777215;
         int var10 = ((ColorSetting)super.setting).getValue() | 0xFF000000;
         GuiRenderContext.drawShadow(var5, var6, 150.0F, var8, 16.0F, ColorUtils.withOpacity(var10, 0.3F * var4));
         GuiRenderContext.drawRoundedRect(var5, var6, 150.0F, var8, 6.0F, WindowThemePalette.getColor(ThemeColorRole.BACKGROUND));
         GuiRenderContext.drawOutline(
            var5, var6, 150.0F, var8, 1.0F, 6.0F, ColorUtils.lerpRgbaVector(WindowThemePalette.getColor(ThemeColorRole.OUTLINE), var10, 0.35F)
         );
         GuiRenderContext.drawRoundedRect(var5 + 6.0F, var6 + 6.0F, 138.0F, 80.0F, 3.0F, new Vector4i(-16777216, -1, -16777216, var9));
         float var11 = 6.0F + this.ы.getValue() * 2.0F;
         GuiRenderContext.drawTexture(
            var5 + 6.0F,
            var6 + 92.0F - (var11 - 6.0F) / 2.0F,
            138.0F,
            var11,
            new Vector4f(0.0F),
            ColorUtils.packArgb(255, 255, 255, 255.0),
            ResourceIdentifiers.image(ы必)
         );
         if (((ColorSetting)super.setting).allowsAlpha()) {
            int var12 = ((ColorSetting)super.setting).getValue() & 16777215;
            float var13 = 6.0F + this.ш.getValue() * 2.0F;
            GuiRenderContext.drawRoundedRect(var5 + 6.0F, var6 + 103.0F - (var13 - 6.0F) / 2.0F, 138.0F, var13, 2.0F, new Vector4i(var10, var10, var12, var12));
         }

         float var22 = var5 + 6.0F + this.сЙ * 138.0F;
         float var23 = var6 + 6.0F + (1.0F - this.сФ) * 80.0F;
         float var14 = 12.0F + this.I.getValue() * 4.0F;
         float var15 = var14 / 2.0F;
         GuiRenderContext.drawShadow(var22 - var15, var23 - var15, var14, var14, 6.0F, ColorUtils.withOpacity(var10, 0.4F + 0.3F * this.I.getValue()));
         GuiRenderContext.drawRoundedRect(var22 - var15 + 2.0F, var23 - var15 + 2.0F, var14 - 4.0F, var14 - 4.0F, var15 - 2.0F, var10);
         GuiRenderContext.drawOutline(var22 - var15, var23 - var15, var14, var14, 1.5F, var15 - 1.0F, -1);
         float var16 = var5 + 6.0F + this.сЭ * 138.0F;
         float var17 = 3.0F + this.ы.getValue() * 2.0F;
         float var18 = 10.0F + this.ы.getValue() * 2.0F;
         if (this.ы.getValue() > 0.01F) {
            GuiRenderContext.drawShadow(
               var16 - var17 / 2.0F, var6 + 90.0F - this.ы.getValue(), var17, var18, 5.0F, ColorUtils.withOpacity(var9, 0.6F * this.ы.getValue())
            );
         }

         GuiRenderContext.drawRoundedRect(var16 - var17 / 2.0F, var6 + 90.0F - this.ы.getValue(), var17, var18, var17 / 2.0F, -1);
         if (((ColorSetting)super.setting).allowsAlpha()) {
            float var19 = var5 + 6.0F + (1.0F - this.сЮ) * 138.0F;
            float var20 = 3.0F + this.ш.getValue() * 2.0F;
            float var21 = 10.0F + this.ш.getValue() * 2.0F;
            if (this.ш.getValue() > 0.01F) {
               GuiRenderContext.drawShadow(
                  var19 - var20 / 2.0F, var6 + 101.0F - this.ш.getValue(), var20, var21, 5.0F, ColorUtils.withOpacity(var10, 0.6F * this.ш.getValue())
               );
            }

            GuiRenderContext.drawRoundedRect(var19 - var20 / 2.0F, var6 + 101.0F - this.ш.getValue(), var20, var21, var20 / 2.0F, -1);
         }

         this.ю(mouseX, mouseY, var5 + 6.0F, var7, 66.0F, Localization.translate(ы8), this.field_30.getValue());
         this.ю(mouseX, mouseY, var5 + 78.0F, var7, 66.0F, Localization.translate(ыь), this.у.getValue());
         GuiRenderContext.setOpacity(this.сЖ);
      }
   }

   public static boolean Й(int var0) {
      if (activePicker != null && activePicker.Н0) {
         activePicker.keyPressed(var0);
         return true;
      } else {
         return false;
      }
   }

   private Integer method_39(String var1) {
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1.trim().replace(шГ, "").replace(шт, "").toUpperCase(Locale.ROOT);
         if (var2.startsWith(шА)) {
            String var9 = var2.substring(2);
            if (!var9.matches(шг)) {
               return null;
            } else {
               int var11 = (int)Long.parseLong(var9, 16);
               return ((ColorSetting)super.setting).allowsAlpha() ? var11 : 0xFF000000 | var11 & 16777215;
            }
         } else {
            if (var2.startsWith(шЙ)) {
               var2 = var2.substring(1);
            }

            if (!var2.matches(шФ)) {
               return null;
            } else if (var2.length() == 6) {
               int var8 = Integer.parseInt(var2, 16);
               int var10 = ((ColorSetting)super.setting).allowsAlpha() ? ((ColorSetting)super.setting).getValue() >>> 24 & 0xFF : 255;
               return var10 << 24 | var8;
            } else {
               int var3 = Integer.parseInt(var2.substring(0, 2), 16);
               int var4 = Integer.parseInt(var2.substring(2, 4), 16);
               int var5 = Integer.parseInt(var2.substring(4, 6), 16);
               int var6 = Integer.parseInt(var2.substring(6, 8), 16);
               int var7 = ((ColorSetting)super.setting).allowsAlpha() ? var6 : 255;
               return var7 << 24 | var3 << 16 | var4 << 8 | var5;
            }
         }
      }
   }

   @Override
   public void resetInteraction() {
      this.Н0 = false;
      if (activePicker == this) {
         activePicker = null;
      }

      this.Ну = false;
      this.НI = false;
      this.Ны = false;
   }
}
