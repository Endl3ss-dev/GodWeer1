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
import sg.ec.compat.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import sg.ec.compat.CompareOp;
import sg.ec.compat.UniformType;
import sg.ec.compat.CommandEncoder;
import sg.ec.compat.RenderPass;
import sg.ec.compat.RenderSystem;
import sg.ec.compat.FilterMode;
import sg.ec.compat.GpuTexture;
import sg.ec.compat.GpuTextureView;
import java.util.Optional;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class FogBlurRenderer implements AutoCloseable {
   private static final int ATMOSPHERE_UNIFORM_SIZE_BYTES = 176;
   private final RenderPipeline seedPipeline;
   private final RenderPipeline filterPipeline;
   private final RenderPipeline compositePipeline;
   private final Matrix4f inverseProjection;
   private final Matrix4f inverseView;
   private final TextureTarget[] diffusionTargets;
   private final GpuBuffer[] filterUniformBuffers;
   private GpuBuffer atmosphereUniformBuffer;
   private GpuTexture sceneTexture;
   private GpuTextureView sceneTextureView;
   private static final String SEED_PIPELINE_NAME = new String("ambience_fog_blur_seed");
   private static final String SEED_FRAGMENT_SHADER = new String("ambience_fog_blur");
   private static final String SEED_SHADER_DEFINE = new String("FOG_BLUR_SEED");
   private static final String SEED_UNIFORM = new String("FogBlur");
   private static final String SEED_SCENE_SAMPLER = new String("SceneSampler");
   private static final String SEED_DEPTH_SAMPLER = new String("DepthSampler");
   private static final String FILTER_PIPELINE_NAME = new String("ambience_fog_blur_filter");
   private static final String FILTER_FRAGMENT_SHADER = new String("hands_gaussian");
   private static final String FILTER_UNIFORM = new String("HandsBlur");
   private static final String FILTER_SOURCE_SAMPLER = new String("Sampler0");
   private static final String COMPOSITE_PIPELINE_NAME = new String("ambience_fog_blur");
   private static final String COMPOSITE_FRAGMENT_SHADER = new String("ambience_fog_blur");
   private static final String COMPOSITE_UNIFORM = new String("FogBlur");
   private static final String COMPOSITE_SCENE_SAMPLER = new String("SceneSampler");
   private static final String COMPOSITE_DEPTH_SAMPLER = new String("DepthSampler");
   private static final String COMPOSITE_SOFT_SAMPLER = new String("SoftSampler");
   private static final String COMPOSITE_WIDE_SAMPLER = new String("WideSampler");
   private static final String VERTEX_SHADER = new String("hands_fullscreen");
   private static final float MIN_PROJECTION_DETERMINANT = 1.0E-8F;
   private static final float MIN_VIEW_DETERMINANT = 1.0E-8F;
   private static final long ATMOSPHERE_BUFFER_BYTES = 176L;
   private static final float STRENGTH_DIVISOR = 3.0F;
   private static final float MIN_NORMALIZED_STRENGTH = 0.15F;
   private static final float MAX_NORMALIZED_STRENGTH = 2.5F;
   private static final float RED_CHANNEL_SCALE = 255.0F;
   private static final float GREEN_CHANNEL_SCALE = 255.0F;
   private static final float BLUE_CHANNEL_SCALE = 255.0F;
   private static final float MIN_BLUR_RADIUS = 0.65F;
   private static final float STRENGTH_TO_BLUR_RADIUS = 0.65F;
   private static final float MIN_RESOLUTION_SCALE = 0.65F;
   private static final float REFERENCE_HEIGHT = 1080.0F;
   private static final float WIDE_HORIZONTAL_RADIUS_SCALE = 3.2F;
   private static final float WIDE_VERTICAL_RADIUS_SCALE = 1.6F;
   private static final String BOUND_SOFT_SAMPLER = new String("SoftSampler");
   private static final String BOUND_WIDE_SAMPLER = new String("WideSampler");
   private static final String BOUND_ATMOSPHERE_UNIFORM = new String("FogBlur");
   private static final String BOUND_SCENE_SAMPLER = new String("SceneSampler");
   private static final String BOUND_DEPTH_SAMPLER = new String("DepthSampler");
   private static final long FILTER_BUFFER_BYTES = 48L;
   private static final float GAUSSIAN_CENTER_WEIGHT = 0.19967563F;
   private static final float GAUSSIAN_FIRST_WEIGHT = 0.2973225F;
   private static final float GAUSSIAN_SECOND_WEIGHT = 0.09184834F;
   private static final float GAUSSIAN_THIRD_WEIGHT = 0.01099133F;
   private static final float GAUSSIAN_FIRST_OFFSET = 1.4073334F;
   private static final float GAUSSIAN_SECOND_OFFSET = 3.294215F;
   private static final float GAUSSIAN_THIRD_OFFSET = 5.201813F;
   private static final String BOUND_FILTER_UNIFORM = new String("HandsBlur");
   private static final String BOUND_FILTER_SOURCE_SAMPLER = new String("Sampler0");
   private static final String SCENE_TEXTURE_LABEL = new String("FogBlur scene");
   private static final String FILTER_PASS_LABEL = new String("FogBlur diffusion");
   private static final String FILTER_BUFFER_LABEL = new String("FogBlur filter uniforms");
   private static final String COMPOSITE_PASS_LABEL = new String("FogBlur atmospheric composite");
   private static final String SEED_PASS_LABEL = new String("FogBlur distant light");
   private static final String ATMOSPHERE_BUFFER_LABEL = new String("FogBlur atmosphere uniforms");

   public void render(
      RenderTarget target,
      Matrix4f projection,
      Matrix4f view,
      float fogStart,
      float fogEnd,
      float strength,
      int fogArgb,
      float lightFactor,
      float atmosphereFactor,
      float cameraHeight,
      float heightFalloff,
      float maxDistance
   ) {
      if (SurfacePostEffectRenderer.isTargetReady(target)
         && projection != null
         && view != null
         && !(strength <= 0.0F)
         && !(Math.abs(projection.determinant()) < 1.0E-8F)
         && !(Math.abs(view.determinant()) < 1.0E-8F)) {
         this.ensureTargets(target);
         this.inverseProjection.set(projection).invert();
         this.inverseView.set(view).invert();
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         encoder.copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(target), this.sceneTexture, 0, 0, 0, 0, 0, target.width, target.height);
         if (this.atmosphereUniformBuffer == null || this.atmosphereUniformBuffer.isClosed()) {
            this.atmosphereUniformBuffer = RenderSystem.getDevice().createBuffer(() -> ATMOSPHERE_BUFFER_LABEL, 136, 176L);
         }

         MemoryStack stack = MemoryStack.stackPush();

         try {
            encoder.writeToBuffer(
               this.atmosphereUniformBuffer.slice(),
               Std140Builder.onStack(stack, 176)
                  .putMat4f(this.inverseProjection)
                  .putMat4f(this.inverseView)
                  .putVec4(fogStart, Math.max(fogStart + 1.0F, fogEnd), Math.clamp(strength / 3.0F, 0.15F, 2.5F), atmosphereFactor)
                  .putVec4(
                     (float)(fogArgb >> 16 & 0xFF) / 255.0F * lightFactor,
                     (float)(fogArgb >> 8 & 0xFF) / 255.0F * lightFactor,
                     (float)(fogArgb & 0xFF) / 255.0F * lightFactor,
                     0.0F
                  )
                  .putVec4(cameraHeight, heightFalloff, maxDistance, 0.0F)
                  .get()
            );
         } catch (Throwable var23) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var20) {
                  var23.addSuppressed(var20);
               }
            }

            throw var23;
         }

         if (stack != null) {
            stack.close();
         }

         RenderPass seedPass = encoder.createRenderPass(() -> SEED_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(this.diffusionTargets[0]), Optional.empty());

         try {
            seedPass.setPipeline(this.seedPipeline);
            this.bindAtmosphere(seedPass, target);
            seedPass.draw(3, 1, 0, 0);
         } catch (Throwable var22) {
            if (seedPass != null) {
               try {
                  seedPass.close();
               } catch (Throwable var19) {
                  var22.addSuppressed(var19);
               }
            }

            throw var22;
         }

         if (seedPass != null) {
            seedPass.close();
         }

         float blurRadius = Math.max(0.65F, strength * 0.65F) * Math.max(0.65F, (float)target.height / 1080.0F);
         this.blurPass(encoder, 0, this.diffusionTargets[0], this.diffusionTargets[1], blurRadius / (float)this.diffusionTargets[0].width, 0.0F);
         this.blurPass(encoder, 1, this.diffusionTargets[1], this.diffusionTargets[2], 0.0F, blurRadius / (float)this.diffusionTargets[1].height);
         this.blurPass(encoder, 2, this.diffusionTargets[2], this.diffusionTargets[3], blurRadius * 3.2F / (float)this.diffusionTargets[2].width, 0.0F);
         this.blurPass(encoder, 3, this.diffusionTargets[3], this.diffusionTargets[4], 0.0F, blurRadius * 1.6F / (float)this.diffusionTargets[3].height);
         RenderPass compositePass = encoder.createRenderPass(() -> COMPOSITE_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(target), Optional.empty());

         try {
            compositePass.setPipeline(this.compositePipeline);
            this.bindAtmosphere(compositePass, target);
            compositePass.bindTexture(
               BOUND_SOFT_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.diffusionTargets[2]), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
            );
            compositePass.bindTexture(
               BOUND_WIDE_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.diffusionTargets[4]), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
            );
            compositePass.draw(3, 1, 0, 0);
         } catch (Throwable var21) {
            if (compositePass != null) {
               try {
                  compositePass.close();
               } catch (Throwable var18) {
                  var21.addSuppressed(var18);
               }
            }

            throw var21;
         }

         if (compositePass != null) {
            compositePass.close();
         }
      }
   }

   private void blurPass(CommandEncoder encoder, int passIndex, TextureTarget source, TextureTarget destination, float stepX, float stepY) {
      if (this.filterUniformBuffers[passIndex] == null || this.filterUniformBuffers[passIndex].isClosed()) {
         this.filterUniformBuffers[passIndex] = RenderSystem.getDevice().createBuffer(() -> FILTER_BUFFER_LABEL, 136, 48L);
      }

      MemoryStack stack = MemoryStack.stackPush();

      try {
         encoder.writeToBuffer(
            this.filterUniformBuffers[passIndex].slice(),
            Std140Builder.onStack(stack, 48)
               .putVec4(stepX, stepY, 0.0F, 0.0F)
               .putVec4(0.19967563F, 0.2973225F, 0.09184834F, 0.01099133F)
               .putVec4(1.4073334F, 3.294215F, 5.201813F, 0.0F)
               .get()
         );
      } catch (Throwable var13) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var11) {
               var13.addSuppressed(var11);
            }
         }

         throw var13;
      }

      if (stack != null) {
         stack.close();
      }

      RenderPass pass = encoder.createRenderPass(() -> FILTER_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(destination), Optional.empty());

      try {
         pass.setPipeline(this.filterPipeline);
         pass.setUniform(BOUND_FILTER_UNIFORM, this.filterUniformBuffers[passIndex]);
         pass.bindTexture(BOUND_FILTER_SOURCE_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(source), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         pass.draw(3, 1, 0, 0);
      } catch (Throwable var12) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var10) {
               var12.addSuppressed(var10);
            }
         }

         throw var12;
      }

      if (pass != null) {
         pass.close();
      }
   }

   private static RenderPipelineBuilder createPipelineBuilder(String pipelineName, String fragmentShader) {
      return RenderPipelineBuilder.create()
         .withLocation("dimasik/" + pipelineName)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(fragmentShader))
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend();
   }

   private void bindAtmosphere(RenderPass pass, RenderTarget target) {
      pass.setUniform(BOUND_ATMOSPHERE_UNIFORM, this.atmosphereUniformBuffer);
      pass.bindTexture(BOUND_SCENE_SAMPLER, this.sceneTextureView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
      pass.bindTexture(BOUND_DEPTH_SAMPLER, sg.ec.compat.RenderSystem.getDepthTextureView(target), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
   }

   @Override
   public void close() {
      for (int targetIndex = 0; targetIndex < this.diffusionTargets.length; targetIndex++) {
         if (this.diffusionTargets[targetIndex] != null) {
            this.diffusionTargets[targetIndex].destroyBuffers();
         }

         this.diffusionTargets[targetIndex] = null;
      }

      for (int bufferIndex = 0; bufferIndex < this.filterUniformBuffers.length; bufferIndex++) {
         if (this.filterUniformBuffers[bufferIndex] != null && !this.filterUniformBuffers[bufferIndex].isClosed()) {
            this.filterUniformBuffers[bufferIndex].close();
         }

         this.filterUniformBuffers[bufferIndex] = null;
      }

      if (this.atmosphereUniformBuffer != null && !this.atmosphereUniformBuffer.isClosed()) {
         this.atmosphereUniformBuffer.close();
      }

      if (this.sceneTextureView != null && !this.sceneTextureView.isClosed()) {
         this.sceneTextureView.close();
      }

      if (this.sceneTexture != null && !this.sceneTexture.isClosed()) {
         this.sceneTexture.close();
      }

      this.atmosphereUniformBuffer = null;
      this.sceneTextureView = null;
      this.sceneTexture = null;
   }

   private void ensureTargets(RenderTarget target) {
      GpuTexture sourceTexture = sg.ec.compat.RenderSystem.getColorTexture(target);
      if (this.sceneTexture == null
         || this.sceneTexture.isClosed()
         || this.sceneTextureView == null
         || this.sceneTextureView.isClosed()
         || this.sceneTexture.getWidth(0) != target.width
         || this.sceneTexture.getHeight(0) != target.height
         || this.sceneTexture.getFormat() != sourceTexture.getFormat()) {
         this.close();
         this.sceneTexture = RenderSystem.getDevice().createTexture(SCENE_TEXTURE_LABEL, 5, sourceTexture.getFormat(), target.width, target.height, 1, 1);
         this.sceneTextureView = RenderSystem.getDevice().createTextureView(this.sceneTexture);
      }

      for (int targetIndex = 0; targetIndex < this.diffusionTargets.length; targetIndex++) {
         int downsampleFactor = targetIndex < 3 ? 2 : 4;
         int targetWidth = Math.max(1, (target.width + downsampleFactor - 1) / downsampleFactor);
         int targetHeight = Math.max(1, (target.height + downsampleFactor - 1) / downsampleFactor);
         if (this.diffusionTargets[targetIndex] == null) {
            this.diffusionTargets[targetIndex] = new TextureTarget("FogBlur diffusion " + targetIndex, targetWidth, targetHeight, false, GpuFormat.RGBA16_FLOAT);
         } else if (this.diffusionTargets[targetIndex].width != targetWidth || this.diffusionTargets[targetIndex].height != targetHeight) {
            this.diffusionTargets[targetIndex].resize(targetWidth, targetHeight);
         }
      }
   }

   public FogBlurRenderer() {
      this.seedPipeline = createPipelineBuilder(SEED_PIPELINE_NAME, SEED_FRAGMENT_SHADER)
         .withShaderDefine(SEED_SHADER_DEFINE)
         .withColorFormat(GpuFormat.RGBA16_FLOAT)
         .withUniform(SEED_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(SEED_SCENE_SAMPLER)
         .withSampler(SEED_DEPTH_SAMPLER)
         .build();
      this.filterPipeline = createPipelineBuilder(FILTER_PIPELINE_NAME, FILTER_FRAGMENT_SHADER)
         .withColorFormat(GpuFormat.RGBA16_FLOAT)
         .withUniform(FILTER_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(FILTER_SOURCE_SAMPLER)
         .build();
      this.compositePipeline = createPipelineBuilder(COMPOSITE_PIPELINE_NAME, COMPOSITE_FRAGMENT_SHADER)
         .withUniform(COMPOSITE_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(COMPOSITE_SCENE_SAMPLER)
         .withSampler(COMPOSITE_DEPTH_SAMPLER)
         .withSampler(COMPOSITE_SOFT_SAMPLER)
         .withSampler(COMPOSITE_WIDE_SAMPLER)
         .build();
      this.inverseProjection = new Matrix4f();
      this.inverseView = new Matrix4f();
      this.diffusionTargets = new TextureTarget[5];
      this.filterUniformBuffers = new GpuBuffer[4];
   }
}
