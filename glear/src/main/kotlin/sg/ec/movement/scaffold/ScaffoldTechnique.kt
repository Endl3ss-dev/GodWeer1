/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold techniques/ScaffoldTechnique.kt.
 *
 * glear seam: LiquidBounce `Mode`/`ModeValueGroup` hierarchy replaced by an abstract class —
 * the active technique is selected by the module's ModeSetting("Technique") (Normal/Expand,
 * plan §0 scope filter).
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold

import net.minecraft.core.BlockPos
import net.minecraft.world.entity.Pose
import net.minecraft.world.item.ItemStack
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.Vec3
import sg.ec.movement.scaffold.infra.Rotation
import sg.ec.movement.scaffold.infra.geometry.Line
import sg.ec.movement.scaffold.infra.targetfinding.BlockPlacementTarget
import sg.ec.movement.scaffold.infra.targetfinding.BlockPlacementTargetFindingOptions
import sg.ec.movement.scaffold.infra.traceFromPlayer

abstract class ScaffoldTechnique(val name: String) {

    /**
     * Name check mirroring LB `Mode.is(name)` (the module's `technique` setting is a
     * ModeSetting with its own isMode extension; this one is for technique instances).
     */
    fun isMode(name: String): Boolean = this.name == name

    abstract fun findPlacementTarget(
        predictedPos: Vec3,
        predictedPose: Pose,
        optimalLine: Line?,
        bestStack: ItemStack
    ): BlockPlacementTarget?

    open fun getRotations(target: BlockPlacementTarget?) = target?.rotation

    open fun getCrosshairTarget(target: BlockPlacementTarget?, rotation: Rotation): BlockHitResult? =
        traceFromPlayer(rotation)

    /**
     * Prioritize the block that is closest to the line, if there was no line found, prioritize the nearest block.
     */
    protected fun priorityComparator(
        predictedPos: Vec3,
        optimalLine: Line?,
    ): Comparator<BlockPos> = if (optimalLine != null) {
        BlockPlacementTargetFindingOptions.leastBlockDistanceToLine(optimalLine)
    } else {
        BlockPlacementTargetFindingOptions.leastBlockDistanceToPos(predictedPos)
    }

}
