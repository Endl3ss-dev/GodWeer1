package sg.ec.compat;

import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.pipeline.RenderTarget;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.EnumMap;
import java.util.Map;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.system.MemoryUtil;

/**
 * Порт 1.21.4: фасад com.mojang.blaze3d.systems.RenderSystem из 26.x,
 * делегирует ванильные методы MC 1.21.4 и добавляет недостающие.
 * Не путать с настоящим com.mojang.blaze3d.systems.RenderSystem 1.21.4.
 */
public final class RenderSystem {
   private static final GpuDevice DEVICE = new GpuDevice();
   private static final SamplerCache SAMPLER_CACHE = new SamplerCache();
   private static final Map<PrimitiveTopology, AutoStorageIndexBuffer> SEQUENTIAL_BUFFERS = new EnumMap<>(PrimitiveTopology.class);
   // Glear меняет эти поля напрямую (outputColorTextureOverride = ...).
   public static GpuTextureView outputColorTextureOverride;
   public static GpuTextureView outputDepthTextureOverride;

   private static GpuBuffer projectionMatrixBuffer;
   private static GpuBuffer fogBuffer;
   private static GpuBuffer shaderLightsBuffer;
   private static GpuBuffer globalSettingsBuffer;
   private static ScissorState scissorStateForRenderTypeDraws = ScissorState.DISABLED;

   static {
      SEQUENTIAL_BUFFERS.put(PrimitiveTopology.QUADS, new AutoStorageIndexBuffer(PrimitiveTopology.QUADS, 0x100000, IndexType.INT, true));
      SEQUENTIAL_BUFFERS.put(PrimitiveTopology.TRIANGLES, new AutoStorageIndexBuffer(PrimitiveTopology.TRIANGLES, 0x100000, IndexType.INT, true));
   }

   private RenderSystem() {
   }

   public static GpuDevice getDevice() {
      return DEVICE;
   }

   public static GpuDevice tryGetDevice() {
      return DEVICE;
   }

   public static SamplerCache getSamplerCache() {
      return SAMPLER_CACHE;
   }

   public static AutoStorageIndexBuffer getSequentialBuffer(PrimitiveTopology topology) {
      return SEQUENTIAL_BUFFERS.computeIfAbsent(topology, key -> new AutoStorageIndexBuffer(topology, 0x100000, IndexType.INT, true));
   }

   public static void bindDefaultUniforms(RenderPass pass) {
      pass.bindDefaultUniforms();
   }

   public static void bindDefaultUniforms(RenderPass pass, RenderPipeline pipeline) {
      pass.bindDefaultUniforms();
   }

   public static boolean isOnRenderThread() {
      return com.mojang.blaze3d.systems.RenderSystem.isOnRenderThread();
   }

   public static void assertOnRenderThread() {
      com.mojang.blaze3d.systems.RenderSystem.assertOnRenderThread();
   }

   // --- Проекция / модельвью: делегирование в настоящий RenderSystem 1.21.4 ---

   public static Matrix4f getProjectionMatrix() {
      return com.mojang.blaze3d.systems.RenderSystem.getProjectionMatrix();
   }

   public static void setProjectionMatrix(Matrix4f matrix, ProjectionType type) {
      com.mojang.blaze3d.systems.RenderSystem.setProjectionMatrix(matrix, type);
   }

   public static void setProjectionMatrix(GpuBufferSlice slice, ProjectionType type) {
      Matrix4f matrix = readMatrix(slice);
      com.mojang.blaze3d.systems.RenderSystem.setProjectionMatrix(matrix, type);
   }

   public static ProjectionType getProjectionType() {
      return com.mojang.blaze3d.systems.RenderSystem.getProjectionType();
   }

   public static void backupProjectionMatrix() {
      com.mojang.blaze3d.systems.RenderSystem.backupProjectionMatrix();
   }

   public static void restoreProjectionMatrix() {
      com.mojang.blaze3d.systems.RenderSystem.restoreProjectionMatrix();
   }

   public static GpuBufferSlice getProjectionMatrixBuffer() {
      if (projectionMatrixBuffer == null) {
         projectionMatrixBuffer = DEVICE.createBuffer(() -> "dimasik-compat-projection", GpuBuffer.USAGE_UNIFORM, 64L);
      }
      Matrix4f projection = com.mojang.blaze3d.systems.RenderSystem.getProjectionMatrix();
      ByteBuffer data = MemoryUtil.memAlloc(64);
      data.order(ByteOrder.nativeOrder());
      if (projection != null) {
         projection.get(0, data);
      }
      data.flip();
      GL15.glBindBuffer(GL15.GL_UNIFORM_BUFFER, projectionMatrixBuffer.glId());
      GL15.glBufferSubData(GL15.GL_UNIFORM_BUFFER, 0L, data);
      GL15.glBindBuffer(GL15.GL_UNIFORM_BUFFER, 0);
      MemoryUtil.memFree(data);
      return projectionMatrixBuffer.slice();
   }

