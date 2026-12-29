package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.BufferBuilder;
import sg.ec.compat.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.VertexFormat;

public final class ManagedVertexBuffer implements AutoCloseable {
   private final ByteBufferBuilder buffer;

   @Override
   public void close() {
      this.buffer.close();
   }

   public void clear() {
      this.buffer.clear();
   }

   public ManagedVertexBuffer(int initialCapacity) {
      this.buffer = new ByteBufferBuilder(initialCapacity);
   }

   public static ManagedVertexBuffer shared() {
      return ManagedVertexBuffer.SharedHolder.INSTANCE;
   }

   public BufferBuilder begin(PrimitiveTopology topology, VertexFormat format) {
      return new BufferBuilder(this.buffer, topology, format);
   }

   private static final class SharedHolder {
      private static final int сЬя = 786432;
      private static final ManagedVertexBuffer INSTANCE = new ManagedVertexBuffer(786432);
   }
}
