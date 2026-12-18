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
// Ported from LiquidBounce AlignedFace.kt (162 lines), Kotlin -> Java 1:1.
package sg.ec.math.geometry;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/**
 * An axis-aligned face (a rectangle lying in a plane parallel to two axes).
 */
public final class AlignedFace {

   private final Vec3 from;
   private final Vec3 to;

   public AlignedFace(Vec3 from, Vec3 to) {
      this.from = new Vec3(
         Math.min(from.x, to.x),
         Math.min(from.y, to.y),
         Math.min(from.z, to.z)
      );
      this.to = new Vec3(
         Math.max(from.x, to.x),
         Math.max(from.y, to.y),
         Math.max(from.z, to.z)
      );
   }

   public Vec3 getFrom() {
      return this.from;
   }

   public Vec3 getTo() {
      return this.to;
   }

   public double getArea() {
      Vec3 dims = this.getDimensions();
      return dims.x * dims.y + dims.y * dims.z + dims.x * dims.z;
   }

   public Vec3 getCenter() {
      return this.from.lerp(this.to, 0.5);
   }

   public Vec3 getDimensions() {
      return new Vec3(
         this.to.x - this.from.x,
         this.to.y - this.from.y,
         this.to.z - this.from.z
      );
   }

   /**
    * @return {@code null} when the face is degenerate (zero area)
    */
   public AlignedFace requireNonEmpty() {
      return Mth.equal(this.getArea(), 0.0) ? null : this;
   }

   public AlignedFace truncateY(double minY) {
      return new AlignedFace(
         new Vec3(this.from.x, Math.max(this.from.y, minY), this.from.z),
         new Vec3(this.to.x, Math.max(this.to.y, minY), this.to.z)
      );
   }

   public AlignedFace clamp(AABB box) {
      return new AlignedFace(nearestOnBox(box, this.from), nearestOnBox(box, this.to));
   }

   public AlignedFace offset(Vec3 vec) {
      return new AlignedFace(this.from.add(vec), this.to.add(vec));
   }

   public AlignedFace offset(net.minecraft.core.Vec3i vec) {
      return new AlignedFace(
         this.from.add(vec.getX(), vec.getY(), vec.getZ()),
         this.to.add(vec.getX(), vec.getY(), vec.getZ())
      );
   }

   public Vec3 randomPointOnFace() {
      ThreadLocalRandom random = ThreadLocalRandom.current();

      return new Vec3(
         this.from.x == this.to.x ? this.from.x : random.nextDouble(this.from.x, this.to.x),
         this.from.y == this.to.y ? this.from.y : random.nextDouble(this.from.y, this.to.y),
         this.from.z == this.to.z ? this.from.z : random.nextDouble(this.from.z, this.to.z)
      );
   }

   /**
    * Clips {@code line} to this face.
    *
    * @return segment of the nearest points between the line and the two closest face edges,
    * or {@code null} when fewer than two edges yield a usable point
    */
   public LineSegment coerceInFace(LinearGeometry3 line) {
      List<EdgeHit> hits = new ArrayList<>(4);

      for (LineSegment edge : getEdges()) {
         LinearGeometry3.NearestPoints nearest = line.getNearestPointsTo(edge);

         if (nearest == null) {
            continue;
         }

         // LB: nearestPointOnFace.distanceToSqr(nearestPointOnLine) to nearestPointOnFace
         hits.add(new EdgeHit(nearest.second().distanceToSqr(nearest.first()), nearest.second()));
      }

      hits.sort(Comparator.comparingDouble(EdgeHit::distanceSquared));

      if (hits.size() < 2) {
         return null;
      }

      Vec3 p1 = hits.get(0).pointOnFace();
      Vec3 p2 = hits.get(1).pointOnFace();

      if (LinearGeometry3.isLikelyZero(p2.subtract(p1))) {
         return null;
      }

      return new LineSegment(p1, p2);
   }

