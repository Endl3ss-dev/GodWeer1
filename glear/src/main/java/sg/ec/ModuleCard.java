package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ModuleCard extends ModuleGuiComponent {
   private final ArrayList<SettingsWidget<? extends Setting<?>>> settingWidgets = new ArrayList<>();
   private final TimedAnimation З必 = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation ЗП = new TimedAnimation(0.0F, 7.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation Зф = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation Зл = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation ЗД = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
   private final Module module;
   private float А诶;
   private long 必1;
   private boolean expanded = false;
   private long 必н;
   private boolean лы;
   private String Лт = "";
   private static final float ЕЗД = 10.0F;
   private static final float ЕЗШ = 7.0F;
   private static final float ЕЗР = 8.0F;
   private static final float ЕЗз = 8.0F;
   private static final float ЕЗр = 12.0F;
   private static final float ЕЗГ = 33.0F;
   private static final float ЕЗт = 296.0F;
   private static final float ЕЗА = 0.01F;
   private static final float ЕЗг = 0.01F;
   private static final float ЕЗЖ = 28.0F;
   private static final float ЕЗЭ = 0.2F;
   private static final float ЕЗЙ = 6.0F;
   private static final float ЕЗФ = 6.0F;
   private static final float ЕЗЮ = 3.0F;
   private static final float ЕЗъ = 32.0F;
   private static final float ЕЗЛ = 32.0F;
   private static final float ЕЗO = 6.0E8F;
   private static final float ЕЗТ = 4.0F;
   private static final float ЕЗЧ = 5.0F;
   private static final float ЕЗв = 0.18F;
   private static final float ЕЗж = 4.0F;
   private static final float ЕЗщ = 5.0F;
   private static final float ЕЗ7 = 0.9F;
   private static final float ЕЗl = 0.01F;
   private static final float ЕЗо = 14.0F;
   private static final float ЕЗЪ = 28.0F;
   private static final float ЕЗй = 0.5F;
   private static final float ЕЗЯ = 0.3F;
   private static final float ЕЗЦ = 26.0F;
   private static final float ЕЗ4 = 45.0F;
   private static final float ЕЗя = 40.0F;
   private static final float ЕЗ5 = 12.0F;
   private static final float ЕЗэ = 14.0F;
   private static final float ЕЗ2 = 168.0F;
   private static final float ЕЗ6 = 12.0F;
   private static final float ЕЗ8 = 10.0F;
   private static final float ЕЗю = 14.0F;
   private static final float ЕЗм = 26.0F;
   private static final float ЕЗь = 0.5F;
   private static final float ЕЗи = 30.0F;
   private static final float ЕЗе = 10.0F;
   private static final float ЕЗМ = 10.0F;
   private static final float ЕЗч = 20.0F;
   private static final float ЕЗп = 5.0F;
   private static final double ЕЗЫ = 5.0;
   private static final float ЕЗ诶 = 10.0F;
   private static final float ЕЗБ = 20.0F;
   private static final float ЕЗ西 = 5.0F;
   private static final double ЕЗК = 35.0;
   private static final float ЕЗ弟 = 0.4F;
   private static final String ЕЗО = new String("@");
   private static final float ЕЗВ = 4.0F;
   private static final String ЕЗЬ = new String("@");
   private static final float ЕЗУ = 20.0F;
   private static final float ЕЗб = 12.0F;
   private static final float ЕЗС = 18.0F;
   private static final float ЕЗд = 20.0F;
   private static final float ЕЗИ = 11.0F;
   private static final float ЕЗ9 = 38.0F;
   private static final float ЕЗк = 12.0F;
   private static final float ЕЗ3 = 26.0F;
   private static final float ЕЗ衣 = 16.0F;
   private static final float ЕЗХ = 6.0F;
   private static final float ЕЗ1 = 36.0F;
   private static final float ЕЗн = 10.0F;
   private static final float ЕЗ_ = 14.0F;
   private static final float ЕЗ0 = 12.0F;
   private static final float ЕЗу = 12.0F;
   private static final float ЕЗI = 5.0F;
   private static final float ЕЗы = 0.01F;
   private static final String ЕЗш = new String("\ue161");
   private static final float ЕЗц = 35.0F;
   private static final float ЕНЕ = 10.0F;
   private static final float ЕНЗ = 16.0F;
   private static final float ЕНН = 0.001F;
   private static final float ЕНЩ = 3.0F;
   private static final float ЕНа = 20.0F;
   private static final float ЕНс = 5.5F;
   private static final float ЕНх = 0.8F;
   private static final float ЕН必 = 0.2F;
   private static final float ЕНП = 255.0F;
   private static final float ЕНф = 39.0F;
   private static final float ЕНл = 13.0F;
   private static final float ЕНД = 26.0F;
   private static final float ЕНШ = 16.0F;
   private static final float ЕНР = 8.0F;
   private static final double ЕНз = 220.0;
   private static final float ЕНр = 0.01F;
   private static final float ЕНГ = 1.5F;
   private static final float ЕНт = 0.5F;
   private static final float ЕНА = 3.0F;
   private static final float ЕНг = 14.0F;
   private static final float ЕНЖ = 28.0F;
   private static final float ЕНЭ = 6.0F;
   private static final float ЕНЙ = 0.016666668F;
   private static final float ЕНФ = 1.0E9F;
   private static final float ЕНЮ = 0.05F;
   private static final float ЕНъ = 0.001F;
   private static final float ЕНЛ = 38.0F;
   private static final float ЕНO = 13.0F;
   private static final float ЕНТ = 29.0F;
   private static final float ЕНЧ = 26.0F;
   private static final float ЕНв = 18.0F;
   private static final float ЕНж = 255.0F;
   private static final float ЕНщ = 8.0F;
   private static final float ЕН7 = 32.0F;
   private static final float ЕНl = 255.0F;
   private static final float ЕНо = 255.0F;
   private static final float ЕНЪ = 42.0F;
   private static final float ЕНй = 32.0F;
   private static final float ЕНЯ = 255.0F;
   private static final float ЕНЦ = 32.0F;
   private static final float ЕН4 = 0.01F;
   private static final long ЕНя = 2000000000L;
   private static final float ЕН5 = 44.0F;
   private static final float ЕНэ = 38.0F;
   private static final float ЕН2 = 44.0F;
   private static final float ЕН6 = 38.0F;
   private static final String ЕН8 = new String("n/a");
   private static final float ЕНю = 45.0F;
   private static final float ЕНм = 26.0F;
   private static final float ЕНь = 16.0F;
   private static final float ЕНи = 11.0F;
   private static final float ЕНе = 8.0F;
   private static final double ЕНМ = 22.0;
   private static final double ЕНч = 26.0;
   private static final float ЕНп = 3.0F;
   private static final float ЕНЫ = 184.0F;
   private static final float ЕН诶 = 112.0F;
   private static final float ЕНБ = 10.0F;
   private static final float ЕН西 = 10.0F;
   private static final float ЕНК = 8.0F;
   private static final float ЕН弟 = 10.0F;
   private static final float ЕНО = 8.0F;
   private static final float ЕНВ = 8.0F;
   private static final float ЕНЬ = 8.0F;
   private static final float ЕНУ = 8.0F;
   private static final float ЕНб = 0.01F;
   private static final float ЕНС = 0.01F;
   private static final float ЕНд = 0.01F;
   private static final float ЕНИ = 0.01F;
   private static final float ЕН9 = 0.01F;

   public TimedAnimation Д() {
      return this.Зл;
   }

   public Module getModule() {
      return this.module;
   }

   public ArrayList<SettingsWidget<? extends Setting<?>>> getSettingWidgets() {
      return this.settingWidgets;
   }

   @Override
   public void keyPressed(int keyCode) {
      if (this.isSettingsExpanded() && this.ЗП.getValue() > 0.01F) {
         for (SettingsWidget var3 : this.settingWidgets) {
            var3.keyPressed(keyCode);
         }
      }
   }

   public boolean mouseScrolled(float mouseX, float mouseY, double amount) {
      if (this.isSettingsExpanded() && !(this.ЗП.getValue() <= 0.01F)) {
         for (SettingsWidget var6 : this.settingWidgets) {
            if (var6.mouseScrolled(mouseX, mouseY, amount)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public void Чу() {
      this.必н = System.nanoTime() + 2000000000L;
   }

   public TimedAnimation method_420__TimedAnimation_1vb7k8n() {
      return this.ЗП;
   }

   public TimedAnimation method_449__TimedAnimation_1vb7k8n() {
      return this.Зф;
   }

   public void Ч0() {
      this.Жl(false);
      this.ЗП.reset(0.0F);
      this.height = this.лы ? 44.0F : 38.0F;
   }

   public void Жж(float var1) {
      this.Ч1();
      this.ЗП.update(this.isSettingsExpanded() ? 1.0F : 0.0F);
      float var2 = 0.0F;
      if (this.ЗП.getValue() > 0.01F) {
         for (SettingsWidget var4 : this.settingWidgets) {
            var4.setWidth(this.width - 28.0F);
            var4.updateLayout();
            var4.getVisibilityAnimation().configure(0.0F, 1.0F, 0.2F, FloatEasings.SINE_OUT, var1);
            var2 += (var4.getHeight() + 6.0F) * var4.getVisibilityAnimation().getEasedValue();
         }

         var2 += 6.0F;
      }

      this.height = (float)(this.лы ? 44 : 38) + var2 * Math.clamp(this.ЗП.getValue(), 0.0F, 1.0F);
   }

   public void Ч8() {
      this.Ч1();
      this.expanded = false;
      this.ЗП.reset(this.screen.areSettingsPinned() && !this.settingWidgets.isEmpty() ? 1.0F : 0.0F);
      this.З必.reset(this.module.isEnabled() ? 1.0F : 0.0F);

      for (SettingsWidget var2 : this.settingWidgets) {
         float var3 = var2.getSetting().getVisibility().getAsBoolean() ? 1.0F : 0.0F;
         var2.getVisibilityAnimation().setCurrent(var3);
         var2.getVisibilityAnimation().setPrevious(var3);
         var2.getVisibilityAnimation().setEasedValue(var3);
         var2.tickAnimations();
      }

      this.Жж(1.0F);
   }

   public String Лц() {
      return this.Лт;
   }

   public void Жl(boolean var1) {
      this.expanded = var1 && !this.settingWidgets.isEmpty();
      if (!this.isSettingsExpanded()) {
         this.ЧЭ();
      }
   }

   @Override
   public boolean handleSettingsClick(float mouseX, float mouseY, int button) {
      if (!this.isSettingsExpanded()) {
         return false;
      } else {
         boolean var4 = false;

         for (SettingsWidget var6 : this.settingWidgets) {
            if (var6.handleOverlayClick(mouseX, mouseY, button)) {
               var4 = true;
               break;
            }
         }

         return var4;
      }
   }

   public long method_435__long() {
      return this.必1;
   }

   public long method_441__long() {
      return this.必н;
   }

   private float method_36_41f() {
      return this.x + this.width - 45.0F - GuiRenderContext.getTextWidth(SdfFonts.medium(), this.Л6(), 10) - 26.0F - 16.0F;
   }

   public TimedAnimation ь() {
      return this.З必;
   }

   private float method_36_411() {
      return this.лы ? 44.0F : 38.0F;
   }

   public ModuleCard(Module module, ModuleBrowserScreen screen) {
      super(screen);
      this.module = module;
      this.height = 33.0F;
      this.width = 296.0F;
      this.Чй();
   }

   private String Л6() {
      int var1 = this.module.getKeyBinding().getKeyCode();
      if (var1 < 0) {
         return ЕН8;
      } else {
         String var2 = KeyDisplayNames.getLabel(var1).toUpperCase(Locale.ROOT);
         return var2.isEmpty() ? "K" + var1 : var2;
      }
   }

   public float method_36_42e() {
      return this.А诶;
   }

   private List<Setting<?>> Жа() {
      if (this.module instanceof EntityESPModule var1 && this.screen.isPlayerVisualsView()) {
         ArrayList var5 = new ArrayList();

         for (Setting var4 : this.screen.selectedVisualSettings().getSettings()) {
            var5.add(var4);
         }

         return var5;
      }

      return this.module.getDisplaySettings();
   }

   public void Жы(boolean var1) {
      this.лы = var1;
   }

   @Override
   public void renderOverlay(float mouseX, float mouseY, float delta) {
      if (this.ЗП.getValue() > 0.01F) {
         float var4 = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(var4 * this.ЗП.getValue());

         for (SettingsWidget var6 : this.settingWidgets) {
            if (var6.getSetting().getVisibility().getAsBoolean()
               && this.screen.intersectsModuleViewport(var6.getX(), var6.getY(), var6.getWidth(), var6.getHeight())) {
               var6.renderOverlay(mouseX, mouseY, delta);
            } else {
               var6.resetInteraction();
            }
         }

         GuiRenderContext.setOpacity(var4);
      }
   }

   public boolean isExpanded() {
      return this.expanded;
   }

   @Override
   public void render(float mouseX, float mouseY, float delta) {
      this.З必.update(this.module.isEnabled() ? 1.0F : 0.0F);
      this.Зл.update(this.module.isFavorite() ? 1.0F : 0.0F);
      boolean var4 = ScreenProjection.containsPoint(
         (double)mouseX, (double)mouseY, (double)this.x, (double)this.y, (double)this.width, (double)(this.method_36_411() - 3.0F)
      );
      this.ЗД.update(!var4 && !this.module.isFavorite() ? 0.0F : 1.0F);
      this.Зф.update(var4 ? 1.0F : 0.0F);
      float var5 = Math.clamp(this.ЗП.getValue(), 0.0F, 1.0F);
      if (!this.лы) {
         GuiRenderContext.drawRoundedRect(
            this.x, this.y, this.width, this.height, WindowThemePalette.negativeRadius(32.0F), WindowThemePalette.getTranslucentBackground()
         );
         GuiRenderContext.drawOutline(
            this.x, this.y, this.width, this.height, 1.0F, WindowThemePalette.negativeRadius(32.0F), WindowThemePalette.getOutlineColor()
         );
      }

      float var6 = Math.clamp((float)(this.必н - System.nanoTime()) / 6.0E8F, 0.0F, 1.0F);
      if (var6 > 0.0F) {
         int var7 = WindowThemePalette.getColor(ThemeColorRole.MAIN);
         GuiRenderContext.drawRoundedRect(
            this.x + 1.0F, this.y + 1.0F, this.width - 2.0F, this.method_36_411() - 4.0F, 5.0F, ColorUtils.withOpacity(var7, 0.18F * var6)
         );
         GuiRenderContext.drawOutline(
            this.x + 1.0F, this.y + 1.0F, this.width - 2.0F, this.method_36_411() - 4.0F, 1.0F, 5.0F, ColorUtils.withOpacity(var7, 0.9F * var6)
         );
      }

      if (var5 > 0.01F && !this.settingWidgets.isEmpty()) {
         GuiRenderContext.drawRoundedRect(
            this.x + 14.0F,
            this.y + this.method_36_411() - 1.0F,
            this.width - 28.0F,
            1.0F,
            0.5F,
            ColorUtils.withOpacity(WindowThemePalette.getDividerColor(), 0.3F * var5)
         );
      }

      float var40 = this.y + (float)(this.лы ? 2 : 0);
      String var8 = Localization.translate(this.module.getName());
      int var9 = this.module.getKeyBinding().getKeyCode();
      String var10 = this.Л6();
      float var11 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var10, 10) + 26.0F;
      float var12 = this.x + this.width - 45.0F - var11;

      while (var8.length() > 1 && GuiRenderContext.getTextWidth(SdfFonts.medium(), var8, 14) > this.method_36_41f() - this.x - 40.0F) {
         var8 = var8.substring(0, var8.length() - 1);
      }

      int var13 = WindowThemePalette.getColor(ThemeColorRole.MAIN);
      String var14 = ModuleBrowserScreen.categoryIcon(this.module.getCategory());
      float var15 = SdfFonts.icons().getRenderer().getGlyphWidth(var14.codePointAt(0), 12.0F);
      float var16 = var15 > 14.0F ? 168.0F / var15 : 12.0F;
      var15 = SdfFonts.icons().getRenderer().getGlyphWidth(var14.codePointAt(0), var16);
      float var17 = GuiRenderContext.getTextCenteredY(
         SdfFonts.icons(), var14, var40 + 10.0F + SdfFonts.medium().getRenderer().getTextVerticalCenter(var8, 14.0F), var16
      );
      GuiRenderContext.drawStyledText(SdfFonts.icons(), var14, this.x + 26.0F - var15, var17, var16, var13, 0.0F, 0.5F, 1.0F);
      GuiRenderContext.drawText(SdfFonts.medium(), var8, this.x + 30.0F, var40 + 10.0F, 14, WindowThemePalette.getColor(ThemeColorRole.TEXT));
      GuiRenderContext.drawRoundedRect(var12, var40 + 10.0F, var11, 20.0F, 5.0F, ColorUtils.packArgb(38, 38, 38, 5.0));
      GuiRenderContext.drawOutline(var12, var40 + 10.0F, var11, 20.0F, 1.0F, 5.0F, ColorUtils.packArgb(128, 128, 128, 35.0));
      int var18 = var9 < 0
         ? ColorUtils.lerpRgbaVector(WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT), WindowThemePalette.getColor(ThemeColorRole.BACKGROUND), 0.4F)
         : KeybindConflicts.getBindingTextColor(var9, false, WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT), var13);
      GuiRenderContext.drawText(SdfFonts.icons(), ЕЗО, var12 + 4.0F, GuiRenderContext.getTextCenteredY(SdfFonts.icons(), ЕЗЬ, var40 + 20.0F, 12.0F), 12, var18);
      GuiRenderContext.drawText(
         SdfFonts.medium(), var10, var12 + 18.0F, GuiRenderContext.getTextCenteredY(SdfFonts.medium(), var10, var40 + 20.0F, 11.0F), 11, var18
      );
      int var19 = ColorUtils.lerpRgbaVector(WindowThemePalette.getInactiveStateColor(), var13, this.З必.getValue());
      GuiRenderContext.drawRoundedRect(this.x + this.width - 38.0F, var40 + 12.0F, 26.0F, 16.0F, 6.0F, var19);
      int var20 = ColorUtils.lerpRgbaVector(WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT), -1, this.З必.getValue());
      GuiRenderContext.drawRoundedRect(this.x + this.width - 36.0F + 10.0F * this.З必.getValue(), var40 + 14.0F, 12.0F, 12.0F, 5.0F, var20);
      if (this.З必.getValue() > 0.01F) {
         GuiRenderContext.drawText(
            SdfFonts.icons(),
            ЕЗш,
            this.x + this.width - 35.0F + 10.0F * this.З必.getValue(),
            var40 + 16.0F,
            8,
            ColorUtils.withOpacity(var13, this.З必.getValue())
         );
      }

      float var21 = Math.clamp(this.ЗД.getValue(), 0.0F, 1.0F);
      if (var21 > 0.001F) {
         int var22 = ColorUtils.lerpRgbaVector(WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT), var13, this.Зл.getValue());
         GuiRenderContext.drawStar(
            this.method_36_41f() - 3.0F * (1.0F - var21),
            var40 + 20.0F,
            5.5F * (0.8F + 0.2F * var21),
            ColorUtils.withOpacity(var22, (float)ColorUtils.alpha(var22) / 255.0F * var21)
         );
      }

      if (KeybindConflicts.hasAnyConflictingBinding(this.module)) {
         GuiRenderContext.drawOutline(this.x + this.width - 39.0F, var40 + 13.0F, 26.0F, 16.0F, 1.0F, 8.0F, ColorUtils.packArgb(255, 92, 92, 220.0));
      }

      float var42 = GuiRenderContext.getScissor().x;
      float var23 = GuiRenderContext.getScissor().y;
      float var24 = GuiRenderContext.getScissor().z;
      float var25 = GuiRenderContext.getScissor().w;
      float var26 = Math.max(this.x, var42);
      float var27 = Math.max(this.y, var23);
      float var28 = Math.min(this.x + this.width, var42 + var24);
      float var29 = Math.min(this.y + this.height, var23 + var25);
      GuiRenderContext.setScissor(var26, var27, Math.max(0.0F, var28 - var26), Math.max(0.0F, var29 - var27));
      float var30 = 0.0F;
      if (this.ЗП.getValue() > 0.01F) {
         float var31 = GuiRenderContext.getOpacity();
         int var32 = 0;

         for (SettingsWidget var34 : this.settingWidgets) {
            float var35 = this.settingWidgets.size() <= 1 ? 0.0F : (float)var32 / (float)(this.settingWidgets.size() - 1);
            float var36 = Math.clamp(var5 * 1.5F - var35 * 0.5F, 0.0F, 1.0F);
            float var37 = 0.0F;
            float var38 = (1.0F - var36) * 3.0F;
            float var39 = 0.0F;
            var34.setX(this.x + 14.0F + var37);
            var34.setY(this.y + this.method_36_411() + var30 * var5 + var38 - var39);
            var34.setWidth(this.width - 28.0F - var37 * 2.0F);
            GuiRenderContext.setOpacity(var31 * var36 * var34.getVisibilityAnimation().getEasedValue());
            if (var34.getVisibilityAnimation().isVisible()
               && this.screen.intersectsModuleViewport(var34.getX(), var34.getY(), var34.getWidth(), var34.getHeight())) {
               var34.render(mouseX, mouseY, delta);
            }

            var30 += (var34.getHeight() + 6.0F) * var34.getVisibilityAnimation().getEasedValue();
            var32++;
         }

         GuiRenderContext.setOpacity(var31);
      }

      GuiRenderContext.setScissor(var42, var23, var24, var25);
   }

   public void Чж() {
      if (!this.settingWidgets.isEmpty() && !this.screen.areSettingsPinned()) {
         this.expanded = true;
         this.screen.focusModule(this);
      }
   }

   @Override
   public void tick() {
      if (this.ЗП.getValue() > 0.01F) {
         for (SettingsWidget var2 : this.settingWidgets) {
            var2.getVisibilityAnimation().tick(var2.getSetting().getVisibility().getAsBoolean());
            var2.tickAnimations();
         }
      }
   }

   @Override
   public void mouseReleased(float mouseX, float mouseY, int button) {
      if (this.isSettingsExpanded() && this.ЗП.getValue() > 0.01F) {
         for (SettingsWidget var5 : this.settingWidgets) {
            var5.mouseReleased(mouseX, mouseY, button);
         }
      }
   }

   public boolean щН() {
      return this.лы;
   }

   public void Чй() {
      this.settingWidgets.clear();
      boolean var1 = this.Жа().stream().filter(ActionSetting.class::isInstance).map(ActionSetting.class::cast).anyMatch(ActionSetting::method_35_446);

      for (Setting var3 : this.Жа()) {
         if (var3 instanceof ActionSetting var4) {
            Runnable var15 = var4.getAction();
            this.settingWidgets.add(new ActionSettingWidget(var4, var15));
         } else if (!var1) {
            if (var3 instanceof MinMaxSetting range) {
               this.settingWidgets.add(new MinMaxWidget(range));
            } else if (var3 instanceof BooleanSetting var5) {
               this.settingWidgets.add(new BooleanSettingWidget(var5));
            } else if (var3 instanceof KeybindSetting var6) {
               this.settingWidgets.add(new KeybindSettingWidget(var6, this.module));
            } else if (var3 instanceof ColorSetting var7) {
               this.settingWidgets.add(new ColorSettingWidget(var7));
            } else if (var3 instanceof SliderSetting var8) {
               this.settingWidgets.add(new SliderSettingWidget(var8));
            } else if (var3 instanceof TextSetting var9) {
               this.settingWidgets.add(new TextSettingWidget(var9));
            } else if (var3 instanceof WorldTimeSetting var10) {
               this.settingWidgets.add(new WorldTimeSettingWidget(var10));
            } else if (var3 instanceof ModeSetting var11) {
               this.settingWidgets.add(new ModeSettingWidget(var11));
            } else if (var3 instanceof MultiToggleSetting var12) {
               this.settingWidgets.add(new MultiToggleSettingWidget(var12));
            } else if (var3 instanceof Vector2Setting var13) {
               this.settingWidgets.add(new Vector2SettingWidget(var13));
            } else if (var3 instanceof SettingLabel var14) {
               this.settingWidgets.add(new SettingLabelWidget(var14));
            }
         }
      }

      this.Лт = this.Л4();
      if (this.settingWidgets.isEmpty()) {
         this.expanded = false;
      }
   }

   private void ЖХ(boolean var1) {
      if (ClickGuiConfig.areHintsEnabled()) {
         long var2 = System.nanoTime();
         float var4 = this.必1 == 0L ? 0.016666668F : Math.clamp((float)(var2 - this.必1) / 1.0E9F, 0.0F, 0.05F);
         this.必1 = var2;
         float var5 = Math.clamp(this.Зф.getValue(), 0.0F, 1.0F);
         if (!var1 && !(var5 > 0.001F)) {
            this.А诶 = 0.0F;
         } else {
            this.А诶 += var4 * 38.0F;
         }

         float var6 = this.x + 13.0F;
         float var7 = this.y + 29.0F;
         float var8 = this.width - 26.0F;
         float var9 = 18.0F;
         String var10 = Localization.translate(this.module.getDescription());
         if (GuiRenderContext.getTextWidth(SdfFonts.medium(), var10, 13) > var8) {
            GuiRenderContext.pushScissor(var6, var7, var8, var9);
            int var11 = (int)(255.0F * (1.0F - var5));
            if (var11 > 0) {
               GuiRenderContext.drawText(
                  SdfFonts.medium(),
                  var10,
                  var6 + var5 * 8.0F,
                  this.y + 32.0F,
                  13,
                  ColorUtils.withOpacity(
                     WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT), WindowThemePalette.getAlpha(ThemeColorRole.SUR_TEXT) / 255.0F * (1.0F - var5)
                  )
               );
            }

            int var12 = (int)(255.0F * var5);
            if (var12 > 0) {
               float var13 = GuiRenderContext.getTextWidth(SdfFonts.medium(), var10, 13);
               float var14 = Math.max(1.0F, var13 + 42.0F);
               float var15 = var6 - this.А诶 % var14;
               int var16 = (int)Math.ceil((double)(var8 / var14)) + 3;

               for (int var17 = 0; var17 <= var16; var17++) {
                  GuiRenderContext.drawText(
                     SdfFonts.medium(),
                     var10,
                     var15 + (float)var17 * var14,
                     this.y + 32.0F,
                     13,
                     ColorUtils.withOpacity(
                        WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT), WindowThemePalette.getAlpha(ThemeColorRole.SUR_TEXT) / 255.0F * var5
                     )
                  );
               }
            }

            GuiRenderContext.popScissor();
         } else {
            GuiRenderContext.drawText(SdfFonts.medium(), var10, var6, this.y + 32.0F, 13, WindowThemePalette.getColor(ThemeColorRole.SUR_TEXT));
         }
      }
   }

   @Override
   public void charTyped(String text, int codePoint, int modifiers) {
      if (this.isSettingsExpanded() && this.ЗП.getValue() > 0.01F) {
         for (SettingsWidget var5 : this.settingWidgets) {
            var5.charTyped(text, codePoint, modifiers);
         }
      }
   }

   private String Л4() {
      StringBuilder var1 = new StringBuilder();
      if (this.module instanceof EntityESPModule && this.screen.isPlayerVisualsView()) {
         var1.append(this.screen.selectedVisualSettings().getConfigKey()).append('\n');
      }

      for (Setting var3 : this.Жа()) {
         var1.append(var3.getName()).append('\u0000').append(var3.getClass().getName()).append('\n');
      }

      return var1.toString();
   }

   public boolean isSettingsExpanded() {
      return !this.settingWidgets.isEmpty() && (this.expanded || this.screen.areSettingsPinned());
   }

   public TimedAnimation method_37__TimedAnimation_1vb7k8n() {
      return this.ЗД;
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(this.method_36_41f() - 11.0F), (double)(this.y + 8.0F), 22.0, 26.0)
         && button == 0) {
         this.module.toggleFavorite();
         DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
      } else {
         if (ScreenProjection.containsPoint(
            (double)mouseX, (double)mouseY, (double)this.x, (double)this.y, (double)this.width, (double)(this.method_36_411() - 3.0F)
         )) {
            if (button == 0) {
               this.module.toggle();
               DimasikClient.getInstance().getManagers().getConfigs().getModules().save();
               return;
            }

            if (button == 1 && !this.settingWidgets.isEmpty() && !this.screen.areSettingsPinned()) {
               this.expanded = !this.expanded;
               if (this.expanded) {
                  this.screen.focusModule(this);
               } else {
                  this.ЧЭ();
                  this.screen.clearFocusedModule();
               }
            } else if (button == 2) {
               for (ModuleBindingPopup var5 : this.screen.getBinds()) {
                  var5.close();
                  if (var5.getModule() == this.module) {
                     return;
                  }
               }

               float var10 = 184.0F;
               float var12 = 112.0F;
               float var6 = mouseX + 10.0F;
               float var7 = mouseY - 10.0F;
               float var8 = this.screen.getGuiX() + this.screen.getGuiWidth();
               float var9 = this.screen.getGuiY() + this.screen.getGuiHeight();
               if (var6 + var10 > var8 - 8.0F) {
                  var6 = mouseX - var10 - 10.0F;
               }

               if (var7 + var12 > var9 - 8.0F) {
                  var7 = var9 - var12 - 8.0F;
               }

               if (var7 < this.screen.getGuiY() + 8.0F) {
                  var7 = this.screen.getGuiY() + 8.0F;
               }

               this.screen.getBinds().add(new ModuleBindingPopup(this.module, var6, var7, var10, var12));
            }
         }

         if (this.isSettingsExpanded() && this.ЗП.getValue() > 0.01F) {
            for (SettingsWidget var13 : this.settingWidgets) {
               if (var13.getVisibilityAnimation().isVisible()) {
                  var13.mouseClicked(mouseX, mouseY, button);
               }
            }
         }
      }
   }

   private void ЧЭ() {
      for (SettingsWidget var2 : this.settingWidgets) {
         var2.resetInteraction();
      }
   }

   private void Ч1() {
      String var1 = this.Л4();
      if (!var1.equals(this.Лт)) {
         this.Чй();
      }
   }

   @Override
   public void keyReleased(int keyCode) {
      for (SettingsWidget var3 : this.settingWidgets) {
         var3.keyReleased(keyCode);
      }
   }

   public void Чф() {
      this.ЧЭ();
   }
}
