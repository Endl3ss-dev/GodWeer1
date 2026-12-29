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

public final class FogBloomRenderer implements AutoCloseable {
   private static final int UNIFORM_SIZE_BYTES = 208;
   private final RenderPipeline densityPipeline;
   private final RenderPipeline compositePipeline;
   private final RenderPipeline lightPipeline;
   private final RenderPipeline blurPipeline;
   private final Matrix4f inverseProjection;
   private final Matrix4f inverseView;
   private GpuBuffer uniformBuffer;
   private TextureTarget densityTarget;
   private final TextureTarget[] lightTargets;
   private final GpuBuffer[] blurUniformBuffers;
   private static final String DENSITY_PIPELINE_NAME = new String("fog_bloom_density");
   private static final String DENSITY_DEFINE = new String("GLOW_DENSITY_PASS");
   private static final String COMPOSITE_PIPELINE_NAME = new String("fog_bloom_bloom");
   private static final String COMPOSITE_DEFINE = new String("GLOW_BLOOM_PASS");
   private static final String COMPOSITE_DENSITY_SAMPLER = new String("DensitySampler");
   private static final String COMPOSITE_BLOOM_SAMPLER = new String("BloomSampler");
   private static final String COMPOSITE_WIDE_SAMPLER = new String("WideBloomSampler");
   private static final String LIGHT_PIPELINE_NAME = new String("fog_bloom_light");
   private static final String LIGHT_DEFINE = new String("GLOW_LIGHT_PASS");
   private static final String LIGHT_DENSITY_SAMPLER = new String("DensitySampler");
   private static final String BLUR_PIPELINE_LOCATION = new String("dimasik/fog_bloom_blur");
   private static final String BLUR_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String BLUR_FRAGMENT_SHADER = new String("hands_gaussian");
   private static final String BLUR_UNIFORM = new String("HandsBlur");
   private static final String BLUR_SOURCE_SAMPLER = new String("Sampler0");
   private static final String BASE_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String BASE_FRAGMENT_SHADER = new String("fog_bloom");
   private static final String BASE_UNIFORM = new String("SurfaceEffect");
   private static final String BASE_DEPTH_SAMPLER = new String("DepthSampler");
   private static final float MIN_PROJECTION_DETERMINANT = 1.0E-8F;
   private static final float MIN_VIEW_DETERMINANT = 1.0E-8F;
   private static final float RED_CHANNEL_SCALE = 255.0F;
   private static final float GREEN_CHANNEL_SCALE = 255.0F;
   private static final float BLUE_CHANNEL_SCALE = 255.0F;
   private static final float MIN_FOG_RANGE = 8.0F;
   private static final double CAMERA_X_PERIOD = 8192.0;
   private static final double CAMERA_Y_PERIOD = 8192.0;
   private static final double CAMERA_Z_PERIOD = 8192.0;
   private static final String BOUND_DENSITY_UNIFORM = new String("SurfaceEffect");
   private static final String BOUND_DENSITY_DEPTH_SAMPLER = new String("DepthSampler");
   private static final String BOUND_LIGHT_UNIFORM = new String("SurfaceEffect");
   private static final String BOUND_LIGHT_DEPTH_SAMPLER = new String("DepthSampler");
   private static final String BOUND_LIGHT_DENSITY_SAMPLER = new String("DensitySampler");
   private static final float BASE_BLUR_RADIUS = 0.75F;
   private static final float SOFTNESS_RADIUS_SCALE = 0.4F;
   private static final float MIN_BLUR_RADIUS = 0.75F;
   private static final float MAX_BLUR_RADIUS = 1.15F;
   private static final float WIDE_BLUR_STEP_X = 1.25F;
   private static final float WIDE_BLUR_STEP_Y = 1.25F;
   private static final String BOUND_COMPOSITE_UNIFORM = new String("SurfaceEffect");
   private static final String BOUND_COMPOSITE_DEPTH_SAMPLER = new String("DepthSampler");
   private static final String BOUND_COMPOSITE_DENSITY_SAMPLER = new String("DensitySampler");
   private static final String BOUND_BLOOM_SAMPLER = new String("BloomSampler");
   private static final String BOUND_WIDE_BLOOM_SAMPLER = new String("WideBloomSampler");
   private static final long BLUR_BUFFER_BYTES = 48L;
   private static final float GAUSSIAN_CENTER_WEIGHT = 0.19967563F;
   private static final float GAUSSIAN_FIRST_WEIGHT = 0.2973225F;
   private static final float GAUSSIAN_SECOND_WEIGHT = 0.09184834F;
   private static final float GAUSSIAN_THIRD_WEIGHT = 0.01099133F;
   private static final float GAUSSIAN_FIRST_OFFSET = 1.4073334F;
   private static final float GAUSSIAN_SECOND_OFFSET = 3.294215F;
   private static final float GAUSSIAN_THIRD_OFFSET = 5.201813F;
   private static final String BOUND_BLUR_UNIFORM = new String("HandsBlur");
   private static final String BOUND_BLUR_SOURCE_SAMPLER = new String("Sampler0");
   private static final long UNIFORM_BUFFER_BYTES = 208L;
   private static final String DENSITY_TARGET_LABEL = new String("Fog bloom density");
   private static final String UNIFORM_BUFFER_LABEL = new String("Fog bloom uniforms");
   private static final String BLUR_PASS_LABEL = new String("Fog bloom light diffusion");
   private static final String BLUR_BUFFER_LABEL = new String("Fog bloom diffusion uniforms");
   private static final String COMPOSITE_PASS_LABEL = new String("Fog bloom additive light");
   private static final String LIGHT_PASS_LABEL = new String("Fog bloom emitted light");
   private static final String DENSITY_PASS_LABEL = new String("Fog bloom volume");

