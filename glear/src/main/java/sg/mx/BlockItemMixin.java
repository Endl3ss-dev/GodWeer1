package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.BlockChangeAnimationRenderer;

@Mixin({BlockItem.class})
public abstract class BlockItemMixin {
   @Inject(
      method = {"placeBlock"},
      at = {@At("RETURN")}
   )
   private void dimas$animatePlacement(BlockPlaceContext var1, BlockState var2, CallbackInfoReturnable<Boolean> var3) {
      if (var3.getReturnValueZ() && var1.getLevel().isClientSide()) {
         BlockChangeAnimationRenderer.method_32(
            var1.getLevel(), var1.getPlayer(), var1.getClickedPos(), var1.getLevel().getBlockState(var1.getClickedPos()), false
         );
      }
   }
}
