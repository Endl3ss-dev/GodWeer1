package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.nio.ByteBuffer;
import net.minecraft.client.Minecraft;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.lwjgl.system.MemoryStack;

public interface GuiRenderSupport {
   default Vector4f getScissorRect(Vector4f bounds) {
      float left = bounds.x;
      float top = bounds.y;
      float right = bounds.x + bounds.z;
      float bottom = bounds.y + bounds.w;
      Vector4f scissor = GuiRenderContext.getScissor();
      float scissorLeft = scissor.x;
      float scissorTop = scissor.y;
      float scissorRight = scissor.x + scissor.z;
      float scissorBottom = scissor.y + scissor.w;
      float intersectionLeft = Math.max(left, scissorLeft);
      float intersectionTop = Math.max(top, scissorTop);
      float intersectionRight = Math.min(right, scissorRight);
      float intersectionBottom = Math.min(bottom, scissorBottom);
      float u = bounds.z != 0.0F ? (intersectionLeft - left) / bounds.z : 0.0F;
      float v = bounds.w != 0.0F ? (intersectionTop - top) / bounds.w : 0.0F;
      float uSize = bounds.z != 0.0F ? (intersectionRight - intersectionLeft) / bounds.z : 0.0F;
      float vSize = bounds.w != 0.0F ? (intersectionBottom - intersectionTop) / bounds.w : 0.0F;
      v = 1.0F - (v + vSize);
      return new Vector4f(v, u, vSize, uSize);
   }

   default boolean isClipped(float x, float y, float width, float height) {
      if (!GuiRenderContext.isScissorEnabled()) {
         return false;
      } else {
         float scissorX = GuiRenderContext.getScissor().x;
         float scissorY = GuiRenderContext.getScissor().y;
         float scissorHeight = GuiRenderContext.getScissor().w;
         float scissorWidth = GuiRenderContext.getScissor().z;
         boolean intersectsVertically = y + height > scissorY && y < scissorY + scissorHeight;
         boolean intersectsHorizontally = x + width > scissorX && x < scissorX + scissorWidth;
         return !intersectsVertically || !intersectsHorizontally;
      }
   }

   default void drawMesh(BufferBuilder builder, RenderPass renderPass, RenderPipeline pipeline) {
      RenderPass var4 = renderPass;

      try {
         MeshData mesh = builder.build();

         try {
            if (mesh != null) {
               DrawState drawState = mesh.drawState();
               int indexCount = drawState.indexCount();
               AutoStorageIndexBuffer indices = RenderSystem.getSequentialBuffer(drawState.primitiveTopology());
               GpuBuffer indexBuffer = indices.getBuffer(indexCount);
               IndexType indexType = indices.type();
               GpuBufferSlice vertices = GpuStaging.uploadVertices(mesh.vertexBuffer(), drawState.format().getVertexSize());
               renderPass.setPipeline(pipeline);
               renderPass.setVertexBuffer(0, vertices);
               renderPass.setIndexBuffer(indexBuffer, indexType);
               renderPass.drawIndexed(indexCount, 1, 0, 0, 0);
            }
         } catch (Throwable var14) {
            if (mesh != null) {
               try {
                  mesh.close();
               } catch (Throwable var13) {
                  var14.addSuppressed(var13);
               }
            }

            throw var14;
         }

         if (mesh != null) {
            mesh.close();
         }
      } catch (Throwable var15) {
         if (renderPass != null) {
            try {
               var4.close();
            } catch (Throwable var12) {
               var15.addSuppressed(var12);
            }
         }

         throw var15;
      }

      if (renderPass != null) {
         renderPass.close();
      }
   }

