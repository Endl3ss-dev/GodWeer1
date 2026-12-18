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
// Adapted from LiquidBounce RotationDelta.kt
// (net.ccbluex.liquidbounce.utils.aiming.data.RotationDelta), ported Kotlin -> Java 1:1.
package sg.ec;

/**
 * Wrapped yaw/pitch difference between two {@link Rotation}s.
 */
public record RotationDelta(float deltaYaw, float deltaPitch) {

   public float length() {
      return (float) Math.hypot(this.deltaYaw, this.deltaPitch);
   }
}
