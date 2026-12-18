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
// Ported from LiquidBounce LineSegment.kt (44 lines), Kotlin -> Java 1:1.
package sg.ec.math.geometry;

import net.minecraft.world.phys.Vec3;

/**
 * A finite line segment from {@code start} to {@code end} (parameter domain {@code [0, 1]}).
 */
public final class LineSegment implements LinearGeometry3 {

   private final Vec3 start;
   private final Vec3 end;

   public LineSegment(Vec3 start, Vec3 end) {
      if (LinearGeometry3.isLikelyZero(end.subtract(start))) {
         throw new IllegalArgumentException("Line segment must not have zero length, actual: "
            + start + " -> " + end);
      }

      this.start = start;
      this.end = end;
   }

   public Vec3 getStart() {
      return this.start;
   }

   public Vec3 getEnd() {
      return this.end;
   }

   public double getLength() {
      return this.getDirection().length();
   }

   @Override
   public Vec3 getAnchor() {
      return this.start;
   }

   @Override
   public Vec3 getDirection() {
      return this.end.subtract(this.start);
   }
}
