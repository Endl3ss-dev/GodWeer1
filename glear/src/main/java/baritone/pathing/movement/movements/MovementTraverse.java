package baritone.pathing.movement.movements;


import baritone.Baritone;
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
import java.util.Optional;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.phys.Vec3;

public class MovementTraverse extends Movement {
   private boolean wasTheBridgeBlockAlwaysThere = true;

   @Override
   public double calculateCost(CalculationContext var1) {
      return cost(var1, this.src.x, this.src.y, this.src.z, this.dest.x, this.dest.z);
   }

   @Override
   protected Set<BetterBlockPos> calculateValidPositions() {
      return ImmutableSet.of(this.src, this.dest);
   }

   @Override
   public MovementState updateState(MovementState var1) {
      super.updateState(var1);
      BlockState var2 = BlockStateInterface.get(this.ctx, this.positionsToBreak[0]);
      BlockState sx = BlockStateInterface.get(this.ctx, this.positionsToBreak[1]);
      if (var1.getStatus() != MovementStatus.RUNNING) {
         if (!Baritone.settings().walkWhileBreaking.value) {
            return var1;
         } else if (var1.getStatus() != MovementStatus.PREPPING) {
            return var1;
         } else if (MovementHelper.avoidWalkingInto(var2)) {
            return var1;
         } else if (MovementHelper.avoidWalkingInto(sx)) {
            return var1;
         } else {
            double sxx = Math.max(
               Math.abs(this.ctx.player().position().x - ((double)this.dest.getX() + 0.5)),
               Math.abs(this.ctx.player().position().z - ((double)this.dest.getZ() + 0.5))
            );
            if (sxx < 0.83) {
               return var1;
            } else if (!var1.getTarget().getRotation().isPresent()) {
               return var1;
            } else {
               float sxxx = RotationUtils.calcRotationFromVec3d(
                     this.ctx.playerHead(), VecUtils.calculateBlockCenter(this.ctx.world(), this.dest), this.ctx.playerRotations()
                  )
                  .getYaw();
               float sxxxx = var1.getTarget().getRotation().get().getPitch();
               if (MovementHelper.isBlockNormalCube(var2)
                  || var2.getBlock() instanceof AirBlock && (MovementHelper.isBlockNormalCube(sx) || sx.getBlock() instanceof AirBlock)) {
                  sxxxx = 26.0F;
               }

               return var1.setTarget(new MovementState.MovementTarget(new Rotation(sxxx, sxxxx), true))
                  .setInput(Input.MOVE_FORWARD, true)
                  .setInput(Input.SPRINT, true);
            }
         }
      } else {
         Block sxx = BlockStateInterface.get(this.ctx, this.src.below()).getBlock();
         boolean sxxx = MovementHelper.isClimbable(sxx);
         var1.setInput(
            Input.SNEAK,
            Baritone.settings().allowWalkOnMagmaBlocks.value
               && MovementHelper.steppingOnBlocks(this.ctx).stream().anyMatch(var1x -> this.ctx.world().getBlockState(var1x).is(Blocks.MAGMA_BLOCK))
         );
         if (var2.getBlock() instanceof DoorBlock || sx.getBlock() instanceof DoorBlock) {
            boolean sxxxx = var2.getBlock() instanceof DoorBlock && !MovementHelper.isDoorPassable(this.ctx, this.src, this.dest)
               || sx.getBlock() instanceof DoorBlock && !MovementHelper.isDoorPassable(this.ctx, this.dest, this.src);
            boolean sxxxxx = !Blocks.IRON_DOOR.equals(var2.getBlock()) && !Blocks.IRON_DOOR.equals(sx.getBlock());
            if (sxxxx && sxxxxx) {
               return var1.setTarget(
                     new MovementState.MovementTarget(
                        RotationUtils.calcRotationFromVec3d(
                           this.ctx.playerHead(), VecUtils.calculateBlockCenter(this.ctx.world(), this.positionsToBreak[0]), this.ctx.playerRotations()
                        ),
                        true
                     )
                  )
                  .setInput(Input.CLICK_RIGHT, true);
            }
         }

         if (var2.getBlock() instanceof FenceGateBlock || sx.getBlock() instanceof FenceGateBlock) {
            BlockPos sxxxx = !MovementHelper.isGatePassable(this.ctx, this.positionsToBreak[0], this.src.above())
               ? this.positionsToBreak[0]
               : (!MovementHelper.isGatePassable(this.ctx, this.positionsToBreak[1], this.src) ? this.positionsToBreak[1] : null);
            if (sxxxx != null) {
               Optional<Rotation> sxxxxx = RotationUtils.reachable(this.ctx, sxxxx);
               if (sxxxxx.isPresent()) {
                  return var1.setTarget(new MovementState.MovementTarget(sxxxxx.get(), true)).setInput(Input.CLICK_RIGHT, true);
               }
            }
         }

         boolean sxxxx = MovementHelper.canWalkOn(this.ctx, this.positionToPlace) || sxxx || MovementHelper.canUseFrostWalker(this.ctx, this.positionToPlace);
         BlockPos sxxxxx = this.ctx.playerFeet();
         if (sxxxxx.getY() != this.dest.getY() && !sxxx) {
            this.logDebug("Wrong Y coordinate");
            if (sxxxxx.getY() < this.dest.getY()) {
               System.out.println("In movement traverse");
               return var1.setInput(Input.JUMP, true);
            } else {
               return var1;
            }
         } else if (sxxxx) {
            if (sxxxxx.equals(this.dest)) {
               return var1.setStatus(MovementStatus.SUCCESS);
            } else if (!Baritone.settings().overshootTraverse.value
               || !sxxxxx.equals(this.dest.offset(this.getDirection())) && !sxxxxx.equals(this.dest.offset(this.getDirection()).offset(this.getDirection()))) {
               Block sxxxxxx = BlockStateInterface.get(this.ctx, this.src).getBlock();
               Block sxxxxxxx = BlockStateInterface.get(this.ctx, this.src.above()).getBlock();
               double var10001 = (double)this.src.y;
               if (!(this.ctx.player().position().y > var10001 + 0.1)
                  || this.ctx.player().onGround()
                  || !MovementHelper.isClimbable(sxxxxxx) && !MovementHelper.isClimbable(sxxxxxxx)) {
                  BlockPos sxxxxxxxx = this.dest.subtract(this.src).offset(this.dest);
                  BlockState sxxxxxxxxx = BlockStateInterface.get(this.ctx, sxxxxxxxx);
                  BlockState sxxxxxxxxxx = BlockStateInterface.get(this.ctx, sxxxxxxxx.above());
                  if (this.wasTheBridgeBlockAlwaysThere
                     && (!MovementHelper.isLiquid(this.ctx, sxxxxx) || Baritone.settings().sprintInWater.value)
                     && (!MovementHelper.avoidWalkingInto(sxxxxxxxxx) || MovementHelper.isWater(sxxxxxxxxx))
                     && !MovementHelper.avoidWalkingInto(sxxxxxxxxxx)) {
                     var1.setInput(Input.SPRINT, true);
                  }

                  BlockState sxxxxxxxxxxx = BlockStateInterface.get(this.ctx, this.dest.below());
                  if (sxxxxx.getY() != this.dest.getY() && sxxx && MovementHelper.isClimbable(sxxxxxxxxxxx.getBlock())) {
                     var1.setInput(Input.JUMP, true);
                  }

                  MovementHelper.moveTowards(this.ctx, var1, this.positionsToBreak[0]);
                  return var1;
               } else {
                  return var1;
               }
            } else {
               return var1.setStatus(MovementStatus.SUCCESS);
            }
         } else {
            this.wasTheBridgeBlockAlwaysThere = false;
            Block sxxxxxx = BlockStateInterface.get(this.ctx, sxxxxx.below()).getBlock();
            if (sxxxxxx.equals(Blocks.SOUL_SAND) || sxxxxxx instanceof SlabBlock) {
               double sxxxxxxx = Math.max(
                  Math.abs((double)this.dest.getX() + 0.5 - this.ctx.player().position().x),
                  Math.abs((double)this.dest.getZ() + 0.5 - this.ctx.player().position().z)
               );
               if (sxxxxxxx < 0.85) {
                  MovementHelper.moveTowards(this.ctx, var1, this.dest);
                  return var1.setInput(Input.MOVE_FORWARD, false).setInput(Input.MOVE_BACK, true);
               }
            }

            double sxxxxxxx = Math.max(
               Math.abs(this.ctx.player().position().x - ((double)this.dest.getX() + 0.5)),
               Math.abs(this.ctx.player().position().z - ((double)this.dest.getZ() + 0.5))
            );
            MovementHelper.PlaceResult sxxxxxxxxxxx = MovementHelper.attemptToPlaceABlock(
               var1, this.baritone, this.dest.below(), false, !Baritone.settings().assumeSafeWalk.value
            );
            if ((sxxxxxxxxxxx == MovementHelper.PlaceResult.READY_TO_PLACE || sxxxxxxx < 0.6) && !Baritone.settings().assumeSafeWalk.value) {
               var1.setInput(Input.SNEAK, true);
            }

            switch (sxxxxxxxxxxx) {
               case READY_TO_PLACE:
                  if (this.ctx.player().isCrouching() || Baritone.settings().assumeSafeWalk.value) {
                     var1.setInput(Input.CLICK_RIGHT, true);
                  }

                  return var1;
               case ATTEMPTING:
                  if (sxxxxxxx > 0.83) {
                     float sxxxxxxxxxxxx = RotationUtils.calcRotationFromVec3d(
                           this.ctx.playerHead(), VecUtils.getBlockPosCenter(this.dest), this.ctx.playerRotations()
                        )
                        .getYaw();
                     if ((double)Math.abs(var1.getTarget().rotation.getYaw() - sxxxxxxxxxxxx) < 0.1) {
                        return var1.setInput(Input.MOVE_FORWARD, true);
                     }
                  } else if (this.ctx.playerRotations().isReallyCloseTo(var1.getTarget().rotation)) {
                     return var1.setInput(Input.CLICK_LEFT, true);
                  }

                  return var1;
               default:
                  if (sxxxxx.equals(this.dest)) {
                     double sxxxxxxxxxxxx = ((double)(this.dest.getX() + this.src.getX()) + 1.0) * 0.5;
                     double sxxxxxxxxxxxxx = ((double)(this.dest.getY() + this.src.getY()) - 1.0) * 0.5;
                     double sxxxxxxxxxxxxxx = ((double)(this.dest.getZ() + this.src.getZ()) + 1.0) * 0.5;
                     BlockPos sxxxxxxxxxxxxxxx = this.src.below();
                     Rotation sxxxxxxxxxxxxxxxx = RotationUtils.calcRotationFromVec3d(
                        this.ctx.playerHead(), new Vec3(sxxxxxxxxxxxx, sxxxxxxxxxxxxx, sxxxxxxxxxxxxxx), this.ctx.playerRotations()
                     );
                     float sxxxxxxxxxxxxxxxxx = sxxxxxxxxxxxxxxxx.getPitch();
                     double sxxxxxxxxxxxxxxxxxx = Math.max(
                        Math.abs(this.ctx.player().position().x - sxxxxxxxxxxxx), Math.abs(this.ctx.player().position().z - sxxxxxxxxxxxxxx)
                     );
                     if (sxxxxxxxxxxxxxxxxxx < 0.29) {
                        float sxxxxxxxxxxxxxxxxxxx = RotationUtils.calcRotationFromVec3d(
                              VecUtils.getBlockPosCenter(this.dest), this.ctx.playerHead(), this.ctx.playerRotations()
                           )
                           .getYaw();
                        var1.setTarget(new MovementState.MovementTarget(new Rotation(sxxxxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxx), true));
                        var1.setInput(Input.MOVE_BACK, true);
                     } else {
                        var1.setTarget(new MovementState.MovementTarget(sxxxxxxxxxxxxxxxx, true));
                     }

                     if (this.ctx.isLookingAt(sxxxxxxxxxxxxxxx)) {
                        return var1.setInput(Input.CLICK_RIGHT, true);
                     } else {
                        if (this.ctx.playerRotations().isReallyCloseTo(var1.getTarget().rotation)) {
                           var1.setInput(Input.CLICK_LEFT, true);
                        }

                        return var1;
                     }
                  } else {
                     MovementHelper.moveTowardsWithSlightRotation(this.ctx, var1, this.dest);
                     return var1;
                  }
            }
         }
      }
   }

