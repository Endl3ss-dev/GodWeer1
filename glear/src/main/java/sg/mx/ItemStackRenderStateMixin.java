package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.ItemModelContextQueue;
import sg.ec.ItemUseQueue;

@Mixin({ItemStackRenderState.class})
public class ItemStackRenderStateMixin {
   @Inject(
      method = {"clear"},
      at = {@At("HEAD")}
   )
   private void hmiClear(CallbackInfo var1) {
      ItemUseQueue.clear();
      ItemModelContextQueue.clear();
   }
}
