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
// Ported from LiquidBounce LinearGeometry3.kt (561 lines), Kotlin -> Java 1:1 for the
// methods the scaffold port needs. See class javadoc for the omitted LB parts.
package sg.ec.math.geometry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.DoubleConsumer;

import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Shared contract for one-dimensional linear geometry in 3D space.
 *
 * <p>Implementations define their own valid parameter domain, while {@link #getAnchor()} and
 * {@link #getDirection()} always describe the shared supporting line equation
 * {@code anchor + direction * t}.</p>
 *
 * <p>Ported from LiquidBounce {@code LinearGeometry3.kt}. LB's {@code Ray} geometry and the
 * box-clipping helpers ({@code intersects}, {@code firstIntersectionWith}) were not needed by
 * the scaffold port and are omitted [!]; {@code getNearestPointTo(box/shape)} and
 * {@code getNearestPointsTo} are ported in full.</p>
 */
public interface LinearGeometry3 {

   double GEOMETRY_PARAMETER_EPSILON = 1e-9;

   /**
    * Parameter-zero point of this geometry.
    */
   Vec3 getAnchor();

   /**
    * Direction vector of the supporting line. Non-zero, not necessarily normalized.
    */
   Vec3 getDirection();

   /**
    * Returns the point at {@code parameter} if it belongs to this geometry's parameter domain,
    * {@code null} for out-of-domain or non-finite parameters.
    */
   default Vec3 pointAtOrNull(double parameter) {
      double normalized = domainOf(this).normalize(parameter);
      return Double.isNaN(normalized) ? null : pointAt(normalized);
   }

   /**
    * Returns the nearest point on this geometry to {@code point}.
    */
   default Vec3 getNearestPointTo(Vec3 point) {
      double parameter = domainOf(this).project(parameterFor(point));

      if (Double.isNaN(parameter)) {
         throw new IllegalStateException("Unable to project point " + point + " on geometry " + this);
      }

      return pointAt(parameter);
   }

   /**
    * Returns the squared distance from {@code point} to this geometry.
    */
   default double distanceToSqr(Vec3 point) {
      return getNearestPointTo(point).distanceToSqr(point);
   }

   /**
    * Returns the nearest point on this geometry to {@code shape} (already in world
    * coordinates — call {@link VoxelShape#move} for block-local shapes), or {@code null} if
    * the shape is empty.
    */
   default NearestPointResult getNearestPointTo(VoxelShape shape) {
      if (shape.isEmpty()) {
         return null;
      }

      NearestPointResult[] best = new NearestPointResult[1];

      shape.forAllBoxes((minX, minY, minZ, maxX, maxY, maxZ) -> {
         NearestPointResult result = getNearestPointTo(new AABB(minX, minY, minZ, maxX, maxY, maxZ));

         if (best[0] == null || result.distanceSquared() < best[0].distanceSquared() - GEOMETRY_PARAMETER_EPSILON) {
            best[0] = result;
         }
      });

      if (best[0] == null) {
         throw new IllegalStateException("Unable to find nearest point on geometry " + this);
      }

      return best[0];
   }

   /**
    * Returns the nearest point pair between this geometry and {@code other}, or {@code null}
    * when no finite candidate could be evaluated.
    */
   default NearestPoints getNearestPointsTo(LinearGeometry3 other) {
      Vec3 firstDirection = getDirection();
      Vec3 secondDirection = other.getDirection();
      ParameterDomain firstDomain = domainOf(this);
      ParameterDomain secondDomain = domainOf(other);

      double deltaX = getAnchor().x - other.getAnchor().x;
      double deltaY = getAnchor().y - other.getAnchor().y;
      double deltaZ = getAnchor().z - other.getAnchor().z;

      double a = firstDirection.dot(firstDirection);
      double b = firstDirection.dot(secondDirection);
      double c = secondDirection.dot(secondDirection);
      double d = firstDirection.x * deltaX + firstDirection.y * deltaY + firstDirection.z * deltaZ;
      double e = secondDirection.x * deltaX + secondDirection.y * deltaY + secondDirection.z * deltaZ;

      double determinant = a * c - b * b;
      // [firstParameter, secondParameter, bestDistance]
      double[] best = new double[]{Double.NaN, Double.NaN, Double.POSITIVE_INFINITY};

      BiConsumer<Double, Double> addCandidate = (firstCandidate, secondCandidate) -> {
         double firstParameter = firstDomain.normalize(firstCandidate);
         double secondParameter = secondDomain.normalize(secondCandidate);

         if (Double.isNaN(firstParameter) || Double.isNaN(secondParameter)) {
            return;
         }

         double dx = deltaX + firstDirection.x * firstParameter - secondDirection.x * secondParameter;
         double dy = deltaY + firstDirection.y * firstParameter - secondDirection.y * secondParameter;
         double dz = deltaZ + firstDirection.z * firstParameter - secondDirection.z * secondParameter;
         double distance = dx * dx + dy * dy + dz * dz;

         if (Double.isNaN(best[0]) || distance < best[2] - GEOMETRY_PARAMETER_EPSILON) {
            best[0] = firstParameter;
            best[1] = secondParameter;
            best[2] = distance;
         }
      };

      if (Math.abs(determinant) > GEOMETRY_PARAMETER_EPSILON) {
         addCandidate.accept((b * e - c * d) / determinant, (a * e - b * d) / determinant);
      }

      firstDomain.forEachFiniteBoundary(firstBoundary ->
         addCandidate.accept(firstBoundary, secondDomain.project((b * firstBoundary + e) / c)));

      secondDomain.forEachFiniteBoundary(secondBoundary ->
         addCandidate.accept(firstDomain.project((b * secondBoundary - d) / a), secondBoundary));

      addCandidate.accept(firstDomain.project(-d / a), 0.0);
      addCandidate.accept(0.0, secondDomain.project(e / c));

      if (Double.isNaN(best[0])) {
         return null;
      }

      return new NearestPoints(pointAt(best[0]), other.pointAt(best[1]));
   }

   /**
    * Returns the nearest point on this geometry to {@code box}.
    */
   default NearestPointResult getNearestPointTo(AABB box) {
      Vec3 position = getAnchor();
      Vec3 directionVector = getDirection();
      double px = position.x;
      double py = position.y;
      double pz = position.z;

      double dx = directionVector.x;
      double dy = directionVector.y;
      double dz = directionVector.z;

      List<Double> breakpointList = new ArrayList<>(6);

      if (!Mth.equal(dx, 0.0)) {
         addFinite(breakpointList, (box.minX - px) / dx);
         addFinite(breakpointList, (box.maxX - px) / dx);
      }
      if (!Mth.equal(dy, 0.0)) {
         addFinite(breakpointList, (box.minY - py) / dy);
         addFinite(breakpointList, (box.maxY - py) / dy);
      }
      if (!Mth.equal(dz, 0.0)) {
         addFinite(breakpointList, (box.minZ - pz) / dz);
         addFinite(breakpointList, (box.maxZ - pz) / dz);
      }

      double[] breakpoints = sortedUnique(breakpointList);

      ParameterDomain domain = domainOf(this);
      double[] best = new double[]{Double.NaN, Double.POSITIVE_INFINITY};

      DoubleConsumer evaluate = parameterCandidate -> {
         double parameter = domain.normalize(parameterCandidate);

         if (Double.isNaN(parameter)) {
            return;
         }

         double x = px + dx * parameter;
         double y = py + dy * parameter;
         double z = pz + dz * parameter;
         double distance = boxDistanceToSqr(box, x, y, z);

         if (Double.isNaN(best[0]) || distance < best[1] - GEOMETRY_PARAMETER_EPSILON) {
            best[0] = parameter;
            best[1] = distance;
         }
      };

      domain.forEachFiniteBoundary(evaluate);
      for (double breakpoint : breakpoints) {
         evaluate.accept(breakpoint);
      }

      List<Double> markerList = new ArrayList<>(8);

      for (double breakpoint : breakpoints) {
         if (breakpoint >= domain.lowerBound - GEOMETRY_PARAMETER_EPSILON
            && breakpoint <= domain.upperBound + GEOMETRY_PARAMETER_EPSILON) {
            markerList.add(breakpoint);
         }
      }

      domain.forEachFiniteBoundary(marker -> {
         if (marker >= domain.lowerBound - GEOMETRY_PARAMETER_EPSILON
            && marker <= domain.upperBound + GEOMETRY_PARAMETER_EPSILON) {
            markerList.add(marker);
         }
      });

      double[] markers = sortedUnique(markerList);

      double intervalStart = domain.lowerBound;
      for (double marker : markers) {
         evaluateInterval(box, domain, intervalStart, marker, position, directionVector, evaluate);
         intervalStart = marker;
      }

      evaluateInterval(box, domain, intervalStart, domain.upperBound, position, directionVector, evaluate);

      if (Double.isNaN(best[0])) {
         evaluate.accept(0.0);
      }

      if (Double.isNaN(best[0])) {
         throw new IllegalStateException("Unable to find nearest point on geometry " + this);
      }

      return new NearestPointResult(pointAt(best[0]), best[1]);
   }

   /**
    * Returns the point on the supporting line at {@code parameter} (no domain validation).
    */
   default Vec3 pointAt(double parameter) {
      return fma(getAnchor(), parameter, getDirection());
   }

   /**
    * Returns the unconstrained projection parameter of {@code point} on the supporting line.
    */
   default double parameterFor(Vec3 point) {
      return parameterFor(point.x, point.y, point.z);
   }

   /**
    * Returns the unconstrained projection parameter of the input position on the supporting line.
    */
   default double parameterFor(double x, double y, double z) {
      Vec3 direction = getDirection();
      Vec3 anchor = getAnchor();
      return (direction.x * (x - anchor.x) + direction.y * (y - anchor.y) + direction.z * (z - anchor.z))
         / direction.lengthSqr();
   }

   private static ParameterDomain domainOf(LinearGeometry3 geometry) {
      // LB's sealed `when (this)` over Line/Ray/LineSegment; Ray is not ported [!].
      return geometry instanceof LineSegment ? ParameterDomain.SEGMENT_01 : ParameterDomain.UNBOUNDED;
   }

   private static void evaluateInterval(
      AABB box,
      ParameterDomain domain,
      double start,
      double end,
      Vec3 position,
      Vec3 direction,
      DoubleConsumer evaluate
   ) {
      double intervalStart = Math.max(start, domain.lowerBound);
      double intervalEnd = Math.min(end, domain.upperBound);
      double sample = sampleOpenInterval(intervalStart, intervalEnd);

      if (Double.isNaN(sample)) {
         return;
      }

      Vec3 samplePoint = fma(position, sample, direction);

      double quadraticA = 0.0;
      double quadraticB = 0.0;

      for (Direction.Axis axis : Direction.Axis.values()) {
         double sampleCoordinate = samplePoint.get(axis);
         double directionCoordinate = direction.get(axis);
         double positionCoordinate = position.get(axis);

         if (sampleCoordinate < box.min(axis)) {
            quadraticA += directionCoordinate * directionCoordinate;
            quadraticB += directionCoordinate * (positionCoordinate - box.min(axis));
         } else if (sampleCoordinate > box.max(axis)) {
            quadraticA += directionCoordinate * directionCoordinate;
            quadraticB += directionCoordinate * (positionCoordinate - box.max(axis));
         }
      }

      if (Math.abs(quadraticA) <= GEOMETRY_PARAMETER_EPSILON) {
         evaluate.accept(sample);
         return;
      }

      double root = -quadraticB / quadraticA;

      if (inOpenInterval(root, intervalStart, intervalEnd)) {
         evaluate.accept(root);
      }
   }

   private static double sampleOpenInterval(double start, double end) {
      if (Double.isFinite(start) && Double.isFinite(end)) {
         return start < end - GEOMETRY_PARAMETER_EPSILON ? (start + end) * 0.5 : Double.NaN;
      }

      if (Double.isFinite(start)) {
         return start + 1.0;
      }

      if (Double.isFinite(end)) {
         return end - 1.0;
      }

      return 0.0;
   }

   private static boolean inOpenInterval(double value, double start, double end) {
      if (!Double.isFinite(value)) {
         return false;
      }

      boolean aboveLower = !Double.isFinite(start) || value > start + GEOMETRY_PARAMETER_EPSILON;
      boolean belowUpper = !Double.isFinite(end) || value < end - GEOMETRY_PARAMETER_EPSILON;
      return aboveLower && belowUpper;
   }

   private static void addFinite(List<Double> values, double value) {
      if (Double.isFinite(value)) {
         values.add(value);
      }
   }

   private static double[] sortedUnique(List<Double> values) {
      double[] array = new double[values.size()];

      for (int i = 0; i < array.length; i++) {
         array[i] = values.get(i);
      }

      Arrays.sort(array);

      int uniqueCount = 0;

      for (int i = 0; i < array.length; i++) {
         if (uniqueCount == 0 || array[i] != array[uniqueCount - 1]) {
            array[uniqueCount++] = array[i];
         }
      }

      return Arrays.copyOf(array, uniqueCount);
   }

   /**
    * LB {@code AABB.distanceToSqr(x, y, z)} extension — inlined to avoid API guessing.
    */
   private static double boxDistanceToSqr(AABB box, double x, double y, double z) {
      double dx = Math.max(Math.max(box.minX - x, x - box.maxX), 0.0);
      double dy = Math.max(Math.max(box.minY - y, y - box.maxY), 0.0);
      double dz = Math.max(Math.max(box.minZ - z, z - box.maxZ), 0.0);
      return Mth.lengthSquared(dx, dy, dz);
   }

   /**
    * LB {@code Vec3.fma(scale, other)} extension: {@code this + scale * other}.
    */
   static Vec3 fma(Vec3 base, double scale, Vec3 other) {
      return new Vec3(
         Math.fma(scale, other.x, base.x),
         Math.fma(scale, other.y, base.y),
         Math.fma(scale, other.z, base.z)
      );
   }

   /**
    * LB {@code Vec3.isLikelyZero}.
    */
   static boolean isLikelyZero(Vec3 vector) {
      return Mth.equal(vector.lengthSqr(), 0.0);
   }

   /**
    * LB {@code Vec3.normalizeIfNeeded(tolerance = 1e-4)}.
    */
   static Vec3 normalizeIfNeeded(Vec3 vector) {
      return Math.abs(vector.lengthSqr() - 1.0) < 1e-4 ? vector : vector.normalize();
   }

   /**
    * LB {@code requireValidDirection(direction)}.
    */
   static void requireValidDirection(Vec3 direction) {
      if (isLikelyZero(direction)) {
         throw new IllegalArgumentException("Direction should be not zero, actual: " + direction);
      }
   }

   /**
    * LB {@code data class NearestPointResult(point, distanceSquared)}.
    */
   record NearestPointResult(Vec3 point, double distanceSquared) {
   }

   /**
    * LB Kotlin {@code Pair<Vec3, Vec3>} from {@code getNearestPointsTo}:
    * {@code first} lies on the receiver, {@code second} on {@code other}.
    */
   record NearestPoints(Vec3 first, Vec3 second) {
   }

   /**
    * LB {@code ParameterDomain}: valid parameter range of a geometry.
    */
   enum ParameterDomain {
      UNBOUNDED(Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY),
      FORWARD(0.0, Double.POSITIVE_INFINITY),
      SEGMENT_01(0.0, 1.0);

      public final double lowerBound;
      public final double upperBound;

      ParameterDomain(double lowerBound, double upperBound) {
         this.lowerBound = lowerBound;
         this.upperBound = upperBound;
      }

      /**
       * @return {@code NaN} if the parameter is out of bounds
       */
      public double normalize(double parameter) {
         if (!Double.isFinite(parameter)) {
            return Double.NaN;
         }

         if (parameter < lowerBound - GEOMETRY_PARAMETER_EPSILON
            || parameter > upperBound + GEOMETRY_PARAMETER_EPSILON) {
            return Double.NaN;
         }

         return Math.max(lowerBound, Math.min(upperBound, parameter));
      }

      /**
       * @return {@code NaN} if the parameter is not finite, otherwise clamped
       */
      public double project(double parameter) {
         if (!Double.isFinite(parameter)) {
            return Double.NaN;
         }

         return Math.max(lowerBound, Math.min(upperBound, parameter));
      }

      public void forEachFiniteBoundary(DoubleConsumer action) {
         switch (this) {
            case UNBOUNDED -> {
            }
            case FORWARD -> action.accept(0.0);
            case SEGMENT_01 -> {
               action.accept(0.0);
               action.accept(1.0);
            }
         }
      }
   }
}
