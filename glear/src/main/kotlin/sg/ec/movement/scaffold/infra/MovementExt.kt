/*
 * Ported from LiquidBounce utils/movement/DirectionalInput.kt and utils/movement/MovementUtils.kt
 * (getDegreesRelativeToView, getDirectionalInputForDegrees, findEdgeCollision,
 * collectCollisionBoundingBoxes).
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 * Copyright (c) 2015 - 2026 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
@file:Suppress("NOTHING_TO_INLINE")

package sg.ec.movement.scaffold.infra

import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet
import net.minecraft.client.Options
import net.minecraft.client.player.ClientInput
import net.minecraft.core.BlockPos
import net.minecraft.util.Mth
import net.minecraft.world.level.levelgen.structure.BoundingBox
import net.minecraft.world.entity.Pose
import net.minecraft.world.entity.player.Input
import net.minecraft.world.phys.AABB
import net.minecraft.world.phys.Vec3

data class DirectionalInput(
    val forwards: Boolean,
    val backwards: Boolean,
    val left: Boolean,
    val right: Boolean,
) {

    constructor(options: Options) : this(
        options.keyUp.isDown,
        options.keyDown.isDown,
        options.keyLeft.isDown,
        options.keyRight.isDown
    )

    /**
     * glear seam: LiquidBounce read `input.untransformed` (raw input before LB input
     * transformations). glear has no such mixin, so the current key presses are used —
     * this is what the original glear ScaffoldModule reads as well.
     */
    constructor(input: ClientInput) : this(
        input.keyPresses
    )

    constructor(input: Input) : this(
        input.forward,
        input.backward,
        input.left,
        input.right
    )

    constructor(movementForward: Float, movementSideways: Float) : this(
        forwards = movementForward > 0.0,
        backwards = movementForward < 0.0,
        left = movementSideways > 0.0,
        right = movementSideways < 0.0
    )

    fun invert(): DirectionalInput {
        return DirectionalInput(
            forwards = backwards,
            backwards = forwards,
            left = right,
            right = left
        )
    }

    val isMoving: Boolean
        get() = forwards != backwards || left != right

    companion object {
        @JvmField
        val NONE = DirectionalInput(forwards = false, backwards = false, left = false, right = false)

        @JvmField
        val FORWARDS = DirectionalInput(forwards = true, backwards = false, left = false, right = false)

        @JvmField
        val BACKWARDS = DirectionalInput(forwards = false, backwards = true, left = false, right = false)

        @JvmField
        val LEFT = DirectionalInput(forwards = false, backwards = false, left = true, right = false)

        @JvmField
        val RIGHT = DirectionalInput(forwards = false, backwards = false, left = false, right = true)

        @JvmField
        val FORWARDS_LEFT = DirectionalInput(forwards = true, backwards = false, left = true, right = false)

        @JvmField
        val FORWARDS_RIGHT = DirectionalInput(forwards = true, backwards = false, left = false, right = true)

        @JvmField
        val BACKWARDS_LEFT = DirectionalInput(forwards = false, backwards = true, left = true, right = false)

        @JvmField
        val BACKWARDS_RIGHT = DirectionalInput(forwards = false, backwards = true, left = false, right = true)
    }
}

/**
 * Returns the yaw difference the position is from the player position
 *
 * @param positionRelativeToPlayer relative position to player
 */
fun getDegreesRelativeToView(
    positionRelativeToPlayer: Vec3,
    yaw: Float = player.yRot,
): Float {
    val optimalYaw = positionRelativeToPlayer.yaw
    val currentYaw = Mth.wrapDegrees(yaw)

    return Mth.wrapDegrees(optimalYaw - currentYaw)
}

fun getDirectionalInputForDegrees(
    directionalInput: DirectionalInput,
    dgs: Float,
    deadAngle: Float = 20.0F,
): DirectionalInput {
    var forwards = directionalInput.forwards
    var backwards = directionalInput.backwards
    var left = directionalInput.left
    var right = directionalInput.right

    if (dgs > -90.0F + deadAngle && dgs < 90.0F - deadAngle) {
        forwards = true
    } else if (dgs < -90.0F - deadAngle || dgs > 90.0F + deadAngle) {
        backwards = true
    }

    if (dgs > 0.0F + deadAngle && dgs < 180.0F - deadAngle) {
        right = true
    } else if (dgs > -180.0F + deadAngle && dgs < 0.0F - deadAngle) {
        left = true
    }

    return DirectionalInput(forwards, backwards, left, right)
}