   public static Matrix4f getModelViewMatrix() {
      return com.mojang.blaze3d.systems.RenderSystem.getModelViewMatrix();
   }

   public static Matrix4f getModelViewMatrixCopy() {
      return new Matrix4f(com.mojang.blaze3d.systems.RenderSystem.getModelViewMatrix());
   }

   public static org.joml.Matrix4fStack getModelViewStack() {
      return com.mojang.blaze3d.systems.RenderSystem.getModelViewStack();
   }

   public static float[] getShaderColor() {
      return com.mojang.blaze3d.systems.RenderSystem.getShaderColor();
   }

   public static void setShaderColor(float red, float green, float blue, float alpha) {
      com.mojang.blaze3d.systems.RenderSystem.setShaderColor(red, green, blue, alpha);
   }

   // --- Туман: в 26.x getShaderFog возвращает срез uniform-буфера ---

   public static GpuBufferSlice getShaderFog() {
      if (fogBuffer == null) {
         fogBuffer = DEVICE.createBuffer(() -> "dimasik-compat-fog", GpuBuffer.USAGE_UNIFORM, 64L);
      }
      ByteBuffer data = MemoryUtil.memAlloc(32);
      data.order(ByteOrder.nativeOrder());
      data.putFloat(0, LegacyGl.fogColorR);
      data.putFloat(4, LegacyGl.fogColorG);
      data.putFloat(8, LegacyGl.fogColorB);
      data.putFloat(12, LegacyGl.fogColorA);
      data.putFloat(16, LegacyGl.fogNear);
      data.putFloat(20, LegacyGl.fogFar);
      data.putFloat(24, LegacyGl.fogWidth);
      data.flip();
      GL15.glBindBuffer(GL15.GL_UNIFORM_BUFFER, fogBuffer.glId());
      GL15.glBufferSubData(GL15.GL_UNIFORM_BUFFER, 0L, data);
      GL15.glBindBuffer(GL15.GL_UNIFORM_BUFFER, 0);
      MemoryUtil.memFree(data);
      return fogBuffer.slice(0L, 32L);
   }

   public static void setShaderFog(GpuBufferSlice slice) {
      ByteBuffer data = readBytes(slice, 32);
      if (data != null) {
         data.order(ByteOrder.nativeOrder());
         LegacyGl.fogColorR = data.getFloat(0);
         LegacyGl.fogColorG = data.getFloat(4);
         LegacyGl.fogColorB = data.getFloat(8);
         LegacyGl.fogColorA = data.getFloat(12);
         LegacyGl.fogNear = data.getFloat(16);
         LegacyGl.fogFar = data.getFloat(20);
         LegacyGl.fogWidth = data.getFloat(24);
         MemoryUtil.memFree(data);
      }
   }

   // --- Свет ---

   public static GpuBufferSlice getShaderLights() {
      if (shaderLightsBuffer == null) {
         shaderLightsBuffer = DEVICE.createBuffer(() -> "dimasik-compat-lights", GpuBuffer.USAGE_UNIFORM, 64L);
      }
      ByteBuffer data = MemoryUtil.memAlloc(32);
      data.order(ByteOrder.nativeOrder());
      data.putFloat(0, LegacyGl.light0X);
      data.putFloat(4, LegacyGl.light0Y);
      data.putFloat(8, LegacyGl.light0Z);
      data.putFloat(16, LegacyGl.light1X);
      data.putFloat(20, LegacyGl.light1Y);
      data.putFloat(24, LegacyGl.light1Z);
      data.flip();
      GL15.glBindBuffer(GL15.GL_UNIFORM_BUFFER, shaderLightsBuffer.glId());
      GL15.glBufferSubData(GL15.GL_UNIFORM_BUFFER, 0L, data);
      GL15.glBindBuffer(GL15.GL_UNIFORM_BUFFER, 0);
      MemoryUtil.memFree(data);
      return shaderLightsBuffer.slice(0L, 32L);
   }

