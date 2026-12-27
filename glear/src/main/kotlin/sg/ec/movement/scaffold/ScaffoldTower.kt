/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold tower/ScaffoldTower.kt +
 * tower/ScaffoldTowerNone.kt.
 *
 * Scope (plan §0): only the default "None" mode is ported — Motion/Pulldown/Karhu/Vulcan/
 * Hypixel are excluded, so the tower branch in getTargetedPosition is effectively dead code
 * kept 1:1 for structure.
 *
 * glear seam: LiquidBounce `Mode`/`ModeValueGroup` (parent linkage) do not exist here —
 * the active mode is selected by the module's ModeSetting("Tower") instead.
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold

import net.minecraft.core.BlockPos

sealed class ScaffoldTower(val name: String) {

    /**
     * Overwrites the [ScaffoldModule.getTargetedPosition] with a tower-specific one.
     */
    open fun getTargetedPosition(blockPos: BlockPos): BlockPos {
        return blockPos.below()
    }
}

object ScaffoldTowerNone : ScaffoldTower("None")
