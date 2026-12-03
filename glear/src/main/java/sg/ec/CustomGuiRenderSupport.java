package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import net.minecraft.client.Minecraft;
import org.joml.Vector4f;

public interface CustomGuiRenderSupport {
   default Vector4f toClipRect(float x, float y, float width, float height) {
      float var5 = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() * width;
      float sx = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() * height;
      float sxx = -1.0F + x * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth();
      float sxxx = 1.0F - y * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() - sx;
      return new Vector4f(sxx, sxxx, var5, sx);
   }

   default void drawMesh(CustomVertexBuilder builder, RenderPipeline pipeline, RenderPass renderPass) {
      RenderPass var4 = renderPass;

      try {
         MeshData var5 = builder.build();

         try {
            if (var5 != null) {
               DrawState var6 = var5.drawState();
               int var7 = var6.indexCount();
               AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
               GpuBuffer var9 = var8.getBuffer(var7);
               IndexType var10 = var8.type();
               GpuBufferSlice var11 = GpuStaging.uploadVertices(var5.vertexBuffer(), var6.format().getVertexSize());
               renderPass.setPipeline(pipeline);
               renderPass.setVertexBuffer(0, var11);
               renderPass.setIndexBuffer(var9, var10);
               renderPass.drawIndexed(var7, 1, 0, 0, 0);
            }
         } catch (Throwable var14) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var13) {
                  var14.addSuppressed(var13);
               }
            }

            throw var14;
         }

         if (var5 != null) {
            var5.close();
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

   default Vector4f getScissorBounds(Vector4f bounds) {
      float var2 = bounds.x;
      float var3 = bounds.y;
      float var4 = bounds.x + bounds.z;
      float var5 = bounds.y + bounds.w;
      Vector4f var6 = CustomGuiRenderContext.getScissor();
      if (var6.x == -1.0F) {
         return var6;
      } else {
         float var7 = var6.x;
         float var8 = var6.y;
         float var9 = var6.x + var6.z;
         float var10 = var6.y + var6.w;
         float var11 = Math.max(var2, var7);
         float var12 = Math.max(var3, var8);
         float var13 = Math.min(var4, var9);
         float var14 = Math.min(var5, var10);
         float var15 = bounds.z != 0.0F ? (var11 - var2) / bounds.z : 0.0F;
         float var16 = bounds.w != 0.0F ? (var12 - var3) / bounds.w : 0.0F;
         float var17 = bounds.z != 0.0F ? (var13 - var11) / bounds.z : 0.0F;
         float var18 = bounds.w != 0.0F ? (var14 - var12) / bounds.w : 0.0F;
         return new Vector4f(1.0F - var16 - var18, var15, 1.0F - var16, var15 + var17);
      }
   }
}
