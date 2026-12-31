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
import org.lwjgl.system.MemoryStack;

public final class LoadingVeilRenderer implements MinecraftAccess, GuiRenderSupport {
   private static final String PIPELINE_LOCATION = new String("dimasik/loading_veil");
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private static final String VERTEX_SHADER = new String("loading_veil");
   private static final String FRAGMENT_SHADER = new String("loading_veil");
   private static final String UNIFORM_DECLARATION = new String("LoadingVeil");
   private static final String UNIFORM_BINDING = new String("LoadingVeil");
   private static final String PASS_NAME = new String("loading_veil");
   private static final LoadingVeilRenderer INSTANCE = new LoadingVeilRenderer();

   public static void precompile(ShaderSource shaderSource) {
      RenderSystem.getDevice().precompilePipeline(INSTANCE.pipeline, shaderSource);
   }

   private void draw(
      float width,
      float height,
      float accentRed,
      float accentGreen,
      float accentBlue,
      float hotRed,
      float hotGreen,
      float hotBlue,
      float logoX,
      float logoY,
      float logoSigma,
      float logoStrength,
      float barX,
      float barY,
      float barWidth,
      float barHeight,
      float barStrength
   ) {
      BufferBuilder vertices = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
      this.addQuad(vertices, 0.0F, 0.0F, width, height);
      MemoryStack stack = MemoryStack.stackPush();

      GpuBufferSlice uniformSlice;
      try {
         ByteBuffer uniformData = Std140Builder.onStack(stack, 80)
            .putVec4(new Vector4f(width, height, logoStrength, barStrength))
            .putVec4(new Vector4f(accentRed, accentGreen, accentBlue, logoSigma))
            .putVec4(new Vector4f(hotRed, hotGreen, hotBlue, 0.0F))
            .putVec4(new Vector4f(logoX, logoY, 0.0F, 0.0F))
            .putVec4(new Vector4f(barX, barY, barWidth, barHeight))
            .get();
         uniformSlice = GpuStaging.uploadUniforms(uniformData);
      } catch (Throwable var25) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var23) {
               var25.addSuppressed(var23);
            }
         }

         throw var25;
      }

      if (stack != null) {
         stack.close();
      }

      RenderPass pass = this.encoder.createRenderPass(() -> PASS_NAME, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());

      try {
         RenderSystem.bindDefaultUniforms(pass);
         pass.setUniform(UNIFORM_BINDING, uniformSlice);
      } catch (RuntimeException var24) {
         pass.close();
         throw var24;
      }

      this.drawMesh(vertices, pass, this.pipeline);
   }

   public static void render(
      float width,
      float height,
      float accentRed,
      float accentGreen,
      float accentBlue,
      float hotRed,
      float hotGreen,
      float hotBlue,
      float logoX,
      float logoY,
      float logoSigma,
      float logoStrength,
      float barX,
      float barY,
      float barWidth,
      float barHeight,
      float barStrength
   ) {
      INSTANCE.draw(
         width,
         height,
         accentRed,
         accentGreen,
         accentBlue,
         hotRed,
         hotGreen,
         hotBlue,
         logoX,
         logoY,
         logoSigma,
         logoStrength,
         barX,
         barY,
         barWidth,
         barHeight,
         barStrength
      );
   }

   private LoadingVeilRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(UNIFORM_DECLARATION, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.ADDITIVE)
         .build();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }
}
