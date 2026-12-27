package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.WebSlowdownState;

@Mixin({WebBlock.class})
public class WebBlockTrackingMixin {
   @Inject(
      method = {"entityInside"},
      at = {@At("HEAD")}
   )
   private void onEntityCollision(
      BlockState state, Level level, BlockPos position, Entity entity, InsideBlockEffectApplier effects, boolean isPrecise, CallbackInfo callback
   ) {
      ((WebSlowdownState)entity).dimas$setInWeb(true);
   }
}
