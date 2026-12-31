package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.font.FontManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.FontCacheRevision;

@Mixin({FontManager.class})
public class FontManagerCacheInvalidationMixin {
   @Inject(
      method = {"apply"},
      at = {@At("TAIL")},
      require = 0
   )
   private void invalidateWidthCache(CallbackInfo callback) {
      FontCacheRevision.invalidate();
   }
}
