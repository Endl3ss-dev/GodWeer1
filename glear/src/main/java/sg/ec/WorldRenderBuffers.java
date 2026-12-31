package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.StagedVertexBuffer.Draw;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;

public interface WorldRenderBuffers {
   VertexConsumer getBuffer(RenderType var1);

   static WorldRenderBuffers.Buffer shared() {
      return WorldRenderBuffers.SharedHolder.INSTANCE;
   }

   public static final class Buffer implements AutoCloseable, WorldRenderBuffers {
      private final StagedVertexBuffer stagedBuffer = new StagedVertexBuffer(() -> ЕЬ必, 786432);
      private final List<Draw> draws = new ArrayList<>();
      private final List<PreparedRenderType> preparedTypes = new ArrayList<>();
      private RenderType currentType;
      private Draw currentDraw;
      private static final int INITIAL_CAPACITY = 786432;
      private static final String ЕЬ必 = new String("Dimasik geometry");

      @Override
      public VertexConsumer getBuffer(RenderType renderType) {
         if (this.currentType != renderType || this.currentDraw == null || !renderType.canConsolidateConsecutiveGeometry()) {
            this.currentType = renderType;
            this.currentDraw = this.stagedBuffer
               .appendDraw(
                  renderType.format(), renderType.primitiveTopology(), renderType.sortOnUpload() ? RenderSystem.getProjectionType().vertexSorting() : null
               );
            this.draws.add(this.currentDraw);
            this.preparedTypes.add(renderType.prepare());
         }

         return this.stagedBuffer.getVertexBuilder(this.currentDraw);
      }

      public void flush() {
         if (!this.draws.isEmpty()) {
            try {
               this.stagedBuffer.upload();

               for (int drawIndex = 0; drawIndex < this.draws.size(); drawIndex++) {
                  ExecuteInfo executeInfo = this.stagedBuffer.getExecuteInfo(this.draws.get(drawIndex));
                  if (executeInfo != null) {
                     this.preparedTypes.get(drawIndex).drawFromBuffer(executeInfo);
                  }
               }
            } finally {
               this.stagedBuffer.endDraw();
               this.draws.clear();
               this.preparedTypes.clear();
               this.currentType = null;
               this.currentDraw = null;
            }
         }
      }

      public void endFrame() {
         this.flush();
         this.stagedBuffer.endFrame();
      }

      public void flush(RenderType renderType) {
         this.flush();
      }

      @Override
      public void close() {
         this.stagedBuffer.close();
         this.draws.clear();
         this.preparedTypes.clear();
         this.currentType = null;
         this.currentDraw = null;
      }
   }

   public static final class SharedHolder {
      private static final WorldRenderBuffers.Buffer INSTANCE = new WorldRenderBuffers.Buffer();
   }
}
