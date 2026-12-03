package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.gui.screens.ChatScreen;
import org.joml.Matrix4f;
import org.joml.Vector4i;

public final class EnabledModulesHud extends HudElement implements HudInteractionHandler {
   private static final int з5 = 14;
   private static final float РХ = 0.0F;
   private static final float Р1 = 0.0F;
   private static final float Рн = 0.0F;
   private static final float Р_ = 0.0F;
   private static final float Р0 = 0.0F;
   private static final float Ру = 0.0F;
   private final MultiToggleSetting showCategoriesSetting;
   private final SliderSetting colorTransitionSpeedSetting;
   private final Map<Module, TimedAnimation> НЗ;
   private final Set<Module> ЕР;
   private final Map<String, Float> НН;
   private final Map<String, EnabledModulesHud.GlyphLayout> НЩ;
   private final List<Module> ЗЬ;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private List<Module> ЗУ;
   private long хЖ;
   private double а_;
   private boolean Пр;
   private float РI;
   private Module module;
   private float Ры;
   private static final String а西о = new String("ArrayList");
   private static final float а西Ъ = 40.0F;
   private static final float а西й = 200.0F;
   private static final float а西Я = 120.0F;
   private static final float а西Ц = 20.0F;
   private static final String а西4 = new String("Отображать категории");
   private static final String а西я = new String("Combat");
   private static final String а西5 = new String("Movement");
   private static final String а西э = new String("Visual");
   private static final String а西2 = new String("Misc");
   private static final String а西6 = new String("Скорость переливания");
   private static final float а西8 = 0.1F;
   private static final float а西ю = 5.0F;
   private static final float а西м = 0.1F;
   private static final String а西ь = new String("АррейЛист");
   private static final float а西и = 8.0F;
   private static final float а西е = 0.001F;
   private static final float а西М = 0.5F;
   private static final float а西ч = 0.5F;
   private static final float а西п = 14.0F;
   private static final String а西Ы = new String("АррейЛист");
   private static final float а西诶 = 14.0F;
   private static final float а西Б = 20.0F;
   private static final double а西西 = 1000000.0;
   private static final double а西К = 4.0;
   private static final double а西弟 = 360.0;
   private static final int а西О = 16777215;
   private static final int а西В = 16777215;
   private static final float а西Ь = 0.55F;
   private static final float а西У = 0.55F;
   private static final float а西б = 0.55F;
   private static final double а西С = 255.0;
   private static final float а西д = 0.5F;
   private static final double а西И = 20.0;
   private static final double а西9 = 15.0;
   private static final double а西к = 360.0;
   private static final double а西3 = 360.0;
   private static final double а西衣 = 180.0;
   private static final double а西Х = 360.0;
   private static final double а西1 = 180.0;
   private static final int а西н = -16777216;
   private static final int а西_ = -16777216;
   private static final float а西0 = 0.8F;
   private static final float а西у = 30.0F;
   private static final float а西I = 0.001F;
   private static final float а西ы = 7.0F;
   private static final float а西ш = 7.0F;
   private static final float а西ц = 0.5F;
   private static final float аКЕ = 255.0F;
   private static final float аКЗ = 0.5F;
   private static final float аКН = 14.0F;
   private static final float аКЩ = 19.0F;
   private static final float аКа = 14.0F;
   private static final float аКс = 0.5F;
   private static final String аКх = new String("Combat");
   private static final String аК必 = new String("Movement");
   private static final String аКП = new String("Visual");
   private static final String аКф = new String("Misc");
   private static final float аКл = 14.0F;

   private void 衣К() {
      this.п(0.0F);
      this.О(0.0F);
      this.НЗ.clear();
      this.ЗЬ.clear();
      this.ЕР.clear();
      this.ЗУ = List.of();
      this.хЖ = 0L;
      this.getSettingsPopup().close();
   }

   private float method_442__float(Module var1) {
      TimedAnimation var2 = this.НЗ.get(var1);
      return var2 == null ? 0.0F : Math.clamp(var2.getValue(), 0.0F, 1.0F);
   }

   @Override
   public void closeInteractions() {
      this.getSettingsPopup().close();
   }

   private boolean йю() {
      return MC.player != null && MC.level != null && DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected(а西ь);
   }

