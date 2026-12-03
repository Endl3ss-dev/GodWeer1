package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class MultiToggleSettingWidget extends SettingsWidget<MultiToggleSetting> {
   private static final int Ед = 5;
   private static final float Е_ = 0.0F;
   private static final float Е0 = 0.0F;
   private static final float Еу = 0.0F;
   private static final float ЕI = 0.0F;
   private static final float Еы = 0.0F;
   private final TimedAnimation ж = new TimedAnimation(0.0F, 9.0F);
   private final TimedAnimation щ = new TimedAnimation(0.0F, 14.0F, DoubleEasings.CUBIC_OUT);
   private final IdentityHashMap<SettingOption, TimedAnimation> field_417__IdentityHashMap_15b00a8 = new IdentityHashMap<>();
   private float Еш = 28.0F;
   private final Map<String, MultiToggleSettingWidget.TooltipState> г = new HashMap<>();
   private boolean Е必;
   private SettingOption settingOption;
   private float Ец;
   private float ЗЕ;
   private boolean ЕП;
   private float ЗЗ;
   private static final float сщФ = 34.0F;
   private static final float сщЮ = 9.0F;
   private static final float сщъ = 14.0F;
   private static final float сщЛ = 28.0F;
   private static final float сщO = 0.98F;
   private static final float сщТ = 20.0F;
   private static final float сщЧ = 20.0F;
   private static final float сщв = 24.0F;
   private static final float сщж = 4.0F;
   private static final float сщщ = 20.0F;
   private static final float сщ7 = 28.0F;
   private static final float сщl = 20.0F;
   private static final float сщо = 16.0F;
   private static final float сщЪ = 8.0F;
   private static final float сщй = 28.0F;
   private static final float сщЯ = 34.0F;
   private static final float сщЦ = 28.0F;
   private static final float сщ4 = 10.0F;
   private static final String сщя = new String("title");
   private static final float сщ5 = 8.0F;
   private static final float сщэ = 8.0F;
   private static final float сщ2 = 8.0F;
   private static final double сщ6 = 28.0;
   private static final float сщ8 = 9.0F;
   private static final float сщю = 0.001F;
   private static final float сщм = 28.0F;
   private static final float сщь = 0.001F;
   private static final double сщи = 5.0;
   private static final float сще = 15.0F;
   private static final float сщМ = 7.0F;
   private static final float сщч = 7.0F;
   private static final float сщп = 7.0F;
   private static final double сщЫ = 35.0;
   private static final String сщ诶 = new String(", ");
   private static final String сщБ = new String("Не выбрано");
   private static final String сщ西 = new String("None");
   private static final String сщК = new String("selection");
   private static final float сщ弟 = 10.0F;
   private static final float сщО = 8.0F;
   private static final float сщВ = 34.0F;
   private static final double сщЬ = 24.0;
   private static final float сщУ = 22.0F;
   private static final float сщб = 6.0F;
   private static final float сщС = 16.0F;
   private static final float сщд = 16.0F;
   private static final String сщИ = new String("gui/arrow");
   private static final float сщ9 = 0.001F;
   private static final float сщк = 20.0F;
   private static final float сщ3 = 20.0F;
   private static final float сщ衣 = 24.0F;
   private static final float сщХ = 4.0F;
   private static final float сщ1 = 4.0F;
   private static final float сщн = 24.0F;
   private static final float сщ_ = 8.0F;
   private static final float сщ0 = 4.0F;
   private static final float сщу = 20.0F;
   private static final float сщI = 20.0F;
   private static final String сщы = new String("\ue161");
   private static final float сщш = 12.0F;
   private static final float сщц = 6.0F;
   private static final float с7Е = 0.85F;
   private static final float с7З = 22.0F;
   private static final float с7Н = 5.0F;
   private static final float с7Щ = 36.0F;
   private static final float с7а = 8.0F;
   private static final float с7с = 10.0F;
   private static final float с7х = 4.0F;
   private static final float с7必 = 0.98F;
   private static final float с7П = 4.0F;
   private static final float с7ф = 4.0F;
   private static final double с7л = 20.0;
   private static final double с7Д = 24.0;
   private static final double с7Ш = 28.0;
   private static final float с7Р = 4.0F;
   private static final float с7з = 20.0F;
   private static final float с7р = 24.0F;
   private static final float с7Г = 0.98F;
   private static final float с7т = 20.0F;
   private static final float с7А = 20.0F;
   private static final float с7г = 24.0F;
   private static final float с7Ж = 4.0F;
   private static final float с7Э = 4.0F;
   private static final float с7Й = 8.0F;
   private static final float с7Ф = 15.0F;
   private static final float с7Ю = 4.0F;
   private static final double с7ъ = 10.0;
   private static final float с7Л = 4.0F;
   private static final float с7O = 20.0F;
   private static final float с7Т = 0.42F;
   private static final float с7Ч = 0.58F;
   private static final float с7в = 24.0F;
   private static final float с7ж = 1.0E9F;
   private static final float с7щ = 0.05F;
   private static final float с77 = 0.35F;
   private static final float с7l = 24.0F;
   private static final float с7о = 12.0F;
   private static final float с7Ъ = 14.0F;
   private static final float с7й = 0.05F;
   private static final String с7Я = new String("r");
   private static final float с7Ц = 159.0F;
   private static final String с74 = new String("...");
   private static final long с7я = 280L;
   private static final long с75 = 3L;
   private static final String с7э = new String(".");
   private static final String с72 = new String("SPC");
   private static final String с76 = new String("LSH");
   private static final String с78 = new String("RSH");
   private static final String с7ю = new String("LCT");
   private static final String с7м = new String("RCT");
   private static final String с7ь = new String("LAL");
   private static final String с7и = new String("RAL");
   private static final String с7е = new String("ENT");
   private static final String с7М = new String("TAB");
   private static final String с7ч = new String("CAP");
   private static final String с7п = new String("UP");
   private static final String с7Ы = new String("DN");
   private static final String с7诶 = new String("LT");
   private static final String с7Б = new String("RT");
   private static final String с7西 = new String("DEL");
   private static final String с7К = new String("BS");
   private static final float с7弟 = 15.0F;
   private static final float с7О = 3.5F;
   private static final float с7В = 3.5F;
   private static final float с7Ь = 255.0F;
   private static final float с7У = 0.9F;
   private static final float с7б = 0.7F;
   private static final float с7С = 22.0F;
   private static final float с7д = 7.0F;

   @Override
   public void resetInteraction() {
      this.Е必 = false;
      this.settingOption = null;
      this.ЕП = false;
   }

   private List<SettingOption> l() {
      return this.setting.getValue().stream().filter(var0 -> var0.getVisibility().getAsBoolean()).toList();
   }

   private void Д(float var1, float var2, float var3, float var4, float var5) {
      float var6 = this.у(var3, var4);
      float var7 = var3 - var6;
      float var8 = var5 <= 0.0F ? 0.0F : this.Ец / var5;
      float var9 = var2 + var7 * var8;
      if (var1 >= var9 && var1 <= var9 + var6) {
         this.ЗЗ = var1 - var9;
      } else {
         this.ЗЗ = var6 / 2.0F;
      }

      this.ЕП = true;
      this.I(var1, var2, var3, var4, var5);
   }

   private float method_439__float() {
      return this.x + this.width * 0.42F;
   }

   private String I(int var1) {
      if (var1 < 0) {
         return "";
      } else if (var1 >= 0 && var1 <= 7) {
         return "M" + (var1 + 1);
      } else {
         return switch (var1) {
            case 32 -> с72;
            case 257 -> с7е;
            case 258 -> с7М;
            case 259 -> с7К;
            case 261 -> с7西;
            case 262 -> с7Б;
            case 263 -> с7诶;
            case 264 -> с7Ы;
            case 265 -> с7п;
            case 280 -> с7ч;
            case 340 -> с76;
            case 341 -> с7ю;
            case 342 -> с7ь;
            case 344 -> с78;
            case 345 -> с7м;
            case 346 -> с7и;
            default -> {
               String var2 = KeyDisplayNames.getLabel(var1);
               yield var2.isEmpty() ? "K" + var1 : var2.toUpperCase(Locale.ROOT);
            }
         };
      }
   }

   @Override
   public void updateLayout() {
      this.ж.update(this.Е必 ? 1.0F : 0.0F);
      int var1 = Math.min(5, this.l().size());
      float var2 = 28.0F + (float)Math.max(0, var1 - 1) * 20.0F + 16.0F + 8.0F;
      float var3 = var1 == 0 ? 0.0F : Math.max(0.0F, var2 - 28.0F);
      this.height = 34.0F;
      this.Еш = 28.0F + var3 * this.method_35__float();
   }

   @Override
   public void keyPressed(int keyCode) {
      if (this.settingOption != null) {
         if (keyCode == 256) {
            this.settingOption = null;
         } else if (keyCode != 261 && keyCode != 259) {
            this.settingOption.getBinding().setKeyCode(keyCode);
            ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BIND_SET);
            KeybindConflicts.notifyConflict(keyCode);
            this.settingOption = null;
            this.Чл();
         } else {
            this.settingOption.getBinding().setKeyCode(-1);
            ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BIND_RESET);
            this.settingOption = null;
            this.Чл();
         }
      }
   }

   private void Ч(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = var1 + var2 - 15.0F;
      float var8 = this.у(var4, var5);
      float var9 = var4 - var8;
      float var10 = var3 + var9 * (this.Ец / var6) - 1.0F;
      GuiRenderContext.drawRoundedRect(var7, var3, 3.5F, var4, 1.0F, WindowThemePalette.getColor(ThemeColorRole.OUTLINE));
      GuiRenderContext.drawRoundedRect(
         var7,
         var10,
         3.5F,
         var8,
         1.0F,
         ColorUtils.withOpacity(
            WindowThemePalette.getColor(ThemeColorRole.SCROLL), WindowThemePalette.getAlpha(ThemeColorRole.SCROLL) / 255.0F * (this.ЕП ? 0.9F : 0.7F)
         )
      );
   }

   @Override
   public boolean mouseScrolled(float mouseX, float mouseY, double amount) {
      if (this.Е必 && !(this.ж.getValue() < 0.98F)) {
         List<SettingOption> var5 = this.l();
         float var6 = this.method_441__float();
         int var7 = Math.min(5, var5.size());
         float var8 = (float)var7 * 20.0F;
         float var9 = (float)var5.size() * 20.0F;
         float var10 = var9 - var8;
         float var11 = this.method_439__float();
         float var12 = this.y + 24.0F;
         float var13 = 4.0F + var8;
         float var14 = 1.0F;
         float var15 = var11 + var6 / 2.0F;
         float var16 = var12 + var13 / 2.0F;
         float var17 = var15 + (mouseX - var15) / var14;
         float var18 = var16 + (mouseY - var16) / var14;
         if (!ScreenProjection.containsPoint((double)var17, (double)var18, (double)var11, (double)var12, (double)var6, (double)var13)) {
            return false;
         } else {
            float var19 = this.ЗЕ;
            this.ЗЕ -= (float)amount * 20.0F;
            this.ЗЕ = Math.clamp(this.ЗЕ, 0.0F, var10);
            if (var19 != this.ЗЕ) {
               ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SCROLL);
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private float method_35__float() {
      float var1 = Math.clamp(this.ж.getValue(), 0.0F, 1.0F);
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2;
   }

   @Override
   public void renderOverlay(float mouseX, float mouseY, float delta) {
      if (!(this.ж.getValue() <= 0.001F)) {
         this.у(this.Еш, mouseX, mouseY);
         this.б(mouseX, mouseY, delta);
      }
   }

   @Override
   public void mouseReleased(float mouseX, float mouseY, int button) {
      if (button == 0) {
         this.ЕП = false;
      }
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (button == 0
         && ScreenProjection.containsPoint(
            (double)mouseX, (double)mouseY, (double)this.method_439__float(), (double)this.y, (double)this.method_441__float(), this.Е必 ? 24.0 : 28.0
         )) {
         this.Е必 = !this.Е必;
         ClientSoundsModule.playUiSound(this.Е必 ? ClientSoundsModule.UiSound.PICKER_OPEN : ClientSoundsModule.UiSound.PICKER_CLOSE);
         if (!this.Е必) {
            this.ЕП = false;
         }
      } else if (this.Е必) {
         List<SettingOption> var4 = this.l();
         if (var4.isEmpty()) {
            this.Е必 = false;
         } else {
            float var5 = this.method_441__float();
            int var6 = Math.min(5, var4.size());
            float var7 = 4.0F + (float)var6 * 20.0F;
            float var8 = this.method_439__float();
            float var9 = this.y + 24.0F;
            if (!ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)var8, (double)var9, (double)var5, (double)var7)) {
               this.Е必 = false;
               this.settingOption = null;
               this.ЕП = false;
            }
         }
      }
   }

   public MultiToggleSettingWidget(MultiToggleSetting var1) {
      super(var1, 34.0F);
   }

   private void Ч(String var1, String var2, float var3, float var4, int var5, int var6, float var7, boolean var8) {
      if (!(var7 <= 0.0F)) {
         float var9 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var2, var5);
         if (var9 <= var7) {
            this.г.remove(var1);
            GuiRenderContext.drawText(SdfFonts.medium(), var2, var3, var4, var5, var6);
         } else {
            long var10 = System.nanoTime();
            MultiToggleSettingWidget.TooltipState var12 = this.г.get(var1);
            if (var12 == null || !var12.Щв.equals(var2)) {
               var12 = new MultiToggleSettingWidget.TooltipState(var2, var10);
               this.г.put(var1, var12);
            }

            float var13 = var9 + 24.0F;
            float var14 = Math.clamp((float)(var10 - var12.ЗГ) / 1.0E9F, 0.0F, 0.05F);
            var12.ЗГ = var10;
            if (var8) {
               var12.Щд += var14;
               float var15 = var12.Щд >= 0.35F ? 24.0F : 0.0F;
               var12.ЩС = var12.ЩС + (var15 - var12.ЩС) * (1.0F - (float)Math.exp((double)(-var14 * 12.0F)));
               var12.Щб = (var12.Щб + var12.ЩС * var14) % var13;
            } else {
               var12.Щд = 0.0F;
               var12.ЩС = 0.0F;
               var12.Щб = var12.Щб * (float)Math.exp((double)(-var14 * 14.0F));
               if (var12.Щб < 0.05F) {
                  var12.Щб = 0.0F;
               }
            }

            float var19 = var12.Щб;
            GuiRenderContext.pushScissor(var3, var4 - 2.0F, var7, (float)(var5 + 6));

            try {
               GuiRenderContext.drawText(SdfFonts.medium(), var2, var3 - var19, var4, var5, var6);
               GuiRenderContext.drawText(SdfFonts.medium(), var2, var3 + var13 - var19, var4, var5, var6);
            } finally {
               GuiRenderContext.popScissor();
            }
         }
      }
   }

   private void б(float var1, float var2, float var3) {
      if (!(this.ж.getValue() <= 0.001F)) {
         List<SettingOption> var4 = this.l();
         if (var4.isEmpty()) {
            this.Ец = 0.0F;
            this.ЗЕ = 0.0F;
            this.щ.reset(0.0F);
            this.ЕП = false;
         } else {
            float var5 = this.method_441__float();
            int var6 = Math.min(5, var4.size());
            float var7 = (float)var6 * 20.0F;
            float var8 = (float)var4.size() * 20.0F;
            float var9 = Math.max(0.0F, var8 - var7);
            this.ЗЕ = Math.clamp(this.ЗЕ, 0.0F, var9);
            this.щ.update(this.ЗЕ);
            this.Ец = this.щ.getValue();
            float var10 = this.method_439__float();
            float var11 = this.y + 24.0F;
            float var12 = var11 + 4.0F;
            float var13 = 4.0F + var7;
            if (this.ЕП && var9 > 0.0F) {
               this.I(var2, var12, var7, var8, var9);
            }

            if (var9 <= 0.0F) {
               this.Ец = 0.0F;
               this.ЗЕ = 0.0F;
               this.щ.reset(0.0F);
               this.ЕП = false;
            }

            float var14 = 1.0F;
            float var15 = GuiRenderContext.getOpacity();
            ScreenProjection.scaleAroundRect(var10, var11, var5, var13, var14);
            GuiRenderContext.setOpacity(var15);
            GuiRenderContext.pushScissor(var10, var11, var5, Math.max(0.0F, this.Еш - 24.0F));
            boolean var16 = var9 > 0.0F;
            float var17 = var5 - 8.0F - (float)(var16 ? 8 : 0);
            GuiRenderContext.pushScissor(var10 + 4.0F, var12, var17, var7);

            for (int var18 = 0; var18 < var4.size(); var18++) {
               SettingOption var19 = var4.get(var18);
               float var20 = var12 + (float)var18 * 20.0F - this.Ец;
               if (!(var20 + 20.0F < var12) && !(var20 > var12 + var7)) {
                  GuiRenderContext.setOpacity(var15 * this.method_35__float());
                  TimedAnimation var22 = this.field_417__IdentityHashMap_15b00a8
                     .computeIfAbsent(var19, var0 -> new TimedAnimation(0.0F, 7.0F, DoubleEasings.CUBIC_IN_OUT));
                  var22.update(var19.isSelected() ? 1.0F : 0.0F);
                  float var23 = var22.getValue();
                  int var24 = ColorUtils.lerpRgbaVector(
                     WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT), WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT), var23
                  );
                  GuiRenderContext.drawText(
                     SdfFonts.icons(),
                     сщы,
                     var10 + var17 - 12.0F,
                     var20 + 6.0F,
                     9,
                     ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.MAIN), var23)
                  );
                  String var25 = var19 == this.settingOption ? this.О3() : this.I(var19.getBinding().getKeyCode());
                  float var26 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var25, 10);
                  int var27 = KeybindConflicts.getBindingTextColor(
                     var19.getBinding().getKeyCode(),
                     var19 == this.settingOption,
                     ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT), 0.85F),
                     WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT),
                     this.setting
                  );
                  GuiRenderContext.drawText(SdfFonts.medium(), var25, var10 + var17 - var26 - 22.0F, var20 + 5.0F, 10, var27);
                  float var28 = Math.max(0.0F, var17 - 36.0F - (var25.isEmpty() ? 0.0F : var26 + 8.0F));
                  this.Ч(
                     "row:" + var19.getName(),
                     Localization.translate(var19.getName()),
                     var10 + 10.0F,
                     var20 + 4.0F,
                     11,
                     var24,
                     var28,
                     this.ж.getValue() >= 0.98F
                        && ScreenProjection.containsPoint((double)var1, (double)var2, (double)(var10 + 4.0F), (double)var12, (double)var17, (double)var7)
                        && ScreenProjection.containsPoint((double)var1, (double)var2, (double)(var10 + 4.0F), (double)var20, (double)var17, 20.0)
                  );
               }
            }

            GuiRenderContext.popScissor();
            GuiRenderContext.popScissor();
            GuiRenderContext.setOpacity(var15);
            ScreenProjection.unscaleAroundRect(var10, var11, var5, var13, var14);
         }
      }
   }

   private float у(float var1, float var2) {
      return Math.max(22.0F, var1 * var1 / var2);
   }

   @Override
   public boolean handleOverlayClick(float mouseX, float mouseY, int button) {
      if (this.settingOption == null && this.ж.getValue() < 0.98F) {
         return false;
      } else if (!this.Е必) {
         return false;
      } else {
         List<SettingOption> var4 = this.l();
         if (var4.isEmpty()) {
            return false;
         } else {
            float var5 = this.method_441__float();
            int var6 = Math.min(5, var4.size());
            float var7 = (float)var6 * 20.0F;
            float var8 = (float)var4.size() * 20.0F;
            float var9 = Math.max(0.0F, var8 - var7);
            this.Ец = Math.clamp(this.Ец, 0.0F, var9);
            float var10 = this.method_439__float();
            float var11 = this.y + 24.0F;
            float var12 = var11 + 4.0F;
            float var13 = 4.0F + var7;
            boolean var14 = var9 > 0.0F;
            float var15 = var5 - 8.0F - (float)(var14 ? 8 : 0);
            if (this.settingOption != null) {
               if (button != 0) {
                  this.settingOption.getBinding().setKeyCode(button);
                  ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BIND_SET);
                  KeybindConflicts.notifyConflict(button);
                  this.settingOption = null;
                  this.Чл();
               }

               return true;
            } else {
               if (button == 0 && var14) {
                  float var16 = var10 + var5 - 15.0F;
                  if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(var16 - 4.0F), (double)var12, 10.0, (double)var7)) {
                     this.Д(mouseY, var12, var7, var8, var9);
                     return true;
                  }
               }

               if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(var10 + 4.0F), (double)var12, (double)var15, (double)var7)) {
                  float var19 = mouseY - var12 + this.Ец;
                  int var17 = (int)(var19 / 20.0F);
                  if (var17 >= 0 && var17 < var4.size()) {
                     SettingOption var18 = var4.get(var17);
                     if (button == 1) {
                        this.settingOption = var18;
                        ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BIND_START);
                     } else if (button == 0) {
                        var18.setSelected(!var18.isSelected());
                        ClientSoundsModule.playUiSound(var18.isSelected() ? ClientSoundsModule.UiSound.MULTI_ON : ClientSoundsModule.UiSound.MULTI_OFF);
                        this.Чл();
                     }
                  }

                  return true;
               } else {
                  return ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)var10, (double)var11, (double)var5, (double)var13);
               }
            }
         }
      }
   }

   private float method_441__float() {
      return this.width * 0.58F;
   }

   private void Чл() {
      DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
   }

   private void у(float var1, float var2, float var3) {
      float var4 = this.method_439__float();
      float var5 = this.method_441__float();
      int var6 = ColorUtils.packArgb(38, 38, 38, 5.0);
      GuiRenderContext.drawBlur(var4, this.y, var5, var1, 15.0F, 7.0F, -1);
      GuiRenderContext.drawRoundedRect(var4, this.y, var5, var1, 7.0F, var6);
      GuiRenderContext.drawOutline(var4, this.y, var5, var1, 1.0F, 7.0F, ColorUtils.packArgb(128, 128, 128, 35.0));
      String var7 = this.l().stream().filter(SettingOption::isSelected).map(var0 -> Localization.translate(var0.getName())).collect(Collectors.joining(сщ诶));
      if (var7.isEmpty()) {
         var7 = Localization.choose(сщБ, сщ西);
      }

      this.Ч(
         сщК,
         var7,
         var4 + 10.0F,
         this.y + 8.0F,
         11,
         WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT),
         var5 - 34.0F,
         ScreenProjection.containsPoint((double)var2, (double)var3, (double)var4, (double)this.y, (double)var5, 24.0)
      );
      GuiRenderContext.drawTexture(
         var4 + var5 - 22.0F, this.y + 6.0F, 16.0F, 16.0F, 0.0F, WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT), ResourceIdentifiers.image(сщИ)
      );
   }

   private void I(float var1, float var2, float var3, float var4, float var5) {
      float var6 = this.у(var3, var4);
      float var7 = var3 - var6;
      if (!(var7 <= 0.0F) && !(var5 <= 0.0F)) {
         float var8 = var1 - this.ЗЗ;
         float var9 = Math.clamp((var8 - var2) / var7, 0.0F, 1.0F);
         this.Ец = var9 * var5;
         this.ЗЕ = this.Ец;
         this.щ.reset(this.Ец);
      } else {
         this.Ец = 0.0F;
      }
   }

   private float Ч(List<SettingOption> var1) {
      boolean var2 = var1.size() > 5;
      float var3 = GuiRenderContext.getTextWidth(SdfFonts.icons(), с7Я, 11);
      float var4 = 159.0F;

      for (SettingOption var6 : var1) {
         String var7 = var6 == this.settingOption ? с74 : this.I(var6.getBinding().getKeyCode());
         float var8 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var7, 10);
         var4 = Math.max(
            var4, GuiRenderContext.getTextWidth(SdfFonts.medium(), Localization.translate(var6.getName()), 11) + var3 + var8 + (float)(var2 ? 56 : 48)
         );
      }

      return var4;
   }

   private String О3() {
      int var1 = (int)(System.currentTimeMillis() / 280L % 3L) + 1;
      return с7э.repeat(var1);
   }

   @Override
   public void tickAnimations() {
      for (SettingOption var2 : this.setting.getValue()) {
         var2.getVisibilityAnimation().tick(var2.getVisibility().getAsBoolean());
         var2.getSelectionAnimation().update(var2.isSelected() ? 1.0F : 0.0F);
      }
   }

   @Override
   public boolean isBindingKey() {
      return this.settingOption != null;
   }

   @Override
   public void render(float mouseX, float mouseY, float delta) {
      List<SettingOption> var4 = this.l();
      long var5 = var4.stream().filter(SettingOption::isSelected).count();
      String var7 = var5 + "/" + var4.size();
      float var8 = this.method_439__float();
      float var9 = this.method_441__float();
      float var10 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var7, 10);
      float var11 = var8 - var10 - 10.0F;
      this.Ч(
         сщя,
         Localization.translate(this.setting.getName()),
         this.x,
         this.y + 8.0F,
         12,
         WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT),
         Math.max(0.0F, var11 - this.x - 8.0F),
         ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)this.y, (double)Math.max(0.0F, var11 - this.x - 8.0F), 28.0)
      );
      GuiRenderContext.drawText(SdfFonts.medium(), var7, var11, this.y + 9.0F, 10, WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT));
      if (this.ж.getValue() <= 0.001F) {
         this.у(28.0F, mouseX, mouseY);
      }
   }

   private static final class TooltipState {
      private final String Щв;
      private long ЗГ;
      private float Щб;
      private float ЩС;
      private float Щд;

      private TooltipState(String var1, long var2) {
         this.Щв = var1;
         this.ЗГ = var2;
      }
   }
}
