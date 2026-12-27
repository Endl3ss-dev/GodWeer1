package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.misc.OptimizationModule;

@Mixin({Options.class})
public abstract class OptionsRenderDistanceMixin {
   @ModifyReturnValue(
      method = {"getEffectiveRenderDistance"},
      at = {@At("RETURN")}
   )
   private int dimasik$capRenderDistance(int distance) {
      return OptimizationModule.capRenderDistance(distance);
   }
}
