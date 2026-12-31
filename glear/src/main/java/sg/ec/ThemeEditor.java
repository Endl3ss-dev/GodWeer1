package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Vector2f;

public class ThemeEditor {
   private static final String ЩФ6 = new String("Кастомизируй свой стиль");
   private final List<ColorSettingWidget> З9 = new ArrayList<>();
   private final Map<String, int[]> Н必 = new LinkedHashMap<>();
   private final GuiViewportContext guiViewportContext;
   private final ThemeBrowserPanel field_417__uPqXEkuyWYDs2JS4_434r1o;
   private final TimedAnimation Еп = new TimedAnimation(0.0F, 10.0F);
   private final ThemePresetCreateDialog field_417__C_6WVxGzMk1YfyQXIe_m0svvs = new ThemePresetCreateDialog(this);
   private final ThemePresetGallery field_417__lcyJhpeWil6tWUTJ_1ve1oul = new ThemePresetGallery(this);
   private final TimedAnimation ЕЫ = new TimedAnimation(0.0F, 10.0F);
   private final TimedAnimation Е诶 = new TimedAnimation(0.0F, 5.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation ЕБ = new TimedAnimation(0.0F, 10.0F);
   public boolean ПТ = false;
   public boolean ПЧ = false;
   private ThemeRegistry themeRegistry;
   private float зф;
   private float зл;
   private float зД;
   private float зШ;
   private boolean Пв;
   private float зР;
   private long хЧ = System.nanoTime();
   private long хв = this.хЧ;
   private static final float ЩФЮ = 10.0F;
   private static final float ЩФъ = 10.0F;
   private static final float ЩФЛ = 5.0F;
   private static final float ЩФO = 10.0F;
   private static final float ЩФТ = 18.0F;
   private static final float ЩФЧ = 56.0F;
   private static final float ЩФв = 200.0F;
   private static final float ЩФж = 574.0F;
   private static final float ЩФщ = 12.0F;
   private static final float ЩФ7 = 26.0F;
   private static final float ЩФl = 114.0F;
   private static final float ЩФо = 56.0F;
   private static final float ЩФЪ = 122.0F;
   private static final float ЩФй = 0.08F;
   private static final float ЩФЯ = 0.34F;
   private static final float ЩФЦ = 34.0F;
   private static final float ЩФ4 = 78.0F;
   private static final float ЩФя = 118.0F;
   private static final float ЩФ5 = 24.0F;
   private static final float ЩФэ = 12.0F;
   private static final float ЩФ2 = 6.0F;
   private static final String ЩФи = new String("Кастомизируй свой стиль");
   private static final float ЩФ8 = 12.0F;
   private static final float ЩФю = 8.0F;
   private static final double ЩФм = 255.0;
   private static final float ЩФь = 14.0F;
   private static final String ЩФК = new String("Готовые темы");
   private static final float ЩФе = 14.0F;
   private static final float ЩФМ = 8.0F;
   private static final float ЩФч = 12.0F;
   private static final float ЩФп = 10.0F;
   private static final double ЩФЫ = 255.0;
   private static final float ЩФ诶 = 8.0F;
   private static final double ЩФБ = 28.0;
   private static final double ЩФ西 = 13.0;
   private static final String ЩФ弟 = new String("Готовые темы");
   private static final String ЩЮЭ = new String("Создать пресет");
   private static final float ЩФО = 12.0F;
   private static final float ЩФВ = 4.5F;
   private static final double ЩФЬ = 255.0;
   private static final double ЩФУ = 255.0;
   private static final float ЩФб = 10.0F;
   private static final double ЩФС = 13.0;
   private static final float ЩФд = 4.0F;
   private static final float ЩФИ = 24.0F;
   private static final float ЩФ9 = 36.0F;
   private static final float ЩФк = 48.0F;
   private static final double ЩФ3 = 13.0;
   private static final float ЩФ衣 = 44.0F;
   private static final float ЩФХ = 6.0F;
   private static final float ЩФ1 = 6.0F;
   private static final float ЩФн = 0.13F;
   private static final float ЩФ_ = 0.026F;
   private static final float ЩФ0 = 0.26F;
   private static final float ЩФу = 12.0F;
   private static final float ЩФI = 18.0F;
   private static final float ЩФы = 6.0F;
   private static final float ЩФш = 8.0F;
   private static final float ЩФц = 32.0F;
   private static final float ЩЮЕ = 22.0F;
   private static final float ЩЮЗ = 6.0F;
   private static final float ЩЮН = 9.0F;
   private static final float ЩЮЩ = 3.0F;
   private static final float ЩЮа = 1.5F;
   private static final float ЩЮс = 0.01F;
   private static final float ЩЮх = 255.0F;
   private static final float ЩЮ必 = 0.5F;
   private static final float ЩЮП = 150.0F;
   private static final float ЩЮф = 0.5F;
   private static final float ЩЮл = 75.0F;
   private static final float ЩЮД = 0.01F;
   private static final float ЩЮШ = 255.0F;
   private static final float ЩЮР = 0.3F;
   private static final float ЩЮз = 34.0F;
   private static final float ЩЮр = 124.0F;
   private static final float ЩЮГ = 12.0F;
   private static final float ЩЮт = 46.0F;
   private static final float ЩЮА = 30.0F;
   private static final float ЩЮг = 10.0F;
   private static final double ЩЮЖ = 13.0;
   private static final String ЩЮъ = new String("}");
   private static final float ЩЮЙ = 12.0F;
   private static final float ЩЮФ = 40.0F;
   private static final double ЩЮЮ = 255.0;
   private static final String ЩЮO = new String("}");
   private static final float ЩЮЛ = 12.0F;
   private static final String ЩЮм = new String("{");
   private static final float ЩЮТ = 14.0F;
   private static final float ЩЮЧ = 39.0F;
   private static final double ЩЮв = 255.0;
   private static final float ЩЮж = 0.07F;
   private static final float ЩЮщ = 0.045F;
   private static final float ЩЮ7 = 0.3F;
   private static final float ЩЮl = -20.0F;
   private static final float ЩЮо = 20.0F;
   private static final float ЩЮЪ = 18.0F;
   private static final float ЩЮй = 52.0F;
   private static final float ЩЮЯ = 52.0F;
   private static final float ЩЮЦ = 10.0F;
   private static final double ЩЮ4 = 13.0;
   private static final float ЩЮя = 12.0F;
   private static final float ЩЮ5 = 8.0F;
   private static final double ЩЮэ = 255.0;
   private static final double ЩЮ2 = 255.0;
   private static final float ЩЮ6 = 12.0F;
   private static final float ЩЮ8 = 28.0F;
   private static final double ЩЮю = 255.0;
   private static final String ЩЮи = new String("{");
   private static final float ЩЮь = 12.0F;
   private static final String ЩъЕ = new String("...");
   private static final float ЩЮе = 12.0F;
   private static final float ЩЮМ = 8.0F;
   private static final double ЩЮч = 255.0;
   private static final float ЩЮп = 60.0F;
   private static final float ЩЮЫ = 0.3F;
   private static final float ЩЮ诶 = 34.0F;
   private static final float ЩЮБ = 124.0F;
   private static final float ЩЮ西 = 78.0F;
   private static final double ЩЮК = 30.0;
   private static final float ЩЮ弟 = 0.08F;
   private static final float ЩЮО = 0.34F;
   private static final float ЩЮВ = 34.0F;
   private static final float ЩЮЬ = 118.0F;
   private static final float ЩЮУ = 24.0F;
   private static final float ЩЮб = 12.0F;
   private static final float ЩЮС = 78.0F;
   private static final float ЩЮд = 6.0F;
   private static final float ЩЮИ = 12.0F;
   private static final float ЩЮ9 = 0.07F;
   private static final float ЩЮк = 0.045F;
   private static final float ЩЮ3 = 0.3F;
   private static final float ЩЮ衣 = -20.0F;
   private static final float ЩЮХ = 20.0F;
   private static final float ЩЮ1 = 18.0F;
   private static final float ЩЮн = 52.0F;
   private static final double ЩЮ_ = 52.0;
   private static final float ЩЮ0 = 60.0F;
   private static final float ЩЮу = 122.0F;
   private static final float ЩЮI = 13.0F;
   private static final float ЩЮы = 122.0F;
   private static final double ЩЮш = 12.0;
   private static final float ЩЮц = 1.0E9F;
   private static final String ЩъЮ = new String("Interface");
   private static final float ЩъЗ = 0.5F;
   private static final float ЩъН = 0.5F;
   private static final float ЩъЩ = 0.5F;
   private static final float Щъа = 0.5F;
   private static final float Щъс = 0.3F;
   private static final float Щъх = 34.0F;
   private static final float Щъ必 = 124.0F;
   private static final float ЩъП = 12.0F;
   private static final float Щъф = 124.0F;
   private static final float Щъл = 12.0F;
   private static final float ЩъД = 124.0F;
   private static final float ЩъШ = 42.0F;
   private static final float ЩъР = 0.08F;
   private static final float Щъз = 0.34F;
   private static final float Щър = 34.0F;
   private static final float ЩъГ = 122.0F;
   private static final float Щът = 42.0F;
   private static final float ЩъА = 28.0F;
   private static final float Щъг = 122.0F;
   private static final float ЩъЖ = 122.0F;
   private static final float ЩъЭ = 0.5F;
   private static final int ЩъЙ = 16777215;
   private static final int ЩъФ = 16777215;
   private static final String Щъъ = new String("Ocean");
   public static final EnumMap<ThemeColorRole, ColorSetting> field_430__EnumMap_xyhovv = new EnumMap<>(ThemeColorRole.class);

   public List<ColorSettingWidget> кМ() {
      return this.З9;
   }

   private float method_37_426() {
      return this.guiViewportContext.getGuiHeight() - 114.0F;
   }

   public void жш() {
      this.Пв = false;
      long var1 = System.nanoTime();
      this.хЧ = var1;
      this.хв = var1;
   }

   public float method_37_435() {
      return this.зШ;
   }

   public ThemePalette м(ThemePresets.Preset var1) {
      return this.м(
         var1,
         this.guiViewportContext.getGuiX() + this.guiViewportContext.getGuiWidth() * 0.5F,
         this.guiViewportContext.getGuiY() + this.guiViewportContext.getGuiHeight() * 0.5F
      );
   }

   private float method_37_422() {
      return this.guiViewportContext.getGuiX() + this.guiViewportContext.getGuiWidth() - 26.0F - this.method_37_434();
   }

   public boolean method_39(float var1, float var2, double var3) {
      if (!(this.guiViewportContext instanceof ModuleBrowserScreen)) {
         if (this.ПЧ) {
            return this.field_417__lcyJhpeWil6tWUTJ_1ve1oul.о(var1, var2, var3);
         } else if (this.ПТ) {
            return true;
         } else {
            float var5 = this.guiViewportContext.getGuiY();
            float var6 = this.х(this.хЧ, 0.0F, 0.3F);
            float var7 = this.method_37_42b() - 34.0F * (1.0F - var6);
            if (ScreenProjection.containsPoint(
               (double)var1,
               (double)var2,
               (double)var7,
               (double)(var5 + 124.0F),
               (double)this.method_37_44a(),
               (double)(var5 + this.guiViewportContext.getGuiHeight() - 12.0F - (var5 + 124.0F))
            )) {
               float var11 = var5 + this.guiViewportContext.getGuiHeight() - 12.0F - (var5 + 124.0F);
               float var12 = this.themeRegistry.isEmpty() ? 0.0F : (float)(this.themeRegistry.size() * 60 - 8);
               float var13 = Math.max(0.0F, var12 - var11);
               if (var13 <= 0.0F) {
                  this.зл = 0.0F;
                  return true;
               } else {
                  this.зл += (float)var3 * 42.0F;
                  this.зл = Math.clamp(this.зл, -var13, 0.0F);
                  return true;
               }
            } else {
               float var8 = this.х(this.хв, 0.08F, 0.34F);
               float var9 = this.method_37_434() + 34.0F * (1.0F - var8);
               if (ScreenProjection.containsPoint(
                  (double)var1, (double)var2, (double)var9, (double)(var5 + 122.0F), (double)this.method_37_422(), (double)this.method_37_5f()
               )) {
                  float var10 = Math.max(0.0F, this.зШ - this.method_37_5f());
                  if (var10 <= 0.0F) {
                     this.зД = 0.0F;
                     return true;
                  } else {
                     this.зД += (float)var3 * 42.0F;
                     this.зД = Math.clamp(this.зД, -var10, 0.0F);
                     return true;
                  }
               } else {
                  return false;
               }
            }
         }
      } else {
         return this.ПТ || this.field_417__uPqXEkuyWYDs2JS4_434r1o.ч(var1, var2, var3);
      }
   }

   public ThemePresetCreateDialog method_43c__C_6WVxGzMk1YfyQXIe_m0svvs() {
      return this.field_417__C_6WVxGzMk1YfyQXIe_m0svvs;
   }

   public ThemePalette method_37__ThemePalette_zqeciz(String var1) {
      ThemePalette var2 = this.themeRegistry.create(var1);
      if (this.guiViewportContext instanceof ModuleBrowserScreen) {
         this.field_417__uPqXEkuyWYDs2JS4_434r1o.л(var2);
      }

      return var2;
   }

   public float method_37_41e() {
      return this.зР;
   }

   private void м(float var1, float var2, Runnable var3) {
      int[] var4 = this.themeRegistry.getColors();
      var3.run();
      Vector2f var5 = this.guiViewportContext.toScreenPosition(var1, var2);
      ThemeWaveRenderer.INSTANCE.start(var5.x, var5.y, var4, this.themeRegistry.getColors());
   }

   private float method_37_44a() {
      return (this.guiViewportContext.getGuiWidth() - this.guiViewportContext.getSidebarWidth() - 56.0F) * 200.0F / 574.0F;
   }

   private String Х(String var1, float var2, float var3) {
      if (var2 <= 0.0F) {
         return "";
      } else if (SdfFonts.medium().getRenderer().getWidth(var1, var3, 0.0F) <= var2) {
         return var1;
      } else {
         String var4 = ЩъЕ;
         float var5 = SdfFonts.medium().getRenderer().getWidth(var4, var3, 0.0F);
         if (var5 >= var2) {
            return var4;
         } else {
            int var6 = var1.length();

            while (var6 > 0) {
               var6 = var1.offsetByCodePoints(var6, -1);
               String var7 = var1.substring(0, var6) + var4;
               if (SdfFonts.medium().getRenderer().getWidth(var7, var3, 0.0F) <= var2) {
                  return var7;
               }
            }

            return var4;
         }
      }
   }

   private float method_37_5f() {
      return this.method_37_426() - 56.0F;
   }

   private float method_37_42b() {
      return this.guiViewportContext.getGuiX() + this.guiViewportContext.getSidebarWidth() + 18.0F;
   }

   private void ж1() {
      this.З9.clear();
      field_430__EnumMap_xyhovv.clear();
      this.themeRegistry = DimasikClient.getInstance().getManagers().getThemes();

      for (ThemeColorRole var4 : ThemeColorRole.values()) {
         ColorSetting var5 = this.themeRegistry.getColorSetting(var4);
         if (var5 == null) {
            throw new IllegalStateException("Не найден ColorSetting для " + var4);
         }

         field_430__EnumMap_xyhovv.put(var4, var5);
         this.З9.add(new ColorSettingWidget(var5));
      }
   }

   public static int Я(ThemeColorRole role) {
      int color = Н(role);
      if (!м(role)) return color;

      int alpha = ColorUtils.alpha(color);
      if (Ум()) return ThemePresets.rainbowColor(role, alpha);

      // Resolve each setting once per call, never across frames or theme edits.
      int primary = role == ThemeColorRole.MAIN ? color : Н(ThemeColorRole.MAIN);
      int secondary = role == ThemeColorRole.MAIN_TWO ? color : Н(ThemeColorRole.MAIN_TWO);
      if ((primary & 0xFFFFFF) == (secondary & 0xFFFFFF)) return color;
      float phase = role == ThemeColorRole.MAIN_TWO ? 0.5F : 0.0F;
      return ColorUtils.animateGradientWithAlpha(primary, secondary, phase, alpha);
   }

   public TimedAnimation method_423__TimedAnimation_1vb7k8n() {
      return this.ЕЫ;
   }

   public long method_8863__long() {
      return this.хв;
   }

   public TimedAnimation method_41d__TimedAnimation_1vb7k8n() {
      return this.Еп;
   }

   public ThemeBrowserPanel method_43c__uPqXEkuyWYDs2JS4_434r1o() {
      return this.field_417__uPqXEkuyWYDs2JS4_434r1o;
   }

   public float method_37_428() {
      return this.зф;
   }

   private static int х(ThemeColorRole var0, int var1) {
      if (var0 != null && var1 >>> 24 == 0) {
         if (!ЩъЮ.equals(var0.getGroup())) {
            return var1;
         } else {
            int[] var2 = BuiltinThemePalettes.getAll().get(Щъъ);
            if (var2 == null) {
               return var1;
            } else {
               int var3 = var0.ordinal();
               if (var3 >= 0 && var3 < var2.length) {
                  int var4 = var2[var3];
                  return var4 >>> 24 != 0 ? var4 : var1;
               } else {
                  return var1;
               }
            }
         }
      } else {
         return var1;
      }
   }

   private void къ(float var1) {
      float var2 = Math.max(0.0F, this.зШ - this.method_37_5f());
      float var3 = this.method_37_5f() - this.method_37_35();
      if (!(var2 <= 0.0F) && !(var3 <= 0.0F)) {
         float var4 = Math.clamp((var1 - this.зР - (this.guiViewportContext.getGuiY() + 122.0F)) / var3, 0.0F, 1.0F);
         float var5 = this.зД;
         this.зД = -var4 * var2;
         this.ЕБ.reset(this.зД);
         if (var5 != this.зД) {
            ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.SCROLL);
         }
      } else {
         this.зД = 0.0F;
         this.ЕБ.reset(0.0F);
         this.Пв = false;
      }
   }

