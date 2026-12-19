/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold techniques/ScaffoldNormalTechnique.kt.
 *
 * glear seams (plan §5.3/§5.9):
 *  - ScaffoldEagleFeature/Telly/Down/Stabilize/HeadHitter come back in phase 4 as the
 *    techniques/normal objects; Ceiling is excluded by scope (§0), so its branches are
 *    removed rather than stubbed.
 *  - ModuleFreeze.running → glear FreeCamModule.isEnabled() (plan §5.9).
 *  - ModuleDebug hooks are removed (no glear equivalent, plan §6); PlayerAfterJumpEvent is
 *    back in phase 4 as sg.ec.PlayerAfterJumpEvent posted from LivingEntityAnimationHooksMixin.
 *  - getTargetedPosition lives on the module instance (LB object → glear class), reached
 *    through the module registry like PlayerMixin does.
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold

import net.minecraft.world.entity.Pose
import net.minecraft.world.item.ItemStack
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.HitResult
import net.minecraft.world.phys.Vec3
import sg.ec.BooleanSetting
import sg.ec.DimasikClient
import sg.ec.ModeSetting
import sg.ec.SettingOption
import sg.ec.movement.scaffold.infra.Rotation
import sg.ec.movement.scaffold.infra.geometry.Line
import sg.ec.movement.scaffold.infra.player
import sg.ec.movement.scaffold.infra.rotation
import sg.ec.movement.scaffold.infra.targetfinding.AimMode
import sg.ec.movement.scaffold.infra.targetfinding.AngleYawTargetPositionFactory
import sg.ec.movement.scaffold.infra.targetfinding.BlockOffsetOptions
import sg.ec.movement.scaffold.infra.targetfinding.BlockPlacementTarget
import sg.ec.movement.scaffold.infra.targetfinding.BlockPlacementTargetFindingOptions
import sg.ec.movement.scaffold.infra.targetfinding.BlockPosOffsets
import sg.ec.movement.scaffold.infra.targetfinding.CenterTargetPositionFactory
import sg.ec.movement.scaffold.infra.targetfinding.DiagonalYawTargetPositionFactory
import sg.ec.movement.scaffold.infra.targetfinding.EdgePointTargetPositionFactory
import sg.ec.movement.scaffold.infra.targetfinding.FaceHandlingOptions
import sg.ec.movement.scaffold.infra.targetfinding.FaceTargetPositionFactory
import sg.ec.movement.scaffold.infra.targetfinding.NearestRotationTargetPositionFactory
import sg.ec.movement.scaffold.infra.targetfinding.PlayerLocationOnPlacement
import sg.ec.movement.scaffold.infra.targetfinding.PositionFactoryConfiguration
import sg.ec.movement.scaffold.infra.targetfinding.RandomTargetPositionFactory
import sg.ec.movement.scaffold.infra.targetfinding.ReverseYawTargetPositionFactory
import sg.ec.movement.scaffold.infra.targetfinding.StabilizedRotationTargetPositionFactory
import sg.ec.movement.scaffold.infra.targetfinding.findBestBlockPlacementTarget
import sg.ec.movement.scaffold.infra.toBlockPos
import sg.ec.movement.scaffold.infra.traceFromPlayer
import sg.ec.movement.scaffold.techniques.normal.ScaffoldDownFeature
import sg.ec.movement.scaffold.techniques.normal.ScaffoldTellyFeature
import kotlin.math.round
import kotlin.random.Random

/**
 * Normal technique, which is basically just normal scaffold.
 */
object ScaffoldNormalTechnique : ScaffoldTechnique("Normal") {

    /** LB `enumChoice("RotationMode", AimMode.STABILIZED)` — default index of "Stabilized" in the LB order. */
    @JvmField
    val aim = ModeSetting(
        "RotationMode", 2,
        SettingOption(AimMode.CENTER.tag),
        SettingOption(AimMode.RANDOM.tag),
        SettingOption(AimMode.STABILIZED.tag),
        SettingOption(AimMode.NEAREST_ROTATION.tag),
        SettingOption(AimMode.REVERSE_YAW.tag),
        SettingOption(AimMode.DIAGONAL_YAW.tag),
        SettingOption(AimMode.ANGLE_YAW.tag),
        SettingOption(AimMode.EDGE_POINT.tag),
    )

