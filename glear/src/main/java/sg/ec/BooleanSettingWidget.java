package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;

public class BooleanSettingWidget extends SettingsWidget<BooleanSetting> {
   private final SmoothAnimation smoothAnimation = new SmoothAnimation();
   private boolean Пщ;
   private static final float ЗЫЯ = 26.0F;
   private static final float ЗЫЦ = 0.2F;
   private static final float ЗЫ4 = 30.0F;
   private static final float ЗЫя = 24.0F;
   private static final float ЗЫ5 = 8.0F;
   private static final float ЗЫэ = 4.0F;
   private static final float ЗЫ2 = 13.0F;
   private static final float ЗЫ6 = 8.0F;
   private static final float ЗЫ8 = 0.85F;
   private static final float ЗЫю = 6.0F;
   private static final float ЗЫм = 10.0F;
   private static final float ЗЫь = 5.0F;
   private static final float ЗЫи = 30.0F;
   private static final float ЗЫе = 18.0F;
   private static final float ЗЫМ = 9.0F;
   private static final String ЗЫч = new String("toggle");
   private static final float ЗЫп = 5.0F;
   private static final float ЗЫЫ = 30.0F;
   private static final float ЗЫ诶 = 18.0F;
   private static final float ЗЫБ = 9.0F;
   private static final float ЗЫ西 = 0.3F;
   private static final float ЗЫК = 4.0F;
   private static final float ЗЫ弟 = 14.0F;
   private static final float ЗЫО = 0.3F;
   private static final float ЗЫВ = 14.0F;
   private static final float ЗЫЬ = 0.25F;
   private static final float ЗЫУ = 26.0F;
   private static final float ЗЫб = 14.0F;
   private static final int ЗЫС = -4604471;
   private static final float ЗЫд = 2.1F;
   private static final float ЗЫИ = 26.0F;
   private static final float ЗЫ9 = 20.0F;
   private static final long ЗЫк = 280L;
   private static final long ЗЫ3 = 3L;
   private static final String ЗЫ衣 = new String(".");
   private static final String ЗЫХ = new String("...");
   private static final String ЗЫ1 = new String("-");
   private static final String ЗЫн = new String("SPC");
   private static final String ЗЫ_ = new String("LSH");
   private static final String ЗЫ0 = new String("RSH");
   private static final String ЗЫу = new String("LCT");
   private static final String ЗЫI = new String("RCT");
   private static final String ЗЫы = new String("LAL");
   private static final String ЗЫш = new String("RAL");
   private static final String ЗЫц = new String("ENT");
   private static final String З诶Е = new String("TAB");
   private static final String З诶З = new String("CAP");
   private static final String З诶Н = new String("UP");
   private static final String З诶Щ = new String("DN");
   private static final String З诶а = new String("LT");
   private static final String З诶с = new String("RT");
   private static final String З诶х = new String("DEL");
   private static final String З诶必 = new String("BS");