   private void т(Module var1, float var2, float var3, float var4, int var5, int var6) {
      String var7 = var1.getName();
      EnabledModulesHud.GlyphLayout var8 = this.НЩ.computeIfAbsent(var7, this::method_442__EnabledModulesHud_WLs3s5GCGACaW711_wigysj);
      float var9 = this.method_442__float(var1);
      float var10 = this.Пр ? var2 + this.method_431__float() - this.Э(var7) - 7.0F : var2 + 7.0F;
      float var11 = var3 + var4 + this.Й(var1) * 0.5F;
      float var12 = var11 - var8.center;
      float var13 = 1.0F - var11 * 2.0F / (float)MC.getWindow().getScreenHeight();
      GuiRenderContext.setOpacity(255.0F * var9);
      GuiRenderContext.setMatrix(new Matrix4f().translate(0.0F, var13, 0.0F).scale(1.0F, var9, 1.0F).translate(0.0F, -var13, 0.0F));

      try {
         for (int var14 = 0; var14 < var8.glyphs.length; var14++) {
            String var15 = var8.glyphs[var14];
            float var16 = var8.widths[var14];
            float var17 = var10 + var8.offsets[var14];
            int var18 = this.т(var5, var6, var17 - var2 + var16 * 0.5F, var11 - var3);
            GuiDrawing.drawRawText(SdfFonts.medium(), var15, var17, var12, 14, var18);
         }
      } finally {
         GuiRenderContext.setMatrix(new Matrix4f());
         GuiRenderContext.resetOpacity();
      }
   }

   public void д(float var1, float var2) {
      int var3 = this.Ю(var2);
      this.module = var3 < 0 ? null : this.ЗУ.get(var3);
      float var4 = this.module == null ? this.method_431__float() : this.method_424__float(this.module);
      float var5 = this.П(var1) - this.method_435__float();
      this.Ры = Math.clamp((var5 - this.фь(var4)) / var4, 0.0F, 1.0F);
   }

   public boolean method_38(float var1, float var2) {
      if (!this.мБ()
         || !ScreenProjection.containsPoint(
            (double)var1, (double)var2, (double)this.method_435__float(), (double)this.method_41c__float(), (double)this.уе(), (double)this.у诶()
         )) {
         return false;
      } else if (this.ЗУ.isEmpty()) {
         return true;
      } else {
         int var3 = this.Ю(var2);
         if (var3 < 0) {
            return false;
         } else {
            float var4 = this.method_424__float(this.ЗУ.get(var3));
            float var5 = this.П(var1) - this.method_435__float();
            float var6 = this.фь(var4);
            return var5 >= var6 && var5 <= var6 + var4;
         }
      }
   }

   public void ю(HudRenderEvent var1) {
      if (!this.йю()) {
         this.衣К();
      } else {
         this.衣к();
         this.衣Ч();
         if (!this.ЗУ.isEmpty()) {
            this.衣С();
            int var2 = ThemeEditor.Н(ThemeColorRole.MAIN);
            int var3 = this.ш(var2);
            float var4 = this.method_435__float();
            float var5 = this.method_41c__float();
            this.зШ();
            GuiDrawing.beginBatch(SdfFonts.medium());

            try {
               GuiRenderContext.resetOpacity();
               this.т(var4, var5, var2, var3);
               this.method_31(var4, var5);
               this.Й(var4, var5, var2, var3);
            } finally {
               GuiDrawing.endBatch(SdfFonts.medium());
               GuiRenderContext.resetOpacity();
               this.зЯ();
            }
         }
      }
   }

   private Vector4i т(int var1, int var2, float var3, float var4, float var5, float var6, float var7) {
      return new Vector4i(
         ColorUtils.withOpacity(this.т(var1, var2, var3, var4 + var6), var7),
         ColorUtils.withOpacity(this.т(var1, var2, var3 + var5, var4 + var6), var7),
         ColorUtils.withOpacity(this.т(var1, var2, var3 + var5, var4), var7),
         ColorUtils.withOpacity(this.т(var1, var2, var3, var4), var7)
      );
   }

   private float фь(float var1) {
      return this.Пр ? this.method_431__float() - var1 : 0.0F;
   }

   private int Ю(float var1) {
      float var2 = this.м(var1) - this.method_41c__float();
      float var3 = 0.0F;

      for (int var4 = 0; var4 < this.ЗУ.size(); var4++) {
         float var5 = var3 + this.Й(this.ЗУ.get(var4));
         if (var2 >= var3 && var2 < var5) {
            return var4;
         }

         var3 = var5;
      }

      return -1;
   }