   default boolean isTransparent(Vector4i colors) {
      Vector4f firstColor = ColorUtils.normalizedArgb(colors.x);
      Vector4f secondColor = ColorUtils.normalizedArgb(colors.y);
      Vector4f thirdColor = ColorUtils.normalizedArgb(colors.z);
      Vector4f fourthColor = ColorUtils.normalizedArgb(colors.w);
      firstColor.w = firstColor.w * (GuiRenderContext.getOpacity() / 255.0F);
      secondColor.w = secondColor.w * (GuiRenderContext.getOpacity() / 255.0F);
      thirdColor.w = thirdColor.w * (GuiRenderContext.getOpacity() / 255.0F);
      fourthColor.w = fourthColor.w * (GuiRenderContext.getOpacity() / 255.0F);
      return firstColor.w == 0.0F && secondColor.w == 0.0F && thirdColor.w == 0.0F && fourthColor.w == 0.0F;
   }

   default GpuBufferSlice uploadColors(MemoryStack stack, Vector4i colors) {
      Vector4f firstColor = ColorUtils.normalizedArgb(colors.x);
      Vector4f secondColor = ColorUtils.normalizedArgb(colors.y);
      Vector4f thirdColor = ColorUtils.normalizedArgb(colors.z);
      Vector4f fourthColor = ColorUtils.normalizedArgb(colors.w);
      firstColor.w = firstColor.w * (GuiRenderContext.getOpacity() / 255.0F);
      secondColor.w = secondColor.w * (GuiRenderContext.getOpacity() / 255.0F);
      thirdColor.w = thirdColor.w * (GuiRenderContext.getOpacity() / 255.0F);
      fourthColor.w = fourthColor.w * (GuiRenderContext.getOpacity() / 255.0F);
      ByteBuffer uniforms = Std140Builder.onStack(stack, 64).putVec4(firstColor).putVec4(secondColor).putVec4(thirdColor).putVec4(fourthColor).get();
      return GpuStaging.uploadUniforms(uniforms);
   }

   default GpuBufferSlice uploadScissor(Vector4f bounds, MemoryStack stack) {
      float left = bounds.x;
      float top = bounds.y;
      float right = bounds.x + bounds.z;
      float bottom = bounds.y + bounds.w;
      Vector4f scissor = GuiRenderContext.getScissor();
      float scissorLeft = scissor.x;
      float scissorTop = scissor.y;
      float scissorRight = scissor.x + scissor.z;
      float scissorBottom = scissor.y + scissor.w;
      float intersectionLeft = Math.max(left, scissorLeft);
      float intersectionTop = Math.max(top, scissorTop);
      float intersectionRight = Math.min(right, scissorRight);
      float intersectionBottom = Math.min(bottom, scissorBottom);
      float u = bounds.z != 0.0F ? (intersectionLeft - left) / bounds.z : 0.0F;
      float v = bounds.w != 0.0F ? (intersectionTop - top) / bounds.w : 0.0F;
      float uSize = bounds.z != 0.0F ? (intersectionRight - intersectionLeft) / bounds.z : 0.0F;
      float vSize = bounds.w != 0.0F ? (intersectionBottom - intersectionTop) / bounds.w : 0.0F;
      v = 1.0F - (v + vSize);
      ByteBuffer uniforms = Std140Builder.onStack(stack, 32)
         .putVec4(new Vector4f(v, u, vSize, uSize))
         .putFloat(GuiRenderContext.isScissorEnabled() ? 1.0F : 0.0F)
         .putFloat(GuiRenderContext.getVerticalFade().x)
         .putFloat(GuiRenderContext.getVerticalFade().y)
         .putFloat(GuiRenderContext.getVerticalFade().z)
         .get();
      return GpuStaging.uploadUniforms(uniforms);
   }

   default void addQuad(BufferBuilder builder, float x, float y, float width, float height) {
      float clipWidth = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() * width;
      float clipHeight = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() * height;
      float clipX = -1.0F + x * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth();
      float clipY = 1.0F - y * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() - clipHeight;
      builder.addVertex(GuiRenderContext.getMatrix(), clipX, clipY, 0.0F);
      builder.addVertex(GuiRenderContext.getMatrix(), clipX + clipWidth, clipY, 0.0F);
      builder.addVertex(GuiRenderContext.getMatrix(), clipX + clipWidth, clipY + clipHeight, 0.0F);
      builder.addVertex(GuiRenderContext.getMatrix(), clipX, clipY + clipHeight, 0.0F);
   }
}
