/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold features/ScaffoldMovementPrediction.kt.
 *
 * glear seams:
 *  - LB ToggleableValueGroup(ModuleScaffold, "Prediction", true) + float/int children → glear
 *    BooleanSetting/SliderSetting registered by the module (parent is the module itself,
 *    plan §5.2).
 *  - ModuleDebug.debugParameter calls removed (no ModuleDebug in glear, plan §6).
 *  - `Vec3 - Vec3` resolves through the ported `operator fun Vec3.minus(other: Position)`
 *    (vanilla Vec3 implements Position); `average`/`withLength`/`copy` are ported LB math
 *    extensions.
 *  - reset() is called from the module's reset() (LB onDisabled, plan §7).
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold.features

import sg.ec.BooleanSetting
import sg.ec.SliderSetting
import sg.ec.movement.scaffold.ScaffoldMovementPlanner
import sg.ec.movement.scaffold.infra.findEdgeCollision
import sg.ec.movement.scaffold.infra.isCloseToEdge
import sg.ec.movement.scaffold.infra.average
import sg.ec.movement.scaffold.infra.copy
import sg.ec.movement.scaffold.infra.geometry.Line
import sg.ec.movement.scaffold.infra.minus
import sg.ec.movement.scaffold.infra.plus
import sg.ec.movement.scaffold.infra.player
import sg.ec.movement.scaffold.infra.withLength
import net.minecraft.world.phys.Vec3
import kotlin.math.atan2

object ScaffoldMovementPrediction {

    private const val MAX_PLACEMENT_OFFSETS = 4

    @JvmField
    val enabled: BooleanSetting = BooleanSetting("Prediction", true)

    /** How far the bootstrap prediction stays behind the detected edge before placement history exists. */
    @JvmField
    val bootstrapBackoff: SliderSetting =
        SliderSetting("BootstrapBackoff", 0.2f, 0f, 0.4f).withStep(0.01f).visibleWhen(enabled::getValue)

    /** How close to the edge the player can get before future-position prediction is disabled. */
    @JvmField
    val predictionCutoffDistance: SliderSetting =
        SliderSetting("PredictionCutoffDistance", 0.05f, 0f, 0.3f).withStep(0.01f).visibleWhen(enabled::getValue)

    /** How many recorded placements are used to blend from bootstrap prediction into history-based prediction. */
    @JvmField
    val warmupPlacements: SliderSetting =
        SliderSetting("WarmupPlacements", 2f, 0f, 4f).withStep(1f).visibleWhen(enabled::getValue)

    private val lastPlacementOffsets = ArrayDeque<Vec3>(MAX_PLACEMENT_OFFSETS + 1)

    fun register(module: sg.ec.Module) {
        module.addSettings(enabled, bootstrapBackoff, predictionCutoffDistance, warmupPlacements)
    }

    fun reset() {
        lastPlacementOffsets.clear()
    }

    fun onPlace(optimalLine: Line?, lastFallOffPosition: Vec3?) {
        if (optimalLine == null || !enabled.getValue()) {
            return
        }

        val fallOffPoint = lastFallOffPosition ?: return

        val lineDirAngle = atan2(optimalLine.direction.z, optimalLine.direction.x).toFloat()

        val unrotatedOffset = (player.position() - fallOffPoint).yRot(lineDirAngle)

        lastPlacementOffsets.addLast(unrotatedOffset)

        if (lastPlacementOffsets.size > MAX_PLACEMENT_OFFSETS) {
            lastPlacementOffsets.removeFirst()
        }
    }

    fun getAvgPlacementPos(): Vec3? {
        if (lastPlacementOffsets.isEmpty()) {
            return null
        }

        return lastPlacementOffsets.average()
    }

    /**
     * Calculates where the player will stand when he places the block. Useful for rotations
     *
     * @return the predicted pos or `null` if the prediction failed
     */
    fun getPredictedPlacementPos(optimalLine: Line?): Vec3? {
        if (optimalLine == null || !enabled.getValue()) {
            return null
        }

        // When we are close to the edge, we are able to place right now. Thus, we don't want to use a future position
        if (player.isCloseToEdge(distance = predictionCutoffDistance.getValue().toDouble())) {
            return null
        }

        // If the next placement point is far in the future. Don't predict for now
        val fallOffPoint = getFallOffPositionOnLine(optimalLine) ?: return null

        val playerPos = player.position()
        val fallOffPointToPlayer = fallOffPoint - playerPos
        val bootstrapPos = getBootstrapPlacementPos(fallOffPoint, fallOffPointToPlayer)
        // Keep the current lateral offset before enough history is available.
        val last = getAvgPlacementPos()
            ?: return ScaffoldMovementPlanner.getCurrentSupportReference()?.let {
                bootstrapPos.add(it.offsetX, 0.0, it.offsetZ)
            } ?: bootstrapPos

        val lineDirAngle = atan2(optimalLine.direction.z, optimalLine.direction.x).toFloat()
        val predictedPos = fallOffPoint + last.yRot(-lineDirAngle)

        return bootstrapPos.lerp(predictedPos, getWarmupBlendFactor())
    }

    fun getFallOffPositionOnLine(optimalLine: Line): Vec3? {
        // TODO Check if the player is moving away from the line and implement another prediction method for that case

        val nearestPosToPlayer = optimalLine.getNearestPointTo(player.position())

        val fromLine = nearestPosToPlayer.add(0.0, -0.1, 0.0)
        val toLine = fromLine + optimalLine.direction.withLength(3.0)

        val edgeCollision = findEdgeCollision(fromLine, toLine) ?: return null

        val fallOffPoint = edgeCollision.copy(y = player.y)

        return fallOffPoint
    }

    private fun getBootstrapPlacementPos(fallOffPoint: Vec3, fallOffPointToPlayer: Vec3): Vec3 {
        if (bootstrapBackoff.getValue() <= 0.0f) {
            return fallOffPoint
        }

        return fallOffPoint - fallOffPointToPlayer.withLength(bootstrapBackoff.getValue().toDouble())
    }

    private fun getWarmupBlendFactor(): Double {
        if (warmupPlacements.getValue() <= 0f) {
            return 1.0
        }

        return (lastPlacementOffsets.size.toDouble() / warmupPlacements.getValue().toDouble())
            .coerceIn(0.0, 1.0)
    }
}
