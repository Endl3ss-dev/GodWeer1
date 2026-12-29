package sg.ec.compat;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.item.ItemStackRenderState;

/**
 * Порт 1.21.4: надстройка над настоящим ItemStackRenderState 1.21.4.
 * updateForTopItem/resolver, isEmpty(), usesBlockLight() наследуются;
 * добавляются 26.x-методы, которыми пользуются BatchedItemAtlas/StandaloneItemRenderer.
 */
public class TrackingItemStackRenderState extends ItemStackRenderState {
   public Object getModelIdentity() {
      try {
         java.lang.reflect.Field modelField = this.firstLayer().getClass().getDeclaredField("model");
         modelField.setAccessible(true);
         Object model = modelField.get(this.firstLayer());
         return model != null ? model : this;
      } catch (Throwable ignored) {
         return this;
      }
   }

   public boolean isAnimated() {
      return false;
   }

   public net.minecraft.world.phys.AABB getModelBoundingBox() {
      return new net.minecraft.world.phys.AABB(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
   }

   public void submit(PoseStack poseStack, MultiBufferSource source, int light, int overlay, int seed) {
      this.render(poseStack, source, light, overlay);
   }
}
