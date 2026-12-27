package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;

public final class HatPreviewRenderer extends CachedPreviewRenderer<HatPreviewState> {
   private final Map<CosmeticModel, HatPreviewRenderer.AnimationBounds> animatedBoundsCache = new WeakHashMap<>();
   private static final float Нlх = 0.5F;
   private static final int Нl必 = 15728880;
   private static final float НlП = -0.5F;
   private static final float Нlф = 180.0F;
   private static final float Нlл = 0.5F;
   private static final float НlД = 0.51F;
   private static final float НlШ = 0.5F;
   private static final float НlР = 16.0F;
   private static final int Нlз = 15728880;
   private static final int Нlр = 15728880;
   private static final String НlГ = new String("hat preview");
   private static final int Нlт = 15728880;
   private static final int НlА = 15728880;

   private void attachmentTransform(PoseStack matrices, CosmeticPreviewStyle style) {
      CosmeticDefinition var3 = style.attachment();
      if (var3 == null || var3.model().absolutePivots || var3.category() == CosmeticCategory.HATS) {
         if (var3 != null && var3.model().absolutePivots) {
            matrices.mulPose(Axis.ZP.rotationDegrees(180.0F));
            matrices.scale(var3.scale(), var3.scale(), var3.scale());
            matrices.translate(var3.x() + 0.5F, var3.y() + 0.51F, var3.z() + 0.5F);
         } else {
            matrices.translate(0.0F, -0.5F, 0.0F);
         }
      }
   }

   public Class<HatPreviewState> getRenderStateClass() {
      return HatPreviewState.class;
   }

   protected String getTextureLabel() {
      return НlГ;
   }

   @Override
   protected CachedPreviewRenderer<HatPreviewState> createPreview() {
      return new HatPreviewRenderer(true);
   }

   private void renderDressed(HatPreviewState.Entry entry, PoseStack matrices, SubmitNodeCollector collector, float halfViewportWidth) {
      CosmeticPreviewStyle var5 = entry.style();
      BoundsVertexConsumer var6 = new BoundsVertexConsumer();
      PoseStack var7 = new PoseStack();
      BoundsVertexConsumer.orient(var7, var5.pitch(), var5.yaw(), false);
      PreviewMannequinRenderer.render(var7, var6, 1.0F);
      var7.pushPose();
      this.attachmentTransform(var7, var5);
      CosmeticModelRenderer.render(var7, var6, entry.hat().model(), 15728880, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
      var7.popPose();
      var6.fit(matrices, entry.x() - halfViewportWidth, entry.y(), entry.width() * var5.zoom(), entry.height() * var5.zoom());
      BoundsVertexConsumer.orient(matrices, var5.pitch(), var5.yaw(), false);
      PreviewMannequinRenderer.submit(matrices, collector, entry.alpha());
      this.attachmentTransform(matrices, var5);
      collector.submitCustomGeometry(
         matrices,
         RenderTypes.entityTranslucent(entry.hat().texture()),
         (var2x, var3x) -> {
            PoseStack var4x = new PoseStack();
            var4x.last().set(var2x);
            var5.options().applyTransform(var4x);
            CosmeticModelRenderer.render(
               var4x,
               var3x,
               entry.hat().model(),
               entry.animation(),
               entry.time(),
               15728880,
               OverlayTexture.NO_OVERLAY,
               var5.options().getRed(),
               var5.options().getGreen(),
               var5.options().getBlue(),
               entry.alpha()
            );
         }
      );
   }

   public HatPreviewRenderer() {
      super(false);
   }

   protected Object previewKey(HatPreviewState state) {
      return state.hats().getFirst().hat().texture();
   }

   protected float getTranslateY(int var1, int var2) {
      return 0.0F;
   }

   private HatPreviewRenderer(boolean previewInstance) {
      super(previewInstance);
   }

   protected void renderToTexture(HatPreviewState state, PoseStack matrices, SubmitNodeCollector collector) {
      Minecraft.getInstance().gameRenderer.lighting().setupFor(Entry.ENTITY_IN_UI);
      float var4 = (float)(state.x1() - state.x0()) * 0.5F;

      for (HatPreviewState.Entry var6 : state.hats()) {
         HatDefinition var7 = var6.hat();
         matrices.pushPose();
         CosmeticPreviewStyle var8 = var6.style();
         if (var8.mannequin()) {
            this.renderDressed(var6, matrices, collector, var4);
            matrices.popPose();
         } else {
            this.measure(var7.model(), var6.pet(), var6.legacyYDown(), var6.animation(), var8)
               .fit(matrices, var6.x() - var4, var6.y(), var6.width() * var8.zoom(), var6.height() * var8.zoom());
            BoundsVertexConsumer.orient(matrices, var8.pitch(), var8.yaw(), var7.model().absolutePivots, var6.legacyYDown());
            collector.submitCustomGeometry(
               matrices,
               RenderTypes.entityTranslucent(var7.texture()),
               (var3x, var4x) -> {
                  PoseStack var5 = new PoseStack();
                  var5.last().set(var3x);
                  var8.options().applyTransform(var5);
                  CosmeticModelRenderer.render(
                     var5,
                     var4x,
                     var7.model(),
                     var6.animation(),
                     var6.time(),
                     15728880,
                     OverlayTexture.NO_OVERLAY,
                     var8.options().getRed(),
                     var8.options().getGreen(),
                     var8.options().getBlue(),
                     var6.alpha()
                  );
               }
            );
            matrices.popPose();
         }
      }
   }

   private BoundsVertexConsumer measure(CosmeticModel model, boolean pet, boolean legacyYDown, CosmeticAnimationClip animation, CosmeticPreviewStyle style) {
      if (animation != null) {
         animation = animation.getTargetClip();
      }

      if (animation == null) {
         BoundsVertexConsumer var10 = new BoundsVertexConsumer();
         PoseStack var11 = new PoseStack();
         BoundsVertexConsumer.orient(var11, style.pitch(), style.yaw(), model.absolutePivots, legacyYDown);
         CosmeticModelRenderer.render(var11, var10, model, 15728880, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
         return var10;
      } else {
         HatPreviewRenderer.AnimationBounds var6 = this.animatedBoundsCache.get(model);
         if (var6 != null && var6.pitch() == style.pitch() && var6.yaw() == style.yaw() && var6.animation() == animation) {
            return var6.bounds();
         } else {
            BoundsVertexConsumer var7 = new BoundsVertexConsumer();
            PoseStack var8 = new PoseStack();
            BoundsVertexConsumer.orient(var8, style.pitch(), style.yaw(), model.absolutePivots, legacyYDown);

            for (int var9 = 0; var9 < 16; var9++) {
               CosmeticModelRenderer.render(
                  var8, var7, model, animation, animation.getLength() * (float)var9 / 16.0F, 15728880, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F
               );
            }

            this.animatedBoundsCache.put(model, new HatPreviewRenderer.AnimationBounds(style.pitch(), style.yaw(), animation, var7));
            return var7;
         }
      }
   }

   private static record AnimationBounds(float pitch, float yaw, CosmeticAnimationClip animation, BoundsVertexConsumer bounds) {
   }
}