   public TimedAnimation method_44f__TimedAnimation_1vb7k8n() {
      return this.ЕБ;
   }

   public void к5(boolean var1) {
      this.ПЧ = var1;
   }

   public ThemePalette м(ThemePresets.Preset var1, float var2, float var3) {
      if (var1 == null) {
         return null;
      } else {
         ThemePalette[] var4 = new ThemePalette[1];
         this.м(var2, var3, () -> var4[0] = this.themeRegistry.applyPreset(var1.getName(), var1.getColors(), var1.isRainbow()));
         this.хв = System.nanoTime();
         return var4[0];
      }
   }

   public ThemePresetGallery method_43c__lcyJhpeWil6tWUTJ_1ve1oul() {
      return this.field_417__lcyJhpeWil6tWUTJ_1ve1oul;
   }

   private float method_37_434() {
      return this.method_37_42b() + this.method_37_44a() + 12.0F;
   }

   public TimedAnimation С() {
      return this.Е诶;
   }

   private boolean м(ColorSettingWidget var1) {
      float var2 = this.guiViewportContext.getGuiY() + 122.0F;
      return var1.getY() + var1.getHeight() >= var2 && var1.getY() <= var2 + this.method_37_5f();
   }

   private void кЫ(float var1) {
      float var2 = this.зШ - this.method_37_5f();
      float var3 = this.method_37_35();
      float var4 = this.method_37_5f() - var3;
      float var5 = Math.clamp(-this.ЕБ.getValue() / var2, 0.0F, 1.0F);
      float var6 = this.guiViewportContext.getGuiY() + 122.0F + var4 * var5;
      this.зР = var1 >= var6 && var1 <= var6 + var3 ? var1 - var6 : var3 / 2.0F;
      this.Пв = true;
      this.къ(var1);
   }

