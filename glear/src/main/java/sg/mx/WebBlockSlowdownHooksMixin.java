package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sg.ec.DimasikClient;
import sg.ec.StuckInBlockEvent;

@Mixin({WebBlock.class})
public class WebBlockSlowdownHooksMixin {
   @Redirect(
      method = {"entityInside"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;makeStuckInBlock(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/phys/Vec3;)V"
      )}
   )
   private void redirectWebSlowdown(
      Entity entity,
      BlockState state,
      Vec3 slowdown,
      BlockState blockState,
      Level level,
      BlockPos position,
      Entity affectedEntity,
      InsideBlockEffectApplier effects,
      boolean isPrecise
   ) {
      if (entity instanceof LocalPlayer) {
         StuckInBlockEvent event = new StuckInBlockEvent(slowdown, position);
         DimasikClient.getInstance().getEventBus().post(event);
         if (!event.isCancelled()) {
            affectedEntity.makeStuckInBlock(state, event.getSlowdown());
         }
      } else {
         affectedEntity.makeStuckInBlock(state, slowdown);
      }
   }
}
