package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.FirstPersonMeleeRenderer;

@Mixin({Minecraft.class})
public final class MinecraftMeleeInputMixin {
   @Inject(
      method = {"startAttack"},
      at = {@At("HEAD")}
   )
   private void meleePrimary(CallbackInfoReturnable<Boolean> result) {
      FirstPersonMeleeRenderer.onAttack(true);
   }

   @Inject(
      method = {"startUseItem"},
      at = {@At("RETURN")}
   )
   private void meleeSecondary(CallbackInfo callback) {
      LocalPlayer player = Minecraft.getInstance().player;
      if (player != null && !player.isUsingItem()) {
         FirstPersonMeleeRenderer.onAttack(false);
      }
   }
}
