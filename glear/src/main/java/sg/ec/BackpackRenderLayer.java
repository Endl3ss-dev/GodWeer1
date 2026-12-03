package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.player.Player;

public final class BackpackRenderLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
   private static final float MIN_PROGRESS = 0.01F;
   private static final double BACK_OFFSET = 0.18;
   private static final float Y_ROTATION_DEGREES = 180.0F;
   private static final float X_SCALE = 0.8F;
   private static final float Y_SCALE = 0.8F;
   private static final float Z_SCALE = 0.8F;

   public void submit(PoseStack poseStack, SubmitNodeCollector collector, int light, AvatarRenderState state, float var5, float var6) {
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.level != null && !state.isInvisible && minecraft.level.getEntity(state.id) instanceof Player player && this.visibleFor(player, minecraft)) {
         String remoteVariant = CosmeticSettings.getRemoteBuiltinVariant(player, CosmeticCategory.BACKPACKS);
         if ((!CosmeticSettings.hasRemoteSelection(player) || remoteVariant != null)
            && (remoteVariant != null || !CosmeticSettings.isCatalogSelection(CosmeticCategory.BACKPACKS))) {
            float progress = remoteVariant == null ? CosmeticSettings.getBackpackProgress() : 1.0F;
            if (!(progress < 0.01F)) {
               BackpackVariant variant;
               try {
                  variant = remoteVariant == null ? CosmeticSettings.getSelectedBackpackVariant() : BackpackVariant.valueOf(remoteVariant);
               } catch (IllegalArgumentException var17) {
                  return;
               }

               Object previousOwner = ModelBendingRenderer.pushOwnerForPart(((PlayerModel)this.getParentModel()).root());
               poseStack.pushPose();

               try {
                  ((PlayerModel)this.getParentModel()).body.translateAndRotate(poseStack);
                  EmotePoseAnimator.Ш(state, poseStack);
                  poseStack.translate(0.0, 0.0, 0.18);
                  poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
                  poseStack.scale(0.8F, 0.8F, 0.8F);
                  collector.submitCustomGeometry(poseStack, RenderTypes.entityTranslucent(BackpackModel.BASE_TEXTURE), (var3x, var4x) -> {
                     PoseStack var5x = new PoseStack();
                     var5x.mulPose(var3x.pose());
                     BackpackModel.renderBase(var5x, var4x, light, OverlayTexture.NO_OVERLAY, variant, progress);
                  });
                  collector.submitCustomGeometry(poseStack, RenderTypes.entityTranslucent(BackpackModel.OVERLAY_TEXTURE), (var2x, var3x) -> {
                     PoseStack var4x = new PoseStack();
                     var4x.mulPose(var2x.pose());
                     BackpackModel.renderOverlay(var4x, var3x, light, OverlayTexture.NO_OVERLAY, progress);
                  });
               } finally {
                  poseStack.popPose();
                  ModelBendingRenderer.setCurrentOwner(previousOwner);
               }
            }
         }
      }
   }

   private boolean visibleFor(Player player, Minecraft minecraft) {
      return CosmeticSettings.shouldRenderForPlayer(player, minecraft);
   }

   public BackpackRenderLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
      super(parent);
   }
}
