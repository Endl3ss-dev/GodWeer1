/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015 - 2026 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
// Ported from LiquidBounce TargetFinding.kt (413 lines), Kotlin -> Java 1:1.
// LB PlacementPlan (uses HotbarItemSlot) is not ported — it is outside the scaffold scope
// and was not listed in plan item B2 [!].
package sg.ec.blockfind;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SupportType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import sg.ec.DimasikClient;
import sg.ec.OutgoingPlayerStateTracker;
import sg.ec.Rotation;
import sg.ec.math.Line;
import sg.ec.math.geometry.AlignedFace;
import sg.ec.math.geometry.LinearGeometry3;

import static sg.ec.MinecraftAccess.MC;

/**
 * Finds the best block placement target (block pos, face and point to click) for a position
 * that wants a block underneath it.
 */
public final class TargetFinding {

   private TargetFinding() {
   }

   /**
    * Parameters used when generating a targeting plan for a block placement.
    */
   public record BlockPlacementTargetFindingOptions(
      BlockOffsetOptions offsetOptions,
      FaceHandlingOptions faceHandlingOptions,
      ItemStack stackToPlaceWith,
      PlayerLocationOnPlacement playerLocationOnPlacement
   ) {

      /**
       * Ranks offsets by how close the resulting block is to {@code line} (negated, so the
       * caller's descending sort puts the closest block first).
       */
      public static Comparator<BlockPos> leastBlockDistanceToLine(Line line) {
         return Comparator.comparingDouble((BlockPos blockPos) -> {
            VoxelShape shape = outlineShape(blockPos).move(blockPos);

            if (shape.isEmpty()) {
               return -line.distanceToSqr(Vec3.atCenterOf(blockPos));
            }

            LinearGeometry3.NearestPointResult nearest = line.getNearestPointTo(shape);
            return nearest != null ? -nearest.distanceSquared() : -Double.POSITIVE_INFINITY;
         });
      }

      /**
       * Ranks offsets by how close the resulting block is to {@code pos} (negated — see
       * {@link #leastBlockDistanceToLine(Line)}).
       */
      public static Comparator<BlockPos> leastBlockDistanceToPos(Vec3 pos) {
         return Comparator.comparingDouble((BlockPos blockPos) -> {
            VoxelShape shape = outlineShape(blockPos).move(blockPos);

            if (shape.isEmpty()) {
               return -blockPos.distToCenterSqr(pos);
            }

            return -shapeDistanceToSqr(shape, pos);
         });
      }
   }

   /**
    * Offsets (to the target pos) which the targeting algorithm will consider, prioritized with
    * {@code priorityComparator}. An offset which ranks higher is prioritized.
    *
    * @param offsetsToInvestigate the offsets to investigate
    * @param priorityComparator   compares two offsets by their priority
    */
   public record BlockOffsetOptions(
      List<? extends Vec3i> offsetsToInvestigate,
      Comparator<BlockPos> priorityComparator
   ) {

      /**
       * LB companion {@code val Default}: no offsets, nearest block to the player first.
       */
      public static final BlockOffsetOptions Default = new BlockOffsetOptions(
         BlockPosOffsets.NO_OFFSET.getOffsets(),
         Comparator.comparingDouble((BlockPos blockPos) -> {
            Vec3 pos = MC.player.position();
            VoxelShape shape = outlineShape(blockPos).move(blockPos);

            if (shape.isEmpty()) {
               return -blockPos.distToCenterSqr(pos);
            }

            return -shapeDistanceToSqr(shape, pos);
         })
      );
   }

   /**
    * Decides how scaffold processes the faces of the considered target blocks.
    *
    * @param facePositionFactory     given a face, yields a point on the face to target
    * @param considerFacingAwayFaces whether faces pointing away from the camera are considered
    * (the expand-scaffold, for example, needs them)
    */
   public static final class FaceHandlingOptions {

      private final FaceTargetPositionFactory facePositionFactory;
      private final boolean considerFacingAwayFaces;

      public FaceHandlingOptions(FaceTargetPositionFactory facePositionFactory) {
         this(facePositionFactory, false);
      }

      public FaceHandlingOptions(FaceTargetPositionFactory facePositionFactory, boolean considerFacingAwayFaces) {
         this.facePositionFactory = facePositionFactory;
         this.considerFacingAwayFaces = considerFacingAwayFaces;
      }

