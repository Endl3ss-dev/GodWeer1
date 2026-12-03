package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.misc.BetterF3Module;
import sg.ec.UnhookState;

@Mixin({DebugScreenOverlay.class})
public abstract class DebugScreenOverlayMixin {
   private static final String ЗшO = new String("Java:");
   private static final String ЗшТ = new String("Java: 21");

   @Inject(
      method = {"extractLines"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimasik$hideVanillaWhenBetterF3(CallbackInfo var1) {
      if (BetterF3Module.isReplacementEnabled()) {
         var1.cancel();
      }
   }

   @ModifyVariable(
      method = {"extractLines"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private List<String> dimasik$maskJavaVersion(List<String> var1) {
      if (UnhookState.诶Б() && var1 != null && !var1.isEmpty()) {
         List var2 = null;

         for (int var3 = 0; var3 < var1.size(); var3++) {
            String var4 = var1.get(var3);
            if (var4 != null && var4.trim().startsWith(ЗшO)) {
               if (var2 == null) {
                  var2 = new ArrayList<>(var1);
               }

               var2.set(var3, ЗшТ);
            }
         }

         return var2 == null ? var1 : var2;
      } else {
         return var1;
      }
   }
}