   public float method_37_41f() {
      return this.зД;
   }

   public boolean кЕ(String var1) {
      boolean[] var2 = new boolean[1];
      this.м(
         this.guiViewportContext.getGuiX() + this.guiViewportContext.getGuiWidth() * 0.5F,
         this.guiViewportContext.getGuiY() + this.guiViewportContext.getGuiHeight() * 0.5F,
         () -> var2[0] = this.themeRegistry.selectByName(var1)
      );
      return var2[0];
   }

   public boolean ко(String var1) {
      return this.themeRegistry.deleteByName(var1);
   }

   private void г(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      float var5 = this.guiViewportContext.getGuiY();
      float var6 = this.х(this.хЧ, 0.0F, 0.3F);
      float var7 = this.method_37_42b() - 34.0F * (1.0F - var6);
      float var8 = var5 + 124.0F;
      float var9 = GuiRenderContext.getOpacity();
      float var10 = var5 + this.guiViewportContext.getGuiHeight() - 12.0F - var8;
      float var11 = this.themeRegistry.isEmpty() ? 0.0F : (float)(this.themeRegistry.size() * 60 - 8);
      float var12 = Math.max(0.0F, var11 - var10);
      this.зл = Math.clamp(this.зл, -var12, 0.0F);
      this.Еп.update(this.зл);
      float var13 = this.Еп.getValue();
      GuiRenderContext.setOpacity(var9 * var6);
      GuiRenderContext.drawOutline(var7, var8 - 46.0F, this.method_37_44a(), 30.0F, 1.0F, 10.0F, ColorUtils.packArgb(255, 255, 255, 13.0));
      GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(ЩЮЭ), var7 + 12.0F, var8 - 40.0F, 14, ColorUtils.packArgb(135, 135, 135, 255.0));
      GuiRenderContext.drawText(
         SdfFonts.icons(),
         ЩЮъ,
         var7 + this.method_37_44a() - 12.0F - SdfFonts.icons().getRenderer().getWidth(ЩЮO, 14.0F, 0.0F),
         var8 - 39.0F,
         14,
         ColorUtils.packArgb(135, 135, 135, 255.0)
      );
      GuiRenderContext.setOpacity(var9);
      GuiRenderContext.setScissor(var7, var8, this.method_37_44a(), var10);
      float var14 = var13;
      int var15 = 0;

