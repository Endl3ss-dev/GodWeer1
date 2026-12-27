package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.util.thread.BlockableEventLoop;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.UnhookState;

@Mixin({BlockableEventLoop.class})
public abstract class BlockableEventLoopMixin {
   private static final long BUDGET_NANOS = 5000000L;
   private static int depth;
   private static final long Еlы = 5000000L;

   @Shadow
   protected abstract boolean pollTask();

   @Inject(
      method = {"runAllTasks"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimasik$sliceReload(CallbackInfo var1) {
      if (depth <= 0 && !UnhookState.诶Б() && (Object)this instanceof Minecraft var2 && var2.isGameLoadFinished() && var2.gui.overlay() instanceof LoadingOverlay) {
         depth++;

         try {
            long var8 = System.nanoTime() + 5000000L;

            while (System.nanoTime() < var8 && this.pollTask()) {
            }
         } finally {
            depth--;
         }

         var1.cancel();
      }
   }
}
