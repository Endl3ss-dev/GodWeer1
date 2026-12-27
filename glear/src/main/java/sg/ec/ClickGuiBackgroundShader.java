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

public final class ClickGuiBackgroundShader implements MinecraftAccess, GuiRenderSupport {
   private final long startNanos = System.nanoTime();
   private final RenderPipeline pipeline;
   private static final String PIPELINE_ID = new String("dimasik/click_gui_background");
   private static final String VERTEX_SHADER = new String("click_gui_background");
   private static final String FRAGMENT_SHADER = new String("click_gui_background");
   private static final String BACKGROUND_UNIFORM = new String("ClickGuiBackground");
   private static final float MIN_OPACITY = 0.001F;
   private static final float NANOS_PER_SECOND = 1.0E9F;
   private static final float BASE_RADIUS = 18.0F;
   private static final float MIN_FALLOFF = 64.0F;
   private static final float BASE_FALLOFF = 120.0F;
   private static final String BACKGROUND_BINDING = new String("ClickGuiBackground");
   private static final String BUFFER_LABEL = new String("clickGuiBackgroundUniforms");
   private static final String PASS_LABEL = new String("clickGuiBackgroundPass");

   public void draw(
      float mouseX, float mouseY, float opacity, int firstColor, int secondColor, float panelX, float panelY, float panelWidth, float panelHeight, float scale
   ) {
      if (!(opacity <= 0.001F) && !(panelWidth <= 0.0F) && !(panelHeight <= 0.0F)) {
         float screenWidth = (float)MC.getWindow().getScreenWidth();
         float screenHeight = (float)MC.getWindow().getScreenHeight();
         float seconds = (float)(System.nanoTime() - this.startNanos) / 1.0E9F;
         BufferBuilder vertices = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addQuad(vertices, 0.0F, 0.0F, screenWidth, screenHeight);
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         RenderPass pass = encoder.createRenderPass(() -> PASS_LABEL, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(pass);
         MemoryStack stack = MemoryStack.stackPush();

         GpuBuffer buffer;
         try {
            Vector4f first = ColorUtils.normalizedArgb(firstColor);
            Vector4f second = ColorUtils.normalizedArgb(secondColor);
            ByteBuffer bytes = Std140Builder.onStack(stack, 80)
               .putVec4(screenWidth, screenHeight, seconds, opacity)
               .putVec4(mouseX, mouseY, 18.0F * scale, Math.max(64.0F, 120.0F * scale))
               .putVec4(first)
               .putVec4(second)
               .putVec4(panelX, panelY, panelWidth, panelHeight)
               .get();
            buffer = RenderSystem.getDevice().createBuffer(() -> BUFFER_LABEL, 128, bytes);
            pass.setUniform(BACKGROUND_BINDING, buffer);
         } catch (Throwable var23) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var22) {
                  var23.addSuppressed(var22);
               }
            }

            throw var23;
         }

         if (stack != null) {
            stack.close();
         }

         this.drawMesh(vertices, pass, this.pipeline);
         buffer.close();
      }
   }

   public ClickGuiBackgroundShader() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_ID)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(BACKGROUND_UNIFORM, UniformType.UNIFORM_BUFFER)
         .build();
   }
}
