/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold techniques/ScaffoldExpandTechnique.kt.
 *
 * glear seams:
 *  - LB `by int("Length", ...)` lives in the technique's value group → glear SliderSetting
 *    owned by this object and registered by the module with visibleWhen(Expand), the
 *    ScaffoldAutoBlockFeature pattern (plan §5.2).
 *  - ModuleScaffold singleton access replaced by the module registry (same pattern as
 *    ScaffoldNormalTechnique).
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold

import net.minecraft.world.entity.Pose
import net.minecraft.world.item.ItemStack
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.Vec3
import sg.ec.DimasikClient
import sg.ec.Module
import sg.ec.SliderSetting
import sg.ec.movement.scaffold.infra.Rotation
import sg.ec.movement.scaffold.infra.geometry.Line
import sg.ec.movement.scaffold.infra.center
import sg.ec.movement.scaffold.infra.player
import sg.ec.movement.scaffold.infra.targetfinding.BlockOffsetOptions
import sg.ec.movement.scaffold.infra.targetfinding.BlockPlacementTarget
import sg.ec.movement.scaffold.infra.targetfinding.BlockPlacementTargetFindingOptions
import sg.ec.movement.scaffold.infra.targetfinding.CenterTargetPositionFactory
import sg.ec.movement.scaffold.infra.targetfinding.FaceHandlingOptions
import sg.ec.movement.scaffold.infra.targetfinding.PlayerLocationOnPlacement
import sg.ec.movement.scaffold.infra.targetfinding.findBestBlockPlacementTarget
import sg.ec.movement.scaffold.infra.toBlockPos
import sg.ec.movement.scaffold.infra.toRadians
import kotlin.math.cos
import kotlin.math.sin
import sg.ec.movement.scaffold.infra.isMode

/**
 * Normal technique, which is basically just normal scaffold.
 */
object ScaffoldExpandTechnique : ScaffoldTechnique("Expand") {

    @JvmField
    val length: SliderSetting = SliderSetting("Length", 4f, 1f, 10f).withStep(1f)

    fun register(module: ScaffoldModule) {
        length.visibleWhen { module.technique.isMode("Expand") }
        module.addSettings(length)
    }

    private val module: ScaffoldModule
        get() = DimasikClient.getInstance().managers.modules.scaffold

    override fun findPlacementTarget(
        predictedPos: Vec3,
        predictedPose: Pose,
        optimalLine: Line?,
        bestStack: ItemStack
    ): BlockPlacementTarget? {
        val searchOptions = BlockPlacementTargetFindingOptions(
            BlockOffsetOptions.Default,
            FaceHandlingOptions(
                CenterTargetPositionFactory,
                considerFacingAwayFaces = true
            ),
            stackToPlaceWith = bestStack,
            PlayerLocationOnPlacement(position = predictedPos, pose = predictedPose)
        )

        for (i in 0..length.getValue().toInt()) {
            val position = module.getTargetedPosition(expandPos(predictedPos, i))

            findBestBlockPlacementTarget(position, searchOptions)?.let { return it }
        }

        return null
    }

    override fun getRotations(target: BlockPlacementTarget?): Rotation? {
        val blockCenter = target?.placedBlock?.center ?: return null

        return Rotation.lookingAt(point = blockCenter, from = player.eyePosition)
    }

    override fun getCrosshairTarget(target: BlockPlacementTarget?, rotation: Rotation): BlockHitResult? {
        val crosshairTarget = super.getCrosshairTarget(target ?: return null, rotation)

        if (crosshairTarget != null && target.doesCrosshairTargetMatchRequirements(crosshairTarget)) {
            return crosshairTarget
        }

        return target.blockHitResult
    }

    private fun expandPos(position: Vec3, expand: Int, yaw: Float = player.yRot) = position.toBlockPos().offset(
        (-sin(yaw.toRadians()) * expand).toInt(),
        0,
        (cos(yaw.toRadians()) * expand).toInt()
    )
}
