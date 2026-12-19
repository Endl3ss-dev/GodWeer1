/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold features/ScaffoldSpeedLimiterFeature.kt.
 *
 * glear seams:
 *  - LB ToggleableValueGroup(ModuleScaffold, "SpeedLimiter", false) → glear BooleanSetting
 *    registered by the module (parent is the module itself, plan §5.2).
 *  - LB `it.directionalInput = DirectionalInput.NONE` — glear MovementInputEvent has no
 *    directionalInput property; both impulses and pressed flags are cleared, the pattern the
 *    original glear ScaffoldMotion.input uses (glear movement reads impulses too, plan §5.3).
 *  - the MovementInputEvent handler lives on the module and delegates to handleMoveInput.
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold.features

import sg.ec.BooleanSetting
import sg.ec.MovementInputEvent
import sg.ec.SliderSetting
import sg.ec.movement.scaffold.infra.horizontalSpeed
import sg.ec.movement.scaffold.infra.player

object ScaffoldSpeedLimiterFeature {

    @JvmField
    val enabled: BooleanSetting = BooleanSetting("SpeedLimiter", false)

    @JvmField
    val speedLimit: SliderSetting =
        SliderSetting("SpeedLimit", 0.11f, 0.01f, 0.4f).withStep(0.01f).visibleWhen(enabled::getValue)

    fun register(module: sg.ec.Module) {
        module.addSettings(enabled, speedLimit)
    }

    /** LB moveEvent body — SAFETY_FEATURE priority is kept by the module's listener. */
    fun handleMoveInput(event: MovementInputEvent) {
        if (!enabled.getValue()) return

        if (player.horizontalSpeed > speedLimit.getValue()) {
            event.setForwardImpulse(0f)
            event.setLeftImpulse(0f)
            event.setForwardPressed(false)
            event.setBackwardPressed(false)
            event.setRightPressed(false)
            event.setLeftPressed(false)
        }
    }
}
