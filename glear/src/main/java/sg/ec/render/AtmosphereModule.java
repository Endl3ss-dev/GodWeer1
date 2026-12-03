package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class AtmosphereModule extends Module {
   private static final int UNIFORM_BYTES = 320;
   private final ModeSetting seasonSetting;
   private final ModeSetting qualitySetting;
   private SurfacePostEffectRenderer surfaceEffect;
   private int effectVariantKey;
   private final Matrix4f inverseViewProjection;
   private final Vector4f projectedLightDirection;
   private ClientLevel level;
   private static final String MODULE_NAME = new String("Atmosphere");
   private static final String MODULE_DESCRIPTION = new String("Времена года: снежная зима, золотая осень, тёплое лето и цветущая весна");
   private static final String SEASON_LABEL = new String("Сезон");
   private static final String WINTER_OPTION = new String("Зима");
   private static final String AUTUMN_OPTION = new String("Осень");
   private static final String SUMMER_OPTION = new String("Лето");
   private static final String SPRING_OPTION = new String("Весна");
   private static final String QUALITY_LABEL = new String("Качество");
   private static final String BALANCED_QUALITY_OPTION = new String("Сбалансированное");
   private static final String FAST_QUALITY_OPTION = new String("Быстрое");
   private static final String HIGH_QUALITY_OPTION = new String("Высокое");
   private static final String AUTUMN_SELECTION = new String("Осень");
   private static final String SUMMER_SELECTION = new String("Лето");
   private static final String SPRING_SELECTION = new String("Весна");
   private static final String HIGH_QUALITY_SELECTION = new String("Высокое");
   private static final String FAST_QUALITY_SELECTION = new String("Быстрое");
   private static final String ATMOSPHERE_SHADER = new String("season_atmosphere");
   private static final AtmosphereModule.SeasonProfile WINTER_PROFILE = new AtmosphereModule.SeasonProfile(
      1, 10070983, 14409965, 0, 14082288, 16777215, 3688294, 15923199, 1.0F, 0.95F, 0.75F, 0.0F, 0.9F, 1.1F, 0.0F, 0.16F, 0.18F, 0.24F, 1.0F
   );
   private static final AtmosphereModule.SeasonProfile AUTUMN_PROFILE = new AtmosphereModule.SeasonProfile(
      3, 7703464, 15252873, 16769443, 14468001, 15639623, 6837066, 16773323, 1.02F, 1.04F, 1.08F, 0.55F, 0.45F, 0.48F, 0.65F, 0.3F, 0.2F, 0.1F, 0.0F
   );
   private static final AtmosphereModule.SeasonProfile SUMMER_PROFILE = new AtmosphereModule.SeasonProfile(
      2, 6459344, 12968942, 16773566, 14083532, 15073181, 4676194, 16774876, 1.03F, 1.02F, 1.1F, 0.65F, 0.45F, 0.22F, 0.42F, 0.24F, 0.26F, 0.14F, 0.0F
   );
   private static final AtmosphereModule.SeasonProfile SPRING_PROFILE = new AtmosphereModule.SeasonProfile(
      4, 9154267, 15916260, 16773337, 15065582, 16769519, 6382717, 16774388, 1.03F, 0.98F, 1.07F, 0.4F, 0.5F, 0.32F, 0.4F, 0.22F, 0.24F, 0.19F, 0.0F
   );
   private static final long TIME_WRAP_TICKS = 72000L;
   private static final float TICKS_PER_SECOND = 20.0F;
   private static final float PROJECTION_W_EPSILON = 1.0E-5F;
   private static final float CLIP_TO_SCREEN_X_SCALE = 0.5F;
   private static final float CLIP_TO_SCREEN_X_OFFSET = 0.5F;
   private static final float DEFAULT_LIGHT_SCREEN_X = 0.5F;
   private static final float CLIP_TO_SCREEN_Y_SCALE = 0.5F;
   private static final float CLIP_TO_SCREEN_Y_OFFSET = 0.5F;
   private static final float DEFAULT_LIGHT_SCREEN_Y = 0.5F;
   private static final float BLOCKS_PER_CHUNK = 16.0F;
   private static final float SEASON_UNIFORM_Y = 0.5F;
   private static final float RAYS_UNIFORM_X = 0.7F;
   private static final float COVER_UNIFORM_X = 0.65F;
   private static final float COVER_UNIFORM_Z = 1.15F;
   private static final float COVER_UNIFORM_W = 0.45F;
   private static final float RED_NORMALIZATION = 255.0F;
   private static final float GREEN_NORMALIZATION = 255.0F;
   private static final float BLUE_NORMALIZATION = 255.0F;
   private static final int WINTER_TOP = 10070983;
   private static final int WINTER_HORIZON = 14409965;
   private static final int WINTER_HAZE = 14082288;
   private static final int WINTER_PARTICLE = 16777215;
   private static final int WINTER_SHADOW = 3688294;
   private static final int WINTER_LIGHT = 15923199;
   private static final float WINTER_CONTRAST = 0.95F;
   private static final float WINTER_SATURATION = 0.75F;
   private static final float WINTER_SKY_MIX = 0.9F;
   private static final float WINTER_HAZE_AMOUNT = 1.1F;
   private static final float WINTER_RED_GAIN = 0.16F;
   private static final float WINTER_GREEN_GAIN = 0.18F;
   private static final float WINTER_BLUE_GAIN = 0.24F;
   private static final int AUTUMN_TOP = 7703464;
   private static final int AUTUMN_HORIZON = 15252873;
   private static final int AUTUMN_SUN = 16769443;
   private static final int AUTUMN_HAZE = 14468001;
   private static final int AUTUMN_PARTICLE = 15639623;
   private static final int AUTUMN_SHADOW = 6837066;
   private static final int AUTUMN_LIGHT = 16773323;
   private static final float AUTUMN_EXPOSURE = 1.02F;
   private static final float AUTUMN_CONTRAST = 1.04F;
   private static final float AUTUMN_SATURATION = 1.08F;
   private static final float AUTUMN_RAYS = 0.55F;
   private static final float AUTUMN_SKY_MIX = 0.45F;
   private static final float AUTUMN_HAZE_AMOUNT = 0.48F;
   private static final float AUTUMN_ANGLE = 0.65F;
   private static final float AUTUMN_RED_GAIN = 0.3F;
   private static final float AUTUMN_GREEN_GAIN = 0.2F;
   private static final float AUTUMN_BLUE_GAIN = 0.1F;
   private static final int SUMMER_TOP = 6459344;
   private static final int SUMMER_HORIZON = 12968942;
   private static final int SUMMER_SUN = 16773566;
   private static final int SUMMER_HAZE = 14083532;
   private static final int SUMMER_PARTICLE = 15073181;
   private static final int SUMMER_SHADOW = 4676194;
   private static final int SUMMER_LIGHT = 16774876;
   private static final float SUMMER_EXPOSURE = 1.03F;
   private static final float SUMMER_CONTRAST = 1.02F;
   private static final float SUMMER_SATURATION = 1.1F;
   private static final float SUMMER_RAYS = 0.65F;
   private static final float SUMMER_SKY_MIX = 0.45F;
   private static final float SUMMER_HAZE_AMOUNT = 0.22F;
   private static final float SUMMER_ANGLE = 0.42F;
   private static final float SUMMER_RED_GAIN = 0.24F;
   private static final float SUMMER_GREEN_GAIN = 0.26F;
   private static final float SUMMER_BLUE_GAIN = 0.14F;
   private static final int SPRING_TOP = 9154267;
   private static final int SPRING_HORIZON = 15916260;
   private static final int SPRING_SUN = 16773337;
   private static final int SPRING_HAZE = 15065582;
   private static final int SPRING_PARTICLE = 16769519;
   private static final int SPRING_SHADOW = 6382717;
   private static final int SPRING_LIGHT = 16774388;
   private static final float SPRING_EXPOSURE = 1.03F;
   private static final float SPRING_CONTRAST = 0.98F;
   private static final float SPRING_SATURATION = 1.07F;
   private static final float SPRING_RAYS = 0.4F;
   private static final float SPRING_SKY_MIX = 0.5F;
   private static final float SPRING_HAZE_AMOUNT = 0.32F;
   private static final float SPRING_ANGLE = 0.4F;
   private static final float SPRING_RED_GAIN = 0.22F;
   private static final float SPRING_GREEN_GAIN = 0.24F;
   private static final float SPRING_BLUE_GAIN = 0.19F;

   public void releaseEffect() {
      if (this.surfaceEffect != null) {
         this.surfaceEffect.close();
      }

      this.surfaceEffect = null;
      this.effectVariantKey = -1;
      this.level = null;
   }

   private static void putRgbColor(Std140Builder uniforms, int rgb) {
      uniforms.putVec4((float)(rgb >> 16 & 0xFF) / 255.0F, (float)(rgb >> 8 & 0xFF) / 255.0F, (float)(rgb & 0xFF) / 255.0F, 0.0F);
   }

   public void renderAtmosphere(Matrix4f projectionMatrix, Matrix4f viewRotationMatrix, DeltaTracker tickCounter) {
      if (this.level != MC.level) {
         this.releaseEffect();
         this.level = MC.level;
      }

      if (this.isEnabled()
         && this.level != null
         && MC.player != null
         && projectionMatrix != null
         && viewRotationMatrix != null
         && tickCounter != null
         && !RainModule.г5()
         && MC.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE) {
         RenderTarget target = MC.gameRenderer.mainRenderTarget();
         if (SurfacePostEffectRenderer.isTargetReady(target)) {
            AtmosphereModule.SeasonProfile profile = this.seasonSetting.is(AUTUMN_SELECTION)
               ? AUTUMN_PROFILE
               : (this.seasonSetting.is(SUMMER_SELECTION) ? SUMMER_PROFILE : (this.seasonSetting.is(SPRING_SELECTION) ? SPRING_PROFILE : WINTER_PROFILE));
            int quality = this.qualitySetting.is(HIGH_QUALITY_SELECTION) ? 2 : (this.qualitySetting.is(FAST_QUALITY_SELECTION) ? 0 : 1);
            int variantKey = profile.kind * 10 + quality;
            if (this.surfaceEffect == null || this.effectVariantKey != variantKey) {
               if (this.surfaceEffect != null) {
                  this.surfaceEffect.close();
               }

               this.surfaceEffect = new SurfacePostEffectRenderer(
                  ATMOSPHERE_SHADER,
                  profile.kind,
                  quality == 2 ? 8 : (quality == 1 ? 4 : 2),
                  quality == 2 ? 16 : (quality == 1 ? 8 : 4),
                  quality == 2 ? 8 : (quality == 1 ? 4 : 2),
                  quality == 2 ? 1 : (quality == 1 ? 2 : 3)
               );
               this.effectVariantKey = variantKey;
            }

            this.inverseViewProjection.set(projectionMatrix).mul(viewRotationMatrix).invert();
            Vec3 cameraPosition = MC.gameRenderer.mainCamera().position();
            float timeSeconds = ((float)(this.level.getGameTime() % 72000L) + tickCounter.getGameTimeDeltaPartialTick(false)) / 20.0F;
            float lightDirectionX = (float)Math.sin((double)profile.angle);
            float lightDirectionY = (float)Math.cos((double)profile.angle);
            this.projectedLightDirection.set(lightDirectionX, lightDirectionY, 0.0F, 0.0F).mul(new Matrix4f(projectionMatrix).mul(viewRotationMatrix));
            boolean lightInFront = this.projectedLightDirection.w > 1.0E-5F;
            MemoryStack stack = MemoryStack.stackPush();

            try {
               Std140Builder uniforms = Std140Builder.onStack(stack, 320)
                  .putMat4f(this.inverseViewProjection)
                  .putVec4((float)cameraPosition.x, (float)cameraPosition.y, (float)cameraPosition.z, timeSeconds)
                  .putVec4((float)target.width, (float)target.height, 2.0F / Math.abs(projectionMatrix.m11()) / (float)target.height, 0.0F)
                  .putVec4(lightDirectionX, lightDirectionY, 0.0F, (float)MC.player.getY())
                  .putVec4(
                     lightInFront ? this.projectedLightDirection.x / this.projectedLightDirection.w * 0.5F + 0.5F : 0.5F,
                     lightInFront ? this.projectedLightDirection.y / this.projectedLightDirection.w * 0.5F + 0.5F : 0.5F,
                     lightInFront ? 1.0F : 0.0F,
                     (float)MC.options.getEffectiveRenderDistance() * 16.0F
                  )
                  .putVec4((float)profile.kind, 0.5F, 1.0F, profile.hazeAmount)
                  .putVec4(0.7F, profile.rays, 0.0F, profile.skyMix)
                  .putVec4(profile.exposure, profile.contrast, profile.saturation, 0.0F);
               putRgbColor(uniforms, profile.top);
               putRgbColor(uniforms, profile.horizon);
               putRgbColor(uniforms, profile.sun);
               putRgbColor(uniforms, profile.haze);
               putRgbColor(uniforms, profile.particle);
               putRgbColor(uniforms, profile.shadow);
               putRgbColor(uniforms, profile.light);
               uniforms.putVec4(profile.redGain, profile.greenGain, profile.blueGain, 1.0F).putVec4(0.65F, profile.cover, 1.15F, 0.45F);
               this.surfaceEffect.render(target, uniforms.get());
            } catch (Throwable var17) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var16) {
                     var17.addSuppressed(var16);
                  }
               }

               throw var17;
            }

            if (stack != null) {
               stack.close();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.releaseEffect();
   }

   public AtmosphereModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.seasonSetting = new ModeSetting(
         SEASON_LABEL, new SettingOption(WINTER_OPTION), new SettingOption(AUTUMN_OPTION), new SettingOption(SUMMER_OPTION), new SettingOption(SPRING_OPTION)
      );
      this.qualitySetting = new ModeSetting(
         QUALITY_LABEL, new SettingOption(BALANCED_QUALITY_OPTION), new SettingOption(FAST_QUALITY_OPTION), new SettingOption(HIGH_QUALITY_OPTION)
      );
      this.effectVariantKey = -1;
      this.inverseViewProjection = new Matrix4f();
      this.projectedLightDirection = new Vector4f();
      this.addSettings(new Setting[]{this.seasonSetting, this.qualitySetting});
   }

   private static record SeasonProfile(
      int kind,
      int top,
      int horizon,
      int sun,
      int haze,
      int particle,
      int shadow,
      int light,
      float exposure,
      float contrast,
      float saturation,
      float rays,
      float skyMix,
      float hazeAmount,
      float angle,
      float redGain,
      float greenGain,
      float blueGain,
      float cover
   ) {
   }
}
