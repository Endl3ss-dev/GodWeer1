/*
 * Ported from LiquidBounce ScaffoldBlockItemSelection.kt
 * (ValueGroup + blocks() delegate → glear TextSetting, see glear ScaffoldModule:83/84/135).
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
package sg.ec.movement.scaffold

import sg.ec.TextSetting
import sg.ec.movement.scaffold.infra.getBlock
import sg.ec.movement.scaffold.infra.mc
import sg.ec.movement.scaffold.infra.player
import sg.ec.movement.scaffold.infra.world
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.block.BaseEntityBlock
import net.minecraft.world.level.block.FallingBlock

object ScaffoldBlockItemSelection {

    /**
     * A list of blocks which may not be placed (apart from the usual checks), so inv cleaner and scaffold
     * won't count them as blocks.
     *
     * glear seam: LiquidBounce `blocks()` value-group delegate replaced by TextSetting —
     * the same pattern the original glear ScaffoldModule uses.
     */
    @JvmField
    val disallowed: TextSetting = TextSetting("Disallowed", "tnt,cobweb,nether_portal")

    /**
     * @see [ScaffoldBlockItemSelection.isBlockUnfavourable]
     */
    @JvmField
    val unfavorable: TextSetting =
        TextSetting("Unfavorable", "crafting_table,jigsaw,smithing_table,fletching_table,enchanting_table,cauldron,magma_block")

    fun isValidBlock(stack: ItemStack?): Boolean {
        if (stack == null) {
            return false
        }

        val block = stack.getBlock() ?: return false
        val defaultState = block.defaultBlockState()

        return when {
            !defaultState.entityCanStandOnFace(world, BlockPos.ZERO, player, Direction.UP) -> {
                false
            }
            // We don't want to suicide...
            block is FallingBlock -> false
            else -> !listed(disallowed, BuiltInRegistries.BLOCK.getKey(block).path)
        }
    }

    /**
     * Special handling for unfavourable blocks (like crafting tables, slabs, etc.):
     * - ScaffoldModule: Unfavourable blocks are only used when there is no other option left
     * - inv cleaner: Unfavourable blocks are not used as blocks by inv-cleaner.
     */
    fun isBlockUnfavourable(stack: ItemStack): Boolean {
        val block = stack.getBlock() ?: return true
        return when {
            // We dislike slippery blocks...
            block.friction > 0.6F -> true
            // We dislike soul sand and slime...
            block.speedFactor < 1.0F -> true
            // We hate honey...
            block.jumpFactor < 1.0F -> true
            // We don't want to place bee hives, chests, spawners, etc.
            block is BaseEntityBlock -> true
            // We don't like slabs etc.
            !block.defaultBlockState().isCollisionShapeFullBlock(mc.level!!, BlockPos.ZERO) -> true
            // Is there a hard coded answer?
            else -> listed(unfavorable, BuiltInRegistries.BLOCK.getKey(block).path)
        }
    }

    /**
     * Comma-separated block name list lookup. Ported from glear ScaffoldModule.listed(TextSetting, String).
     */
    private fun listed(setting: TextSetting, name: String): Boolean {
        val list = setting.getValue()
        var i = 0
        while (i < list.length) {
            val comma = list.indexOf(',', i)
            var end = if (comma < 0) list.length else comma
            while (i < end && list[i].isWhitespace()) i++
            while (end > i && list[end - 1].isWhitespace()) end--
            val start = if (list.startsWith("minecraft:", i)) i + 10 else i
            if (end - start == name.length && list.regionMatches(start, name, 0, name.length, ignoreCase = true)) {
                return true
            }
            if (comma < 0) break
            i = comma + 1
        }
        return false
    }
}
