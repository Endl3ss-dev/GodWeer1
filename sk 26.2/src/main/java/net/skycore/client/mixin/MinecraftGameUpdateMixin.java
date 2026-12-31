package net.skycore.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.skycore.client.SkycoreClient;
import net.skycore.client.event.CancellableEvent;
import net.skycore.client.event.WorldChangeEvent;
import net.skycore.client.module.combat.AutoExplosionModule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftGameUpdateMixin {
   @Inject(method = "setLevel", at = @At("HEAD"))
   private void skycore$worldChange(ClientLevel level, CallbackInfo callbackInfo) {
      SkycoreClient.events().post(new WorldChangeEvent());
   }

   @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
   private void skycore$startUseItem(CallbackInfo callbackInfo) {
      if (AutoExplosionModule.INSTANCE.isEnabled()) {
         CancellableEvent cancellableEvent = new CancellableEvent();
         SkycoreClient.events().post(cancellableEvent);
         if (cancellableEvent.isCancelled()) {
            callbackInfo.cancel();
         }
      }
   }
}
