package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

public record BlockPlacementHit(BlockPos neighbor, Direction side, Vec3 hitVec, boolean inside) {
   public BlockPlacementHit(BlockPos neighbor, Direction side, Vec3 hitVec) {
      this(neighbor, side, hitVec, false);
   }
}
