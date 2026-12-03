package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Optional;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class MetadataCacheHooks {
   private MetadataCacheHooks() {
   }

   public static Object[] store(Object key, Object[] previous, Object value) {
      return IdentityPairCache.store(key, previous, value);
   }

   public static <T> void lookup(MetadataSectionType<T> section, Object[] cache, CallbackInfoReturnable<Optional<T>> callback) {
      IdentityPairCache.lookup(section, cache, callback);
   }
}
