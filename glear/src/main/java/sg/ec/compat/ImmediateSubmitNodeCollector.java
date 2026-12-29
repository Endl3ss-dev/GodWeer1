package sg.ec.compat;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

/**
 * Порт 1.21.4: немедленная реализация SubmitNodeCollector.
 * submitCustomGeometry исполняет геометрию сразу в StagedVertexBuffer,
 * flush() рисует накопленное через PreparedRenderType (main-таргет / output-override'ы).
 */
public final class ImmediateSubmitNodeCollector implements SubmitNodeCollector {
   private record Entry(PreparedRenderType prepared, StagedVertexBuffer.Draw draw) {
   }

   private final StagedVertexBuffer staged = new StagedVertexBuffer(() -> "dimasik-compat-submit", 786432);
   private final List<Entry> entries = new ArrayList<>();

   @Override
   public void submitCustomGeometry(PoseStack poseStack, RenderType renderType, BiConsumer<PoseStack.Pose, VertexConsumer> geometry) {
      StagedVertexBuffer.Draw draw = this.staged.appendDraw(renderType.format(), renderType.primitiveTopology());
      VertexConsumer vertices = this.staged.getVertexBuilder(draw);
      geometry.accept(poseStack.last(), vertices);
      this.entries.add(new Entry(renderType.prepare(), draw));
   }

   @Override
   public void flush() {
      if (this.entries.isEmpty()) {
         return;
      }
      try {
         this.staged.upload();
         for (Entry entry : this.entries) {
            entry.prepared().drawFromBuffer(this.staged.getExecuteInfo(entry.draw()));
         }
      } finally {
         this.entries.clear();
         this.staged.endFrame();
      }
   }
}
