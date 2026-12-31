package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.StringSplitter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.PlainTextWidthCache;

@Mixin({StringSplitter.class})
public class StringSplitterWidthCacheMixin {
   @Unique
   private final PlainTextWidthCache cache = new PlainTextWidthCache();

   @Inject(
      method = {"stringWidth(Ljava/lang/String;)F"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void widthLookup(String text, CallbackInfoReturnable<Float> result) {
      this.cache.lookup(text, result);
   }

   @Inject(
      method = {"stringWidth(Ljava/lang/String;)F"},
      at = {@At("RETURN")}
   )
   private void widthStore(String text, CallbackInfoReturnable<Float> result) {
      this.cache.store(text, result.getReturnValueF());
   }
}
