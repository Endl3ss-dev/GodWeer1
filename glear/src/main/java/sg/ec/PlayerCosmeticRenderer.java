package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.entity.player.Player;

public final class PlayerCosmeticRenderer {
   private static final String FLY_CLIP = new String("fly");
   private static final String SWIM_CLIP = new String("swim");
   private static final String JUMP_CLIP = new String("jump");
   private static final String CROUCH_CLIP = new String("crouch");
   private static final double MOVEMENT_THRESHOLD = 0.025;
   private static final String RUN_CLIP = new String("run");
   private static final String WALK_CLIP = new String("walk");
   private static final String IDLE_CLIP = new String("idle");
   private static final String FALLBACK_RUN_CLIP = new String("run");
   private static final String FALLBACK_WALK_CHECK = new String("walk");
   private static final String FALLBACK_WALK_CLIP = new String("walk");
   private static final String FALLBACK_IDLE_CLIP = new String("idle");
   private static final float MODEL_Y_OFFSET = 1.501F;
   private static final Map<Player, CosmeticClipTransition> transitions = new WeakHashMap<>();

   public static boolean render(Object renderState, PoseStack poseStack, SubmitNodeCollector collector, int light, int overlay) {
      CosmeticDefinition cosmetic = getCosmetic(renderState);
      if (cosmetic == null) {
         return false;
      } else {
         AvatarRenderState avatarState = (AvatarRenderState)renderState;
         Player player = (Player)Minecraft.getInstance().level.getEntity(avatarState.id);
         String requestedClip = selectClip(player);
         String fallbackClip = cosmetic.clips().containsKey(requestedClip)
            ? requestedClip
            : (requestedClip.equals(FALLBACK_RUN_CLIP) && cosmetic.clips().containsKey(FALLBACK_WALK_CHECK) ? FALLBACK_WALK_CLIP : FALLBACK_IDLE_CLIP);
         CosmeticRenderOptions options = CosmeticRenderOptions.forCosmetic(cosmetic);
         CosmeticAnimationClip initialAnimation = options.resolveAnimation(cosmetic, requestedClip, cosmetic.clip(fallbackClip));
         CosmeticClipTransition transition = transitions.computeIfAbsent(player, ignoredPlayer -> new CosmeticClipTransition());
         CosmeticAnimationClip animation = transition.update(initialAnimation, options.speed);
         float animationTime = transition.getCurrentTime();
         poseStack.pushPose();
         poseStack.translate(0.0F, 1.501F, 0.0F);
         poseStack.scale(-cosmetic.scale(), -cosmetic.scale(), cosmetic.scale());
         poseStack.translate(cosmetic.x(), cosmetic.y(), cosmetic.z());
         options.applyTransform(poseStack);
         collector.submitCustomGeometry(
            poseStack,
            RenderTypes.entityTranslucent(cosmetic.texture()),
            (pose, vertices) -> {
               PoseStack modelPose = new PoseStack();
               modelPose.last().set(pose);
               CosmeticModelRenderer.render(
                  modelPose,
                  vertices,
                  cosmetic.model(),
                  animation,
                  animationTime,
                  options.getLight(light),
                  overlay,
                  options.getRed(),
                  options.getGreen(),
                  options.getBlue(),
                  1.0F
               );
            }
         );
         poseStack.popPose();
         return true;
      }
   }

   private PlayerCosmeticRenderer() {
   }

   public static String selectClip(Player player) {
      return player.isFallFlying() || player.getAbilities().flying
         ? FLY_CLIP
         : (
            player.isSwimming()
               ? SWIM_CLIP
               : (
                  !player.onGround()
                     ? JUMP_CLIP
                     : (
                        player.isCrouching()
                           ? CROUCH_CLIP
                           : (player.getDeltaMovement().horizontalDistance() > 0.025 ? (player.isSprinting() ? RUN_CLIP : WALK_CLIP) : IDLE_CLIP)
                     )
               )
         );
   }

   public static CosmeticDefinition getCosmetic(Object renderState) {
      Minecraft client = Minecraft.getInstance();
      if (!(renderState instanceof AvatarRenderState avatarState) || client.level == null || avatarState.isInvisible || GhostHitModule.З(avatarState)) {
         return null;
      }

      if (client.level.getEntity(avatarState.id) instanceof Player player && CosmeticSettings.shouldRenderForPlayer(player, client)) {
         return CosmeticSettings.getPlayerCosmetic(player, CosmeticCategory.PLAYERS);
      }

      return null;
   }
}
