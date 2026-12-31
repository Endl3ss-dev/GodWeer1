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
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class TimeDialRenderer implements GuiRenderSupport, MinecraftAccess {
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private static final String а诶ж = new String("dimasik/time_dial");
   private static final String а诶щ = new String("time_dial");
   private static final String а诶7 = new String("time_dial");
   private static final String а诶l = new String("TimeDial");
   private static final String а诶о = new String("Scissors");
   private static final float а诶Ъ = 255.0F;
   private static final String а诶й = new String("TimeDial");
   private static final String а诶Я = new String("Scissors");
   private static final String а诶Ц = new String("timeDialPass");

   public TimeDialRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(а诶ж)
         .withVertexShader(ResourceIdentifiers.core(а诶щ))
         .withFragmentShader(ResourceIdentifiers.core(а诶7))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(а诶l, UniformType.UNIFORM_BUFFER)
         .withUniform(а诶о, UniformType.UNIFORM_BUFFER)
         .build();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }

   public void draw(float x, float y, float width, float height, float phase, float hover) {
      if (!this.isClipped(x, y, width, height)) {
         BufferBuilder vertices = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addQuad(vertices, x, y, width, height);
         RenderPass pass = this.encoder.createRenderPass(() -> а诶Ц, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(pass);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer dialData = Std140Builder.onStack(stack, 32)
               .putVec2(width, height)
               .putFloat(phase)
               .putFloat(hover)
               .putFloat(GuiRenderContext.getOpacity() / 255.0F)
               .align(16)
               .get();
            GpuBufferSlice dialUniform = GpuStaging.uploadUniforms(dialData);
            GpuBufferSlice scissorUniform = this.uploadScissor(new Vector4f(x, y, width, height), stack);
            pass.setUniform(а诶й, dialUniform);
            pass.setUniform(а诶Я, scissorUniform);
         } catch (Throwable var14) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var13) {
                  var14.addSuppressed(var13);
               }
            }

            throw var14;
         }

         if (stack != null) {
            stack.close();
         }

         this.drawMesh(vertices, pass, this.pipeline);
      }
   }
}
