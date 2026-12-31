package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;
import sg.mx.MultiPlayerGameModeAccessor;

public class BlockerModule extends Module {
   private static final int Д必 = 3;
   private static final int ДП = 0;
   private static final float ДЫ = 0.0F;
   private static final double ар = 0.0;
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private final BlockerModule.PlacementRotation placementRotation = new BlockerModule.PlacementRotation();
   private final TargetBlockRaycaster raycaster = new TargetBlockRaycaster();
   private BlockPos anchorPosition;
   private BlockPos miningPosition;
   private int savedSelectedSlot = -1;
   private static final String MODULE_NAME = new String("Blocker");
   private static final String MODULE_DESCRIPTION = new String("Застраивает ноги обсидианом со всех сторон чтоб не бахали ");
   private static final double MINING_RANGE_SQUARED = 36.0;
   private static final double MINING_RAY_RANGE = 6.0;
   private static final double SUPPORT_CENTER_X = 0.5;
   private static final double FACE_OFFSET_X = 0.5;
   private static final double SUPPORT_CENTER_Y = 0.5;
   private static final double FACE_OFFSET_Y = 0.5;
   private static final double SUPPORT_CENTER_Z = 0.5;
   private static final double FACE_OFFSET_Z = 0.5;
   private static final double PLACEMENT_RANGE_SQUARED = 36.0;
   private static final float YAW_OFFSET_DEGREES = 90.0F;
   private static final float MIN_PITCH = -90.0F;
   private static final float MAX_PITCH = 90.0F;

   private BlockPos findSupportBlock(BlockPos target) {
      BlockPos[] neighbors = new BlockPos[]{target.below(), target.north(), target.south(), target.west(), target.east(), target.above()};

      for (BlockPos neighbor : neighbors) {
         BlockState state = MC.level.getBlockState(neighbor);
         if (!state.isAir() && state.isRedstoneConductor(MC.level, neighbor)) {
            return neighbor;
         }
      }

      return null;
   }

