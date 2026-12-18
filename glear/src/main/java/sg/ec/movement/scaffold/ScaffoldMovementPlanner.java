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
// Ported from LiquidBounce ScaffoldMovementPlanner.kt (324 lines), Kotlin -> Java 1:1.
// LB ModuleDebug/debugGeometry/debugLastPlacedBlocks calls are omitted (section 4, no-op).
package sg.ec.movement.scaffold;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import sg.ec.DirectionalInput;
import sg.ec.math.Line;
import sg.ec.movement.ScaffoldMovementMath;

import static sg.ec.MinecraftAccess.MC;

/**
 * Estimates the line the player is trying to move on while scaffolding, preserving the
 * player's offset on the current support block until placed-block history provides a stable
 * line.
 */
public final class ScaffoldMovementPlanner {

   private ScaffoldMovementPlanner() {
   }

   private static final int MAX_LAST_PLACE_BLOCKS = 4;
   private static final float DIRECTION_HYSTERESIS_DEGREES = 30.0F;
   private static final double SUPPORT_SURFACE_EPSILON = 1.0E-3;
   private static final double SUPPORT_OVERLAP_HYSTERESIS = 0.02;

   private static final List<BlockPos> lastPlacedBlocks = new ArrayList<>(MAX_LAST_PLACE_BLOCKS);
   private static final double[] OFFSETS_TO_TRY = {0.301, 0.0, -0.301};

   private static BlockPos lastPosition;
   private static SupportReference lastSupportReference;
   private static float lastDirectionAngle = Float.NaN;

   /**
    * The support block the player stands on plus the player's horizontal offset from its centre.
    */
   public record SupportReference(BlockPos blockPos, double offsetX, double offsetZ) {
   }

   private record SupportCandidate(
      BlockPos blockPos,
      double overlapArea,
      double surfaceDelta,
      double horizontalDistanceToPlayerSqr
   ) implements Comparable<SupportCandidate> {

      @Override
      public int compareTo(SupportCandidate other) {
         if (this.surfaceDelta + SUPPORT_SURFACE_EPSILON < other.surfaceDelta) {
            return -1;
         }

         if (other.surfaceDelta + SUPPORT_SURFACE_EPSILON < this.surfaceDelta) {
            return 1;
         }

         if (this.overlapArea > other.overlapArea + SUPPORT_OVERLAP_HYSTERESIS) {
            return -1;
         }

         if (this.overlapArea + SUPPORT_OVERLAP_HYSTERESIS < other.overlapArea) {
            return 1;
         }

         if (this.horizontalDistanceToPlayerSqr < other.horizontalDistanceToPlayerSqr) {
            return -1;
         }

         if (this.horizontalDistanceToPlayerSqr > other.horizontalDistanceToPlayerSqr) {
            return 1;
         }

         return 0;
      }
   }

   /**
    * When using scaffold the player wants to follow the line and the scaffold should support
    * them in doing so. This function estimates the line the player is trying to move on while
    * preserving the player's offset on the current support block until placed block history can
    * provide a stable line.
    *
    * @return the optimal movement line, or {@code null} when no support block is found
    */
   public static Line getOptimalMovementLine(DirectionalInput directionalInput) {
      Vec3 direction = chooseDirection(
         ScaffoldMovementMath.getMovementDirectionOfInput(MC.player.getYRot(), directionalInput)
      );

      // Keep the current in-block offset so starting away from the block center does not snap
      // the line sideways.
      SupportReference supportReference = findSupportReferenceUnderPlayer();

      if (supportReference == null) {
         return null;
      }

      lastSupportReference = supportReference;

      Line lastBlocksLine = fitLinesThroughLastPlacedBlocks();

      // If the recent placements match the current movement direction, follow them. Otherwise
      // use the current support block as a fresh anchor because the user probably started a
      // new direction.
      Vec3 playerPosition = MC.player.position();
      Vec3 lineAnchor;

      if (lastBlocksLine != null && !divergesTooMuchFromDirection(lastBlocksLine, direction)) {
         lineAnchor = lastBlocksLine.getNearestPointTo(playerPosition);
      } else {
         lineAnchor = new Vec3(
            supportReference.blockPos().getX() + 0.5 + supportReference.offsetX(),
            playerPosition.y,
            supportReference.blockPos().getZ() + 0.5 + supportReference.offsetZ()
         );
      }

      // We try to make the player run on this line.
      return new Line(new Vec3(lineAnchor.x, playerPosition.y, lineAnchor.z), direction);
   }

   private static boolean divergesTooMuchFromDirection(Line lastBlocksLine, Vec3 direction) {
      return lastBlocksLine.getDirection().dot(direction) < 0.5; // cos(60deg)
   }

