package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;

public final class ItemScrollerModule extends Module {
   public final SliderSetting delay;
   private static final String MODULE_NAME = new String("ItemScroller");
   private static final String MODULE_DESCRIPTION = new String("Упрощает перемещение предметов");
   private static final String DELAY_LABEL = new String("Задержка");
   private static final float DEFAULT_DELAY = 8.0F;
   private static final float MAX_DELAY = 10.0F;
   private static final float MAX_VALID_DELAY = 10.0F;
   private static final float FALLBACK_DELAY = 8.0F;

   public ItemScrollerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.delay = new SliderSetting(DELAY_LABEL, 8.0F, 0.0F, 10.0F).withStep(1.0F);
      this.addSettings(new Setting[]{this.delay});
   }

   @Override
   public void loadSettings(JsonObject settings) {
      super.loadSettings(settings);
      float value = this.delay.getValue();
      this.delay.setValue(Float.isFinite(value) && value >= 0.0F && value <= 10.0F ? value : 8.0F);
   }
}
