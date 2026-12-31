package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.ClientClockManager;
import net.minecraft.core.Holder;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.render.AmbienceModule;
import sg.ec.DimasikClient;

@Mixin({ClientClockManager.class})
public abstract class ClientClockManagerMixin {
   @ModifyReturnValue(
      method = {"getTotalTicks"},
      at = {@At("RETURN")}
   )
   private long dimasik$overrideWorldTime(long var1, Holder<WorldClock> var3) {
      if (!var3.is(WorldClocks.OVERWORLD)) {
         return var1;
      } else {
         DimasikClient var4 = DimasikClient.getInstance();
         if (var4 != null && var4.getManagers() != null && var4.getManagers().getModules() != null) {
            AmbienceModule var5 = var4.getManagers().getModules().getAmbience();
            return var5 == null ? var1 : var5.method_430__long(var1);
         } else {
            return var1;
         }
      }
   }
}
