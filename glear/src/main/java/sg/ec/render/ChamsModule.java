package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.PlayerRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.player.Player;

public class ChamsModule extends Module {
   public static final String с7 = "Свечение";
   public static final String сl = null;
   public static final String со = null;
   public static final String сЪ = null;
   public static final String сй = null;
   public static final String сЯ = null;
   private final MultiToggleSetting targetsSetting;
   private final ModeSetting modeSetting;
   private final ModeSetting depthSetting;
   private final BooleanSetting hideArmorAndItemsSetting;
   private final BooleanSetting hideVanillaShadowSetting;
   private final SliderSetting distanceSetting;
   private final BooleanSetting useThemeColorSetting;
   private final ColorSetting topAccentSetting;
   private final ColorSetting bottomAccentSetting;
   private final SliderSetting glowSetting;
   private final SliderSetting glowRadiusSetting;
   private final SliderSetting intensitySetting;
   private final SliderSetting opacitySetting;
   private final SliderSetting refractionSetting;
   private final Map<Integer, ChamsModule.GlowAnimation> ЕК;
   private static final String MODULE_NAME = new String("Chams");
   private static final String MODULE_DESCRIPTION = new String("Шейдерная заливка и обводка моделей");
   private static final String асС = new String("Цели");
   private static final String асд = new String("Игроков");
   private static final String асИ = new String("Друзей");
   private static final String ас9 = new String("Мобов");
   private static final String аск = new String("Себя");
   private static final String ас3 = new String("Невидимых");
   private static final String ас衣 = new String("Режим");
   private static final String асХ = new String("Свечение");
   private static final String ас1 = new String("Войд");
   private static final String асн = new String("Обводка");
   private static final String ас_ = new String("Глубина");
   private static final String ас0 = new String("Гибрид");
   private static final String асу = new String("По сцене");
   private static final String асI = new String("Сквозь стены");
   private static final String асы = new String("Скрывать броню и предметы");
   private static final String асш = new String("Скрывать ванильную тень");
   private static final String асц = new String("Дистанция");
   private static final float ахЕ = 96.0F;
   private static final float ахЗ = 8.0F;
   private static final float ахН = 256.0F;
   private static final String ахЩ = new String("Авто цвет под тему");
   private static final String аха = new String("Верхний акцент");
   private static final int ахс = -14757377;
   private static final String ахх = new String("Нижний акцент");
   private static final int ах必 = -3068161;
   private static final String ахП = new String("Свечение");
   private static final float ахф = 1.2F;
   private static final float ахл = 3.0F;
   private static final float ахД = 0.05F;
   private static final String ахШ = new String("Радиус свечения");
   private static final float ахР = 1.4F;
   private static final float ахз = 0.5F;
   private static final float ахр = 4.0F;
   private static final float ахГ = 0.1F;
   private static final String ахт = new String("Интенсивность");
   private static final float ахА = 1.35F;
   private static final float ахг = 0.35F;
   private static final float ахЖ = 3.0F;
   private static final float ахЭ = 0.05F;
   private static final String ахЙ = new String("Прозрачность");
   private static final float ахФ = 0.25F;
   private static final float ахЮ = 0.01F;
   private static final String ахъ = new String("Преломление");
   private static final float ахЛ = 0.72F;
   private static final float ахO = 0.35F;
   private static final float ахТ = 1.15F;
   private static final float ахЧ = 0.01F;
   private static final float ахв = 0.001F;
   private static final float ахж = 0.001F;
   private static final float ахщ = 0.001F;
   private static final float ах7 = 1.0E9F;
   private static final float ахl = 0.05F;
   private static final float ахо = 42.0F;
   private static final float ахЪ = -13.0F;
   private static final float ахй = 1.12F;
   private static final float ахЯ = 1.12F;
   private static final float ахЦ = -0.22F;
   private static final float ах4 = 0.001F;
   private static final float ахя = 0.001F;
   private static final float ах5 = 0.001F;
   private static final String ахэ = new String("Войд");
   private static final String ах2 = new String("Обводка");
   private static final String ах6 = new String("Void");
   private static final String ах8 = new String("Войд");
   private static final String ахю = new String("Crystal");
   private static final String ахм = new String("Кристалл");
   private static final String ахь = new String("Свечение");
   private static final String ахи = new String("Гибрид");
   private static final String ахе = new String("По сцене");
   private static final String ахМ = new String("Невидимых");
   private static final String ахч = new String("Мобов");
   private static final String ахп = new String("Себя");
   private static final String ахЫ = new String("Друзей");
   private static final String ах诶 = new String("Игроков");
   private static final int ахБ = Integer.MIN_VALUE;
   private static final float ах西 = 8.0F;
   private static final float ахК = 8.0F;
   private static final float ах弟 = 8.0F;
   private static final String ахО = new String("Войд");
   private static final String ахВ = new String("Свечение");
   private static final String ахЬ = new String("Свечение");
   private static final String ахУ = new String("Свечение");
   private static final String ахб = new String("Свечение");

