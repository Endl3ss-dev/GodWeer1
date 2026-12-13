package sg.ec.movement;

import java.util.UUID;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.EventListener;
import sg.ec.MovementInputEvent;
import sg.ec.PacketReceiveEvent;
import sg.ec.PlayerTickEvent;

/**
 * A small client-side phase attempt: each fresh sneak press moves the player down one block;
 * jumping moves upward until the player clears the surrounding collision shapes.
 * A multiplayer server can still correct or reject these client-side movements.
 */
public class PhaseModule extends Module {
   private static final String MODULE_NAME = "Phase";
   private static final String MODULE_DESCRIPTION = "Приседанием опускает в блоки, прыжком поднимает обратно; сервер может корректировать позицию";
   private static final double BLOCK_STEP = 1.0;
   private static final double JUMP_LIFT = 0.42;
   private static volatile UUID integratedServerPhasePlayer;

   private boolean wasSneaking;
   private volatile boolean phased;
   private boolean exiting;
   private boolean ownsNoPhysics;

   private final EventListener<MovementInputEvent> inputListener = this::onMovementInput;
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private final EventListener<PacketReceiveEvent> packetReceiveListener = this::onPacketReceive;

   public PhaseModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
   }

   public static boolean isIntegratedServerPhaseActive(UUID playerId) {
      return playerId != null
         && MC.getSingleplayerServer() != null
         && playerId.equals(integratedServerPhasePlayer);
   }

   @Override
   public void onEnable() {
      this.wasSneaking = MC.options != null && MC.options.keyShift.isDown();
      this.phased = false;
      this.exiting = false;
      this.ownsNoPhysics = false;
      integratedServerPhasePlayer = null;
   }

   @Override
   public void onDisable() {
      this.restoreCollision();
      this.wasSneaking = false;
      this.phased = false;
      this.exiting = false;
      integratedServerPhasePlayer = null;
   }

   private void onMovementInput(MovementInputEvent event) {
      if (MC.player == null || MC.level == null) {
         this.wasSneaking = event.isSneaking();
         return;
      }

      boolean sneakPressed = event.isSneaking() && !this.wasSneaking;
      this.wasSneaking = event.isSneaking();

      if (sneakPressed && !MC.player.isPassenger() && !MC.player.isSpectator()) {
         this.dropOneBlock();
      }

      if (!this.phased) {
         return;
      }

      // Keep the collision bypass active for the full phase lifetime, not just the first input tick.
      if (this.ownsNoPhysics) {
         MC.player.noPhysics = true;
      }

      // Keep the ordinary sneak slowdown from fighting horizontal movement inside blocks.
      event.setSneaking(false);
      if (event.isJumping()) {
         this.exiting = true;
         Vec3 velocity = MC.player.getDeltaMovement();
         MC.player.setDeltaMovement(new Vec3(velocity.x, Math.max(velocity.y, JUMP_LIFT), velocity.z));
      }
   }

   private void onPacketReceive(PacketReceiveEvent event) {
      if (!this.phased || MC.player == null || !(event.getPacket() instanceof ClientboundPlayerPositionPacket correction)) {
         return;
      }

      PositionMoveRotation current = new PositionMoveRotation(
         MC.player.position(), MC.player.getDeltaMovement(), MC.player.getYRot(), MC.player.getXRot()
      );
      PositionMoveRotation destination = PositionMoveRotation.calculateAbsolute(current, correction.change(), correction.relatives());
      if (destination.position().distanceToSqr(MC.player.position()) > 64.0) {
         // Preserve explicit long-distance server teleports; ordinary collision corrections stay suppressed.
         MC.execute(this::stopPhasing);
         return;
      }

      // Keep the local phase state instead of accepting a correction that would eject the player.
      // On remote servers this can desynchronize the client; server-side movement remains authoritative.
      event.setCancelled(true);
      if (MC.player.connection != null) {
         MC.player.connection.send(new ServerboundAcceptTeleportationPacket(correction.id()));
      }
   }

   private void dropOneBlock() {
      AABB nextBody = MC.player.getBoundingBox().move(0.0, -BLOCK_STEP, 0.0).deflate(1.0E-4);
      if (!this.intersectsSolidBlock(nextBody)) {
         return;
      }

      if (this.phased) {
         MC.player.setPos(MC.player.getX(), MC.player.getY() - BLOCK_STEP, MC.player.getZ());
         MC.player.setDeltaMovement(Vec3.ZERO);
         this.exiting = false;
         return;
      }

      // Do not interfere with another module that already owns noPhysics.
      this.ownsNoPhysics = !MC.player.noPhysics;
      MC.player.setPos(MC.player.getX(), MC.player.getY() - BLOCK_STEP, MC.player.getZ());
      MC.player.setDeltaMovement(Vec3.ZERO);
      MC.player.noPhysics = true;
      this.phased = true;
      integratedServerPhasePlayer = MC.player.getUUID();
      this.exiting = false;
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (!this.phased || MC.player == null || MC.level == null) {
         return;
      }

      if (this.ownsNoPhysics) {
         MC.player.noPhysics = true;
      }

      if (this.exiting) {
         Vec3 velocity = MC.player.getDeltaMovement();
         MC.player.setDeltaMovement(new Vec3(velocity.x, Math.max(velocity.y, JUMP_LIFT), velocity.z));
         if (!this.intersectsSolidBlock()) {
            this.stopPhasing();
         }
      }
   }

   private void stopPhasing() {
      this.restoreCollision();
      this.phased = false;
      this.exiting = false;
      integratedServerPhasePlayer = null;
   }

   private boolean intersectsSolidBlock() {
      return this.intersectsSolidBlock(MC.player.getBoundingBox().deflate(1.0E-4));
   }

   private boolean intersectsSolidBlock(AABB body) {
      return MC.level.getBlockCollisions(MC.player, body).iterator().hasNext();
   }

   private void restoreCollision() {
      if (MC.player != null && this.ownsNoPhysics) {
         MC.player.noPhysics = false;
      }
      this.ownsNoPhysics = false;
   }
}
