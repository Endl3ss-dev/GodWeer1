package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.BlockQuadOutput;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BlockChangeAnimationRenderer;
import sg.ec.misc.OptimizationModule;
import sg.ec.VisualEffectEvent;
import sg.ec.VisualEffectQueries;

@Mixin({ModelBlockRenderer.class})
public abstract class ModelBlockRendererMixin {
   @Inject(
      method = {"tesselateBlock"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimasik$cullVegetation(
      BlockQuadOutput var1,
      float var2,
      float var3,
      float var4,
      BlockAndTintGetter var5,
      BlockPos var6,
      BlockState var7,
      BlockStateModel var8,
      long var9,
      CallbackInfo var11
   ) {
      if (BlockChangeAnimationRenderer.Ц(var6, var7)) {
         var11.cancel();
      } else if (var7.getBlock() instanceof VegetationBlock
         && (OptimizationModule.shouldSkipVegetation() || VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.GRASS))) {
         var11.cancel();
      }
   }
}
