package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;

public final class BackpackPreviewRenderer extends CachedPreviewRenderer<BackpackPreviewState> {
   private BoundsVertexConsumer measuredBounds;
   private static final float НЛо = 0.5F;
   private static final float НЛЪ = 15.0F;
   private static final float НЛй = 25.0F;
   private static final float НЛЯ = 0.18F;
   private static final float НЛЦ = 180.0F;
   private static final float НЛ4 = 0.8F;
   private static final float НЛя = 0.8F;
   private static final float НЛ5 = 0.8F;
   private static final float НЛэ = 15.0F;
   private static final float НЛ2 = 25.0F;
   private static final float НЛ6 = 0.18F;
   private static final float НЛ8 = 180.0F;
   private static final float НЛю = 0.8F;
   private static final float НЛм = 0.8F;
   private static final float НЛь = 0.8F;
   private static final int НЛи = 15728880;
   private static final int НЛе = 15728880;
   private static final String НЛМ = new String("backpack preview");
   private static final int НЛч = 15728880;
   private static final int НЛп = 15728880;

   public BackpackPreviewRenderer() {
      super(false);
   }

   private BoundsVertexConsumer measure(BackpackVariant variant) {
      BoundsVertexConsumer var2 = new BoundsVertexConsumer();
      PoseStack var3 = new PoseStack();
      BoundsVertexConsumer.orient(var3, 15.0F, 25.0F, false);
      PreviewMannequinRenderer.render(var3, var2, 1.0F);
      var3.translate(0.0F, 0.0F, 0.18F);
      var3.mulPose(Axis.YP.rotationDegrees(180.0F));
      var3.scale(0.8F, 0.8F, 0.8F);
      BackpackModel.renderBase(var3, var2, 15728880, OverlayTexture.NO_OVERLAY, variant, 1.0F);
      BackpackModel.renderOverlay(var3, var2, 15728880, OverlayTexture.NO_OVERLAY, 1.0F);
      return var2;
   }

   protected Object previewKey(BackpackPreviewState state) {
      return state.previews().getFirst().variant();
   }

   protected float getTranslateY(int var1, int var2) {
      return 0.0F;
   }

   public Class<BackpackPreviewState> getRenderStateClass() {
      return BackpackPreviewState.class;
   }

   protected void renderToTexture(BackpackPreviewState state, PoseStack matrices, SubmitNodeCollector collector) {
      Minecraft.getInstance().gameRenderer.lighting().setupFor(Entry.ENTITY_IN_UI);
      float var4 = (float)(state.x1() - state.x0()) * 0.5F;

      for (BackpackPreviewState.Entry var6 : state.previews()) {
         matrices.pushPose();
         if (this.measuredBounds == null) {
            this.measuredBounds = this.measure(var6.variant());
         }

         this.measuredBounds.fit(matrices, var6.x() - var4, var6.y(), var6.width(), var6.height());
         BoundsVertexConsumer.orient(matrices, 15.0F, 25.0F, false);
         PreviewMannequinRenderer.submit(matrices, collector, var6.alpha());
         matrices.translate(0.0F, 0.0F, 0.18F);
         matrices.mulPose(Axis.YP.rotationDegrees(180.0F));
         matrices.scale(0.8F, 0.8F, 0.8F);
         collector.submitCustomGeometry(matrices, RenderTypes.entityTranslucent(BackpackModel.BASE_TEXTURE), (var1x, var2x) -> {
            PoseStack var3x = new PoseStack();
            var3x.last().set(var1x);
            BackpackModel.renderBase(var3x, var2x, 15728880, OverlayTexture.NO_OVERLAY, var6.variant(), var6.alpha());
         });
         collector.submitCustomGeometry(matrices, RenderTypes.entityTranslucent(BackpackModel.OVERLAY_TEXTURE), (var1x, var2x) -> {
            PoseStack var3x = new PoseStack();
            var3x.last().set(var1x);
            BackpackModel.renderOverlay(var3x, var2x, 15728880, OverlayTexture.NO_OVERLAY, var6.alpha());
         });
         matrices.popPose();
      }
   }

   private BackpackPreviewRenderer(boolean previewInstance) {
      super(previewInstance);
   }

   protected String getTextureLabel() {
      return НЛМ;
   }

   @Override
   protected CachedPreviewRenderer<BackpackPreviewState> createPreview() {
      return new BackpackPreviewRenderer(true);
   }
}
