package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.ComponentVisualOrderCache;

@Mixin({MutableComponent.class})
public abstract class MutableComponentMixin {
   @Unique
   private long reorderKey;

   @Inject(
      method = {"getVisualOrderText"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void reorderLookup(CallbackInfoReturnable<FormattedCharSequence> result) {
      this.reorderKey = ComponentVisualOrderCache.lookup((MutableComponentAccessor)(Object)this, result);
   }

   @Inject(
      method = {"getVisualOrderText"},
      at = {@At("RETURN")}
   )
   private void reorderStore(CallbackInfoReturnable<FormattedCharSequence> result) {
      ComponentVisualOrderCache.store((MutableComponentAccessor)(Object)this, this.reorderKey, result);
   }
}
