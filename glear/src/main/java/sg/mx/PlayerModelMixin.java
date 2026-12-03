package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.render.CarModule;
import sg.ec.EmotePoseAnimator;
import sg.ec.EntityModelSampler;
import sg.ec.render.GhostHitModule;
import sg.ec.ModelBendingRenderer;
import sg.ec.movement.NoClipModule;
import sg.ec.RenderStateEntityId;

@Mixin({PlayerModel.class})
public class PlayerModelMixin {
   private static final float авН = 5.0F;
   private static final float авЩ = 0.22F;
   private static final float ава = -0.28F;
   private static final float авс = -0.28F;
   private static final float авх = 2.4F;
   private static final float ав必 = 0.07F;

   @WrapMethod(
      method = {"translateToHand(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lnet/minecraft/world/entity/HumanoidArm;Lcom/mojang/blaze3d/vertex/PoseStack;)V"}
   )
   private void transformHeldItem(AvatarRenderState var1, HumanoidArm var2, PoseStack var3, Operation<Void> var4) {
      PlayerModel var5 = (PlayerModel)(Object)this;
      Object var6 = ModelBendingRenderer.pushOwnerForPart(var5.root());

      try {
         var4.call(new Object[]{var1, var2, var3});
         EmotePoseAnimator.Э(var1, var2, var3);
      } finally {
         ModelBendingRenderer.setCurrentOwner(var6);
      }
   }

   @Inject(
      method = {"setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V"},
      at = {@At("TAIL")}
   )
   private void animatePlayerModel(AvatarRenderState var1, CallbackInfo var2) {
      PlayerModel var3 = (PlayerModel)(Object)this;
      EmotePoseAnimator.Э(var3, var1);
      float var4 = GhostHitModule.method_424__float(var1);
      if (var4 >= 0.0F) {
         float var5 = Mth.cos((double)(var4 * 5.0F)) * 0.22F;
         var3.rightArm.xRot += -0.28F + var5;
         var3.leftArm.xRot += -0.28F - var5;
         var3.head.zRot = Mth.sin((double)(var4 * 2.4F)) * 0.07F;
      }

      var3.hat.resetPose();
      var3.jacket.resetPose();
      var3.leftSleeve.resetPose();
      var3.rightSleeve.resetPose();
      var3.leftPants.resetPose();
      var3.rightPants.resetPose();
      if (NoClipModule.method_33(((RenderStateEntityId)var1).dimasik$getEntityId())) {
         var3.head.xRot = 0.0F;
         var3.hat.xRot = 0.0F;
      }

      CarModule.Е(var3, var1);
      EntityModelSampler.р(var1, var3);
   }
}
