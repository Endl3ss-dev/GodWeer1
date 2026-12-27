/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold features/ScaffoldAccelerationFeature.kt.
 *
 * glear seams:
 *  - LB ToggleableValueGroup(ModuleScaffold, "Acceleration", false) → glear BooleanSetting
 *    registered by the module (parent is the module itself, so no Normal-technique gate,
 *    plan §5.2).
 *  - LB GameTickEvent handler lives on the module (EventBus scans module fields only,
 *    plan §5.3) and delegates to handleWorldTick.
 *  - `Vec3.multiply(factorX, factorZ)` is the ported LB math extension (factorY defaults
 *    to 1.0f).
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold.features

import sg.ec.BooleanSetting
import sg.ec.SliderSetting
import sg.ec.movement.scaffold.infra.multiply
import sg.ec.movement.scaffold.infra.player

object ScaffoldAccelerationFeature {

    @JvmField
    val enabled: BooleanSetting = BooleanSetting("Acceleration", false)

    @JvmField
    val speedMultiplier: SliderSetting =
        SliderSetting("SpeedMultiplier", 0.6f, 0.1f, 3f).withStep(0.01f).visibleWhen(enabled::getValue)

    @JvmField
    val onlyOnGround: BooleanSetting =
        BooleanSetting("OnlyOnGround", false).visibleWhen(enabled::getValue)

    fun register(module: sg.ec.Module) {
        module.addSettings(enabled, speedMultiplier, onlyOnGround)
    }

    /** LB stateUpdateHandler body. */
    fun handleWorldTick() {
        if (!enabled.getValue()) return
        if (onlyOnGround.getValue() && !player.onGround()) return

        val factor = speedMultiplier.getValue()
        player.deltaMovement = player.deltaMovement.multiply(factorX = factor, factorZ = factor)
    }
}
