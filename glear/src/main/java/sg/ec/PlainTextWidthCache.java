package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class PlainTextWidthCache {
   private final TextWidthLruCache widths = new TextWidthLruCache(4096);
   private int fontRevision = -1;

   public void lookup(String text, CallbackInfoReturnable<Float> result) {
      int currentRevision = FontCacheRevision.revision;
      if (currentRevision != this.fontRevision) {
         this.widths.clear();
         this.fontRevision = currentRevision;
      } else {
         Float cachedWidth = this.widths.get(text);
         if (cachedWidth != null) {
            result.setReturnValue(cachedWidth);
         }
      }
   }

   public void store(String text, float width) {
      this.widths.put(text, Float.valueOf(width));
   }
}
