package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import sg.ec.compat.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.entity.state.PlayerRenderState;
import sg.ec.compat.CameraRenderState;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BackpackRenderLayer;
import sg.ec.CosmeticRenderLayer;
import sg.ec.DimasikClient;
import sg.ec.EmotePoseAnimator;
import sg.ec.NameProtectText;
import sg.ec.PlayerHeadCosmeticRenderLayer;
import sg.ec.PlayerNameTagRenderEvent;
import sg.ec.PlayerWingRenderLayer;
import sg.ec.SantaHatRenderLayer;
import sg.ec.SelectedPlayerHighlight;

@Mixin({PlayerRenderer.class})
public class AvatarRendererCosmeticHooksMixin {
   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void addCosmeticWings(Context context, boolean slim, CallbackInfo callback) {
      ((LivingEntityRendererAccessor)(Object)this).invokeAddFeature(new PlayerWingRenderLayer((RenderLayerParent<PlayerRenderState, PlayerModel>)(Object)this));
      ((LivingEntityRendererAccessor)(Object)this).invokeAddFeature(new PlayerHeadCosmeticRenderLayer((RenderLayerParent<PlayerRenderState, PlayerModel>)(Object)this));
      ((LivingEntityRendererAccessor)(Object)this).invokeAddFeature(new BackpackRenderLayer((RenderLayerParent<PlayerRenderState, PlayerModel>)(Object)this));
      ((LivingEntityRendererAccessor)(Object)this).invokeAddFeature(new CosmeticRenderLayer((RenderLayerParent<PlayerRenderState, PlayerModel>)(Object)this));
      ((LivingEntityRendererAccessor)(Object)this).invokeAddFeature(new SantaHatRenderLayer((RenderLayerParent<PlayerRenderState, PlayerModel>)(Object)this));
   }

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/client/renderer/entity/state/PlayerRenderState;F)V"},
      at = {@At("RETURN")}
   )
   private void protectPlayerName(Player avatar, PlayerRenderState renderState, float partialTick, CallbackInfo callback) {
      String playerName = avatar instanceof Player player ? player.getGameProfile().name() : avatar.getName().getString();
      if (renderState.nameTag != null) {
         Minecraft nameClient = Minecraft.getInstance();
         boolean localName = nameClient.player != null && avatar.getUUID().equals(nameClient.player.getUUID());
         renderState.nameTag = localName
            ? NameProtectText.protectSelfName(renderState.nameTag)
            : NameProtectText.protectPlayerComponent(renderState.nameTag, playerName);
      }

      if (renderState.scoreText != null) {
         Minecraft scoreClient = Minecraft.getInstance();
         boolean localScore = scoreClient.player != null && avatar.getUUID().equals(scoreClient.player.getUUID());
         renderState.scoreText = localScore
            ? NameProtectText.protectSelfName(renderState.scoreText)
            : NameProtectText.protectPlayerComponent(renderState.scoreText, playerName);
      }

      if (SelectedPlayerHighlight.isSelected(playerName)) {
         if (renderState.nameTag != null) {
            renderState.nameTag = SelectedPlayerHighlight.colorComponent(renderState.nameTag);
         }

         if (renderState.scoreText != null) {
            renderState.scoreText = SelectedPlayerHighlight.colorComponent(renderState.scoreText);
         }
      }

      EmotePoseAnimator.Э(renderState, avatar.getUUID());
   }

   @Inject(
      method = {"setupRotations(Lnet/minecraft/client/renderer/entity/state/PlayerRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;FF)V"},
      at = {@At("TAIL")}
   )
   private void applyEmoteBodyTransform(PlayerRenderState renderState, PoseStack pose, float bodyYaw, float partialTick, CallbackInfo callback) {
      EmotePoseAnimator.Э(renderState, pose);
   }

   @Inject(
      method = {"submitNameDisplay(Lnet/minecraft/client/renderer/entity/state/PlayerRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderLabel(PlayerRenderState renderState, PoseStack pose, SubmitNodeCollector collector, CameraRenderState cameraState, CallbackInfo callback) {
      PlayerNameTagRenderEvent event = new PlayerNameTagRenderEvent();
      DimasikClient.getInstance().getEventBus().post(event);
      if (event.isCancelled()) {
         callback.cancel();
      }
   }
}
