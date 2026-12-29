package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import sg.ec.compat.RenderSystem;
import org.joml.Vector4f;

public class HandsModule extends Module {
   private static final String FILL_MODE_NAME = "Заливка";
   private static final String Щ西 = null;
   private static final String ЩК = null;
   private static final String Щ弟 = null;
   private static final String ЩО = null;
   private static final String ЩВ = null;
   private static final String ЩЬ = null;
   private static final String ЩУ = null;
   public static volatile boolean captureActive;
   public static RenderTarget captureTarget;
   private final ModeSetting modeSetting;
   private final BooleanSetting useThemeColorSetting;
   private final BooleanSetting useItemColorSetting;
   private final SliderSetting blendingSetting;
   private final SliderSetting mirrorDistortionSetting;
   private final SliderSetting blurStrengthSetting;
   private final BooleanSetting rainbowSetting;
   private final SliderSetting rainbowSpeedSetting;
   private final SliderSetting rainbowScaleSetting;
   private final ColorSetting fillColorSetting;
   private final SliderSetting fillOpacitySetting;
   private final BooleanSetting preserveShadowsSetting;
   private final SliderSetting shadowStrengthSetting;
   private final ModeSetting shaderStyleSetting;
   private final ColorSetting primaryShaderColorSetting;
   private final BooleanSetting secondaryColorSetting;
   private final ColorSetting secondaryShaderColorSetting;
   private final SliderSetting shaderSpeedSetting;
   private final SliderSetting shaderScaleSetting;
   private final SliderSetting shaderGlowSetting;
   private final SliderSetting shaderQualitySetting;
   private final BooleanSetting starsSetting;
   private final SliderSetting shaderOpacitySetting;
   private final BooleanSetting preserveShaderShadowsSetting;
   private final SliderSetting shaderShadowStrengthSetting;
   private final BooleanSetting glowSetting;
   private final SliderSetting blurSetting;
   private final SliderSetting brightnessSetting;
   private final ColorSetting primaryGlowColorSetting;
   private final ColorSetting secondaryGlowColorSetting;
   private final SliderSetting innerGlowSetting;
   private final BooleanSetting outlineSetting;
   private final ColorSetting outlineColorSetting;
   private final SliderSetting outlineThicknessSetting;
   private final BooleanSetting fastModeSetting;
   private final BooleanSetting trailSetting;
   private final ModeSetting trailModeSetting;
   private final SliderSetting energyLengthSetting;
   private final SliderSetting energyBrightnessSetting;
   private final SliderSetting energyMotionSetting;
   private final SliderSetting energyPulseSetting;
   private final SliderSetting trailBehindCameraSetting;
   private final SliderSetting ribbonLengthSetting;
   private final SliderSetting ribbonWidthSetting;
   private final SliderSetting ribbonBrightnessSetting;
   private final SliderSetting cameraRibbonStrengthSetting;
   private final SliderSetting ribbonRiseSetting;
   private final SliderSetting ribbonBendSetting;
   private final SliderSetting waveSpeedSetting;
   private final BooleanSetting trailOnAttackSetting;
   private final BooleanSetting trailWhileEatingSetting;
   private final SliderSetting fadeSpeedSetting;
   private final SliderSetting riseSetting;
   private final SliderSetting swaySetting;
   private final SliderSetting cameraTrailSetting;
   private final SliderSetting turbulenceSetting;
   private final SliderSetting flickerSetting;
   private TextureTarget captureFramebuffer;
   private boolean capturing;
   private long enabledAtMillis;
   private static final String MODULE_NAME = new String("Hands");
   private static final String MODULE_DESCRIPTION = new String("Визуальные эффекты рук от первого лица");
   private static final String MODE_LABEL = new String("Режим");
   private static final String NOTHING_OPTION = new String("Nothing");
   private static final String FILL_OPTION = new String("Заливка");
   private static final String SHADER_OPTION = new String("Шейдер");
   private static final String MIRROR_OPTION = new String("Зеркало");
   private static final String SHADER_MIRROR_OPTION = new String("Шейдер + Зеркало");
   private static final String NOTHING_DUPLICATE_OPTION = new String("Nothing");
   private static final String USE_THEME_COLOR_LABEL = new String("Авто цвет под тему");
   private static final String USE_ITEM_COLOR_LABEL = new String("Авто цвет под предмет");
   private static final String BLENDING_LABEL = new String("Смешивание");
   private static final float BLENDING_DEFAULT = 0.5F;
   private static final float BLENDING_STEP = 0.01F;
   private static final String MIRROR_DISTORTION_LABEL = new String("Искажение зеркала");
   private static final float MIRROR_DISTORTION_STEP = 0.05F;
   private static final String BLUR_STRENGTH_LABEL = new String("Сила размытия");
   private static final float BLUR_STRENGTH_MIN = 0.1F;
   private static final float BLUR_STRENGTH_MAX = 3.0F;
   private static final float BLUR_STRENGTH_STEP = 0.05F;
   private static final String RAINBOW_LABEL = new String("Радужная");
   private static final String RAINBOW_SPEED_LABEL = new String("Скорость радуги");
   private static final float RAINBOW_SPEED_DEFAULT = 0.4F;
   private static final float RAINBOW_SPEED_STEP = 0.05F;
   private static final String RAINBOW_SCALE_LABEL = new String("Масштаб радуги");
   private static final float RAINBOW_SCALE_MIN = 0.2F;
   private static final float RAINBOW_SCALE_MAX = 3.0F;
   private static final float RAINBOW_SCALE_STEP = 0.1F;
   private static final String FILL_COLOR_LABEL = new String("Цвет заливки");
   private static final int FILL_COLOR_DEFAULT = -48060;
   private static final String FILL_OPACITY_LABEL = new String("Прозрачность заливки");
   private static final float FILL_OPACITY_DEFAULT = 0.8F;
   private static final float FILL_OPACITY_STEP = 0.05F;
   private static final String PRESERVE_SHADOWS_LABEL = new String("Сохранить тени");
   private static final String SHADOW_STRENGTH_LABEL = new String("Сила теней");
   private static final float SHADOW_STRENGTH_DEFAULT = 0.3F;
   private static final float SHADOW_STRENGTH_STEP = 0.05F;
   private static final String SHADER_STYLE_LABEL = new String("Стиль шейдера");
   private static final String DEFAULT_SHADER_OPTION = new String("Шейдер");
   private static final String HAND_SHADER_OPTION = new String("HandShader");
   private static final String NEBULA_SHADER_OPTION = new String("Туманность");
   private static final String SPACE_SHADER_OPTION = new String("Космос");
   private static final String GRADIENT_SHADER_OPTION = new String("Градиент");
   private static final String HOMIE_SHADER_OPTION = new String("Homie");
   private static final String PRIMARY_SHADER_COLOR_LABEL = new String("Цвет шейдера 1");
   private static final int PRIMARY_SHADER_COLOR_DEFAULT = -3632385;
   private static final String SECONDARY_COLOR_LABEL = new String("Второй цвет");
   private static final String SECONDARY_SHADER_COLOR_LABEL = new String("Цвет шейдера 2");
   private static final int SECONDARY_SHADER_COLOR_DEFAULT = -11534136;
   private static final String SHADER_SPEED_LABEL = new String("Скорость шейдера");
   private static final float SHADER_SPEED_DEFAULT = 1.5F;
   private static final float SHADER_SPEED_MIN = 0.05F;
   private static final float SHADER_SPEED_MAX = 2.5F;
   private static final float SHADER_SPEED_STEP = 0.05F;
   private static final String SHADER_SCALE_LABEL = new String("Масштаб шейдера");
   private static final float SHADER_SCALE_DEFAULT = 1.5F;
   private static final float SHADER_SCALE_MIN = 0.2F;
   private static final float SHADER_SCALE_MAX = 5.0F;
   private static final float SHADER_SCALE_STEP = 0.1F;
   private static final String SHADER_GLOW_LABEL = new String("Свечение шейдера");
   private static final float SHADER_GLOW_DEFAULT = 1.2F;
   private static final float SHADER_GLOW_MAX = 3.0F;
   private static final float SHADER_GLOW_STEP = 0.05F;
   private static final String SHADER_QUALITY_LABEL = new String("Качество шейдера");
   private static final float SHADER_QUALITY_MAX = 3.0F;
   private static final String STARS_LABEL = new String("Звёзды");
   private static final String SHADER_OPACITY_LABEL = new String("Прозрачность шейдера");
   private static final float SHADER_OPACITY_STEP = 0.05F;
   private static final String PRESERVE_SHADER_SHADOWS_LABEL = new String("Сохранить тени шейдера");
   private static final String SHADER_SHADOW_STRENGTH_LABEL = new String("Сила теней шейдера");
   private static final float SHADER_SHADOW_STRENGTH_DEFAULT = 0.5F;
   private static final float SHADER_SHADOW_STRENGTH_STEP = 0.05F;
   private static final String GLOW_LABEL = new String("Глов");
   private static final String BLUR_LABEL = new String("Размытие");
   private static final float BLUR_DEFAULT = 3.0F;
   private static final float BLUR_MAX = 5.0F;
   private static final String BRIGHTNESS_LABEL = new String("Яркость");
   private static final float BRIGHTNESS_MIN = 0.5F;
   private static final float BRIGHTNESS_MAX = 5.0F;
   private static final float BRIGHTNESS_STEP = 0.1F;
   private static final String PRIMARY_GLOW_COLOR_LABEL = new String("Цвет глова 1");
   private static final String SECONDARY_GLOW_COLOR_LABEL = new String("Цвет глова 2");
   private static final int SECONDARY_GLOW_COLOR_DEFAULT = -54784;
   private static final String INNER_GLOW_LABEL = new String("Внутреннее свечение");
   private static final float INNER_GLOW_DEFAULT = 0.65F;
   private static final float INNER_GLOW_MAX = 1.5F;
   private static final float INNER_GLOW_STEP = 0.05F;
   private static final String OUTLINE_LABEL = new String("Обводка");
   private static final String OUTLINE_COLOR_LABEL = new String("Цвет обводки");
   private static final String OUTLINE_THICKNESS_LABEL = new String("Толщина обводки");
   private static final float OUTLINE_THICKNESS_MIN = 0.5F;
   private static final float OUTLINE_THICKNESS_STEP = 0.5F;
   private static final String FAST_MODE_LABEL = new String("Быстрый режим");
   private static final String TRAIL_LABEL = new String("Шлейф");
   private static final String TRAIL_MODE_LABEL = new String("Режим шлейфа");
   private static final String NORMAL_TRAIL_OPTION = new String("Обычный");
   private static final String ENERGY_TRAIL_OPTION = new String("Энергия");
   private static final String RIBBON_TRAIL_OPTION = new String("Ленты");
   private static final String ENERGY_LENGTH_LABEL = new String("Длина энергии");
   private static final float ENERGY_LENGTH_MIN = 0.4F;
   private static final float ENERGY_LENGTH_STEP = 0.05F;
   private static final String ENERGY_BRIGHTNESS_LABEL = new String("Яркость энергии");
   private static final float ENERGY_BRIGHTNESS_DEFAULT = 1.35F;
   private static final float ENERGY_BRIGHTNESS_MIN = 0.5F;
   private static final float ENERGY_BRIGHTNESS_MAX = 2.5F;
   private static final float ENERGY_BRIGHTNESS_STEP = 0.05F;
   private static final String ENERGY_MOTION_LABEL = new String("Движение энергии");
   private static final float ENERGY_MOTION_DEFAULT = 1.3F;
   private static final float ENERGY_MOTION_STEP = 0.05F;
   private static final String ENERGY_PULSE_LABEL = new String("Пульсация энергии");
   private static final float ENERGY_PULSE_STEP = 0.05F;
   private static final String TRAIL_BEHIND_CAMERA_LABEL = new String("Шлейф за камерой");
   private static final float TRAIL_BEHIND_CAMERA_DEFAULT = 0.05F;
   private static final float TRAIL_BEHIND_CAMERA_STEP = 0.05F;
   private static final String RIBBON_LENGTH_LABEL = new String("Длина лент");
   private static final float RIBBON_LENGTH_DEFAULT = 0.3F;
   private static final float RIBBON_LENGTH_MIN = 0.15F;
   private static final float RIBBON_LENGTH_MAX = 3.0F;
   private static final float RIBBON_LENGTH_STEP = 0.05F;
   private static final String RIBBON_WIDTH_LABEL = new String("Ширина лент");
   private static final float RIBBON_WIDTH_DEFAULT = 0.55F;
   private static final float RIBBON_WIDTH_MIN = 0.25F;
   private static final float RIBBON_WIDTH_MAX = 1.5F;
   private static final float RIBBON_WIDTH_STEP = 0.05F;
   private static final String RIBBON_BRIGHTNESS_LABEL = new String("Яркость лент");
   private static final float RIBBON_BRIGHTNESS_MAX = 2.5F;
   private static final float RIBBON_BRIGHTNESS_STEP = 0.05F;
   private static final String CAMERA_RIBBON_STRENGTH_LABEL = new String("Сила лент за камерой");
   private static final float CAMERA_RIBBON_STRENGTH_DEFAULT = 0.1F;
   private static final float CAMERA_RIBBON_STRENGTH_STEP = 0.05F;
   private static final String RIBBON_RISE_LABEL = new String("Подъём лент");
   private static final float RIBBON_RISE_DEFAULT = 0.32F;
   private static final float RIBBON_RISE_STEP = 0.01F;
   private static final String RIBBON_BEND_LABEL = new String("Изгиб лент");
   private static final float RIBBON_BEND_STEP = 0.05F;
   private static final String WAVE_SPEED_LABEL = new String("Скорость волн");
   private static final float WAVE_SPEED_DEFAULT = 1.5F;
   private static final float WAVE_SPEED_MAX = 3.0F;
   private static final float WAVE_SPEED_STEP = 0.05F;
   private static final String TRAIL_ON_ATTACK_LABEL = new String("Шлейф при ударе");
   private static final String TRAIL_WHILE_EATING_LABEL = new String("Шлейф при еде");
   private static final String FADE_SPEED_LABEL = new String("Скорость затухания");
   private static final float FADE_SPEED_DEFAULT = 0.04F;
   private static final float FADE_SPEED_MIN = 0.002F;
   private static final float FADE_SPEED_MAX = 0.2F;
   private static final float FADE_SPEED_STEP = 0.002F;
   private static final String RISE_LABEL = new String("Подъём");
   private static final float RISE_DEFAULT = 0.2F;
   private static final float RISE_MAX = 1.5F;
   private static final float RISE_STEP = 0.05F;
   private static final String SWAY_LABEL = new String("Качание");
   private static final float SWAY_MAX = 0.2F;
   private static final float SWAY_STEP = 0.005F;
   private static final String CAMERA_TRAIL_LABEL = new String("Шлейф от камеры");
   private static final float CAMERA_TRAIL_STEP = 0.05F;
   private static final String TURBULENCE_LABEL = new String("Турбулентность");
   private static final float TURBULENCE_DEFAULT = 0.02F;
   private static final float TURBULENCE_MAX = 0.6F;
   private static final float TURBULENCE_STEP = 0.01F;
   private static final String FLICKER_LABEL = new String("Мерцание");
   private static final float FLICKER_DEFAULT = 0.2F;
   private static final float FLICKER_MAX = 0.2F;
   private static final float FLICKER_STEP = 0.01F;
   private static final String CAPTURE_TARGET_LABEL = new String("hands-capture");
   private static final String FILL_SELECTION = new String("Заливка");
   private static final String SHADER_SELECTION = new String("Шейдер");
   private static final String MIRROR_SELECTION = new String("Зеркало");
   private static final String SHADER_MIRROR_SELECTION = new String("Шейдер + Зеркало");
   private static final String NOTHING_SELECTION = new String("Nothing");
   private static final String SHADER_MODE_LABEL = new String("Шейдер");
   private static final String MIRROR_MODE_LABEL = new String("Зеркало");
   private static final String HAND_SHADER_SELECTION = new String("HandShader");
   private static final String NEBULA_SHADER_SELECTION = new String("Туманность");
   private static final String SPACE_SHADER_SELECTION = new String("Космос");
   private static final String GRADIENT_SHADER_SELECTION = new String("Градиент");
   private static final String HOMIE_SHADER_SELECTION = new String("Homie");
   private static final float MILLIS_PER_SECOND = 1000.0F;
   private static final String NORMAL_TRAIL_SELECTION = new String("Обычный");
   private static final String ENERGY_TRAIL_SELECTION = new String("Энергия");
   private static final String RIBBON_TRAIL_SELECTION = new String("Ленты");
   private static final String GRADIENT_QUALITY_LABEL = new String("Градиент");

