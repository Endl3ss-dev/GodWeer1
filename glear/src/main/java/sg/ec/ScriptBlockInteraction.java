package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import dimasik.script.api.Block;
import dimasik.script.api.BlockTarget;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
public final class ScriptBlockInteraction {
   private static Object miningOwner;
   private static ClientLevel miningWorld;
   private static long lastMiningTick;
   private static boolean interacting;
   private static final String FACE_REQUIRED_MESSAGE = new String("Block face is required");
   private static final String INVALID_FACE_MESSAGE = new String("Face: down, up, north, south, west or east");
   private static final long MAX_ABSOLUTE_X = 30000000L;
   private static final long MAX_ABSOLUTE_Z = 30000000L;
   private static final double MAX_RAY_RANGE = 64.0;
   private static final String INVALID_RAY_RANGE_MESSAGE = new String("Ray range must be 0..64");
   private static final String BLOCK_ID_PATTERN = new String("[a-z0-9_.-]+:[a-z0-9_./-]+");
   private static final String INVALID_BLOCK_ID_MESSAGE = new String("Use a namespaced block ID");
   private static final String INVALID_SEARCH_BOUNDS_MESSAGE = new String("Radius 0..12; limit 1..256");
   private static final double RAY_ENDPOINT_EXTENSION = 0.001;
   private static final double RANGE_SQUARED_EPSILON = 1.0E-6;
   private static final double VISIBILITY_RANGE = 64.0;
   private static final double BLOCK_CENTER_X = 0.5;
   private static final double BLOCK_CENTER_Y = 0.5;
   private static final double BLOCK_CENTER_Z = 0.5;

   static void expireMining() {
      Minecraft minecraft = Minecraft.getInstance();
      if (miningOwner != null && (!canInteract() || minecraft.level != miningWorld || minecraft.level.getGameTime() - lastMiningTick > 1L)) {
         stopBreaking(miningOwner);
      }
   }

   static BlockTarget targetBlock(double range, boolean includeFluids) {
      if (Double.isFinite(range) && !(range < 0.0) && !(range > 64.0)) {
         Minecraft minecraft = Minecraft.getInstance();
         if (minecraft.player != null && minecraft.level != null) {
            Vec3 eyePosition = minecraft.player.getEyePosition();
            return targetView(
               minecraft.level
                  .clip(
                     new ClipContext(
                        eyePosition,
                        eyePosition.add(minecraft.player.getLookAngle().scale(range)),
                        net.minecraft.world.level.ClipContext.Block.OUTLINE,
                        includeFluids ? Fluid.ANY : Fluid.NONE,
                        minecraft.player
                     )
                  )
            );
         } else {
            return targetView((BlockHitResult)null);
         }
      } else {
         throw new IllegalArgumentException(INVALID_RAY_RANGE_MESSAGE);
      }
   }

   static boolean shouldRetainMining(boolean attacking) {
      expireMining();
      if (miningOwner == null) {
         return false;
      } else if (!attacking && !UnhookState.诶Б()) {
         return true;
      } else {
         stopBreaking(miningOwner);
         return false;
      }
   }

   static void stopBreaking(Object owner) {
      if (miningOwner == owner && owner != null) {
         Minecraft minecraft = Minecraft.getInstance();
         ClientLevel previousWorld = miningWorld;
         miningOwner = null;
         miningWorld = null;
         if (minecraft.gameMode != null && minecraft.level == previousWorld) {
            minecraft.gameMode.stopDestroyBlock();
         }
      }
   }

   private static Direction parseFace(String face) {
      if (face == null) {
         throw new IllegalArgumentException(FACE_REQUIRED_MESSAGE);
      } else {
         try {
            return Direction.valueOf(face.toUpperCase(Locale.ROOT));
         } catch (IllegalArgumentException var2) {
            throw new IllegalArgumentException(INVALID_FACE_MESSAGE);
         }
      }
   }

