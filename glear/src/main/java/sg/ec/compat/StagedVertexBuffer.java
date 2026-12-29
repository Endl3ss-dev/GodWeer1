package sg.ec.compat;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexSorting;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.client.renderer.StagedVertexBuffer.
 * Каждый Draw пишет в свой compat ByteBufferBuilder; upload() создаёт GpuBuffer'ы.
 */
public final class StagedVertexBuffer implements AutoCloseable {
   public static final class Draw {
      private final VertexFormat format;
      private final PrimitiveTopology topology;
      private final VertexSorting sorting;
      private final ByteBufferBuilder byteBuffer;
      private final BufferBuilder builder;
      private MeshData mesh;
      private MeshData.DrawState drawState;
      private GpuBuffer vertexBuffer;

      private Draw(VertexFormat format, PrimitiveTopology topology, VertexSorting sorting) {
         this.format = format;
         this.topology = topology;
         this.sorting = sorting;
         this.byteBuffer = new ByteBufferBuilder(4096);
         this.builder = new BufferBuilder(this.byteBuffer, topology, format);
      }

      public VertexFormat format() {
         return this.format;
      }

      public PrimitiveTopology topology() {
         return this.topology;
      }

      public VertexSorting sorting() {
         return this.sorting;
      }
   }

   public record ExecuteInfo(GpuBuffer vertexBuffer, GpuBuffer indexBuffer, IndexType indexType, int indexCount, int baseVertex, int firstIndex, MeshData.DrawState drawState) {
   }

   private final Supplier<String> label;
   private final int capacity;
   private final List<Draw> draws = new ArrayList<>();

   public StagedVertexBuffer(Supplier<String> label, int capacity) {
      this.label = label;
      this.capacity = capacity;
   }

   public Draw appendDraw(VertexFormat format, PrimitiveTopology topology) {
      return this.appendDraw(format, topology, null);
   }

   public Draw appendDraw(VertexFormat format, PrimitiveTopology topology, VertexSorting sorting) {
      Draw draw = new Draw(format, topology, sorting);
      this.draws.add(draw);
      return draw;
   }

   public VertexConsumer getVertexBuilder(Draw draw) {
      return draw.builder;
   }

   public void upload() {
      for (Draw draw : this.draws) {
         if (draw.mesh == null) {
            draw.mesh = draw.builder.build();
            if (draw.mesh != null) {
               draw.vertexBuffer = RenderSystem.getDevice().createBuffer(this.label, GpuBuffer.USAGE_VERTEX, draw.mesh.vertexBuffer());
               // Данные уже в GpuBuffer; MeshData можно закрывать.
               draw.mesh.close();
            }
         }
      }
   }

   public ExecuteInfo getExecuteInfo(Draw draw) {
      if (draw == null || draw.vertexBuffer == null) {
         return null;
      }
      MeshData.DrawState drawState = new MeshData.DrawState(draw.format, draw.builder.vertexCount(), draw.topology.indexCount(draw.builder.vertexCount()), draw.topology, IndexType.INT);
      AutoStorageIndexBuffer indices = RenderSystem.getSequentialBuffer(draw.topology);
      GpuBuffer indexBuffer = indices.getBuffer(drawState.indexCount());
      return new ExecuteInfo(draw.vertexBuffer, indexBuffer, indices.type(), drawState.indexCount(), 0, 0, drawState);
   }

   public void endDraw() {
      this.closeAll();
   }

   public void endFrame() {
      this.closeAll();
   }

   @Override
   public void close() {
      this.closeAll();
   }

   private void closeAll() {
      for (Draw draw : this.draws) {
         if (draw.vertexBuffer != null) {
            draw.vertexBuffer.close();
            draw.vertexBuffer = null;
         }
         draw.byteBuffer.close();
      }
      this.draws.clear();
   }

   /** Текущий main-таргет Minecraft (1.21.4) для compat-отрисовки. */
   static com.mojang.blaze3d.pipeline.RenderTarget mainTarget() {
      return Minecraft.getInstance().getMainRenderTarget();
   }
}
