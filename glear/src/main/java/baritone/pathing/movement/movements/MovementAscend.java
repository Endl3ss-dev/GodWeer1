package baritone.pathing.movement.movements;


import baritone.Baritone;
import baritone.api.IBaritone;
import baritone.api.pathing.movement.MovementStatus;
import baritone.api.utils.BetterBlockPos;
import baritone.api.utils.input.Input;
import baritone.pathing.movement.CalculationContext;
import baritone.pathing.movement.Movement;
import baritone.pathing.movement.MovementHelper;
import baritone.pathing.movement.MovementState;
import baritone.utils.BlockStateInterface;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;

public class MovementAscend extends Movement {
   private int ticksWithoutPlacement = 0;

   @Override
   public void reset() {
      super.reset();
      this.ticksWithoutPlacement = 0;
   }

   @Override
   public double calculateCost(CalculationContext var1) {
      return cost(var1, this.src.x, this.src.y, this.src.z, this.dest.x, this.dest.z);
   }

   @Override
   public boolean safeToCancel(MovementState var1) {
      return var1.getStatus() != MovementStatus.RUNNING || this.ticksWithoutPlacement == 0;
   }

   @Override
   protected Set<BetterBlockPos> calculateValidPositions() {
      BetterBlockPos var1 = new BetterBlockPos(this.src.subtract(this.getDirection()).above());
      return ImmutableSet.of(this.src, this.src.above(), this.dest, var1, var1.above());
   }

   @Override
   public MovementState updateState(MovementState var1) {
      if (this.ctx.playerFeet().y < this.src.y) {
         return var1.setStatus(MovementStatus.UNREACHABLE);
      } else {
         super.updateState(var1);
         if (var1.getStatus() != MovementStatus.RUNNING) {
            return var1;
         } else if (!this.ctx.playerFeet().equals(this.dest) && !this.ctx.playerFeet().equals(this.dest.offset(this.getDirection().below()))) {
            BlockState var2 = BlockStateInterface.get(this.ctx, this.positionToPlace);
            if (!MovementHelper.canWalkOn(this.ctx, this.positionToPlace, var2)) {
               this.ticksWithoutPlacement++;
               if (MovementHelper.attemptToPlaceABlock(var1, this.baritone, this.dest.below(), false, true) == MovementHelper.PlaceResult.READY_TO_PLACE) {
                  var1.setInput(Input.SNEAK, true);
                  if (this.ctx.player().isCrouching()) {
                     var1.setInput(Input.CLICK_RIGHT, true);
                  }
               }

               if (this.ticksWithoutPlacement > 10) {
                  var1.setInput(Input.MOVE_BACK, true);
               }

               return var1;
            } else {
               MovementHelper.moveTowards(this.ctx, var1, this.dest);
               var1.setInput(Input.SNEAK, Baritone.settings().allowWalkOnMagmaBlocks.value && var2.is(Blocks.MAGMA_BLOCK));
               if (MovementHelper.isBottomSlab(var2) && !MovementHelper.isBottomSlab(BlockStateInterface.get(this.ctx, this.src.below()))) {
                  return var1;
               } else if (!Baritone.settings().assumeStep.value && !this.ctx.playerFeet().equals(this.src.above())) {
                  int sx = Math.abs(this.src.getX() - this.dest.getX());
                  int sxx = Math.abs(this.src.getZ() - this.dest.getZ());
                  double sxxx = (double)sx * Math.abs((double)this.dest.getX() + 0.5 - this.ctx.player().position().x)
                     + (double)sxx * Math.abs((double)this.dest.getZ() + 0.5 - this.ctx.player().position().z);
                  double sxxxx = (double)sxx * Math.abs((double)this.dest.getX() + 0.5 - this.ctx.player().position().x)
                     + (double)sx * Math.abs((double)this.dest.getZ() + 0.5 - this.ctx.player().position().z);
                  double sxxxxx = (double)sx * this.ctx.player().getDeltaMovement().z + (double)sxx * this.ctx.player().getDeltaMovement().x;
                  if (Math.abs(sxxxxx) > 0.1) {
                     return var1;
                  } else if (this.headBonkClear()) {
                     return var1.setInput(Input.JUMP, true);
                  } else {
                     return !(sxxx > 1.2) && !(sxxxx > 0.2) ? var1.setInput(Input.JUMP, true) : var1;
                  }
               } else {
                  return var1;
               }
            }
         } else {
            return var1.setStatus(MovementStatus.SUCCESS);
         }
      }
   }

