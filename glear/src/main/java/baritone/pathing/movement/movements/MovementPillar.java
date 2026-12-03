package baritone.pathing.movement.movements;

import baritone.api.IBaritone;
import baritone.api.pathing.movement.MovementStatus;
import baritone.api.utils.BetterBlockPos;
import baritone.api.utils.Rotation;
import baritone.api.utils.RotationUtils;
import baritone.api.utils.VecUtils;
import baritone.api.utils.input.Input;
import baritone.pathing.movement.CalculationContext;
import baritone.pathing.movement.Movement;
import baritone.pathing.movement.MovementHelper;
import baritone.pathing.movement.MovementState;
import baritone.utils.BlockStateInterface;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.phys.Vec3;

public class MovementPillar extends Movement {
   @Override
   public MovementState updateState(MovementState var1) {
      super.updateState(var1);
      if (var1.getStatus() != MovementStatus.RUNNING) {
         return var1;
      } else if (this.ctx.playerFeet().y < this.src.y) {
         return var1.setStatus(MovementStatus.UNREACHABLE);
      } else {
         BlockState var2 = BlockStateInterface.get(this.ctx, this.src);
         if (MovementHelper.isWater(var2) && MovementHelper.isWater(this.ctx, this.dest)) {
            var1.setTarget(
               new MovementState.MovementTarget(
                  RotationUtils.calcRotationFromVec3d(this.ctx.playerHead(), VecUtils.getBlockPosCenter(this.dest), this.ctx.playerRotations()), false
               )
            );
            Vec3 sx = VecUtils.getBlockPosCenter(this.dest);
            if (Math.abs(this.ctx.player().position().x - sx.x) > 0.2 || Math.abs(this.ctx.player().position().z - sx.z) > 0.2) {
               var1.setInput(Input.MOVE_FORWARD, true);
            }

            return this.ctx.playerFeet().equals(this.dest) ? var1.setStatus(MovementStatus.SUCCESS) : var1;
         } else {
            boolean sx = MovementHelper.isClimbable(var2.getBlock());
            Rotation sxx = RotationUtils.calcRotationFromVec3d(
               this.ctx.playerHead(), VecUtils.getBlockPosCenter(this.positionToPlace), this.ctx.playerRotations()
            );
            if (!sx) {
               var1.setTarget(new MovementState.MovementTarget(this.ctx.playerRotations().withPitch(sxx.getPitch()), true));
            }

            boolean sxxx = MovementHelper.canWalkOn(this.ctx, this.src) || sx;
            if (sx) {
               if (this.ctx.playerFeet().equals(this.dest)) {
                  return var1.setStatus(MovementStatus.SUCCESS);
               } else {
                  MovementHelper.moveTowards(this.ctx, var1, this.dest);
                  var1.setInput(Input.JUMP, true);
                  return var1;
               }
            } else if (!((baritone.Baritone)this.baritone).getInventoryBehavior().selectThrowawayForLocation(true, this.src.x, this.src.y, this.src.z)) {
               return var1.setStatus(MovementStatus.UNREACHABLE);
            } else {
               var1.setInput(Input.SNEAK, true);
               double sxxxx = this.ctx.player().position().x - ((double)this.dest.getX() + 0.5);
               double sxxxxx = this.ctx.player().position().z - ((double)this.dest.getZ() + 0.5);
               double sxxxxxx = Math.sqrt(sxxxx * sxxxx + sxxxxx * sxxxxx);
               double sxxxxxxx = Math.sqrt(
                  this.ctx.player().getDeltaMovement().x * this.ctx.player().getDeltaMovement().x
                     + this.ctx.player().getDeltaMovement().z * this.ctx.player().getDeltaMovement().z
               );
               if (sxxxxxx > 0.17) {
                  var1.setInput(Input.MOVE_FORWARD, true);
                  var1.setTarget(new MovementState.MovementTarget(sxx, true));
               } else if (sxxxxxxx < 0.05) {
                  var1.setInput(Input.JUMP, this.ctx.player().position().y < (double)this.dest.getY());
               }

               if (!sxxx) {
                  BlockState sxxxxxxxx = BlockStateInterface.get(this.ctx, this.src);
                  Block sxxxxxxxxx = sxxxxxxxx.getBlock();
                  if (!(sxxxxxxxxx instanceof AirBlock) && !sxxxxxxxx.canBeReplaced()) {
                     RotationUtils.reachable(this.ctx, this.src, this.ctx.playerController().getBlockReachDistance())
                        .map(var0 -> new MovementState.MovementTarget(var0, true))
                        .ifPresent(var1::setTarget);
                     var1.setInput(Input.JUMP, false);
                     var1.setInput(Input.CLICK_LEFT, true);
                     sxxx = false;
                  } else if (this.ctx.player().isCrouching()
                     && (this.ctx.isLookingAt(this.src.below()) || this.ctx.isLookingAt(this.src))
                     && this.ctx.player().position().y > (double)this.dest.getY() + 0.1) {
                     var1.setInput(Input.CLICK_RIGHT, true);
                  }
               }

               return this.ctx.playerFeet().equals(this.dest) && sxxx ? var1.setStatus(MovementStatus.SUCCESS) : var1;
            }
         }
      }
   }