      public FaceTargetPositionFactory getFacePositionFactory() {
         return this.facePositionFactory;
      }

      public boolean isConsiderFacingAwayFaces() {
         return this.considerFacingAwayFaces;
      }
   }

   /**
    * Contains information about where the player will be <em>on placement</em>.
    */
   public static final class PlayerLocationOnPlacement {

      private final Vec3 position;
      private final Pose pose;

      public PlayerLocationOnPlacement(Vec3 position) {
         this(position, MC.player.getPose());
      }

      public PlayerLocationOnPlacement(Vec3 position, Pose pose) {
         this.position = position;
         this.pose = pose;
      }

      public Vec3 getPosition() {
         return this.position;
      }

      public Pose getPose() {
         return this.pose;
      }

      public float getEyeHeight() {
         return MC.player.getEyeHeight(this.pose);
      }

      public Vec3 getEyePos() {
         return this.position.add(0.0, this.getEyeHeight(), 0.0);
      }
   }

   /**
    * A draft of a block placement: the block the player clicks and the face to click on.
    * May not be the target pos — a neighboring block must be interacted with to place there.
    */
   private record BlockTargetPlan(BlockPos blockPosToInteractWith, Direction interactionDirection) {

      /**
       * The center on the target block face. Note: no check for raycast!
       */
      Vec3 targetPositionOnBlock() {
         return centerOnSide(new AABB(this.blockPosToInteractWith), this.interactionDirection);
      }

      /**
       * Cosine of the angle between the expected player's eye position and the normal of the
       * targeted face.
       */
      double calculateAngleToPlayerEyeCosine(Vec3 eyePos) {
         Vec3 deltaToPlayerPos = eyePos.subtract(this.targetPositionOnBlock());
         return deltaToPlayerPos.dot(this.interactionDirection.getUnitVec3()) / deltaToPlayerPos.length();
      }
   }

   private enum BlockTargetingMode {
      PLACE_AT_NEIGHBOR,
      REPLACE_EXISTING_BLOCK
   }

   private record PointOnFace(AlignedFace face, Direction side, Vec3 point) {
   }

   /**
    * @return the best placement target for {@code pos}, or {@code null} when none of the
    * investigated offsets can be placed
    */
   public static BlockPlacementTarget findBestBlockPlacementTarget(
      BlockPos pos,
      BlockPlacementTargetFindingOptions options
   ) {
      BlockState state = stateOrEmpty(pos);

      // We cannot place blocks when there is already a block at that position
      if (isBlockSolid(state, pos)) {
         return null;
      }

      List<Vec3i> offsetsToInvestigate = new ArrayList<>(options.offsetOptions().offsetsToInvestigate());

      // Sort DESCENDING! (LB compares pos + b against pos + a)
      offsetsToInvestigate.sort((a, b) ->
         options.offsetOptions().priorityComparator().compare(pos.offset(b), pos.offset(a)));

      for (Vec3i offset : offsetsToInvestigate) {
         BlockPos posToInvestigate = pos.offset(offset);
         BlockState blockStateToInvestigate = stateOrEmpty(posToInvestigate);

         // Already a block in that position?
         if (isBlockSolid(blockStateToInvestigate, posToInvestigate)) {
            continue;
         }

         // No block at the target position yet → interact with a neighbor; otherwise replace
         BlockTargetingMode targetMode = blockStateToInvestigate.isAir()
            || !blockStateToInvestigate.getFluidState().isEmpty()
            ? BlockTargetingMode.PLACE_AT_NEIGHBOR
            : BlockTargetingMode.REPLACE_EXISTING_BLOCK;

         // Check if we can actually replace the block?
         if (targetMode == BlockTargetingMode.REPLACE_EXISTING_BLOCK
            && !canBeReplacedWith(blockStateToInvestigate, posToInvestigate, options.stackToPlaceWith())) {
            continue;
         }

         BlockTargetPlan targetPlan = findBestTargetPlanForTargetPosition(posToInvestigate, targetMode, options);

         if (targetPlan == null) {
            continue;
         }

         BlockPos currPos = targetPlan.blockPosToInteractWith();

         // We found the optimal block/face to place at — now find a point on the face.
         PointOnFace pointOnFace = findTargetPointOnFace(stateOrEmpty(currPos), currPos, targetPlan, options);

         if (pointOnFace == null) {
            continue;
         }

         Vec3 interactionPoint = pointOnFace.point().add(currPos.getX(), currPos.getY(), currPos.getZ());
         Rotation rotation = Rotation.lookingAt(interactionPoint, options.playerLocationOnPlacement().getEyePos());

         return new BlockPlacementTarget(
            currPos,
            posToInvestigate,
            pointOnFace.side(),
            interactionPoint,
            pointOnFace.face().getFrom().y + currPos.getY(),
            rotation
         );
      }

      return null;
   }

