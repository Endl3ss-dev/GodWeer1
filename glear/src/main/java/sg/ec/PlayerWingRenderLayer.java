package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;

public final class PlayerWingRenderLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
   private final Map<UUID, WingAnimationController> controllers = new HashMap<>();
   private static final float MIN_VISIBLE_PROGRESS = 0.01F;
   private static final double BODY_Y_OFFSET = -0.0625;
   private static final double CHEST_ARMOR_Z_OFFSET = 0.0625;

   public void submit(PoseStack poseStack, SubmitNodeCollector collector, int packedLight, AvatarRenderState state, float limbSwing, float limbSwingAmount) {
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.level != null && minecraft.level.getEntity(state.id) instanceof Player player) {
         String remoteVariant = CosmeticSettings.getRemoteBuiltinVariant(player, CosmeticCategory.WINGS);
         if ((!CosmeticSettings.hasRemoteSelection(player) || remoteVariant != null)
            && (remoteVariant != null || !CosmeticSettings.isCatalogSelection(CosmeticCategory.WINGS))) {
            float progress = remoteVariant == null ? CosmeticSettings.getWingProgress() : 1.0F;
            if (!(progress < 0.01F) && CosmeticSettings.shouldRenderWings(player, minecraft)) {
               WingType wingType;
               try {
                  wingType = remoteVariant == null ? CosmeticSettings.getSelectedWingVariant().getType() : WingVariant.valueOf(remoteVariant).getType();
               } catch (IllegalArgumentException var23) {
                  return;
               }

               WingAnimationController controller = this.controllers.computeIfAbsent(player.getUUID(), uuid -> new WingAnimationController(wingType));
               if (controller.getType() != wingType) {
                  controller = new WingAnimationController(wingType);
                  this.controllers.put(player.getUUID(), controller);
               }

               controller.tick(player);
               Object previousOwner = ModelBendingRenderer.pushOwnerForPart(((PlayerModel)this.getParentModel()).root());
               poseStack.pushPose();

               try {
                  poseStack.translate(0.0, -0.0625, player.getItemBySlot(EquipmentSlot.CHEST).isEmpty() ? 0.0 : 0.0625);
                  ((PlayerModel)this.getParentModel()).body.translateAndRotate(poseStack);
                  EmotePoseAnimator.Ш(state, poseStack);
                  WingAnimationController renderController = controller;
                  float partialTick = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
                  boolean outlined = state.outlineColor != 0;
                  boolean invisible = state.isInvisible;
                  if (!invisible) {
                     collector.submitCustomGeometry(
                        poseStack,
                        RenderTypes.entityCutout(wingType.getTexture()),
                        (pose, vertices) -> {
                           PoseStack geometryPose = new PoseStack();
                           geometryPose.mulPose(pose.pose());
                           wingType.getModel()
                              .render(
                                 renderController.getAnimator(),
                                 partialTick,
                                 geometryPose,
                                 vertices,
                                 packedLight,
                                 OverlayTexture.NO_OVERLAY,
                                 1.0F,
                                 1.0F,
                                 1.0F,
                                 progress
                              );
                        }
                     );
                  }

                  if (outlined) {
                     WingOutlineQueue.enqueue(poseStack.last(), wingType, renderController.getAnimator(), partialTick, state.outlineColor);
                  }
               } finally {
                  poseStack.popPose();
                  ModelBendingRenderer.setCurrentOwner(previousOwner);
               }
            }
         }
      }
   }

   public PlayerWingRenderLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
      super(parent);
   }
}
