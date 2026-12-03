package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Deque;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.LightUpdateBudget;

@Mixin({ClientLevel.class})
public abstract class ClientLevelLightBudgetMixin {
   private static final String dimasik$lightBudgetDisableProperty = new String("dimasik.optimization.disableLightBudget");
   @Shadow
   @Final
   private Deque<Runnable> lightUpdateQueue;
   @Unique
   private static final boolean dimasik$disabled = Boolean.getBoolean(dimasik$lightBudgetDisableProperty);

   @Inject(
      method = {"pollLightUpdates"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimasik$budgetLightUpdates(CallbackInfo callback) {
      if (!dimasik$disabled) {
         LightUpdateBudget.drain(this.lightUpdateQueue);
         callback.cancel();
      }
   }
}
