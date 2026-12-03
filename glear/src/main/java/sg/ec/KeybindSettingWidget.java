package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;

public class KeybindSettingWidget extends SettingsWidget<KeybindSetting> {
   private boolean ПO;
   private final Module module;
   private final TimedAnimation Еь = new TimedAnimation(0.0F, 6.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation Еи = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation Ее = new TimedAnimation(1.0F, 4.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation ЕМ = new TimedAnimation(0.0F, 3.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation Еч = new TimedAnimation(1.0F, 2.5F, DoubleEasings.CUBIC_OUT);
   private static final float field_36_429 = 60.0F;
   private static final float field_36_430 = 6.0F;
   private static final float field_36_441 = 10.0F;
   private static final float field_36_445 = 4.0F;
   private static final float field_36_5fc5 = 3.0F;
   private static final float field_36_41f = 2.5F;
   private static final float field_36_444 = 72.0F;
   private static final float field_36_43b = 38.0F;
   private static final String field_36_414 = new String("key");
   private static final float field_36_428 = 26.0F;
   private static final double field_36_420 = 28.0;
   private static final float field_36_437 = 13.0F;
   private static final float field_36_440 = 26.0F;
   private static final float field_36_413 = 28.0F;
   private static final float field_36_442 = 10.0F;
   private static final double field_36_410 = 5.0;
   private static final float field_36_433 = 0.1F;
   private static final float field_36_416 = 0.4F;
   private static final double field_36_42d = 255.0;
   private static final float field_36_419 = 26.0F;
   private static final float field_36_424 = 28.0F;
   private static final float field_36_42e = 10.0F;
   private static final String field_36_44a = new String("@");
   private static final float field_36_41b = 9.0F;
   private static final float field_36_4f = 33.0F;
   private static final float field_36_422 = 38.0F;
   private static final float field_36_427 = 12.0F;
   private static final float field_36_432 = 27.0F;
   private static final float field_36_436 = 33.0F;
   private static final String field_36_449 = new String("type");
   private static final float field_36_37 = 54.0F;
   private static final float field_36_6c = 26.0F;
   private static final double field_36_43e = 54.0;
   private static final double field_36_42a = 28.0;
   private static final float field_36_439 = 6.0F;
   private static final float field_36_42f = 40.0F;
   private static final float field_36_426 = 11.0F;
   private static final float field_36_34 = 60.0F;
   private static final String field_36_44f = new String("...");
   private static final float field_36_35 = 72.0F;
   private static final float field_36_44d = 38.0F;
   private static final float field_36_32 = 54.0F;
   private static final float field_36_36 = 26.0F;
   private static final double field_36_38 = 54.0;
   private static final double field_36_44e = 28.0;
   private static final float field_36_43c = 26.0F;
   private static final double field_36_44c = 28.0;
   private static final float field_36_438 = 0.72F;
   private static final float field_36_435 = 0.9F;
   private static final float field_36_41c = 0.7F;
   private static final long field_36_447 = 280L;
   private static final long field_36_43f = 3L;
   private static final String field_36_42b = new String(".");
   private static final String field_36_8bf6 = new String("...");
   private static final String field_36_411 = new String("None");
   private static final String field_36_897f = new String("SPACE");
   private static final String field_36_41a = new String("L-SHIFT");
   private static final String field_36_5f1f = new String("R-SHIFT");
   private static final String field_36_41e = new String("L-CTRL");
   private static final String field_36_412 = new String("R-CTRL");
   private static final String field_36_42c = new String("L-ALT");
   private static final String field_36_423 = new String("R-ALT");
   private static final String field_36_431 = new String("ENTER");
   private static final String field_36_421 = new String("TAB");
   private static final String field_36_434 = new String("CAPS");
   private static final String field_36_418 = new String("UP");
   private static final String field_36_39 = new String("DOWN");
   private static final String field_36_43a = new String("LEFT");
   private static final String field_36_33 = new String("RIGHT");
   private static final String field_36_8863 = new String("HOME");
   private static final String field_36_425 = new String("END");
   private static final String field_36_31 = new String("INSERT");
   private static final String field_36_43d = new String("PAGE UP");
   private static final String field_36_5f = new String("PAGE DOWN");

   @Override
   public void keyPressed(int keyCode) {
      if (this.ПO) {
         if (keyCode == 256) {
            this.ПO = false;
            this.Ее.reset(0.9F);
         } else if (keyCode != 261 && keyCode != 259) {
            this.setting.setValue(Integer.valueOf(keyCode));
            this.ПO = false;
            this.Чп();
            KeybindConflicts.notifyConflict(keyCode);
            this.ЧС();
         } else {
            this.setting.setValue(Integer.valueOf(-1));
            this.ПO = false;
            this.Чп();
            this.ЧС();
         }
      }
   }

   public KeybindSettingWidget(KeybindSetting var1, Module module) {
      super(var1, 60.0F);
      this.module = module;
   }

   private void Чп() {
      ClientSoundsModule.playUiSound(this.setting.getValue() < 0 ? ClientSoundsModule.UiSound.BIND_RESET : ClientSoundsModule.UiSound.BIND_SET);
      this.ЕМ.reset(1.0F);
      this.Еч.reset(0.0F);
      this.Ее.reset(0.7F);
   }

   private String И5() {
      int var1 = (int)(System.currentTimeMillis() / 280L % 3L) + 1;
      return field_36_42b.repeat(var1);
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      String var4 = this.ПO ? field_36_44f : this.я(this.setting.getValue());
      float var5 = Math.max(72.0F, GuiRenderContext.getTextWidth(SdfFonts.medium(), var4, 12) + 38.0F);
      float var6 = Math.min(Math.max(1.0F, this.width - (float)(this.module == null ? 0 : 58)), this.Еи.getValue() <= 0.0F ? var5 : this.Еи.getValue());
      if (this.ПO) {
         if (button != 0) {
            this.setting.setValue(Integer.valueOf(button));
            this.ПO = false;
            this.Чп();
            KeybindConflicts.notifyConflict(button);
            this.ЧС();
         }
      } else if (this.module != null
         && button == 0
         && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(this.x + this.width - 54.0F), (double)(this.y + 26.0F), 54.0, 28.0)) {
         this.module.getKeyBinding().setMode(this.module.getKeyBinding().getMode() == KeyBindMode.HOLD ? KeyBindMode.TOGGLE : KeyBindMode.HOLD);
         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.MODE, 0.0F);
         this.ЧС();
      } else if (button == 0 && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)(this.y + 26.0F), (double)var6, 28.0)) {
         this.ПO = true;
         ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BIND_START);
         this.Ее.reset(0.72F);
      }
   }

   @Override
   public void render(float mouseX, float mouseY, float delta) {
      this.Еь.update(this.ПO ? 1.0F : 0.0F);
      String var4 = this.ПO ? this.И5() : this.я(this.setting.getValue());
      float var5 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var4, 12);
      float var6 = Math.max(72.0F, var5 + 38.0F);
      if (this.Еи.getValue() <= 0.0F) {
         this.Еи.reset(var6);
      }

      this.Еи.update(var6);
      float var7 = Math.min(Math.max(1.0F, this.width - (float)(this.module == null ? 0 : 58)), this.Еи.getValue());
      int var8 = WindowThemePalette.getColor(ThemeColorRole.MAIN);
      int var9 = WindowThemePalette.getColor(ThemeColorRole.TEXT);
      int var10 = WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT);
      float var11 = this.animateHover(
         field_36_414, ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)(this.y + 26.0F), (double)var7, 28.0)
      );
      GuiRenderContext.drawText(SdfFonts.medium(), this.Щ(Localization.translate(this.setting.getName()), this.width, 13.0F), this.x, this.y + 1.0F, 13, var9);
      GuiRenderContext.drawRoundedRect(
         this.x, this.y + 26.0F, var7, 28.0F, 10.0F, ColorUtils.lerpRgbaVector(ColorUtils.packArgb(38, 38, 38, 5.0), ColorUtils.withOpacity(var8, 0.1F), var11)
      );
      int var12 = ColorUtils.lerpRgbaVector(WindowThemePalette.getColor(ThemeColorRole.OUTLINE), var8, Math.max(this.Еь.getValue(), var11 * 0.4F));
      if (!this.ПO && KeybindConflicts.hasConflictForSetting(this.setting.getValue(), this.setting)) {
         var12 = ColorUtils.packArgb(255, 78, 78, 255.0);
      }

      GuiRenderContext.drawOutline(this.x, this.y + 26.0F, var7, 28.0F, 1.0F, 10.0F, var12);
      GuiRenderContext.drawText(SdfFonts.icons(), field_36_44a, this.x + 9.0F, this.y + 33.0F, 12, var10);
      GuiRenderContext.drawText(SdfFonts.medium(), this.Щ(var4, Math.max(1.0F, var7 - 38.0F), 12.0F), this.x + 27.0F, this.y + 33.0F, 12, this.ПO ? var8 : var9);
      if (this.module != null) {
         String var13 = this.module.getKeyBinding().getMode().getLabel();
         float var14 = this.animateHover(
            field_36_449,
            ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(this.x + this.width - 54.0F), (double)(this.y + 26.0F), 54.0, 28.0)
         );
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            var13,
            this.x + this.width - 6.0F - GuiRenderContext.getTextWidth(SdfFonts.medium(), var13, 11),
            GuiRenderContext.getTextCenteredY(SdfFonts.medium(), var13, this.y + 40.0F, 11.0F),
            11,
            ColorUtils.lerpRgbaVector(var10, var8, var14)
         );
      }

      this.height = 60.0F;
   }

   private String я(int var1) {
      if (var1 == -1) {
         return field_36_411;
      } else if (var1 >= 0 && var1 <= 7) {
         return "MOUSE " + (var1 + 1);
      } else {
         return switch (var1) {
            case 32 -> field_36_897f;
            case 257 -> field_36_431;
            case 258 -> field_36_421;
            case 260 -> field_36_31;
            case 262 -> field_36_33;
            case 263 -> field_36_43a;
            case 264 -> field_36_39;
            case 265 -> field_36_418;
            case 266 -> field_36_43d;
            case 267 -> field_36_5f;
            case 268 -> field_36_8863;
            case 269 -> field_36_425;
            case 280 -> field_36_434;
            case 340 -> field_36_41a;
            case 341 -> field_36_41e;
            case 342 -> field_36_42c;
            case 344 -> field_36_5f1f;
            case 345 -> field_36_412;
            case 346 -> field_36_423;
            default -> {
               String var2 = KeyDisplayNames.getLabel(var1);
               yield !var2.isEmpty() ? var2.toUpperCase(Locale.ROOT) : "KEY " + var1;
            }
         };
      }
   }

   @Override
   public void tickAnimations() {
   }

   @Override
   public boolean isBindingKey() {
      return this.ПO;
   }

   private String Щ(String var1, float var2, float var3) {
      if (var1 != null && !var1.isEmpty()) {
         if (GuiRenderContext.getTextWidth(SdfFonts.medium(), var1, (int)var3) <= var2) {
            return var1;
         } else {
            String var4 = field_36_8bf6;
            float var5 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var4, (int)var3);
            if (var5 >= var2) {
               return var4;
            } else {
               int var6 = var1.length();

               while (var6 > 0) {
                  var6 = var1.offsetByCodePoints(var6, -1);
                  String var7 = var1.substring(0, var6) + var4;
                  if (GuiRenderContext.getTextWidth(SdfFonts.medium(), var7, (int)var3) <= var2) {
                     return var7;
                  }
               }

               return var4;
            }
         }
      } else {
         return "";
      }
   }

   public KeybindSettingWidget(KeybindSetting var1) {
      this(var1, null);
   }

   private void ЧС() {
      DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
   }
}
