package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.GameNarrator;
import net.minecraft.client.NarratorStatus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({GameNarrator.class})
public abstract class GameNarratorMixin {
   @Inject(
      method = {"checkStatus"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void skipInitCheck(boolean var1, CallbackInfo var2) {
      var2.cancel();
   }

   @Inject(
      method = {"narrateMessage"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void mute(String var1, boolean var2, CallbackInfo var3) {
      var3.cancel();
   }

   @Inject(
      method = {"updateNarratorStatus"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void skipToggleToast(NarratorStatus var1, CallbackInfo var2) {
      var2.cancel();
   }
}
