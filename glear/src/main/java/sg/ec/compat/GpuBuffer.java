package sg.ec.compat;

import org.lwjgl.opengl.GL15;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.buffers.GpuBuffer.
 * Тонкая обёртка над GL-буфером. Флаги usage повторяют биты blaze3d 26.x.
 */
public final class GpuBuffer implements AutoCloseable {
   public static final int USAGE_MAP_READ = 1;
   public static final int USAGE_MAP_WRITE = 2;
   public static final int USAGE_COPY_DST = 4;
   public static final int USAGE_COPY_SRC = 8;
   public static final int USAGE_INDEX = 16;
   public static final int USAGE_VERTEX = 32;
   public static final int USAGE_UNIFORM = 128;
   public static final int USAGE_INDIRECT = 64;

   private final int glId;
   private final int usage;
   private final long size;
   private boolean closed;

   GpuBuffer(int glId, int usage, long size) {
      this.glId = glId;
      this.usage = usage;
      this.size = size;
   }

   public int glId() {
      return this.glId;
   }

   public int usage() {
      return this.usage;
   }

   public long size() {
      return this.size;
   }

   public boolean isClosed() {
      return this.closed;
   }

   public GpuBufferSlice slice() {
      return new GpuBufferSlice(this, 0L, this.size);
   }

   public GpuBufferSlice slice(long offset, long length) {
      return new GpuBufferSlice(this, offset, length);
   }

   public int glTarget() {
      if ((this.usage & USAGE_UNIFORM) != 0) {
         return GL15.GL_UNIFORM_BUFFER;
      } else if ((this.usage & USAGE_INDEX) != 0) {
         return GL15.GL_ELEMENT_ARRAY_BUFFER;
      } else {
         return GL15.GL_ARRAY_BUFFER;
      }
   }

   @Override
   public void close() {
      if (!this.closed) {
         this.closed = true;
         if (this.glId != 0) {
            GL15.glDeleteBuffers(this.glId);
         }
      }
   }
}
