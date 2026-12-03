package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.VertexFormat;

public class CustomVertexBuffer implements AutoCloseable {
   private final ByteBufferBuilder buffer;

   public CustomVertexBuffer(int initialCapacity) {
      this.buffer = new ByteBufferBuilder(initialCapacity);
   }

   public static CustomVertexBuffer shared() {
      return CustomVertexBuffer.SharedHolder.INSTANCE;
   }

   @Override
   public void close() throws Exception {
      this.buffer.close();
   }

   public CustomVertexBuilder begin(PrimitiveTopology topology, VertexFormat format) {
      return new CustomVertexBuilder(this.buffer, topology, format);
   }

   private static final class SharedHolder {
      private static final int сЯА = 786432;
      private static final CustomVertexBuffer INSTANCE = new CustomVertexBuffer(786432);
   }
}
