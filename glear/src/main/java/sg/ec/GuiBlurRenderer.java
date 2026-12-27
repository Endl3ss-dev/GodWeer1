package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.common.base.Suppliers;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.function.Supplier;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.lwjgl.system.MemoryStack;

public class GuiBlurRenderer implements MinecraftAccess, GuiRenderSupport {
   private final RenderPipeline pipeline;
   private final Supplier<TextureTarget> blurTarget;
   private final RenderTarget mainRenderTarget;
   private final CommandEncoder encoder;
   private static final String ЩЬг = new String("dimasik/blur");
   private static final String ЩЬЖ = new String("blur");
   private static final String ЩЬЭ = new String("blur");
   private static final String ЩЬЙ = new String("Forms");
   private static final String ЩЬФ = new String("Colors");
   private static final String ЩЬЮ = new String("Scissors");
   private static final String ЩЬъ = new String("Sampler0");
   private static final String ЩЬЛ = new String("Sampler0");
   private static final float ЩЬO = 1.5F;
   private static final String ЩЬТ = new String("Forms");
   private static final String ЩЬЧ = new String("Colors");
   private static final String ЩЬв = new String("Scissors");
   private static final String ЩЬж = new String("blurPass");
   private static final String ЩЬщ = new String("temp");

   public void captureBackground() {
      TextureTarget capturedTarget = this.blurTarget.get();
      if (capturedTarget.width != this.mainRenderTarget.width || capturedTarget.height != this.mainRenderTarget.height) {
         capturedTarget.resize(this.mainRenderTarget.width, this.mainRenderTarget.height);
      }

      this.encoder
         .copyTextureToTexture(
            this.mainRenderTarget.getColorTexture(), capturedTarget.getColorTexture(), 0, 0, 0, 0, 0, this.mainRenderTarget.width, this.mainRenderTarget.height
         );
   }

   public void drawCaptured(float x, float y, float width, float height, float amount, Vector4f radii, Vector4i colors) {
      if (!this.isClipped(x, y, width, height) && !this.isTransparent(colors)) {
         TextureTarget capturedTarget = this.blurTarget.get();
         ManagedVertexBuffer vertexBuffer = ManagedVertexBuffer.shared();
         BufferBuilder vertices = vertexBuffer.begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addQuad(vertices, x, y, width, height);
         RenderPass pass = this.encoder.createRenderPass(() -> ЩЬж, this.mainRenderTarget.getColorTextureView(), Optional.empty());
         pass.bindTexture(ЩЬЛ, capturedTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         RenderSystem.bindDefaultUniforms(pass);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer formData = Std140Builder.onStack(stack, 32).putVec4(radii).putVec2(height, width).putFloat(1.5F).putFloat(amount).get();
            GpuBufferSlice scissorUniform = this.uploadScissor(new Vector4f(x, y, width, height), stack);
            GpuBufferSlice formUniform = GpuStaging.uploadUniforms(formData);
            GpuBufferSlice colorUniform = this.uploadColors(stack, colors);
            pass.setUniform(ЩЬТ, formUniform);
            pass.setUniform(ЩЬЧ, colorUniform);
            pass.setUniform(ЩЬв, scissorUniform);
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

   public GuiBlurRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(ЩЬг)
         .withVertexShader(ResourceIdentifiers.core(ЩЬЖ))
         .withFragmentShader(ResourceIdentifiers.core(ЩЬЭ))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(ЩЬЙ, UniformType.UNIFORM_BUFFER)
         .withUniform(ЩЬФ, UniformType.UNIFORM_BUFFER)
         .withUniform(ЩЬЮ, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(ЩЬъ)
         .build();
      this.blurTarget = Suppliers.memoize(() -> new TextureTarget(ЩЬщ, 1920, 1024, false, GpuFormat.RGBA8_UNORM));
      this.mainRenderTarget = MC.gameRenderer.mainRenderTarget();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }

   public void draw(float x, float y, float width, float height, float amount, Vector4f radii, Vector4i colors) {
      if (!this.isClipped(x, y, width, height) && !this.isTransparent(colors)) {
         this.captureBackground();
         this.drawCaptured(x, y, width, height, amount, radii, colors);
      }
   }
}
