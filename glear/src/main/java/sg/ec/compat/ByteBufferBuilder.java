package sg.ec.compat;

import java.nio.ByteBuffer;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4-смысле com.mojang.blaze3d.vertex.ByteBufferBuilder
 * для compat BufferBuilder. Делегирует реальному ByteBufferBuilder 1.21.4
 * (reserve/build/clear с указателями), т.к. sg.ec.CustomVertexBuilder пишет через reserve().
 */
public final class ByteBufferBuilder implements AutoCloseable {
   private final com.mojang.blaze3d.vertex.ByteBufferBuilder delegate;
   private int reservedBytes;

   public ByteBufferBuilder() {
      this(1024);
   }

   public ByteBufferBuilder(int initialCapacity) {
      this.delegate = new com.mojang.blaze3d.vertex.ByteBufferBuilder(Math.max(16, initialCapacity));
      this.reservedBytes = 0;
   }

   /** Аналог exactlySized из 26.x: буфер ровно под ожидаемый объём. */
   public static ByteBufferBuilder exactlySized(int bytes) {
      return new ByteBufferBuilder(bytes);
   }

   public long reserve(int bytes) {
      this.reservedBytes += bytes;
      return this.delegate.reserve(bytes);
   }

   public long reserve(long bytes) {
      return this.reserve((int) bytes);
   }

   public void ensureCapacity(int bytes) {
      this.delegate.ensureCapacity(bytes);
   }

   public Result build() {
      com.mojang.blaze3d.vertex.ByteBufferBuilder.Result result = this.delegate.build();
      this.reservedBytes = 0;
      return result == null ? null : new Result(result);
   }

   public void clear() {
      this.reservedBytes = 0;
      this.delegate.clear();
   }

   public void discard() {
      this.reservedBytes = 0;
      this.delegate.discard();
   }

   public int size() {
      return this.reservedBytes;
   }

   @Override
   public void close() {
      this.delegate.close();
   }

   public static final class Result implements AutoCloseable {
      private final com.mojang.blaze3d.vertex.ByteBufferBuilder.Result delegate;

      Result(com.mojang.blaze3d.vertex.ByteBufferBuilder.Result delegate) {
         this.delegate = delegate;
      }

      public ByteBuffer byteBuffer() {
         return this.delegate.byteBuffer();
      }

      @Override
      public void close() {
         this.delegate.close();
      }
   }
}
