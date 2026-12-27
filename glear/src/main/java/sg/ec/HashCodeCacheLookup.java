package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class HashCodeCacheLookup {
   public static void lookup(int cachedHash, CallbackInfoReturnable<Integer> result) {
      if (cachedHash != 0) {
         result.setReturnValue(cachedHash);
      }
   }

   private HashCodeCacheLookup() {
   }
}
