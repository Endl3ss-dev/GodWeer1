package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BotWorldContexts;

@Mixin({Minecraft.class})
public abstract class MinecraftBackgroundEngineIsolationMixin {
   @Inject(
      method = {"updateLevelInEngines(Lnet/minecraft/client/multiplayer/ClientLevel;)V", "updateLevelInEngines(Lnet/minecraft/client/multiplayer/ClientLevel;Z)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void keepVisibleEngines(CallbackInfo callback) {
      if (BotWorldContexts.isBackgroundContext()) {
         callback.cancel();
      }
   }
}