   @Override
   public void releaseMouse() {
      this.getSettingsPopup().releaseMouse();
   }

   private void т(float var1, float var2, int var3, int var4) {
      float var5 = 0.0F;

      for (Module var7 : this.ЗУ) {
         float var8 = this.method_442__float(var7);
         float var9 = this.method_424__float(var7);
         float var10 = this.Й(var7);
         Vector4i var11 = this.т(var3, var4, this.фь(var9), var5, var9, var10, var8 * 0.8F);
         GuiDrawing.drawShadow(var1 + this.фь(var9), var2 + var5, var9, var10, 30.0F, var11);
         var5 += var10;
      }
   }

   private void 衣к() {
      this.ЕР.clear();
      boolean var1 = false;

      for (Module var3 : DimasikClient.getInstance().getManagers().getModules()) {
         if (this.method_424__boolean(var3)) {
            this.ЕР.add(var3);
            if (!this.НЗ.containsKey(var3)) {
               this.НЗ.put(var3, new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT));
               var1 = true;
            }
         }
      }

      Iterator var8 = this.НЗ.entrySet().iterator();

      while (var8.hasNext()) {
         Entry var9 = (Entry)var8.next();
         Module var4 = (Module)var9.getKey();
         TimedAnimation var5 = (TimedAnimation)var9.getValue();
         boolean var6 = this.ЕР.contains(var4);
         float var7 = var6 ? 1.0F : 0.0F;
         if (var5.getValue() != var7 || var5.getTarget() != var7) {
            var5.update(var7);
         }

         if (!var6 && var5.getValue() <= 0.001F && var5.isFinished()) {
            var8.remove();
            var1 = true;
         }
      }

      if (var1) {
         this.ЗЬ.clear();
         this.ЗЬ.addAll(this.НЗ.keySet());
         this.ЗЬ.sort(Comparator.<Module>comparingDouble(var1x -> (double)this.Э(var1x.getName())).reversed().thenComparing(Module::getName));
      }

