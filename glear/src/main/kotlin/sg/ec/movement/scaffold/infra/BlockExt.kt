/*
 * Ported from LiquidBounce utils/block/BlockExtensions.kt (subset used by scaffold),
 * utils/item/ItemExtensions.kt (getBlock) and utils/collection/RegistryExtensions.kt
 * (blockSortedSetOf).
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

import it.unimi.dsi.fastutil.objects.ObjectRBTreeSet
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.Registry
import net.minecraft.core.Vec3i
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.InteractionHand
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.SupportType
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.Vec3
import net.minecraft.world.phys.shapes.Shapes
import net.minecraft.world.phys.shapes.VoxelShape
import java.util.SortedSet

inline fun Vec3i.toBlockPos() = BlockPos(this)

/** @see net.ccbluex.liquidbounce.utils.block.state */
val BlockPos.state: BlockState? get() = mc.level?.getBlockState(this)

/** @see net.ccbluex.liquidbounce.utils.block.stateOrEmpty */
val BlockPos.stateOrEmpty: BlockState get() = state ?: Blocks.VOID_AIR.defaultBlockState()

fun BlockPos.getBlock(): Block? = state?.block

val BlockPos.collisionShape: VoxelShape
    get() = state?.getCollisionShape(world, this) ?: Shapes.empty()

val BlockPos.outlineShape: VoxelShape
    get() = state?.getShape(world, this) ?: Shapes.empty()

fun BlockPos.canStandOn(): Boolean {
    return this.state?.isFaceSturdy(world, this, Direction.UP, SupportType.CENTER) ?: false
}

/**
 * @see net.ccbluex.liquidbounce.utils.block.canBeReplacedWith
 */
fun BlockState.canBeReplacedWith(
    pos: BlockPos,
    usedStack: ItemStack,
): Boolean {
    val placementContext =
        net.minecraft.world.item.context.BlockPlaceContext(
            mc.player!!,
            InteractionHand.MAIN_HAND,
            usedStack,
            BlockHitResult(Vec3.atLowerCornerOf(pos), Direction.UP, pos, false),
        )

    return canBeReplaced(placementContext)
}

/** @see net.ccbluex.liquidbounce.utils.block.targetBlockPos */
val BlockHitResult.targetBlockPos: BlockPos get() = this.blockPos.relative(this.direction)

/** @see net.ccbluex.liquidbounce.utils.item.getBlock */
fun ItemStack.getBlock(): Block? {
    val item = this.item
    if (item !is BlockItem) {
        return null
    }

    return item.block
}

// --- RegistryExtensions (blockSortedSetOf) ---

fun <T : Any> Registry<T>.asComparator(): Comparator<T> = compareBy(this::getKey)

private val BLOCK_REGISTRY_COMPARATOR = BuiltInRegistries.BLOCK.asComparator()

fun blockSortedSetOf(): SortedSet<Block> = ObjectRBTreeSet(BLOCK_REGISTRY_COMPARATOR)

fun blockSortedSetOf(vararg blocks: Block): SortedSet<Block> =
    ObjectRBTreeSet(blocks, BLOCK_REGISTRY_COMPARATOR)
