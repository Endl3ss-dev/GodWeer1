package sg.ec.compat;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.resources.ResourceLocation;

/**
 * Порт 1.21.4: в 1.21.4 BlockModelRenderState отсутствует.
 * Рабочий вариант для SharedBlockModelRenderer: держит список квадов модели и
 * submitting'ит их одним entity-translucent типом поверх атласа блоков.
 */
public class BlockModelRenderState {
   public final List<BakedQuad> quads = new ArrayList<>();
   public int blockLightCoords;

   public void clear() {
      this.quads.clear();
   }

   public void submit(PoseStack pose, SubmitNodeCollector collector, int light, int overlay, int seed) {
      if (this.quads.isEmpty()) {
         return;
      }
      RenderType type = RenderTypes.entityCutoutNoCull(ResourceLocation.fromNamespaceAndPath("minecraft", "textures/atlas/blocks.png"));
      collector.submitCustomGeometry(pose, type, (quadPose, consumer) -> {
         for (BakedQuad quad : this.quads) {
            consumer.putBulkData(quadPose, quad, 1.0F, 1.0F, 1.0F, 1.0F);
         }
      });
   }
}