   @Override
   public void render(float mouseX, float mouseY, float delta) {
      this.smoothAnimation.configure(0.0F, 1.0F, 0.2F, FloatEasings.SINE_OUT, delta);
      int var4 = ColorUtils.lerpRgbaVector(
         WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT),
         WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT),
         this.smoothAnimation.getEasedValue()
      );
      float sx = this.x + this.width - 30.0F;
      String sxx = this.ОХ();
      float sxxx = sxx == null ? 0.0F : GuiRenderContext.getTextWidth(SdfFonts.medium(), sxx, 10);
      float sxxxx = Math.max(24.0F, sx - this.x - (sxx == null ? 0.0F : sxxx + 8.0F) - 4.0F);
      String sxxxxx = this.l(Localization.translate(this.setting.getName()), sxxxx, 13.0F);
      GuiRenderContext.drawText(SdfFonts.medium(), sxxxxx, this.x, this.y + 8.0F, 13, var4);
      if (sxx != null) {
         int sxxxxxx = KeybindConflicts.getBindingTextColor(
            this.setting.getBinding().getKeyCode(),
            this.Пщ,
            ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT), 0.85F),
            WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT),
            this.setting
         );
         GuiRenderContext.drawText(SdfFonts.medium(), sxx, sx - sxxx - 6.0F, this.y + 10.0F, 10, sxxxxxx);
      }

      float sxxxxxx = Math.clamp(this.smoothAnimation.getEasedValue(), 0.0F, 1.0F);
      int sxxxxxxx = ColorUtils.lerpRgbaVector(WindowThemePalette.getInactiveStateColor(), WindowThemePalette.getColor(ThemeColorRole.MAIN), sxxxxxx);
      GuiRenderContext.drawRoundedRect(sx, this.y + 5.0F, 30.0F, 18.0F, 9.0F, sxxxxxxx);
      float sxxxxxxxx = this.animateHover(
         ЗЫч, ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)this.y, (double)this.width, (double)this.height)
      );
      GuiRenderContext.drawOutline(
         sx, this.y + 5.0F, 30.0F, 18.0F, 1.0F, 9.0F, ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.MAIN), sxxxxxxxx * 0.3F)
      );
      float sxxxxxxxxx = 4.0F * sxxxxxx * (1.0F - sxxxxxx);
      float sxxxxxxxxxx = 14.0F * (1.0F + 0.3F * sxxxxxxxxx);
      float sxxxxxxxxxxx = 14.0F * (1.0F - 0.25F * sxxxxxxxxx);
      float sxxxxxxxxxxxx = sx + 2.0F + sxxxxxx * (26.0F - sxxxxxxxxxx);
      float sxxxxxxxxxxxxx = this.y + 14.0F - sxxxxxxxxxxx / 2.0F;
      int sxxxxxxxxxxxxxx = ColorUtils.lerpRgbaVector(-4604471, -1, sxxxxxx);
      GuiRenderContext.drawRoundedRect(sxxxxxxxxxxxx, sxxxxxxxxxxxxx, sxxxxxxxxxx, sxxxxxxxxxxx, sxxxxxxxxxxx / 2.1F, sxxxxxxxxxxxxxx);
      this.height = 26.0F;
   }

   private String ОР() {
      int var1 = (int)(System.currentTimeMillis() / 280L % 3L) + 1;
      return ЗЫ衣.repeat(var1);
   }

   @Override
   public boolean isBindingKey() {
      return this.Пщ;
   }

   private String ОХ() {
      if (this.Пщ) {
         return this.ОР();
      } else {
         int var1 = this.setting.getBinding().getKeyCode();
         return var1 < 0 ? null : this.ю(var1);
      }
   }

   private String l(String var1, float var2, float var3) {
      if (var1 != null && !var1.isEmpty()) {
         if (GuiRenderContext.getTextWidth(SdfFonts.medium(), var1, (int)var3) <= var2) {
            return var1;
         } else {
            String var4 = ЗЫХ;
            int var5 = var1.length();

            while (var5 > 0) {
               var5 = var1.offsetByCodePoints(var5, -1);
               String var6 = var1.substring(0, var5) + var4;
               if (GuiRenderContext.getTextWidth(SdfFonts.medium(), var6, (int)var3) <= var2) {
                  return var6;
               }
            }

            return var4;
         }
      } else {
         return "";
      }
   }

   @Override
   public void keyPressed(int keyCode) {
      if (this.Пщ) {
         if (keyCode == 256) {
            this.Пщ = false;
         } else if (keyCode != 261 && keyCode != 259) {
            this.method_36_442(keyCode);
         } else {
            this.method_36_442(-1);
         }
      }
   }

   @Override
   public boolean handleOverlayClick(float mouseX, float mouseY, int button) {
      if (!this.Пщ) {
         return false;
      } else {
         if (button != 0) {
            this.method_36_442(button);
         }

         return true;
      }
   }

   @Override
   public void resetInteraction() {
      this.Пщ = false;
   }

   private void method_36_442(int var1) {
      this.setting.getBinding().setKeyCode(var1);
      ClientSoundsModule.playUiSound(var1 < 0 ? ClientSoundsModule.UiSound.BIND_RESET : ClientSoundsModule.UiSound.BIND_SET);
      this.Пщ = false;
      KeybindConflicts.notifyConflict(var1);
      this.诶г();
   }

   @Override
   public void tickAnimations() {
      this.smoothAnimation.tick(this.setting.getValue());
   }

   private String ю(int var1) {
      if (var1 < 0) {
         return ЗЫ1;
      } else if (var1 >= 0 && var1 <= 7) {
         return "M" + (var1 + 1);
      } else {
         return switch (var1) {
            case 32 -> ЗЫн;
            case 257 -> ЗЫц;
            case 258 -> З诶Е;
            case 259 -> З诶必;
            case 261 -> З诶х;
            case 262 -> З诶с;
            case 263 -> З诶а;
            case 264 -> З诶Щ;
            case 265 -> З诶Н;
            case 280 -> З诶З;
            case 340 -> ЗЫ_;
            case 341 -> ЗЫу;
            case 342 -> ЗЫы;
            case 344 -> ЗЫ0;
            case 345 -> ЗЫI;
            case 346 -> ЗЫш;
            default -> {
               String var2 = KeyDisplayNames.getLabel(var1);
               yield var2.isEmpty() ? "K" + var1 : var2.toUpperCase(Locale.ROOT);
            }
         };
      }
   }

   public BooleanSettingWidget(BooleanSetting var1) {
      super(var1, 26.0F);
   }

   private void 诶г() {
      DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (this.Пщ) {
         if (button != 0) {
            this.method_36_442(button);
         }
      } else {
         boolean var4 = ScreenProjection.containsPoint(
            (double)mouseX, (double)mouseY, (double)this.x, (double)this.y, (double)this.width, (double)Math.max(this.height, 20.0F)
         );
         if (button == 0) {
            if (var4) {
               this.setting.setValue(Boolean.valueOf(!this.setting.getValue()));
               ClientSoundsModule.playUiSound(this.setting.getValue() ? ClientSoundsModule.UiSound.CHECKBOX_ON : ClientSoundsModule.UiSound.CHECKBOX_OFF);
               this.诶г();
            }
         } else if (button == 1 && var4) {
            this.Пщ = true;
            ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BIND_START);
         }
      }
   }
}
