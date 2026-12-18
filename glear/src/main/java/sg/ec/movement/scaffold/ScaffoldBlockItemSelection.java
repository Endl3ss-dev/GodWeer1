/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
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
// Ported from LiquidBounce ScaffoldBlockItemSelection.kt (106 lines), Kotlin -> Java 1:1.
// LB's ValueGroup has no glear equivalent (plan section 2): the two blocks(...) settings
// become static TextSettings with the same defaults the old glear scaffold used.
package sg.ec.movement.scaffold;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import sg.ec.Setting;
import sg.ec.TextSetting;

import static sg.ec.MinecraftAccess.MC;

/**
 * Shared block-item validity rules for scaffold (and, in LB, the inventory cleaner).
 */
public final class ScaffoldBlockItemSelection {

   private ScaffoldBlockItemSelection() {
   }

   /**
    * A list of blocks which may not be placed (apart from the usual checks), so inv cleaner and
    * scaffold won't count them as blocks.
    */
   private static final TextSetting DISALLOWED_BLOCKS_TO_PLACE =
      new TextSetting("Disallowed", "tnt,cobweb,nether_portal");

   /**
    * @see #isBlockUnfavourable(ItemStack)
    */
   private static final TextSetting UNFAVORABLE_BLOCKS_TO_PLACE =
      new TextSetting("Unfavorable", "crafting_table,jigsaw,smithing_table,fletching_table,enchanting_table,cauldron,magma_block");

   /**
    * Settings of this group; the scaffold module registers them (plan item I5).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{DISALLOWED_BLOCKS_TO_PLACE, UNFAVORABLE_BLOCKS_TO_PLACE};
   }

   public static boolean isValidBlock(ItemStack stack) {
      if (stack == null) {
         return false;
      }

      Block block = getBlock(stack);

      if (block == null) {
         return false;
      }

      BlockState defaultState = block.defaultBlockState();

      if (!defaultState.entityCanStandOnFace(MC.level, BlockPos.ZERO, MC.player, Direction.UP)) {
         return false;
      }

      // We don't want to suicide...
      if (block instanceof FallingBlock) {
         return false;
      }

      return !listed(DISALLOWED_BLOCKS_TO_PLACE, BuiltInRegistries.BLOCK.getKey(block).getPath());
   }

   /**
    * Special handling for unfavourable blocks (like crafting tables, slabs, etc.):
    * <ul>
    * <li>scaffold: unfavourable blocks are only used when there is no other option left</li>
    * <li>inv cleaner: unfavourable blocks are not used as blocks</li>
    * </ul>
    */
   public static boolean isBlockUnfavourable(ItemStack stack) {
      Block block = getBlock(stack);

      if (block == null) {
         return true;
      }

      // We dislike slippery blocks...
      if (block.getFriction() > 0.6F) {
         return true;
      }

      // We dislike soul sand and slime...
      if (block.getSpeedFactor() < 1.0F) {
         return true;
      }

      // We hate honey...
      if (block.getJumpFactor() < 1.0F) {
         return true;
      }

      // We don't want to place bee hives, chests, spawners, etc.
      if (block instanceof BaseEntityBlock) {
         return true;
      }

      // We don't like slabs etc.
      if (!block.defaultBlockState().isCollisionShapeFullBlock(MC.level, BlockPos.ZERO)) {
         return true;
      }

      // Is there a hard coded answer?
      return listed(UNFAVORABLE_BLOCKS_TO_PLACE, BuiltInRegistries.BLOCK.getKey(block).getPath());
   }

   private static Block getBlock(ItemStack stack) {
      return stack.getItem() instanceof BlockItem blockItem ? blockItem.getBlock() : null;
   }

   /**
    * Comma-separated block-name list membership, verbatim from the old glear scaffold:
    * trims whitespace, tolerates a {@code minecraft:} prefix and matches the name
    * case-insensitively.
    */
   static boolean listed(TextSetting setting, String name) {
      String list = setting.getValue();

      for (int i = 0; i < list.length(); ) {
         int comma = list.indexOf(',', i);
         int end = comma < 0 ? list.length() : comma;
         while (i < end && Character.isWhitespace(list.charAt(i))) i++;
         while (end > i && Character.isWhitespace(list.charAt(end - 1))) end--;
         if (list.startsWith("minecraft:", i)) i += 10;
         if (end - i == name.length() && list.regionMatches(true, i, name, 0, name.length())) return true;
         if (comma < 0) break;
         i = comma + 1;
      }

      return false;
   }
}
