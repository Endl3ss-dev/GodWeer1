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
// Adapted from LiquidBounce utils/block/BlockExtensions.kt (doPlacement,
// handleActionsOnAccept, targetBlockPos), ported Kotlin -> Java 1:1.
package sg.ec;

import java.util.function.BooleanSupplier;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResult.SwingSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;

/**
 * LB {@code doPlacement(hitResult, rotation, hand, onPlacementSuccess, onItemUseSuccess, swingMode)}:
 * simulated BLOCK branch of vanilla {@code Minecraft.startUseItem}.
 *
 * <p>This function does not perform the surrounding checks from
 * {@code Minecraft.startUseItem}, such as whether the game mode is destroying a block,
 * the player's hands are busy, or the held item is enabled. Callers should perform the
 * applicable checks before calling this function (kept 1:1 with LB).</p>
 *
 * <p>Sits next to the existing {@link BlockPlacementController} (whose own retry flow,
 * {@code BlockPlacementController#со}, is untouched): both drive
 * {@code MultiPlayerGameMode.useItemOn}, this one being the direct per-attempt wrapper
 * Scaffold needs for LB's placement call sites.</p>
 *
 * @param rotation rotation used to produce {@code hitResult}
 */
public final class BlockPlacement implements MinecraftAccess {

   private BlockPlacement() {
   }

   /**
    * LB default-args variant: MAIN_HAND, both callbacks always succeed, DO_NOT_HIDE swing.
    */
   public static void doPlacement(BlockHitResult hitResult, Rotation rotation) {
      doPlacement(hitResult, rotation, InteractionHand.MAIN_HAND, () -> true, () -> true, SwingMode.DO_NOT_HIDE);
   }

   /**
    * @see #doPlacement(BlockHitResult, Rotation, InteractionHand, BooleanSupplier, BooleanSupplier, SwingMode)
    */
   public static void doPlacement(BlockHitResult hitResult, Rotation rotation, InteractionHand hand,
                                  BooleanSupplier onPlacementSuccess, BooleanSupplier onItemUseSuccess,
                                  SwingMode swingMode) {
      ItemStack stack = MC.player.getItemInHand(hand);
      int count = stack.getCount();

      InteractionResult useItemOnResult = MC.gameMode.useItemOn(MC.player, hand, hitResult);

      if (useItemOnResult instanceof InteractionResult.Fail) {
         return;
      }

      if (useItemOnResult instanceof InteractionResult.Pass) {
         // Ok, we cannot place on the block, so let's just use the item in the direction
         // without targeting a block (for buckets, etc.)
         if (!stack.isEmpty()) {
            // LB passed rotation.yaw/xRot here; 26.2 MultiPlayerGameMode.useItem only
            // takes (player, hand) — the placement rotation is already applied to the
            // player by the rotation pipeline before doPlacement [!].
            InteractionResult useItemResult = MC.gameMode.useItem(MC.player, hand);
            if (useItemResult instanceof InteractionResult.Success success) {
               if (success.swingSource() == SwingSource.CLIENT && onItemUseSuccess.getAsBoolean()) {
                  swingMode.swing(hand);
               }

               MC.gameRenderer.itemInHandRenderer.itemUsed(hand); // <- no condition on this
            }
         }
         return;
      }

      if (useItemOnResult.consumesAction()) {
         boolean wasStackUsed = !stack.isEmpty() && (stack.getCount() != count || MC.player.hasInfiniteMaterials());

         handleActionsOnAccept(hand, useItemOnResult, wasStackUsed, onPlacementSuccess, swingMode);
      }
   }

   /**
    * Swings item, resets equip progress and hand swing progress.
    *
    * @param wasStackUsed whether an item was consumed in order to place the block
    * @param shouldSwing  if the supplier returns true, swing the hand with {@code swingMode}
    */
   private static void handleActionsOnAccept(InteractionHand hand, InteractionResult interactionResult,
                                             boolean wasStackUsed, BooleanSupplier shouldSwing,
                                             SwingMode swingMode) {
      if (interactionResult instanceof InteractionResult.Success success
         && success.swingSource() != SwingSource.CLIENT) {
         return;
      }

      if (shouldSwing.getAsBoolean()) {
         swingMode.swing(hand);
      }

      if (wasStackUsed) {
         MC.gameRenderer.itemInHandRenderer.itemUsed(hand);
      }
   }

   /**
    * LB {@code BlockHitResult.targetBlockPos}: the block the hit would place against
    * (neighbor relative to the hit face).
    */
   public static BlockPos targetBlockPos(BlockHitResult hitResult) {
      return hitResult.getBlockPos().relative(hitResult.getDirection());
   }
}
