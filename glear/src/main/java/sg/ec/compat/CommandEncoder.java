package sg.ec.compat;

import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.function.Supplier;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL43;
import org.lwjgl.system.MemoryUtil;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.systems.CommandEncoder.
 */
public final class CommandEncoder {
   CommandEncoder() {
   }

   public RenderPass createRenderPass(Supplier<String> label, GpuTextureView colorTarget, Optional<GpuTextureView> depthTarget) {
      return new RenderPass(label, colorTarget, depthTarget.orElse(null));
   }

   public RenderPass createRenderPass(Supplier<String> label, GpuTextureView colorTarget) {
      return new RenderPass(label, colorTarget, null);
   }

   // 26.x перегрузка с явной depthView и clearDepth: в 1.21.4 depth-очистка — отдельная операция.
   public RenderPass createRenderPass(Supplier<String> label, GpuTextureView colorTarget, Optional<?> colorClear, GpuTextureView depthTarget, java.util.OptionalDouble clearDepth) {
      return new RenderPass(label, colorTarget, depthTarget);
   }

   public void writeToBuffer(GpuBufferSlice slice, ByteBuffer data) {
      GpuBuffer buffer = slice.buffer();
      GL15.glBindBuffer(buffer.glTarget(), buffer.glId());
      ByteBuffer copy = data.duplicate();
      GL15.glBufferSubData(buffer.glTarget(), slice.offset(), copy);
      GL15.glBindBuffer(buffer.glTarget(), 0);
   }

   public TransientMemory transientMemory() {
      return new TransientMemory();
   }

   public void submit() {
      // GL immediate mode: нечего делать.
   }

   public void clearColorTexture(GpuTexture texture, org.joml.Vector4f color) {
      clearColorTexture(texture, color, null);
   }

