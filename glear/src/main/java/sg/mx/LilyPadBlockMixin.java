package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LilyPadBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.ClientProtocolVersion;
import sg.ec.MixinModConditions;

@MixinModConditions({"viafabricplus"})
@Mixin({LilyPadBlock.class})
public abstract class LilyPadBlockMixin {
   @Inject(
      method = {"mayPlaceOn"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void legacyWaterSupport(BlockState var1, BlockGetter var2, BlockPos var3, CallbackInfoReturnable<Boolean> var4) {
      if (var2 instanceof ClientLevel) {
         ProtocolVersion var5 = ClientProtocolVersion.getTargetVersion();
         if (var5 != null && var5.olderThanOrEqualTo(ProtocolVersion.v1_21_11)) {
            FluidState var6 = var2.getFluidState(var3);
            if (var6.is(FluidTags.WATER) && var6.isSource() && !var6.is(FluidTags.SUPPORTS_LILY_PAD) && var2.getFluidState(var3.above()).isEmpty()) {
               var4.setReturnValue(true);
            }
         }
      }
   }
}
