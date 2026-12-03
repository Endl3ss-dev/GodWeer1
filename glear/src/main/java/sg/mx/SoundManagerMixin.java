package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.render.HitEffectModule;
import sg.ec.render.SpearMaskirovkaModule;

@Mixin({SoundManager.class})
public class SoundManagerMixin {
   @Inject(
      method = {"play(Lnet/minecraft/client/resources/sounds/SoundInstance;)Lnet/minecraft/client/sounds/SoundEngine$PlayResult;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hitEffectMuteVanillaAttack(SoundInstance var1, CallbackInfoReturnable<PlayResult> var2) {
      if (HitEffectModule.б(var1) || SpearMaskirovkaModule.ю(var1.getIdentifier())) {
         var2.setReturnValue(PlayResult.NOT_STARTED);
      }
   }

   @Inject(
      method = {"playDelayed(Lnet/minecraft/client/resources/sounds/SoundInstance;I)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hitEffectMuteVanillaAttackDelayed(SoundInstance var1, int var2, CallbackInfo var3) {
      if (HitEffectModule.б(var1) || SpearMaskirovkaModule.ю(var1.getIdentifier())) {
         var3.cancel();
      }
   }
}
