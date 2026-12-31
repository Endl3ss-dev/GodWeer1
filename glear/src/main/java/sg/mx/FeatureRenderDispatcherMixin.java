package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher.PreparedFrame;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.ItemModelContextQueue;
import sg.ec.ItemUseQueue;
import sg.ec.WingOutlineQueue;

@Mixin({FeatureRenderDispatcher.class})
public class FeatureRenderDispatcherMixin {
   @Inject(
      method = {"prepareFrame"},
      at = {@At("HEAD")}
   )
   private void dimasik$submitWingOutlines(SubmitNodeStorage var1, CallbackInfoReturnable<PreparedFrame> var2) {
      WingOutlineQueue.submit(var1);
   }

   @Inject(
      method = {"renderAllFeatures"},
      at = {@At("TAIL")}
   )
   private void dimasik$clearRenderStorage(SubmitNodeStorage var1, CallbackInfo var2) {
      ItemUseQueue.clear();
      ItemModelContextQueue.clear();
   }
}
