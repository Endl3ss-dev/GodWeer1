package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public record CrystalPlacementAction(
   BlockPos pos, Vec3 crystalPos, boolean needsObsidian, BlockPos digPos, float enemyDamage, float selfDamage, float estimatedBreakTicks
) {
   public CrystalPlacementAction(BlockPos var1, boolean var2, BlockPos var3) {
      this(var1, new Vec3((double)var1.getX() + 0.5, (double)var1.getY() + 1.0, (double)var1.getZ() + 0.5), var2, var3, 0.0F, 0.0F, 0.0F);
   }
}