   public MovementAscend(IBaritone var1, BetterBlockPos var2, BetterBlockPos var3) {
      super(var1, var2, var3, new BetterBlockPos[]{var3, var2.above(2), var3.above()}, var3.below());
   }

   public boolean headBonkClear() {
      BetterBlockPos var1 = this.src.above(2);

      for (int sx = 0; sx < 4; sx++) {
         BetterBlockPos sxx = var1.relative(Direction.from2DDataValue(sx));
         if (!MovementHelper.canWalkThrough(this.ctx, sxx)) {
            return false;
         }
      }

      return true;
   }

   public static double cost(CalculationContext var0, int var1, int var2, int var3, int var4, int var5) {
      BlockState var6 = var0.get(var4, var2, var5);
      double sx = 0.0;
      if (!MovementHelper.canWalkOn(var0, var4, var2, var5, var6)) {
         sx = var0.costOfPlacingAt(var4, var2, var5, var6);
         if (sx >= 1000000.0) {
            return 1000000.0;
         }

         if (!MovementHelper.isReplaceable(var4, var2, var5, var6, var0.bsi)) {
            return 1000000.0;
         }

         boolean sxx = false;

         for (int sxxx = 0; sxxx < 5; sxxx++) {
            int sxxxx = var4 + HORIZONTALS_BUT_ALSO_DOWN_____SO_EVERY_DIRECTION_EXCEPT_UP[sxxx].getStepX();
            int sxxxxx = var2 + HORIZONTALS_BUT_ALSO_DOWN_____SO_EVERY_DIRECTION_EXCEPT_UP[sxxx].getStepY();
            int sxxxxxx = var5 + HORIZONTALS_BUT_ALSO_DOWN_____SO_EVERY_DIRECTION_EXCEPT_UP[sxxx].getStepZ();
            if ((sxxxx != var1 || sxxxxxx != var3) && MovementHelper.canPlaceAgainst(var0.bsi, sxxxx, sxxxxx, sxxxxxx)) {
               sxx = true;
               break;
            }
         }

         if (!sxx) {
            return 1000000.0;
         }
      }

      BlockState sxx = var0.get(var1, var2 + 2, var3);
      if (!(var0.get(var1, var2 + 3, var3).getBlock() instanceof FallingBlock)
         || !MovementHelper.canWalkThrough(var0, var1, var2 + 1, var3) && sxx.getBlock() instanceof FallingBlock) {
         BlockState sxxxx = var0.get(var1, var2 - 1, var3);
         if (MovementHelper.isClimbable(sxxxx.getBlock())) {
            return 1000000.0;
         } else {
            boolean sxxxxx = MovementHelper.isBottomSlab(sxxxx);
            boolean sxxxxxx = MovementHelper.isBottomSlab(var6);
            if (sxxxxx && !sxxxxxx) {
               return 1000000.0;
            } else {
               double sxxxxxxx;
               if (sxxxxxx) {
                  if (sxxxxx) {
                     sxxxxxxx = Math.max(JUMP_ONE_BLOCK_COST, 4.63284688441047);
                     sxxxxxxx += var0.jumpPenalty;
                  } else {
                     sxxxxxxx = 4.63284688441047;
                  }
               } else {
                  if (var6.is(Blocks.SOUL_SAND)) {
                     sxxxxxxx = 9.26569376882094;
                  } else if (var6.is(Blocks.MAGMA_BLOCK)) {
                     sxxxxxxx = 15.384615384615383;
                  } else {
                     sxxxxxxx = Math.max(JUMP_ONE_BLOCK_COST, 4.63284688441047);
                  }

                  sxxxxxxx += var0.jumpPenalty;
               }

               double sxxxxxxxx = sxxxxxxx + sx;
               sxxxxxxxx += MovementHelper.getMiningDurationTicks(var0, var1, var2 + 2, var3, sxx, false);
               if (sxxxxxxxx >= 1000000.0) {
                  return 1000000.0;
               } else {
                  sxxxxxxxx += MovementHelper.getMiningDurationTicks(var0, var4, var2 + 1, var5, false);
                  return sxxxxxxxx >= 1000000.0 ? 1000000.0 : sxxxxxxxx + MovementHelper.getMiningDurationTicks(var0, var4, var2 + 2, var5, true);
               }
            }
         }
      } else {
         return 1000000.0;
      }
   }
}