   /**
    * Tries to fit a line that goes through the last placed blocks. Currently only considers
    * the last two.
    */
   private static Line fitLinesThroughLastPlacedBlocks() {
      // Take the last 2 blocks placed
      if (lastPlacedBlocks.size() < 2) {
         return null;
      }

      BlockPos last = lastPlacedBlocks.get(lastPlacedBlocks.size() - 1);
      BlockPos secondToLast = lastPlacedBlocks.get(lastPlacedBlocks.size() - 2);

      Vec3 secondToLastCenter = Vec3.atBottomCenterOf(secondToLast);
      Vec3 lastCenter = Vec3.atBottomCenterOf(last);
      Vec3 avgPos = secondToLastCenter.add(lastCenter).scale(0.5);
      Vec3 dir = lastCenter.subtract(secondToLastCenter).normalize();

      // Calculate the average direction of the last placed blocks
      return new Line(avgPos, dir);
   }

   /**
    * Find the support block reference the player is currently standing on. It samples nearby
    * blocks below the player, ranks them by support surface height, hitbox overlap area, and
    * distance to the player, then keeps a stable previous choice when it is still close enough.
    */
   private static SupportReference findSupportReferenceUnderPlayer() {
      Map<BlockPos, SupportCandidate> candidates = collectSupportCandidates();

      if (candidates.isEmpty()) {
         lastSupportReference = null;
         lastPosition = null;
         return null;
      }

      SupportCandidate bestCandidate = null;

      for (SupportCandidate candidate : candidates.values()) {
         if (bestCandidate == null || candidate.compareTo(bestCandidate) < 0) {
            bestCandidate = candidate;
         }
      }

      if (bestCandidate == null) {
         return null;
      }

      SupportCandidate chosenCandidate = chooseStableSupportCandidate(candidates, bestCandidate);

      lastPosition = chosenCandidate.blockPos();

      Vec3 playerPosition = MC.player.position();

      return new SupportReference(
         chosenCandidate.blockPos(),
         playerPosition.x - (chosenCandidate.blockPos().getX() + 0.5),
         playerPosition.z - (chosenCandidate.blockPos().getZ() + 0.5)
      );
   }

   private static Map<BlockPos, SupportCandidate> collectSupportCandidates() {
      // Object2ObjectArrayMap keeps insertion order — LB relies on it for tie-breaking
      Object2ObjectArrayMap<BlockPos, SupportCandidate> candidates = new Object2ObjectArrayMap<>();

      for (double xOffset : OFFSETS_TO_TRY) {
         for (double zOffset : OFFSETS_TO_TRY) {
            Vec3 playerPosition = MC.player.position();
            BlockPos blockPos = BlockPos.containing(
               playerPosition.x + xOffset,
               playerPosition.y - 1.0,
               playerPosition.z + zOffset
            );

            if (candidates.containsKey(blockPos)) {
               continue;
            }

            BlockState state = blockState(blockPos);

            if (state == null) {
               continue;
            }

            VoxelShape collisionShape = state.getCollisionShape(MC.level, blockPos);

            if (!collisionShape.isEmpty()) {
               candidates.put(blockPos, createSupportCandidate(blockPos));
            }
         }
      }

      return candidates;
   }

   private static SupportCandidate chooseStableSupportCandidate(
      Map<BlockPos, SupportCandidate> candidates,
      SupportCandidate bestCandidate
   ) {
      BlockPos lastPlacedBlock = lastPlacedBlocks.isEmpty()
         ? null : lastPlacedBlocks.get(lastPlacedBlocks.size() - 1);
      SupportCandidate preferredLastPlaced = lastPlacedBlock == null
         ? null : candidates.get(lastPlacedBlock);
      SupportCandidate preferredLastPosition = lastPosition == null
         ? null : candidates.get(lastPosition);

      if (preferredLastPlaced != null && isStableComparedTo(preferredLastPlaced, bestCandidate)) {
         return preferredLastPlaced;
      }

      if (preferredLastPosition != null && isStableComparedTo(preferredLastPosition, bestCandidate)) {
         return preferredLastPosition;
      }

      return bestCandidate;
   }

   private static boolean isStableComparedTo(SupportCandidate candidate, SupportCandidate bestCandidate) {
      if (candidate.surfaceDelta() > bestCandidate.surfaceDelta() + SUPPORT_SURFACE_EPSILON) {
         return false;
      }

      if (candidate.overlapArea() + SUPPORT_OVERLAP_HYSTERESIS < bestCandidate.overlapArea()) {
         return false;
      }

      return true;
   }

