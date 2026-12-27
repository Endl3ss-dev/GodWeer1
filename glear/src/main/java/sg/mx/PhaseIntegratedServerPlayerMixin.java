package sg.mx;

import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.movement.PhaseModule;
import sg.ec.movement.PhaseServerState;

@Mixin(ServerPlayer.class)
public abstract class PhaseIntegratedServerPlayerMixin {
   @Inject(method = {"tick"}, at = {@At("HEAD")})
   private void glear$applyPhaseCollisionState(CallbackInfo callback) {
      ServerPlayer player = (ServerPlayer)(Object)this;
      PhaseServerState.apply(
         player,
         PhaseModule.isIntegratedServerPhaseActive(player.getUUID())
      );
   }
}
