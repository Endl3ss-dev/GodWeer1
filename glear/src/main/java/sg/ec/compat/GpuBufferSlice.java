package sg.ec.compat;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.buffers.GpuBufferSlice.
 */
public record GpuBufferSlice(GpuBuffer buffer, long offset, long length) {
   public GpuBufferSlice subSlice(long offset, long length) {
      return new GpuBufferSlice(this.buffer, this.offset + offset, length);
   }

   /** Порт 1.21.4: аналог GpuBufferSlice.MappedView из 26.x (glMapBufferRange). */
   public static final class MappedView implements AutoCloseable {
      private final int glId;
      private final int glTarget;
      private final java.nio.ByteBuffer data;
      private boolean closed;

      MappedView(int glId, int glTarget, java.nio.ByteBuffer data) {
         this.glId = glId;
         this.glTarget = glTarget;
         this.data = data;
      }

      public java.nio.ByteBuffer data() {
         return this.data;
      }

      @Override
      public void close() {
         if (!this.closed) {
            this.closed = true;
            org.lwjgl.opengl.GL15.glBindBuffer(this.glTarget, this.glId);
            org.lwjgl.opengl.GL30.glUnmapBuffer(this.glTarget);
            org.lwjgl.opengl.GL15.glBindBuffer(this.glTarget, 0);
         }
      }
   }

   public MappedView map(boolean read, boolean write) {
      int flags = (read ? org.lwjgl.opengl.GL30.GL_MAP_READ_BIT : 0) | (write ? org.lwjgl.opengl.GL30.GL_MAP_WRITE_BIT : 0);
      org.lwjgl.opengl.GL15.glBindBuffer(this.buffer.glTarget(), this.buffer.glId());
      long address = org.lwjgl.opengl.GL30.glMapBufferRange(this.buffer.glTarget(), this.offset, this.length, flags);
      org.lwjgl.opengl.GL15.glBindBuffer(this.buffer.glTarget(), 0);
      if (address == 0) {
         throw new IllegalStateException("glMapBufferRange failed for GpuBufferSlice");
      }
      java.nio.ByteBuffer view = org.lwjgl.system.MemoryUtil.memByteBuffer(address, (int) this.length);
      return new MappedView(this.buffer.glId(), this.buffer.glTarget(), view);
   }
}
