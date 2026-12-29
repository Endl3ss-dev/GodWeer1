package sg.ec.compat;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.function.BiConsumer;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.client.renderer.SubmitNodeCollector.
 * В glear используется в основном submitCustomGeometry.
 */
public interface SubmitNodeCollector {
   void submitCustomGeometry(PoseStack poseStack, RenderType renderType, BiConsumer<PoseStack.Pose, VertexConsumer> geometry);

   default void order(int order) {
   }

   default void submitShadow(PoseStack poseStack, float radius, net.minecraft.client.renderer.texture.TextureAtlasSprite sprite, float alpha) {
   }

   void flush();
}
