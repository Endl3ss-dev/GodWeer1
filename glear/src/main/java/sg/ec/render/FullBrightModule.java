package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.Vec3;

public class FullBrightModule extends Module {
   private final ModeSetting modeSetting;
   private final SliderSetting brightnessSetting;
   private float smoothedBrightness;
   private long lastSmoothingNanos;
   private volatile Vec3 lightPosition;
   private volatile int lightLevel;
   private Vec3 lastInvalidatedPosition;
   private int lastInvalidatedLevel;
   private long lastInvalidationNanos;
   private static final String MODULE_NAME = new String("FullBright");
   private static final String MODULE_DESCRIPTION = new String("Плавно осветляет тёмные места и сохраняет атмосферу мира");
   private static final String MODE_LABEL = new String("Режим");
   private static final String NORMAL_OPTION = new String("Обычный");
   private static final String ADAPTIVE_OPTION = new String("Адаптивный");
   private static final String BRIGHTNESS_LABEL = new String("Яркость");
   private static final float BRIGHTNESS_STEP = 0.05F;
   private static final String ADAPTIVE_GAMMA_OPTION = new String("Адаптивный");
   private static final float NORMAL_BRIGHTNESS_SCALE = 0.96F;
   private static final String ADAPTIVE_LIGHT_OPTION = new String("Адаптивный");
   private static final float MAX_DYNAMIC_LIGHT = 15.0F;
   private static final double MIN_MOVE_DISTANCE_SQUARED = 0.01;
   private static final long INVALIDATION_INTERVAL_NANOS = 50000000L;
   private static final double BLOCK_CENTER_X = 0.5;
   private static final double BLOCK_CENTER_Y = 0.5;
   private static final double BLOCK_CENTER_Z = 0.5;
   private static final double LIGHT_ROUNDING_OFFSET = 0.5;
   private static final float BLOCK_LIGHT_SCALE = 15.0F;
   private static final float SKY_LIGHT_SCALE = 15.0F;
   private static final float SKY_DARKNESS_SCALE = 15.0F;
   private static final float DARKNESS_LOWER_EDGE = 0.08F;
   private static final float DARKNESS_UPPER_EDGE = 0.76F;
   private static final float OPEN_SKY_FACTOR = 0.68F;
   private static final float INITIAL_FRAME_SECONDS = 0.016666668F;
   private static final float NANOS_PER_SECOND = 1.0E9F;
   private static final float MAX_FRAME_SECONDS = 0.1F;
   private static final float BRIGHTEN_SPEED = 3.4F;
   private static final float DIM_SPEED = 1.55F;
   private static final float SMOOTHING_EPSILON = 0.001F;
   private static final float SMOOTHSTEP_FACTOR = 3.0F;
   private static final String BRIGHTNESS_VISIBLE_MODE = new String("Обычный");

   private void clearDynamicLight() {
      Vec3 previousPosition = this.lastInvalidatedPosition;
      int previousLevel = this.lastInvalidatedLevel;
      this.lightPosition = null;
      this.lightLevel = 0;
      this.lastInvalidatedPosition = null;
      this.lastInvalidatedLevel = 0;
      this.lastInvalidationNanos = 0L;
      if (previousPosition != null && previousLevel > 0) {
         this.invalidateLightRegion(previousPosition, previousPosition, previousLevel);
      }
   }

   public float adjustBrightness(float original) {
      if (!this.isEnabled() || MC.player == null || MC.level == null) {
         this.resetSmoothing();
         return original;
      } else if (this.modeSetting.is(ADAPTIVE_GAMMA_OPTION)) {
         return original;
      } else {
         float target = this.brightnessSetting.getValue();
         this.updateSmoothing(target);
         float brightness = this.smoothedBrightness * 0.96F;
         return Math.max(original, brightness);
      }
   }

   private void invalidateLightRegion(Vec3 previous, Vec3 current, int level) {
      if (current != null && level > 0 && MC.levelRenderer != null) {
         int radius = level + 2;
         Vec3 start = previous == null ? current : previous;
         MC.levelExtractor
            .setBlocksDirty(
               (int)Math.floor(Math.min(start.x, current.x)) - radius,
               (int)Math.floor(Math.min(start.y, current.y)) - radius,
               (int)Math.floor(Math.min(start.z, current.z)) - radius,
               (int)Math.floor(Math.max(start.x, current.x)) + radius,
               (int)Math.floor(Math.max(start.y, current.y)) + radius,
               (int)Math.floor(Math.max(start.z, current.z)) + radius
            );
      }
   }

   private static float smoothstep(float lower, float upper, float value) {
      float progress = Math.clamp((value - lower) / (upper - lower), 0.0F, 1.0F);
      return progress * progress * (3.0F - 2.0F * progress);
   }

   private void resetSmoothing() {
      this.smoothedBrightness = 0.0F;
      this.lastSmoothingNanos = 0L;
   }