   private static int method_441__int(LivingEntityRenderState var0) {
      int var1 = method_42d__int(var0);
      if (var1 != Integer.MIN_VALUE) {
         return var1;
      } else {
         int sx = var0.entityType == null ? 0 : var0.entityType.hashCode();
         int sxx = Math.round((float)var0.x * 8.0F);
         int sxxx = Math.round((float)var0.y * 8.0F);
         int sxxxx = Math.round((float)var0.z * 8.0F);
         int sxxxxx = sx * 31 + sxx;
         sxxxxx = sxxxxx * 31 + sxxx;
         return sxxxxx * 31 + sxxxx;
      }
   }

   public float method_42d__float(LivingEntityRenderState var1) {
      if (var1 == null) {
         return 0.0F;
      } else if (!this.isEnabled()) {
         // Метод вызывается на КАЖДУЮ сущность каждый кадр (через getRenderType и через
         // submitModel). При выключенном модуле ответ всегда 0, и раньше путь до него
         // проходил через чЕ(), ключ сущности и обращение к Map анимаций.
         return 0.0F;
      } else {
         this.чЕ();
         int var2 = method_441__int(var1);
         boolean var3 = this.А(var1);
         ChamsModule.GlowAnimation var4 = this.ЕК.get(var2);
         if (var4 == null && !var3) {
            return 0.0F;
         } else {
            if (var4 == null) {
               var4 = new ChamsModule.GlowAnimation();
               var4.必Щ = var3 ? 1.0F : 0.0F;
               this.ЕК.put(var2, var4);
            }

            long var5 = System.nanoTime();
            float var7 = var4.Нl == 0L ? 0.0F : Math.min((float)(var5 - var4.Нl) / 1.0E9F, 0.05F);
            var4.Нl = var5;
            float var8 = var3 ? 1.0F : 0.0F;
            float var9 = var8 - var4.必Щ;
            var4.必а += var9 * 42.0F * var7;
            var4.必а = var4.必а * (float)Math.exp((double)(-13.0F * var7));
            var4.必Щ = var4.必Щ + var4.必а * var7;
            if (var4.必Щ < 0.0F) {
               var4.必Щ = 0.0F;
               var4.必а = 0.0F;
            } else if (var4.必Щ > 1.12F) {
               var4.必Щ = 1.12F;
               var4.必а *= -0.22F;
            }

            if (!var3 && var4.必Щ <= 0.001F) {
               this.ЕК.remove(var2);
               return 0.0F;
            } else {
               return var4.必Щ;
            }
         }
      }
   }

   public int ЕЩ() {
      this.чЕ();
      if (this.modeSetting.is(ахэ)) {
         return 1;
      } else {
         return this.modeSetting.is(ах2) ? 2 : 0;
      }
   }

   public boolean method_42d__boolean(LivingEntityRenderState var1) {
      return this.ЕЩ() != 0 && this.hideArmorAndItemsSetting.getValue() && this.method_42d__float(var1) > 0.001F;
   }

   private void чЕ() {
      String var1 = this.modeSetting.getPendingName();
      if (var1 != null) {
         if (ах6.equals(var1)) {
            this.modeSetting.selectByName(ах8);
         } else if (ахю.equals(var1) || ахм.equals(var1)) {
            this.modeSetting.selectByName(ахь);
         }
      }
   }

   public float ЭБ() {
      return this.glowRadiusSetting.getValue();
   }

   private static float[] с(int var0) {
      float[] var1 = ColorUtils.normalizedRgba(var0);
      return new float[]{var1[0], var1[1], var1[2], var1[3] <= 0.0F ? 1.0F : var1[3]};
   }

   public float ЭЭ() {
      return this.intensitySetting.getValue();
   }

   private boolean с(PlayerRenderState var1) {
      int var2 = method_42d__int(var1);
      LocalPlayer var3 = MC.player;
      if (var3 != null && var2 == var3.getId()) {
         return MC.options.getCameraType().isFirstPerson() && MC.getCameraEntity() == var3 ? false : this.targetsSetting.isSelected(ахп);
      } else {
         if ((MC.level == null ? null : MC.level.getEntity(var2)) instanceof Player var5) {
            if (DimasikClient.getInstance().getManagers().getModules().getAntiBot().Е2.contains(var5)) {
               return false;
            }

            if (this.г(var5)) {
               return this.targetsSetting.isSelected(ахЫ);
            }
         }

         return this.targetsSetting.isSelected(ах诶);
      }
   }

   public boolean АO() {
      return this.depthSetting.is(ахе);
   }

   public static ChamsModule method_431__ChamsModule_gg2rer() {
      return DimasikClient.getInstance() != null
            && DimasikClient.getInstance().getManagers() != null
            && DimasikClient.getInstance().getManagers().getModules() != null
         ? DimasikClient.getInstance().getManagers().getModules().getChams()
         : null;
   }

   public static int method_42d__int(LivingEntityRenderState var0) {
      return var0 instanceof PlayerRenderState var1 ? var1.id : ((RenderStateEntityId)var0).dimasik$getEntityId();
   }

   @Override
   public void onDisable() {
      PrismaticChamsRenderer.Пя();
      PrismaticChamsRenderer.П5();
   }