   public NormalizedPlane toPlane() {
      Vec3[] directions = getDirectionVectors();
      return NormalizedPlane.fromParams(this.from, directions[0], directions[1]);
   }

   /**
    * Nearest point on this face to {@code otherLine}: the plane/line intersection when it lies
    * inside the face, otherwise the nearest point on the closest border.
    */
   public Vec3 nearestPointTo(LinearGeometry3 otherLine) {
      Vec3[] directions = getDirectionVectors();
      NormalizedPlane plane = NormalizedPlane.fromParams(this.from, directions[0], directions[1]);
      List<LineSegment> edges = getEdges();
      Vec3 intersection = plane.intersection(otherLine);
      Vec3 faceCenter = this.getCenter();

      if (intersection != null) {
         boolean isIntersectionInFace = true;

         for (LineSegment edge : edges) {
            Vec3 lineCenter = edge.pointAt(0.5);
            Vec3 lineCenterToFaceCenter = lineCenter.subtract(faceCenter);
            Vec3 lineCenterToIntersection = lineCenter.subtract(intersection);

            if (!(lineCenterToIntersection.dot(lineCenterToFaceCenter) > 0.0)) {
               isIntersectionInFace = false;
               break;
            }
         }

         if (edges.isEmpty() || isIntersectionInFace) {
            return intersection;
         }
      }

      Vec3 minDistanceToBorder = null;
      double minDistanceSqr = Double.POSITIVE_INFINITY;

      for (LineSegment edge : edges) {
         LinearGeometry3.NearestPoints nearest = edge.getNearestPointsTo(otherLine);

         if (nearest == null) {
            continue;
         }

         double distanceSqr = nearest.first().distanceToSqr(nearest.second());

         if (minDistanceToBorder == null || distanceSqr < minDistanceSqr) {
            minDistanceSqr = distanceSqr;
            minDistanceToBorder = nearest.first();
         }
      }

      return minDistanceToBorder != null ? minDistanceToBorder
         : intersection != null ? intersection
         : faceCenter;
   }

   private List<LineSegment> getEdges() {
      Vec3[] directions = getDirectionVectors();
      Vec3 d1 = directions[0];
      Vec3 d2 = directions[1];
      List<LineSegment> edges = new ArrayList<>(4);

      if (!LinearGeometry3.isLikelyZero(d1)) {
         edges.add(new LineSegment(this.from, this.from.add(d1)));
         edges.add(new LineSegment(this.to, this.to.subtract(d1)));
      }

      if (!LinearGeometry3.isLikelyZero(d2)) {
         edges.add(new LineSegment(this.from, this.from.add(d2)));
         edges.add(new LineSegment(this.to, this.to.subtract(d2)));
      }

      return edges;
   }

   private Vec3[] getDirectionVectors() {
      Vec3 dims = this.getDimensions();

      if (Mth.equal(dims.x, 0.0)) {
         return new Vec3[]{new Vec3(0.0, dims.y, 0.0), new Vec3(0.0, 0.0, dims.z)};
      }

      if (Mth.equal(dims.y, 0.0)) {
         return new Vec3[]{new Vec3(dims.x, 0.0, 0.0), new Vec3(0.0, 0.0, dims.z)};
      }

      if (Mth.equal(dims.z, 0.0)) {
         return new Vec3[]{new Vec3(0.0, dims.y, 0.0), new Vec3(dims.x, 0.0, 0.0)};
      }

      throw new IllegalStateException("Face must be axis aligned for this function to work. dimensions=" + dims);
   }

   /**
    * LB {@code AABB.getNearestPoint(from)} extension.
    */
   private static Vec3 nearestOnBox(AABB box, Vec3 from) {
      return new Vec3(
         Math.max(box.minX, Math.min(box.maxX, from.x)),
         Math.max(box.minY, Math.min(box.maxY, from.y)),
         Math.max(box.minZ, Math.min(box.maxZ, from.z))
      );
   }

   private record EdgeHit(double distanceSquared, Vec3 pointOnFace) {
   }
}
