package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class VoidButterfliesModule extends Module {
   private final SliderSetting radiusSetting;
   private final SliderSetting densitySetting;
   private final SurfaceButterflyRenderer renderer;
   private final EventListener<PlayerTickEvent> tickListener;
   private final EventListener<WorldRenderEvent> renderListener;
   private static final String MODULE_NAME = new String("VoidButterflies");
   private static final String MODULE_DESCRIPTION = new String("Бабочки пустоты на всех гранях блоков");
   private static final String RADIUS_LABEL = new String("Радиус");
   private static final float DEFAULT_RADIUS = 12.0F;
   private static final float MIN_RADIUS = 4.0F;
   private static final float MAX_RADIUS = 24.0F;
   private static final String DENSITY_LABEL = new String("Плотность");
   private static final float MIN_DENSITY = 0.25F;
   private static final float DENSITY_STEP = 0.25F;

   public VoidButterfliesModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.radiusSetting = new SliderSetting(RADIUS_LABEL, 12.0F, 4.0F, 24.0F).withStep(1.0F);
      this.densitySetting = new SliderSetting(DENSITY_LABEL, 1.0F, 0.25F, 2.0F).withStep(0.25F);
      this.renderer = new SurfaceButterflyRenderer();
      this.tickListener = tickEvent -> this.renderer.tick(this.radiusSetting.getValue(), this.densitySetting.getValue());
      this.renderListener = renderEvent -> this.renderer.render(renderEvent, this.radiusSetting.getValue());
      this.addSettings(new Setting[]{this.radiusSetting, this.densitySetting});
   }

   @Override
   public void onEnable() {
      this.renderer.reset();
   }

   @Override
   public void onDisable() {
      this.renderer.reset();
   }
}
