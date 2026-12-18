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
// Ported from LiquidBounce NormalizedPlane.kt (82 lines), Kotlin -> Java 1:1.
package sg.ec.math.geometry;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import sg.ec.math.Line;

/**
 * An infinite plane through {@code pos} with a normalized normal vector.
 */
public final class NormalizedPlane {

   private final Vec3 pos;
   private final Vec3 normalVec;

   public NormalizedPlane(Vec3 pos, Vec3 normalVec) {
      this.pos = pos;
      this.normalVec = LinearGeometry3.normalizeIfNeeded(normalVec);
   }

   public Vec3 getPos() {
      return this.pos;
   }

   public Vec3 getNormalVec() {
      return this.normalVec;
   }

   /**
    * @return parameter along {@code geometry} where it pierces the plane, or {@code null} when
    * the geometry is parallel to the plane
    */
   public Double intersectionPhi(LinearGeometry3 geometry) {
      double d = this.pos.dot(this.normalVec);
      double e = geometry.getDirection().dot(this.normalVec);

      if (Mth.equal(e, 0.0)) {
         return null;
      }

      return (d - geometry.getAnchor().dot(this.normalVec)) / e;
   }

   /**
    * @return point where {@code geometry} pierces the plane, or {@code null}
    */
   public Vec3 intersection(LinearGeometry3 geometry) {
      Double phi = intersectionPhi(geometry);
      return phi == null ? null : geometry.pointAtOrNull(phi);
   }

   /**
    * @return line where both planes meet, or {@code null} when they are parallel
    */
   public Line intersection(NormalizedPlane other) {
      Vec3 firstNormal = other.normalVec;
      Vec3 secondNormal = this.normalVec;
      Vec3 direction = firstNormal.cross(secondNormal);
      double directionLengthSqr = direction.lengthSqr();

      if (Mth.equal(directionLengthSqr, 0.0)) {
         return null;
      }

      double firstDistance = firstNormal.dot(other.pos);
      double secondDistance = secondNormal.dot(this.pos);

      Vec3 point = secondNormal.cross(direction).scale(firstDistance)
         .add(direction.cross(firstNormal).scale(secondDistance))
         .scale(1.0 / directionLengthSqr);

      return new Line(point, direction);
   }

   public static NormalizedPlane fromPoints(Vec3 a, Vec3 b, Vec3 c) {
      return fromParams(a, b.subtract(a), c.subtract(a));
   }

   public static NormalizedPlane fromParams(Vec3 base, Vec3 directionA, Vec3 directionB) {
      Vec3 normalVec = directionA.cross(directionB).normalize();

      if (LinearGeometry3.isLikelyZero(normalVec)) {
         throw new IllegalArgumentException("Points must not be on the same line");
      }

      return new NormalizedPlane(base, normalVec);
   }
}
