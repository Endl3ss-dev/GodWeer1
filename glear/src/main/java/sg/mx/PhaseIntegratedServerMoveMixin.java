package sg.mx;

import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.movement.PhaseModule;
import sg.ec.movement.PhaseServerState;

@Mixin(ServerGamePacketListenerImpl.class)
public abstract class PhaseIntegratedServerMoveMixin {
   @Shadow
   @Final
   public ServerPlayer player;

   @Inject(method = {"handleMovePlayer"}, at = {@At("HEAD")})
   private void glear$applyPhaseBeforeMove(
      ServerboundMovePlayerPacket packet,
      CallbackInfo callback
   ) {
      PhaseServerState.apply(
         this.player,
         PhaseModule.isIntegratedServerPhaseActive(this.player.getUUID())
      );
   }
}
