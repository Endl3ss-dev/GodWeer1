/*
 * Ported from LiquidBounce config/types/list/ChoiceListValue.kt (interface Tagged)
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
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
package sg.ec.movement.scaffold.infra

import sg.ec.ModeSetting

/**
 * String tag for enum-backed settings. In Dimasik the tag is mapped to
 * [sg.ec.SettingOption] name so existing configs pick up the same option names.
 */
interface Tagged {
    val tag: String
}

/**
 * glear seam: `ModeSetting.is(String)` (ModeSetting.java) does not resolve as a call
 * from Kotlin 2.5 in this project, so the check goes through getSelectedOption().
 * Semantics match `is()`: null-safe name comparison against the selected option.
 */
fun ModeSetting.isMode(name: String): Boolean = getSelectedOption()?.name == name
