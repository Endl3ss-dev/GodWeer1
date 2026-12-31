package baritone.pathing.movement.movements;


import baritone.Baritone;
import baritone.api.IBaritone;
import baritone.api.pathing.movement.MovementStatus;
import baritone.api.utils.BetterBlockPos;
import baritone.api.utils.RotationUtils;
import baritone.api.utils.input.Input;
import baritone.pathing.movement.CalculationContext;
import baritone.pathing.movement.Movement;
import baritone.pathing.movement.MovementHelper;
import baritone.pathing.movement.MovementState;
import baritone.utils.BlockStateInterface;
import baritone.utils.pathing.MutableMoveResult;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class MovementDescend extends Movement {
   private int numTicks = 0;
   public boolean forceSafeMode = false;

   @Override
   public MovementState updateState(MovementState var1) {
      super.updateState(var1);
      if (var1.getStatus() != MovementStatus.RUNNING) {
         return var1;
      } else {
         BlockPos var2 = this.ctx.playerFeet();
         BlockPos sx = new BlockPos(this.dest.getX() * 2 - this.src.getX(), this.dest.getY(), this.dest.getZ() * 2 - this.src.getZ());
         if (!var2.equals(this.dest) && !var2.equals(sx)
            || !MovementHelper.isLiquid(this.ctx, this.dest) && !(this.ctx.player().position().y - (double)this.dest.getY() < 0.5)) {
            if (this.safeMode()) {
               double sxx = ((double)this.src.getX() + 0.5) * 0.17 + ((double)this.dest.getX() + 0.5) * 0.83;
               double sxxx = ((double)this.src.getZ() + 0.5) * 0.17 + ((double)this.dest.getZ() + 0.5) * 0.83;
               var1.setTarget(
                     new MovementState.MovementTarget(
                        RotationUtils.calcRotationFromVec3d(this.ctx.playerHead(), new Vec3(sxx, (double)this.dest.getY(), sxxx), this.ctx.playerRotations())
                           .withPitch(this.ctx.playerRotations().getPitch()),
                        false
                     )
                  )
                  .setInput(Input.MOVE_FORWARD, true);
               return var1;
            } else {
               double sxx = this.ctx.player().position().x - ((double)this.dest.getX() + 0.5);
               double sxxx = this.ctx.player().position().z - ((double)this.dest.getZ() + 0.5);
               double sxxxx = Math.sqrt(sxx * sxx + sxxx * sxxx);
               double sxxxxx = this.ctx.player().position().x - ((double)this.src.getX() + 0.5);
               double sxxxxxx = this.ctx.player().position().z - ((double)this.src.getZ() + 0.5);
               double sxxxxxxx = Math.sqrt(sxxxxx * sxxxxx + sxxxxxx * sxxxxxx);
               var1.setInput(
                  Input.SNEAK,
                  Baritone.settings().allowWalkOnMagmaBlocks.value
                     && this.ctx.world().getBlockState(this.ctx.player().blockPosition().below()).is(Blocks.MAGMA_BLOCK)
               );
               if (!var2.equals(this.dest) || sxxxx > 0.25) {
                  if (this.numTicks++ < 20 && sxxxxxxx < 1.25) {
                     MovementHelper.moveTowards(this.ctx, var1, sx);
                  } else {
                     MovementHelper.moveTowards(this.ctx, var1, this.dest);
                  }
               }

               return var1;
            }
         } else {
            return var1.setStatus(MovementStatus.SUCCESS);
         }
      }
   }

   @Override
   public double calculateCost(CalculationContext var1) {
      MutableMoveResult var2 = new MutableMoveResult();
      cost(var1, this.src.x, this.src.y, this.src.z, this.dest.x, this.dest.z, var2);
      return var2.y != this.dest.y ? 1000000.0 : var2.cost;
   }

   public MovementDescend(IBaritone var1, BetterBlockPos var2, BetterBlockPos var3) {
      super(var1, var2, var3, new BetterBlockPos[]{var3.above(2), var3.above(), var3}, var3.below());
   }

   public boolean skipToAscend() {
      BlockPos var1 = this.dest.subtract(this.src.below()).offset(this.dest);
      return !MovementHelper.canWalkThrough(this.ctx, new BetterBlockPos(var1))
         && MovementHelper.canWalkThrough(this.ctx, new BetterBlockPos(var1).above())
         && MovementHelper.canWalkThrough(this.ctx, new BetterBlockPos(var1).above(2));
   }

   public static boolean dynamicFallCost(
      CalculationContext var0, int var1, int var2, int var3, int var4, int var5, double var6, BlockState var8, MutableMoveResult var9
   ) {
      if (var6 != 0.0 && var0.get(var4, var2 + 2, var5).getBlock() instanceof FallingBlock) {
         return false;
      } else if (!MovementHelper.canWalkThrough(var0, var4, var2 - 2, var5, var8)) {
         return false;
      } else {
         double var10 = 0.0;
         int sx = var2;
         int sxx = 3;

         while (true) {
            int sxxx = var2 - sxx;
            if (sxxx < var0.world.getMinY()) {
               return false;
            }

            boolean sxxxx = sxx >= var0.minFallHeight;
            BlockState sxxxxx = var0.get(var4, sxxx, var5);
            int sxxxxxx = sxx - (var2 - sx);
            double sxxxxxxx = 3.7062775075283763 + FALL_N_BLOCKS_COST[sxxxxxx] + var6 + var10;
            if (sxxxx && MovementHelper.isWater(sxxxxx)) {
               if (!MovementHelper.canWalkThrough(var0, var4, sxxx, var5, sxxxxx)) {
                  return false;
               }

               if (var0.assumeWalkOnWater) {
                  return false;
               }

               if (MovementHelper.isFlowing(var4, sxxx, var5, sxxxxx, var0.bsi)) {
                  return false;
               }

               if (!MovementHelper.canWalkOn(var0, var4, sxxx - 1, var5)) {
                  return false;
               }

               var9.x = var4;
               var9.y = sxxx;
               var9.z = var5;
               var9.cost = sxxxxxxx;
               return false;
            }

            if (sxxxx && var0.allowFallIntoLava && MovementHelper.isLava(sxxxxx)) {
               var9.x = var4;
               var9.y = sxxx;
               var9.z = var5;
               var9.cost = sxxxxxxx;
               return false;
            }

            if (sxxxxxx <= 11 && MovementHelper.isClimbable(sxxxxx.getBlock())) {
               var10 += FALL_N_BLOCKS_COST[sxxxxxx - 1];
               var10 += 6.666666666666667;
               sx = sxxx;
            } else if (!MovementHelper.canWalkThrough(var0, var4, sxxx, var5, sxxxxx)) {
               if (!MovementHelper.canWalkOn(var0, var4, sxxx, var5, sxxxxx)) {
                  return false;
               }

               if (MovementHelper.isBottomSlab(sxxxxx)) {
                  return false;
               }

               if (sxxxx && sxxxxxx <= var0.maxFallHeightNoWater + 1) {
                  var9.x = var4;
                  var9.y = sxxx + 1;
                  var9.z = var5;
                  var9.cost = sxxxxxxx;
                  return false;
               }

               if (sxxxx && var0.hasWaterBucket && sxxxxxx <= var0.maxFallHeightBucket + 1) {
                  var9.x = var4;
                  var9.y = sxxx + 1;
                  var9.z = var5;
                  var9.cost = sxxxxxxx + var0.placeBucketCost();
                  return true;
               }

               return false;
            }

            sxx++;
         }
      }
   }

   @Override
   protected Set<BetterBlockPos> calculateValidPositions() {
      return ImmutableSet.of(this.src, this.dest.above(), this.dest);
   }

   public boolean safeMode() {
      if (this.forceSafeMode) {
         return true;
      } else {
         BlockPos var1 = this.dest.subtract(this.src.below()).offset(this.dest);
         if (this.skipToAscend()) {
            return true;
         } else {
            for (int sx = 0; sx <= 2; sx++) {
               if (MovementHelper.avoidWalkingInto(BlockStateInterface.get(this.ctx, var1.above(sx)))) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   public static void cost(CalculationContext var0, int var1, int var2, int var3, int var4, int var5, MutableMoveResult var6) {
      double var7 = 0.0;
      BlockState sx = var0.get(var4, var2 - 1, var5);
      var7 += MovementHelper.getMiningDurationTicks(var0, var4, var2 - 1, var5, sx, false);
      if (!(var7 >= 1000000.0)) {
         var7 += MovementHelper.getMiningDurationTicks(var0, var4, var2, var5, false);
         if (!(var7 >= 1000000.0)) {
            var7 += MovementHelper.getMiningDurationTicks(var0, var4, var2 + 1, var5, true);
            if (!(var7 >= 1000000.0)) {
               Block sxx = var0.get(var1, var2 - 1, var3).getBlock();
               if (!MovementHelper.isClimbable(sxx)) {
                  BlockState sxxx = var0.get(var4, var2 - 2, var5);
                  if (!MovementHelper.canWalkOn(var0, var4, var2 - 2, var5, sxxx)) {
                     dynamicFallCost(var0, var1, var2, var3, var4, var5, var7, sxxx, var6);
                  } else if (sx.getBlock() != Blocks.LADDER && sx.getBlock() != Blocks.VINE && !MovementHelper.canUseFrostWalker(var0, sx)) {
                     double sxxxx = 3.7062775075283763;
                     if (sxx == Blocks.SOUL_SAND) {
                        sxxxx *= 2.0;
                     }

                     var7 += sxxxx + Math.max(FALL_N_BLOCKS_COST[1], 0.9265693768820937);
                     var6.x = var4;
                     var6.y = var2 - 1;
                     var6.z = var5;
                     var6.cost = var7;
                  }
               }
            }
         }
      }
   }

   public void forceSafeMode() {
      this.forceSafeMode = true;
   }

   @Override
   public void reset() {
      super.reset();
      this.numTicks = 0;
      this.forceSafeMode = false;
   }
}
