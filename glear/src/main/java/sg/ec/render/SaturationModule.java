package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class SaturationModule extends Module {
   private final SliderSetting effectStrengthSetting;
   private final SliderSetting exposureSetting;
   private final SliderSetting contrastSetting;
   private final SliderSetting saturationSetting;
   private final SliderSetting vibranceSetting;
   private final SliderSetting gammaSetting;
   private final SliderSetting temperatureSetting;
   private final SliderSetting hueSetting;
   private final SliderSetting sharpnessSetting;
   private final SliderSetting vignetteSetting;
   private final EventListener<HudRenderEvent> renderListener;
   private static final String MODULE_NAME = new String("Saturation");
   private static final String MODULE_DESCRIPTION = new String("Расширенная цветокоррекция игры");
   private static final String STRENGTH_LABEL = new String("Сила эффекта");
   private static final float STRENGTH_STEP = 0.05F;
   private static final String EXPOSURE_LABEL = new String("Экспозиция");
   private static final float MIN_EXPOSURE = -2.0F;
   private static final float EXPOSURE_STEP = 0.05F;
   private static final String CONTRAST_LABEL = new String("Контрастность");
   private static final float MIN_CONTRAST = -1.0F;
   private static final float CONTRAST_STEP = 0.05F;
   private static final String SATURATION_LABEL = new String("Насыщенность");
   private static final float MIN_SATURATION = -1.0F;
   private static final float SATURATION_STEP = 0.05F;
   private static final String VIBRANCE_LABEL = new String("Сочность цветов");
   private static final float MIN_VIBRANCE = -1.0F;
   private static final float VIBRANCE_STEP = 0.05F;
   private static final String GAMMA_LABEL = new String("Гамма");
   private static final float MIN_GAMMA = -1.0F;
   private static final float GAMMA_STEP = 0.05F;
   private static final String TEMPERATURE_LABEL = new String("Температура");
   private static final float MIN_TEMPERATURE = -1.0F;
   private static final float TEMPERATURE_STEP = 0.05F;
   private static final String HUE_LABEL = new String("Оттенок");
   private static final float MIN_HUE = -1.0F;
   private static final float HUE_STEP = 0.05F;
   private static final String SHARPNESS_LABEL = new String("Резкость");
   private static final float SHARPNESS_STEP = 0.05F;
   private static final String VIGNETTE_LABEL = new String("Виньетка");
   private static final float VIGNETTE_STEP = 0.05F;

   public SaturationModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.effectStrengthSetting = new SliderSetting(STRENGTH_LABEL, 0.0F, 0.0F, 1.0F).withStep(0.05F);
      this.exposureSetting = new SliderSetting(EXPOSURE_LABEL, 0.0F, -2.0F, 2.0F).withStep(0.05F);
      this.contrastSetting = new SliderSetting(CONTRAST_LABEL, 0.0F, -1.0F, 1.0F).withStep(0.05F);
      this.saturationSetting = new SliderSetting(SATURATION_LABEL, 0.0F, -1.0F, 2.0F).withStep(0.05F);
      this.vibranceSetting = new SliderSetting(VIBRANCE_LABEL, 0.0F, -1.0F, 1.0F).withStep(0.05F);
      this.gammaSetting = new SliderSetting(GAMMA_LABEL, 0.0F, -1.0F, 1.0F).withStep(0.05F);
      this.temperatureSetting = new SliderSetting(TEMPERATURE_LABEL, 0.0F, -1.0F, 1.0F).withStep(0.05F);
      this.hueSetting = new SliderSetting(HUE_LABEL, 0.0F, -1.0F, 1.0F).withStep(0.05F);
      this.sharpnessSetting = new SliderSetting(SHARPNESS_LABEL, 0.0F, 0.0F, 1.0F).withStep(0.05F);
      this.vignetteSetting = new SliderSetting(VIGNETTE_LABEL, 0.0F, 0.0F, 1.0F).withStep(0.05F);
      this.renderListener = this::onHudRender;
      this.addSettings(
         new Setting[]{
            this.effectStrengthSetting,
            this.exposureSetting,
            this.contrastSetting,
            this.saturationSetting,
            this.vibranceSetting,
            this.gammaSetting,
            this.temperatureSetting,
            this.hueSetting,
            this.sharpnessSetting,
            this.vignetteSetting
         }
      );
   }

   public void onHudRender(HudRenderEvent event) {
      if (MC.level != null && MC.player != null) {
         ColorGradeRenderer.INSTANCE
            .render(
               this.effectStrengthSetting.getValue(),
               this.exposureSetting.getValue(),
               this.contrastSetting.getValue(),
               this.saturationSetting.getValue(),
               this.vibranceSetting.getValue(),
               this.gammaSetting.getValue(),
               this.temperatureSetting.getValue(),
               this.hueSetting.getValue(),
               this.sharpnessSetting.getValue(),
               this.vignetteSetting.getValue()
            );
      }
   }
}
