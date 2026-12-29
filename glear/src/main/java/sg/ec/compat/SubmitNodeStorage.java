package sg.ec.compat;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 SubmitNodeStorage.
 * Реализует MultiBufferSource 1.21.4 (буферы на настоящий RenderType) и compat
 * SubmitNodeCollector (для WingOutlineQueue). flushInternal сначала сбрасывает
 * immediate-коллектор, затем строит MeshData по типам и рисует настоящим
 * RenderType.draw в FBO из output-override'ов (или текущий main FBO).
 */
public class SubmitNodeStorage extends MultiBufferSource implements SubmitNodeCollector {
   private final Map<RenderType, BufferBuilder> buffers = new LinkedHashMap<>();
   private final com.mojang.blaze3d.vertex.ByteBufferBuilder byteBuffer = new com.mojang.blaze3d.vertex.ByteBufferBuilder(1 << 20);
   private ImmediateSubmitNodeCollector immediate;

   @Override
   public VertexConsumer getBuffer(RenderType renderType) {
      return this.buffers.computeIfAbsent(renderType, type -> new BufferBuilder(this.byteBuffer, type.format(), type.mode()));
   }

   @Override
   public void submitCustomGeometry(PoseStack poseStack, sg.ec.compat.RenderType renderType, BiConsumer<PoseStack.Pose, VertexConsumer> geometry) {
      if (this.immediate == null) {
         this.immediate = new ImmediateSubmitNodeCollector();
      }
      this.immediate.submitCustomGeometry(poseStack, renderType, geometry);
   }

   @Override
   public void flush() {
      FeatureRenderDispatcher.renderAllFeatures(this);
   }

   void flushInternal() {
      if (this.immediate != null) {
         this.immediate.flush();
         this.immediate = null;
      }
      if (this.buffers.isEmpty()) {
         return;
      }
      List<Map.Entry<RenderType, com.mojang.blaze3d.vertex.MeshData>> built = new ArrayList<>();
      for (Map.Entry<RenderType, BufferBuilder> entry : this.buffers.entrySet()) {
         com.mojang.blaze3d.vertex.MeshData mesh = entry.getValue().build();
         if (mesh != null) {
            built.add(Map.entry(entry.getKey(), mesh));
         }
      }
      this.buffers.clear();
      GpuTextureView colorView = RenderSystem.outputColorTextureOverride;
      GpuTextureView depthView = RenderSystem.outputDepthTextureOverride;
      int previousFbo = GL11.glGetInteger(GL30.GL_FRAMEBUFFER_BINDING);
      int[] viewport = new int[4];
      GL11.glGetIntegerv(GL11.GL_VIEWPORT, viewport);
      boolean rebound = false;
      try {
         if (colorView != null) {
            int fbo = LegacyGl.fboFor(colorView, depthView);
            GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
            GL11.glViewport(0, 0, colorView.width(), colorView.height());
            rebound = true;
         }
         for (Map.Entry<RenderType, com.mojang.blaze3d.vertex.MeshData> entry : built) {
            entry.getKey().draw(entry.getValue());
         }
      } finally {
         for (Map.Entry<RenderType, com.mojang.blaze3d.vertex.MeshData> entry : built) {
            entry.getValue().close();
         }
         this.byteBuffer.clear();
         if (rebound) {
            GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, previousFbo);
            GL11.glViewport(viewport[0], viewport[1], viewport[2], viewport[3]);
         }
      }
   }
}
