package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;

public final class BlockPathGeometry {
   private static final double Ны = 0.03;
   private static final Direction[] SEARCH_DIRECTIONS = new Direction[]{
      Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.UP
   };
   private static final double CONTIGUOUS_INTERVAL_EPSILON = 1.0E-7;
   private static final double BLOCK_MIN_INSET = 0.03;
   private static final double BLOCK_MAX_INSET = 0.03;
   private static final double AXIS_MOTION_EPSILON = 1.0E-9;
   private static final double MIN_OVERLAP_DURATION = 1.0E-7;
   private static final double LOWER_SAMPLE_HEIGHT_LIMIT = 0.2;
   private static final double LOWER_SAMPLE_HEIGHT_FRACTION = 0.2;
   private static final double UPPER_SAMPLE_HEIGHT_FRACTION = 0.8;
   private static final double VOLUME_MIN_X_INSET = 1.0E-5;
   private static final double VOLUME_MIN_Y_INSET = 1.0E-5;
   private static final double VOLUME_MIN_Z_INSET = 1.0E-5;
   private static final double VOLUME_MAX_X_INSET = 1.0E-5;
   private static final double VOLUME_MAX_Y_INSET = 1.0E-5;
   private static final double VOLUME_MAX_Z_INSET = 1.0E-5;
   private static final double LAYER_MIN_X_INSET = 1.0E-5;
   private static final double LAYER_MIN_Z_INSET = 1.0E-5;
   private static final double LAYER_MAX_X_INSET = 1.0E-5;
   private static final double LAYER_MAX_Z_INSET = 1.0E-5;

   private static BlockPathGeometry.OverlapInterval sweptOverlap(AABB startBounds, AABB endBounds, BlockPos blockPos, double enter, double exit) {
      double[] boundsMin = new double[]{startBounds.minX, startBounds.minY, startBounds.minZ};
      double[] boundsMax = new double[]{startBounds.maxX, startBounds.maxY, startBounds.maxZ};
      double[] axisMotion = new double[]{endBounds.minX - startBounds.minX, endBounds.minY - startBounds.minY, endBounds.minZ - startBounds.minZ};
      double[] blockMin = new double[]{(double)blockPos.getX(), (double)blockPos.getY(), (double)blockPos.getZ()};

      for (int axis = 0; axis < 3; axis++) {
         double nearDistance = blockMin[axis] + 0.03 - boundsMax[axis];
         double farDistance = blockMin[axis] + 1.0 - 0.03 - boundsMin[axis];
         if (Math.abs(axisMotion[axis]) < 1.0E-9) {
            if (nearDistance >= 0.0 || farDistance <= 0.0) {
               return null;
            }
         } else {
            double nearTime = nearDistance / axisMotion[axis];
            double farTime = farDistance / axisMotion[axis];
            enter = Math.max(enter, Math.min(nearTime, farTime));
            exit = Math.min(exit, Math.max(nearTime, farTime));
         }

         if (exit <= enter + 1.0E-7) {
            return null;
         }
      }

      return new BlockPathGeometry.OverlapInterval(enter, exit);
   }

   private static boolean testLayer(AABB bounds, double height, Predicate<BlockPos> predicate) {
      for (BlockPos position : BlockPos.betweenClosed(
         BlockPos.containing(bounds.minX + 1.0E-5, height, bounds.minZ + 1.0E-5), BlockPos.containing(bounds.maxX - 1.0E-5, height, bounds.maxZ - 1.0E-5)
      )) {
         if (predicate.test(position)) {
            return true;
         }
      }

      return false;
   }