   private void mineAndReplace(BlockPos target, BlockState state) {
      Vec3 center = Vec3.atCenterOf(target);
      if (!(MC.player.getEyePosition().distanceToSqr(center) > 36.0)) {
         this.requestRotation(center);
         int toolSlot = TrackedInventoryActions.findBestHotbarToolSlot(state);
         if (toolSlot >= 0 && toolSlot <= 8) {
            this.saveSelectedSlot();
            if (MC.player.getInventory().selected != toolSlot) {
               MC.player.getInventory().selected = toolSlot;
               MC.gameMode.ensureHasSentCarriedItem();
            }
         }

         this.raycaster.setTarget(target);

         BlockHitResult hit;
         try {
            hit = this.raycaster.traceToCenter(target, 6.0);
         } finally {
            this.raycaster.clearTarget();
         }

         if (hit != null) {
            ((MultiPlayerGameModeAccessor)MC.gameMode).setBlockBreakingCooldown(0);
            boolean miningContinued = MC.gameMode.continueDestroyBlock(target, hit.getDirection());
            if (miningContinued) {
               MC.player.swing(InteractionHand.MAIN_HAND);
            }

            if (MC.level.getBlockState(target).canBeReplaced()) {
               this.miningPosition = null;
               this.restoreSelectedSlot();
               int obsidianSlot = this.findObsidianSlot();
               if (obsidianSlot != -1) {
                  this.placeObsidian(target, obsidianSlot);
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      this.anchorPosition = MC.player == null ? null : MC.player.blockPosition().immutable();
      this.miningPosition = null;
      this.savedSelectedSlot = -1;
      super.onEnable();
   }

   private int findObsidianSlot() {
      for (int slot = 0; slot < 9; slot++) {
         if (MC.player.getInventory().getItem(slot).is(Items.OBSIDIAN)) {
            return slot;
         }
      }

      return -1;
   }

   @Override
   public void onDisable() {
      if (MC.gameMode != null && MC.gameMode.isDestroying()) {
         MC.gameMode.stopDestroyBlock();
      }

      this.restoreSelectedSlot();
      DimasikClient.getInstance().getManagers().getRotationRequests().cancel(this.placementRotation);
      this.raycaster.clearTarget();
      this.anchorPosition = null;
      this.miningPosition = null;
      super.onDisable();
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player != null && MC.level != null && MC.gameMode != null && this.anchorPosition != null) {
         BlockPos[] positions = this.getSurroundPositions();
         if (!this.isSurroundComplete(positions)) {
            int obsidianSlot = this.findObsidianSlot();
            if (obsidianSlot != -1) {
               if (this.miningPosition != null) {
                  BlockState miningState = MC.level.getBlockState(this.miningPosition);
                  if (!miningState.is(Blocks.OBSIDIAN) && !miningState.canBeReplaced()) {
                     if (this.canMine(miningState, this.miningPosition)) {
                        this.mineAndReplace(this.miningPosition, miningState);
                        return;
                     }

                     this.miningPosition = null;
                  } else {
                     BlockPos completedPosition = this.miningPosition;
                     if (MC.gameMode.isDestroying()) {
                        MC.gameMode.stopDestroyBlock();
                     }

                     this.miningPosition = null;
                     this.restoreSelectedSlot();
                     if (miningState.canBeReplaced() && this.placeObsidian(completedPosition, obsidianSlot)) {
                        return;
                     }
                  }
               }

               for (BlockPos position : positions) {
                  BlockState state = MC.level.getBlockState(position);
                  if (!state.is(Blocks.OBSIDIAN)) {
                     if (!state.canBeReplaced()) {
                        if (this.canMine(state, position)) {
                           this.miningPosition = position.immutable();
                           this.mineAndReplace(this.miningPosition, state);
                           return;
                        }
                     } else if (this.placeObsidian(position, obsidianSlot)) {
                        return;
                     }
                  }
               }

               if (this.isSurroundComplete(positions)) {
               }
            }
         }
      }
   }

   private BlockPos[] getSurroundPositions() {
      return new BlockPos[]{
         this.anchorPosition.below(), this.anchorPosition.north(), this.anchorPosition.south(), this.anchorPosition.west(), this.anchorPosition.east()
      };
   }

   private void requestRotation(Vec3 target) {
      this.placementRotation.setTargetPosition(target);
      this.placementRotation.setDesiredRotation(this.calculateRotation(target));
      DimasikClient.getInstance().getManagers().getRotationRequests().request(this.placementRotation, 3, 40);
   }

   private boolean placeObsidian(BlockPos target, int slot) {
      BlockPos support = this.findSupportBlock(target);
      if (support == null) {
         return false;
      } else {
         Direction face = this.getSupportFace(target, support);
         Vec3 hitPosition = new Vec3(
            (double)support.getX() + 0.5 + (double)face.getStepX() * 0.5,
            (double)support.getY() + 0.5 + (double)face.getStepY() * 0.5,
            (double)support.getZ() + 0.5 + (double)face.getStepZ() * 0.5
         );
         if (MC.player.getEyePosition().distanceToSqr(hitPosition) > 36.0) {
            return false;
         } else {
            this.requestRotation(hitPosition);
            this.saveSelectedSlot();
            if (MC.player.getInventory().selected != slot) {
               MC.player.getInventory().selected = slot;
               MC.gameMode.ensureHasSentCarriedItem();
            }

            InteractionResult result = MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, new BlockHitResult(hitPosition, face, support, false));
            if (result.consumesAction()) {
               MC.player.swing(InteractionHand.MAIN_HAND);
            }

            this.restoreSelectedSlot();
            return result.consumesAction();
         }
      }
   }

   private Vector2f calculateRotation(Vec3 target) {
      Vec3 delta = target.subtract(MC.player.getEyePosition());
      double horizontalDistance = Math.hypot(delta.x, delta.z);
      float yaw = (float)Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90.0F;
      float pitch = (float)(-Math.toDegrees(Math.atan2(delta.y, horizontalDistance)));
      return new Vector2f(Mth.wrapDegrees(yaw), Mth.clamp(pitch, -90.0F, 90.0F));
   }

   public boolean isMining() {
      return this.miningPosition != null;
   }

   private void restoreSelectedSlot() {
      if (this.savedSelectedSlot != -1 && MC.player != null && MC.gameMode != null) {
         if (MC.player.getInventory().selected != this.savedSelectedSlot) {
            MC.player.getInventory().selected = this.savedSelectedSlot;
            MC.gameMode.ensureHasSentCarriedItem();
         }

         this.savedSelectedSlot = -1;
      }
   }

   private void saveSelectedSlot() {
      if (this.savedSelectedSlot == -1 && MC.player != null) {
         this.savedSelectedSlot = MC.player.getInventory().selected;
      }
   }

   public BlockerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
   }

   private boolean isSurroundComplete(BlockPos[] positions) {
      for (BlockPos position : positions) {
         BlockState state = MC.level.getBlockState(position);
         if (!state.is(Blocks.OBSIDIAN) && !state.is(Blocks.BEDROCK)) {
            return false;
         }
      }

      return true;
   }

   private boolean canMine(BlockState state, BlockPos position) {
      return !state.isAir() && state.getFluidState().isEmpty() && state.getDestroySpeed(MC.level, position) >= 0.0F && !state.is(Blocks.BEDROCK);
   }

   private Direction getSupportFace(BlockPos target, BlockPos support) {
      if (support.equals(target.below())) {
         return Direction.UP;
      } else if (support.equals(target.above())) {
         return Direction.DOWN;
      } else if (support.equals(target.north())) {
         return Direction.SOUTH;
      } else if (support.equals(target.south())) {
         return Direction.NORTH;
      } else if (support.equals(target.west())) {
         return Direction.EAST;
      } else {
         return support.equals(target.east()) ? Direction.WEST : Direction.UP;
      }
   }

   private static final class PlacementRotation extends RotationStrategy {
      private final Vector2f desiredRotation = new Vector2f();
      private static final float YAW_BUDGET_DEGREES = 180.0F;
      private static final float PITCH_BUDGET_DEGREES = 180.0F;
      private static final float MIN_PITCH = -90.0F;
      private static final float MAX_PITCH = 90.0F;

      @Override
      public Vector2f step(Vector2f current, Vector2f target) {
         float yawDelta = Mth.wrapDegrees(target.x - current.x);
         float pitchDelta = target.y - current.y;
         float totalDelta = Math.abs(yawDelta) + Math.abs(pitchDelta);
         float maxYawStep = totalDelta == 0.0F ? 0.0F : Math.abs(yawDelta / totalDelta) * 180.0F;
         float maxPitchStep = totalDelta == 0.0F ? 0.0F : Math.abs(pitchDelta / totalDelta) * 180.0F;
         float yaw = current.x + this.quantizeDelta(Mth.clamp(yawDelta, -maxYawStep, maxYawStep));
         float pitch = Mth.clamp(current.y + this.quantizeDelta(Mth.clamp(pitchDelta, -maxPitchStep, maxPitchStep)), -90.0F, 90.0F);
         return new Vector2f(yaw, pitch);
      }

      @Override
      public Vector2f getDesiredRotation() {
         return new Vector2f(this.desiredRotation);
      }

      private float quantizeDelta(float delta) {
         float step = MouseSensitivityMath.getRotationStep();
         return step <= 0.0F ? delta : MouseSensitivityMath.toMouseDeltaCount(delta) * step;
      }

      private PlacementRotation() {
         super(null);
         this.setCameraUnlocked(false);
      }

      private void setDesiredRotation(Vector2f rotation) {
         this.desiredRotation.set(rotation);
      }
   }
}
