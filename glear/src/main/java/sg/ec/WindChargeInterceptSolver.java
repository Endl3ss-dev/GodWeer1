package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Optional;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class WindChargeInterceptSolver {
   public static final double Нф = 1.5;
   public static final int с0 = 0;
   private static final double MAX_FLIGHT_TICKS = 40.0;
   private static final double CENTER_HEIGHT_FRACTION = 0.5;
   private static final double UPPER_HEIGHT_FRACTION = 0.72;
   private static final double LOWER_HEIGHT_FRACTION = 0.28;
   private static final double SEARCH_TICK_BOUNDARY_EPSILON = 1.0E-8;
   private static final double PROJECTILE_SPEED_SQUARED = 2.25;
   private static final double QUADRATIC_CROSS_SCALE = 2.0;
   private static final double MIN_FLIGHT_TICKS = 1.0E-6;
   private static final double INTERVAL_START_EPSILON = 1.0E-7;
   private static final double INTERVAL_END_EPSILON = 1.0E-7;
   private static final double PROJECTILE_SPEED = 1.5;
   private static final double SPEED_MATCH_EPSILON = 1.0E-5;
   private static final double PATH_PROJECTILE_SPEED = 1.5;
   private static final double QUADRATIC_COEFFICIENT_EPSILON = 1.0E-10;
   private static final double LINEAR_COEFFICIENT_EPSILON = 1.0E-10;
   private static final double DISCRIMINANT_PRODUCT_SCALE = 4.0;
   private static final double STABLE_ROOT_SCALE = -0.5;
   private static final double STABLE_ROOT_EPSILON = 1.0E-12;
   private static final double DOUBLE_ROOT_SCALE = 2.0;
   private static final double PATH_TICK_BOUNDARY_EPSILON = 1.0E-8;
   private static final double SEGMENT_LENGTH_EPSILON = 1.0E-9;
   private static final double HIT_DISTANCE_EPSILON = 1.0E-6;
   private static final double OBSTRUCTION_DISTANCE_EPSILON = 1.0E-6;
   private static final double CENTER_X_SCALE = 0.5;
   private static final double CENTER_Z_SCALE = 0.5;

   private boolean canReachTarget(
      Vec3 origin,
      Vec3 velocity,
      List<AABB> targetBoxes,
      double leadTicks,
      double flightTicks,
      WindChargeInterceptSolver.ObstructionDistance obstructionDistance
   ) {
      double elapsedTicks = 0.0;

      while (elapsedTicks < flightTicks) {
         double nextTick = Math.min(flightTicks, Math.floor(leadTicks + elapsedTicks + 1.0E-8) + 1.0 - leadTicks);
         if (nextTick <= elapsedTicks) {
            return false;
         }

         Vec3 segmentStart = origin.add(velocity.scale(elapsedTicks));
         Vec3 segmentEnd = origin.add(velocity.scale(nextTick));
         AABB startBounds = MotionProjection.interpolateBounds(targetBoxes, leadTicks + elapsedTicks);
         AABB endBounds = MotionProjection.interpolateBounds(targetBoxes, leadTicks + nextTick);
         Vec3 relativeEnd = segmentEnd.subtract(endBounds.getCenter().subtract(startBounds.getCenter()));
         Optional<Vec3> intersection = startBounds.clip(segmentStart, relativeEnd);
         if (startBounds.contains(segmentStart)) {
            return true;
         }

         if (intersection.isPresent()) {
            double relativeLength = segmentStart.distanceTo(relativeEnd);
            double hitFraction = relativeLength < 1.0E-9 ? 0.0 : segmentStart.distanceTo(intersection.get()) / relativeLength;
            Vec3 hitPosition = segmentStart.lerp(segmentEnd, hitFraction);
            return obstructionDistance.distance(segmentStart, hitPosition) + 1.0E-6 >= segmentStart.distanceTo(hitPosition);
         }

         if (obstructionDistance.distance(segmentStart, segmentEnd) + 1.0E-6 < segmentStart.distanceTo(segmentEnd)) {
            return false;
         }

         elapsedTicks = nextTick;
      }

      return false;
   }

   private static Vec3 pointAtHeight(AABB bounds, double heightFraction) {
      return new Vec3((bounds.minX + bounds.maxX) * 0.5, bounds.minY + bounds.getYsize() * heightFraction, (bounds.minZ + bounds.maxZ) * 0.5);
   }

   private static double[] solveQuadratic(double a, double b, double c) {
      if (Math.abs(a) < 1.0E-10) {
         return Math.abs(b) < 1.0E-10 ? new double[0] : new double[]{-c / b};
      } else {
         double discriminant = b * b - 4.0 * a * c;
         if (discriminant < 0.0) {
            return new double[0];
         } else {
            double stableNumerator = -0.5 * (b + Math.copySign(Math.sqrt(discriminant), b));
            return Math.abs(stableNumerator) < 1.0E-12 ? new double[]{-b / (2.0 * a)} : new double[]{stableNumerator / a, c / stableNumerator};
         }
      }
   }

   public WindChargeInterceptSolver.Solution solve(
      Vec3 origin, Vec3 inheritedVelocity, List<AABB> targetBoxes, double leadTicks, WindChargeInterceptSolver.ObstructionDistance obstructionDistance
   ) {
      if (Double.isFinite(origin.lengthSqr())
         && Double.isFinite(inheritedVelocity.lengthSqr())
         && Double.isFinite(leadTicks)
         && !(leadTicks < 0.0)
         && targetBoxes.size() >= 2) {
         double horizonTicks = Math.min(40.0, (double)(targetBoxes.size() - 1) - leadTicks);
         WindChargeInterceptSolver.Solution bestSolution = null;

         for (double heightFraction : new double[]{0.5, 0.72, 0.28}) {
            double intervalStart = 0.0;

            while (intervalStart < horizonTicks) {
               double intervalEnd = Math.min(horizonTicks, Math.floor(leadTicks + intervalStart + 1.0E-8) + 1.0 - leadTicks);
               if (intervalEnd <= intervalStart) {
                  break;
               }

               Vec3 targetStart = pointAtHeight(MotionProjection.interpolateBounds(targetBoxes, leadTicks + intervalStart), heightFraction);
               Vec3 targetVelocity = pointAtHeight(MotionProjection.interpolateBounds(targetBoxes, leadTicks + intervalEnd), heightFraction)
                  .subtract(targetStart)
                  .scale(1.0 / (intervalEnd - intervalStart));
               Vec3 relativeOrigin = targetStart.subtract(targetVelocity.scale(intervalStart)).subtract(origin);
               Vec3 relativeVelocity = targetVelocity.subtract(inheritedVelocity);
               double quadraticA = relativeVelocity.lengthSqr() - 2.25;
               double quadraticB = 2.0 * relativeOrigin.dot(relativeVelocity);
               double quadraticC = relativeOrigin.lengthSqr();

               for (double flightTicks : solveQuadratic(quadraticA, quadraticB, quadraticC)) {
                  if (Double.isFinite(flightTicks)
                     && !(flightTicks <= 1.0E-6)
                     && !(flightTicks < intervalStart - 1.0E-7)
                     && !(flightTicks > intervalEnd + 1.0E-7)
                     && (bestSolution == null || !(flightTicks >= bestSolution.flightTicks()))) {
                     Vec3 targetPosition = pointAtHeight(MotionProjection.interpolateBounds(targetBoxes, leadTicks + flightTicks), heightFraction);
                     Vec3 launchVelocity = targetPosition.subtract(origin).scale(1.0 / flightTicks).subtract(inheritedVelocity);
                     if (!(Math.abs(launchVelocity.length() - 1.5) > 1.0E-5)) {
                        float yaw = (float)Math.toDegrees(Math.atan2(-launchVelocity.x, launchVelocity.z));
                        float pitch = (float)(-Math.toDegrees(Math.atan2(launchVelocity.y, launchVelocity.horizontalDistance())));
                        WindChargeInterceptSolver.Solution solution = new WindChargeInterceptSolver.Solution(yaw, pitch, flightTicks);
                        if (this.canReachTarget(
                           origin, solution.direction().scale(1.5).add(inheritedVelocity), targetBoxes, leadTicks, flightTicks, obstructionDistance
                        )) {
                           bestSolution = solution;
                        }
                     }
                  }
               }

               intervalStart = intervalEnd;
            }

            if (bestSolution != null) {
               return bestSolution;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   @FunctionalInterface
   public interface ObstructionDistance {
      double distance(Vec3 var1, Vec3 var2);
   }

   public static record Solution(float yaw, float pitch, double flightTicks) {
      public Vec3 direction() {
         return Vec3.directionFromRotation(this.pitch, this.yaw).normalize();
      }
   }
}
