package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.EmotePoseAnimator;

@Mixin({HumanoidModel.class})
public class HumanoidModelMixin {
   @Inject(
      method = {"setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V"},
      at = {@At("TAIL")}
   )
   private void animateEmoteArmor(HumanoidRenderState var1, CallbackInfo var2) {
      if (!((Object)this instanceof PlayerModel) && var1 instanceof AvatarRenderState var3) {
         EmotePoseAnimator.Э((HumanoidModel<?>)(Object)this, var3);
      }
   }
}