   public float getFlicker() {
      return this.flickerSetting.getValue();
   }

   public int getTrailModeId() {
      return this.isRibbonTrail() ? 2 : (this.isEnergyTrail() ? 1 : 0);
   }

   public boolean isRainbowEnabled() {
      return this.rainbowSetting.getValue();
   }

   public float getEnergyLength() {
      return this.energyLengthSetting.getValue();
   }

   public float getFadeSpeed() {
      return this.fadeSpeedSetting.getValue();
   }

   public float getBrightness() {
      return this.brightnessSetting.getValue();
   }

   public int getFillColor() {
      return this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.fillColorSetting.getValue();
   }

   public boolean isTrailOnAttackEnabled() {
      return this.trailOnAttackSetting.getValue();
   }

   public boolean usesItemColor() {
      return this.useItemColorSetting.getValue();
   }

   public float getEnergyBrightness() {
      return this.energyBrightnessSetting.getValue();
   }

   public int getPrimaryGlowColor() {
      return this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.primaryGlowColorSetting.getValue();
   }

   public boolean preservesShadows() {
      return this.preserveShadowsSetting.getValue();
   }

   public float getEnergyPulse() {
      return this.energyPulseSetting.getValue();
   }

   public boolean isTrailWhileEatingEnabled() {
      return this.trailWhileEatingSetting.getValue();
   }

