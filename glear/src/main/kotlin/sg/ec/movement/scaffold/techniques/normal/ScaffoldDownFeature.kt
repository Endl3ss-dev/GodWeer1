/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold techniques/normal/ScaffoldDownFeature.kt.
 *
 * glear seams:
 *  - LB ToggleableValueGroup("Down", false) → glear BooleanSetting registered by the module
 *    with visibleWhen(Normal) (plan §5.2).
 *  - LB `running` (group active with its parent technique) → callers gate on the Normal
 *    technique explicitly (see ScaffoldModule.getTargetedPosition).
 *  - PlayerSafeWalkEvent does not exist in glear — the safeWalk side is implemented in
 *    ScaffoldModule.safeWalk() through PlayerMixin (plan §7 phase 4).
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold.techniques.normal

import sg.ec.movement.scaffold.ScaffoldModule
import sg.ec.BooleanSetting
import sg.ec.Module
import sg.ec.movement.scaffold.infra.canStandOn
import sg.ec.movement.scaffold.infra.mc
import sg.ec.movement.scaffold.infra.player
import sg.ec.movement.scaffold.infra.isMode

object ScaffoldDownFeature {

    @JvmField
    val enabled: BooleanSetting = BooleanSetting("Down", false)

    /** LB group parent gate: the Down group only shows/acts under the Normal technique. */
    fun register(module: ScaffoldModule) {
        enabled.visibleWhen { module.technique.isMode("Normal") }
        module.addSettings(enabled)
    }

    val shouldGoDown: Boolean
        get() = enabled.getValue() && mc.options.keyShift.isDown

    /** When we are using the down scaffold, we want to jump down on the next block in some situations */
    internal fun shouldFallOffBlock(): Boolean =
        shouldGoDown && player.blockPosition().offset(0, -2, 0).canStandOn()
}
