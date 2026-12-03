package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class ModeSettingWidget extends SettingsWidget<ModeSetting> {
   private static final float з6 = 30.0F;
   private static final float з8 = 0.0F;
   private SettingOption settingOption;
   private static final float _Ц = 68.0F;
   private static final float _4 = 70.0F;
   private static final float _я = 120.0F;
   private static final float _5 = 24.0F;
   private static final float _э = 30.0F;
   private static final float _2 = 32.0F;
   private static final float _6 = 6.0F;
   private static final String _8 = new String("Не выбрано");
   private static final float _ю = 0.4F;
   private static final float _м = 36.0F;
   private static final float _ь = 14.0F;
   private static final float _и = 5.0F;
   private static final float _е = 10.0F;
   private static final double _М = 22.0;
   private static final float _ч = 10.0F;
   private static final float _п = 21.0F;
   private static final float _Ы = 7.0F;
   private static final float _诶 = 5.0F;
   private static final double _Б = 21.0;
   private static final float _西 = 14.0F;
   private static final float _К = 30.0F;
   private static final float _弟 = 32.0F;
   private static final float _О = 3.0F;
   private static final float _В = 3.0F;
   private static final float _Ь = 6.0F;
   private static final float _У = 26.0F;
   private static final float _б = 3.0F;
   private static final float _С = 3.0F;
   private static final float _д = 6.0F;
   private static final float _И = 26.0F;
   private static final float _9 = 7.0F;
   private static final float _к = 3.0F;
   private static final float _3 = 3.0F;
   private static final float _衣 = 6.0F;
   private static final double _Х = 26.0;
   private static final float _1 = 3.0F;
   private static final float _н = 3.0F;
   private static final float __ = 6.0F;
   private static final float _0 = 26.0F;
   private static final float _у = 7.0F;
   private static final float _I = 0.06F;
   private static final float _ы = 7.0F;
   private static final float _ш = 3.0F;
   private static final float _ц = 14.0F;
   private static final float field_30_415 = 26.0F;
   private static final float field_30_417 = 16.0F;
   private static final float field_30_41d = 5.0F;
   private static final float field_30_429 = 16.0F;
   private static final float field_30_430 = 16.0F;
   private static final float field_30_441 = 7.0F;
   private static final float field_30_445 = 9.0F;
   private static final float field_30_5fc5 = 14.0F;
   private static final float field_30_41f = 7.0F;
   private static final double field_30_444 = 5.0;
   private static final float field_30_43b = 7.0F;
   private static final double field_30_414 = 35.0;
   private static final float field_30_428 = 30.0F;
   private static final float field_30_420 = 32.0F;
   private static final float field_30_437 = 30.0F;
   private static final float field_30_440 = 32.0F;
   private static final float field_30_413 = 3.0F;
   private static final float field_30_442 = 30.0F;
   private static final float field_30_410 = 32.0F;
   private static final float field_30_433 = 3.0F;
   private static final float field_30_416 = 6.0F;
   private static final double field_30_42d = 26.0;
   private static final String field_30_419 = new String("Донат");
   private static final String field_30_424 = new String("Default");
   private static final float field_30_42e = 255.0F;
   private static final int field_30_44a = 16777215;
   private static final float field_30_41b = 10.0F;
   private static final float field_30_4f = -1.0F;
   private static final float field_30_422 = -1.0F;
   private static final float field_30_427 = 0.5F;
   private static final float field_30_432 = 0.5F;
   private static final float field_30_436 = 0.5F;
   private static final float field_30_449 = 0.5F;
   private static final long field_30_37 = 280L;
   private static final long field_30_6c = 3L;
   private static final String field_30_43e = new String(".");
   private static final String field_30_42a = new String("SPC");
   private static final String field_30_439 = new String("LSH");
   private static final String field_30_42f = new String("RSH");
   private static final String field_30_426 = new String("LCT");
   private static final String field_30_34 = new String("RCT");
   private static final String field_30_44f = new String("LAL");
   private static final String field_30_35 = new String("RAL");
   private static final String field_30_44d = new String("ENT");
   private static final String field_30_32 = new String("TAB");
   private static final String field_30_36 = new String("CAP");
   private static final String field_30_38 = new String("UP");
   private static final String field_30_44e = new String("DN");
   private static final String field_30_43c = new String("LT");
   private static final String field_30_44c = new String("RT");
   private static final String field_30_438 = new String("DEL");
   private static final String field_30_435 = new String("BS");

   @Override
   public void tickAnimations() {
      for (SettingOption var2 : this.setting.getValue()) {
         var2.getVisibilityAnimation().tick(var2.getVisibility().getAsBoolean());
         var2.getSelectionAnimation().update(var2 == this.setting.getSelectedOption() ? 1.0F : 0.0F);
      }
   }

   @Override
   public void updateLayout() {
      List var1 = this.Им();
      int var2 = Math.max(1, (var1.size() + this.в(var1) - 1) / this.в(var1));
      this.height = 30.0F + (float)var2 * 32.0F + 6.0F;
   }

   private int в(List<SettingOption> var1) {
      float var2 = 70.0F;

      for (SettingOption var4 : var1) {
         var2 = Math.max(var2, Math.min(120.0F, GuiRenderContext.getTextWidth(SdfFonts.medium(), Localization.translate(var4.getName()), 12) + 24.0F));
      }

      return Math.max(1, Math.min(5, Math.min(var1.size(), (int)(this.width / var2))));
   }

   private void method_30_43c() {
      DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
   }

   private void Г(float var1, float var2, float var3, float var4) {
      GuiRenderContext.drawRoundedRect(var1, var2, var3, var4, 7.0F, ColorUtils.packArgb(38, 38, 38, 5.0));
      GuiRenderContext.drawOutline(var1, var2, var3, var4, 1.0F, 7.0F, ColorUtils.packArgb(128, 128, 128, 35.0));
   }

   private void ы(SettingOption var1, float var2, float var3, float var4, int var5) {
      char var6 = FontGlyphAliases.getRankGlyph(var1.getName());
      int var7 = Math.clamp((long)Math.round((float)(var5 >>> 24) * GuiRenderContext.getOpacity() / 255.0F), 0, 255);
      if (var7 != 0) {
         int var8 = var7 << 24 | 16777215;
         Minecraft var9 = Minecraft.getInstance();
         if (var9.gui.screen() instanceof GuiViewportContext var10) {
            GuiGraphicsExtractor var29 = var10.getFrameContext();
            if (var29 != null) {
               float var12 = (float)var9.getWindow().getGuiScale();
               Vector4f var13 = this.Ж(var2, var3 - var4 / 2.0F, var4, var4);
               boolean var14 = GuiRenderContext.isScissorEnabled();
               if (var14) {
                  Vector4f var15 = GuiRenderContext.getScissor();
                  Vector4f var16 = this.Ж(var15.x, var15.y, var15.z, var15.w);
                  int var17 = (int)Math.floor((double)(var16.x / var12));
                  int var18 = (int)Math.floor((double)(var16.y / var12));
                  int var19 = (int)Math.ceil((double)((var16.x + var16.z) / var12));
                  int var20 = (int)Math.ceil((double)((var16.y + var16.w) / var12));
                  if (var19 <= var17 || var20 <= var18) {
                     return;
                  }

                  var29.enableScissor(var17, var18, var19, var20);
               }

               var29.pose().pushMatrix();

               try {
                  float var30 = var13.w / (10.0F * var12);
                  var29.pose().translate(var13.x / var12, var13.y / var12 + var30);
                  var29.pose().scale(var30, var30);
                  NameProtectText.beginTabList();

                  try {
                     var29.text(var9.font, String.valueOf(var6), 0, 0, var8, false);
                  } finally {
                     NameProtectText.endTabList();
                  }
               } finally {
                  var29.pose().popMatrix();
                  if (var14) {
                     var29.disableScissor();
                  }
               }
            }
         }
      }
   }

   private String Я(int var1) {
      if (var1 < 0) {
         return "";
      } else if (var1 >= 0 && var1 <= 7) {
         return "M" + (var1 + 1);
      } else {
         return switch (var1) {
            case 32 -> field_30_42a;
            case 257 -> field_30_44d;
            case 258 -> field_30_32;
            case 259 -> field_30_435;
            case 261 -> field_30_438;
            case 262 -> field_30_44c;
            case 263 -> field_30_43c;
            case 264 -> field_30_44e;
            case 265 -> field_30_38;
            case 280 -> field_30_36;
            case 340 -> field_30_439;
            case 341 -> field_30_426;
            case 342 -> field_30_44f;
            case 344 -> field_30_42f;
            case 345 -> field_30_34;
            case 346 -> field_30_35;
            default -> {
               String var2 = KeyDisplayNames.getLabel(var1);
               yield var2.isEmpty() ? "K" + var1 : var2.toUpperCase(Locale.ROOT);
            }
         };
      }
   }

   public boolean method_39_44f() {
      return false;
   }

   private boolean Ж(SettingOption var1) {
      return var1 != null && field_30_419.equals(this.setting.getName()) && !field_30_424.equals(var1.getName());
   }

   public ModeSettingWidget(ModeSetting var1) {
      super(var1, 68.0F);
   }

   private String ПМ() {
      int var1 = (int)(System.currentTimeMillis() / 280L % 3L) + 1;
      return field_30_43e.repeat(var1);
   }

   @Override
   public void render(float mouseX, float mouseY, float delta) {
      List var4 = this.Им();
      SettingOption var5 = this.setting.getSelectedOption();
      String var6 = var5 == null ? Localization.translate(_8) : Localization.translate(var5.getName());
      float var7 = Math.min(this.width * 0.4F, Math.max(36.0F, GuiRenderContext.getTextWidth(SdfFonts.medium(), var6, 10) + 14.0F));
      float var8 = this.x + this.width - var7;
      GuiRenderContext.drawMarqueeText(
         SdfFonts.medium(),
         Localization.translate(this.setting.getName()),
         this.x,
         this.y + 5.0F,
         12,
         WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT),
         ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)this.y, (double)(this.width - var7 - 10.0F), 22.0),
         this.width - var7 - 10.0F
      );
      this.Г(var8, this.y, var7, 21.0F);
      GuiRenderContext.drawMarqueeText(
         SdfFonts.medium(),
         var6,
         var8 + 7.0F,
         this.y + 5.0F,
         10,
         WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT),
         ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)var8, (double)this.y, (double)var7, 21.0),
         var7 - 14.0F
      );
      int var9 = this.в(var4);
      float var10 = this.width / (float)var9;

      for (int var11 = 0; var11 < var4.size(); var11++) {
         SettingOption var12 = (SettingOption)var4.get(var11);
         float var13 = this.x + (float)(var11 % var9) * var10;
         float var14 = this.y + 30.0F + (float)(var11 / var9) * 32.0F;
         this.Г(var13 + 3.0F, var14 + 3.0F, var10 - 6.0F, 26.0F);
         float var15 = var12.getSelectionAnimation().getValue();
         GuiRenderContext.drawRoundedRect(
            var13 + 3.0F, var14 + 3.0F, var10 - 6.0F, 26.0F, 7.0F, ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.MAIN), var15)
         );
         boolean var16 = ScreenProjection.containsPoint(
            (double)mouseX, (double)mouseY, (double)(var13 + 3.0F), (double)(var14 + 3.0F), (double)(var10 - 6.0F), 26.0
         );
         float var17 = this.animateHover("mode:" + var12.getName(), var16);
         GuiRenderContext.drawRoundedRect(
            var13 + 3.0F,
            var14 + 3.0F,
            var10 - 6.0F,
            26.0F,
            7.0F,
            ColorUtils.withOpacity(WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT), 0.06F * var17)
         );
         int var18 = ColorUtils.lerpRgbaVector(
            WindowThemePalette.getColor(ThemeColorRole.DEACTIVE_TEXT),
            WindowThemePalette.getColor(ThemeColorRole.ACTIVE_TEXT),
            var12.getSelectionAnimation().getValue()
         );
         GuiRenderContext.pushScissor(var13 + 7.0F, var14 + 3.0F, Math.max(0.0F, var10 - 14.0F), 26.0F);

         try {
            if (this.Ж(var12) && this.settingOption != var12) {
               float var25 = RankGlyphExporter.getDisplayWidth(FontGlyphAliases.getRankGlyph(var12.getName()), 16.0F);
               this.ы(var12, var13 + Math.max(5.0F, (var10 - var25) / 2.0F), var14 + 16.0F, 16.0F, var18);
            } else {
               String var19 = this.settingOption == var12 ? this.ПМ() : Localization.translate(var12.getName());
               float var20 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var19, 12);
               float var21 = var13 + Math.max(7.0F, (var10 - var20) / 2.0F);
               GuiRenderContext.drawMarqueeText(SdfFonts.medium(), var19, var21, var14 + 9.0F, 12, var18, var16, var10 - 14.0F);
            }
         } finally {
            GuiRenderContext.popScissor();
         }
      }
   }

   @Override
   public boolean handleOverlayClick(float mouseX, float mouseY, int button) {
      if (this.settingOption == null) {
         return false;
      } else {
         if (button != 0) {
            this.settingOption.getBinding().setKeyCode(button);
            ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BIND_SET);
            KeybindConflicts.notifyConflict(button);
            this.settingOption = null;
            this.method_30_43c();
         }

         return true;
      }
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      List var4 = this.Им();
      int var5 = this.в(var4);
      int var6 = Math.max(1, (var4.size() + var5 - 1) / var5);
      if (ScreenProjection.containsPoint(
         (double)mouseX, (double)mouseY, (double)this.x, (double)(this.y + 30.0F), (double)this.width, (double)((float)var6 * 32.0F)
      )) {
         int var7 = Math.clamp((long)((int)((mouseX - this.x) / (this.width / (float)var5))), 0, var5 - 1);
         int var8 = (int)((mouseY - this.y - 30.0F) / 32.0F);
         int var9 = var8 * var5 + var7;
         if (var9 >= 0 && var9 < var4.size()) {
            float var10 = this.width / (float)var5;
            if (ScreenProjection.containsPoint(
               (double)mouseX,
               (double)mouseY,
               (double)(this.x + (float)var7 * var10 + 3.0F),
               (double)(this.y + 30.0F + (float)var8 * 32.0F + 3.0F),
               (double)(var10 - 6.0F),
               26.0
            )) {
               SettingOption var11 = (SettingOption)var4.get(var9);
               if (button == 0) {
                  if (this.setting.getSelectedOption() != var11) {
                     this.setting.select(var11);
                     ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.MODE, (float)var9 / (float)Math.max(1, var4.size() - 1));
                     this.method_30_43c();
                  }
               } else if (button == 1) {
                  this.settingOption = var11;
                  ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BIND_START);
               }
            }
         }
      }
   }

   private Vector4f Ж(float var1, float var2, float var3, float var4) {
      Minecraft var5 = Minecraft.getInstance();
      float var6 = (float)var5.getWindow().getScreenWidth();
      float var7 = (float)var5.getWindow().getScreenHeight();
      float var8 = -1.0F + var1 * 2.0F / var6;
      float var9 = 1.0F - var2 * 2.0F / var7;
      float var10 = -1.0F + (var1 + var3) * 2.0F / var6;
      float var11 = 1.0F - (var2 + var4) * 2.0F / var7;
      Vector3f var12 = GuiRenderContext.getMatrix().transformPosition(var8, var9, 0.0F, new Vector3f());
      Vector3f var13 = GuiRenderContext.getMatrix().transformPosition(var10, var11, 0.0F, new Vector3f());
      float var14 = (Math.min(var12.x, var13.x) + 1.0F) * var6 * 0.5F;
      float var15 = (1.0F - Math.max(var12.y, var13.y)) * var7 * 0.5F;
      float var16 = (Math.max(var12.x, var13.x) + 1.0F) * var6 * 0.5F;
      float var17 = (1.0F - Math.min(var12.y, var13.y)) * var7 * 0.5F;
      return new Vector4f(var14, var15, var16 - var14, var17 - var15);
   }

   @Override
   public void resetInteraction() {
      this.settingOption = null;
   }

   private List<SettingOption> Им() {
      return this.setting.getValue().stream().filter(var0 -> var0.getVisibility().getAsBoolean()).toList();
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
            this.method_30_43c();
         } else {
            this.settingOption.getBinding().setKeyCode(-1);
            ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.BIND_RESET);
            this.settingOption = null;
            this.method_30_43c();
         }
      }
   }

   @Override
   public boolean isBindingKey() {
      return this.settingOption != null;
   }
}
