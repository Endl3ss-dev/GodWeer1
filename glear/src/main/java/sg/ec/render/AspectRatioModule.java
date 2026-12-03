package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class AspectRatioModule extends Module {
   private final SliderSetting aspectRatio;
   private final EventListener<AspectRatioEvent> aspectRatioListener;
   private static final String MODULE_NAME = new String("AspectRatio");
   private static final String MODULE_DESCRIPTION = new String("Изменяет соотношение сторон экрана");
   private static final String VALUE_LABEL = new String("Значение");
   private static final float DEFAULT_RATIO = 1.7F;
   private static final float RATIO_STEP = 0.05F;

   public void onAspectRatio(AspectRatioEvent event) {
      event.setAspectRatio(this.aspectRatio.getValue());
   }

   public AspectRatioModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.aspectRatio = new SliderSetting(VALUE_LABEL, 1.7F, 1.0F, 2.0F).withStep(0.05F);
      this.aspectRatioListener = this::onAspectRatio;
      this.addSettings(new Setting[]{this.aspectRatio});
   }
}
