package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.GpuBufferSlice;
import sg.ec.compat.Std140Builder;
import sg.ec.compat.BlendFunction;
import sg.ec.compat.RenderPipeline;
import sg.ec.compat.CompareOp;
import sg.ec.compat.UniformType;
import sg.ec.compat.CommandEncoder;
import sg.ec.compat.RenderPass;
import sg.ec.compat.RenderSystem;
import sg.ec.compat.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class ModuleGlareRenderer implements MinecraftAccess, GuiRenderSupport {
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private static final String Щьп = new String("dimasik/module_glare");
   private static final String ЩьЫ = new String("module_glare");
   private static final String Щь诶 = new String("module_glare");
   private static final String ЩьБ = new String("GlareData");
   private static final String Щь西 = new String("Scissors");
   private static final String ЩьК = new String("GlareData");
   private static final String Щь弟 = new String("Scissors");
   private static final String ЩьО = new String("moduleGlarePass");

   public void draw(float x, float y, float width, float height, float phase, float alpha, float bandWidth, float radius) {
      ManagedVertexBuffer vertexBuffer = ManagedVertexBuffer.shared();
      BufferBuilder vertices = vertexBuffer.begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
      this.addQuad(vertices, x, y, width, height);
      RenderPass pass = this.encoder.createRenderPass(() -> ЩьО, sg.ec.compat.RenderSystem.getColorTextureView(MC.gameRenderer.mainRenderTarget()), Optional.empty());
      RenderSystem.bindDefaultUniforms(pass);
      MemoryStack stack = MemoryStack.stackPush();

      try {
         ByteBuffer glareData = Std140Builder.onStack(stack, 48)
            .putVec4(new Vector4f(radius))
            .putVec4(new Vector4f(height, width, phase, alpha))
            .putVec4(new Vector4f(bandWidth, 0.0F, 0.0F, 0.0F))
            .get();
         GpuBufferSlice scissorUniform = this.uploadScissor(new Vector4f(x, y, width, height), stack);
         GpuBufferSlice glareUniform = GpuStaging.uploadUniforms(glareData);
         pass.setUniform(ЩьК, glareUniform);
         pass.setUniform(Щь弟, scissorUniform);
      } catch (Throwable var17) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var16) {
               var17.addSuppressed(var16);
            }
         }

         throw var17;
      }

      if (stack != null) {
         stack.close();
      }

      this.drawMesh(vertices, pass, this.pipeline);
   }

   public ModuleGlareRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(Щьп)
         .withVertexShader(ResourceIdentifiers.core(ЩьЫ))
         .withFragmentShader(ResourceIdentifiers.core(Щь诶))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(ЩьБ, UniformType.UNIFORM_BUFFER)
         .withUniform(Щь西, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }
}
