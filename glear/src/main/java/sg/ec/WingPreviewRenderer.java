package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;

public final class WingPreviewRenderer extends CachedPreviewRenderer<WingPreviewState> {
   private final Map<WingModel, BoundsVertexConsumer> boundsByModel = new WeakHashMap<>();
   private static final float НЛЫ = 0.5F;
   private static final float НЛ诶 = 0.96F;
   private static final float НЛБ = 0.96F;
   private static final float НЛ西 = 24.0F;
   private static final float НЛК = 200.0F;
   private static final float НЛ弟 = 24.0F;
   private static final float НЛО = 200.0F;
   private static final int НЛВ = 15728880;
   private static final String НЛЬ = new String("wing preview");
   private static final int НЛУ = 15728880;

   public WingPreviewRenderer() {
      super(false);
   }

   private WingPreviewRenderer(boolean previewInstance) {
      super(previewInstance);
   }

   @Override
   protected CachedPreviewRenderer<WingPreviewState> createPreview() {
      return new WingPreviewRenderer(true);
   }

   private BoundsVertexConsumer measure(WingType type) {
      BoundsVertexConsumer var2 = new BoundsVertexConsumer();
      PoseStack var3 = new PoseStack();
      BoundsVertexConsumer.orient(var3, 24.0F, 200.0F, false);
      WingAnimator var4 = type.createAnimator();
      var4.rest();

      for (int var5 = 0; var5 < 17; var5++) {
         type.getModel().render(var4, 1.0F, var3, var2, 15728880, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);

         for (int var6 = 0; var6 < 8; var6++) {
            var4.tick();
         }
      }

      return var2;
   }

   protected Object previewKey(WingPreviewState state) {
      return state.wings().getFirst().type();
   }

   protected float getTranslateY(int var1, int var2) {
      return 0.0F;
   }

   public Class<WingPreviewState> getRenderStateClass() {
      return WingPreviewState.class;
   }

   protected String getTextureLabel() {
      return НЛЬ;
   }

   protected void renderToTexture(WingPreviewState state, PoseStack matrices, SubmitNodeCollector collector) {
      Minecraft.getInstance().gameRenderer.lighting().setupFor(Entry.ENTITY_IN_UI);
      float var4 = (float)(state.x1() - state.x0()) * 0.5F;

      for (WingPreviewState.Entry var6 : state.wings()) {
         WingType var7 = var6.type();
         matrices.pushPose();
         this.boundsByModel
            .computeIfAbsent(var7.getModel(), var2x -> this.measure(var7))
            .fit(matrices, var6.x() - var4, var6.y(), var6.width() * 0.96F, var6.height() * 0.96F);
         BoundsVertexConsumer.orient(matrices, 24.0F, 200.0F, false);
         collector.submitCustomGeometry(matrices, RenderTypes.entityTranslucent(var7.getTexture()), (var2x, var3x) -> {
            PoseStack var4x = new PoseStack();
            var4x.last().set(var2x);
            var7.getModel().render(var6.animator(), var6.delta(), var4x, var3x, 15728880, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, var6.alpha());
         });
         matrices.popPose();
      }
   }
}
