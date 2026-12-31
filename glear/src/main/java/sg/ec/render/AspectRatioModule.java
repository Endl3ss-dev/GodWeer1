package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Set;

public final class AspectRatioModule extends Module {
   private static final String MODULE_NAME = new String("AspectRatio");
   private static final String MODULE_DESCRIPTION = new String("Своё соотношение сторон экрана");
   private static final String НЦ = new String("Значение");
   private static final String НЧ = new String("4:3");
   private static final String НШ = new String("16:10");
   private static final String НЩ = new String("16:9");
   private final SliderSetting aspectRatio;
   private final ActionSetting preset43;
   private final ActionSetting preset1610;
   private final ActionSetting preset169;
   // [!] Модуль подписан на AspectRatioEvent: CameraMixin.dimasik$aspectRatio постит событие
   // при настройке перспективы, и без обработчика значение слайдера никуда не попадало —
   // соотношение сторон не менялось. Обработчик подставляет значение в событие.
   private final EventListener<AspectRatioEvent> aspectRatioEventListener = this::onAspectRatio;

   public SliderSetting getAspectRatio() {
      return this.aspectRatio;
   }

   public AspectRatioModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.aspectRatio = new SliderSetting(НЦ, 1.7F, 1.0F, 2.0F).withStep(0.01F);
      this.preset43 = new ActionSetting(НЧ).onAction(this::applyPreset43);
      this.preset1610 = new ActionSetting(НШ).onAction(this::applyPreset1610);
      this.preset169 = new ActionSetting(НЩ).onAction(this::applyPreset169);
      this.addSettings(new Setting[]{this.aspectRatio, this.preset43, this.preset1610, this.preset169});
   }

   private void onAspectRatio(AspectRatioEvent event) {
      if (this.isEnabled()) {
         event.setAspectRatio(this.aspectRatio.getValue());
      }
   }

   // [!] Значения пресетов округлены до сотых (1.33 / 1.60 / 1.78), шаг слайдера 0.01 —
   // округлённые значения точно попадают на сетку.
   private void applyPreset43() {
      this.aspectRatio.setRawValue(1.33F);
   }

   private void applyPreset1610() {
      this.aspectRatio.setRawValue(1.6F);
   }

   private void applyPreset169() {
      this.aspectRatio.setRawValue(1.78F);
   }
}
