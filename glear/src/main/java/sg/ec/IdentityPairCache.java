package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class IdentityPairCache {
   public static <R> void lookup(Object key, Object[] entry, CallbackInfoReturnable<R> result) {
      if (entry != null && entry[0] == key) {
         result.setReturnValue((R)entry[1]);
      }
   }

   public static Object[] store(Object key, Object[] entry, Object value) {
      return entry != null && entry[0] == key ? entry : new Object[]{key, value};
   }

   private IdentityPairCache() {
   }
}
