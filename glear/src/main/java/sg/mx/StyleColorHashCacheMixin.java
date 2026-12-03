package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.HashCodeCacheLookup;

@Mixin({Style.class, TextColor.class})
public class StyleColorHashCacheMixin {
   @Unique
   private int cachedHash;

   @Inject(
      method = {"hashCode"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void cachedHashCode(CallbackInfoReturnable<Integer> result) {
      HashCodeCacheLookup.lookup(this.cachedHash, result);
   }

   @Inject(
      method = {"hashCode"},
      at = {@At("RETURN")}
   )
   private void storeHashCode(CallbackInfoReturnable<Integer> result) {
      this.cachedHash = result.getReturnValueI();
   }
}
