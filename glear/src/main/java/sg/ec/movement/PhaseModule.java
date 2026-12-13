package sg.ec.movement;

import java.util.UUID;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import sg.ec.EventListener;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.MovementInputEvent;
import sg.ec.PacketReceiveEvent;
import sg.ec.PlayerTickEvent;

/** One sneak edge moves down one block; the integrated-server player shares the same phase state. */
public class PhaseModule extends Module {
   private static final String MODULE_NAME = "Phase";
   private static final String MODULE_DESCRIPTION = "В одиночной игре опускает на один блок за нажатие; прыжок выводит из блока";
   private static final double BLOCK_STEP = 1.0;
   private static final double EXIT_STEP = 0.10;

   private static volatile UUID integratedServerPhasePlayer;

   private boolean wasSneaking;
   private volatile boolean phased;
   private boolean exiting;
   private boolean savedLocalState;
   private boolean previousNoPhysics;
   private boolean previousNoGravity;
   private UUID phasePlayerId;
   private double entryX;
   private double entryY;
   private double entryZ;
   private double phaseY;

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
      this.savedLocalState = false;
      this.phasePlayerId = null;
      integratedServerPhasePlayer = null;
   }

   @Override
   public void onDisable() {
      if (this.phased
         && MC.player != null
         && this.phasePlayerId != null
         && this.phasePlayerId.equals(MC.player.getUUID())) {
         MC.player.setPos(this.entryX, this.entryY, this.entryZ);
         MC.player.setDeltaMovement(Vec3.ZERO);
      }

      this.stopPhasing();
      this.wasSneaking = false;
   }

   private void onMovementInput(MovementInputEvent event) {
      if (MC.player == null || MC.level == null) {
         this.wasSneaking = event.isSneaking();
         if (this.phased) {
            this.stopPhasing();
         }
         return;
      }

      boolean sneakPressed = event.isSneaking() && !this.wasSneaking;
      this.wasSneaking = event.isSneaking();

      if (sneakPressed
         && !this.exiting
         && !MC.player.isPassenger()
         && !MC.player.isSpectator()
         && MC.getSingleplayerServer() != null) {
         this.dropOneBlock();
      }

      if (!this.phased) {
         return;
      }

      event.setSneaking(false);
      if (event.isJumping()) {
         this.exiting = true;
      }
   }

   private void onPacketReceive(PacketReceiveEvent event) {
      if (!this.phased || !(event.getPacket() instanceof ClientboundPlayerPositionPacket)) {
         return;
      }

      // Let vanilla apply the correction and acknowledge its teleport id normally.
      MC.execute(this::stopPhasing);
   }

   private void dropOneBlock() {
      if (MC.player == null || MC.level == null || MC.getSingleplayerServer() == null || this.exiting) {
         return;
      }

      double currentY = this.phased ? this.phaseY : MC.player.getY();
      double nextY = currentY - BLOCK_STEP;
      AABB nextBody = MC.player.getBoundingBox()
         .move(0.0, nextY - MC.player.getY(), 0.0)
         .deflate(1.0E-4);

      if (!this.intersectsSolidBlock(nextBody)) {
         return;
      }

      if (!this.phased) {
         this.entryX = MC.player.getX();
         this.entryY = MC.player.getY();
         this.entryZ = MC.player.getZ();
         this.phasePlayerId = MC.player.getUUID();
         this.previousNoPhysics = MC.player.noPhysics;
         this.previousNoGravity = MC.player.isNoGravity();
         this.savedLocalState = true;
         this.phased = true;
         integratedServerPhasePlayer = this.phasePlayerId;
      }

      this.exiting = false;
      this.phaseY = nextY;
      MC.player.noPhysics = true;
      MC.player.setNoGravity(true);
      MC.player.setPos(MC.player.getX(), this.phaseY, MC.player.getZ());
      this.clearVerticalMotion();
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (!this.phased) {
         return;
      }

      if (MC.player == null
         || MC.level == null
         || MC.getSingleplayerServer() == null
         || this.phasePlayerId == null
         || !this.phasePlayerId.equals(MC.player.getUUID())) {
         this.stopPhasing();
         return;
      }

      MC.player.noPhysics = true;
      MC.player.setNoGravity(true);
      MC.player.fallDistance = 0.0F;

      if (!this.exiting) {
         if (Math.abs(MC.player.getY() - this.phaseY) > 1.0E-4) {
            MC.player.setPos(MC.player.getX(), this.phaseY, MC.player.getZ());
         }
         this.clearVerticalMotion();
         MC.player.setOnGround(true);
         return;
      }

      MC.player.setOnGround(false);
      this.clearVerticalMotion();
      MC.player.setPos(
         MC.player.getX(),
         MC.player.getY() + EXIT_STEP,
         MC.player.getZ()
      );

      if (!this.intersectsSolidBlock()) {
         this.stopPhasing();
      }
   }

   private void clearVerticalMotion() {
      Vec3 velocity = MC.player.getDeltaMovement();
      MC.player.setDeltaMovement(velocity.x, 0.0, velocity.z);
   }

   private void stopPhasing() {
      if (this.savedLocalState
         && MC.player != null
         && this.phasePlayerId != null
         && this.phasePlayerId.equals(MC.player.getUUID())) {
         MC.player.noPhysics = this.previousNoPhysics;
         MC.player.setNoGravity(this.previousNoGravity);
         MC.player.fallDistance = 0.0F;
      }

      this.savedLocalState = false;
      this.phased = false;
      this.exiting = false;
      this.phasePlayerId = null;
      integratedServerPhasePlayer = null;
   }

   private boolean intersectsSolidBlock() {
      return MC.player != null
         && MC.level != null
         && this.intersectsSolidBlock(MC.player.getBoundingBox().deflate(1.0E-4));
   }

   private boolean intersectsSolidBlock(AABB body) {
      return MC.level.getBlockCollisions(MC.player, body).iterator().hasNext();
   }
}