   public float[] method_431__floatArray1() {
      return с(this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.topAccentSetting.getValue());
   }

   private boolean г(Player var1) {
      return var1.getGameProfile() != null && var1.getGameProfile().name() != null
         ? DimasikClient.getInstance().getManagers().getFriends().containsName(var1.getGameProfile().name())
         : false;
   }

   public boolean method_441__boolean(LivingEntityRenderState var1) {
      return this.method_42d__float(var1) > 0.001F;
   }

   private boolean А(LivingEntityRenderState var1) {
      if (!this.isEnabled() || var1 == null || MC.level == null) {
         return false;
      } else if (var1.isInvisible && !this.targetsSetting.isSelected(ахМ)) {
         return false;
      } else {
         float var2 = Math.max(1.0F, this.distanceSetting.getValue());
         if (var1.distanceToCameraSq > (double)(var2 * var2)) {
            return false;
         } else {
            return var1 instanceof PlayerRenderState var3 ? this.с(var3) : this.targetsSetting.isSelected(ахч);
         }
      }
   }

   public boolean б(LivingEntityRenderState var1) {
      return this.hideVanillaShadowSetting.getValue() && this.method_42d__float(var1) > 0.001F;
   }

   public float[] А() {
      return this.ЕЩ() == 0
         ? this.method_431__floatArray1()
         : с(this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN_TWO) : this.bottomAccentSetting.getValue());
   }

   public boolean Аl() {
      return this.depthSetting.is(ахи);
   }

   public float ЭА() {
      return this.refractionSetting.getValue();
   }

   public float Эв() {
      return this.glowSetting.getValue();
   }

   public boolean АР() {
      Iterator var1 = this.ЕК.entrySet().iterator();

      while (var1.hasNext()) {
         ChamsModule.GlowAnimation var2 = (ChamsModule.GlowAnimation)((Entry)var1.next()).getValue();
         if (var2.必Щ > 0.001F || Math.abs(var2.必а) > 0.001F) {
            return true;
         }

         var1.remove();
      }

      return false;
   }

   public float Эб() {
      return this.opacitySetting.getValue();
   }

   public static ChamsModule method_42d__ChamsModule_gg2rer() {
      ChamsModule var0 = method_431__ChamsModule_gg2rer();
      return var0 == null || !var0.isEnabled() && !var0.АР() ? null : var0;
   }

   public ChamsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.targetsSetting = new MultiToggleSetting(
         асС,
         new SettingOption(асд, true),
         new SettingOption(асИ, true),
         new SettingOption(ас9, true),
         new SettingOption(аск, false),
         new SettingOption(ас3, true)
      );
      this.modeSetting = new ModeSetting(ас衣, new SettingOption(асХ), new SettingOption(ас1), new SettingOption(асн));
      this.depthSetting = new ModeSetting(ас_, new SettingOption(ас0), new SettingOption(асу), new SettingOption(асI));
      this.hideArmorAndItemsSetting = new BooleanSetting(асы, true).visibleWhen(() -> !this.modeSetting.is(ахб));
      this.hideVanillaShadowSetting = new BooleanSetting(асш, true);
      this.distanceSetting = new SliderSetting(асц, 96.0F, 8.0F, 256.0F).withStep(1.0F);
      this.useThemeColorSetting = new BooleanSetting(ахЩ, true);
      this.topAccentSetting = new ColorSetting(аха, false, -14757377).visibleWhen(() -> !this.useThemeColorSetting.getValue());
      this.bottomAccentSetting = new ColorSetting(ахх, false, -3068161).visibleWhen(() -> !this.useThemeColorSetting.getValue() && !this.modeSetting.is(ахУ));
      this.glowSetting = new SliderSetting(ахП, 1.2F, 0.0F, 3.0F).withStep(0.05F).visibleWhen(() -> this.modeSetting.is(ахЬ));
      this.glowRadiusSetting = new SliderSetting(ахШ, 1.4F, 0.5F, 4.0F).withStep(0.1F).visibleWhen(() -> this.modeSetting.is(ахВ));
      this.intensitySetting = new SliderSetting(ахт, 1.35F, 0.35F, 3.0F).withStep(0.05F);
      this.opacitySetting = new SliderSetting(ахЙ, 1.0F, 0.25F, 1.0F).withStep(0.01F);
      this.refractionSetting = new SliderSetting(ахъ, 0.72F, 0.35F, 1.15F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(ахО));
      this.ЕК = new ConcurrentHashMap<>();
      this.addSettings(
         new Setting[]{
            this.targetsSetting,
            this.modeSetting,
            this.depthSetting,
            this.hideArmorAndItemsSetting,
            this.hideVanillaShadowSetting,
            this.distanceSetting,
            this.useThemeColorSetting,
            this.topAccentSetting,
            this.bottomAccentSetting,
            this.intensitySetting,
            this.opacitySetting,
            this.glowSetting,
            this.glowRadiusSetting,
            this.refractionSetting
         }
      );
   }

   private static final class GlowAnimation {
      float 必Щ;
      float 必а;
      long Нl;
   }
}
