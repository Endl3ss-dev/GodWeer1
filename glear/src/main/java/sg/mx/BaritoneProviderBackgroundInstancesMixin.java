package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.BotBaritone;

@Pseudo
@Mixin(
   targets = {"baritone.BaritoneProvider"},
   remap = false
)
public abstract class BaritoneProviderBackgroundInstancesMixin {
   @Inject(
      method = {"getAllBaritones"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void bot$instances(CallbackInfoReturnable<List<?>> result) {
      result.setReturnValue(BotBaritone.includeIndependentInstances((List<?>)result.getReturnValue()));
   }
}
