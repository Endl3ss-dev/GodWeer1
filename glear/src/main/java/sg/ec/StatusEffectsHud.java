package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class StatusEffectsHud extends AnimatedHudList<StatusEffectRow> {
   private static final int Пт = 72000;
   private final TimedAnimation timedAnimation = new TimedAnimation(0.0F, 10.0F);
   private final Map<StatusEffectRow, TimedAnimation[]> Е3 = new LinkedHashMap<>();
   private final Map<StatusEffectRow, Integer> Е衣 = new HashMap<>();
   private final List<StatusEffectRow> Еь = new ArrayList<>();
   private final Random Д = new Random();
   private long Ны;
   private final ModeSetting potionsSetting;
   private final ModeSetting negativeEffectsSetting;
   private final ModeSetting timerStyleSetting;
   private final Map<StatusEffectRow, Integer> ЕХ;
   private final Map<StatusEffectRow, TimedAnimation> Е1;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private static final String ЗЛЮ = new String("Potions");
   private static final float ЗЛъ = 691.0F;
   private static final float ЗЛЛ = 801.0F;
   private static final float ЗЛO = 120.0F;
   private static final float ЗЛТ = 35.0F;
   private static final float ЗЛЧ = 10.0F;
   private static final String ЗЛв = new String("Potions");
   private static final String ЗЛж = new String("1");
   private static final String ЗЛщ = new String("2");
   private static final String ЗЛ7 = new String("Негативные эффекты");
   private static final String ЗЛl = new String("Категориями");
   private static final String ЗЛо = new String("Общим списком");
   private static final String ЗЛЪ = new String("Внизу списка");
   private static final String ЗЛй = new String("Скрывать");
   private static final String ЗЛЯ = new String("Вид таймера");
   private static final String ЗЛЦ = new String("1");
   private static final String ЗЛ4 = new String("2");
   private static final String ЗЛя = new String("E");
   private static final String ЗЛ5 = new String("Potions");
   private static final String ЗЛэ = new String("Активные зелья");
   private static final String ЗЛ2 = new String("Категориями");
   private static final String ЗЛ6 = new String("2");
   private static final float ЗЛ8 = 0.001F;
   private static final float ЗЛю = 36.0F;
   private static final float ЗЛм = 36.0F;
   private static final float ЗЛь = 20.0F;
   private static final float ЗЛи = 7.0F;
   private static final int ЗЛе = 72000;
   private static final String ЗЛМ = new String("**:**");
   private static final String ЗЛч = new String("%d:%02d");
   private static final float ЗЛп = 13.0F;
   private static final float ЗЛЫ = 13.0F;
   private static final float ЗЛ诶 = 13.0F;
   private static final float ЗЛБ = 95.0F;
   private static final float ЗЛ西 = 50.0F;
   private static final String ЗЛК = new String("2");
   private static final int ЗЛ弟 = 72000;
   private static final String ЗЛО = new String("**:**");
   private static final String ЗЛВ = new String("%d:%02d");
   private static final String ЗЛЬ = new String("effect.minecraft.");
   private static final String ЗЛУ = new String("effect.");
   private static final String ЗЛб = new String("minecraft");
   private static final float ЗЛС = 10.0F;
   private static final float ЗЛд = 2.5F;
   private static final float ЗЛИ = 16.0F;
   private static final float ЗЛ9 = 16.0F;
   private static final float ЗЛк = 30.0F;
   private static final float ЗЛ3 = 2.5F;
   private static final float ЗЛ衣 = 30.0F;
   private static final float ЗЛХ = 13.0F;
   private static final float ЗЛ1 = 2.5F;
   private static final float ЗЛн = 10.0F;
   private static final float ЗЛ_ = 2.5F;
   private static final String ЗЛ0 = new String("2");
   private static final String ЗЛу = new String("Категориями");
   private static final float ЗЛI = 39.0F;
   private static final float ЗЛы = 5.0F;
   private static final float ЗЛш = 15.0F;
   private static final float ЗЛц = -8.0F;
   private static final float ЗOЕ = 15.0F;
   private static final float ЗOЗ = 15.0F;
   private static final float ЗOН = -8.0F;
   private static final float ЗOЩ = 0.01F;
   private static final float ЗOа = 0.01F;
   private static final float ЗOс = 0.01F;
   private static final float ЗOх = 255.0F;
   private static final float ЗO必 = 0.01F;
   private static final float ЗOП = 255.0F;
   private static final float ЗOф = 14.0F;
   private static final String ЗOл = new String("effect.minecraft.");
   private static final String ЗOД = new String("effect.");
   private static final String ЗOШ = new String("minecraft");
   private static final float ЗOР = 37.0F;
   private static final float ЗOз = 12.0F;
   private static final float ЗOр = 13.0F;
   private static final float ЗOГ = 13.0F;
   private static final float ЗOт = 20.0F;
   private static final float ЗOА = 24.0F;
   private static final float ЗOг = 13.5F;
   private static final int ЗOЖ = 72000;
   private static final float ЗOЭ = 255.0F;
   private static final float ЗOЙ = 12.0F;
   private static final float ЗOФ = 11.5F;
   private static final float ЗOЮ = 18.0F;
   private static final float ЗOъ = 18.0F;
   private static final double ЗOЛ = 255.0;
   private static final float ЗOO = 10.0F;
   private static final float ЗOТ = 13.0F;
   private static final float ЗOЧ = 13.0F;
   private static final float ЗOв = 13.0F;
   private static final float ЗOж = 37.0F;
   private static final float ЗOщ = 20.0F;
   private static final float ЗO7 = 10.0F;
   private static final String ЗOl = new String("2");
   private static final int ЗOо = 72000;
   private static final String ЗOЪ = new String("**:**");
   private static final String ЗOй = new String("%d:%02d");
   private static final float ЗOЯ = 13.0F;
   private static final String ЗOЦ = new String("2");
   private static final float ЗO4 = 22.0F;
   private static final float ЗOя = 4.0F;
   private static final float ЗO5 = 1.5F;
   private static final float ЗOэ = 3.0F;
   private static final float ЗO2 = 19.0F;
   private static final float ЗO6 = 7.0F;
   private static final float ЗO8 = 0.1F;
   private static final int ЗOю = 72000;
   private static final float ЗOм = 3.0F;
   private static final float ЗOь = 11.5F;
   private static final float ЗOи = 1.9F;
   private static final float ЗOе = 0.18F;
   private static final float ЗOМ = 3.0F;
   private static final float ЗOч = 11.5F;
   private static final float ЗOп = 1.9F;
   private static final float ЗOЫ = 0.001F;
   private static final float ЗO诶 = 154.0F;
   private static final float ЗOБ = 36.0F;
   private static final float ЗO西 = 20.0F;
   private static final float ЗOК = 8.0F;
   private static final float ЗO弟 = 255.0F;
   private static final float ЗOО = 12.0F;
   private static final float ЗOВ = 10.0F;
   private static final float ЗOЬ = 8.0F;
   private static final float ЗOУ = 32.0F;
   private static final float ЗOб = 9.0F;
   private static final float ЗOС = 34.0F;
   private static final String ЗOд = new String("POSITIVE");
   private static final String ЗOИ = new String("NEGATIVE");
   private static final String ЗO9 = new String("NEUTRAL");
   private static final float ЗOк = 11.0F;
   private static final float ЗO3 = 3.0F;
   private static final float ЗO衣 = 16.0F;
   private static final float ЗOХ = 9.0F;
   private static final float ЗO1 = 0.5F;
   private static final float ЗOн = 21.0F;
   private static final float ЗO_ = 20.0F;
   private static final String ЗO0 = new String("Скрывать");
   private static final String ЗOу = new String("Внизу списка");
   private static final long ЗOI = 2000L;
   private static final float ЗOы = 10.0F;

   private String С(int var1) {
      if (var1 >= 0 && var1 <= 72000) {
         int var2 = var1 / 20;
         return String.format(ЗOй, var2 / 60, var2 % 60);
      } else {
         return ЗOЪ;
      }
   }

   private void method_30(float var1, float var2, float var3, float var4) {
      GuiDrawing.drawThemedPanel(var1, var2, var3, var4, 14.0F);
   }

   private void Я(StatusEffectRow var1, float var2, float var3, float var4) {
      String var5 = this.С(var1.method_444__MobEffectInstance_8ejp4p().getDuration());
      float var6 = SdfFonts.medium().getRenderer().getWidth(var5, 13.0F, 0.0F);
      int var7 = ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT), var4);
      if (this.timerStyleSetting.is(ЗOЦ)) {
         float var8 = var6 + 22.0F;
         float var9 = var2 - var8 + 4.0F;
         GuiDrawing.drawRoundedRect(
            var9,
            var3 - 1.5F,
            var8 + 3.0F,
            19.0F,
            new Vector4f(7.0F),
            new Vector4i(ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.WINDOW_BACKGROUND), 0.1F * var4))
         );
         int var10 = var1.method_444__MobEffectInstance_8ejp4p().getDuration();
         int var11 = Math.max(1, this.ЕХ.getOrDefault(var1, var10));
         float var12 = var10 >= 0 && var10 <= 72000 ? Math.clamp((float)var10 / (float)var11, 0.0F, 1.0F) : 1.0F;
         TimedAnimation var13 = this.Е1.computeIfAbsent(var1, var1x -> new TimedAnimation(var12, 10.0F));
         var13.update(var12);
         int var14 = ThemeEditor.Я(ThemeColorRole.MAIN);
         GuiDrawing.drawProgressRing(var9 + 3.0F, var3 + 2.0F, 11.5F, 1.9F, 1.0F, ColorUtils.withOpacity(var14, 0.18F * var4));
         GuiDrawing.drawProgressRing(var9 + 3.0F, var3 + 2.0F, 11.5F, 1.9F, var13.getValue(), ColorUtils.withOpacity(var14, var4));
      }

      GuiDrawing.drawText(SdfFonts.medium(), var5, var2 - var6, var3, 13, var7);
   }

   @Override
   public void closeInteractions() {
      this.getSettingsPopup().close();
      super.closeInteractions();
   }

   private void О(HudRenderEvent var1) {
      List<StatusEffectRow> var2 = this.юЯ();
      boolean var3 = MC.screen instanceof ChatScreen && var2.isEmpty();
      if (var3) {
         this.СН();
         var2 = new ArrayList<>(this.Еь);
      }

      boolean var4 = var3 || !var2.isEmpty();
      this.timedAnimation.update(var4 ? 1.0F : 0.0F);
      float var5 = 39.0F;
      float var6 = 5.0F;
      float var7 = 0.0F;
      ArrayList<StatusEffectRow> var8 = new ArrayList<>();

      for (int var9 = 0; var9 < var2.size(); var9++) {
         StatusEffectRow var10 = var2.get(var9);
         TimedAnimation[] var11 = this.Е3.remove(var10);
         if (var11 == null) {
            var11 = new TimedAnimation[]{
               new TimedAnimation(0.0F, 15.0F), new TimedAnimation(-8.0F, 15.0F), new TimedAnimation((float)var9 * (var5 + var6), 15.0F)
            };
         }

         this.Е3.put(var10, var11);
         var11[0].update(1.0F);
         var11[1].update(0.0F);
         var11[2].update((float)var9 * (var5 + var6));
         this.Е衣.merge(var10, var10.method_444__MobEffectInstance_8ejp4p().getDuration(), Math::max);
         var7 = Math.max(var7, this.method_42f__float(var10));
      }

      for (Entry var27 : this.Е3.entrySet()) {
         if (!var2.contains(var27.getKey())) {
            TimedAnimation[] var30 = (TimedAnimation[])var27.getValue();
            var30[0].update(0.0F);
            var30[1].update(-8.0F);
            if (var30[0].isFinished() && var30[1].isFinished()) {
               var8.add((StatusEffectRow)var27.getKey());
            }
         }

         var7 = Math.max(var7, this.method_42f__float((StatusEffectRow)var27.getKey()));
      }

      for (StatusEffectRow var28 : var8) {
         this.Е3.remove(var28);
         this.Е衣.remove(var28);
      }

      float var26 = this.Е3.isEmpty() ? (var3 ? var5 : 0.0F) : (float)this.Е3.size() * var5 + (float)Math.max(0, this.Е3.size() - 1) * var6;
      float var29 = this.timedAnimation.getValue();
      this.п(var29 > 0.01F ? var7 : 0.0F);
      this.О(var29 > 0.01F ? var26 : 0.0F);
      float var31 = this.method_435__float();
      float var12 = this.method_41c__float();
      if (var29 > 0.01F) {
         GuiRenderContext.setOpacity(255.0F * var29);
         this.зШ();
         GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());

         try {
            for (Entry var14 : this.Е3.entrySet()) {
               StatusEffectRow var15 = (StatusEffectRow)var14.getKey();
               TimedAnimation[] var16 = (TimedAnimation[])var14.getValue();
               float var17 = var16[0].getValue();
               if (!(var17 <= 0.01F) || !var16[0].isFinished()) {
                  float var18 = var31 + var16[1].getValue();
                  float var19 = var12 + var16[2].getValue();
                  float var20 = this.method_42f__float(var15);
                  GuiRenderContext.setOpacity(255.0F * var29 * var17);
                  this.method_30(var18, var19, var20, var5);
                  this.Я(var15, var18, var19, var20, var5, var17);
               }
            }
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
            GuiRenderContext.resetOpacity();
            this.зЯ();
         }
      }
   }

   @Override
   protected String method_31_423() {
      return ЗЛя;
   }

   private void Я(StatusEffectRow var1, float var2, float var3, float var4, float var5, float var6) {
      String var7 = var1.Яз();
      String var8 = var1.фЪ() > 0 ? " " + (var1.фЪ() + 1) : "";
      String var9 = this.С(var1.method_444__MobEffectInstance_8ejp4p().getDuration());
      String var10 = var1.method_444__MobEffectInstance_8ejp4p().getDescriptionId().replace(ЗOл, "").replace(ЗOД, "");
      ResourceLocation var11 = ResourceLocation.fromNamespaceAndPath(ЗOШ, "textures/mob_effect/" + var10 + ".png");
      float var12 = var2 + 37.0F;
      float var13 = var3 + 12.0F;
      float var14 = SdfFonts.medium().getRenderer().getWidth(var7, 13.0F, 0.0F);
      float var15 = SdfFonts.medium().getRenderer().getWidth(var8, 13.0F, 0.0F);
      float var16 = var12 + var14 + var15 + 20.0F;
      float var17 = var2 + var4 - 24.0F;
      float var18 = var3 + 13.5F;
      int var19 = ((MobEffect)var1.method_444__MobEffectInstance_8ejp4p().getEffect().value()).getColor();
      int var20 = Math.max(1, this.Е衣.getOrDefault(var1, var1.method_444__MobEffectInstance_8ejp4p().getDuration()));
      if (var1.method_444__MobEffectInstance_8ejp4p().getDuration() > 72000) {
         float var21 = 1.0F;
      } else {
         Math.clamp((float)var1.method_444__MobEffectInstance_8ejp4p().getDuration() / (float)var20, 0.0F, 1.0F);
      }

      GuiRenderContext.setOpacity(255.0F * this.timedAnimation.getValue() * var6);
      GuiDrawing.drawTexture(var2 + 12.0F, var3 + 11.5F, 18.0F, 18.0F, new Vector4f(0.0F), new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), new Vector4i(-1), var11);
      GuiDrawing.drawText(SdfFonts.medium(), var7, var12, var13, 13, ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT), var6));
      if (!var8.isEmpty()) {
         GuiDrawing.drawText(SdfFonts.medium(), var8, var12 + var14, var13, 13, ColorUtils.withOpacity(ColorUtils.packArgb(108, 108, 108, 255.0), var6));
      }

      this.Я(var1, var2 + var4 - 10.0F, var13, var6);
   }

   @Override
   public void releaseMouse() {
      this.getSettingsPopup().releaseMouse();
      super.releaseMouse();
   }

   private float method_42f__float(StatusEffectRow var1) {
      String var2 = var1.фЪ() > 0 ? " " + (var1.фЪ() + 1) : "";
      float var3 = SdfFonts.medium().getRenderer().getWidth(var1.Яз(), 13.0F, 0.0F);
      float var4 = SdfFonts.medium().getRenderer().getWidth(var2, 13.0F, 0.0F);
      float var5 = SdfFonts.medium().getRenderer().getWidth(this.С(var1.method_444__MobEffectInstance_8ejp4p().getDuration()), 13.0F, 0.0F);
      return 37.0F + var3 + var4 + 20.0F + var5 + 10.0F + (float)(this.timerStyleSetting.is(ЗOl) ? 20 : 0);
   }

   public StatusEffectsHud() {
      super(ЗЛЮ, 691.0F, 801.0F, 120.0F, 35.0F);
      this.potionsSetting = new ModeSetting(ЗЛв, new SettingOption(ЗЛж), new SettingOption(ЗЛщ));
      this.negativeEffectsSetting = new ModeSetting(ЗЛ7, new SettingOption(ЗЛl), new SettingOption(ЗЛо), new SettingOption(ЗЛЪ), new SettingOption(ЗЛй));
      this.timerStyleSetting = new ModeSetting(ЗЛЯ, new SettingOption(ЗЛЦ), new SettingOption(ЗЛ4));
      this.ЕХ = new HashMap<>();
      this.Е1 = new HashMap<>();
      this.hudRenderEventListener = this::method_35;
      this.у(new Setting[]{this.potionsSetting, this.negativeEffectsSetting, this.timerStyleSetting});
   }

   @Override
   protected String method_31_42d() {
      return ЗЛ5;
   }

   private List<StatusEffectRow> юЯ() {
      ArrayList<StatusEffectRow> var1 = new ArrayList<>();
      if (MC.player == null) {
         return var1;
      } else {
         for (MobEffectInstance var3 : MC.player.getActiveEffects()) {
            if (!this.negativeEffectsSetting.is(ЗO0) || ((MobEffect)var3.getEffect().value()).getCategory() != MobEffectCategory.HARMFUL) {
               var1.add(new StatusEffectRow(var3, var3.getAmplifier()));
            }
         }

         if (this.negativeEffectsSetting.is(ЗOу)) {
            var1.sort(
               Comparator.comparingInt(
                  var0 -> ((MobEffect)var0.method_444__MobEffectInstance_8ejp4p().getEffect().value()).getCategory() == MobEffectCategory.HARMFUL ? 1 : 0
               )
            );
         }

         this.ЕХ.keySet().retainAll(var1);
         this.Е1.keySet().retainAll(var1);

         for (StatusEffectRow var5 : var1) {
            this.ЕХ.merge(var5, var5.method_444__MobEffectInstance_8ejp4p().getDuration(), Math::max);
         }

         return var1;
      }
   }

   @Override
   protected float к(List<StatusEffectRow> var1) {
      float var2 = 0.0F;
      float var3 = 0.0F;
      float var4 = 0.0F;

      for (StatusEffectRow var6 : var1) {
         int var7 = var6.method_444__MobEffectInstance_8ejp4p().getDuration();
         int var8 = var7 / 20;
         int var9 = var8 / 60;
         int var10 = var8 % 60;
         String var11 = var7 > 72000 ? ЗЛМ : String.format(ЗЛч, var9, var10);
         var2 = Math.max(var2, SdfFonts.medium().getRenderer().getWidth(var6.Яз(), 13.0F, 0.0F));
         var3 = Math.max(var3, SdfFonts.medium().getRenderer().getWidth(var6.фЪ() > 0 ? " " + (var6.фЪ() + 1) : "", 13.0F, 0.0F));
         var4 = Math.max(var3, SdfFonts.medium().getRenderer().getWidth(var11, 13.0F, 0.0F));
      }

      return Math.max(95.0F, var2 + var3 + var4 + 50.0F + (float)(this.timerStyleSetting.is(ЗЛК) ? 20 : 0));
   }

   @Override
   public boolean mouseClicked(float var1, float var2, int var3) {
      if (this.getSettingsPopup().mouseClicked(var1, var2, var3)) {
         return true;
      } else if (var3 == 1
         && ScreenProjection.containsPoint(
            (double)var1, (double)var2, (double)this.method_435__float(), (double)this.method_41c__float(), (double)this.уе(), (double)this.у诶()
         )) {
         this.getSettingsPopup().toggleAt(var1, var2);
         return true;
      } else {
         return !this.potionsSetting.is(ЗЛ0) && !this.negativeEffectsSetting.is(ЗЛу) ? super.mouseClicked(var1, var2, var3) : false;
      }
   }

   protected void renderRow(StatusEffectRow row, float x, float y, float offset, float width) {
      this.Я(row, x, y, offset, width);
   }

   protected void Я(StatusEffectRow var1, float var2, float var3, float var4, float var5) {
      String var6 = var1.Яз();
      int var7 = var1.method_444__MobEffectInstance_8ejp4p().getDuration();
      int var8 = var7 / 20;
      int var9 = var8 / 60;
      int var10 = var8 % 60;
      if (var7 <= 72000) {
         String.format(ЗЛВ, var9, var10);
      }

      String var12 = var1.method_444__MobEffectInstance_8ejp4p().getDescriptionId().replace(ЗЛЬ, "").replace(ЗЛУ, "");
      ResourceLocation var13 = ResourceLocation.fromNamespaceAndPath(ЗЛб, "textures/mob_effect/" + var12 + ".png");
      GuiDrawing.drawTexture(var2 + 10.0F, var3 + 2.5F + var4, 16.0F, 16.0F, new Vector4f(0.0F), new Vector4f(0.0F, 0.0F, 1.0F, 1.0F), new Vector4i(-1), var13);
      GuiDrawing.drawText(SdfFonts.medium(), var6, var2 + 30.0F, var3 + 2.5F + var4, 13, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
      GuiDrawing.drawText(
         SdfFonts.medium(),
         var1.фЪ() > 0 ? " " + (var1.фЪ() + 1) : "",
         var2 + 30.0F + SdfFonts.medium().getRenderer().getWidth(var6, 13.0F, 0.0F),
         var3 + 2.5F + var4,
         13,
         ThemeEditor.Я(ThemeColorRole.MAIN)
      );
      this.Я(var1, var2 + var5 - 10.0F, var3 + 2.5F + var4, 1.0F);
   }

   public void method_35(HudRenderEvent var1) {
      if (!DimasikClient.getInstance().getManagers().getModules().getHud().getElementsSetting().isSelected(ЗЛэ)) {
         this.п(0.0F);
         this.О(0.0F);
      } else if (this.negativeEffectsSetting.is(ЗЛ2)) {
         this.method_31_49();
         this.м(var1);
      } else if (this.potionsSetting.is(ЗЛ6)) {
         this.method_31_49();
         this.О(var1);
      } else {
         List<StatusEffectRow> var2 = this.юЯ();
         boolean var3 = MC.screen instanceof ChatScreen || !var2.isEmpty();
         this.о.update(var3 ? 1.0F : 0.0F);
         if (!var3 && this.о.getValue() <= 0.001F) {
            this.method_31_41c();
            this.п(0.0F);
            this.О(0.0F);
         } else {
            this.field_37.update(this.к(var2));
            this.l.update(var2.isEmpty() ? 36.0F : 36.0F + (float)var2.size() * 20.0F + 7.0F);
            this.п(this.field_37.getValue());
            this.О(this.l.getValue());
            float var4 = this.method_435__float();
            float var5 = this.method_41c__float();
            this.method_31(var1, var2.size());
            this.method_31(var2);
            this.method_35__void(var4, var5);
         }
      }
   }

   private void СН() {
      long var1 = System.currentTimeMillis();
      if (this.Еь.isEmpty() || var1 - this.Ны >= 2000L) {
         ArrayList<Holder<MobEffect>> var3 = new ArrayList<>(
            List.of(
               MobEffects.SPEED,
               MobEffects.STRENGTH,
               MobEffects.REGENERATION,
               MobEffects.FIRE_RESISTANCE,
               MobEffects.RESISTANCE,
               MobEffects.NIGHT_VISION,
               MobEffects.JUMP_BOOST,
               MobEffects.HASTE
            )
         );
         Collections.shuffle(var3, this.Д);
         this.Еь.clear();
         int var4 = 2 + this.Д.nextInt(2);

         for (int var5 = 0; var5 < var4; var5++) {
            int var6 = 1200 + this.Д.nextInt(3600);
            int var7 = this.Д.nextInt(3);
            MobEffectInstance var8 = new MobEffectInstance(var3.get(var5), var6, var7);
            this.Еь.add(new StatusEffectRow(var8, var7));
         }

         this.Ны = var1;
      }
   }

   private void м(HudRenderEvent var1) {
      List<StatusEffectRow> var2 = this.юЯ();
      if (MC.screen instanceof ChatScreen && var2.isEmpty()) {
         this.СН();
         var2 = new ArrayList<>(this.Еь);

         for (StatusEffectRow var4 : var2) {
            this.ЕХ.merge(var4, var4.method_444__MobEffectInstance_8ejp4p().getDuration(), Math::max);
         }
      }

      EnumMap<MobEffectCategory, List<StatusEffectRow>> var22 = new EnumMap<>(MobEffectCategory.class);

      for (StatusEffectRow var5 : var2) {
         var22.computeIfAbsent(((MobEffect)var5.method_444__MobEffectInstance_8ejp4p().getEffect().value()).getCategory(), var0 -> new ArrayList()).add(var5);
      }

      boolean var24 = !var2.isEmpty() || MC.screen instanceof ChatScreen;
      this.о.update(var24 ? 1.0F : 0.0F);
      if (!var24 && this.о.getValue() <= 0.001F) {
         this.п(0.0F);
         this.О(0.0F);
      } else {
         this.field_37.update(Math.max(154.0F, this.к(var2)));
         this.l.update(36.0F + (float)var2.size() * 20.0F + (float)(var22.size() * 21) + 8.0F);
         this.п(this.field_37.getValue());
         this.О(this.l.getValue());
         float var25 = this.method_435__float();
         float var6 = this.method_41c__float();
         float var7 = this.method_431__float();
         GuiRenderContext.setOpacity(255.0F * this.о.getValue());
         this.зШ();
         GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());

         try {
            GuiDrawing.drawThemedPanel(var25, var6, var7, this.method_418__float(), 12.0F);
            GuiDrawing.drawText(SdfFonts.icons(), this.method_31_423(), var25 + 10.0F, var6 + 8.0F, 16, ThemeEditor.Я(ThemeColorRole.MAIN));
            GuiDrawing.drawText(SdfFonts.medium(), this.method_31_42d(), var25 + 32.0F, var6 + 9.0F, 14, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
            float var8 = 34.0F;

            for (MobEffectCategory var12 : new MobEffectCategory[]{MobEffectCategory.BENEFICIAL, MobEffectCategory.HARMFUL, MobEffectCategory.NEUTRAL}) {
               List<StatusEffectRow> var13 = var22.get(var12);
               if (var13 != null && !var13.isEmpty()) {
                  String var14 = switch (var12) {
                     case BENEFICIAL -> ЗOд;
                     case HARMFUL -> ЗOИ;
                     case NEUTRAL -> ЗO9;
                     default -> throw new MatchException(null, null);
                  };
                  int var15 = ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT);
                  GuiDrawing.drawText(SdfFonts.medium(), var14, var25 + 11.0F, var6 + var8 + 3.0F, 9, var15);
                  String var16 = Integer.toString(var13.size());
                  GuiDrawing.drawText(
                     SdfFonts.medium(),
                     var16,
                     var25 + var7 - 16.0F - SdfFonts.medium().getRenderer().getWidth(var16, 9.0F, 0.0F) * 0.5F,
                     var6 + var8 + 2.0F,
                     9,
                     var15
                  );
                  var8 += 21.0F;

                  for (StatusEffectRow var18 : var13) {
                     this.Я(var18, var25, var6 + var8, 0.0F, var7);
                     var8 += 20.0F;
                  }
               }
            }
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
            GuiRenderContext.resetOpacity();
            this.зЯ();
         }
      }
   }
}