   /**
    * LB {@code RotationManager.serverRotation} — the rotation the server knows.
    *
    * <p>[!] LB switches to {@code theoreticalServerRotation} while fake-lagging or frozen;
    * the freeze branch cannot exist (no Freeze module in glear, section 4) and the fake-lag
    * switch is not ported — the outgoing (actually sent) rotation is always used.</p>
    */
   static Rotation serverRotation() {
      OutgoingPlayerStateTracker outgoing = DimasikClient.getInstance().getServices().getOutgoingPlayerState();
      return new Rotation(outgoing.getYaw(), outgoing.getPitch());
   }

   private static BlockTargetPlan findBestTargetPlanForTargetPosition(
      BlockPos posToInvestigate,
      BlockTargetingMode mode,
      BlockPlacementTargetFindingOptions targetFindingOptions
   ) {
      Vec3 playerEyePositionOnPlacement = targetFindingOptions.playerLocationOnPlacement().getEyePos();

      List<BlockTargetPlan> options = new ArrayList<>(6);

      for (Direction direction : Direction.values()) {
         BlockTargetPlan targetPlan = getTargetPlanForPositionAndDirection(posToInvestigate, direction, mode);

         if (targetPlan == null) {
            continue;
         }

         // Check if the target face is pointing away from the player
         if (!targetFindingOptions.faceHandlingOptions().isConsiderFacingAwayFaces()
            && targetPlan.calculateAngleToPlayerEyeCosine(playerEyePositionOnPlacement) < 0) {
            continue;
         }

         options.add(targetPlan);
      }

      if (options.isEmpty()) {
         return null;
      }

      Rotation currentRotation = serverRotation();

      BlockTargetPlan best = null;
      double bestDeltaLength = Double.POSITIVE_INFINITY;

      for (BlockTargetPlan option : options) {
         Rotation targetRotation = Rotation.lookingAt(option.targetPositionOnBlock(), playerEyePositionOnPlacement);
         double deltaLength = currentRotation.rotationDeltaLengthTo(targetRotation);

         if (best == null || deltaLength < bestDeltaLength) {
            best = option;
            bestDeltaLength = deltaLength;
         }
      }

      return best;
   }

   /**
    * @return {@code null} if it is impossible to target the block with the given parameters
    */
   private static BlockTargetPlan getTargetPlanForPositionAndDirection(
      BlockPos pos,
      Direction direction,
      BlockTargetingMode mode
   ) {
      return switch (mode) {
         case PLACE_AT_NEIGHBOR -> {
            BlockPos currPos = pos.relative(direction.getOpposite());
            BlockState currState = state(currPos);

            if (currState == null || currState.canBeReplaced()) {
               yield null;
            }

            yield new BlockTargetPlan(currPos, direction);
         }
         case REPLACE_EXISTING_BLOCK -> new BlockTargetPlan(pos, direction);
      };
   }

   private static final Comparator<PointOnFace> COMPARATOR_POINT_ON_FACE =
      Comparator.comparingDouble((PointOnFace point) ->
         point.point().subtract(0.5, 0.5, 0.5).multiply(point.side().getUnitVec3()).lengthSqr())
         .thenComparingDouble(point -> point.point().y);

