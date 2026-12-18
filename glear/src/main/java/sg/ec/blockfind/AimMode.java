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
// Ported from LiquidBounce TargetFinding.kt (enum AimMode), Kotlin -> Java 1:1.
// LB's Tagged interface has no glear equivalent — the tag strings are kept for the
// ModeSetting/SettingOption mapping in the scaffold module [!].
package sg.ec.blockfind;

/**
 * Which point on the target face the crosshair aims at.
 */
public enum AimMode {
   CENTER("Center"),
   RANDOM("Random"),
   STABILIZED("Stabilized"),
   NEAREST_ROTATION("NearestRotation"),
   REVERSE_YAW("ReverseYaw"),
   DIAGONAL_YAW("DiagonalYaw"),
   ANGLE_YAW("AngleYaw"),
   EDGE_POINT("EdgePoint");

   private final String tag;

   AimMode(String tag) {
      this.tag = tag;
   }

   public String getTag() {
      return this.tag;
   }
}
