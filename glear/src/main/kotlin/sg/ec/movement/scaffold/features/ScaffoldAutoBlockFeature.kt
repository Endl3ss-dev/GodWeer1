/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold features/ScaffoldAutoBlockFeature.kt.
 *
 * glear seam: LB ToggleableValueGroup (enabled=true + children) → glear BooleanSetting("AutoBlock")
 * registered by the module plus child settings with visibleWhen — the pattern the original glear
 * ScaffoldModule uses (plan §5.2).
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold.features

import sg.ec.BooleanSetting
import sg.ec.SliderSetting

object ScaffoldAutoBlockFeature {

    @JvmField
    val enabled: BooleanSetting = BooleanSetting("AutoBlock", true)

    @JvmField
    val alwaysHoldBlock: BooleanSetting = BooleanSetting("Always", false).visibleWhen(enabled::getValue)

    @JvmField
    val slotResetDelay: SliderSetting =
        SliderSetting("SlotResetDelay", 5f, 0f, 40f).withStep(1f).visibleWhen(enabled::getValue)

    @JvmField
    val doNotUseBelowCount: SliderSetting =
        SliderSetting("DoNotUseBelowCount", 1f, 0f, 64f).withStep(1f).visibleWhen(enabled::getValue)
}