   public static void setShaderLights(GpuBufferSlice slice) {
      ByteBuffer data = readBytes(slice, 32);
      if (data != null) {
         data.order(ByteOrder.nativeOrder());
         LegacyGl.light0X = data.getFloat(0);
         LegacyGl.light0Y = data.getFloat(4);
         LegacyGl.light0Z = data.getFloat(8);
         LegacyGl.light1X = data.getFloat(16);
         LegacyGl.light1Y = data.getFloat(20);
         LegacyGl.light1Z = data.getFloat(24);
         MemoryUtil.memFree(data);
      }
   }

   public static void setShaderLights(Vector3f light0, Vector3f light1) {
      if (light0 != null) {
         LegacyGl.light0X = light0.x;
         LegacyGl.light0Y = light0.y;
         LegacyGl.light0Z = light0.z;
      }
      if (light1 != null) {
         LegacyGl.light1X = light1.x;
         LegacyGl.light1Y = light1.y;
         LegacyGl.light1Z = light1.z;
      }
   }

   // --- Глобальные настройки (GameTime) ---

   public static GpuBuffer getGlobalSettingsUniform() {
      if (globalSettingsBuffer == null) {
         globalSettingsBuffer = DEVICE.createBuffer(() -> "dimasik-compat-globals", GpuBuffer.USAGE_UNIFORM, 16L);
      }
      return globalSettingsBuffer;
   }

   public static void setGlobalSettingsUniform(GpuBuffer buffer) {
      LegacyGl.globalSettingsOverride = buffer;
   }

   public static void setShaderTexture(int unit, int glTextureId) {
      com.mojang.blaze3d.systems.RenderSystem.setShaderTexture(unit, glTextureId);
   }

   // --- Scissor для ванильных RenderType-отрисовок ---

   public static void enableScissorForRenderTypeDraws(int x, int y, int width, int height) {
      scissorStateForRenderTypeDraws = new ScissorState(true, x, y, width, height);
      GL11.glEnable(GL11.GL_SCISSOR_TEST);
      GL11.glScissor(x, y, width, height);
   }

   public static void disableScissorForRenderTypeDraws() {
      scissorStateForRenderTypeDraws = ScissorState.DISABLED;
      GL11.glDisable(GL11.GL_SCISSOR_TEST);
   }

   public static ScissorState getScissorStateForRenderTypeDraws() {
      return scissorStateForRenderTypeDraws;
   }

   // --- Хелперы по RenderTarget ---

   public static GpuTextureView getColorTextureView(RenderTarget target) {
      if (outputColorTextureOverride != null) {
         return outputColorTextureOverride;
      }
      return GpuTextureView.ofRenderTargetColor(target);
   }

   public static GpuTextureView getDepthTextureView(RenderTarget target) {
      if (outputDepthTextureOverride != null) {
         return outputDepthTextureOverride;
      }
      return GpuTextureView.ofRenderTargetDepth(target);
   }

   public static GpuTexture getColorTexture(RenderTarget target) {
      return GpuTexture.wrapExisting(target.getColorTextureId(), GpuFormat.RGBA8_UNORM, target.width, target.height);
   }

   public static GpuTexture getDepthTexture(RenderTarget target) {
      return GpuTexture.wrapExisting(target.getDepthTextureId(), GpuFormat.DEPTH24_STENCIL8, target.width, target.height);
   }

   private static Matrix4f readMatrix(GpuBufferSlice slice) {
      FloatBuffer floats = MemoryUtil.memAllocFloat(16);
      GL15.glBindBuffer(slice.buffer().glTarget(), slice.buffer().glId());
      GL15.glGetBufferSubData(slice.buffer().glTarget(), slice.offset(), floats);
      GL15.glBindBuffer(slice.buffer().glTarget(), 0);
      Matrix4f matrix = new Matrix4f();
      floats.flip();
      matrix.set(floats);
      MemoryUtil.memFree(floats);
      return matrix;
   }

   private static ByteBuffer readBytes(GpuBufferSlice slice, int length) {
      if (slice == null || slice.buffer() == null) {
         return null;
      }
      ByteBuffer data = MemoryUtil.memAlloc(length);
      data.order(ByteOrder.nativeOrder());
      GL15.glBindBuffer(slice.buffer().glTarget(), slice.buffer().glId());
      GL15.glGetBufferSubData(slice.buffer().glTarget(), slice.offset(), data);
      GL15.glBindBuffer(slice.buffer().glTarget(), 0);
      data.limit(length);
      data.position(0);
      return data;
   }
}
