package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.LightCoordsUtil.BrightnessGetter;
import net.minecraft.world.level.BlockAndLightGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.DimasikClient;
import sg.ec.render.FullBrightModule;

@Mixin({LightCoordsUtil.class})
public class LightCoordsUtilMixin {
   @Inject(
      method = {"getLightCoords(Lnet/minecraft/util/LightCoordsUtil$BrightnessGetter;Lnet/minecraft/world/level/BlockAndLightGetter;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;)I"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void applyAdaptiveFullBright(
      BrightnessGetter var0, BlockAndLightGetter var1, BlockState var2, BlockPos var3, CallbackInfoReturnable<Integer> var4
   ) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         FullBrightModule var5 = DimasikClient.getInstance().getManagers().getModules().getFullBright();
         if (var5 != null) {
            var4.setReturnValue(var5.applyDynamicLight((Integer)var4.getReturnValue(), var3));
         }
      }
   }
}
