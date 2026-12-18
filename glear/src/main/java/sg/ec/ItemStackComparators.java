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
// Ported from LiquidBounce ItemStackComparators.kt (132 lines), Kotlin -> Java 1:1 for the
// six comparators scaffold needs. Not ported (plan item C2 does not list them, scaffold does
// not use them) [!]: asHolderComparator (ItemStackHolder — inv-cleaner scope),
// comparingEnchantmentLevel, COMPARING_DESCRIPTION_ID.
package sg.ec;

import java.util.Comparator;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import sg.ec.movement.scaffold.ScaffoldBlockItemSelection;

import static sg.ec.MinecraftAccess.MC;

/**
 * Item stack comparators for block selection order.
 */
public final class ItemStackComparators {

   private ItemStackComparators() {
   }

   /**
    * Favourable blocks before unfavourable ones (LB {@code compareValuesBy { !isBlockUnfavourable }}).
    */
   public static final class PreferFavourableBlocks implements Comparator<ItemStack> {

      public static final PreferFavourableBlocks INSTANCE = new PreferFavourableBlocks();

      private PreferFavourableBlocks() {
      }

      @Override
      public int compare(ItemStack o1, ItemStack o2) {
         return Boolean.compare(
            !ScaffoldBlockItemSelection.isBlockUnfavourable(o1),
            !ScaffoldBlockItemSelection.isBlockUnfavourable(o2)
         );
      }
   }

   /**
    * Solid (redstone-conducting) blocks first.
    */
   public static final class PreferSolidBlocks implements Comparator<ItemStack> {

      public static final PreferSolidBlocks INSTANCE = new PreferSolidBlocks();

      private PreferSolidBlocks() {
      }

      @Override
      public int compare(ItemStack o1, ItemStack o2) {
         return Boolean.compare(
            defaultBlockState(o1).isRedstoneConductor(MC.level, BlockPos.ZERO),
            defaultBlockState(o2).isRedstoneConductor(MC.level, BlockPos.ZERO)
         );
      }
   }

   /**
    * Full-cube collision shape first.
    */
   public static final class PreferFullCubeBlocks implements Comparator<ItemStack> {

      public static final PreferFullCubeBlocks INSTANCE = new PreferFullCubeBlocks();

      private PreferFullCubeBlocks() {
      }

      @Override
      public int compare(ItemStack o1, ItemStack o2) {
         return Boolean.compare(
            defaultBlockState(o1).isCollisionShapeFullBlock(MC.level, BlockPos.ZERO),
            defaultBlockState(o2).isCollisionShapeFullBlock(MC.level, BlockPos.ZERO)
         );
      }
   }

   /**
    * This predicate sorts blocks by
    * <ol>
    * <li>least slipperiness</li>
    * <li>nearest jump velocity modifier to 1.0</li>
    * <li>nearest velocity jump modifier to 1.0</li>
    * </ol>
    */
   public static final class PreferWalkableBlocks implements Comparator<ItemStack> {

      public static final PreferWalkableBlocks INSTANCE = new PreferWalkableBlocks();

      private static final ComparatorChain<Block> CHAIN = new ComparatorChain<>(
         Comparator.<Block>comparingDouble(block -> block.getFriction()),
         Comparator.<Block>comparingDouble(block -> Math.abs(block.getJumpFactor() - 1.0)),
         Comparator.<Block>comparingDouble(block -> Math.abs(block.getSpeedFactor() - 1.0))
      );

      private PreferWalkableBlocks() {
      }

      @Override
      public int compare(ItemStack o1, ItemStack o2) {
         return CHAIN.compare(block(o1), block(o2));
      }
   }

   /**
    * We want to place average hard blocks such as stone or wood. We don't want to use obsidian
    * or leaves first (high/low hardness).
    *
    * <p>If {@code neutralRange} is enabled, there is a range of hardness values which are
    * accepted as <em>good</em>. If disabled we prefer the closest to the <em>ideal</em>
    * hardness value.</p>
    */
   public static final class PreferAverageHardBlocks implements Comparator<ItemStack> {

      private static final double GOOD_HARDNESS_MIN = 0.8;
      private static final double GOOD_HARDNESS_MAX = 2.0;
      private static final double IDEAL_HARDNESS = 1.7;

      private final boolean neutralRange;

      public PreferAverageHardBlocks(boolean neutralRange) {
         this.neutralRange = neutralRange;
      }

      @Override
      public int compare(ItemStack o1, ItemStack o2) {
         double o1HardnessDist = hardnessDist(o1);
         double o2HardnessDist = hardnessDist(o2);

         return Double.compare(o2HardnessDist, o1HardnessDist);
      }

      private double hardnessDist(ItemStack stack) {
         float hardness = defaultBlockState(stack).getDestroySpeed(MC.level, BlockPos.ZERO);

         // If neutral range is enabled, items with a specific range of hardness values should
         // be considered ideal.
         if (this.neutralRange && hardness >= GOOD_HARDNESS_MIN && hardness <= GOOD_HARDNESS_MAX) {
            return 0.0;
         }

         return Math.abs(IDEAL_HARDNESS - hardness);
      }
   }

   /**
    * Stack size ordering.
    */
   public static final class PreferStackSize {

      private PreferStackSize() {
      }

      public static final Comparator<ItemStack> PREFER_FEWER = Comparator.comparingInt(ItemStack::getCount);

      public static final Comparator<ItemStack> PREFER_MORE = PREFER_FEWER.reversed();
   }

   /**
    * LB {@code private fun ItemStack.block()} — unsafe cast, same as in Kotlin (non-block
    * stacks throw {@link ClassCastException}).
    */
   private static Block block(ItemStack stack) {
      return ((BlockItem) stack.getItem()).getBlock();
   }

   private static BlockState defaultBlockState(ItemStack stack) {
      return block(stack).defaultBlockState();
   }
}
