package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.item.Item;
import org.joml.Matrix4f;

public final class FirstPersonMeleeRenderer {
   private static final String MODEL_ID_PREFIX = new String("evovis_");
   private static final String ANIMATED_CAMERA_BONE = new String("camera");
   private static final float NANOS_PER_SECOND = 1.0E9F;
   private static final float EQUIP_Y_OFFSET = -0.6F;
   private static final float LEFT_HAND_MIRROR_X = -1.0F;
   private static final String IDLE_VIEW_BONE = new String("idle_view");
   private static final float CAMERA_POSITION_X_UNITS = 16.0F;
   private static final float CAMERA_POSITION_Y_UNITS = 16.0F;
   private static final float CAMERA_POSITION_Z_UNITS = 16.0F;
   private static final String FALLBACK_CAMERA_BONE = new String("camera");
   private static final String RIGHT_HAND_BONE = new String("righthand_pos");
   private static final float CAMERA_PIVOT_X_UNITS = 16.0F;
   private static final float CAMERA_PIVOT_Y_UNITS = 16.0F;
   private static final float CAMERA_PIVOT_Z_UNITS = 16.0F;
   private static final String LEFT_HAND_BONE = new String("lefthand_pos");
   private static final FirstPersonMeleeRenderer.HandAnimationState[] HAND_STATES = new FirstPersonMeleeRenderer.HandAnimationState[]{
      new FirstPersonMeleeRenderer.HandAnimationState(), new FirstPersonMeleeRenderer.HandAnimationState()
   };
   private static final float ANIMATION_POSITION_X_UNITS = 16.0F;
   private static final float ANIMATION_POSITION_Y_UNITS = 16.0F;
   private static final float ANIMATION_POSITION_Z_UNITS = 16.0F;
   private static final float BONE_PIVOT_X_UNITS = 16.0F;
   private static final float BONE_PIVOT_Y_UNITS = 16.0F;
   private static final float BONE_PIVOT_Z_UNITS = 16.0F;
   private static final float RIGHT_ARM_OFFSET_X = -0.0625F;
   private static final float LEFT_ARM_OFFSET_X = 0.0625F;
   private static final float ARM_OFFSET_Y = 0.5F;
   private static final float MIRRORED_ARM_X = -1.0F;

   private FirstPersonMeleeRenderer() {
   }

   public static void onInput(int code, int action) {
      Minecraft client = Minecraft.getInstance();
      if (action == 1
         && client.gui.screen() == null
         && !client.isPaused()
         && CosmeticSettings.getMeleeInspectKey() != -1
         && code == CosmeticSettings.getMeleeInspectKey()) {
         for (InteractionHand hand : InteractionHand.values()) {
            MeleeSpecialModelRenderer model = resolveModel(client.player, hand);
            if (model != null) {
               bindHand(client.player, hand, model).controller.inspect();
            }
         }
      }
   }

   private static FirstPersonMeleeRenderer.HandAnimationState bindHand(AbstractClientPlayer player, InteractionHand hand, MeleeSpecialModelRenderer model) {
      FirstPersonMeleeRenderer.HandAnimationState state = HAND_STATES[hand.ordinal()];
      state.controller
         .bind(
            new FirstPersonMeleeRenderer.AnimationKey(
               player.getUUID(), hand == InteractionHand.MAIN_HAND ? player.getInventory().getSelectedSlot() : 40, player.getItemInHand(hand).getItem(), model
            ),
            model.animations
         );
      return state;
   }

   public static void resetUnavailableHands() {
      LocalPlayer player = Minecraft.getInstance().player;

      for (InteractionHand hand : InteractionHand.values()) {
         if (resolveModel(player, hand) == null) {
            HAND_STATES[hand.ordinal()].controller.reset();
            HAND_STATES[hand.ordinal()].lastFrameNanos = 0L;
         }
      }
   }

   private static void renderArm(
      CosmeticModel model,
      CosmeticAnimationClip pose,
      String boneName,
      boolean rightArm,
      boolean mirrored,
      AbstractClientPlayer player,
      PoseStack poses,
      SubmitNodeCollector collector,
      int light
   ) {
      Matrix4f transform = findBoneTransform(model.rootBones, boneName, pose, new Matrix4f());
      if (transform != null) {
         AvatarRenderer renderer = Minecraft.getInstance().getEntityRenderDispatcher().getPlayerRenderer(player);
         if (renderer != null) {
            poses.pushPose();
            poses.mulPose(transform.translate(rightArm ? -0.0625F : 0.0625F, 0.5F, 0.0F));
            if (mirrored) {
               poses.scale(-1.0F, 1.0F, 1.0F);
            }

            Identifier skin = player.getSkin().body().texturePath();
            if (rightArm != mirrored) {
               renderer.renderRightHand(poses, collector, light, skin, player.isModelPartShown(PlayerModelPart.RIGHT_SLEEVE));
            } else {
               renderer.renderLeftHand(poses, collector, light, skin, player.isModelPartShown(PlayerModelPart.LEFT_SLEEVE));
            }

            poses.popPose();
         }
      }
   }

   private static MeleeSpecialModelRenderer resolveModel(AbstractClientPlayer player, InteractionHand hand) {
      if (!UnhookState.诶Б() && CosmeticSettings.areWeaponsEnabled() && player != null && player.getItemInHand(hand).is(ItemTags.SWORDS)) {
         WeaponModelVariant variant = CosmeticSettings.getSwordVariant();
         return variant.isKnife() ? MeleeSpecialModelRenderer.get(variant.getModelId().getPath().substring(MODEL_ID_PREFIX.length())) : null;
      } else {
         return null;
      }
   }

