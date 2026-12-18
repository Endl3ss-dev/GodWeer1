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
// Adapted from LiquidBounce ClientEvents.kt (object RotationUpdateEvent),
// ported Kotlin -> Java 1:1.
package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


/**
 * Fired once per client tick right before the rotation manager advances the active
 * rotation (LB {@code RotationManager.gameTickEvent}: {@code callEvent(RotationUpdateEvent)}
 * then {@code update()}, FIRST_PRIORITY). Posted by
 * {@code SelectedRotationService#onWorldTick}.
 */
public final class RotationUpdateEvent implements Event {
}
