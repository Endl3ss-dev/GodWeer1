package sg.ec.movement;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;

/** Saves and restores integrated-server collision/gravity state while Phase is enabled. */
public final class PhaseServerState {
   private static final Map<UUID, SavedState> SAVED_STATES = new ConcurrentHashMap<>();

   private PhaseServerState() {
   }

   public static void apply(ServerPlayer player, boolean active) {
      UUID playerId = player.getUUID();

      if (active) {
         SAVED_STATES.computeIfAbsent(
            playerId,
            ignored -> new SavedState(player.noPhysics, player.isNoGravity())
         );

         player.noPhysics = true;
         player.setNoGravity(true);

         Vec3 velocity = player.getDeltaMovement();
         if (velocity.y != 0.0) {
            player.setDeltaMovement(velocity.x, 0.0, velocity.z);
         }
         player.fallDistance = 0.0F;
         return;
      }

      SavedState saved = SAVED_STATES.remove(playerId);
      if (saved != null) {
         player.noPhysics = saved.noPhysics;
         player.setNoGravity(saved.noGravity);
         player.fallDistance = 0.0F;
      }
   }

   private static final class SavedState {
      private final boolean noPhysics;
      private final boolean noGravity;

      private SavedState(boolean noPhysics, boolean noGravity) {
         this.noPhysics = noPhysics;
         this.noGravity = noGravity;
      }
   }
}