   public static boolean render(
      AbstractClientPlayer player, InteractionHand hand, float equipProgress, PoseStack poses, SubmitNodeCollector collector, int light
   ) {
      MeleeSpecialModelRenderer model = resolveModel(player, hand);
      if (model != null && !player.isScoping()) {
         Minecraft client = Minecraft.getInstance();
         FirstPersonMeleeRenderer.HandAnimationState state = bindHand(player, hand, model);
         long now = System.nanoTime();
         float deltaSeconds = state.lastFrameNanos != 0L && !client.isPaused() ? (float)(now - state.lastFrameNanos) / 1.0E9F : 0.0F;
         state.lastFrameNanos = now;
         CosmeticAnimationClip pose = state.controller.update(deltaSeconds);
         boolean leftHand = (hand == InteractionHand.MAIN_HAND ? player.getMainArm() : player.getMainArm().getOpposite()) == HumanoidArm.LEFT;
         poses.pushPose();
         poses.translate(0.0F, equipProgress * -0.6F, 0.0F);
         if (leftHand) {
            poses.scale(-1.0F, 1.0F, 1.0F);
         }

         if (pose != null) {
            CosmeticAnimationClip.BoneTransform cameraTransform = pose.sampleBone(ANIMATED_CAMERA_BONE, 0.0F);
            float[] cameraPosition = cameraTransform.position();
            float[] cameraRotation = cameraTransform.rotation();
            if (cameraPosition != null) {
               poses.translate(cameraPosition[0] / 16.0F, -cameraPosition[1] / 16.0F, -cameraPosition[2] / 16.0F);
            }

            if (cameraRotation != null) {
               poses.mulPose(Axis.ZP.rotationDegrees(-cameraRotation[2]));
               poses.mulPose(Axis.YP.rotationDegrees(cameraRotation[1]));
               poses.mulPose(Axis.XP.rotationDegrees(cameraRotation[0]));
            }
         }

         CosmeticModel.Bone cameraBone = findBone(model.geometry().rootBones, IDLE_VIEW_BONE);
         if (cameraBone == null) {
            cameraBone = findBone(model.geometry().rootBones, FALLBACK_CAMERA_BONE);
         }

         if (cameraBone != null) {
            poses.translate(-cameraBone.pivotX / 16.0F, -cameraBone.pivotY / 16.0F, -cameraBone.pivotZ / 16.0F);
         }

         collector.submitCustomGeometry(poses, RenderTypes.entityTranslucent(model.texture()), (submittedPose, vertices) -> {
            PoseStack geometryPoses = new PoseStack();
            geometryPoses.mulPose(submittedPose.pose());
            CosmeticModelRenderer.render(geometryPoses, vertices, model.geometry(), pose, 0.0F, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
         });
         if (!player.isInvisible()) {
            renderArm(model.geometry(), pose, RIGHT_HAND_BONE, true, leftHand, player, poses, collector, light);
            if (hand == InteractionHand.MAIN_HAND && player.getOffhandItem().isEmpty()) {
               renderArm(model.geometry(), pose, LEFT_HAND_BONE, false, leftHand, player, poses, collector, light);
            }
         }

         poses.popPose();
         return true;
      } else {
         return false;
      }
   }

   private static CosmeticModel.Bone findBone(List<CosmeticModel.Bone> bones, String name) {
      for (CosmeticModel.Bone bone : bones) {
         if (bone.name.equals(name)) {
            return bone;
         }

         CosmeticModel.Bone match = findBone(bone.children, name);
         if (match != null) {
            return match;
         }
      }

      return null;
   }

   public static void onAttack(boolean primary) {
      Minecraft client = Minecraft.getInstance();
      if (client.player != null && client.gui.screen() == null) {
         for (InteractionHand hand : InteractionHand.values()) {
            MeleeSpecialModelRenderer model = resolveModel(client.player, hand);
            if (model != null) {
               bindHand(client.player, hand, model).controller.attack(primary);
            }
         }
      }
   }

   private static Matrix4f findBoneTransform(List<CosmeticModel.Bone> bones, String name, CosmeticAnimationClip pose, Matrix4f parent) {
      for (CosmeticModel.Bone bone : bones) {
         Matrix4f transform = new Matrix4f(parent);
         CosmeticAnimationClip.BoneTransform sample = pose == null ? null : pose.sampleBone(bone.name, 0.0F);
         float[] position = sample == null ? null : sample.position();
         float[] rotation = sample == null ? null : sample.rotation();
         float[] scale = sample == null ? null : sample.scale();
         if (position != null) {
            transform.translate(-position[0] / 16.0F, position[1] / 16.0F, position[2] / 16.0F);
         }

         float pivotX = bone.pivotX / 16.0F;
         float pivotY = bone.pivotY / 16.0F;
         float pivotZ = bone.pivotZ / 16.0F;
         transform.translate(pivotX, pivotY, pivotZ)
            .rotateZ((float)Math.toRadians((double)(bone.rotationZ + (rotation == null ? 0.0F : rotation[2]))))
            .rotateY((float)Math.toRadians((double)(bone.rotationY - (rotation == null ? 0.0F : rotation[1]))))
            .rotateX((float)Math.toRadians((double)(bone.rotationX - (rotation == null ? 0.0F : rotation[0]))));
         if (scale != null) {
            transform.scale(scale[0], scale[1], scale[2]);
         }

         transform.translate(-pivotX, -pivotY, -pivotZ);
         if (bone.name.equals(name)) {
            return transform;
         }

         Matrix4f match = findBoneTransform(bone.children, name, pose, transform);
         if (match != null) {
            return match;
         }
      }

      return null;
   }

   private static record AnimationKey(UUID player, int slot, Item item, MeleeSpecialModelRenderer model) {
   }

   private static final class HandAnimationState {
      final MeleeAnimationController controller = new MeleeAnimationController();
      long lastFrameNanos;
   }
}