/**
 * Walks the line [from] -> [to] through collision boxes and returns the first point
 * where the player would fall off an edge, or `null` when no edge is hit.
 */
fun findEdgeCollision(
    from: Vec3,
    to: Vec3,
    allowedDropDown: Float = 0.5F,
): Vec3? {
    val lineVec = to - from
    if (lineVec.lengthSqr() <= 1.0E-12) {
        return null
    }

    val boundingBoxes = collectCollisionBoundingBoxes(from, to, allowedDropDown)

    var currentFrom = from

    val extendedFrom = from.fma(-1000.0, lineVec)
    val extendedTo = to.fma(1000.0, lineVec)

    val cache = ObjectOpenHashSet<AABB>()
    while (true) {
        val boxesContainingFrom = boundingBoxes.filterTo(cache) { it.contains(currentFrom) }

        // If there is no bounding box containing from, we would fall off
        if (boxesContainingFrom.isEmpty()) {
            return currentFrom
        }

        // If there is a bounding box that contains from and to, we won't collide with an edge
        if (boxesContainingFrom.any { it.contains(to) }) {
            return null
        }

        currentFrom =
            boxesContainingFrom.mapToArray {
                val res = it.clip(extendedTo, extendedFrom)

                // This ray-cast should never fail.
                requireNotNull(res.orElse(null)) {
                    "Raycast failed. This should be impossible. AABB=$it from=$from to=$to"
                }
            }.minBy { it.distanceToSqr(to) }

        boundingBoxes.removeAll(boxesContainingFrom)
        cache.clear()
    }
}

private fun collectCollisionBoundingBoxes(
    from: Vec3,
    to: Vec3,
    allowedDropDown: Float,
): ArrayList<AABB> {
    val playerDims = mc.player!!.getDimensions(Pose.STANDING)

    val fromBox: AABB = playerDims.makeBoundingBox(from)
    val toBox: AABB = playerDims.makeBoundingBox(to)

    val unionBox = fromBox.minmax(toBox)

    val fromBlockPos =
        BlockPos.containing(
            unionBox.minX - 0.3 - 1.0E-7,
            unionBox.minY - allowedDropDown - 1.0E-7,
            unionBox.minZ - 0.3 - 1.0E-7,
        )
    val toBlockPos =
        BlockPos.containing(
            unionBox.maxX + 0.3 + 1.0E-7,
            unionBox.minY + 1.0E-7,
            unionBox.maxZ + 0.3 + 1.0E-7,
        )

    val lineVec = to.subtract(from)
    val extendedFrom = from.fma(-1000.0, lineVec)
    val extendedTo = to.fma(1000.0, lineVec)

    val foundBoxes = ArrayList<AABB>()

    val world = mc.level!!

    for (pos in fromBlockPos..toBlockPos) {
        val state = world.getBlockState(pos)

        val collisionShape = state.getCollisionShape(world, pos)

        collisionShape.forAllBoxes { minX, minY, minZ, maxX, maxY, maxZ ->
            val adjustedBox =
                AABB(
                    minX - 0.3,
                    minY - 1.0,
                    minZ - 0.3,
                    maxX + 0.3,
                    maxY + allowedDropDown + 0.05,
                    maxZ + 0.3,
                ).move(pos)

            if (adjustedBox.clip(extendedFrom, extendedTo).isEmpty()) {
                return@forAllBoxes
            }

            foundBoxes.add(adjustedBox)
        }
    }

    return foundBoxes
}

// --- helpers previously living in net.ccbluex.fastutil ---

/**
 * Map collection to a list, LiquidBounce `net.ccbluex.fastutil.mapToArray` equivalent.
 * Returns List instead of Array: building a generic Array would need a reified type
 * parameter this helper does not have.
 */
inline fun <T, R> Iterable<T>.mapToArray(crossinline transform: (T) -> R): List<R> {
    val iterator = iterator()
    val list = ArrayList<R>()
    while (iterator.hasNext()) {
        list.add(transform(iterator.next()))
    }
    return list
}

/** @see BoundingBox iterator (LiquidBounce BlockBoxExtensions) */
fun BoundingBox.iterate(): Iterable<BlockPos> =
    BlockPos.betweenClosed(minX(), minY(), minZ(), maxX(), maxY(), maxZ())

operator fun BoundingBox.iterator(): Iterator<BlockPos> = iterate().iterator()
