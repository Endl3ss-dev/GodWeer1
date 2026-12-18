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
// Ported from LiquidBounce ScaffoldLedgeFeature.kt (data class LedgeAction, @JvmRecord).
// Top-level in Java (separate file) instead of a nested type [!].
package sg.ec.movement.scaffold.feature;

/**
 * What to do to keep the player from falling off a ledge.
 *
 * @param jump      jump in place
 * @param sneakTime sneak for the given amount of ticks
 * @param stopInput stop the movement input
 * @param stepBack  step backwards off the ledge
 */
public record LedgeAction(boolean jump, int sneakTime, boolean stopInput, boolean stepBack) {

   public static final LedgeAction NO_LEDGE = new LedgeAction(false, 0, false, false);
}