   public float getShaderOpacity() {
      return this.shaderOpacitySetting.getValue();
   }

   public boolean shouldCaptureHands() {
      return this.isEnabled() && (!this.isNothingMode() || this.glowSetting.getValue() || this.outlineSetting.getValue());
   }

   public float getRainbowSpeed() {
      return this.rainbowSpeedSetting.getValue();
   }

   public float getShaderGlow() {
      return this.shaderGlowSetting.getValue();
   }

   public float getShadowStrength() {
      return this.shadowStrengthSetting.getValue();
   }

   public float getBlending() {
      return this.blendingSetting.getValue();
   }

   public float getWaveSpeed() {
      return this.waveSpeedSetting.getValue();
   }

   public boolean usesMirror() {
      return this.modeSetting.is(MIRROR_SELECTION) || this.isShaderMirrorMode();
   }

   public float getBlurStrength() {
      return this.blurStrengthSetting.getValue();
   }

   public boolean isFillMode() {
      return this.modeSetting.is(FILL_SELECTION);
   }

   public float getOutlineThickness() {
      return this.outlineThicknessSetting.getValue();
   }

   public int getSecondaryGlowColor() {
      return this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN_TWO) : this.secondaryGlowColorSetting.getValue();
   }

   public float getRibbonLength() {
      return this.ribbonLengthSetting.getValue();
   }

   public float getShaderSpeed() {
      return this.shaderSpeedSetting.getValue();
   }

   public void beginCapture() {
      if (this.shouldCaptureHands() && !this.capturing && MC.player != null && MC.level != null) {
         RenderTarget mainTarget = MC.gameRenderer.mainRenderTarget();
         int width = Math.max(1, mainTarget.width);
         int height = Math.max(1, mainTarget.height);
         if (this.captureFramebuffer == null) {
            this.captureFramebuffer = new TextureTarget(CAPTURE_TARGET_LABEL, width, height, true, GpuFormat.RGBA8_UNORM);
         } else if (this.captureFramebuffer.width != width || this.captureFramebuffer.height != height) {
            this.captureFramebuffer.resize(width, height);
         }

         RenderSystem.getDevice()
            .createCommandEncoder()
            .clearColorAndDepthTextures(sg.ec.compat.RenderSystem.getColorTexture(this.captureFramebuffer), new Vector4f(0.0F), sg.ec.compat.RenderSystem.getDepthTexture(this.captureFramebuffer), 0.0);
         captureTarget = this.captureFramebuffer;
         captureActive = true;
         this.capturing = true;
      }
   }

   public boolean isNothingMode() {
      return this.modeSetting.is(NOTHING_SELECTION);
   }

   public boolean isEnergyTrail() {
      return this.isTrailEnabled() && this.trailModeSetting.is(ENERGY_TRAIL_SELECTION);
   }

   public float getCameraRibbonStrength() {
      return this.cameraRibbonStrengthSetting.getValue();
   }

   public float getRibbonWidth() {
      return this.ribbonWidthSetting.getValue();
   }

   public void endCapture() {
      if (this.capturing) {
         captureActive = false;
         captureTarget = null;
         this.capturing = false;
         if (this.isEnabled() && this.captureFramebuffer != null && MC.gameRenderer.mainRenderTarget() != null) {
            HandsEffectRenderer.INSTANCE.composite(this.captureFramebuffer, MC.gameRenderer.mainRenderTarget(), this);
         }
      }
   }

   public float getShaderScale() {
      return this.shaderScaleSetting.getValue();
   }

   @Override
   public void onEnable() {
      this.enabledAtMillis = System.currentTimeMillis();
   }

   public boolean isGlowEnabled() {
      return this.glowSetting.getValue();
   }

   public int getEffectModeId() {
      if (this.isNothingMode()) {
         return 4;
      } else {
         return this.isFillMode() ? 0 : (this.modeSetting.is(SHADER_MODE_LABEL) ? 1 : (this.modeSetting.is(MIRROR_MODE_LABEL) ? 2 : 3));
      }
   }

   public boolean usesShader() {
      return this.modeSetting.is(SHADER_SELECTION) || this.isShaderMirrorMode();
   }

   public float getSway() {
      return this.swaySetting.getValue();
   }

   public int getShaderStyleId() {
      if (this.shaderStyleSetting.is(HAND_SHADER_SELECTION)) {
         return 4;
      } else if (this.shaderStyleSetting.is(NEBULA_SHADER_SELECTION)) {
         return 1;
      } else if (this.shaderStyleSetting.is(SPACE_SHADER_SELECTION)) {
         return 2;
      } else if (this.shaderStyleSetting.is(GRADIENT_SHADER_SELECTION)) {
         return 3;
      } else {
         return this.shaderStyleSetting.is(HOMIE_SHADER_SELECTION) ? 5 : 0;
      }
   }

   public int getSecondaryShaderColor() {
      if (this.useThemeColorSetting.getValue()) {
         return this.secondaryColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN_TWO) : ThemeEditor.Я(ThemeColorRole.MAIN);
      } else {
         return this.secondaryColorSetting.getValue() ? this.secondaryShaderColorSetting.getValue() : this.primaryShaderColorSetting.getValue();
      }
   }

   public int getOutlineColor() {
      if (this.useItemColorSetting.getValue()) {
         return -1;
      } else {
         return this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.outlineColorSetting.getValue();
      }
   }

   public float getTrailBehindCamera() {
      return this.trailBehindCameraSetting.getValue();
   }

   public int getPrimaryShaderColor() {
      return this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.primaryShaderColorSetting.getValue();
   }

   public float getRainbowScale() {
      return this.rainbowScaleSetting.getValue();
   }

   public boolean isShaderMirrorMode() {
      return this.modeSetting.is(SHADER_MIRROR_SELECTION);
   }

   public boolean isOutlineEnabled() {
      return this.outlineSetting.getValue();
   }

   public float getRise() {
      return this.riseSetting.getValue();
   }

   public HandsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.modeSetting = new ModeSetting(
         MODE_LABEL,
         new SettingOption(NOTHING_OPTION),
         new SettingOption(FILL_OPTION),
         new SettingOption(SHADER_OPTION),
         new SettingOption(MIRROR_OPTION),
         new SettingOption(SHADER_MIRROR_OPTION),
         new SettingOption(NOTHING_DUPLICATE_OPTION)
      );
      this.useThemeColorSetting = new BooleanSetting(USE_THEME_COLOR_LABEL, true);
      this.useItemColorSetting = new BooleanSetting(USE_ITEM_COLOR_LABEL, false);
      this.blendingSetting = new SliderSetting(BLENDING_LABEL, 0.5F, 0.0F, 1.0F).withStep(0.01F).visibleWhen(this::usesMirror);
      this.mirrorDistortionSetting = new SliderSetting(MIRROR_DISTORTION_LABEL, 0.0F, 0.0F, 1.0F).withStep(0.05F).visibleWhen(this::usesMirror);
      this.blurStrengthSetting = new SliderSetting(BLUR_STRENGTH_LABEL, 1.0F, 0.1F, 3.0F).withStep(0.05F).visibleWhen(this::usesMirror);
      this.rainbowSetting = new BooleanSetting(RAINBOW_LABEL, false).visibleWhen(this::isFillMode);
      this.rainbowSpeedSetting = new SliderSetting(RAINBOW_SPEED_LABEL, 0.4F, 0.0F, 2.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.isFillMode() && this.rainbowSetting.getValue());
      this.rainbowScaleSetting = new SliderSetting(RAINBOW_SCALE_LABEL, 1.0F, 0.2F, 3.0F)
         .withStep(0.1F)
         .visibleWhen(() -> this.isFillMode() && this.rainbowSetting.getValue());
      this.fillColorSetting = new ColorSetting(FILL_COLOR_LABEL, false, -48060)
         .visibleWhen(() -> this.isFillMode() && !this.rainbowSetting.getValue() && !this.useThemeColorSetting.getValue());
      this.fillOpacitySetting = new SliderSetting(FILL_OPACITY_LABEL, 0.8F, 0.0F, 1.0F).withStep(0.05F).visibleWhen(this::isFillMode);
      this.preserveShadowsSetting = new BooleanSetting(PRESERVE_SHADOWS_LABEL, true).visibleWhen(this::isFillMode);
      this.shadowStrengthSetting = new SliderSetting(SHADOW_STRENGTH_LABEL, 0.3F, 0.0F, 1.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.isFillMode() && this.preserveShadowsSetting.getValue());
      this.shaderStyleSetting = new ModeSetting(
            SHADER_STYLE_LABEL,
            new SettingOption(DEFAULT_SHADER_OPTION),
            new SettingOption(HAND_SHADER_OPTION),
            new SettingOption(NEBULA_SHADER_OPTION),
            new SettingOption(SPACE_SHADER_OPTION),
            new SettingOption(GRADIENT_SHADER_OPTION),
            new SettingOption(HOMIE_SHADER_OPTION)
         )
         .visibleWhen(this::usesShader);
      this.primaryShaderColorSetting = new ColorSetting(PRIMARY_SHADER_COLOR_LABEL, false, -3632385)
         .visibleWhen(() -> this.usesShader() && !this.useThemeColorSetting.getValue());
      this.secondaryColorSetting = new BooleanSetting(SECONDARY_COLOR_LABEL, false).visibleWhen(this::usesShader);
      this.secondaryShaderColorSetting = new ColorSetting(SECONDARY_SHADER_COLOR_LABEL, false, -11534136)
         .visibleWhen(() -> this.usesShader() && this.secondaryColorSetting.getValue() && !this.useThemeColorSetting.getValue());
      this.shaderSpeedSetting = new SliderSetting(SHADER_SPEED_LABEL, 1.5F, 0.05F, 2.5F).withStep(0.05F).visibleWhen(this::usesShader);
      this.shaderScaleSetting = new SliderSetting(SHADER_SCALE_LABEL, 1.5F, 0.2F, 5.0F).withStep(0.1F).visibleWhen(this::usesShader);
      this.shaderGlowSetting = new SliderSetting(SHADER_GLOW_LABEL, 1.2F, 0.0F, 3.0F).withStep(0.05F).visibleWhen(this::usesShader);
      this.shaderQualitySetting = new SliderSetting(SHADER_QUALITY_LABEL, 2.0F, 1.0F, 3.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.usesShader() && !this.shaderStyleSetting.is(GRADIENT_QUALITY_LABEL));
      this.starsSetting = new BooleanSetting(STARS_LABEL, true).visibleWhen(this::usesShader);
      this.shaderOpacitySetting = new SliderSetting(SHADER_OPACITY_LABEL, 1.0F, 0.0F, 1.0F).withStep(0.05F).visibleWhen(this::usesShader);
      this.preserveShaderShadowsSetting = new BooleanSetting(PRESERVE_SHADER_SHADOWS_LABEL, false).visibleWhen(this::usesShader);
      this.shaderShadowStrengthSetting = new SliderSetting(SHADER_SHADOW_STRENGTH_LABEL, 0.5F, 0.0F, 1.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.usesShader() && this.preserveShaderShadowsSetting.getValue());
      this.glowSetting = new BooleanSetting(GLOW_LABEL, true);
      this.blurSetting = new SliderSetting(BLUR_LABEL, 3.0F, 1.0F, 5.0F).withStep(1.0F).visibleWhen(this.glowSetting::getValue);
      this.brightnessSetting = new SliderSetting(BRIGHTNESS_LABEL, 1.0F, 0.5F, 5.0F).withStep(0.1F).visibleWhen(this.glowSetting::getValue);
      this.primaryGlowColorSetting = new ColorSetting(PRIMARY_GLOW_COLOR_LABEL, false, -11713)
         .visibleWhen(() -> this.glowSetting.getValue() && !this.useThemeColorSetting.getValue() && !this.useItemColorSetting.getValue());
      this.secondaryGlowColorSetting = new ColorSetting(SECONDARY_GLOW_COLOR_LABEL, false, -54784)
         .visibleWhen(() -> this.glowSetting.getValue() && !this.useThemeColorSetting.getValue() && !this.useItemColorSetting.getValue());
      this.innerGlowSetting = new SliderSetting(INNER_GLOW_LABEL, 0.65F, 0.0F, 1.5F).withStep(0.05F).visibleWhen(this.glowSetting::getValue);
      this.outlineSetting = new BooleanSetting(OUTLINE_LABEL, true);
      this.fastModeSetting = new BooleanSetting(FAST_MODE_LABEL, false);
      this.outlineColorSetting = new ColorSetting(OUTLINE_COLOR_LABEL, true, -1)
         .visibleWhen(() -> this.outlineSetting.getValue() && !this.useThemeColorSetting.getValue() && !this.useItemColorSetting.getValue());
      this.outlineThicknessSetting = new SliderSetting(OUTLINE_THICKNESS_LABEL, 1.0F, 0.5F, 2.0F).withStep(0.5F).visibleWhen(this.outlineSetting::getValue);
      this.trailSetting = new BooleanSetting(TRAIL_LABEL, true).visibleWhen(this.glowSetting::getValue);
      this.trailModeSetting = new ModeSetting(
            TRAIL_MODE_LABEL, new SettingOption(NORMAL_TRAIL_OPTION), new SettingOption(ENERGY_TRAIL_OPTION), new SettingOption(RIBBON_TRAIL_OPTION)
         )
         .visibleWhen(this::isTrailEnabled);
      this.energyLengthSetting = new SliderSetting(ENERGY_LENGTH_LABEL, 1.0F, 0.4F, 2.0F).withStep(0.05F).visibleWhen(this::isEnergyTrail);
      this.energyBrightnessSetting = new SliderSetting(ENERGY_BRIGHTNESS_LABEL, 1.35F, 0.5F, 2.5F).withStep(0.05F).visibleWhen(this::isEnergyTrail);
      this.energyMotionSetting = new SliderSetting(ENERGY_MOTION_LABEL, 1.3F, 0.0F, 2.0F).withStep(0.05F).visibleWhen(this::isEnergyTrail);
      this.energyPulseSetting = new SliderSetting(ENERGY_PULSE_LABEL, 1.0F, 0.0F, 2.0F).withStep(0.05F).visibleWhen(this::isEnergyTrail);
      this.trailBehindCameraSetting = new SliderSetting(TRAIL_BEHIND_CAMERA_LABEL, 0.05F, 0.0F, 2.0F).withStep(0.05F).visibleWhen(this::isEnergyTrail);
      this.ribbonLengthSetting = new SliderSetting(RIBBON_LENGTH_LABEL, 0.3F, 0.15F, 3.0F).withStep(0.05F).visibleWhen(this::isRibbonTrail);
      this.ribbonWidthSetting = new SliderSetting(RIBBON_WIDTH_LABEL, 0.55F, 0.25F, 1.5F).withStep(0.05F).visibleWhen(this::isRibbonTrail);
      this.ribbonBrightnessSetting = new SliderSetting(RIBBON_BRIGHTNESS_LABEL, 1.0F, 0.0F, 2.5F).withStep(0.05F).visibleWhen(this::isRibbonTrail);
      this.cameraRibbonStrengthSetting = new SliderSetting(CAMERA_RIBBON_STRENGTH_LABEL, 0.1F, 0.0F, 2.0F).withStep(0.05F).visibleWhen(this::isRibbonTrail);
      this.ribbonRiseSetting = new SliderSetting(RIBBON_RISE_LABEL, 0.32F, 0.0F, 1.0F).withStep(0.01F).visibleWhen(this::isRibbonTrail);
      this.ribbonBendSetting = new SliderSetting(RIBBON_BEND_LABEL, 2.0F, 0.0F, 2.0F).withStep(0.05F).visibleWhen(this::isRibbonTrail);
      this.waveSpeedSetting = new SliderSetting(WAVE_SPEED_LABEL, 1.5F, 0.0F, 3.0F).withStep(0.05F).visibleWhen(this::isRibbonTrail);
      this.trailOnAttackSetting = new BooleanSetting(TRAIL_ON_ATTACK_LABEL, true).visibleWhen(this::isTrailEnabled);
      this.trailWhileEatingSetting = new BooleanSetting(TRAIL_WHILE_EATING_LABEL, true).visibleWhen(this::isTrailEnabled);
      this.fadeSpeedSetting = new SliderSetting(FADE_SPEED_LABEL, 0.04F, 0.002F, 0.2F).withStep(0.002F).visibleWhen(this::isNormalTrail);
      this.riseSetting = new SliderSetting(RISE_LABEL, 0.2F, 0.0F, 1.5F).withStep(0.05F).visibleWhen(this::isNormalTrail);
      this.swaySetting = new SliderSetting(SWAY_LABEL, 0.0F, 0.0F, 0.2F).withStep(0.005F).visibleWhen(this::isNormalTrail);
      this.cameraTrailSetting = new SliderSetting(CAMERA_TRAIL_LABEL, 0.0F, 0.0F, 2.0F).withStep(0.05F).visibleWhen(this::isNormalTrail);
      this.turbulenceSetting = new SliderSetting(TURBULENCE_LABEL, 0.02F, 0.0F, 0.6F).withStep(0.01F).visibleWhen(this::isNormalTrail);
      this.flickerSetting = new SliderSetting(FLICKER_LABEL, 0.2F, 0.0F, 0.2F).withStep(0.01F).visibleWhen(this::isNormalTrail);
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.useThemeColorSetting,
            this.useItemColorSetting,
            this.blendingSetting,
            this.mirrorDistortionSetting,
            this.blurStrengthSetting,
            this.rainbowSetting,
            this.rainbowSpeedSetting,
            this.rainbowScaleSetting,
            this.fillColorSetting,
            this.fillOpacitySetting,
            this.preserveShadowsSetting,
            this.shadowStrengthSetting,
            this.shaderStyleSetting,
            this.primaryShaderColorSetting,
            this.secondaryColorSetting,
            this.secondaryShaderColorSetting,
            this.shaderSpeedSetting,
            this.shaderScaleSetting,
            this.shaderGlowSetting,
            this.shaderQualitySetting,
            this.starsSetting,
            this.shaderOpacitySetting,
            this.preserveShaderShadowsSetting,
            this.shaderShadowStrengthSetting,
            this.glowSetting,
            this.blurSetting,
            this.brightnessSetting,
            this.primaryGlowColorSetting,
            this.secondaryGlowColorSetting,
            this.innerGlowSetting,
            this.outlineSetting,
            this.outlineColorSetting,
            this.outlineThicknessSetting,
            this.fastModeSetting,
            this.trailSetting,
            this.trailModeSetting,
            this.trailOnAttackSetting,
            this.trailWhileEatingSetting,
            this.energyLengthSetting,
            this.energyBrightnessSetting,
            this.energyMotionSetting,
            this.energyPulseSetting,
            this.trailBehindCameraSetting,
            this.ribbonLengthSetting,
            this.ribbonWidthSetting,
            this.ribbonBrightnessSetting,
            this.cameraRibbonStrengthSetting,
            this.ribbonRiseSetting,
            this.ribbonBendSetting,
            this.waveSpeedSetting,
            this.fadeSpeedSetting,
            this.riseSetting,
            this.swaySetting,
            this.cameraTrailSetting,
            this.turbulenceSetting,
            this.flickerSetting
         }
      );
   }

   public float getRibbonBrightness() {
      return this.ribbonBrightnessSetting.getValue();
   }

   public float getElapsedSeconds() {
      return (float)(System.currentTimeMillis() - this.enabledAtMillis) / 1000.0F;
   }

   public boolean areStarsEnabled() {
      return this.starsSetting.getValue();
   }

   public boolean isRibbonTrail() {
      return this.isTrailEnabled() && this.trailModeSetting.is(RIBBON_TRAIL_SELECTION);
   }

   public int getShaderSampleCount() {
      int quality = Math.round(this.shaderQualitySetting.getValue());
      return quality == 1 ? 3 : (quality == 3 ? 8 : 5);
   }

   public float getRibbonRise() {
      return this.ribbonRiseSetting.getValue();
   }

   public float getCameraTrail() {
      return this.cameraTrailSetting.getValue();
   }

   public int getThemeColor() {
      return ThemeEditor.Я(ThemeColorRole.MAIN);
   }

   public float getRibbonBend() {
      return this.ribbonBendSetting.getValue();
   }

   public float getInnerGlow() {
      return this.innerGlowSetting.getValue();
   }

   public float getTurbulence() {
      return this.turbulenceSetting.getValue();
   }

   public float getFillOpacity() {
      return this.fillOpacitySetting.getValue();
   }

   public float getShaderShadowStrength() {
      return this.shaderShadowStrengthSetting.getValue();
   }

   @Override
   public void onDisable() {
      captureActive = false;
      captureTarget = null;
      this.capturing = false;
      if (this.captureFramebuffer != null) {
         this.captureFramebuffer.destroyBuffers();
         this.captureFramebuffer = null;
      }

      HandsEffectRenderer.INSTANCE.releaseResources();
   }

   public boolean isTrailEnabled() {
      return this.glowSetting.getValue() && this.trailSetting.getValue();
   }

   public float getMirrorDistortion() {
      return this.mirrorDistortionSetting.getValue();
   }

   public float getBlur() {
      return this.blurSetting.getValue();
   }

   public boolean isNormalTrail() {
      return this.isTrailEnabled() && this.trailModeSetting.is(NORMAL_TRAIL_SELECTION);
   }

   public boolean isFastModeEnabled() {
      return this.fastModeSetting.getValue();
   }

   public float getEnergyMotion() {
      return this.energyMotionSetting.getValue();
   }

   public boolean preservesShaderShadows() {
      return this.preserveShaderShadowsSetting.getValue();
   }
}