   private static PointOnFace findTargetPointOnFace(
      BlockState currState,
      BlockPos currPos,
      BlockTargetPlan targetPlan,
      BlockPlacementTargetFindingOptions options
   ) {
      List<AABB> shapeBBs = currState.getShape(MC.level, currPos, CollisionContext.of(MC.player)).toAabbs();

      PointOnFace best = null;

      for (AABB box : shapeBBs) {
         AlignedFace face = getFace(box, targetPlan.interactionDirection());

         AlignedFace searchFace = face;

         // Try to aim at the upper portion of the block which makes it easier to switch from
         // full blocks to half blocks
         if (searchFace.getTo().y >= 0.9) {
            AlignedFace truncated = searchFace.truncateY(0.6).requireNonEmpty();
            searchFace = truncated != null ? truncated : face;
         }

         Vec3 targetPos = options.faceHandlingOptions().getFacePositionFactory()
            .producePositionOnFace(searchFace, currPos);

         if (targetPos == null) {
            continue;
         }

         PointOnFace candidate = new PointOnFace(face, targetPlan.interactionDirection(), targetPos);

         if (best == null || COMPARATOR_POINT_ON_FACE.compare(candidate, best) > 0) {
            best = candidate;
         }
      }

      return best;
   }

   private static boolean isBlockSolid(BlockState state, BlockPos pos) {
      return state.isFaceSturdy(MC.level, pos, Direction.UP, SupportType.CENTER);
   }

   private static BlockState state(BlockPos pos) {
      return MC.level == null ? null : MC.level.getBlockState(pos);
   }

   private static BlockState stateOrEmpty(BlockPos pos) {
      BlockState state = state(pos);
      return state != null ? state : Blocks.VOID_AIR.defaultBlockState();
   }

   /**
    * LB {@code BlockPos.outlineShape}: the block box outline of the block at the position.
    */
   private static VoxelShape outlineShape(BlockPos pos) {
      BlockState state = state(pos);
      return state == null ? Shapes.empty() : state.getShape(MC.level, pos);
   }

   private static boolean canBeReplacedWith(BlockState state, BlockPos pos, ItemStack usedStack) {
      BlockPlaceContext placementContext = new BlockPlaceContext(
         MC.player,
         InteractionHand.MAIN_HAND,
         usedStack,
         new BlockHitResult(Vec3.atLowerCornerOf(pos), Direction.UP, pos, false)
      );

      return state.canBeReplaced(placementContext);
   }

   /**
    * Center of the {@code side} face of the box (LB {@code AABB.centerOnSide}).
    */
   private static Vec3 centerOnSide(AABB box, Direction side) {
      double cx = box.minX + (box.maxX - box.minX) * 0.5;
      double cy = box.minY + (box.maxY - box.minY) * 0.5;
      double cz = box.minZ + (box.maxZ - box.minZ) * 0.5;

      return switch (side) {
         case DOWN -> new Vec3(cx, box.minY, cz);
         case UP -> new Vec3(cx, box.maxY, cz);
         case NORTH -> new Vec3(cx, cy, box.minZ);
         case SOUTH -> new Vec3(cx, cy, box.maxZ);
         case WEST -> new Vec3(box.minX, cy, cz);
         case EAST -> new Vec3(box.maxX, cy, cz);
      };
   }

   /**
    * The face of the box facing {@code direction} (LB {@code AABB.getFace}).
    */
   private static AlignedFace getFace(AABB box, Direction direction) {
      return switch (direction) {
         case DOWN -> new AlignedFace(
            new Vec3(box.minX, box.minY, box.minZ),
            new Vec3(box.maxX, box.minY, box.maxZ)
         );
         case UP -> new AlignedFace(
            new Vec3(box.minX, box.maxY, box.minZ),
            new Vec3(box.maxX, box.maxY, box.maxZ)
         );
         case SOUTH -> new AlignedFace(
            new Vec3(box.minX, box.minY, box.maxZ),
            new Vec3(box.maxX, box.maxY, box.maxZ)
         );
         case NORTH -> new AlignedFace(
            new Vec3(box.minX, box.minY, box.minZ),
            new Vec3(box.maxX, box.maxY, box.minZ)
         );
         case EAST -> new AlignedFace(
            new Vec3(box.maxX, box.minY, box.minZ),
            new Vec3(box.maxX, box.maxY, box.maxZ)
         );
         case WEST -> new AlignedFace(
            new Vec3(box.minX, box.minY, box.minZ),
            new Vec3(box.minX, box.maxY, box.maxZ)
         );
      };
   }

   /**
    * LB {@code VoxelShape.distanceToSqr(position)} extension.
    */
   private static double shapeDistanceToSqr(VoxelShape shape, Vec3 position) {
      Optional<Vec3> closest = shape.closestPointTo(position);
      return closest.isPresent() ? closest.get().distanceToSqr(position) : Double.POSITIVE_INFINITY;
   }
}
