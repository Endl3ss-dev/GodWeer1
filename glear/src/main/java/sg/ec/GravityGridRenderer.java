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
import java.nio.ByteBuffer;
import java.util.Optional;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class GravityGridRenderer implements MinecraftAccess {
   private static final String PIPELINE_ID = new String("dimasik/gravity_grid");
   private static final int UNIFORM_BUFFER_SIZE = 48;
   private final RenderPipeline pipeline;
   private static final String VERTEX_SHADER = new String("hands_fullscreen");
   private static final String FRAGMENT_SHADER = new String("gravity_grid");
   private static final String GRID_UNIFORM = new String("GravityGrid");
   private static final String GRID_BINDING = new String("GravityGrid");
   private static final float MIN_OPACITY = 0.01F;
   private static final String PASS_LABEL = new String("gravityGrid");
   private static final String BUFFER_LABEL = new String("gravityGridUniforms");
   public static final GravityGridRenderer INSTANCE = new GravityGridRenderer();

   public void draw(float width, float height, float opacity) {
      if (!(opacity <= 0.01F) && !(width <= 0.0F) && !(height <= 0.0F)) {
         RenderTarget target = MC.gameRenderer.mainRenderTarget();
         if (target != null && target.getColorTextureView() != null) {
            Vector4f firstColor = ColorUtils.normalizedArgb(ThemeEditor.Я(ThemeColorRole.MAIN));
            Vector4f secondColor = ColorUtils.normalizedArgb(ThemeEditor.Я(ThemeColorRole.MAIN_TWO));
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            MemoryStack stack = MemoryStack.stackPush();

            try {
               Std140Builder uniforms = Std140Builder.onStack(stack, 48)
                  .putVec4(width, height, Math.clamp(opacity, 0.0F, 1.0F), 0.0F)
                  .putVec4(firstColor.x, firstColor.y, firstColor.z, 1.0F)
                  .putVec4(secondColor.x, secondColor.y, secondColor.z, 1.0F);
               ByteBuffer bytes = uniforms.get();
               GpuBuffer buffer = RenderSystem.getDevice().createBuffer(() -> BUFFER_LABEL, 128, bytes);

               try {
                  RenderPass pass = encoder.createRenderPass(() -> PASS_LABEL, target.getColorTextureView(), Optional.empty());

                  try {
                     RenderSystem.bindDefaultUniforms(pass);
                     pass.setPipeline(this.pipeline);
                     pass.setUniform(GRID_BINDING, buffer);
                     pass.draw(3, 1, 0, 0);
                  } catch (Throwable var18) {
                     if (pass != null) {
                        try {
                           pass.close();
                        } catch (Throwable var17) {
                           var18.addSuppressed(var17);
                        }
                     }

                     throw var18;
                  }

                  if (pass != null) {
                     pass.close();
                  }
               } catch (Throwable var19) {
                  if (buffer != null) {
                     try {
                        buffer.close();
                     } catch (Throwable var16) {
                        var19.addSuppressed(var16);
                     }
                  }

                  throw var19;
               }

               if (buffer != null) {
                  buffer.close();
               }
            } catch (Throwable var20) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var15) {
                     var20.addSuppressed(var15);
                  }
               }

               throw var20;
            }

            if (stack != null) {
               stack.close();
            }
         }
      }
   }

   private GravityGridRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_ID)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withColorWrite(true, true)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(GRID_UNIFORM, UniformType.UNIFORM_BUFFER)
         .build();
   }
}