   public void clearColorTexture(GpuTexture texture, org.joml.Vector4f color, Object unused) {
      int fbo = LegacyGl.fboFor(texture.getColorTextureView(), null);
      int prevFbo = GL11.glGetInteger(GL30.GL_FRAMEBUFFER_BINDING);
      int[] prevViewport = new int[4];
      GL11.glGetIntegerv(GL11.GL_VIEWPORT, prevViewport);
      GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
      GL11.glViewport(0, 0, texture.getWidth(0), texture.getHeight(0));
      java.nio.FloatBuffer clearColor = MemoryUtil.memAllocFloat(4);
      clearColor.put(0, color.x).put(1, color.y).put(2, color.z).put(3, color.w).flip();
      GL30.glClearBufferfv(GL30.GL_COLOR, 0, clearColor);
      MemoryUtil.memFree(clearColor);
      GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, prevFbo);
      GL11.glViewport(prevViewport[0], prevViewport[1], prevViewport[2], prevViewport[3]);
   }

   public void clearColorAndDepthTextures(GpuTexture colorTexture, org.joml.Vector4f color, GpuTexture depthTexture, double depth) {
      clearColorAndDepthTextures(colorTexture, color, depthTexture, depth, 0, 0, colorTexture.getWidth(0), colorTexture.getHeight(0));
   }

   public void clearColorAndDepthTextures(GpuTexture colorTexture, org.joml.Vector4f color, GpuTexture depthTexture, double depth, int x, int y, int width, int height) {
      GpuTextureView depthView = depthTexture != null ? depthTexture.getDepthTextureView() : null;
      int fbo = LegacyGl.fboFor(colorTexture.getColorTextureView(), depthView);
      int prevFbo = GL11.glGetInteger(GL30.GL_FRAMEBUFFER_BINDING);
      int[] prevViewport = new int[4];
      GL11.glGetIntegerv(GL11.GL_VIEWPORT, prevViewport);
      boolean prevScissor = GL11.glGetBoolean(GL11.GL_SCISSOR_TEST);
      int[] prevScissorBox = new int[4];
      GL11.glGetIntegerv(GL11.GL_SCISSOR_BOX, prevScissorBox);
      GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
      GL11.glViewport(0, 0, colorTexture.getWidth(0), colorTexture.getHeight(0));
      int regionHeight = colorTexture.getHeight(0);
      GL11.glEnable(GL11.GL_SCISSOR_TEST);
      GL11.glScissor(x, regionHeight - y - height, width, height);
      java.nio.FloatBuffer clearColor = MemoryUtil.memAllocFloat(4);
      clearColor.put(0, color.x).put(1, color.y).put(2, color.z).put(3, color.w).flip();
      GL30.glClearBufferfv(GL30.GL_COLOR, 0, clearColor);
      MemoryUtil.memFree(clearColor);
      if (depthTexture != null) {
         java.nio.FloatBuffer clearDepth = MemoryUtil.memAllocFloat(1);
         clearDepth.put(0, (float) depth).flip();
         GL30.glClearBufferfv(GL30.GL_DEPTH, 0, clearDepth);
         MemoryUtil.memFree(clearDepth);
      }
      if (!prevScissor) {
         GL11.glDisable(GL11.GL_SCISSOR_TEST);
      } else {
         GL11.glScissor(prevScissorBox[0], prevScissorBox[1], prevScissorBox[2], prevScissorBox[3]);
      }
      GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, prevFbo);
      GL11.glViewport(prevViewport[0], prevViewport[1], prevViewport[2], prevViewport[3]);
   }

   public void copyTextureToBuffer(GpuTexture source, GpuBuffer destination, long offset, Runnable onComplete) {
      int fbo = LegacyGl.fboFor(source.getColorTextureView(), null);
      int previousFbo = GL11.glGetInteger(GL30.GL_FRAMEBUFFER_BINDING);
      int[] viewport = new int[4];
      GL11.glGetIntegerv(GL11.GL_VIEWPORT, viewport);
      GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, fbo);
      GL11.glViewport(0, 0, source.getWidth(0), source.getHeight(0));
      GL15.glBindBuffer(GL30.GL_PIXEL_PACK_BUFFER, destination.glId());
      GL11.glPixelStorei(GL11.GL_PACK_ROW_LENGTH, 0);
      GL11.glPixelStorei(GL11.GL_PACK_SKIP_PIXELS, 0);
      GL11.glPixelStorei(GL11.GL_PACK_SKIP_ROWS, 0);
      GL11.glReadPixels(0, 0, source.getWidth(0), source.getHeight(0), GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, offset);
      GL15.glBindBuffer(GL30.GL_PIXEL_PACK_BUFFER, 0);
      GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, previousFbo);
      GL11.glViewport(viewport[0], viewport[1], viewport[2], viewport[3]);
      if (onComplete != null) {
         onComplete.run();
      }
   }

   public void copyTextureToTexture(GpuTexture source, GpuTexture destination, int mipLevel, int srcX, int srcY, int dstX, int dstY, int width, int height) {
      try {
         GL43.glCopyImageSubData(
             source.glId(), GL11.GL_TEXTURE_2D, mipLevel, srcX, srcY, 0,
             destination.glId(), GL11.GL_TEXTURE_2D, mipLevel, dstX, dstY, 0,
             width, height, 1);
      } catch (Throwable ignored) {
         // GL 4.3 недоступен на части платформ — копирование пропускается.
      }
   }

   public static final class TransientMemory {
      TransientMemory() {
      }

      public GpuBufferSlice uploadStaging(ByteBuffer data, long alignment, int usage) {
         ByteBuffer copy = data.duplicate();
         int size = copy.remaining();
         int glId = GL15.glGenBuffers();
         int target = GpuDevice.glTarget(usage);
         GL15.glBindBuffer(target, glId);
         GL15.glBufferData(target, copy, GL15.GL_STATIC_DRAW);
         GL15.glBindBuffer(target, 0);
         return new GpuBufferSlice(new GpuBuffer(glId, usage, size), 0L, size);
      }

      public GpuBufferSlice uploadStaging(ByteBuffer data, long alignment, int usage, long size, long stride) {
         ByteBuffer copy = data.duplicate();
         int bytes = (int) Math.min(size, copy.remaining());
         int glId = GL15.glGenBuffers();
         int target = GpuDevice.glTarget(usage);
         GL15.glBindBuffer(target, glId);
         ByteBuffer sliced = copy.duplicate();
         sliced.limit(bytes);
         GL15.glBufferData(target, sliced, GL15.GL_STATIC_DRAW);
         GL15.glBindBuffer(target, 0);
         return new GpuBufferSlice(new GpuBuffer(glId, usage, bytes), 0L, bytes);
      }

      public GpuBufferSlice uploadGpu(GpuBufferSlice source) {
         return source;
      }
   }
}