   public void updateDynamicLight(float partialTick) {
      if (!this.isEnabled() || MC.player == null || MC.level == null) {
         this.clearDynamicLight();
      } else if (!this.modeSetting.is(ADAPTIVE_LIGHT_OPTION)) {
         this.clearDynamicLight();
      } else {
         this.updateSmoothing(this.getAdaptiveBrightness());
         Vec3 eyePosition = MC.player.getEyePosition(partialTick);
         int level = Math.clamp((long)Math.round(this.smoothedBrightness * 15.0F), 0, 15);
         this.lightPosition = eyePosition;
         this.lightLevel = level;
         long nowNanos = System.nanoTime();
         boolean moved = this.lastInvalidatedPosition == null || eyePosition.distanceToSqr(this.lastInvalidatedPosition) >= 0.01;
         boolean levelChanged = level != this.lastInvalidatedLevel;
         if (this.lastInvalidatedPosition == null || (moved || levelChanged) && nowNanos - this.lastInvalidationNanos >= 50000000L) {
            this.invalidateLightRegion(this.lastInvalidatedPosition, eyePosition, Math.max(this.lastInvalidatedLevel, level));
            this.lastInvalidatedPosition = eyePosition;
            this.lastInvalidatedLevel = level;
            this.lastInvalidationNanos = nowNanos;
         }
      }
   }

   public int applyDynamicLight(int packedLight, BlockPos position) {
      return this.applyDynamicLight(packedLight, position.getX() + 0.5, position.getY() + 0.5, position.getZ() + 0.5);
   }

   public boolean needsLightProbe(int packedLight) {
      return this.lightPosition != null && this.lightLevel > LightCoordsUtil.block(packedLight);
   }

   @Override
   public void onEnable() {
      this.resetSmoothing();
   }

   @Override
   public void onDisable() {
      this.clearDynamicLight();
      this.resetSmoothing();
   }

   private void updateSmoothing(float target) {
      long nowNanos = System.nanoTime();
      float frameSeconds = this.lastSmoothingNanos == 0L ? 0.016666668F : Math.clamp((float)(nowNanos - this.lastSmoothingNanos) / 1.0E9F, 0.0F, 0.1F);
      this.lastSmoothingNanos = nowNanos;
      float speed = target > this.smoothedBrightness ? 3.4F : 1.55F;
      float blend = 1.0F - (float)Math.exp((double)(-speed * frameSeconds));
      this.smoothedBrightness = this.smoothedBrightness + (target - this.smoothedBrightness) * blend;
      if (Math.abs(target - this.smoothedBrightness) < 0.001F) {
         this.smoothedBrightness = target;
      }
   }

   public int applyDynamicLight(int packedLight, Vec3 position) {
      if (position == null) return packedLight;
      return this.applyDynamicLight(packedLight, position.x, position.y, position.z);
   }

   private int applyDynamicLight(int packedLight, double x, double y, double z) {
      Vec3 sourcePosition = this.lightPosition;
      int sourceLevel = this.lightLevel;
      int blockLevel = LightCoordsUtil.block(packedLight);
      // Attenuation cannot raise a sample above the source level, even at distance zero.
      if (sourcePosition == null || sourceLevel <= blockLevel) return packedLight;
      double distance = Math.sqrt(sourcePosition.distanceToSqr(x, y, z));
      int dynamicLevel = Math.clamp((long)((int)Math.floor((double)sourceLevel - distance + 0.5)), 0, 15);
      if (dynamicLevel <= blockLevel) return packedLight;
      return LightCoordsUtil.pack(dynamicLevel, LightCoordsUtil.sky(packedLight));
   }

   private float getAdaptiveBrightness() {
      BlockPos eyeBlock = BlockPos.containing(MC.player.getEyePosition());
      float blockBrightness = (float)MC.level.getBrightness(LightLayer.BLOCK, eyeBlock) / 15.0F;
      float skyBrightness = (float)MC.level.getBrightness(LightLayer.SKY, eyeBlock) / 15.0F;
      float daylightFactor = 1.0F - Math.clamp((float)MC.level.getSkyDarken() / 15.0F, 0.0F, 1.0F);
      float effectiveSkyBrightness = skyBrightness * daylightFactor;
      float environmentBrightness = Math.max(blockBrightness, effectiveSkyBrightness);
      float darkness = 1.0F - smoothstep(0.08F, 0.76F, environmentBrightness);
      boolean covered = !MC.level.canSeeSky(eyeBlock);
      float target = darkness * (covered ? 1.0F : 0.68F);
      return Math.clamp(target, 0.0F, 1.0F);
   }

   public FullBrightModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.modeSetting = new ModeSetting(MODE_LABEL, new SettingOption(NORMAL_OPTION), new SettingOption(ADAPTIVE_OPTION));
      this.brightnessSetting = new SliderSetting(BRIGHTNESS_LABEL, 1.0F, 0.0F, 1.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.modeSetting.is(BRIGHTNESS_VISIBLE_MODE));
      this.addSettings(new Setting[]{this.modeSetting, this.brightnessSetting});
   }
}