   public static List<BlockPos> collectSweptBlocks(List<AABB> boxes, double startTick, double endTick) {
      LinkedHashSet positions = new LinkedHashSet();
      double clampedStartTick = Math.max(0.0, startTick);
      double clampedEndTick = Math.min(endTick, (double)(boxes.size() - 1));

      for (int tick = (int)Math.floor(clampedStartTick); (double)tick < clampedEndTick; tick++) {
         AABB startBounds = boxes.get(tick);
         AABB endBounds = boxes.get(tick + 1);
         BlockPos minBlock = BlockPos.containing(
            Math.min(startBounds.minX, endBounds.minX), Math.min(startBounds.minY, endBounds.minY), Math.min(startBounds.minZ, endBounds.minZ)
         );
         BlockPos maxBlock = BlockPos.containing(
            Math.max(startBounds.maxX, endBounds.maxX), Math.max(startBounds.maxY, endBounds.maxY), Math.max(startBounds.maxZ, endBounds.maxZ)
         );

         for (BlockPos position : BlockPos.betweenClosed(minBlock, maxBlock)) {
            if (!positions.contains(position)
               && sweptOverlap(startBounds, endBounds, position, Math.max(0.0, clampedStartTick - (double)tick), Math.min(1.0, clampedEndTick - (double)tick))
                  != null) {
               positions.add(position.immutable());
            }
         }
      }

      return new ArrayList<>(positions);
   }

   public static List<BlockPos> findReversePath(BlockPos start, int maxPathLength, Predicate<BlockPos> isTraversable, Predicate<BlockPos> isGoal) {
      if (!isTraversable.test(start)) {
         return List.of();
      } else {
         ArrayDeque queue = new ArrayDeque();
         HashSet visited = new HashSet();
         queue.add(List.of(start.immutable()));
         visited.add(start);
         int expandedPaths = 0;

         while (!queue.isEmpty() && expandedPaths++ < 64) {
            List path = (List)queue.removeFirst();
            BlockPos current = (BlockPos)path.getLast();
            if (isGoal.test(current)) {
               return new ArrayList<>(path.reversed());
            }

            if (path.size() < maxPathLength) {
               for (Direction direction : SEARCH_DIRECTIONS) {
                  BlockPos neighbor = current.relative(direction);
                  if (visited.add(neighbor) && isTraversable.test(neighbor)) {
                     ArrayList nextPath = new ArrayList(path);
                     nextPath.add(neighbor);
                     queue.addLast(nextPath);
                  }
               }
            }
         }

         return List.of();
      }
   }

   public static BlockPathGeometry.OverlapInterval findOverlapInterval(List<AABB> boxes, BlockPos blockPos, double startTick, double endTick) {
      double clampedStartTick = Math.max(0.0, startTick);
      double clampedEndTick = Math.min(endTick, (double)(boxes.size() - 1));
      BlockPathGeometry.OverlapInterval result = null;

      for (int tick = (int)Math.floor(clampedStartTick); (double)tick < clampedEndTick; tick++) {
         BlockPathGeometry.OverlapInterval overlap = sweptOverlap(
            boxes.get(tick), boxes.get(tick + 1), blockPos, Math.max(0.0, clampedStartTick - (double)tick), Math.min(1.0, clampedEndTick - (double)tick)
         );
         if (overlap == null) {
            if (result != null) {
               break;
            }
         } else {
            double enterTick = (double)tick + overlap.enter();
            double exitTick = (double)tick + overlap.exit();
            if (result != null && enterTick > result.exit() + 1.0E-7) {
               break;
            }

            result = new BlockPathGeometry.OverlapInterval(result == null ? enterTick : result.enter(), exitTick);
         }
      }

      return result;
   }

   private BlockPathGeometry() {
   }

   public static boolean anyBlockMatches(AABB bounds, Predicate<BlockPos> predicate) {
      for (BlockPos position : BlockPos.betweenClosed(
         BlockPos.containing(bounds.minX + 1.0E-5, bounds.minY + 1.0E-5, bounds.minZ + 1.0E-5),
         BlockPos.containing(bounds.maxX - 1.0E-5, bounds.maxY - 1.0E-5, bounds.maxZ - 1.0E-5)
      )) {
         if (predicate.test(position)) {
            return true;
         }
      }

      return false;
   }

   public static boolean bothHeightLayersMatch(AABB bounds, Predicate<BlockPos> predicate) {
      double lowerHeight = bounds.minY + Math.min(0.2, bounds.getYsize() * 0.2);
      double upperHeight = bounds.minY + bounds.getYsize() * 0.8;
      return testLayer(bounds, lowerHeight, predicate) && testLayer(bounds, upperHeight, predicate);
   }

   public static record OverlapInterval(double enter, double exit) {
   }
}