   private static SupportCandidate createSupportCandidate(BlockPos blockPos) {
      AABB playerBoundingBox = MC.player.getBoundingBox();
      BlockState state = blockState(blockPos);
      VoxelShape collisionShape = state == null ? null : state.getCollisionShape(MC.level, blockPos);

      double[] bestSurfaceDelta = {Double.POSITIVE_INFINITY};
      double[] overlapAreaOnBestSurface = {0.0};

      if (collisionShape != null) {
         collisionShape.forAllBoxes((minX, minY, minZ, maxX, maxY, maxZ) -> {
            double boxMinX = blockPos.getX() + minX;
            double boxMaxX = blockPos.getX() + maxX;
            double boxMaxY = blockPos.getY() + maxY;
            double boxMinZ = blockPos.getZ() + minZ;
            double boxMaxZ = blockPos.getZ() + maxZ;

            double overlapX = Math.min(playerBoundingBox.maxX, boxMaxX)
               - Math.max(playerBoundingBox.minX, boxMinX);
            double overlapZ = Math.min(playerBoundingBox.maxZ, boxMaxZ)
               - Math.max(playerBoundingBox.minZ, boxMinZ);

            if (overlapX <= 0.0 || overlapZ <= 0.0) {
               return;
            }

            double surfaceDelta = Math.abs(playerBoundingBox.minY - boxMaxY);
            double overlapArea = overlapX * overlapZ;

            if (surfaceDelta + SUPPORT_SURFACE_EPSILON < bestSurfaceDelta[0]) {
               bestSurfaceDelta[0] = surfaceDelta;
               overlapAreaOnBestSurface[0] = overlapArea;
            } else if (Math.abs(surfaceDelta - bestSurfaceDelta[0]) <= SUPPORT_SURFACE_EPSILON) {
               overlapAreaOnBestSurface[0] += overlapArea;
            }
         });
      }

      Vec3 playerPosition = MC.player.position();

      return new SupportCandidate(
         blockPos,
         overlapAreaOnBestSurface[0],
         bestSurfaceDelta[0],
         horizontalDistanceToSqr(playerPosition, blockPos.getX() + 0.5, blockPos.getZ() + 0.5)
      );
   }

   /**
    * The player can move in a lot of directions. But there are only 8 directions which make
    * sense for scaffold to follow (NORTH, NORTH_EAST, EAST, etc.). This function chooses such
    * a direction based on the current angle. i.e. if we were looking like 30° to the right, we
    * would choose the direction NORTH_EAST (1.0, 0.0, 1.0). And scaffold would move diagonally
    * to the right. The last selected direction is kept while the input angle remains close
    * enough, which avoids oscillation near 8-way direction boundaries.
    *
    * @return normalized direction vector without y value
    */
   private static Vec3 chooseDirection(float currentAngle) {
      if (!Float.isNaN(lastDirectionAngle)
         && Mth.degreesDifferenceAbs(currentAngle, lastDirectionAngle) <= DIRECTION_HYSTERESIS_DEGREES) {
         return Vec3.directionFromRotation(0.0F, lastDirectionAngle);
      }

      // Transform the angle ([-180; 180]) to [0; 8]
      float currentDirection = currentAngle / 180.0F * 4 + 4;

      // Round the angle to the nearest integer, which represents the direction.
      float newDirectionNumber = Math.round(currentDirection);

      // Do this transformation backwards, and we have an angle that follows one of the 8
      // directions.
      float newDirectionAngle = Mth.wrapDegrees((newDirectionNumber - 4) / 4.0F * 180.0F);
      lastDirectionAngle = newDirectionAngle;

      return Vec3.directionFromRotation(0.0F, newDirectionAngle);
   }

   /**
    * Remembers the last placed blocks and removes old ones.
    */
   public static void trackPlacedBlock(BlockPos target) {
      if (!lastPlacedBlocks.isEmpty()
         && target.equals(lastPlacedBlocks.get(lastPlacedBlocks.size() - 1))) {
         return;
      }

      while (lastPlacedBlocks.size() >= MAX_LAST_PLACE_BLOCKS) {
         lastPlacedBlocks.remove(0);
      }

      lastPlacedBlocks.add(target);
   }

   public static void reset() {
      lastPosition = null;
      lastSupportReference = null;
      lastDirectionAngle = Float.NaN;
      lastPlacedBlocks.clear();
   }

   public static SupportReference getCurrentSupportReference() {
      return lastSupportReference;
   }

   private static BlockState blockState(BlockPos pos) {
      return MC.level == null ? null : MC.level.getBlockState(pos);
   }

   /**
    * LB {@code Vec3.horizontalDistanceToSqr(x, z)} extension.
    */
   private static double horizontalDistanceToSqr(Vec3 position, double x, double z) {
      return Mth.lengthSquared(position.x - x, position.z - z);
   }
}