    @JvmField
    val requiresSight = BooleanSetting("RequiresSight", false)

    private val module: ScaffoldModule
        get() = DimasikClient.getInstance().managers.modules.scaffold

    private var randomization = Random.nextDouble(-0.02, 0.02)

    override fun findPlacementTarget(
        predictedPos: Vec3,
        predictedPose: Pose,
        optimalLine: Line?,
        bestStack: ItemStack
    ): BlockPlacementTarget? {
        val priorityComparator = priorityComparator(predictedPos, optimalLine)

        val offsets = if (DimasikClient.getInstance().managers.modules.freeCam.isEnabled()) {
            BlockPosOffsets.FULL.offsets
        } else if (ScaffoldDownFeature.shouldGoDown) {
            BlockPosOffsets.DOWN.offsets
        } else {
            BlockPosOffsets.NORMAL.offsets
        }

        // Face position factory for current config
        val facePositionFactory = getFacePositionFactoryForConfig(predictedPos, predictedPose, optimalLine)

        val searchOptions = BlockPlacementTargetFindingOptions(
            BlockOffsetOptions(
                offsets,
                priorityComparator,
            ),
            FaceHandlingOptions(
                facePositionFactory,
                considerFacingAwayFaces = ScaffoldDownFeature.shouldGoDown
            ),
            stackToPlaceWith = bestStack,
            PlayerLocationOnPlacement(position = predictedPos, pose = predictedPose),
        )
        return findBestBlockPlacementTarget(module.getTargetedPosition(predictedPos.toBlockPos()), searchOptions)
    }

    override fun getRotations(target: BlockPlacementTarget?): Rotation? {
        if (ScaffoldTellyFeature.enabled.getValue() &&
            ScaffoldTellyFeature.doNotAim(module.airTicks, module.isTowering)
        ) {
            return if (ScaffoldTellyFeature.isReverse) {
                Rotation(
                    round(player.rotation.yaw / 45f) * 45f,
                    if (player.xRot < 45f) 45f else player.xRot
                )
            } else {
                null
            }
        }

        if (requiresSight.getValue()) {
            val target = target ?: return null
            val raycast = traceFromPlayer(rotation = target.rotation)

            if (raycast.type == HitResult.Type.BLOCK && raycast.blockPos == target.interactedBlockPos) {
                return target.rotation
            }
        }

        return super.getRotations(target)
    }

    override fun getCrosshairTarget(target: BlockPlacementTarget?, rotation: Rotation): BlockHitResult? {
        val crosshairTarget = super.getCrosshairTarget(target ?: return null, rotation)

        // Prefer a visible hit result
        if (crosshairTarget != null && target.doesCrosshairTargetMatchRequirements(crosshairTarget)) {
            return crosshairTarget
        }

        // Allow a non-visible hit result while down-scaffolding.
        if (ScaffoldDownFeature.shouldGoDown) {
            return target.blockHitResult
        }

        return null
    }

    private fun getFacePositionFactoryForConfig(predictedPos: Vec3, predictedPose: Pose, optimalLine: Line?):
        FaceTargetPositionFactory {
        val config = PositionFactoryConfiguration(
            predictedPos.add(0.0, player.getEyeHeight(predictedPose).toDouble(), 0.0),
            randomization,
        )

        return when (aim.getSelectedOption().name) {
            AimMode.CENTER.tag -> CenterTargetPositionFactory
            AimMode.RANDOM.tag -> RandomTargetPositionFactory
            AimMode.STABILIZED.tag -> StabilizedRotationTargetPositionFactory(config, optimalLine)
            AimMode.NEAREST_ROTATION.tag -> NearestRotationTargetPositionFactory(config)
            AimMode.REVERSE_YAW.tag -> ReverseYawTargetPositionFactory(config)
            AimMode.DIAGONAL_YAW.tag -> DiagonalYawTargetPositionFactory(config)
            AimMode.ANGLE_YAW.tag -> AngleYawTargetPositionFactory(config)
            AimMode.EDGE_POINT.tag -> EdgePointTargetPositionFactory(config)
            else -> StabilizedRotationTargetPositionFactory(config, optimalLine)
        }
    }

}
