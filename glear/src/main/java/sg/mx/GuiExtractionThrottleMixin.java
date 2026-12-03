package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.HudThrottleHooks;

@Mixin({Gui.class})
public class GuiExtractionThrottleMixin {
   @Inject(
      method = {"extractRenderState(Lnet/minecraft/client/DeltaTracker;ZZ)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void throttleExtract(DeltaTracker deltaTracker, boolean renderBlockOutline, boolean renderSky, CallbackInfo callback) {
      HudThrottleHooks.beforeExtraction(callback);
   }
}
