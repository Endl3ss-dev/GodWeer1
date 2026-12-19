/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold techniques/normal/ScaffoldStabilizeMovementFeature.kt.
 *
 * glear seams:
 *  - LB ToggleableValueGroup("StabilizeMovement", true) → glear BooleanSetting registered by
 *    the module (plan §5.2); the group has no children in LB either.
 *  - LB `event.directionalInput = DirectionalInput(...)` — glear MovementInputEvent has no
 *    directionalInput property; the rebuilt axes are written through the pressed-flag setters
 *    (the same seam the original glear ScaffoldPlanner.stabilize uses, plan §5.3).
 *  - the MovementInputEvent handler lives on the module (EventBus scans module fields only)
 *    and delegates to [handleMoveInput].
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold.techniques.normal

import sg.ec.movement.scaffold.ScaffoldModule
import sg.ec.BooleanSetting
import sg.ec.Module
import sg.ec.MovementInputEvent
import sg.ec.movement.scaffold.infra.DirectionalInput
import sg.ec.movement.scaffold.infra.getDegreesRelativeToView
import sg.ec.movement.scaffold.infra.getDirectionalInputForDegrees
import sg.ec.movement.scaffold.infra.geometry.Line
import sg.ec.movement.scaffold.infra.player
import sg.ec.movement.scaffold.infra.isMode

object ScaffoldStabilizeMovementFeature {

    private const val MAX_CENTER_DEVIATION: Double = 0.2
    private const val MAX_CENTER_DEVIATION_IF_MOVING_TOWARDS: Double = 0.075

    @JvmField
    val enabled: BooleanSetting = BooleanSetting("StabilizeMovement", true)

    /** LB group parent gate (plan §5.2). */
    fun register(module: ScaffoldModule) {
        enabled.visibleWhen { module.technique.isMode("Normal") }
        module.addSettings(enabled)
    }

    fun handleMoveInput(event: MovementInputEvent, optimalLine: Line?) {
        if (!enabled.getValue()) return

        // Prevents the stabilization from giving the player a boost before jumping that cannot be corrected midair.
        if (event.isJumping && player.onGround()) {
            return
        }

        val line = optimalLine ?: return

        val currentInput = DirectionalInput(
            event.isForwardPressed,
            event.isBackwardPressed,
            event.isLeftPressed,
            event.isRightPressed
        )

        val nearestPointOnLine = line.getNearestPointTo(player.position())

        val vecToLine = nearestPointOnLine.subtract(player.position())
        val horizontalVelocity = player.deltaMovement
        val isRunningTowardsLine =
            vecToLine.x * horizontalVelocity.x + vecToLine.z * horizontalVelocity.z > 0.0

        val maxDeviation =
            if (isRunningTowardsLine) {
                MAX_CENTER_DEVIATION_IF_MOVING_TOWARDS
            } else {
                MAX_CENTER_DEVIATION
            }

        if (nearestPointOnLine.distanceToSqr(player.position()) < maxDeviation * maxDeviation) {
            return
        }

        val dgs = getDegreesRelativeToView(nearestPointOnLine.subtract(player.position()), player.yRot)

        val newDirectionalInput = getDirectionalInputForDegrees(DirectionalInput.NONE, dgs, deadAngle = 0.0F)

        val frontalAxisBlocked = currentInput.forwards || currentInput.backwards
        val sagittalAxisBlocked = currentInput.left || currentInput.right

        val forwards = if (frontalAxisBlocked) currentInput.forwards else newDirectionalInput.forwards
        val backwards = if (frontalAxisBlocked) currentInput.backwards else newDirectionalInput.backwards
        val left = if (sagittalAxisBlocked) currentInput.left else newDirectionalInput.left
        val right = if (sagittalAxisBlocked) currentInput.right else newDirectionalInput.right

        event.setForwardPressed(forwards)
        event.setBackwardPressed(backwards)
        event.setLeftPressed(left)
        event.setRightPressed(right)
    }
}
