/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce
 * utils/raytracing/Raytracing.kt (traceFromPlayer/traceFromPoint/hasLineOfSight)
 * — required by scaffold techniques (ScaffoldNormalTechnique/ScaffoldTechnique).
 *
 * glear seams:
 *  - `world`/`player`/`mc` resolve to the local ClientAccess.kt properties
 *    (LiquidBounce MinecraftExtensions equivalents).
 *  - `RotationManager.currentRotation ?: player.rotation` is replaced with
 *    `ServerRotation.rotation`, the same seam used by targetfinding — glear has no
 *    RotationManager; see ServerRotation.kt.
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold.infra

import net.minecraft.world.entity.Entity
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.ClipContext
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.HitResult
import net.minecraft.world.phys.Vec3
import net.minecraft.world.phys.shapes.CollisionContext
import kotlin.math.max

inline fun BlockGetter.clip(
    from: Vec3,
    to: Vec3,
    block: ClipContext.Block,
    fluid: ClipContext.Fluid,
    entity: Entity,
): BlockHitResult = this.clip(ClipContext(from, to, block, fluid, entity))

inline fun BlockGetter.clip(
    from: Vec3,
    to: Vec3,
    block: ClipContext.Block,
    fluid: ClipContext.Fluid,
    collisionContext: CollisionContext,
): BlockHitResult = this.clip(ClipContext(from, to, block, fluid, collisionContext))

fun traceFromPlayer(
    rotation: Rotation = ServerRotation.rotation,
    range: Double = max(player.blockInteractionRange(), player.entityInteractionRange()),
    block: ClipContext.Block = ClipContext.Block.OUTLINE,
    fluid: ClipContext.Fluid = ClipContext.Fluid.NONE,
    tickDelta: Float = 1f,
): BlockHitResult {
    return traceFromPoint(
        range = range,
        block = block,
        fluid = fluid,
        start = player.getEyePosition(tickDelta),
        direction = rotation.directionVector
    )
}

fun traceFromPoint(
    range: Double = max(player.blockInteractionRange(), player.entityInteractionRange()),
    block: ClipContext.Block = ClipContext.Block.OUTLINE,
    fluid: ClipContext.Fluid = ClipContext.Fluid.NONE,
    start: Vec3,
    direction: Vec3,
    entity: Entity = mc.cameraEntity!!,
): BlockHitResult {
    val end = start.add(direction.x * range, direction.y * range, direction.z * range)

    return world.clip(
        start,
        end,
        block,
        fluid,
        entity,
    )
}

/**
 * Allows you to check if a point is behind a wall
 *
 * @see net.minecraft.world.entity.LivingEntity.hasLineOfSight
 */
@JvmOverloads
fun hasLineOfSight(
    eyes: Vec3,
    vec3: Vec3,
    entity: Entity = player,
): Boolean {
    return entity.level().clip(
        eyes,
        vec3,
        ClipContext.Block.COLLIDER,
        ClipContext.Fluid.NONE,
        entity,
    ).type == HitResult.Type.MISS
}
