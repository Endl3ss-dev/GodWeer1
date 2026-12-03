package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.mx.MutableComponentAccessor;

public final class ComponentVisualOrderCache {
   public static final long NO_PENDING_KEY = 0L;

   public static long lookup(MutableComponentAccessor componentAccess, CallbackInfoReturnable<FormattedCharSequence> result) {
      Language language = Language.getInstance();
      if (componentAccess.decomposedWith() == language) {
         return 0L;
      } else {
         Component component = (Component)componentAccess;
         long key = FontCacheKeys.mix(FontCacheKeys.hashText(component), language.isDefaultRightToLeft() ? 1 : 0);
         if (key == 0L) {
            return 0L;
         } else {
            FormattedCharSequence cachedSequence = VisualOrderSequenceCache.get(key);
            if (cachedSequence == null) {
               return key;
            } else {
               componentAccess.setVisualOrderText(cachedSequence);
               componentAccess.setDecomposedWith(language);
               result.setReturnValue(cachedSequence);
               return 0L;
            }
         }
      }
   }

   private ComponentVisualOrderCache() {
   }

   public static void store(MutableComponentAccessor componentAccess, long key, CallbackInfoReturnable<FormattedCharSequence> result) {
      if (key != 0L) {
         FormattedCharSequence sequence = (FormattedCharSequence)result.getReturnValue();
         if (sequence != null) {
            VisualOrderSequenceCache.put(key, sequence);
         }
      }
   }
}
