package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public final class NearbyBlockLookup implements MinecraftAccess {
   private static final String CONSTRUCTOR_ERROR = new String("This is a utility class and cannot be instantiated");

   public static BlockState find(Block block, int radius) {
      BlockPos minimum = MC.player.getBlockPosBelowThatAffectsMyMovement().offset(-radius, -radius, -radius);
      BlockPos maximum = MC.player.getBlockPosBelowThatAffectsMyMovement().offset(radius, radius, radius);

      for (int x = minimum.getX(); x < maximum.getX(); x++) {
         for (int y = minimum.getY(); y < maximum.getY(); y++) {
            for (int z = minimum.getZ(); z < maximum.getZ(); z++) {
               BlockPos position = new BlockPos(x, y, z);
               BlockState state = MC.level.getBlockState(position);
               if (state.getBlock().equals(block)) {
                  return state;
               }
            }
         }
      }

      return null;
   }

   private NearbyBlockLookup() {
      throw new UnsupportedOperationException(CONSTRUCTOR_ERROR);
   }
}
