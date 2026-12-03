package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.player.Player;

public final class PlayerHeadCosmeticRenderLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
   private static final float MIN_HAT_VISIBILITY = 0.01F;
   private static final float MIN_MASK_VISIBILITY = 0.01F;
   private static final float MIN_MASK_RENDER_PROGRESS = 0.01F;
   private static final float MIN_HAT_RENDER_PROGRESS = 0.01F;
   private static final double HAT_Y_OFFSET = -0.5;
   private static final double HAT_SCALE_PIVOT_Y = 0.25;
   private static final float HAT_SCALE_X = 1.005F;
   private static final float HAT_SCALE_Y = 1.005F;
   private static final float HAT_SCALE_Z = 1.005F;
   private static final double HAT_INVERSE_PIVOT_Y = -0.25;

   public PlayerHeadCosmeticRenderLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
      super(parent);
   }

   public void submit(PoseStack poseStack, SubmitNodeCollector collector, int packedLight, AvatarRenderState state, float limbSwing, float limbSwingAmount) {
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.level != null
         && !state.isInvisible
         && minecraft.level.getEntity(state.id) instanceof Player player
         && this.shouldRenderFor(player, minecraft)) {
         boolean remoteSelection = CosmeticSettings.hasRemoteSelection(player);
         String remoteHat = CosmeticSettings.getRemoteBuiltinVariant(player, CosmeticCategory.HATS);
         String remoteMask = CosmeticSettings.getRemoteBuiltinVariant(player, CosmeticCategory.MASKS);
         float hatProgress = remoteSelection ? (remoteHat == null ? 0.0F : 1.0F) : CosmeticSettings.getHatProgress();
         float maskProgress = remoteSelection ? (remoteMask == null ? 0.0F : 1.0F) : CosmeticSettings.getMaskProgress();
         if (!(hatProgress < 0.01F) || !(maskProgress < 0.01F)) {
            Object previousOwner = ModelBendingRenderer.pushOwnerForPart(((PlayerModel)this.getParentModel()).root());
            poseStack.pushPose();

            try {
               ((PlayerModel)this.getParentModel()).head.translateAndRotate(poseStack);
               if (maskProgress >= 0.01F && (remoteSelection || !CosmeticSettings.isCatalogSelection(CosmeticCategory.MASKS))) {
                  MaskVariant maskVariant;
                  try {
                     maskVariant = remoteMask == null ? CosmeticSettings.getMaskVariant() : MaskVariant.valueOf(remoteMask);
                  } catch (IllegalArgumentException var20) {
                     maskVariant = null;
                  }

                  if (maskVariant != null) {
                     collector.submitCustomGeometry(poseStack, RenderTypes.entityCutout(maskVariant.getTexture()), (maskPose, maskVertices) -> {
                        PoseStack maskGeometryPose = new PoseStack();
                        maskGeometryPose.mulPose(maskPose.pose());
                        MaskCubeModel.render(maskGeometryPose, maskVertices, packedLight, OverlayTexture.NO_OVERLAY, maskProgress);
                     });
                  }
               }

               if (hatProgress >= 0.01F && (remoteSelection || !CosmeticSettings.isCatalogSelection(CosmeticCategory.HATS))) {
                  HatDefinition hat = HatRegistry.getHat(remoteHat == null ? CosmeticSettings.getHatKey() : remoteHat);
                  if (hat != null) {
                     CosmeticRenderOptions renderOptions = CosmeticRenderOptions.forKey("hats/" + hat.key());
                     poseStack.pushPose();
                     poseStack.translate(0.0, -0.5, 0.0);
                     poseStack.translate(0.0, 0.25, 0.0);
                     poseStack.scale(1.005F, 1.005F, 1.005F);
                     poseStack.translate(0.0, -0.25, 0.0);
                     renderOptions.applyTransform(poseStack);
                     collector.submitCustomGeometry(
                        poseStack,
                        RenderTypes.entityTranslucent(hat.texture()),
                        (hatPose, hatVertices) -> {
                           PoseStack hatGeometryPose = new PoseStack();
                           hatGeometryPose.mulPose(hatPose.pose());
                           CosmeticModelRenderer.render(
                              hatGeometryPose,
                              hatVertices,
                              hat.model(),
                              renderOptions.getLight(packedLight),
                              OverlayTexture.NO_OVERLAY,
                              renderOptions.getRed(),
                              renderOptions.getGreen(),
                              renderOptions.getBlue(),
                              hatProgress
                           );
                        }
                     );
                     poseStack.popPose();
                  }
               }
            } finally {
               poseStack.popPose();
               ModelBendingRenderer.setCurrentOwner(previousOwner);
            }
         }
      }
   }

   private boolean shouldRenderFor(Player player, Minecraft minecraft) {
      return CosmeticSettings.shouldRenderForPlayer(player, minecraft);
   }
}
