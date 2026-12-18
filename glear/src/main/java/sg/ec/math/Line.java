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
// Adapted from LiquidBounce geometry/Line.kt + LinearGeometry3.kt
// (net.ccbluex.liquidbounce.utils.math.geometry), ported Kotlin -> Java 1:1 for the
// subset used by Scaffold (unbounded line domain).
package sg.ec.math;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

import sg.ec.math.geometry.LinearGeometry3;

/**
 * Infinite 3D line {@code position + direction * t}, ported 1:1 from LiquidBounce.
 *
 * <p>Implements {@link LinearGeometry3} (unbounded domain) so the block-target finding
 * algorithms can take lines as geometry inputs; the LB helpers that depend on rays were not
 * needed for the port and are not included.</p>
 */
public final class Line implements LinearGeometry3 {

   private final Vec3 position;
   private final Vec3 direction;

   public Line(Vec3 position, Vec3 direction) {
      if (Mth.equal(direction.lengthSqr(), 0.0)) {
         throw new IllegalArgumentException("Direction should be not zero, actual: " + direction);
      }

      this.position = position;
      this.direction = direction;
   }

   public static Line fromPoints(Vec3 begin, Vec3 end) {
      return new Line(begin, end.subtract(begin));
   }

   public Vec3 getPosition() {
      return this.position;
   }

   @Override
   public Vec3 getAnchor() {
      return this.position;
   }

   @Override
   public Vec3 getDirection() {
      return this.direction;
   }

   /**
    * Nearest point on this line to {@code point} (unbounded parameter domain).
    */
   public Vec3 getNearestPointTo(Vec3 point) {
      double parameter = this.parameterFor(point);

      if (Double.isNaN(parameter)) {
         throw new IllegalStateException("Unable to project point " + point + " on geometry " + this);
      }

      return this.pointAt(parameter);
   }

   /**
    * Squared distance from {@code point} to this line.
    */
   public double distanceToSqr(Vec3 point) {
      return this.getNearestPointTo(point).distanceToSqr(point);
   }

   /**
    * Point on the supporting line at {@code parameter} (no domain validation).
    */
   public Vec3 pointAt(double parameter) {
      return this.position.add(this.direction.scale(parameter));
   }

   /**
    * Unconstrained projection parameter of {@code point} onto the supporting line.
    */
   public double parameterFor(Vec3 point) {
      return this.parameterFor(point.x, point.y, point.z);
   }

   public double parameterFor(double x, double y, double z) {
      // 26.2 Vec3.dot only takes a Vec3 — inline the 3-component product.
      final double dx = x - this.position.x;
      final double dy = y - this.position.y;
      final double dz = z - this.position.z;
      return (this.direction.x * dx + this.direction.y * dy + this.direction.z * dz)
         / this.direction.lengthSqr();
   }

   @Override
   public String toString() {
      return "Line[position=" + this.position + ", direction=" + this.direction + "]";
   }
}
