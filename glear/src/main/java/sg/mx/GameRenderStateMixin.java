package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.state.GameRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.misc.OptimizationModule;

@Mixin({GameRenderState.class})
public abstract class GameRenderStateMixin {
   @ModifyReturnValue(
      method = {"useShaderTransparency"},
      at = {@At("RETURN")},
      require = 0
   )
   private boolean forceFastTransparency(boolean var1) {
      return OptimizationModule.allowShaderTransparency(var1);
   }
}