      for (ThemePalette var17 : this.themeRegistry) {
         float var18 = this.х(this.хЧ, 0.07F + (float)Math.min(var15, 8) * 0.045F, 0.3F);
         float var19 = var7 + (var15 % 2 == 0 ? -20.0F : 20.0F) * (1.0F - var18);
         float var20 = var8 + var14 + 18.0F * (1.0F - var18);
         if (var20 + 52.0F >= var8 && var20 <= var8 + var10) {
            boolean var21 = var17 == this.themeRegistry.getCurrent();
            GuiRenderContext.setOpacity(var9 * var18);
            GuiRenderContext.drawOutline(var19, var20, this.method_37_44a(), 52.0F, 1.0F, 10.0F, ColorUtils.packArgb(255, 255, 255, 13.0));
            GuiRenderContext.drawText(
               SdfFonts.medium(),
               Localization.translate(var17.getName()),
               var19 + 12.0F,
               var20 + 8.0F,
               14,
               var21 ? ColorUtils.packArgb(255, 255, 255, 255.0) : ColorUtils.packArgb(175, 175, 175, 255.0)
            );
            GuiRenderContext.drawText(
               SdfFonts.medium(), "Author: " + var17.getAuthor(), var19 + 12.0F, var20 + 28.0F, 14, ColorUtils.packArgb(135, 135, 135, 255.0)
            );
            if (!var17.isEditable()) {
               GuiRenderContext.drawText(
                  SdfFonts.icons(),
                  ЩЮм,
                  var19 + this.method_37_44a() - 12.0F - SdfFonts.icons().getRenderer().getWidth(ЩЮи, 12.0F, 0.0F),
                  var20 + 8.0F,
                  12,
                  ColorUtils.packArgb(135, 135, 135, 255.0)
               );
            }

            GuiRenderContext.setOpacity(var9);
         }

         var14 += 60.0F;
         var15++;
      }

