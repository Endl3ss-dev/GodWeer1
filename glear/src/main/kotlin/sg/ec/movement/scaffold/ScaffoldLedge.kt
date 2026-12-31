/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold features/ScaffoldLedgeFeature.kt
 * (LedgeAction + ledge() + ScaffoldLedgeExtension).
 *
 * glear seams:
 *  - ModuleDebug.debugParameter call removed (no ModuleDebug in glear, plan §6).
 *  - ModuleScaffold singleton access replaced by an explicit ScaffoldModule parameter
 *    (glear modules are classes, not objects).
 *  - ScaffoldRotationValueGroup.calculateTicks(rotation) → calculateTicks(ServerRotation.rotation,
 *    rotation): LB computes from RotationManager.actualServerRotation (RotationsValueGroup.kt:95),
 *    ServerRotation is its glear counterpart.
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold

import sg.ec.movement.scaffold.infra.Rotation
import sg.ec.movement.scaffold.infra.ServerRotation
import sg.ec.movement.scaffold.infra.calculateTicks
import sg.ec.movement.scaffold.infra.isCloseToEdge
import sg.ec.movement.scaffold.infra.player
import sg.ec.movement.scaffold.infra.targetfinding.BlockPlacementTarget
import kotlin.math.max

data class LedgeAction(
    val jump: Boolean = false,
    val sneakTime: Int = 0,
    val stopInput: Boolean = false,
    val stepBack: Boolean = false,
) {
    companion object {
        @JvmField
        val NO_LEDGE = LedgeAction(jump = false, sneakTime = 0, stopInput = false, stepBack = false)
    }

}

fun ledge(
    module: ScaffoldModule,
    target: BlockPlacementTarget?,
    rotation: Rotation,
    extension: ScaffoldLedgeExtension? = null
): LedgeAction {
    if (player.isCloseToEdge()) {
        val ticks = calculateTicks(ServerRotation.rotation, rotation)

        val isLowOnBlocks = module.blockCount <= 0
        val isNotReady = ticks >= 1

        if (isLowOnBlocks || isNotReady) {
            return LedgeAction(jump = false, sneakTime = max(1, ticks))
        }
    }

    return extension?.ledge(
        target = target,
        rotation = rotation
    ) ?: LedgeAction.NO_LEDGE
}

fun interface ScaffoldLedgeExtension {
    fun ledge(
        target: BlockPlacementTarget?,
        rotation: Rotation
    ): LedgeAction
}
