package sg.ec.compat;

import java.nio.ByteBuffer;
import java.util.function.Supplier;
import org.lwjgl.opengl.GL15;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.systems.GpuDevice.
 */
public final class GpuDevice {
   public record Limits() {
      public int minUniformOffsetAlignment() {
         return 256;
      }
   }

   public record DeviceInfo(Limits limits) {
   }

   private final DeviceInfo deviceInfo = new DeviceInfo(new Limits());

   GpuDevice() {
   }

   public CommandEncoder createCommandEncoder() {
      return new CommandEncoder();
   }

   public GpuBuffer createBuffer(Supplier<String> label, int usage, long size) {
      int glId = GL15.glGenBuffers();
      int target = glTarget(usage);
      GL15.glBindBuffer(target, glId);
      GL15.glBufferData(target, size, GL15.GL_STATIC_DRAW);
      GL15.glBindBuffer(target, 0);
      return new GpuBuffer(glId, usage, size);
   }

   public GpuBuffer createBuffer(Supplier<String> label, int usage, ByteBuffer initialData) {
      int glId = GL15.glGenBuffers();
      int target = glTarget(usage);
      GL15.glBindBuffer(target, glId);
      ByteBuffer data = initialData.duplicate();
      GL15.glBufferData(target, data, GL15.GL_STATIC_DRAW);
      GL15.glBindBuffer(target, 0);
      return new GpuBuffer(glId, usage, data.remaining());
   }

   public GpuTexture createTexture(Supplier<String> label, int usage, GpuFormat format, int width, int height, int depthOrLayers, int mipLevels) {
      return GpuTexture.createNew(format, width, height, depthOrLayers, mipLevels, usage);
   }

   public GpuTexture createTexture(String label, int usage, GpuFormat format, int width, int height, int depthOrLayers, int mipLevels) {
      return GpuTexture.createNew(format, width, height, depthOrLayers, mipLevels, usage);
   }

   public GpuTextureView createTextureView(GpuTexture texture) {
      return texture.getColorTextureView();
   }

   public void precompilePipeline(RenderPipeline pipeline, ShaderSource shaderSource) {
      if (shaderSource != null) {
         LegacyGl.setShaderSource(shaderSource);
      }
      LegacyGl.precompile(pipeline);
   }

   public DeviceInfo getDeviceInfo() {
      return this.deviceInfo;
   }

   static int glTarget(int usage) {
      if ((usage & GpuBuffer.USAGE_UNIFORM) != 0) {
         return GL15.GL_UNIFORM_BUFFER;
      } else if ((usage & GpuBuffer.USAGE_INDEX) != 0) {
         return GL15.GL_ELEMENT_ARRAY_BUFFER;
      } else {
         return GL15.GL_ARRAY_BUFFER;
      }
   }
}
