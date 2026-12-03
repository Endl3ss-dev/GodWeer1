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
import java.util.Optional;
import org.lwjgl.system.MemoryStack;

public final class MainMenuSnowRenderer implements GuiRenderSupport, MinecraftAccess {
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private static final String PIPELINE_LOCATION = new String("dimasik/main_menu_snow");
   private static final String VERTEX_SHADER = new String("main_menu_snow");
   private static final String FRAGMENT_SHADER = new String("main_menu_snow");
   private static final String UNIFORM_NAME = new String("Snow");
   private static final String PASS_UNIFORM_NAME = new String("Snow");
   private static final String PASS_NAME = new String("main_menu_snow");

   public MainMenuSnowRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(UNIFORM_NAME, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }

   public void draw(float width, float height, float time) {
      if (!(width <= 0.0F) && !(height <= 0.0F)) {
         BufferBuilder vertices = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addQuad(vertices, 0.0F, 0.0F, width, height);
         MemoryStack stack = MemoryStack.stackPush();

         GpuBufferSlice uniforms;
         try {
            uniforms = GpuStaging.uploadUniforms(Std140Builder.onStack(stack, 16).putVec4(width, height, time, 0.0F).get());
         } catch (Throwable var11) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var9) {
                  var11.addSuppressed(var9);
               }
            }

            throw var11;
         }

         if (stack != null) {
            stack.close();
         }

         RenderPass pass = this.encoder.createRenderPass(() -> PASS_NAME, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());

         try {
            RenderSystem.bindDefaultUniforms(pass);
            pass.setUniform(PASS_UNIFORM_NAME, uniforms);
         } catch (RuntimeException var10) {
            pass.close();
            throw var10;
         }

         this.drawMesh(vertices, pass, this.pipeline);
      }
   }
}
