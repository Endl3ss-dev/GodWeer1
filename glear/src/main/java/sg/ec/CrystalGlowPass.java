package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.lwjgl.system.MemoryStack;

public final class CrystalGlowPass {
   private final RenderPipeline pipeline;
   private static final String PIPELINE_ID = new String("dimasik/crystal_aura_glow");
   private static final String VERTEX_SHADER = new String("hands_fullscreen");
   private static final String FRAGMENT_SHADER = new String("crystal_aura_glow");
   private static final String GLOW_UNIFORM = new String("CrystalAuraGlow");
   private static final String MASK_SAMPLER = new String("MaskSampler");
   private static final float RED_SCALE = 255.0F;
   private static final float GREEN_SCALE = 255.0F;
   private static final float BLUE_SCALE = 255.0F;
   private static final long TIME_PERIOD_MILLIS = 100000L;
   private static final float MILLIS_PER_SECOND = 1000.0F;
   private static final String MASK_BINDING = new String("MaskSampler");
   private static final String GLOW_BINDING = new String("CrystalAuraGlow");
   private static final String PASS_LABEL = new String("crystalAuraGlow");
   private static final String BUFFER_LABEL = new String("crystalAuraGlow");

   public CrystalGlowPass() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_ID)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(GLOW_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(MASK_SAMPLER)
         .build();
   }

   public void draw(RenderTarget mask, RenderTarget target, int color, float radius, float opacity) {
      if (mask != null && target != null && mask.getColorTextureView() != null && !(opacity <= 0.0F)) {
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         GpuBuffer buffer = null;

         try {
            MemoryStack stack = MemoryStack.stackPush();

            try {
               ByteBuffer bytes = Std140Builder.onStack(stack, 48)
                  .putVec4((float)(color >> 16 & 0xFF) / 255.0F, (float)(color >> 8 & 0xFF) / 255.0F, (float)(color & 0xFF) / 255.0F, opacity)
                  .putVec4((float)(System.currentTimeMillis() % 100000L) / 1000.0F, radius, 0.0F, 0.0F)
                  .putVec2((float)mask.width, (float)mask.height)
                  .get();
               buffer = RenderSystem.getDevice().createBuffer(() -> BUFFER_LABEL, 128, bytes);
               RenderPass pass = encoder.createRenderPass(() -> PASS_LABEL, target.getColorTextureView(), Optional.empty());

               try {
                  RenderSystem.bindDefaultUniforms(pass);
                  pass.bindTexture(MASK_BINDING, mask.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  pass.setUniform(GLOW_BINDING, buffer);
                  pass.setPipeline(this.pipeline);
                  pass.draw(3, 1, 0, 0);
               } catch (Throwable var21) {
                  if (pass != null) {
                     try {
                        pass.close();
                     } catch (Throwable var20) {
                        var21.addSuppressed(var20);
                     }
                  }

                  throw var21;
               }

               if (pass != null) {
                  pass.close();
               }
            } catch (Throwable var22) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var19) {
                     var22.addSuppressed(var19);
                  }
               }

               throw var22;
            }

            if (stack != null) {
               stack.close();
            }
         } finally {
            if (buffer != null) {
               buffer.close();
            }
         }
      }
   }
}
