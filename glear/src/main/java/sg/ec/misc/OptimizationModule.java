package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public final class OptimizationModule extends Module {
   private static final String MODULE_NAME = new String("Optimization");
   private static final String MODULE_DESCRIPTION = new String("Повышает FPS за счёт оптимизации частиц, тайлов, дистанции, облаков и теней");
   private static final String MODE_LABEL = new String("Режим");
   private static final String LOW_OPTION = new String("Низкий");
   private static OptimizationModule instance;
   private final ModeSetting modeSetting;
   private final BooleanSetting renderLimitSetting;
   private final EventListener<PlayerTickEvent> tickListener;
   private int lastRenderDistance;
   private int lastModeIndex;
   private boolean lastRenderLimit;
   private static final String MEDIUM_OPTION = new String("Средний");
   private static final String ULTRA_OPTION = new String("Ультра");
   private static final String RENDER_LIMIT_LABEL = new String("Ограничение прорисовки");
   private static final String ULTRA_MODE = new String("Ультра");
   private static final String MEDIUM_MODE = new String("Средний");
   private static final int[] RENDER_DISTANCE_CAPS = new int[]{16, 12, 8};
   private static final double[] ENTITY_DISTANCE_SCALES = new double[]{1.0, 0.8, 0.6};
   private static final double[] PARTICLE_DISTANCE_SQUARED_CAPS = new double[]{2304.0, 1024.0, 484.0};
   private static final double[] BLOCK_ENTITY_DISTANCE_SQUARED_CAPS = new double[]{2304.0, 1296.0, 576.0};
   private static final double MEDIUM_ENTITY_DISTANCE_SCALE = 0.8;
   private static final double ULTRA_ENTITY_DISTANCE_SCALE = 0.6;
   private static final double LOW_PARTICLE_DISTANCE_SQUARED = 2304.0;
   private static final double MEDIUM_PARTICLE_DISTANCE_SQUARED = 1024.0;
   private static final double ULTRA_PARTICLE_DISTANCE_SQUARED = 484.0;
   private static final double LOW_BLOCK_ENTITY_DISTANCE_SQUARED = 2304.0;
   private static final double MEDIUM_BLOCK_ENTITY_DISTANCE_SQUARED = 1296.0;
   private static final double ULTRA_BLOCK_ENTITY_DISTANCE_SQUARED = 576.0;

   public static double scaleEntityDistance(double original) {
      return isOptimizationEnabled() ? original * ENTITY_DISTANCE_SCALES[instance.getModeIndex()] : original;
   }

   public static double capParticleDistanceSquared(double original) {
      return isOptimizationEnabled() ? Math.min(original, PARTICLE_DISTANCE_SQUARED_CAPS[instance.getModeIndex()]) : original;
   }

   public static int limitEffectCount(int original) {
      if (original <= 0) {
         return 0;
      } else if (!isOptimizationEnabled()) {
         return original;
      } else {
         return Math.max(1, switch (instance.getModeIndex()) {
            case 0 -> original * 3 / 4;
            case 1 -> original / 2;
            default -> original / 4;
         });
      }
   }

   private void onPlayerTick(PlayerTickEvent event) {
      this.refreshGeometryIfChanged();
   }

   public static boolean allowShaderTransparency(boolean original) {
      return isOptimizationEnabled() && instance.getModeIndex() >= 1 ? false : original;
   }

   public static boolean isWithinParticleRange(double x, double y, double z) {
      if (!isOptimizationEnabled()) {
         return true;
      } else {
         Minecraft minecraft = Minecraft.getInstance();
         if (minecraft.gameRenderer == null) {
            return true;
         } else {
            Camera camera = minecraft.gameRenderer.mainCamera();
            if (camera == null) {
               return true;
            } else {
               Vec3 cameraPosition = camera.position();
               double deltaX = x - cameraPosition.x;
               double deltaY = y - cameraPosition.y;
               double deltaZ = z - cameraPosition.z;
               return deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ <= PARTICLE_DISTANCE_SQUARED_CAPS[instance.getModeIndex()];
            }
         }
      }
   }

   public static boolean shouldSkipLava() {
      return false;
   }

   public static boolean shouldSkipVegetation() {
      return false;
   }

   @Override
   public void onEnable() {
      this.lastRenderDistance = -1;
      this.lastModeIndex = -1;
      this.lastRenderLimit = !this.renderLimitSetting.getValue();
      this.refreshGeometryIfChanged();
   }

   public static boolean shouldSkipParticleExtraction() {
      return false;
   }

   public OptimizationModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.modeSetting = new ModeSetting(MODE_LABEL, 1, new SettingOption(LOW_OPTION), new SettingOption(MEDIUM_OPTION), new SettingOption(ULTRA_OPTION));
      this.renderLimitSetting = new BooleanSetting(RENDER_LIMIT_LABEL, true);
      this.tickListener = this::onPlayerTick;
      this.lastRenderDistance = -1;
      this.lastModeIndex = -1;
      instance = this;
      this.addSettings(new Setting[]{this.modeSetting, this.renderLimitSetting});
   }

   public static int capRenderDistance(int original) {
      if (!isOptimizationEnabled()) {
         return original;
      } else if (!instance.renderLimitSetting.getValue()) {
         return original;
      } else {
         int cap = RENDER_DISTANCE_CAPS[instance.getModeIndex()];
         return Math.min(original, cap);
      }
   }

   public static boolean shouldSkipWater() {
      return false;
   }

   @Override
   public void onDisable() {
      this.lastRenderDistance = -1;
      this.lastModeIndex = -1;
      if (MC.level != null) {
         MC.levelExtractor.allChanged();
      }
   }

   public static boolean shouldSkipClouds() {
      return isOptimizationEnabled() && instance.getModeIndex() == 2;
   }

   private void refreshGeometryIfChanged() {
      if (MC.level != null) {
         int modeIndex = this.getModeIndex();
         boolean renderLimit = this.renderLimitSetting.getValue();
         int configuredDistance = (Integer)MC.options.renderDistance().get();
         int effectiveDistance = renderLimit ? Math.min(configuredDistance, RENDER_DISTANCE_CAPS[modeIndex]) : configuredDistance;
         if (effectiveDistance != this.lastRenderDistance || modeIndex != this.lastModeIndex || renderLimit != this.lastRenderLimit) {
            this.lastRenderDistance = effectiveDistance;
            this.lastModeIndex = modeIndex;
            this.lastRenderLimit = renderLimit;
            MC.levelExtractor.allChanged();
         }
      }
   }

   public static boolean isWithinBlockEntityRange(double distanceSquared) {
      return !isOptimizationEnabled() || distanceSquared <= BLOCK_ENTITY_DISTANCE_SQUARED_CAPS[instance.getModeIndex()];
   }

   private static boolean isOptimizationEnabled() {
      return instance != null && instance.isEnabled();
   }

   private int getModeIndex() {
      if (this.modeSetting.is(ULTRA_MODE)) {
         return 2;
      } else {
         return this.modeSetting.is(MEDIUM_MODE) ? 1 : 0;
      }
   }

   public static boolean shouldSkipEntityShadows() {
      return isOptimizationEnabled() && instance.getModeIndex() >= 1;
   }
}
