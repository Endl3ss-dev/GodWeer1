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

public class GuiRectRenderer implements MinecraftAccess, GuiRenderSupport {
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private static final String Нл弟 = new String("dimasik/rect");
   private static final String НлО = new String("rect");
   private static final String НлВ = new String("rect");
   private static final String НлЬ = new String("AllInOne");
   private static final float НлУ = 1.5F;
   private static final float Нлб = 255.0F;
   private static final float НлС = 255.0F;
   private static final float Нлд = 255.0F;
   private static final float НлИ = 255.0F;
   private static final String Нл9 = new String("AllInOne");
   private static final String Нлк = new String("rectPass");

   public void draw(float x, float y, float width, float height, Vector4f radii, Vector4i colors) {
      if (!this.isClipped(x, y, width, height) && !this.isTransparent(colors)) {
         ManagedVertexBuffer vertexBuffer = ManagedVertexBuffer.shared();
         BufferBuilder vertices = vertexBuffer.begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         this.addQuad(vertices, x, y, width, height);
         RenderPass pass = this.encoder.createRenderPass(() -> Нлк, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(pass);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            float edgeSoftness = 1.5F;
            if (radii.x == 0.0F && radii.y == 0.0F && radii.z == 0.0F && radii.w == 0.0F) {
               edgeSoftness = 0.0F;
            }

            Vector4f firstColor = ColorUtils.normalizedArgb(colors.x);
            Vector4f secondColor = ColorUtils.normalizedArgb(colors.y);
            Vector4f thirdColor = ColorUtils.normalizedArgb(colors.z);
            Vector4f fourthColor = ColorUtils.normalizedArgb(colors.w);
            firstColor.w = firstColor.w * (GuiRenderContext.getOpacity() / 255.0F);
            secondColor.w = secondColor.w * (GuiRenderContext.getOpacity() / 255.0F);
            thirdColor.w = thirdColor.w * (GuiRenderContext.getOpacity() / 255.0F);
            fourthColor.w = fourthColor.w * (GuiRenderContext.getOpacity() / 255.0F);
            ByteBuffer uniformData = Std140Builder.onStack(stack, 128)
               .putVec4(radii)
               .putVec2(height, width)
               .putFloat(edgeSoftness)
               .putVec4(firstColor)
               .putVec4(secondColor)
               .putVec4(thirdColor)
               .putVec4(fourthColor)
               .putVec4(this.getScissorRect(new Vector4f(x, y, width, height)))
               .putFloat(GuiRenderContext.isScissorEnabled() ? 1.0F : 0.0F)
               .putFloat(GuiRenderContext.getVerticalFade().x)
               .putFloat(GuiRenderContext.getVerticalFade().y)
               .putFloat(GuiRenderContext.getVerticalFade().z)
               .get();
            GpuBufferSlice uniformSlice = GpuStaging.uploadUniforms(uniformData);
            pass.setUniform(Нл9, uniformSlice);
         } catch (Throwable var19) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var18) {
                  var19.addSuppressed(var18);
               }
            }

            throw var19;
         }

         if (stack != null) {
            stack.close();
         }

         this.drawMesh(vertices, pass, this.pipeline);
      }
   }

   public GuiRectRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(Нл弟)
         .withVertexShader(ResourceIdentifiers.core(НлО))
         .withFragmentShader(ResourceIdentifiers.core(НлВ))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(НлЬ, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
   }

   public void precompile(ShaderSource shaderSource) {
      RenderSystem.getDevice().precompilePipeline(this.pipeline, shaderSource);
   }
}
