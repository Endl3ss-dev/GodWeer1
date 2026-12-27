package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.VisualEffectQueries;

@Mixin({ClientLevel.class})
public class ClientLevelWeatherEffectsMixin {
   @Inject(
      method = {"tickWeatherEffects"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimasik$weatherParticles(CallbackInfo callback) {
      if (VisualEffectQueries.shouldHideWeather()) {
         callback.cancel();
      }
   }
}
