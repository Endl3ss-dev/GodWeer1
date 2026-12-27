package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;

public class ModuleBindingPopup extends ModuleGuiComponent {
   private final Module module;
   private final SmoothAnimation openAnimation = new SmoothAnimation();
   private final TimedAnimation р = new TimedAnimation(0.0F, 6.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation Г = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation т = new TimedAnimation(1.0F, 4.0F, DoubleEasings.ELASTIC_OUT);
   private final TimedAnimation А = new TimedAnimation(0.0F, 3.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation г = new TimedAnimation(1.0F, 2.5F, DoubleEasings.CUBIC_OUT);
   private boolean open = true;
   private boolean capturingKey = false;
   private static final float сАI = 6.0F;
   private static final float сАы = 10.0F;
   private static final float сАш = 4.0F;
   private static final float сАц = 3.0F;
   private static final float сгЕ = 2.5F;
   private static final float сгЗ = 0.3F;
   private static final float сгН = 1.25F;
   private static final float сгЩ = 4.0F;
   private static final float сга = 24.0F;
   private static final float сгс = 16.0F;
   private static final float сгх = 16.0F;
   private static final double сг必 = 255.0;
   private static final float сгП = 16.0F;
   private static final float сгф = 0.5F;
   private static final float сгл = 16.0F;
   private static final double сгД = 240.0;
   private static final double сгШ = 0.5;
   private static final double сгР = 0.5;
   private static final String сгз = new String("...");
   private static final float сгр = 28.0F;
   private static final float сгГ = 12.0F;
   private static final float сгт = 10.0F;
   private static final float сгА = 40.0F;
   private static final float сгг = 14.0F;
   private static final float сгЖ = 12.0F;
   private static final float сгЭ = 12.0F;
   private static final float сгЙ = 10.0F;
   private static final float сгФ = 40.0F;
   private static final float сгЮ = 74.0F;
   private static final String сгъ = new String("*");
   private static final float сгЛ = 12.0F;
   private static final String сгO = new String("*");
   private static final float сгТ = 10.0F;
   private static final float сгЧ = 13.0F;
   private static final String сгв = new String("Key");
   private static final float сгж = 30.0F;
   private static final float сгщ = 3.0F;
   private static final String сг7 = new String("@");
   private static final float сгl = 12.0F;
   private static final String сго = new String("@");
   private static final float сгЪ = 10.0F;
   private static final float сгй = 13.0F;
   private static final String сгЯ = new String("Mode");
   private static final float сгЦ = 30.0F;
   private static final float сг4 = 3.0F;
   private static final float сгя = 6.0F;
   private static final float сг5 = 0.5F;
   private static final float сгэ = 0.6F;
   private static final float сг2 = 20.0F;
   private static final float сг6 = 1.2F;
   private static final float сг8 = 5.0F;
   private static final float сгю = 0.4F;
   private static final float сгм = 0.35F;
   private static final float сгь = 0.4F;
   private static final float сги = 0.7F;
   private static final float сге = 0.01F;
   private static final float сгМ = 10.0F;
   private static final double сгч = 255.0;
   private static final float сгп = 0.45F;
   private static final float сгЫ = 0.01F;
   private static final float сг诶 = 0.25F;
   private static final float сгБ = 0.45F;
   private static final float сг西 = 5.0F;
   private static final float сгК = 1.5F;
   private static final float сг弟 = 0.7F;
   private static final float сгО = 0.01F;
   private static final double сгВ = 255.0;
   private static final float сгЬ = 0.6F;
   private static final float сгУ = 10.0F;
   private static final float сгб = 16.0F;
   private static final float сгС = 180.0F;
   private static final float сгд = 75.0F;
   private static final float сгИ = 255.0F;
   private static final float сг9 = 0.8F;
   private static final float сгк = 3.0F;
   private static final float сг3 = 20.0F;
   private static final float сг衣 = 5.0F;
   private static final float сгХ = 0.5F;
   private static final float сг1 = 3.0F;
   private static final float сгн = 10.0F;
   private static final float сг_ = 66.0F;
   private static final float сг0 = 20.0F;
   private static final float сгу = 6.0F;
   private static final float сгI = 12.0F;
   private static final double сгы = 26.0;
   private static final float сгш = 6.0F;
   private static final float сгц = 12.0F;
   private static final float сЖЕ = 26.0F;
   private static final float сЖЗ = 7.0F;
   private static final double сЖН = 255.0;
   private static final String сЖЩ = new String("\ue138");
   private static final float сЖа = 12.0F;
   private static final String сЖс = new String("\ue138");
   private static final float сЖх = 13.0F;
   private static final float сЖ必 = 13.0F;
   private static final String сЖП = new String("Удалить");
   private static final float сЖф = 30.0F;
   private static final float сЖл = 6.0F;
   private static final String сЖД = new String("...");
   private static final float сЖШ = 28.0F;
   private static final float сЖР = 12.0F;
   private static final float сЖз = 12.0F;
   private static final float сЖр = 10.0F;
   private static final float сЖГ = 40.0F;
   private static final float сЖт = 14.0F;
   private static final float сЖА = 12.0F;
   private static final float сЖг = 40.0F;
   private static final float сЖЖ = 74.0F;
   private static final double сЖЭ = 20.0;
   private static final float сЖЙ = 0.72F;
   private static final double сЖФ = 20.0;
   private static final float сЖЮ = 6.0F;
   private static final float сЖъ = 12.0F;
   private static final double сЖЛ = 26.0;
   private static final float сЖO = 0.9F;
   private static final float сЖТ = 0.7F;
   private static final long сЖЧ = 280L;
   private static final long сЖв = 3L;
   private static final String сЖж = new String(".");
   private static final String сЖщ = new String("None");
   private static final String сЖ7 = new String("SPACE");
   private static final String сЖl = new String("L-SHIFT");
   private static final String сЖо = new String("R-SHIFT");
   private static final String сЖЪ = new String("L-CTRL");
   private static final String сЖй = new String("R-CTRL");
   private static final String сЖЯ = new String("L-ALT");
   private static final String сЖЦ = new String("R-ALT");
   private static final String сЖ4 = new String("ENTER");
   private static final String сЖя = new String("TAB");
   private static final String сЖ5 = new String("CAPS");
   private static final String сЖэ = new String("UP");
   private static final String сЖ2 = new String("DOWN");
   private static final String сЖ6 = new String("LEFT");
   private static final String сЖ8 = new String("RIGHT");
   private static final String сЖю = new String("HOME");
   private static final String сЖм = new String("END");
   private static final String сЖь = new String("INSERT");
   private static final String сЖи = new String("PAGE UP");
   private static final String сЖе = new String("PAGE DOWN");

   @Override
   public void keyPressed(int keyCode) {
      if (this.capturingKey) {
         if (keyCode == 256) {
            this.capturingKey = false;
            this.т.reset(0.9F);
            return;
         }

         if (keyCode == 261 || keyCode == 259) {
            this.module.getKeyBinding().setKeyCode(-1);
            this.capturingKey = false;
            this.playBindingFeedback();
            this.saveConfig();
            return;
         }

         this.module.getKeyBinding().setKeyCode(keyCode);
         this.capturingKey = false;
         this.playBindingFeedback();
         KeybindConflicts.notifyConflict(keyCode);
         this.saveConfig();
      }
   }

   private void saveConfig() {
      DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
   }

   public Module getModule() {
      return this.module;
   }

   private String getCaptureIndicator() {
      int dotCount = (int)(System.currentTimeMillis() / 280L % 3L) + 1;
      return сЖж.repeat(dotCount);
   }

   @Override
   public void render(float mouseX, float mouseY, float delta) {
      this.openAnimation.configure(0.0F, 1.0F, 0.3F, FloatEasings.LINEAR, delta);
      this.р.update(this.capturingKey ? 1.0F : 0.0F);
      this.т.update(1.0F);
      this.А.update(0.0F);
      this.г.update(1.0F);
      float var4 = Math.max(1.0F, 1.25F * (1.0F - this.openAnimation.getEasedValue() / 4.0F));
      float var5 = GuiRenderContext.getOpacity();
      GuiRenderContext.setOpacity(var5 * this.openAnimation.getEasedValue());
      ScreenProjection.scaleAroundRect(this.x, this.y, this.width, this.height, var4);
      GuiRenderContext.drawShadow(this.x, this.y, this.width, this.height, 24.0F, WindowThemePalette.getColor(ThemeColorRole.SHADOW));
      GuiRenderContext.drawBlur(this.x, this.y, this.width, this.height, 16.0F, 16.0F, ColorUtils.packArgb(255, 255, 255, 255.0));
      GuiRenderContext.drawRoundedRect(
         this.x, this.y, this.width, this.height, 16.0F, ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.BACKGROUND), 0.5F)
      );
      GuiRenderContext.drawOutline(this.x, this.y, this.width, this.height, 1.0F, 16.0F, WindowThemePalette.getColor(ThemeColorRole.OUTLINE));
      float var6 = this.р.getValue();
      float var7 = (float)(Math.sin((double)System.currentTimeMillis() / 240.0) * 0.5 + 0.5);
      String var8 = this.capturingKey ? this.getCaptureIndicator() : this.getKeyLabel();
      String var9 = this.module.getKeyBinding().getMode().getLabel();
      float var10 = GuiRenderContext.getTextWidth(SdfFonts.medium(), this.capturingKey ? сгз : var8, 12);
      float var11 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var9, 12);
      float var12 = Math.max(28.0F, var10 + 12.0F) + var6 * 10.0F;
      if (this.Г.getValue() <= 0.0F) {
         this.Г.reset(var12);
      }

