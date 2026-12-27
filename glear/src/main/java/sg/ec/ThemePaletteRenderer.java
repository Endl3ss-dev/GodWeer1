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

public final class ThemePaletteRenderer implements MinecraftAccess, GuiRenderSupport {
   private final long startNanos = System.nanoTime();
   private final RenderPipeline pipeline;
   private static final String PIPELINE_ID = new String("dimasik/theme_palette");
   private static final String VERTEX_SHADER = new String("theme_palette");
   private static final String FRAGMENT_SHADER = new String("theme_palette");
   private static final String PALETTE_UNIFORM = new String("ThemePalette");
   private static final float NANOS_PER_SECOND = 1.0E9F;
   private static final float ALPHA_SCALE = 255.0F;
   private static final float BASE_RADIUS = 40.0F;
   private static final String PALETTE_BINDING = new String("ThemePalette");
   private static final String PASS_LABEL = new String("theme palette");

   public void draw(float x, float y, float width, float height, int firstColor, int secondColor, float opacity, float phase, boolean active) {
      if (!(width <= 0.0F) && !(height <= 0.0F) && !this.isClipped(x, y, width, height)) {
         BufferBuilder vertices = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addQuad(vertices, x, y, width, height);
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         RenderPass pass = encoder.createRenderPass(() -> PASS_LABEL, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(pass);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            Vector3f fade = GuiRenderContext.getVerticalFade();
            ByteBuffer paletteData = Std140Builder.onStack(stack, 96)
               .putVec4(width, height, (float)(System.nanoTime() - this.startNanos) / 1.0E9F + phase, opacity * GuiRenderContext.getOpacity() / 255.0F)
               .putVec4(ColorUtils.normalizedArgb(firstColor))
               .putVec4(ColorUtils.normalizedArgb(secondColor))
               .putVec4(this.getScissorRect(new Vector4f(x, y, width, height)))
               .putVec4(fade.x, fade.y, fade.z, GuiRenderContext.isScissorEnabled() ? 1.0F : 0.0F)
               .putVec4(WindowThemePalette.negativeRadius(40.0F), active ? 1.0F : 0.0F, 0.0F, 0.0F)
               .get();
            pass.setUniform(PALETTE_BINDING, GpuStaging.uploadUniforms(paletteData));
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
   }

   public ThemePaletteRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_ID)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(PALETTE_UNIFORM, UniformType.UNIFORM_BUFFER)
         .build();
   }
}
