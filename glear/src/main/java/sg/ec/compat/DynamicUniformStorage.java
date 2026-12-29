package sg.ec.compat;

import java.nio.ByteBuffer;
import org.lwjgl.system.MemoryUtil;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 DynamicUniformStorage.
 * Кольцевой uniform-буфер поверх compat GpuBuffer; writeUniform пишет данные условия
 * (DynamicUniform.write) в текущий слот и возвращает срез.
 */
public class DynamicUniformStorage<T extends DynamicUniformStorage.DynamicUniform> implements AutoCloseable {
   public interface DynamicUniform {
      void write(ByteBuffer buffer);
   }

   private static final int SLOTS = 1024;

   private final GpuBuffer buffer;
   private final int stride;
   private int cursor;

   public DynamicUniformStorage(String label, int size, int alignment) {
      int align = Math.max(16, alignment);
      this.stride = (size + align - 1) / align * align;
      this.buffer = RenderSystem.getDevice().createBuffer(() -> label, GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, (long) this.stride * SLOTS);
   }

   public GpuBufferSlice writeUniform(T uniform) {
      ByteBuffer data = MemoryUtil.memAlloc(this.stride);
      try {
         uniform.write(data);
         data.flip();
         long offset = (long) this.cursor * this.stride;
         GpuBufferSlice slice = this.buffer.slice(offset, this.stride);
         RenderSystem.getDevice().createCommandEncoder().writeToBuffer(slice, data);
         this.cursor = (this.cursor + 1) % SLOTS;
         return slice;
      } finally {
         MemoryUtil.memFree(data);
      }
   }

   public void endFrame() {
      this.cursor = 0;
   }

   @Override
   public void close() {
      this.buffer.close();
   }
}
