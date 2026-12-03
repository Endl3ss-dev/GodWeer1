package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.DeltaTracker;
import net.minecraft.world.level.material.FogType;
import org.joml.Matrix4f;

public final class FogBloomModule extends Module {
   private final SliderSetting fogStartSetting;
   private final SliderSetting fogDistanceSetting;
   private final SliderSetting glowSetting;
   private final SliderSetting glowSoftnessSetting;
   private final BooleanSetting themeColorSetting;
   private final ColorSetting fogColorSetting;
   private FogBloomRenderer renderer;
   private float fogStart;
   private float fogEnd;
   private final EventListener<FogRenderEvent> fogRenderListener;
   private static final String MODULE_NAME = new String("FogBloom");
   private static final String MODULE_DESCRIPTION = new String("Обычный туман с мягким свечением по глубине");
   private static final String FOG_START_LABEL = new String("Начало тумана");
   private static final float DEFAULT_FOG_START = 16.0F;
   private static final float MAX_FOG_START = 128.0F;
   private static final String FOG_DISTANCE_LABEL = new String("Дальность тумана");
   private static final float DEFAULT_FOG_DISTANCE = 96.0F;
   private static final float MIN_FOG_DISTANCE = 24.0F;
   private static final float MAX_FOG_DISTANCE = 256.0F;
   private static final float FOG_DISTANCE_STEP = 4.0F;
   private static final String GLOW_LABEL = new String("Свечение");
   private static final float DEFAULT_GLOW = 0.6F;
   private static final float GLOW_STEP = 0.05F;
   private static final String SOFTNESS_LABEL = new String("Мягкость свечения");
   private static final float DEFAULT_SOFTNESS = 0.8F;
   private static final float SOFTNESS_STEP = 0.05F;
   private static final String THEME_COLOR_LABEL = new String("Цвет темы");
   private static final String FOG_COLOR_LABEL = new String("Цвет тумана");
   private static final int DEFAULT_FOG_COLOR = -14041165;
   private static final float INITIAL_FOG_START = 16.0F;
   private static final float INITIAL_FOG_END = 96.0F;
   private static final float BLOCKS_PER_RENDER_CHUNK = 16.0F;
   private static final float FOG_START_MARGIN = 8.0F;
   private static final float MIN_FOG_RANGE = 8.0F;
   private static final int OPAQUE_ALPHA = -16777216;

   public FogBloomModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.fogStartSetting = new SliderSetting(FOG_START_LABEL, 16.0F, 0.0F, 128.0F).withStep(2.0F);
      this.fogDistanceSetting = new SliderSetting(FOG_DISTANCE_LABEL, 96.0F, 24.0F, 256.0F).withStep(4.0F);
      this.glowSetting = new SliderSetting(GLOW_LABEL, 0.6F, 0.0F, 2.0F).withStep(0.05F);
      this.glowSoftnessSetting = new SliderSetting(SOFTNESS_LABEL, 0.8F, 0.0F, 1.0F).withStep(0.05F);
      this.themeColorSetting = new BooleanSetting(THEME_COLOR_LABEL, true);
      this.fogColorSetting = new ColorSetting(FOG_COLOR_LABEL, false, -14041165).visibleWhen(() -> !this.themeColorSetting.getValue());
      this.fogStart = 16.0F;
      this.fogEnd = 96.0F;
      this.fogRenderListener = event -> {
         if (event.getCamera() != null && event.getCamera().getFluidInCamera() == FogType.NONE) {
            this.fogStart = Math.min(this.fogStartSetting.getValue(), this.fogDistanceSetting.getValue() - 8.0F);
            this.fogEnd = Math.max(this.fogStart + 8.0F, this.fogDistanceSetting.getValue());
            event.setDistances(this.fogStart, this.fogEnd);
            event.setColor(this.getFogColor() | 0xFF000000);
         }
      };
      this.addSettings(
         new Setting[]{this.fogStartSetting, this.fogDistanceSetting, this.glowSetting, this.glowSoftnessSetting, this.themeColorSetting, this.fogColorSetting}
      );
   }

   private int getFogColor() {
      return this.themeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.fogColorSetting.getValue();
   }

   public void renderGlow(Matrix4f projection, Matrix4f view, DeltaTracker deltaTracker) {
      if (this.isEnabled()
         && MC.player != null
         && MC.level != null
         && MC.gameRenderer != null
         && MC.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE
         && deltaTracker != null
         && !RainModule.г5()) {
         if (!(this.glowSetting.getValue() <= 0.0F)) {
            if (this.renderer == null) {
               this.renderer = new FogBloomRenderer();
            }

            this.renderer
               .render(
                  MC.gameRenderer.mainRenderTarget(),
                  projection,
                  view,
                  MC.gameRenderer.mainCamera().position(),
                  this.getFogColor(),
                  this.fogStart,
                  this.fogEnd,
                  Math.max(this.fogEnd * 2.0F, (float)MC.options.getEffectiveRenderDistance() * 16.0F),
                  this.glowSetting.getValue(),
                  this.glowSoftnessSetting.getValue()
               );
         }
      } else if (this.renderer != null) {
         this.renderer.close();
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (this.renderer != null) {
         this.renderer.close();
      }
   }
}