   static List<Block> findBlocks(String blockType, int radius, int limit) {
      if (blockType == null || !blockType.matches(BLOCK_ID_PATTERN)) {
         throw new IllegalArgumentException(INVALID_BLOCK_ID_MESSAGE);
      } else if (radius >= 0 && radius <= 12 && limit >= 1 && limit <= 256) {
         Minecraft minecraft = Minecraft.getInstance();
         if (minecraft.player != null && minecraft.level != null) {
            BlockPos origin = minecraft.player.blockPosition();
            ArrayList<Block> blocks = new ArrayList<>();

            for (int offsetX = -radius; offsetX <= radius; offsetX++) {
               for (int offsetY = -radius; offsetY <= radius; offsetY++) {
                  for (int offsetZ = -radius; offsetZ <= radius; offsetZ++) {
                     int x = origin.getX() + offsetX;
                     int y = origin.getY() + offsetY;
                     int z = origin.getZ() + offsetZ;
                     Block block = ScriptGameAccess.blockView(x, y, z);
                     if (block.loaded() && block.type().equals(blockType)) {
                        blocks.add(block);
                     }
                  }
               }
            }

            blocks.sort(
               Comparator.comparingDouble(
                  candidate -> minecraft.player.distanceToSqr((double)candidate.x() + 0.5, (double)candidate.y() + 0.5, (double)candidate.z() + 0.5)
               )
            );
            return List.copyOf(blocks.subList(0, Math.min(limit, blocks.size())));
         } else {
            return List.of();
         }
      } else {
         throw new IllegalArgumentException(INVALID_SEARCH_BOUNDS_MESSAGE);
      }
   }

   private static BlockTarget targetView(BlockHitResult hit) {
      if (hit != null && hit.getType() == Type.BLOCK && isUsablePosition(hit.getBlockPos())) {
         BlockPos position = hit.getBlockPos();
         Vec3 location = hit.getLocation();
         return new BlockTarget(true, position.getX(), position.getY(), position.getZ(), hit.getDirection().getName(), location.x, location.y, location.z);
      } else {
         return new BlockTarget(false, 0, 0, 0, "", 0.0, 0.0, 0.0);
      }
   }

   static boolean useBlock(int x, int y, int z, String face, boolean offHand) {
      Direction direction = parseFace(face);
      if (canInteract() && !interacting) {
         Minecraft minecraft = Minecraft.getInstance();
         BlockHitResult hit = traceFace(new BlockPos(x, y, z), direction, minecraft.player.blockInteractionRange());
         return hit != null && interactWithBlock(hit, offHand);
      } else {
         return false;
      }
   }

   private static boolean canInteract() {
      Minecraft minecraft = Minecraft.getInstance();
      return minecraft.player != null && minecraft.level != null && minecraft.gameMode != null && minecraft.gui.screen() == null;
   }

   static boolean breakBlock(Object owner, int x, int y, int z, String face) {
      Direction direction = parseFace(face);
      expireMining();
      if (canInteract() && !interacting && (miningOwner == null || miningOwner == owner)) {
         Minecraft minecraft = Minecraft.getInstance();
         if (miningOwner == owner && lastMiningTick == minecraft.level.getGameTime()) {
            return false;
         } else {
            BlockPos position = new BlockPos(x, y, z);
            BlockHitResult hit = traceFace(position, direction, minecraft.player.blockInteractionRange());
            if (hit == null || minecraft.level.getBlockState(position).isAir()) {
               stopBreaking(owner);
               return false;
            } else if (miningOwner == null && minecraft.gameMode.isDestroying()) {
               return false;
            } else {
               ScriptBlockUpdates.rememberBeforeInteraction(position);
               miningOwner = owner;
               miningWorld = minecraft.level;
               lastMiningTick = minecraft.level.getGameTime();
               interacting = true;

               boolean var10;
               try {
                  boolean continued = minecraft.gameMode.continueDestroyBlock(position, direction);
                  if (continued) {
                     minecraft.player.swing(InteractionHand.MAIN_HAND);
                  }

                  var10 = continued;
               } finally {
                  interacting = false;
                  if (miningOwner != owner && minecraft.gameMode != null) {
                     minecraft.gameMode.stopDestroyBlock();
                  }
               }

               return var10;
            }
         }
      } else {
         return false;
      }
   }

   private static boolean isUsablePosition(BlockPos position) {
      Minecraft minecraft = Minecraft.getInstance();
      return minecraft.level != null
         && Math.abs((long)position.getX()) <= 30000000L
         && Math.abs((long)position.getZ()) <= 30000000L
         && position.getY() >= minecraft.level.getMinY()
         && position.getY() <= minecraft.level.getMaxY()
         && minecraft.level.hasChunkAt(position)
         && minecraft.level.getWorldBorder().isWithinBounds(position);
   }

