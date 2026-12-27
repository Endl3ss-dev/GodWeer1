package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BlockChangeAnimationRenderer;
import sg.ec.MixinModConditions;

@MixinModConditions({"sodium"})
@Pseudo
@Mixin(
   targets = {"net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer"},
   remap = false
)
public abstract class SodiumBlockChangeAnimationMixin {
   @Inject(
      method = {"renderModel"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimas$animateBlock(BlockStateModel model, BlockState blockState, BlockPos blockPos, BlockPos origin, CallbackInfo callback) {
      if (BlockChangeAnimationRenderer.Ц(blockPos, blockState)) {
         callback.cancel();
      }
   }
}
