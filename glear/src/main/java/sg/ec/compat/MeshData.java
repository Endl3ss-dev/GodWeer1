package sg.ec.compat;

import com.mojang.blaze3d.vertex.VertexFormat;
import java.nio.ByteBuffer;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4-смысле com.mojang.blaze3d.vertex.MeshData
 * для compat BufferBuilder (DrawState с конструктором и аксессорами 26.x).
 */
public final class MeshData implements AutoCloseable {
   private final ByteBufferBuilder.Result vertexResult;
   private final ByteBuffer vertexBuffer;
   private final DrawState drawState;

   public MeshData(ByteBuffer vertexBuffer, DrawState drawState) {
      this.vertexResult = null;
      this.vertexBuffer = vertexBuffer;
      this.drawState = drawState;
   }

   public MeshData(ByteBufferBuilder.Result vertexResult, DrawState drawState) {
      this.vertexResult = vertexResult;
      this.vertexBuffer = vertexResult == null ? ByteBuffer.allocate(0) : vertexResult.byteBuffer();
      this.drawState = drawState;
   }

   public ByteBuffer vertexBuffer() {
      return this.vertexBuffer;
   }

   /** В compat-пути индексный буфер не строится; возвращается null. */
   public ByteBuffer indexBuffer() {
      return null;
   }

   public DrawState drawState() {
      return this.drawState;
   }

   @Override
   public void close() {
      if (this.vertexResult != null) {
         this.vertexResult.close();
      }
   }

   public record DrawState(VertexFormat format, int vertexCount, int indexCount, PrimitiveTopology primitiveTopology, IndexType indexType) {
      public PrimitiveTopology mode() {
         return this.primitiveTopology;
      }

      public PrimitiveTopology topology() {
         return this.primitiveTopology;
      }
   }
}