   private void blurPass(CommandEncoder encoder, int passIndex, TextureTarget source, TextureTarget destination, float stepX, float stepY) {
      if (this.blurUniformBuffers[passIndex] == null || this.blurUniformBuffers[passIndex].isClosed()) {
         this.blurUniformBuffers[passIndex] = RenderSystem.getDevice().createBuffer(() -> BLUR_BUFFER_LABEL, 136, 48L);
      }

      MemoryStack stack = MemoryStack.stackPush();

      try {
         encoder.writeToBuffer(
            this.blurUniformBuffers[passIndex].slice(),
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

      RenderPass pass = encoder.createRenderPass(() -> BLUR_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(destination), Optional.empty());

      try {
         pass.setPipeline(this.blurPipeline);
         pass.setUniform(BOUND_BLUR_UNIFORM, this.blurUniformBuffers[passIndex]);
         pass.bindTexture(BOUND_BLUR_SOURCE_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(source), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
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

   private static RenderPipelineBuilder createPipelineBuilder(String name) {
      return RenderPipelineBuilder.create()
         .withLocation("dimasik/" + name)
         .withVertexShader(ResourceIdentifiers.core(BASE_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(BASE_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(BASE_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(BASE_DEPTH_SAMPLER);
   }

   public void render(
      RenderTarget target,
      Matrix4f projection,
      Matrix4f view,
      Vec3 cameraPosition,
      int fogColor,
      float fogStart,
      float fogEnd,
      float maxDistance,
      float glow,
      float softness
   ) {
      if (SurfacePostEffectRenderer.isTargetReady(target)
         && projection != null
         && view != null
         && cameraPosition != null
         && !(glow <= 0.0F)
         && !(Math.abs(projection.determinant()) < 1.0E-8F)
         && !(Math.abs(view.determinant()) < 1.0E-8F)) {
         this.ensureTargets(target);
         this.inverseProjection.set(projection).invert();
         this.inverseView.set(view).invert();
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer uniformData = Std140Builder.onStack(stack, 208)
               .putMat4f(this.inverseProjection)
               .putMat4f(this.inverseView)
               .putVec4((float)(fogColor >> 16 & 0xFF) / 255.0F, (float)(fogColor >> 8 & 0xFF) / 255.0F, (float)(fogColor & 0xFF) / 255.0F, 1.0F)
               .putVec4(fogStart, Math.max(fogStart + 8.0F, fogEnd), maxDistance, 0.0F)
               .putVec4(glow, softness, 0.0F, 0.0F)
               .putVec4((float)(cameraPosition.x % 8192.0), (float)(cameraPosition.y % 8192.0), (float)(cameraPosition.z % 8192.0), 0.0F)
               .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
               .get();
            encoder.writeToBuffer(this.uniformBuffer.slice(), uniformData);
         } catch (Throwable var23) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var19) {
                  var23.addSuppressed(var19);
               }
            }

            throw var23;
         }

         if (stack != null) {
            stack.close();
         }

         RenderPass densityPass = encoder.createRenderPass(() -> DENSITY_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(this.densityTarget), Optional.empty());

         try {
            densityPass.setPipeline(this.densityPipeline);
            densityPass.setUniform(BOUND_DENSITY_UNIFORM, this.uniformBuffer);
            densityPass.bindTexture(
               BOUND_DENSITY_DEPTH_SAMPLER, sg.ec.compat.RenderSystem.getDepthTextureView(target), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
            );
            densityPass.draw(3, 1, 0, 0);
         } catch (Throwable var22) {
            if (densityPass != null) {
               try {
                  densityPass.close();
               } catch (Throwable var18) {
                  var22.addSuppressed(var18);
               }
            }

            throw var22;
         }

         if (densityPass != null) {
            densityPass.close();
         }

         RenderPass lightPass = encoder.createRenderPass(() -> LIGHT_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(this.lightTargets[0]), Optional.empty());

         try {
            lightPass.setPipeline(this.lightPipeline);
            lightPass.setUniform(BOUND_LIGHT_UNIFORM, this.uniformBuffer);
            lightPass.bindTexture(BOUND_LIGHT_DEPTH_SAMPLER, sg.ec.compat.RenderSystem.getDepthTextureView(target), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            lightPass.bindTexture(
               BOUND_LIGHT_DENSITY_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.densityTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
            );
            lightPass.draw(3, 1, 0, 0);
         } catch (Throwable var21) {
            if (lightPass != null) {
               try {
                  lightPass.close();
               } catch (Throwable var17) {
                  var21.addSuppressed(var17);
               }
            }

            throw var21;
         }

         if (lightPass != null) {
            lightPass.close();
         }

         float blurRadius = Math.clamp(0.75F + softness * 0.4F, 0.75F, 1.15F);
         this.blurPass(encoder, 0, this.lightTargets[0], this.lightTargets[1], blurRadius / (float)this.lightTargets[0].width, 0.0F);
         this.blurPass(encoder, 1, this.lightTargets[1], this.lightTargets[2], 0.0F, blurRadius / (float)this.lightTargets[1].height);
         this.blurPass(encoder, 2, this.lightTargets[2], this.lightTargets[3], 1.25F / (float)this.lightTargets[2].width, 0.0F);
         this.blurPass(encoder, 3, this.lightTargets[3], this.lightTargets[4], 0.0F, 1.25F / (float)this.lightTargets[2].height);
         RenderPass compositePass = encoder.createRenderPass(() -> COMPOSITE_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(target), Optional.empty());

         try {
            compositePass.setPipeline(this.compositePipeline);
            compositePass.setUniform(BOUND_COMPOSITE_UNIFORM, this.uniformBuffer);
            compositePass.bindTexture(
               BOUND_COMPOSITE_DEPTH_SAMPLER, sg.ec.compat.RenderSystem.getDepthTextureView(target), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
            );
            compositePass.bindTexture(
               BOUND_COMPOSITE_DENSITY_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.densityTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
            );
            compositePass.bindTexture(
               BOUND_BLOOM_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.lightTargets[2]), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
            );
            compositePass.bindTexture(
               BOUND_WIDE_BLOOM_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.lightTargets[4]), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
            );
            compositePass.draw(3, 1, 0, 0);
         } catch (Throwable var20) {
            if (compositePass != null) {
               try {
                  compositePass.close();
               } catch (Throwable var16) {
                  var20.addSuppressed(var16);
               }
            }

            throw var20;
         }

         if (compositePass != null) {
            compositePass.close();
         }
      }
   }

   @Override
   public void close() {
      for (int targetIndex = 0; targetIndex < this.lightTargets.length; targetIndex++) {
         if (this.lightTargets[targetIndex] != null) {
            this.lightTargets[targetIndex].destroyBuffers();
         }

         this.lightTargets[targetIndex] = null;
      }

      for (int bufferIndex = 0; bufferIndex < this.blurUniformBuffers.length; bufferIndex++) {
         if (this.blurUniformBuffers[bufferIndex] != null && !this.blurUniformBuffers[bufferIndex].isClosed()) {
            this.blurUniformBuffers[bufferIndex].close();
         }

         this.blurUniformBuffers[bufferIndex] = null;
      }

      if (this.uniformBuffer != null && !this.uniformBuffer.isClosed()) {
         this.uniformBuffer.close();
      }

      if (this.densityTarget != null) {
         this.densityTarget.destroyBuffers();
      }

      this.uniformBuffer = null;
      this.densityTarget = null;
   }

   public FogBloomRenderer() {
      this.densityPipeline = createPipelineBuilder(DENSITY_PIPELINE_NAME).withShaderDefine(DENSITY_DEFINE).withColorFormat(GpuFormat.RGBA16_FLOAT).build();
      this.compositePipeline = createPipelineBuilder(COMPOSITE_PIPELINE_NAME)
         .withShaderDefine(COMPOSITE_DEFINE)
         .withBlend(BlendFunction.LIGHTNING)
         .withSampler(COMPOSITE_DENSITY_SAMPLER)
         .withSampler(COMPOSITE_BLOOM_SAMPLER)
         .withSampler(COMPOSITE_WIDE_SAMPLER)
         .build();
      this.lightPipeline = createPipelineBuilder(LIGHT_PIPELINE_NAME)
         .withShaderDefine(LIGHT_DEFINE)
         .withSampler(LIGHT_DENSITY_SAMPLER)
         .withColorFormat(GpuFormat.RGBA16_FLOAT)
         .build();
      this.blurPipeline = RenderPipelineBuilder.create()
         .withLocation(BLUR_PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(BLUR_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(BLUR_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withColorFormat(GpuFormat.RGBA16_FLOAT)
         .withUniform(BLUR_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(BLUR_SOURCE_SAMPLER)
         .build();
      this.inverseProjection = new Matrix4f();
      this.inverseView = new Matrix4f();
      this.lightTargets = new TextureTarget[5];
      this.blurUniformBuffers = new GpuBuffer[4];
   }

   private void ensureTargets(RenderTarget target) {
      if (this.uniformBuffer == null || this.uniformBuffer.isClosed()) {
         this.uniformBuffer = RenderSystem.getDevice().createBuffer(() -> UNIFORM_BUFFER_LABEL, 136, 208L);
      }

      int densityWidth = Math.max(1, (target.width + 3) / 4);
      int densityHeight = Math.max(1, (target.height + 3) / 4);
      if (this.densityTarget == null) {
         this.densityTarget = new TextureTarget(DENSITY_TARGET_LABEL, densityWidth, densityHeight, false, GpuFormat.RGBA16_FLOAT);
      } else if (this.densityTarget.width != densityWidth || this.densityTarget.height != densityHeight) {
         this.densityTarget.resize(densityWidth, densityHeight);
      }

      for (int targetIndex = 0; targetIndex < this.lightTargets.length; targetIndex++) {
         int downsampleFactor = targetIndex < 3 ? 4 : 8;
         int targetWidth = Math.max(1, (target.width + downsampleFactor - 1) / downsampleFactor);
         int targetHeight = Math.max(1, (target.height + downsampleFactor - 1) / downsampleFactor);
         if (this.lightTargets[targetIndex] == null) {
            this.lightTargets[targetIndex] = new TextureTarget("Fog bloom light " + targetIndex, targetWidth, targetHeight, false, GpuFormat.RGBA16_FLOAT);
         } else if (this.lightTargets[targetIndex].width != targetWidth || this.lightTargets[targetIndex].height != targetHeight) {
            this.lightTargets[targetIndex].resize(targetWidth, targetHeight);
         }
      }
   }
}
