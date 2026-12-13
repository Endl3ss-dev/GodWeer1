package sg.mx;

import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.movement.PhaseModule;

/** Applies the phase collision state to the host player's authoritative integrated-server entity. */
@Mixin(ServerPlayer.class)
public abstract class PhaseIntegratedServerPlayerMixin {
   @Unique
   private boolean glear$phaseOwnedNoPhysics;

   @Unique
   private boolean glear$previousNoPhysics;

   @Inject(method = {"tick"}, at = {@At("HEAD")})
   private void glear$applyPhaseCollisionState(CallbackInfo callback) {
      ServerPlayer player = (ServerPlayer)(Object)this;
      if (PhaseModule.isIntegratedServerPhaseActive(player.getUUID())) {
         if (!this.glear$phaseOwnedNoPhysics) {
            this.glear$previousNoPhysics = player.noPhysics;
            this.glear$phaseOwnedNoPhysics = true;
         }
         player.noPhysics = true;
      } else if (this.glear$phaseOwnedNoPhysics) {
         player.noPhysics = this.glear$previousNoPhysics;
         this.glear$phaseOwnedNoPhysics = false;
      }
   }
}