   static boolean placeBlock(int x, int y, int z, boolean offHand) {
      if (canInteract() && !interacting) {
         Minecraft minecraft = Minecraft.getInstance();
         BlockPos position = new BlockPos(x, y, z);
         if (isUsablePosition(position) && minecraft.level.getBlockState(position).canBeReplaced()) {
            InteractionHand hand = offHand ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
            ItemStack stack = minecraft.player.getItemInHand(hand);
            if (!(stack.getItem() instanceof BlockItem)) {
               return false;
            } else {
               for (Direction face : Direction.values()) {
                  BlockPos neighbor = position.relative(face.getOpposite());
                  if (isUsablePosition(neighbor)) {
                     BlockState neighborState = minecraft.level.getBlockState(neighbor);
                     net.minecraft.world.level.block.Block neighborBlock = neighborState.getBlock();
                     if (minecraft.player.isSecondaryUseActive()
                        || neighborState.getMenuProvider(minecraft.level, neighbor) == null
                           && !(neighborBlock instanceof DoorBlock)
                           && !(neighborBlock instanceof TrapDoorBlock)
                           && !(neighborBlock instanceof FenceGateBlock)
                           && !(neighborBlock instanceof ButtonBlock)
                           && !(neighborBlock instanceof LeverBlock)
                           && !(neighborBlock instanceof BedBlock)
                           && !(neighborBlock instanceof CakeBlock)
                           && !(neighborBlock instanceof NoteBlock)
                           && !(neighborBlock instanceof RespawnAnchorBlock)
                           && !neighborState.is(Blocks.ENDER_CHEST)
                           && !neighborState.is(Blocks.JUKEBOX)) {
                        BlockHitResult hit = traceFace(neighbor, face, minecraft.player.blockInteractionRange());
                        if (hit != null) {
                           BlockPlaceContext placement = new BlockPlaceContext(minecraft.player, hand, stack, hit);
                           if (placement.getClickedPos().equals(position) && placement.canPlace()) {
                              ScriptBlockUpdates.rememberBeforeInteraction(position);
                              return interactWithBlock(hit, offHand);
                           }
                        }
                     }
                  }
               }

               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static BlockHitResult traceFace(BlockPos position, Direction face, double range) {
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.player != null && isUsablePosition(position)) {
         Vec3 eyePosition = minecraft.player.getEyePosition();
         BlockPlacementHit sample = VoxelShapeFaceSampler.sampleFace(
            minecraft.level.getBlockState(position).getShape(minecraft.level, position), position, face, eyePosition, range
         );
         if (sample == null) {
            return null;
         } else {
            Vec3 ray = sample.hitVec().subtract(eyePosition);
            BlockHitResult hit = minecraft.level
               .clip(
                  new ClipContext(
                     eyePosition,
                     sample.hitVec().add(ray.normalize().scale(0.001)),
                     net.minecraft.world.level.ClipContext.Block.OUTLINE,
                     Fluid.NONE,
                     minecraft.player
                  )
               );
            return hit.getType() == Type.BLOCK
                  && hit.getBlockPos().equals(position)
                  && hit.getDirection() == face
                  && eyePosition.distanceToSqr(hit.getLocation()) <= range * range + 1.0E-6
               ? hit
               : null;
         }
      } else {
         return null;
      }
   }

   private static boolean interactWithBlock(BlockHitResult hit, boolean offHand) {
      Minecraft minecraft = Minecraft.getInstance();
      InteractionHand hand = offHand ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
      ScriptBlockUpdates.rememberBeforeInteraction(hit.getBlockPos());
      interacting = true;

      boolean var5;
      try {
         InteractionResult result = minecraft.gameMode.useItemOn(minecraft.player, hand, hit);
         if (result == null || !result.consumesAction()) {
            return false;
         }

         minecraft.player.swing(hand);
         var5 = true;
      } finally {
         interacting = false;
      }

      return var5;
   }

   static boolean visibleBlock(int x, int y, int z) {
      Minecraft minecraft = Minecraft.getInstance();
      if (minecraft.player != null && minecraft.level != null) {
         for (Direction face : Direction.values()) {
            if (traceFace(new BlockPos(x, y, z), face, 64.0) != null) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
