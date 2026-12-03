package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.Optional;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class ShineSkyRenderer implements AutoCloseable {
   private static final int UNIFORM_SIZE_BYTES = 112;
   private final RenderPipeline pipeline;
   private final Matrix4f inverseViewProjection;
   private GpuBuffer uniformBuffer;
   private static final String PIPELINE_LOCATION = new String("dimasik/shine_sky");
   private static final String VERTEX_SHADER = new String("hands_fullscreen");
   private static final String FRAGMENT_SHADER = new String("shine_sky");
   private static final String DECLARED_UNIFORM = new String("ShineSky");
   private static final long UNIFORM_BUFFER_BYTES = 112L;
   private static final int PRIMARY_OPAQUE_ALPHA = -16777216;
   private static final int SECONDARY_OPAQUE_ALPHA = -16777216;
   private static final String BOUND_UNIFORM = new String("ShineSky");
   private static final String RENDER_PASS_LABEL = new String("Shine sky");
   private static final String UNIFORM_BUFFER_LABEL = new String("Shine sky uniforms");

   @Override
   public void close() {
      if (this.uniformBuffer != null && !this.uniformBuffer.isClosed()) {
         this.uniformBuffer.close();
      }

      this.uniformBuffer = null;
   }

   public void render(
      RenderTarget target,
      Matrix4f projection,
      Matrix4f view,
      float timeSeconds,
      float strength,
      float softness,
      float coverage,
      int primaryArgb,
      int secondaryArgb
   ) {
      if (target != null && projection != null && view != null) {
         if (this.uniformBuffer == null || this.uniformBuffer.isClosed()) {
            this.uniformBuffer = RenderSystem.getDevice().createBuffer(() -> UNIFORM_BUFFER_LABEL, 136, 112L);
         }

         this.inverseViewProjection.set(projection).mul(view).invert();
         if (this.inverseViewProjection.isFinite()) {
            Vector4f primaryColor = ColorUtils.normalizedArgb(primaryArgb | 0xFF000000);
            Vector4f secondaryColor = ColorUtils.normalizedArgb(secondaryArgb | 0xFF000000);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            MemoryStack stack = MemoryStack.stackPush();

            try {
               encoder.writeToBuffer(
                  this.uniformBuffer.slice(),
                  Std140Builder.onStack(stack, 112)
                     .putMat4f(this.inverseViewProjection)
                     .putVec4(primaryColor.x, primaryColor.y, primaryColor.z, primaryColor.w)
                     .putVec4(secondaryColor.x, secondaryColor.y, secondaryColor.z, secondaryColor.w)
                     .putVec4(timeSeconds, strength, softness, coverage)
                     .get()
               );
            } catch (Throwable var19) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var17) {
                     var19.addSuppressed(var17);
                  }
               }

               throw var19;
            }

            if (stack != null) {
               stack.close();
            }

            RenderPass pass = encoder.createRenderPass(() -> RENDER_PASS_LABEL, target.getColorTextureView(), Optional.empty());

            try {
               pass.setPipeline(this.pipeline);
               pass.setUniform(BOUND_UNIFORM, this.uniformBuffer);
               pass.draw(3, 1, 0, 0);
            } catch (Throwable var18) {
               if (pass != null) {
                  try {
                     pass.close();
                  } catch (Throwable var16) {
                     var18.addSuppressed(var16);
                  }
               }

               throw var18;
            }

            if (pass != null) {
               pass.close();
            }
         }
      }
   }

   public ShineSkyRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withUniform(DECLARED_UNIFORM, UniformType.UNIFORM_BUFFER)
         .build();
      this.inverseViewProjection = new Matrix4f();
   }
}
