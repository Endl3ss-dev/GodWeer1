package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.GpuBuffer;
import sg.ec.compat.Std140Builder;
import sg.ec.compat.BlendFunction;
import sg.ec.compat.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import sg.ec.compat.BlendFactor;
import sg.ec.compat.CompareOp;
import sg.ec.compat.UniformType;
import sg.ec.compat.CommandEncoder;
import sg.ec.compat.RenderPass;
import sg.ec.compat.RenderSystem;
import sg.ec.compat.FilterMode;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class VolumetricCloudRenderer implements AutoCloseable {
   private static final int UNIFORM_SIZE_BYTES = 240;
   private static final float INITIAL_OFFSET_X = 0.0F;
   private static final float INITIAL_OFFSET_Z = 0.0F;
   private static final float INITIAL_PHASE = 0.0F;
   private static final double INITIAL_ANIMATION_TIME = 0.0;
   private final RenderPipeline volumePipeline;
   private final RenderPipeline compositePipeline;
   private final Matrix4f inverseProjection;
   private final Matrix4f inverseView;
   private final CloudNoiseTexture noiseTexture;
   private TextureTarget volumeTarget;
   private GpuBuffer uniformBuffer;
   private long previousFrameNanos;
   private double windOffsetX;
   private double windOffsetZ;
   private double noisePhase;
   private static final String VOLUME_PIPELINE_LOCATION = new String("dimasik/volumetric_clouds");
   private static final String VOLUME_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String VOLUME_FRAGMENT_SHADER = new String("volumetric_clouds");
   private static final String VOLUME_DEPTH_SAMPLER = new String("DepthSampler");
   private static final String NOISE_SAMPLER = new String("CloudNoiseSampler");
   private static final String VOLUME_UNIFORM = new String("VolumetricClouds");
   private static final String COMPOSITE_PIPELINE_LOCATION = new String("dimasik/volumetric_clouds_composite");
   private static final String COMPOSITE_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String COMPOSITE_FRAGMENT_SHADER = new String("volumetric_clouds_composite");
   private static final String COMPOSITE_DEPTH_SAMPLER = new String("DepthSampler");
   private static final String COMPOSITE_CLOUD_SAMPLER = new String("CloudSampler");
   private static final String COMPOSITE_UNIFORM = new String("VolumetricClouds");
   private static final float MIN_PROJECTION_DETERMINANT = 1.0E-8F;
   private static final float MIN_VIEW_DETERMINANT = 1.0E-8F;
   private static final String VOLUME_TARGET_LABEL = new String("Volumetric clouds");
   private static final long UNIFORM_BUFFER_BYTES = 240L;
   private static final double NANOS_TO_SECONDS = 1.0E-9;
   private static final double MAX_FRAME_SECONDS = 0.1;
   private static final float MAX_ANIMATION_SPEED = 5.0F;
   private static final double WIND_X_SPEED = 2.8;
   private static final double WIND_Z_SPEED = 0.65;
   private static final double NOISE_PHASE_SPEED = 0.009;
   private static final double NOISE_PHASE_PERIOD = Math.PI * 2;
   private static final float DAYLIGHT_START = -0.12F;
   private static final float DAYLIGHT_END = 0.22F;
   private static final float TWILIGHT_START = 0.05F;
   private static final float TWILIGHT_END = 0.45F;
   private static final float BASE_DIRECT_LIGHT = 0.07F;
   private static final float DAYLIGHT_DIRECT_LIGHT = 0.88F;
   private static final float RAIN_DIRECT_DIMMING = 0.4F;
   private static final float RAIN_AMBIENT_DIMMING = 0.22F;
   private static final float MIN_LIGHT_ELEVATION = 0.08F;
   private static final double CAMERA_X_NOISE_SCALE = 0.0027777778F;
   private static final double CAMERA_HEIGHT_OFFSET = 192.0;
   private static final double CAMERA_Z_NOISE_SCALE = 0.0027777778F;
   private static final float CLOUD_NOISE_SCALE = 0.0027777778F;
   private static final float CLOUD_LAYER_HEIGHT = 176.0F;
   private static final float MIN_CLOUD_COVERAGE = 0.1F;
   private static final float CLOUD_DENSITY = 0.035F;
   private static final double WIND_X_NOISE_SCALE = 0.0027777778F;
   private static final double WIND_Z_NOISE_SCALE = 0.0027777778F;
   private static final float LIGHT_DIRECTION_BIAS = 0.12F;
   private static final float TWILIGHT_GREEN_REDUCTION = 0.32F;
   private static final float TWILIGHT_BLUE_REDUCTION = 0.58F;
   private static final float NIGHT_AMBIENT_RED = 0.045F;
   private static final float DAY_AMBIENT_RED = 0.585F;
   private static final float NIGHT_AMBIENT_GREEN = 0.065F;
   private static final float DAY_AMBIENT_GREEN = 0.595F;
   private static final float NIGHT_AMBIENT_BLUE = 0.11F;
   private static final float DAY_AMBIENT_BLUE = 0.59F;
   private static final float MAX_RAY_DISTANCE = 4096.0F;
   private static final float LOW_QUALITY_STEPS = 64.0F;
   private static final float MEDIUM_QUALITY_STEPS = 80.0F;
   private static final float HIGH_QUALITY_STEPS = 96.0F;
   private static final String BOUND_VOLUME_UNIFORM = new String("VolumetricClouds");
   private static final String BOUND_VOLUME_DEPTH_SAMPLER = new String("DepthSampler");
   private static final String BOUND_COMPOSITE_UNIFORM = new String("VolumetricClouds");
   private static final String BOUND_COMPOSITE_DEPTH_SAMPLER = new String("DepthSampler");
   private static final String BOUND_CLOUD_SAMPLER = new String("CloudSampler");
   private static final double COORDINATE_WRAP_DIVISOR = 512.0;
   private static final double COORDINATE_WRAP_PERIOD = 512.0;
   private static final float SMOOTHSTEP_FACTOR = 3.0F;
   private static final String COMPOSITE_PASS_LABEL = new String("Cloud composite");
   private static final String VOLUME_PASS_LABEL = new String("Cloud volume");
   private static final String UNIFORM_BUFFER_LABEL = new String("Volumetric cloud uniforms");

   private static float wrapNoiseCoordinate(double coordinate) {
      return (float)(coordinate - Math.floor(coordinate / 512.0) * 512.0);
   }

   private static float smoothstep(float edgeStart, float edgeEnd, float value) {
      float fraction = Math.clamp((value - edgeStart) / (edgeEnd - edgeStart), 0.0F, 1.0F);
      return fraction * fraction * (3.0F - 2.0F * fraction);
   }

   public void reset() {
      this.close();
      this.windOffsetX = 0.0;
      this.windOffsetZ = 0.0;
      this.noisePhase = 0.0;
   }

   public void render(
      RenderTarget target,
      Matrix4f projection,
      Matrix4f view,
      Vec3 cameraPosition,
      float coverage,
      float speed,
      int quality,
      float sunAngle,
      float rainStrength,
      boolean paused
   ) {
      if (target != null
         && target.width > 0
         && target.height > 0
         && sg.ec.compat.RenderSystem.getColorTextureView(target) != null
         && sg.ec.compat.RenderSystem.getDepthTextureView(target) != null
         && !sg.ec.compat.RenderSystem.getColorTexture(target).isClosed()
         && !sg.ec.compat.RenderSystem.getDepthTexture(target).isClosed()
         && projection != null
         && view != null
         && !(Math.abs(projection.determinant()) < 1.0E-8F)
         && !(Math.abs(view.determinant()) < 1.0E-8F)) {
         int qualityIndex = Math.clamp((long)quality, 0, 2);
         byte downsampleFactor = 2;
         int volumeWidth = Math.max(1, (target.width + downsampleFactor - 1) / downsampleFactor);
         int volumeHeight = Math.max(1, (target.height + downsampleFactor - 1) / downsampleFactor);
         if (this.volumeTarget == null) {
            this.volumeTarget = new TextureTarget(VOLUME_TARGET_LABEL, volumeWidth, volumeHeight, false, GpuFormat.RGBA16_FLOAT);
         } else if (this.volumeTarget.width != volumeWidth || this.volumeTarget.height != volumeHeight) {
            this.volumeTarget.resize(volumeWidth, volumeHeight);
         }

         if (this.uniformBuffer == null || this.uniformBuffer.isClosed()) {
            this.uniformBuffer = RenderSystem.getDevice().createBuffer(() -> UNIFORM_BUFFER_LABEL, 136, 240L);
         }

         long nowNanos = System.nanoTime();
         double elapsedSeconds = this.previousFrameNanos != 0L && !paused ? Math.clamp((double)(nowNanos - this.previousFrameNanos) * 1.0E-9, 0.0, 0.1) : 0.0;
         this.previousFrameNanos = nowNanos;
         double animationDelta = elapsedSeconds * (double)Math.clamp(speed, 0.0F, 5.0F);
         this.windOffsetX += animationDelta * 2.8;
         this.windOffsetZ += animationDelta * 0.65;
         this.noisePhase = (this.noisePhase + animationDelta * 0.009) % (Math.PI * 2);
         float sunDirectionX = (float)(-Math.sin((double)sunAngle));
         float sunDirectionY = (float)Math.cos((double)sunAngle);
         float daylight = smoothstep(-0.12F, 0.22F, sunDirectionY);
         float twilight = (1.0F - smoothstep(0.05F, 0.45F, Math.abs(sunDirectionY))) * daylight;
         float rain = Math.clamp(rainStrength, 0.0F, 1.0F);
         float directLight = (0.07F + 0.88F * daylight) * (1.0F - rain * 0.4F);
         float ambientRainFactor = 1.0F - rain * 0.22F;
         float lightDirectionX = sunDirectionY >= 0.0F ? sunDirectionX : -sunDirectionX;
         float lightDirectionY = Math.max(0.08F, Math.abs(sunDirectionY));
         this.inverseProjection.set(projection).invert();
         this.inverseView.set(view).invert();
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         this.noiseTexture.ensureUploaded(encoder);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer uniformData = Std140Builder.onStack(stack, 240)
               .putMat4f(this.inverseProjection)
               .putMat4f(this.inverseView)
               .putVec4(
                  wrapNoiseCoordinate(cameraPosition.x * 0.0027777778F),
                  (float)(cameraPosition.y - 192.0),
                  wrapNoiseCoordinate(cameraPosition.z * 0.0027777778F),
                  0.0F
               )
               .putVec4(0.0027777778F, 176.0F, Math.clamp(coverage, 0.1F, 1.0F), 0.035F)
               .putVec4(
                  wrapNoiseCoordinate(-this.windOffsetX * 0.0027777778F),
                  wrapNoiseCoordinate(-this.windOffsetZ * 0.0027777778F),
                  (float)this.noisePhase,
                  (float)qualityIndex
               )
               .putVec4(lightDirectionX, lightDirectionY, 0.12F, daylight)
               .putVec4(directLight, directLight * (1.0F - 0.32F * twilight), directLight * (1.0F - 0.58F * twilight), rain)
               .putVec4(
                  (0.045F + 0.585F * daylight) * ambientRainFactor,
                  (0.065F + 0.595F * daylight) * ambientRainFactor,
                  (0.11F + 0.59F * daylight) * ambientRainFactor,
                  0.0F
               )
               .putVec4((float)volumeWidth, (float)volumeHeight, 4096.0F, qualityIndex == 0 ? 64.0F : (qualityIndex == 1 ? 80.0F : 96.0F))
               .get();
            encoder.writeToBuffer(this.uniformBuffer.slice(), uniformData);
         } catch (Throwable var39) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var36) {
                  var39.addSuppressed(var36);
               }
            }

            throw var39;
         }

         if (stack != null) {
            stack.close();
         }

         RenderPass volumePass = encoder.createRenderPass(() -> VOLUME_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(this.volumeTarget), Optional.empty());

         try {
            volumePass.setPipeline(this.volumePipeline);
            volumePass.setUniform(BOUND_VOLUME_UNIFORM, this.uniformBuffer);
            this.noiseTexture.bind(volumePass);
            volumePass.bindTexture(BOUND_VOLUME_DEPTH_SAMPLER, sg.ec.compat.RenderSystem.getDepthTextureView(target), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            volumePass.draw(3, 1, 0, 0);
         } catch (Throwable var38) {
            if (volumePass != null) {
               try {
                  volumePass.close();
               } catch (Throwable var35) {
                  var38.addSuppressed(var35);
               }
            }

            throw var38;
         }

         if (volumePass != null) {
            volumePass.close();
         }

         RenderPass compositePass = encoder.createRenderPass(() -> COMPOSITE_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(target), Optional.empty());

         try {
            compositePass.setPipeline(this.compositePipeline);
            compositePass.setUniform(BOUND_COMPOSITE_UNIFORM, this.uniformBuffer);
            compositePass.bindTexture(
               BOUND_COMPOSITE_DEPTH_SAMPLER, sg.ec.compat.RenderSystem.getDepthTextureView(target), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
            );
            compositePass.bindTexture(
               BOUND_CLOUD_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.volumeTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
            );
            compositePass.draw(3, 1, 0, 0);
         } catch (Throwable var37) {
            if (compositePass != null) {
               try {
                  compositePass.close();
               } catch (Throwable var34) {
                  var37.addSuppressed(var34);
               }
            }

            throw var37;
         }

         if (compositePass != null) {
            compositePass.close();
         }
      }
   }

   public VolumetricCloudRenderer() {
      this.volumePipeline = RenderPipelineBuilder.create()
         .withLocation(VOLUME_PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(VOLUME_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(VOLUME_FRAGMENT_SHADER))
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withColorFormat(GpuFormat.RGBA16_FLOAT)
         .withSampler(VOLUME_DEPTH_SAMPLER)
         .withSampler(NOISE_SAMPLER)
         .withUniform(VOLUME_UNIFORM, UniformType.UNIFORM_BUFFER)
         .build();
      this.compositePipeline = RenderPipelineBuilder.create()
         .withLocation(COMPOSITE_PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(COMPOSITE_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(COMPOSITE_FRAGMENT_SHADER))
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(new BlendFunction(BlendFactor.ONE, BlendFactor.ONE_MINUS_SRC_ALPHA, BlendFactor.ZERO, BlendFactor.ONE))
         .withSampler(COMPOSITE_DEPTH_SAMPLER)
         .withSampler(COMPOSITE_CLOUD_SAMPLER)
         .withUniform(COMPOSITE_UNIFORM, UniformType.UNIFORM_BUFFER)
         .build();
      this.inverseProjection = new Matrix4f();
      this.inverseView = new Matrix4f();
      this.noiseTexture = new CloudNoiseTexture();
   }

   @Override
   public void close() {
      this.noiseTexture.close();
      if (this.volumeTarget != null) {
         this.volumeTarget.destroyBuffers();
         this.volumeTarget = null;
      }

      if (this.uniformBuffer != null) {
         this.uniformBuffer.close();
         this.uniformBuffer = null;
      }

      this.previousFrameNanos = 0L;
   }
}
