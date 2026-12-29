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
import sg.ec.compat.ShaderSource;
import sg.ec.compat.UniformType;
import sg.ec.compat.CommandEncoder;
import sg.ec.compat.RenderPass;
import sg.ec.compat.RenderSystem;
import sg.ec.compat.FilterMode;
import sg.ec.compat.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.ResourceLocation;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.lwjgl.system.MemoryStack;

public class GuiTextureRenderer implements GuiRenderSupport, MinecraftAccess {
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private static final String Щбм = new String("dimasik/texture");
   private static final String Щбь = new String("texture");
   private static final String Щби = new String("texture");
   private static final String Щбе = new String("Forms");
   private static final String ЩбМ = new String("Colors");
   private static final String Щбч = new String("Scissors");
   private static final String Щбп = new String("Sampler0");
   private static final String ЩбЫ = new String("Sampler0");
   private static final float Щб诶 = 1.5F;
   private static final String ЩбБ = new String("Forms");
   private static final String Щб西 = new String("Colors");
   private static final String ЩбК = new String("Scissors");
   private static final float Щб弟 = -1.0F;
   private static final String ЩбО = new String("texturePass");

   public GuiTextureRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(Щбм)
         .withVertexShader(ResourceIdentifiers.core(Щбь))
         .withFragmentShader(ResourceIdentifiers.core(Щби))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX, PrimitiveTopology.QUADS)
         .withUniform(Щбе, UniformType.UNIFORM_BUFFER)
         .withUniform(ЩбМ, UniformType.UNIFORM_BUFFER)
         .withUniform(Щбч, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(Щбп)
         .build();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }

   public void addTexturedQuad(BufferBuilder builder, float x, float y, float width, float height, Vector4f uvRect) {
      float clipWidth = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() * width;
      float clipHeight = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() * height;
      float clipLeft = -1.0F + x * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth();
      float clipBottom = 1.0F - y * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() - clipHeight;
      builder.addVertex(GuiRenderContext.getMatrix(), clipLeft, clipBottom, 0.0F).setUv(uvRect.x, uvRect.y + uvRect.w);
      builder.addVertex(GuiRenderContext.getMatrix(), clipLeft + clipWidth, clipBottom, 0.0F).setUv(uvRect.x + uvRect.z, uvRect.y + uvRect.w);
      builder.addVertex(GuiRenderContext.getMatrix(), clipLeft + clipWidth, clipBottom + clipHeight, 0.0F).setUv(uvRect.x + uvRect.z, uvRect.y);
      builder.addVertex(GuiRenderContext.getMatrix(), clipLeft, clipBottom + clipHeight, 0.0F).setUv(uvRect.x, uvRect.y);
   }

   public void draw(float x, float y, float width, float height, Vector4f radii, Vector4f uvRect, Vector4i colors, ResourceLocation id, FilterMode filter) {
      if (!this.isClipped(x, y, width, height) && !this.isTransparent(colors)) {
         ManagedVertexBuffer vertexBuffer = ManagedVertexBuffer.shared();
         BufferBuilder vertices = vertexBuffer.begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX);
         this.addTexturedQuad(vertices, x, y, width, height, uvRect);
         AbstractTexture texture = EncryptedTextureCache.get(id);
         RenderPass pass = this.encoder.createRenderPass(() -> ЩбО, sg.ec.compat.RenderSystem.getColorTextureView(MC.gameRenderer.mainRenderTarget()), Optional.empty());
         RenderSystem.bindDefaultUniforms(pass);
         pass.bindTexture(ЩбЫ, texture.getTextureView(), filter != null ? RenderSystem.getSamplerCache().getClampToEdge(filter) : texture.getSampler());
         MemoryStack stack = MemoryStack.stackPush();

         try {
            float edgeSoftness = 1.5F;
            if (radii.x == 0.0F && radii.y == 0.0F && radii.z == 0.0F && radii.w == 0.0F) {
               edgeSoftness = 0.0F;
            }

            ByteBuffer formData = Std140Builder.onStack(stack, 32).putVec4(radii).putVec2(height, width).putFloat(edgeSoftness).get();
            GpuBufferSlice scissorUniform = this.uploadScissor(new Vector4f(x, y, width, height), stack);
            GpuBufferSlice formUniform = GpuStaging.uploadUniforms(formData);
            GpuBufferSlice colorUniform = this.uploadColors(stack, colors);
            pass.setUniform(ЩбБ, formUniform);
            pass.setUniform(Щб西, colorUniform);
            pass.setUniform(ЩбК, scissorUniform);
         } catch (Throwable var21) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var20) {
                  var21.addSuppressed(var20);
               }
            }

            throw var21;
         }

         if (stack != null) {
            stack.close();
         }

         this.drawMesh(vertices, pass, this.pipeline);
      }
   }

   public void draw(float x, float y, float width, float height, Vector4f radii, Vector4f uvRect, Vector4i colors, ResourceLocation id) {
      this.draw(x, y, width, height, radii, uvRect, colors, id, null);
   }

   public void precompile(ShaderSource shaderSource) {
      RenderSystem.getDevice().precompilePipeline(this.pipeline, shaderSource);
   }
}
