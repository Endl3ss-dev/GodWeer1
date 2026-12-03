package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.WeatherEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.render.AmbienceModule;
import sg.ec.DimasikClient;
import sg.ec.render.RainModule;
import sg.ec.VisualEffectEvent;
import sg.ec.VisualEffectQueries;

@Mixin({WeatherEffectRenderer.class})
public abstract class WeatherEffectRendererMixin {
   @Inject(
      method = {"render"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void cancelVanillaPrecipitation(CallbackInfo var1) {
      if (shouldSuppressVanillaWeather()) {
         var1.cancel();
      }
   }

   private static boolean shouldSuppressVanillaWeather() {
      if (DimasikClient.getInstance() == null) {
         return false;
      } else {
         AmbienceModule var0 = DimasikClient.getInstance().getManagers().getModules().getAmbience();
         return RainModule.г5() || VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.RAIN) || var0 != null && var0.method_49__boolean();
      }
   }
}
