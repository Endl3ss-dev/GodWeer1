package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.TrapDoorBlock;

public class InteractionCheckEvent extends CancellableEvent {
   private final InteractionCheckEvent.TargetType targetType;

   public InteractionCheckEvent(InteractionCheckEvent.TargetType targetType) {
      this.targetType = targetType;
   }

   public InteractionCheckEvent.TargetType getTargetType() {
      return this.targetType;
   }

   public static enum TargetType {
      CHEST,
      ENDER_CHEST,
      BARREL,
      SHULKER_BOX,
      FURNACE,
      CRAFTING_TABLE,
      ANVIL,
      HOPPER,
      DISPENSER,
      DROPPER,
      BREWING_STAND,
      ENCHANTING_TABLE,
      BEACON,
      JUKEBOX,
      NOTE_BLOCK,
      DOOR,
      TRAPDOOR,
      FENCE_GATE,
      FENCE,
      BUTTON,
      LEVER,
      BED,
      RESPAWN_ANCHOR,
      LECTERN,
      GRINDSTONE,
      STONECUTTER,
      SMITHING_TABLE,
      CARTOGRAPHY_TABLE,
      LOOM,
      COMPOSTER,
      CAKE,
      BELL,
      DECORATED_POT,
      CRAFTER,
      ARMOR_STAND;

      public static InteractionCheckEvent.TargetType fromBlock(Block block) {
         if (block == null) {
            return null;
         } else if (block instanceof ChestBlock) {
            return CHEST;
         } else if (block == Blocks.ENDER_CHEST) {
            return ENDER_CHEST;
         } else if (block == Blocks.BARREL) {
            return BARREL;
         } else if (block instanceof ShulkerBoxBlock) {
            return SHULKER_BOX;
         } else if (block instanceof AbstractFurnaceBlock) {
            return FURNACE;
         } else if (block == Blocks.CRAFTING_TABLE) {
            return CRAFTING_TABLE;
         } else if (block instanceof AnvilBlock) {
            return ANVIL;
         } else if (block == Blocks.HOPPER) {
            return HOPPER;
         } else if (block == Blocks.DROPPER) {
            return DROPPER;
         } else if (block == Blocks.DISPENSER) {
            return DISPENSER;
         } else if (block == Blocks.BREWING_STAND) {
            return BREWING_STAND;
         } else if (block == Blocks.ENCHANTING_TABLE) {
            return ENCHANTING_TABLE;
         } else if (block == Blocks.BEACON) {
            return BEACON;
         } else if (block == Blocks.JUKEBOX) {
            return JUKEBOX;
         } else if (block == Blocks.NOTE_BLOCK) {
            return NOTE_BLOCK;
         } else if (block instanceof DoorBlock) {
            return DOOR;
         } else if (block instanceof TrapDoorBlock) {
            return TRAPDOOR;
         } else if (block instanceof FenceGateBlock) {
            return FENCE_GATE;
         } else if (block instanceof FenceBlock) {
            return FENCE;
         } else if (block instanceof ButtonBlock) {
            return BUTTON;
         } else if (block == Blocks.LEVER) {
            return LEVER;
         } else if (block instanceof BedBlock) {
            return BED;
         } else if (block == Blocks.RESPAWN_ANCHOR) {
            return RESPAWN_ANCHOR;
         } else if (block == Blocks.LECTERN) {
            return LECTERN;
         } else if (block == Blocks.GRINDSTONE) {
            return GRINDSTONE;
         } else if (block == Blocks.STONECUTTER) {
            return STONECUTTER;
         } else if (block == Blocks.SMITHING_TABLE) {
            return SMITHING_TABLE;
         } else if (block == Blocks.CARTOGRAPHY_TABLE) {
            return CARTOGRAPHY_TABLE;
         } else if (block == Blocks.LOOM) {
            return LOOM;
         } else if (block == Blocks.COMPOSTER) {
            return COMPOSTER;
         } else if (block instanceof CakeBlock) {
            return CAKE;
         } else if (block == Blocks.BELL) {
            return BELL;
         } else if (block == Blocks.DECORATED_POT) {
            return DECORATED_POT;
         } else {
            return block == Blocks.CRAFTER ? CRAFTER : null;
         }
      }

      public static InteractionCheckEvent.TargetType fromEntity(Entity entity) {
         return entity instanceof ArmorStand ? ARMOR_STAND : null;
      }
   }
}