      GuiRenderContext.disableScissor();
   }

   public ThemeRegistry method_425__ThemeRegistry_n6eyj0() {
      return this.themeRegistry;
   }

   public boolean Ук() {
      return this.ПТ || this.ПЧ;
   }

   public void ку(boolean var1) {
      this.ПТ = var1;
   }

   private float х(long var1, float var3, float var4) {
      float var5 = (float)(System.nanoTime() - var1) / 1.0E9F - var3;
      float var6 = Math.clamp(var5 / var4, 0.0F, 1.0F);
      return (float)DoubleEasings.CUBIC_OUT.к((double)var6);
   }

   private float method_37_35() {
      float var1 = this.method_37_5f();
      return Math.min(var1, Math.max(28.0F, var1 * var1 / Math.max(1.0F, this.зШ)));
   }

   public long method_41a__long() {
      return this.хЧ;
   }

   public ThemePalette х(String var1, String var2) {
      ThemePalette var3 = this.themeRegistry.create(var1, var2);
      if (this.guiViewportContext instanceof ModuleBrowserScreen) {
         this.field_417__uPqXEkuyWYDs2JS4_434r1o.л(var3);
      }

      return var3;
   }

   public static boolean Ум() {
      DimasikClient var0 = DimasikClient.getInstance();
      return var0 != null && var0.getManagers() != null && var0.getManagers().getThemes() != null ? var0.getManagers().getThemes().isRainbow() : false;
   }

   public Map<String, int[]> method_41c__Map_i9eozg() {
      return this.Н必;
   }

   public boolean л(float var1, float var2, int var3) {
      if (this.guiViewportContext instanceof ModuleBrowserScreen) {
         return this.field_417__uPqXEkuyWYDs2JS4_434r1o.衣(var1, var2, var3);
      } else {
         float var4 = this.guiViewportContext.getGuiY();
         float var5 = this.х(this.хЧ, 0.0F, 0.3F);
         float var6 = this.method_37_42b() - 34.0F * (1.0F - var5);
         float var7 = var4 + 124.0F;
         if (this.ПЧ) {
            return this.field_417__lcyJhpeWil6tWUTJ_1ve1oul.Д(var1, var2, var3);
         } else {
            if (ScreenProjection.containsPoint((double)var1, (double)var2, (double)var6, (double)(var4 + 78.0F), (double)this.method_37_44a(), 30.0)) {
               this.ПТ = true;
            }

            float var8 = this.х(this.хв, 0.08F, 0.34F);
            float var9 = this.method_37_434() + 34.0F * (1.0F - var8);
            float var10 = 118.0F;
            float var11 = 24.0F;
            float var12 = var9 + this.method_37_422() - 12.0F - var10;
            float var13 = var4 + 78.0F + 6.0F;
            if (var3 == 0 && ScreenProjection.containsPoint((double)var1, (double)var2, (double)var12, (double)var13, (double)var10, (double)var11)) {
               this.field_417__lcyJhpeWil6tWUTJ_1ve1oul.method_39_433();
               this.ПЧ = true;
               return true;
            } else if (this.ПТ && this.field_417__C_6WVxGzMk1YfyQXIe_m0svvs.У(var1, var2, var3)) {
               return true;
            } else if (this.ПТ) {
               return false;
            } else {
               float var14 = var4 + this.guiViewportContext.getGuiHeight() - 12.0F - var7;
               float var15 = this.Еп.getValue();
               float var16 = var15;
               int var17 = 0;

               for (ThemePalette var19 : this.themeRegistry) {
                  float var20 = this.х(this.хЧ, 0.07F + (float)Math.min(var17, 8) * 0.045F, 0.3F);
                  float var21 = var6 + (var17 % 2 == 0 ? -20.0F : 20.0F) * (1.0F - var20);
                  float var22 = var7 + var16 + 18.0F * (1.0F - var20);
                  boolean var23 = var22 + 52.0F >= var7 && var22 <= var7 + var14;
                  if (var23 && ScreenProjection.containsPoint((double)var1, (double)var2, (double)var21, (double)var22, (double)this.method_37_44a(), 52.0)) {
                     if (var3 == 0) {
                        ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.THEME, (float)var17 / (float)Math.max(1, this.themeRegistry.size() - 1));
                        this.м(var1, var2, () -> this.themeRegistry.select(var19));
                        this.хв = System.nanoTime();
                     } else if (var3 == 1 && var19.isEditable()) {
                        this.themeRegistry.delete(var19);
                        float var24 = this.themeRegistry.isEmpty() ? 0.0F : (float)(this.themeRegistry.size() * 60 - 8);
                        float var25 = Math.max(0.0F, var24 - var14);
                        this.зл = Math.clamp(this.зл, -var25, 0.0F);
                     }

                     return true;
                  }

                  var16 += 60.0F;
                  var17++;
               }

               boolean var26 = ScreenProjection.containsPoint(
                  (double)var1, (double)var2, (double)var9, (double)(var4 + 122.0F), (double)this.method_37_422(), (double)this.method_37_5f()
               );
               if (this.themeRegistry.isEditable()) {
                  for (int var27 = this.З9.size() - 1; var27 >= 0; var27--) {
                     ColorSettingWidget var29 = this.З9.get(var27);
                     if (this.м(var29) && var29.handleOverlayClick(var1, var2, var3)) {
                        return true;
                     }
                  }
               }

               if (var3 == 0
                  && this.зШ > this.method_37_5f()
                  && ScreenProjection.containsPoint(
                     (double)var1, (double)var2, (double)(var9 + this.method_37_422() - 13.0F), (double)(var4 + 122.0F), 12.0, (double)this.method_37_5f()
                  )) {
                  this.кЫ(var2);
                  return true;
               } else if (this.themeRegistry.isEditable() && var26) {
                  boolean var28 = false;

                  for (ColorSettingWidget var31 : this.З9) {
                     boolean var32 = this.м(var31);
                     if (var32) {
                        if (var31.弟(var1, var2)) {
                           var28 = true;
                        }

                        var31.mouseClicked(var1, var2, var3);
                     }
                  }

                  return var28;
               } else {
                  return false;
               }
            }
         }
      }
   }

   public void method_30(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      if (this.guiViewportContext instanceof ModuleBrowserScreen) {
         this.field_417__uPqXEkuyWYDs2JS4_434r1o.и(var2, var3);
         this.зф = this.guiViewportContext.getModuleViewportHeight();
      } else {
         float var5 = this.guiViewportContext.getGuiY();
         float var6 = this.х(this.хв, 0.08F, 0.34F);
         float var7 = this.method_37_434() + 34.0F * (1.0F - var6);
         float var8 = var5 + 78.0F;
         float var9 = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(var9 * var6);
         ThemePalette var10 = this.themeRegistry.getCurrent();
         String var11 = var10 == null ? "" : Localization.translate(var10.getName());
         float var12 = 118.0F;
         float var13 = 24.0F;
         float var14 = var7 + this.method_37_422() - 12.0F - var12;
         float var15 = var8 + 6.0F;
         GuiRenderContext.drawText(SdfFonts.medium(), Localization.translate(ЩФ6), var7 + 12.0F, var8 + 8.0F, 14, ColorUtils.packArgb(135, 135, 135, 255.0));
         float var16 = var7 + 14.0F + SdfFonts.medium().getRenderer().getWidth(Localization.translate(ЩФи), 14.0F, 0.0F);
         float var17 = Math.max(0.0F, var14 - 8.0F - var16);
         String var18 = this.Х("{" + var11 + "}", var17, 12.0F);
         GuiRenderContext.drawText(SdfFonts.medium(), var18, var16, var8 + 10.0F, 12, ColorUtils.packArgb(90, 90, 90, 255.0));
         boolean var19 = ScreenProjection.containsPoint((double)var2, (double)var3, (double)var14, (double)var15, (double)var12, (double)var13);
         GuiRenderContext.drawOutline(var14, var15, var12, var13, 1.0F, 8.0F, ColorUtils.packArgb(255, 255, 255, var19 ? 28.0 : 13.0));
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            Localization.translate(ЩФК),
            var14 + (var12 - SdfFonts.medium().getRenderer().getWidth(Localization.translate(ЩФ弟), 12.0F, 0.0F)) / 2.0F,
            var15 + 4.5F,
            12,
            var19 ? ColorUtils.packArgb(220, 220, 220, 255.0) : ColorUtils.packArgb(135, 135, 135, 255.0)
         );
         GuiRenderContext.drawOutline(var7, var8, this.method_37_422(), this.method_37_426(), 1.0F, 10.0F, ColorUtils.packArgb(255, 255, 255, 13.0));
         float var20 = 4.0F * var6 * (1.0F - var6);
         GuiRenderContext.drawRoundedRect(var7 + 24.0F, var8 + 36.0F, this.method_37_422() - 48.0F, 1.0F, 0.0F, ColorUtils.packArgb(255, 255, 255, 13.0));
         float var21 = var8 + 44.0F;
         float var22 = this.method_37_5f();
         this.зШ = this.З9.isEmpty() ? 0.0F : 6.0F;

         for (ColorSettingWidget var24 : this.З9) {
            this.зШ = this.зШ + var24.getHeight() + 6.0F;
         }

         float var30 = Math.max(0.0F, this.зШ - var22);
         this.зД = Math.clamp(this.зД, -var30, 0.0F);
         if (this.Ук()) {
            this.Пв = false;
         }

         if (this.Пв) {
            this.къ(var3);
         }

         this.ЕБ.update(this.зД);
         float var31 = this.ЕБ.getValue();
         float var25 = var31;
         GuiRenderContext.setScissor(var7, var21, this.method_37_422(), var22);
         int var26 = 0;

         for (ColorSettingWidget var28 : this.З9) {
            float var29 = this.х(this.хв, 0.13F + (float)Math.min(var26, 8) * 0.026F, 0.26F);
            var28.setX(var7 + 12.0F + 18.0F * (1.0F - var29));
            var28.setY(var21 + var25 + 6.0F + 8.0F * (1.0F - var29));
            var28.setWidth(this.method_37_422() - (var30 > 0.0F ? 32.0F : 22.0F));
            if (var28.getY() + var28.getHeight() >= var21 && var28.getY() <= var21 + var22) {
               GuiRenderContext.setOpacity(var9 * var6 * var29);
               var28.render(var2, var3, 0.0F);
               GuiRenderContext.setOpacity(var9 * var6);
            }

            var25 += var28.getHeight() + 6.0F;
            var26++;
         }

         GuiRenderContext.disableScissor();
         if (var30 > 0.0F) {
            float var32 = this.method_37_35();
            float var34 = var22 - var32;
            float var36 = Math.clamp(-var31 / var30, 0.0F, 1.0F);
            GuiRenderContext.drawRoundedRect(var7 + this.method_37_422() - 9.0F, var21 + var34 * var36, 3.0F, var32, 1.5F, Я(ThemeColorRole.SCROLL));
         }

         GuiRenderContext.setOpacity(var9);
         this.г(var1, var2, var3, var4);
         if (this.themeRegistry.isEditable()) {
            GuiRenderContext.setOpacity(var9 * var6);

            for (ColorSettingWidget var35 : this.З9) {
               if (this.м(var35)) {
                  var35.renderOverlay(var2, var3, 0.0F);
               }
            }

            GuiRenderContext.setOpacity(var9);
         }

         this.зф = this.guiViewportContext.getModuleViewportHeight();
      }
   }

   public void жб() {
      for (ColorSettingWidget var2 : this.З9) {
         var2.tickAnimations();
      }

      this.themeRegistry.commitIfChanged();
   }

   public void method_34(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      float var5 = this.guiViewportContext.getGuiY();
      this.ЕЫ.update(this.ПТ ? 1.0F : 0.0F);
      if (this.ЕЫ.getValue() > 0.01F) {
         GuiRenderContext.setOpacity(255.0F * this.ЕЫ.getValue());
         this.field_417__C_6WVxGzMk1YfyQXIe_m0svvs
            .Й(
               var1,
               var2,
               var3,
               var4,
               this.guiViewportContext.getGuiX() + this.guiViewportContext.getGuiWidth() * 0.5F - 150.0F,
               var5 + this.guiViewportContext.getGuiHeight() * 0.5F - 75.0F
            );
         GuiRenderContext.resetOpacity();
      }

      this.Е诶.update(this.ПЧ ? 1.0F : 0.0F);
      if (this.Е诶.getValue() > 0.01F) {
         ThemeWaveRenderer.INSTANCE.suspendRegionCollection();
         GuiRenderContext.setOpacity(255.0F * this.Е诶.getValue());
         this.field_417__lcyJhpeWil6tWUTJ_1ve1oul.о(var1, var2, var3, var4);
         GuiRenderContext.resetOpacity();
         ThemeWaveRenderer.INSTANCE.resumeRegionCollection();
      }
   }

   public GuiViewportContext method_43c__y0jn4J3pB7TdG2OE_nhabnu() {
      return this.guiViewportContext;
   }

   public void У(float var1, float var2, int var3) {
      if (this.guiViewportContext instanceof ModuleBrowserScreen) {
         this.field_417__uPqXEkuyWYDs2JS4_434r1o.н(var1, var2, var3);
      } else {
         if (var3 == 0) {
            this.Пв = false;
         }

         if (this.themeRegistry.isEditable()) {
            float var4 = this.guiViewportContext.getGuiY();

            for (ColorSettingWidget var6 : this.З9) {
               if (this.м(var6)) {
                  var6.mouseReleased(var1, var2, var3);
               }
            }

            this.themeRegistry.commitEdits();
         }
      }
   }

   public ThemeEditor(GuiViewportContext guiViewportContext) {
      this.guiViewportContext = guiViewportContext;
      this.ж1();
      this.field_417__uPqXEkuyWYDs2JS4_434r1o = new ThemeBrowserPanel(this, guiViewportContext);
   }

   public boolean УХ() {
      return this.ПЧ;
   }

   private static boolean м(ThemeColorRole var0) {
      return var0 == ThemeColorRole.MAIN
         || var0 == ThemeColorRole.MAIN_TWO
         || var0 == ThemeColorRole.ACTIVE_STATE
         || var0 == ThemeColorRole.CIRCLE
         || var0 == ThemeColorRole.SCROLL;
   }

   public boolean У0() {
      return this.Пв;
   }

   public static int Н(ThemeColorRole var0) {
      ColorSetting var1 = х(var0);
      int var2 = var1 != null ? var1.getValue() : 0;
      return х(var0, var2);
   }

   public static float method_37(ThemeColorRole var0) {
      return (float)(Я(var0) >>> 24 & 0xFF);
   }

   public float method_37_443() {
      return this.зф;
   }

   public static boolean Ух() {
      return Ум() ? false : (Н(ThemeColorRole.MAIN) & 16777215) != (Н(ThemeColorRole.MAIN_TWO) & 16777215);
   }

   private static ColorSetting х(ThemeColorRole var0) {
      DimasikClient var1 = DimasikClient.getInstance();
      if (var1 != null && var1.getManagers() != null && var1.getManagers().getThemes() != null) {
         ColorSetting var2 = var1.getManagers().getThemes().getColorSetting(var0);
         if (var2 != null) {
            field_430__EnumMap_xyhovv.put(var0, var2);
            return var2;
         }
      }

      return field_430__EnumMap_xyhovv.get(var0);
   }

   public float method_37_412() {
      return this.зл;
   }

   public boolean У7() {
      return this.ПТ;
   }
}
