package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(
   targets = {"einstein.subtle_effects.client.renderer.entity.EinsteinSolarSystemLayer"},
   remap = false
)
public abstract class SubtleEffectsDevelopmentHeadMixin {
   @ModifyExpressionValue(
      method = {"shouldRender"},
      at = {@At(
         value = "INVOKE",
         target = "Leinstein/subtle_effects/platform/services/IPlatformHelper;isDevelopmentEnvironment()Z"
      )},
      require = 0,
      remap = false
   )
   private static boolean dimasik$disableDevelopmentHeads(boolean developmentEnvironment) {
      return false;
   }
}