   @Override
   protected boolean prepared(MovementState var1) {
      if (this.ctx.playerFeet().equals(this.src) || this.ctx.playerFeet().equals(this.src.below())) {
         Block var2 = BlockStateInterface.getBlock(this.ctx, this.src.below());
         if (MovementHelper.isClimbable(var2)) {
            var1.setInput(Input.SNEAK, true);
         }
      }

      return MovementHelper.isWater(this.ctx, this.dest.above()) ? true : super.prepared(var1);
   }

   public static double cost(CalculationContext var0, int var1, int var2, int var3) {
      BlockState var4 = var0.get(var1, var2, var3);
      Block sx = var4.getBlock();
      boolean sxx = MovementHelper.isClimbable(sx);
      BlockState sxxx = var0.get(var1, var2 - 1, var3);
      if (!sxx) {
         if (MovementHelper.isClimbable(sxxx.getBlock())) {
            return 1000000.0;
         }

         if (sxxx.getBlock() instanceof SlabBlock && sxxx.getValue(SlabBlock.TYPE) == SlabType.BOTTOM) {
            return 1000000.0;
         }
      }

      BlockState sxxxx = var0.get(var1, var2 + 2, var3);
      Block sxxxxx = sxxxx.getBlock();
      if (sxxxxx instanceof FenceGateBlock) {
         return 1000000.0;
      } else {
         BlockState sxxxxxx = null;
         if (MovementHelper.isWater(sxxxx) && MovementHelper.isWater(var4)) {
            sxxxxxx = var0.get(var1, var2 + 1, var3);
            if (MovementHelper.isWater(sxxxxxx)) {
               return 8.51063829787234;
            }
         }

         double sxxxxxxx = 0.0;
         if (!sxx) {
            sxxxxxxx = var0.costOfPlacingAt(var1, var2, var3, var4);
            if (sxxxxxxx >= 1000000.0) {
               return 1000000.0;
            }

            if (sxxx.getBlock() instanceof AirBlock) {
               sxxxxxxx += 0.1;
            }
         }

         if ((!MovementHelper.isLiquid(var4) || MovementHelper.canPlaceAgainst(var0.bsi, var1, var2 - 1, var3, sxxx))
            && (!MovementHelper.isLiquid(sxxx) || !var0.assumeWalkOnWater)) {
            if ((sx == Blocks.LILY_PAD || sx instanceof CarpetBlock) && !sxxx.getFluidState().isEmpty()) {
               return 1000000.0;
            } else {
               double sxxxxxxxx = MovementHelper.getMiningDurationTicks(var0, var1, var2 + 2, var3, sxxxx, true);
               if (sxxxxxxxx >= 1000000.0) {
                  return 1000000.0;
               } else {
                  if (sxxxxxxxx != 0.0) {
                     if (MovementHelper.isClimbable(sxxxxx)) {
                        sxxxxxxxx = 0.0;
                     } else {
                        BlockState sxxxxxxxxx = var0.get(var1, var2 + 3, var3);
                        if (sxxxxxxxxx.getBlock() instanceof FallingBlock) {
                           if (sxxxxxx == null) {
                              sxxxxxx = var0.get(var1, var2 + 1, var3);
                           }

                           if (!(sxxxxx instanceof FallingBlock) || !(sxxxxxx.getBlock() instanceof FallingBlock)) {
                              return 1000000.0;
                           }
                        }
                     }
                  }

                  return sxx ? 8.51063829787234 + sxxxxxxxx * 5.0 : JUMP_ONE_BLOCK_COST + sxxxxxxx + var0.jumpPenalty + sxxxxxxxx;
               }
            }
         } else {
            return 1000000.0;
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

   public MovementPillar(IBaritone var1, BetterBlockPos var2, BetterBlockPos var3) {
      super(var1, var2, var3, new BetterBlockPos[]{var2.above(2)}, var2);
   }
}
