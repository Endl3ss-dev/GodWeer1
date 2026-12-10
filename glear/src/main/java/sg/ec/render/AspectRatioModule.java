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
   private static final String НЧ = new String("Пресет 4:3");
   private static final String НШ = new String("Пресет 16:10");
   private static final String НЩ = new String("Пресет 16:9");
   private final SliderSetting aspectRatio;
   private final ActionSetting preset43;
   private final ActionSetting preset1610;
   private final ActionSetting preset169;

   public SliderSetting getAspectRatio() {
      return this.aspectRatio;
   }

   public AspectRatioModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.aspectRatio = new SliderSetting(НЦ, 1.7F, 1.0F, 2.0F).withStep(0.05F);
      this.preset43 = new ActionSetting(НЧ).onAction(this::applyPreset43);
      this.preset1610 = new ActionSetting(НШ).onAction(this::applyPreset1610);
      this.preset169 = new ActionSetting(НЩ).onAction(this::applyPreset169);
      this.addSettings(new Setting[]{this.aspectRatio, this.preset43, this.preset1610, this.preset169});
   }

   private void applyPreset43() {
      this.aspectRatio.setRawValue(4.0F / 3.0F);
   }

   private void applyPreset1610() {
      this.aspectRatio.setRawValue(1.6F);
   }

   private void applyPreset169() {
      this.aspectRatio.setRawValue(16.0F / 9.0F);
   }
}