      this.ЗУ = this.ЗЬ;
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (this.getSettingsPopup().mouseClicked(var1, var2, var3)) {
         return true;
      } else if (var3 == 1 && this.method_38(var1, var2)) {
         this.getSettingsPopup().toggleAt(var1, var2);
         return true;
      } else {
         return false;
      }
   }

   private float Э(String var1) {
      return this.НН.computeIfAbsent(var1, var0 -> SdfFonts.medium().getRenderer().getWidth(var0, 14.0F, 0.0F));
   }

   private boolean method_424__boolean(Module var1) {
      if (!var1.isEnabled()) {
         return false;
      } else {
         return switch (var1.getCategory()) {
            case COMBAT -> this.showCategoriesSetting.isSelected(аКх);
            case MOVEMENT -> this.showCategoriesSetting.isSelected(аК必);
            case RENDER -> this.showCategoriesSetting.isSelected(аКП);
            case MISC -> this.showCategoriesSetting.isSelected(аКф);
            default -> false;
         };
      }
   }

   private float Й(Module var1) {
      return 1.0F + 19.0F * this.method_442__float(var1);
   }

   private void 衣Ч() {
      float var1 = this.уе();
      float var2 = this.method_445__float();
      boolean var3 = DimasikClient.getInstance().getManagers().getHudLayout().method_49__boolean(this);
      if (!var3 && (Float.isNaN(this.РI) || this.method_445__float() != this.РI)) {
         this.Пр = var2 + var1 * 0.5F > (float)MC.getWindow().getScreenWidth() * 0.5F;
      }

      float var4 = 0.0F;
      float var5 = 0.0F;

      for (Module var7 : this.ЗУ) {
         var4 = Math.max(var4, this.Э(var7.getName()) + 14.0F);
         var5 += this.Й(var7);
      }

      if (this.ЗУ.isEmpty() && MC.gui.screen() instanceof ChatScreen) {
         var4 = this.Э(а西Ы) + 14.0F;
         var5 = 20.0F;
      }

      this.п(var4);
      this.О(var5);
      if (this.Пр && !var3) {
         this.method_39_35(var2 + var1 - this.уе());
      }

      this.РI = this.method_445__float();
   }

   private EnabledModulesHud.GlyphLayout method_442__EnabledModulesHud_WLs3s5GCGACaW711_wigysj(String var1) {
      int var2 = var1.codePointCount(0, var1.length());
      String[] var3 = new String[var2];
      float[] var4 = new float[var2];
      float[] var5 = new float[var2];
      int var6 = 0;

      for (int var7 = 0; var6 < var1.length(); var7++) {
         int var8 = var6 + Character.charCount(var1.codePointAt(var6));
         var3[var7] = var1.substring(var6, var8);
         var5[var7] = this.Э(var3[var7]);
         var4[var7] = this.Э(var1.substring(0, var8)) - var5[var7];
         var6 = var8;
      }

      return new EnabledModulesHud.GlyphLayout(var3, var4, var5, SdfFonts.medium().getRenderer().getTextVerticalCenter(var1, 14.0F));
   }

   private int т(int var1, int var2, float var3, float var4) {
      double var5 = ((double)(var3 * 0.5F + var4) * 20.0 / 15.0 - this.а_) % 360.0;
      if (var5 < 0.0) {
         var5 += 360.0;
      }

      float var7 = (float)((var5 >= 180.0 ? 360.0 - var5 : var5) / 180.0);
      return ColorUtils.lerpRgba(var1 | 0xFF000000, var2 | 0xFF000000, var7);
   }

   private float method_424__float(Module var1) {
      return this.Э(var1.getName()) + 14.0F - (this.Пр ? 2.0F : 0.0F);
   }

   private void method_31(float var1, float var2) {
      float var3 = 0.0F;
      int var4 = ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND);

      for (Module var6 : this.ЗУ) {
         float var7 = this.method_424__float(var6);
         float var8 = this.Й(var6);
         GuiDrawing.drawRect(var1 + this.фь(var7), var2 + var3, var7, var8, var4);
         var3 += var8;
      }
   }

   public float фщ(float var1) {
      this.Пр = var1 >= (float)MC.getWindow().getScreenWidth() * 0.5F;
      float var2 = this.module == null ? this.method_431__float() : Math.min(this.method_431__float(), this.method_424__float(this.module));
      return var1 - (this.фь(var2) + this.Ры * var2) * this.method_419__float();
   }

   public EnabledModulesHud() {
      super(а西о, 40.0F, 200.0F, 120.0F, 20.0F);
      this.showCategoriesSetting = new MultiToggleSetting(
         а西4, new SettingOption(а西я, true), new SettingOption(а西5, true), new SettingOption(а西э, true), new SettingOption(а西2, true)
      );
      this.colorTransitionSpeedSetting = new SliderSetting(а西6, 1.0F, 0.1F, 5.0F).withStep(0.1F);
      this.НЗ = new IdentityHashMap<>();
      this.ЕР = Collections.newSetFromMap(new IdentityHashMap<>());
      this.НН = new HashMap<>();
      this.НЩ = new HashMap<>();
      this.ЗЬ = new ArrayList<>();
      this.hudRenderEventListener = this::ю;
      this.ЗУ = List.of();
      this.РI = Float.NaN;
      this.у(new Setting[]{this.showCategoriesSetting, this.colorTransitionSpeedSetting});
   }

   private void 衣С() {
      long var1 = System.nanoTime();
      if (this.хЖ != 0L) {
         double var3 = (double)(var1 - this.хЖ) / 1000000.0;
         this.а_ = (this.а_ + var3 * (double)this.colorTransitionSpeedSetting.getValue().floatValue() / 4.0) % 360.0;
      }

      this.хЖ = var1;
   }

   private int ш(int var1) {
      int var2 = ThemeEditor.Н(ThemeColorRole.MAIN_TWO);
      return (var1 & 16777215) != (var2 & 16777215)
         ? var2
         : ColorUtils.packArgb(
            (int)((float)ColorUtils.red(var1) * 0.55F), (int)((float)ColorUtils.green(var1) * 0.55F), (int)((float)ColorUtils.blue(var1) * 0.55F), 255.0
         );
   }

   private void Й(float var1, float var2, int var3, int var4) {
      float var5 = this.фь(2.0F);
      float var6 = 0.0F;

      for (Module var8 : this.ЗУ) {
         float var9 = this.method_442__float(var8);
         float var10 = this.Й(var8);
         GuiDrawing.drawRect(var1 + var5, var2 + var6, 2.0F, var10, this.т(var3, var4, var5, var6, 2.0F, var10, var9));
         if (var9 > 0.001F) {
            this.т(var8, var1, var2, var6, var3, var4);
         }

         var6 += var10;
      }
   }

   private static record GlyphLayout(String[] glyphs, float[] offsets, float[] widths, float center) {
   }
}