   @Override
   public void reset() {
      super.reset();
      this.wasTheBridgeBlockAlwaysThere = true;
   }

   @Override
   protected boolean prepared(MovementState var1) {
      if (this.ctx.playerFeet().equals(this.src) || this.ctx.playerFeet().equals(this.src.below())) {
         Block var2 = BlockStateInterface.getBlock(this.ctx, this.src.below());
         if (MovementHelper.isClimbable(var2)) {
            var1.setInput(Input.SNEAK, true);
         }
      }

      return super.prepared(var1);
   }

   public MovementTraverse(IBaritone var1, BetterBlockPos var2, BetterBlockPos var3) {
      super(var1, var2, var3, new BetterBlockPos[]{var3.above(), var3}, var3.below());
   }

   public static double cost(CalculationContext var0, int var1, int var2, int var3, int var4, int var5) {
      BlockState var6 = var0.get(var4, var2 + 1, var5);
      BlockState sx = var0.get(var4, var2, var5);
      BlockState sxx = var0.get(var4, var2 - 1, var5);
      BlockState sxxx = var0.get(var1, var2 - 1, var3);
      Block sxxxx = sxxx.getBlock();
      boolean sxxxxx = MovementHelper.mustBeSolidToWalkOn(var0, var1, var2 - 1, var3, sxxx);
      boolean sxxxxxx = sxxxxx && !var0.assumeWalkOnWater && MovementHelper.canUseFrostWalker(var0, sxx);
      if (!sxxxxxx && !MovementHelper.canWalkOn(var0, var4, var2 - 1, var5, sxx)) {
         if (MovementHelper.isClimbable(sxxxx)) {
            return 1000000.0;
         } else if (!MovementHelper.isReplaceable(var4, var2 - 1, var5, sxx, var0.bsi)) {
            return 1000000.0;
         } else {
            boolean sxxxxxxx = MovementHelper.isWater(var6) || MovementHelper.isWater(sx);
            if (MovementHelper.isWater(sxx) && sxxxxxxx) {
               return 1000000.0;
            } else {
               double sxxxxxxxx = var0.costOfPlacingAt(var4, var2 - 1, var5, sxx);
               if (sxxxxxxxx >= 1000000.0) {
                  return 1000000.0;
               } else {
                  double sxxxxxxxxx = MovementHelper.getMiningDurationTicks(var0, var4, var2, var5, sx, false);
                  if (sxxxxxxxxx >= 1000000.0) {
                     return 1000000.0;
                  } else {
                     double sxxxxxxxxxx = MovementHelper.getMiningDurationTicks(var0, var4, var2 + 1, var5, var6, true);
                     double sxxxxxxxxxxx = sxxxxxxx ? var0.waterWalkSpeed : 4.63284688441047;

                     for (int sxxxxxxxxxxxx = 0; sxxxxxxxxxxxx < 5; sxxxxxxxxxxxx++) {
                        int sxxxxxxxxxxxxx = var4 + HORIZONTALS_BUT_ALSO_DOWN_____SO_EVERY_DIRECTION_EXCEPT_UP[sxxxxxxxxxxxx].getStepX();
                        int sxxxxxxxxxxxxxx = var2 - 1 + HORIZONTALS_BUT_ALSO_DOWN_____SO_EVERY_DIRECTION_EXCEPT_UP[sxxxxxxxxxxxx].getStepY();
                        int sxxxxxxxxxxxxxxx = var5 + HORIZONTALS_BUT_ALSO_DOWN_____SO_EVERY_DIRECTION_EXCEPT_UP[sxxxxxxxxxxxx].getStepZ();
                        if ((sxxxxxxxxxxxxx != var1 || sxxxxxxxxxxxxxxx != var3)
                           && MovementHelper.canPlaceAgainst(var0.bsi, sxxxxxxxxxxxxx, sxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxx)) {
                           return sxxxxxxxxxxx + sxxxxxxxx + sxxxxxxxxx + sxxxxxxxxxx;
                        }
                     }

                     if (sxxxx == Blocks.SOUL_SAND || sxxxx instanceof SlabBlock && sxxx.getValue(SlabBlock.TYPE) != SlabType.DOUBLE) {
                        return 1000000.0;
                     } else if (!sxxxxx) {
                        return 1000000.0;
                     } else {
                        Block sxxxxxxxxxxxxx = var0.getBlock(var1, var2, var3);
                        if ((sxxxxxxxxxxxxx == Blocks.LILY_PAD || sxxxxxxxxxxxxx instanceof CarpetBlock) && !sxxx.getFluidState().isEmpty()) {
                           return 1000000.0;
                        } else {
                           sxxxxxxxxxxx *= 3.3207692307692307;
                           return sxxxxxxxxxxx + sxxxxxxxx + sxxxxxxxxx + sxxxxxxxxxx;
                        }
                     }
                  }
               }
            }
         }
      } else {
         double sxxxxxxx = 4.63284688441047;
         boolean sxxxxxxxx = false;
         boolean sxxxxxxxxx = false;
         if (!MovementHelper.isWater(var6) && !MovementHelper.isWater(sx)) {
            if (sxx.getBlock() == Blocks.SOUL_SAND) {
               sxxxxxxx += 2.316423442205235;
            } else if (!sxxxxxx && sxx.getBlock() == Blocks.WATER) {
               sxxxxxxx += var0.walkOnWaterOnePenalty;
            }

            if (sxxxx == Blocks.SOUL_SAND) {
               sxxxxxxx += 2.316423442205235;
            } else if (var0.allowWalkOnMagmaBlocks && sxxxx.equals(Blocks.MAGMA_BLOCK)) {
               sxxxxxxxxx = true;
               sxxxxxxx += 5.375884250102457;
            }
         } else {
            sxxxxxxx = var0.waterWalkSpeed;
            sxxxxxxxx = true;
         }

         double sxxxxxxxxxx = MovementHelper.getMiningDurationTicks(var0, var4, var2, var5, sx, false);
         if (sxxxxxxxxxx >= 1000000.0) {
            return 1000000.0;
         } else {
            double sxxxxxxxxxxx = MovementHelper.getMiningDurationTicks(var0, var4, var2 + 1, var5, var6, true);
            if (sxxxxxxxxxx == 0.0 && sxxxxxxxxxxx == 0.0) {
               if (!sxxxxxxxx && !sxxxxxxxxx && var0.canSprint) {
                  sxxxxxxx *= 0.7692444761225944;
               }

               return sxxxxxxx;
            } else {
               if (MovementHelper.isClimbable(sxxxx)) {
                  sxxxxxxxxxx *= 5.0;
                  sxxxxxxxxxxx *= 5.0;
               }

               return sxxxxxxx + sxxxxxxxxxx + sxxxxxxxxxxx;
            }
         }
      }
   }

   @Override
   public boolean safeToCancel(MovementState var1) {
      return var1.getStatus() != MovementStatus.RUNNING || MovementHelper.canWalkOn(this.ctx, this.dest.below());
   }
}
