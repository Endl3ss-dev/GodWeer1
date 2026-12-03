package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel.ArmPose;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.HumanoidArm;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.render.SpearMaskirovkaModule;

@Mixin({AvatarRenderer.class})
public class AvatarItemPoseMaskMixin {
   @Inject(
      method = {"getArmPose(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/world/entity/HumanoidArm;)Lnet/minecraft/client/model/HumanoidModel$ArmPose;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void mask(Avatar avatar, HumanoidArm arm, CallbackInfoReturnable<ArmPose> result) {
      if (avatar == Minecraft.getInstance().player && SpearMaskirovkaModule.ж(avatar.getItemHeldByArm(arm))) {
         result.setReturnValue(ArmPose.ITEM);
      }
   }
}
