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
import com.mojang.blaze3d.platform.BlendFactor;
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

public class PlasmaArrowRenderer implements GuiRenderSupport, MinecraftAccess {
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
   private static final String PIPELINE_ID = new String("dimasik/plasma_arrow");
   private static final String VERTEX_SHADER = new String("plasma_arrow");
   private static final String FRAGMENT_SHADER = new String("plasma_arrow");
   private static final String ENERGY_UNIFORM = new String("EnergyData");
   private static final String SCISSOR_UNIFORM = new String("Scissors");
   private static final float ALPHA_SCALE = 255.0F;
   private static final String ENERGY_BINDING = new String("EnergyData");
   private static final String SCISSOR_BINDING = new String("Scissors");
   private static final String PASS_LABEL = new String("plasmaArrowPass");

   public PlasmaArrowRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_ID)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(ENERGY_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withUniform(SCISSOR_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(new BlendFunction(BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ZERO, BlendFactor.ONE))
         .build();
   }

   public void draw(float x, float y, float width, float height, int color, float phase) {
      ManagedVertexBuffer buffer = ManagedVertexBuffer.shared();
      BufferBuilder vertices = buffer.begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
      this.addQuad(vertices, x, y, width, height);
      RenderPass pass = this.encoder.createRenderPass(() -> PASS_LABEL, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
      RenderSystem.bindDefaultUniforms(pass);
      MemoryStack stack = MemoryStack.stackPush();

      try {
         ByteBuffer energyData = Std140Builder.onStack(stack, 32)
            .putVec4(ColorUtils.normalizedArgb(color))
            .putVec4(new Vector4f(width, height, phase, GuiRenderContext.getOpacity() / 255.0F))
            .get();
         GpuBufferSlice scissorUniforms = this.uploadScissor(new Vector4f(x, y, width, height), stack);
         GpuBufferSlice energyUniforms = GpuStaging.uploadUniforms(energyData);
         pass.setUniform(ENERGY_BINDING, energyUniforms);
         pass.setUniform(SCISSOR_BINDING, scissorUniforms);
      } catch (Throwable var15) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var14) {
               var15.addSuppressed(var14);
            }
         }

         throw var15;
      }

      if (stack != null) {
         stack.close();
      }

      this.drawMesh(vertices, pass, this.pipeline);
   }
}
