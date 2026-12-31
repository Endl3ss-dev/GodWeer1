package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.Predicate;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class FilteredBlockRaycast {
   private FilteredBlockRaycast() {
   }

   public static BlockHitResult trace(LocalPlayer player, double range, Predicate<Block> filter) {
      Vec3 start = player.getEyePosition(1.0F);
      Vec3 direction = player.getViewVector(1.0F).normalize();
      Vec3 end = start.add(direction.scale(range));
      Level level = player.level();
      return (BlockHitResult)BlockGetter.traverseBlocks(
         start,
         end,
         level,
         (var4x, var5x) -> {
            BlockState state = var4x.getBlockState(var5x);
            Block block = state.getBlock();
            if (!filter.test(block)) {
               return null;
            } else {
               VoxelShape shape = state.getShape(var4x, var5x, CollisionContext.of(player));
               if (shape.isEmpty()) {
                  return null;
               } else {
                  BlockHitResult hit = var4x.clipWithInteractionOverride(start, end, var5x, shape, state);
                  if (hit == null) {
                     return null;
                  } else {
                     System.out
                        .println(
                           "[OpenWalls Raycast] block="
                              + hit.getBlockPos()
                              + ", side="
                              + hit.getDirection()
                              + ", hitPos="
                              + hit.getLocation()
                              + ", inside="
                              + hit.isInside()
                        );
                     return hit;
                  }
               }
            }
         },
         var2 -> BlockHitResult.miss(end, Direction.getApproximateNearest(-direction.x, -direction.y, -direction.z), BlockPos.containing(end))
      );
   }
}
