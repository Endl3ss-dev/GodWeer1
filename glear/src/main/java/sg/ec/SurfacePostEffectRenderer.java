package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.GpuBuffer;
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
import java.nio.ByteBuffer;
import java.util.Optional;

public final class SurfacePostEffectRenderer implements AutoCloseable {
   private final String shaderName;
   private final RenderPipeline effectPipeline;
   private GpuTexture sceneTexture;
   private GpuTextureView sceneTextureView;
   private GpuBuffer uniformBuffer;
   private final int downsampleFactor;
   private final RenderPipeline upsamplePipeline;
   private TextureTarget reducedEffectTarget;
   private static final String FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String UNIFORM_DECLARATION = new String("SurfaceEffect");
   private static final String SCENE_SAMPLER_DECLARATION = new String("SceneSampler");
   private static final String DEPTH_SAMPLER_DECLARATION = new String("DepthSampler");
   private static final String SEASON_DEFINE = new String("SEASON_KIND");
   private static final String AO_TAPS_DEFINE = new String("AO_TAPS");
   private static final String RAY_TAPS_DEFINE = new String("RAY_TAPS");
   private static final String BLUR_TAPS_DEFINE = new String("BLUR_TAPS");
   private static final String DELTA_DEFINE = new String("EFFECT_DELTA");
   private static final String UPSAMPLE_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String UPSAMPLE_FRAGMENT_SHADER = new String("season_atmosphere_upsample");
   private static final String UPSAMPLE_SCENE_DECLARATION = new String("SceneSampler");
   private static final String UPSAMPLE_DEPTH_DECLARATION = new String("DepthSampler");
   private static final String UPSAMPLE_EFFECT_DECLARATION = new String("EffectSampler");
   private static final String UNIFORM_BINDING = new String("SurfaceEffect");
   private static final String SCENE_SAMPLER_BINDING = new String("SceneSampler");
   private static final String DEPTH_SAMPLER_BINDING = new String("DepthSampler");
   private static final String UPSAMPLE_SCENE_BINDING = new String("SceneSampler");
   private static final String UPSAMPLE_DEPTH_BINDING = new String("DepthSampler");
   private static final String UPSAMPLE_EFFECT_BINDING = new String("EffectSampler");