      this.Г.update(var12);
      float var13 = this.Г.getValue();
      float var14 = Math.max(40.0F, var11 + 14.0F);
      float var15 = this.x + this.width - 12.0F - var13;
      float var16 = this.x + this.width - var14 - 12.0F;
      float var17 = this.y + 10.0F;
      float var18 = this.y + 40.0F;
      float var19 = this.y + 74.0F;
      int var20 = WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT);
      int var21 = WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT);
      GuiRenderContext.drawText(
         SdfFonts.icons(), сгъ, this.x + 12.0F, GuiRenderContext.getTextCenteredY(SdfFonts.icons(), сгO, var17 + 10.0F, 13.0F), 13, var20
      );
      GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(сгв), this.x + 30.0F, var17 + 3.0F, 12, var21);
      GuiRenderContext.drawText(
         SdfFonts.icons(), сг7, this.x + 12.0F, GuiRenderContext.getTextCenteredY(SdfFonts.icons(), сго, var18 + 10.0F, 13.0F), 13, var20
      );
      GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(сгЯ), this.x + 30.0F, var18 + 3.0F, 12, var21);
      float var22 = (this.т.getValue() - 1.0F) * 6.0F + var6 * (0.5F + var7);
      float var23 = var15 - var22 * 2.0F;
      float var24 = var17 - var22 * 0.6F;
      float var25 = var13 + var22 * 2.0F;
      float var26 = 20.0F + var22 * 1.2F;
      float var27 = 5.0F + var22 * 0.4F;
      int var28 = WindowThemePalette.getColor(ThemeColorRole.MAIN);
      int var29 = WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT);
      float var30 = Math.max(var6 * (0.35F + 0.4F * var7), this.А.getValue() * 0.7F);
      if (var30 > 0.01F) {
         GuiRenderContext.drawShadow(var23, var24, var25, var26, 10.0F, ColorUtils.withOpacity(var28, var30));
      }

      int var31 = ColorUtils.lerpRgbaVector(WindowThemePalette.getColor(ThemeColorRole.BACKGROUND), var28, var6);
      if (!this.capturingKey && KeybindConflicts.hasConflictForModule(this.module.getKeyBinding().getKeyCode(), this.module)) {
         var31 = ColorUtils.lerpRgbaVector(var31, ColorUtils.packArgb(255, 78, 78, 255.0), 0.45F);
      }

      GuiRenderContext.drawRoundedRect(var23, var24, var25, var26, var27, var31);
      if (var6 > 0.01F) {
         GuiRenderContext.drawOutline(var23, var24, var25, var26, 1.0F, var27, ColorUtils.withOpacity(var29, (0.25F + 0.45F * var7) * var6));
      }

      float var32 = this.г.getValue();
      if (var32 < 1.0F) {
         float var33 = 2.0F + var32 * 5.0F;
         GuiRenderContext.drawOutline(
            var23 - var33, var24 - var33, var25 + var33 * 2.0F, var26 + var33 * 2.0F, 1.5F, var27 + var33, ColorUtils.withOpacity(var28, (1.0F - var32) * 0.7F)
         );
      }

      float var39 = this.А.getValue();
      if (var39 > 0.01F) {
         GuiRenderContext.drawRoundedRect(var23, var24, var25, var26, var27, ColorUtils.withOpacity(ColorUtils.packArgb(255, 255, 255, 255.0), var39 * 0.6F));
      }

      float var34 = Math.clamp((var13 - var10) / 10.0F, 0.0F, 1.0F);
      float var35 = Math.min(var15 + var13 / 2.0F - var10 / 2.0F, this.x + this.width - 16.0F - var10);
      int var36 = this.capturingKey
         ? ColorUtils.packArgb(255, 255, 255, (double)((int)((180.0F + 75.0F * var7) * var34)))
         : ColorUtils.withOpacity(var29, WindowThemePalette.getAlpha(ThemeColorRole.ACTIVE_TEXT) / 255.0F * 0.8F * var34);
      GuiRenderContext.drawText(SdfFonts.medium(), var8, var35, var17 + 3.0F, 12, var36);
      GuiRenderContext.drawRoundedRect(var16, var18, var14, 20.0F, 5.0F, WindowThemePalette.getColor(ThemeColorRole.SELECTED));
      GuiRenderContext.drawText(
         SdfFonts.medium(), var9, var16 + (var14 - var11) * 0.5F, var18 + 3.0F, 12, WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT)
      );
      GuiRenderContext.drawRoundedRect(this.x + 10.0F, this.y + 66.0F, this.width - 20.0F, 1.0F, 0.0F, WindowThemePalette.getColor(ThemeColorRole.OUTLINE));
      boolean var37 = ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(this.x + 6.0F), (double)var19, (double)(this.width - 12.0F), 26.0);
      if (var37) {
         GuiRenderContext.drawRoundedRect(this.x + 6.0F, var19, this.width - 12.0F, 26.0F, 7.0F, WindowThemePalette.getColor(ThemeColorRole.SELECTED));
      }

      int var38 = ColorUtils.packArgb(255, 92, 92, 255.0);
      GuiRenderContext.drawText(
         SdfFonts.icons(), сЖЩ, this.x + 12.0F, GuiRenderContext.getTextCenteredY(SdfFonts.icons(), сЖс, var19 + 13.0F, 13.0F), 13, var38
      );
      GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(сЖП), this.x + 30.0F, var19 + 6.0F, 12, var38);
      ScreenProjection.unscaleAroundRect(this.x, this.y, this.width, this.height, var4);
      GuiRenderContext.setOpacity(var5);
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      String var4 = this.capturingKey ? сЖД : this.getKeyLabel();
      float var5 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var4, 12);
      float var6 = Math.max(this.Г.getValue(), Math.max(28.0F, var5 + 12.0F));
      float var7 = this.x + this.width - 12.0F - var6;
      float var8 = this.y + 10.0F;
      if (this.capturingKey) {
         if (button != 0) {
            this.module.getKeyBinding().setKeyCode(button);
            this.capturingKey = false;
            this.playBindingFeedback();
            KeybindConflicts.notifyConflict(button);
            this.saveConfig();
         }
      } else {
         String var9 = this.module.getKeyBinding().getMode().getLabel();
         float var10 = Math.max(40.0F, GuiRenderContext.getTextWidth(SdfFonts.medium(), var9, 12) + 14.0F);
         float var11 = this.x + this.width - var10 - 12.0F;
         float var12 = this.y + 40.0F;
         float var13 = this.y + 74.0F;
         if (button == 0 && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)var7, (double)var8, (double)var6, 20.0)) {
            this.capturingKey = true;
            ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BIND_START);
            this.т.reset(0.72F);
         } else if (button == 0 && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)var11, (double)var12, (double)var10, 20.0)) {
            KeyBindMode mode = this.module.getKeyBinding().getMode() == KeyBindMode.TOGGLE ? KeyBindMode.HOLD : KeyBindMode.TOGGLE;
            this.module.getKeyBinding().setMode(mode);
            ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.MODE);
            this.saveConfig();
         } else if (button == 0
            && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(this.x + 6.0F), (double)var13, (double)(this.width - 12.0F), 26.0)) {
            this.module.getKeyBinding().setKeyCode(-1);
            this.capturingKey = false;
            this.playBindingFeedback();
            this.saveConfig();
         }
      }
   }

   private void playBindingFeedback() {
      ClientSoundsModule.playUiSound(this.module.getKeyBinding().getKeyCode() < 0 ? ClientSoundsModule.UiSound.BIND_RESET : ClientSoundsModule.UiSound.BIND_SET);
      this.А.reset(1.0F);
      this.г.reset(0.0F);
      this.т.reset(0.7F);
   }

   private String getKeyLabel() {
      int keyCode = this.module.getKeyBinding().getKeyCode();
      if (keyCode == -1) {
         return сЖщ;
      } else if (keyCode >= 0 && keyCode <= 7) {
         return "MOUSE " + (keyCode + 1);
      } else {
         return switch (keyCode) {
            case 32 -> сЖ7;
            case 257 -> сЖ4;
            case 258 -> сЖя;
            case 260 -> сЖь;
            case 262 -> сЖ8;
            case 263 -> сЖ6;
            case 264 -> сЖ2;
            case 265 -> сЖэ;
            case 266 -> сЖи;
            case 267 -> сЖе;
            case 268 -> сЖю;
            case 269 -> сЖм;
            case 280 -> сЖ5;
            case 340 -> сЖl;
            case 341 -> сЖЪ;
            case 342 -> сЖЯ;
            case 344 -> сЖо;
            case 345 -> сЖй;
            case 346 -> сЖЦ;
            default -> {
               String keyName = KeyDisplayNames.getLabel(keyCode);
               yield !keyName.isEmpty() ? keyName.toUpperCase(Locale.ROOT) : "KEY " + keyCode;
            }
         };
      }
   }

   @Override
   public void tick() {
      this.openAnimation.tick(this.open);
      if (!this.openAnimation.isVisible() && !this.open) {
         this.screen.getBinds().remove(this);
      }
   }

   public void close() {
      this.open = false;
   }

   public ModuleBindingPopup(Module module, float x, float y, float width, float height) {
      super(DimasikClient.getInstance().getGuiScreens().getModuleBrowser());
      this.module = module;
      this.x = x;
      this.y = y;
      this.width = width;
      this.height = height;
   }
}
