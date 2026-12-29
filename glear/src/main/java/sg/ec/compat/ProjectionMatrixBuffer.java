package sg.ec.compat;

import java.nio.ByteBuffer;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

/** Порт 1.21.4: замена отсутствующего в 1.21.4 ProjectionMatrixBuffer (uniform-буфер матрицы 64 байта). */
public class ProjectionMatrixBuffer implements AutoCloseable {
   private final GpuBuffer buffer;

   public ProjectionMatrixBuffer(String label) {
      this.buffer = RenderSystem.getDevice().createBuffer(() -> label, GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, 64L);
   }

   public GpuBufferSlice getBuffer(Projection projection) {
      return this.getBuffer(projection.getMatrix());
   }

   public GpuBufferSlice getBuffer(Matrix4f matrix) {
      ByteBuffer data = MemoryUtil.memAllocFloat(16);
      try {
         matrix.get(data);
         data.flip();
         GpuBufferSlice slice = this.buffer.slice();
         RenderSystem.getDevice().createCommandEncoder().writeToBuffer(slice, data);
         return slice;
      } finally {
         MemoryUtil.memFree(data);
      }
   }

   @Override
   public void close() {
      this.buffer.close();
   }
}