   public void render(RenderTarget target, ByteBuffer uniformData) {
      if (isTargetReady(target)) {
         GpuTexture colorTexture = sg.ec.compat.RenderSystem.getColorTexture(target);
         if (this.sceneTexture == null
            || this.sceneTexture.isClosed()
            || this.sceneTextureView == null
            || this.sceneTextureView.isClosed()
            || this.sceneTexture.getWidth(0) != target.width
            || this.sceneTexture.getHeight(0) != target.height
            || this.sceneTexture.getFormat() != colorTexture.getFormat()) {
            this.close();
            this.sceneTexture = RenderSystem.getDevice()
               .createTexture(this.shaderName + " scene", 5, colorTexture.getFormat(), target.width, target.height, 1, 1);
            this.sceneTextureView = RenderSystem.getDevice().createTextureView(this.sceneTexture);
         }

         if (this.uniformBuffer == null || this.uniformBuffer.isClosed()) {
            this.uniformBuffer = RenderSystem.getDevice().createBuffer(() -> this.shaderName + " uniforms", 136, (long)uniformData.remaining());
         }

         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         encoder.copyTextureToTexture(colorTexture, this.sceneTexture, 0, 0, 0, 0, 0, target.width, target.height);
         encoder.writeToBuffer(this.uniformBuffer.slice(), uniformData);
         if (this.downsampleFactor > 1) {
            int reducedWidth = Math.max(1, (target.width + this.downsampleFactor - 1) / this.downsampleFactor);
            int reducedHeight = Math.max(1, (target.height + this.downsampleFactor - 1) / this.downsampleFactor);
            if (this.reducedEffectTarget == null) {
               this.reducedEffectTarget = new TextureTarget(this.shaderName + " reduced effect", reducedWidth, reducedHeight, false, GpuFormat.RGBA16_FLOAT);
            } else if (this.reducedEffectTarget.width != reducedWidth || this.reducedEffectTarget.height != reducedHeight) {
               this.reducedEffectTarget.resize(reducedWidth, reducedHeight);
            }
         }

         RenderPass effectPass = encoder.createRenderPass(
            () -> this.shaderName, this.downsampleFactor > 1 ? sg.ec.compat.RenderSystem.getColorTextureView(this.reducedEffectTarget) : sg.ec.compat.RenderSystem.getColorTextureView(target), Optional.empty()
         );

         try {
            effectPass.setPipeline(this.effectPipeline);
            effectPass.setUniform(UNIFORM_BINDING, this.uniformBuffer);
            effectPass.bindTexture(SCENE_SAMPLER_BINDING, this.sceneTextureView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            effectPass.bindTexture(DEPTH_SAMPLER_BINDING, sg.ec.compat.RenderSystem.getDepthTextureView(target), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            effectPass.draw(3, 1, 0, 0);
         } catch (Throwable var11) {
            if (effectPass != null) {
               try {
                  effectPass.close();
               } catch (Throwable var9) {
                  var11.addSuppressed(var9);
               }
            }

            throw var11;
         }

         if (effectPass != null) {
            effectPass.close();
         }

         if (this.downsampleFactor > 1) {
            effectPass = encoder.createRenderPass(() -> this.shaderName + " compose", sg.ec.compat.RenderSystem.getColorTextureView(target), Optional.empty());

            try {
               effectPass.setPipeline(this.upsamplePipeline);
               effectPass.bindTexture(UPSAMPLE_SCENE_BINDING, this.sceneTextureView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               effectPass.bindTexture(UPSAMPLE_DEPTH_BINDING, sg.ec.compat.RenderSystem.getDepthTextureView(target), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               effectPass.bindTexture(
                  UPSAMPLE_EFFECT_BINDING, sg.ec.compat.RenderSystem.getColorTextureView(this.reducedEffectTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
               );
               effectPass.draw(3, 1, 0, 0);
            } catch (Throwable var10) {
               if (effectPass != null) {
                  try {
                     effectPass.close();
                  } catch (Throwable var8) {
                     var10.addSuppressed(var8);
                  }
               }

               throw var10;
            }

            if (effectPass != null) {
               effectPass.close();
            }
         }
      }
   }

   public SurfacePostEffectRenderer(String shaderName) {
      this(shaderName, -1, 8, 16, 8, 1);
   }

   public SurfacePostEffectRenderer(String shaderName, int seasonKind, int aoTaps, int rayTaps, int blurTaps, int downsampleFactor) {
      this.shaderName = shaderName;
      this.downsampleFactor = Math.max(1, downsampleFactor);
      RenderPipelineBuilder pipelineBuilder = RenderPipelineBuilder.create()
         .withLocation(
            "dimasik/" + shaderName + (seasonKind < 0 ? "" : "_" + seasonKind + "_" + aoTaps + "_" + rayTaps + "_" + blurTaps + "_" + this.downsampleFactor)
         )
         .withVertexShader(ResourceIdentifiers.core(FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(shaderName))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(UNIFORM_DECLARATION, UniformType.UNIFORM_BUFFER)
         .withSampler(SCENE_SAMPLER_DECLARATION)
         .withSampler(DEPTH_SAMPLER_DECLARATION);
      if (seasonKind >= 0) {
         pipelineBuilder.withShaderDefine(SEASON_DEFINE, seasonKind);
         pipelineBuilder.withShaderDefine(AO_TAPS_DEFINE, aoTaps);
         pipelineBuilder.withShaderDefine(RAY_TAPS_DEFINE, rayTaps);
         pipelineBuilder.withShaderDefine(BLUR_TAPS_DEFINE, blurTaps);
      }

      if (this.downsampleFactor > 1) {
         pipelineBuilder.withColorFormat(GpuFormat.RGBA16_FLOAT);
         pipelineBuilder.withShaderDefine(DELTA_DEFINE, 1);
      }

      this.effectPipeline = pipelineBuilder.build();
      this.upsamplePipeline = this.downsampleFactor > 1
         ? RenderPipelineBuilder.create()
            .withLocation("dimasik/" + shaderName + "_upsample")
            .withVertexShader(ResourceIdentifiers.core(UPSAMPLE_VERTEX_SHADER))
            .withFragmentShader(ResourceIdentifiers.core(UPSAMPLE_FRAGMENT_SHADER))
            .withDepthTest(CompareOp.ALWAYS_PASS)
            .withDepthWrite(false)
            .withCull(false)
            .withoutBlend()
            .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
            .withSampler(UPSAMPLE_SCENE_DECLARATION)
            .withSampler(UPSAMPLE_DEPTH_DECLARATION)
            .withSampler(UPSAMPLE_EFFECT_DECLARATION)
            .build()
         : null;
   }

   @Override
   public void close() {
      if (this.reducedEffectTarget != null) {
         this.reducedEffectTarget.destroyBuffers();
      }

      this.reducedEffectTarget = null;
      if (this.sceneTextureView != null && !this.sceneTextureView.isClosed()) {
         this.sceneTextureView.close();
      }

      if (this.sceneTexture != null && !this.sceneTexture.isClosed()) {
         this.sceneTexture.close();
      }

      if (this.uniformBuffer != null && !this.uniformBuffer.isClosed()) {
         this.uniformBuffer.close();
      }

      this.sceneTextureView = null;
      this.sceneTexture = null;
      this.uniformBuffer = null;
   }

   public static boolean isTargetReady(RenderTarget target) {
      return target != null
         && target.width > 0
         && target.height > 0
         && sg.ec.compat.RenderSystem.getColorTexture(target) != null
         && !sg.ec.compat.RenderSystem.getColorTexture(target).isClosed()
         && sg.ec.compat.RenderSystem.getDepthTexture(target) != null
         && !sg.ec.compat.RenderSystem.getDepthTexture(target).isClosed()
         && sg.ec.compat.RenderSystem.getColorTextureView(target) != null
         && !sg.ec.compat.RenderSystem.getColorTextureView(target).isClosed()
         && sg.ec.compat.RenderSystem.getDepthTextureView(target) != null
         && !sg.ec.compat.RenderSystem.getDepthTextureView(target).isClosed();
   }
}
