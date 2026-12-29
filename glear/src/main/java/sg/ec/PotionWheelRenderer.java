package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.common.base.Suppliers;
import sg.ec.compat.GpuFormat;
import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.GpuBufferSlice;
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
import sg.ec.compat.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.function.Supplier;
import org.joml.Vector4i;
import org.lwjgl.system.MemoryStack;

public final class PotionWheelRenderer implements GuiRenderSupport, MinecraftAccess {
   private final RenderPipeline sectorPipeline;
   private final RenderPipeline blurPipeline;
   private final CommandEncoder encoder;
   private final Supplier<TextureTarget> backgroundTarget;
   private static final String SECTOR_PIPELINE_LOCATION = new String("dimasik/potion_wheel");
   private static final String SECTOR_VERTEX_SHADER = new String("potion_wheel");
   private static final String SECTOR_FRAGMENT_SHADER = new String("potion_wheel");
   private static final String SECTOR_WHEEL_UNIFORM = new String("Wheel");
   private static final String SECTOR_COLORS_UNIFORM = new String("Colors");
   private static final String BLUR_PIPELINE_LOCATION = new String("dimasik/potion_wheel_blur");
   private static final String BLUR_VERTEX_SHADER = new String("potion_wheel");
   private static final String BLUR_FRAGMENT_SHADER = new String("potion_wheel_blur");
   private static final String BLUR_WHEEL_UNIFORM = new String("Wheel");
   private static final String BLUR_COLORS_UNIFORM = new String("Colors");
   private static final String BACKGROUND_SAMPLER_DECLARATION = new String("Sampler0");
   private static final String BACKGROUND_SAMPLER_BINDING = new String("Sampler0");
   private static final String BLUR_WHEEL_BINDING = new String("Wheel");
   private static final String BLUR_COLORS_BINDING = new String("Colors");
   private static final String SECTOR_WHEEL_BINDING = new String("Wheel");
   private static final String SECTOR_COLORS_BINDING = new String("Colors");
   private static final String SECTOR_PASS_NAME = new String("potionWheelPass");
   private static final String BLUR_PASS_NAME = new String("potionWheelBlurPass");
   private static final String BACKGROUND_TARGET_NAME = new String("potion_wheel_blur");

   public PotionWheelRenderer() {
      this.sectorPipeline = RenderPipelineBuilder.create()
         .withLocation(SECTOR_PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(SECTOR_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(SECTOR_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(SECTOR_WHEEL_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withUniform(SECTOR_COLORS_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build();
      this.blurPipeline = RenderPipelineBuilder.create()
         .withLocation(BLUR_PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(BLUR_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(BLUR_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(BLUR_WHEEL_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withUniform(BLUR_COLORS_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(BACKGROUND_SAMPLER_DECLARATION)
         .build();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
      this.backgroundTarget = Suppliers.memoize(() -> new TextureTarget(BACKGROUND_TARGET_NAME, 1920, 1024, false, GpuFormat.RGBA8_UNORM));
   }

   public void drawBlurredSector(
      float centerX, float centerY, float innerRadius, float outerRadius, float startAngle, float sectorAngle, float gap, float feather, int color
   ) {
      if (!(outerRadius <= innerRadius) && !(outerRadius <= 0.0F)) {
         float diameter = outerRadius * 2.0F;
         BufferBuilder vertices = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addQuad(vertices, centerX - outerRadius, centerY - outerRadius, diameter, diameter);
         RenderPass pass = this.encoder.createRenderPass(() -> BLUR_PASS_NAME, sg.ec.compat.RenderSystem.getColorTextureView(MC.gameRenderer.mainRenderTarget()), Optional.empty());
         pass.bindTexture(
            BACKGROUND_SAMPLER_BINDING, sg.ec.compat.RenderSystem.getColorTextureView(this.backgroundTarget.get()), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
         );
         RenderSystem.bindDefaultUniforms(pass);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer wheelData = Std140Builder.onStack(stack, 32)
               .putVec2(diameter, diameter)
               .putFloat(innerRadius)
               .putFloat(outerRadius)
               .putFloat(startAngle)
               .putFloat(sectorAngle)
               .putFloat(gap)
               .putFloat(feather)
               .get();
            GpuBufferSlice wheelUniforms = GpuStaging.uploadUniforms(wheelData);
            GpuBufferSlice colorUniforms = this.uploadColors(stack, new Vector4i(color));
            pass.setUniform(BLUR_WHEEL_BINDING, wheelUniforms);
            pass.setUniform(BLUR_COLORS_BINDING, colorUniforms);
         } catch (Throwable var18) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var17) {
                  var18.addSuppressed(var17);
               }
            }

            throw var18;
         }

         if (stack != null) {
            stack.close();
         }

         this.drawMesh(vertices, pass, this.blurPipeline);
      }
   }

   public void drawSector(
      float centerX, float centerY, float innerRadius, float outerRadius, float startAngle, float sectorAngle, float gap, float feather, int color
   ) {
      if (!(outerRadius <= innerRadius) && !(outerRadius <= 0.0F)) {
         float diameter = outerRadius * 2.0F;
         BufferBuilder vertices = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addQuad(vertices, centerX - outerRadius, centerY - outerRadius, diameter, diameter);
         RenderPass pass = this.encoder.createRenderPass(() -> SECTOR_PASS_NAME, sg.ec.compat.RenderSystem.getColorTextureView(MC.gameRenderer.mainRenderTarget()), Optional.empty());
         RenderSystem.bindDefaultUniforms(pass);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer wheelData = Std140Builder.onStack(stack, 32)
               .putVec2(diameter, diameter)
               .putFloat(innerRadius)
               .putFloat(outerRadius)
               .putFloat(startAngle)
               .putFloat(sectorAngle)
               .putFloat(gap)
               .putFloat(feather)
               .get();
            GpuBufferSlice wheelUniforms = GpuStaging.uploadUniforms(wheelData);
            GpuBufferSlice colorUniforms = this.uploadColors(stack, new Vector4i(color));
            pass.setUniform(SECTOR_WHEEL_BINDING, wheelUniforms);
            pass.setUniform(SECTOR_COLORS_BINDING, colorUniforms);
         } catch (Throwable var18) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var17) {
                  var18.addSuppressed(var17);
               }
            }

            throw var18;
         }

         if (stack != null) {
            stack.close();
         }

         this.drawMesh(vertices, pass, this.sectorPipeline);
      }
   }

   public void captureBackground() {
      RenderTarget mainTarget = MC.gameRenderer.mainRenderTarget();
      TextureTarget background = this.backgroundTarget.get();
      if (background.width != mainTarget.width || background.height != mainTarget.height) {
         background.resize(mainTarget.width, mainTarget.height);
      }

      this.encoder.copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(mainTarget), sg.ec.compat.RenderSystem.getColorTexture(background), 0, 0, 0, 0, 0, mainTarget.width, mainTarget.height);
   }
}
