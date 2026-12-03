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
import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.lwjgl.system.MemoryStack;

public class GuiOutlineRenderer implements MinecraftAccess, GuiRenderSupport {
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private static final String ЗТс = new String("dimasik/outline");
   private static final String ЗТх = new String("outline");
   private static final String ЗТ必 = new String("outline");
   private static final String ЗТП = new String("Forms");
   private static final String ЗТф = new String("Colors");
   private static final String ЗТл = new String("Scissors");
   private static final float ЗТД = 1.5F;
   private static final float ЗТШ = 1.5F;
   private static final String ЗТР = new String("Forms");
   private static final String ЗТз = new String("Colors");
   private static final String ЗТр = new String("Scissors");
   private static final String ЗТГ = new String("outlinePass");

   public GuiOutlineRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(ЗТс)
         .withVertexShader(ResourceIdentifiers.core(ЗТх))
         .withFragmentShader(ResourceIdentifiers.core(ЗТ必))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(ЗТП, UniformType.UNIFORM_BUFFER)
         .withUniform(ЗТф, UniformType.UNIFORM_BUFFER)
         .withUniform(ЗТл, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }

   public void precompile(ShaderSource shaderSource) {
      RenderSystem.getDevice().precompilePipeline(this.pipeline, shaderSource);
   }

   public void draw(float x, float y, float width, float height, float thickness, Vector4f radii, Vector4i colors) {
      if (!this.isClipped(x, y, width, height) && !this.isTransparent(colors)) {
         ManagedVertexBuffer vertexBuffer = ManagedVertexBuffer.shared();
         BufferBuilder vertices = vertexBuffer.begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addQuad(vertices, x, y, width, height);
         RenderPass pass = this.encoder.createRenderPass(() -> ЗТГ, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(pass);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            float edgeSoftness = 1.5F;
            if (radii.x == 0.0F && radii.y == 0.0F && radii.z == 0.0F && radii.w == 0.0F) {
               edgeSoftness = 0.0F;
            }

            ByteBuffer formData = Std140Builder.onStack(stack, 32)
               .putVec4(radii)
               .putVec2(height, width)
               .putFloat(edgeSoftness)
               .putFloat(thickness - 1.5F)
               .get();
            GpuBufferSlice scissorUniform = this.uploadScissor(new Vector4f(x, y, width, height), stack);
            GpuBufferSlice formUniform = GpuStaging.uploadUniforms(formData);
            GpuBufferSlice colorUniform = this.uploadColors(stack, colors);
            pass.setUniform(ЗТР, formUniform);
            pass.setUniform(ЗТз, colorUniform);
            pass.setUniform(ЗТр, scissorUniform);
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

         this.drawMesh(vertices, pass, this.pipeline);
      }
   }
}
