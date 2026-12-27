package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.FirstPersonMeleeRenderer;

@Mixin(
   value = {ItemInHandRenderer.class},
   priority = 1200
)
public final class ItemInHandMeleeRenderMixin {
   @Inject(
      method = {"submitHandsWithItems"},
      at = {@At("HEAD")}
   )
   private void beginMeleeFrame(CallbackInfo callback) {
      FirstPersonMeleeRenderer.resetUnavailableHands();
   }

   @Inject(
      method = {"submitArmWithItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderMelee(
      AbstractClientPlayer player,
      float partialTick,
      float pitch,
      InteractionHand hand,
      float swingProgress,
      ItemStack stack,
      float equipProgress,
      PoseStack pose,
      SubmitNodeCollector collector,
      int light,
      CallbackInfo callback
   ) {
      if (FirstPersonMeleeRenderer.render(player, hand, equipProgress, pose, collector, light)) {
         callback.cancel();
      }
   }
}
