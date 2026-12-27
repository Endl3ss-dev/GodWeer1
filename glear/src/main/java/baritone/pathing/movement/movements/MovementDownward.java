package baritone.pathing.movement.movements;

import baritone.api.IBaritone;
import baritone.api.pathing.movement.MovementStatus;
import baritone.api.utils.BetterBlockPos;
import baritone.pathing.movement.CalculationContext;
import baritone.pathing.movement.Movement;
import baritone.pathing.movement.MovementHelper;
import baritone.pathing.movement.MovementState;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class MovementDownward extends Movement {
   private int numTicks = 0;

   public MovementDownward(IBaritone var1, BetterBlockPos var2, BetterBlockPos var3) {
      super(var1, var2, var3, new BetterBlockPos[]{var3});
   }

   @Override
   public void reset() {
      super.reset();
      this.numTicks = 0;
   }

   @Override
   public MovementState updateState(MovementState var1) {
      super.updateState(var1);
      if (var1.getStatus() != MovementStatus.RUNNING) {
         return var1;
      } else if (this.ctx.playerFeet().equals(this.dest)) {
         return var1.setStatus(MovementStatus.SUCCESS);
      } else if (!this.playerInValidPosition()) {
         return var1.setStatus(MovementStatus.UNREACHABLE);
      } else {
         double var2 = this.ctx.player().position().x - ((double)this.dest.getX() + 0.5);
         double sx = this.ctx.player().position().z - ((double)this.dest.getZ() + 0.5);
         double sxx = Math.sqrt(var2 * var2 + sx * sx);
         if (this.numTicks++ < 10 && sxx < 0.2) {
            return var1;
         } else {
            MovementHelper.moveTowards(this.ctx, var1, this.positionsToBreak[0]);
            return var1;
         }
      }
   }

   @Override
   protected Set<BetterBlockPos> calculateValidPositions() {
      return ImmutableSet.of(this.src, this.dest);
   }

   @Override
   public double calculateCost(CalculationContext var1) {
      return cost(var1, this.src.x, this.src.y, this.src.z);
   }

   public static double cost(CalculationContext var0, int var1, int var2, int var3) {
      if (!var0.allowDownward) {
         return 1000000.0;
      } else if (!MovementHelper.canWalkOn(var0, var1, var2 - 2, var3)) {
         return 1000000.0;
      } else {
         BlockState var4 = var0.get(var1, var2 - 1, var3);
         Block sx = var4.getBlock();
         return sx != Blocks.LADDER && sx != Blocks.VINE
            ? FALL_N_BLOCKS_COST[1] + MovementHelper.getMiningDurationTicks(var0, var1, var2 - 1, var3, var4, false)
            : 6.666666666666667;
      }
   }
}
