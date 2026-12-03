package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.lwjgl.system.MemoryStack;

public final class PanelBackgroundRenderer implements MinecraftAccess {
   private static final String PIPELINE_ID = new String("dimasik/panel_background");
   private final RenderPipeline pipeline;
   private static final String VERTEX_SHADER = new String("panel_background");
   private static final String FRAGMENT_SHADER = new String("panel_background");
   private static final String BACKGROUND_UNIFORM = new String("PanelBackground");
   private static final String BACKGROUND_BINDING = new String("PanelBackground");
   private static final float MIN_OPACITY = 0.001F;
   private static final float NANOS_PER_SECOND = 1.0E9F;
   private static final float FIRST_RED_SCALE = 255.0F;
   private static final float FIRST_GREEN_SCALE = 255.0F;
   private static final float FIRST_BLUE_SCALE = 255.0F;
   private static final float SECOND_RED_SCALE = 255.0F;
   private static final float SECOND_GREEN_SCALE = 255.0F;
   private static final float SECOND_BLUE_SCALE = 255.0F;
   private static final String PASS_LABEL = new String("panel background");
   private static final long START_NANOS = System.nanoTime();

   public void draw(float opacity, int firstColor, int secondColor) {
      if (!(opacity <= 0.001F)) {
         RenderTarget target = MC.gameRenderer.mainRenderTarget();
         if (target.width > 0 && target.height > 0) {
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            float seconds = (float)(System.nanoTime() - START_NANOS) / 1.0E9F;
            MemoryStack stack = MemoryStack.stackPush();

            try {
               ByteBuffer bytes = Std140Builder.onStack(stack, 48)
                  .putVec4((float)target.width, (float)target.height, seconds, Math.clamp(opacity, 0.0F, 1.0F))
                  .putVec4(
                     (float)ColorUtils.red(firstColor) / 255.0F,
                     (float)ColorUtils.green(firstColor) / 255.0F,
                     (float)ColorUtils.blue(firstColor) / 255.0F,
                     1.0F
                  )
                  .putVec4(
                     (float)ColorUtils.red(secondColor) / 255.0F,
                     (float)ColorUtils.green(secondColor) / 255.0F,
                     (float)ColorUtils.blue(secondColor) / 255.0F,
                     1.0F
                  )
                  .get();
               GpuBufferSlice uniforms = GpuStaging.uploadUniforms(bytes);
               RenderPass pass = encoder.createRenderPass(() -> PASS_LABEL, target.getColorTextureView(), Optional.empty());

               try {
                  RenderSystem.bindDefaultUniforms(pass);
                  pass.setPipeline(this.pipeline);
                  pass.setUniform(BACKGROUND_BINDING, uniforms);
                  pass.draw(3, 1, 0, 0);
               } catch (Throwable var15) {
                  if (pass != null) {
                     try {
                        pass.close();
                     } catch (Throwable var14) {
                        var15.addSuppressed(var14);
                     }
                  }

                  throw var15;
               }

               if (pass != null) {
                  pass.close();
               }
            } catch (Throwable var16) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var13) {
                     var16.addSuppressed(var13);
                  }
               }

               throw var16;
            }

            if (stack != null) {
               stack.close();
            }
         }
      }
   }

   public PanelBackgroundRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_ID)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(BACKGROUND_UNIFORM, UniformType.UNIFORM_BUFFER)
         .build();
   }
}
