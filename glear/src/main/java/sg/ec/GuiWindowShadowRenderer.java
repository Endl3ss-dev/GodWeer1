package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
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
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class GuiWindowShadowRenderer implements GuiRenderSupport, MinecraftAccess {
   private final RenderPipeline pipeline;
   private static final String суЖ = new String("dimasik/cs_window_shadow");
   private static final String суЭ = new String("cs_window_shadow");
   private static final String суЙ = new String("cs_window_shadow");
   private static final String суФ = new String("CsWindowShadow");
   private static final float суЮ = 60.0F;
   private static final float суъ = 0.5F;
   private static final float суЛ = 255.0F;
   private static final float суO = 5.0E-4F;
   private static final float суТ = 40.0F;
   private static final String суЧ = new String("CsWindowShadow");
   private static final String сув = new String("CS GUI window shadow");

   public void draw(float x, float y, float width, float height, float opacity) {
      float margin = 60.0F;
      float effectiveAlpha = 0.5F * Math.clamp(opacity, 0.0F, 1.0F) * GuiRenderContext.getOpacity() / 255.0F;
      if (!(width <= 0.0F) && !(height <= 0.0F) && !(effectiveAlpha <= 5.0E-4F)) {
         float shadowX = x - margin;
         float shadowY = y - margin;
         float shadowWidth = width + margin * 2.0F;
         float shadowHeight = height + margin * 2.0F;
         if (!this.isClipped(shadowX, shadowY, shadowWidth, shadowHeight)) {
            BufferBuilder builder = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
            this.addQuad(builder, shadowX, shadowY, shadowWidth, shadowHeight);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            RenderPass renderPass = encoder.createRenderPass(() -> сув, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
            RenderSystem.bindDefaultUniforms(renderPass);
            MemoryStack stack = MemoryStack.stackPush();

            try {
               Vector4f color = ColorUtils.normalizedArgb(WindowThemePalette.getShaderBackground());
               color.w *= effectiveAlpha;
               Vector3f verticalFade = GuiRenderContext.getVerticalFade();
               ByteBuffer uniforms = Std140Builder.onStack(stack, 64)
                  .putVec4(shadowHeight, shadowWidth, margin, WindowThemePalette.negativeRadius(40.0F))
                  .putVec4(color)
                  .putVec4(this.getScissorRect(new Vector4f(shadowX, shadowY, shadowWidth, shadowHeight)))
                  .putVec4(verticalFade.x, verticalFade.y, verticalFade.z, GuiRenderContext.isScissorEnabled() ? 1.0F : 0.0F)
                  .get();
               renderPass.setUniform(суЧ, GpuStaging.uploadUniforms(uniforms));
            } catch (Throwable var20) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var19) {
                     var20.addSuppressed(var19);
                  }
               }

               throw var20;
            }

            if (stack != null) {
               stack.close();
            }

            this.drawMesh(builder, renderPass, this.pipeline);
         }
      }
   }

   public GuiWindowShadowRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(суЖ)
         .withVertexShader(ResourceIdentifiers.core(суЭ))
         .withFragmentShader(ResourceIdentifiers.core(суЙ))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(суФ, UniformType.UNIFORM_BUFFER)
         .build();
   }
}
