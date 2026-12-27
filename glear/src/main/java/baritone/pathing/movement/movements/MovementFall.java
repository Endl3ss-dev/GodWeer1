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
import baritone.utils.pathing.MutableMoveResult;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.WaterFluid;
import net.minecraft.world.phys.Vec3;

public class MovementFall extends Movement {
   private static final ItemStack STACK_BUCKET_WATER = new ItemStack(Items.WATER_BUCKET);
   private static final ItemStack STACK_BUCKET_EMPTY = new ItemStack(Items.BUCKET);

   @Override
   public double calculateCost(CalculationContext var1) {
      MutableMoveResult var2 = new MutableMoveResult();
      MovementDescend.cost(var1, this.src.x, this.src.y, this.src.z, this.dest.x, this.dest.z, var2);
      return var2.y != this.dest.y ? 1000000.0 : var2.cost;
   }

   @Override
   protected boolean prepared(MovementState var1) {
      if (var1.getStatus() == MovementStatus.WAITING) {
         return true;
      } else {
         for (int var2 = 0; var2 < 4 && var2 < this.positionsToBreak.length; var2++) {
            if (!MovementHelper.canWalkThrough(this.ctx, this.positionsToBreak[var2])) {
               return super.prepared(var1);
            }
         }

         return true;
      }
   }

   private Direction avoid() {
      for (int var1 = 0; var1 < 15; var1++) {
         BlockState sx = this.ctx.world().getBlockState(this.ctx.playerFeet().below(var1));
         if (sx.getBlock() == Blocks.LADDER) {
            return (Direction)sx.getValue(LadderBlock.FACING);
         }
      }

      return null;
   }

   public MovementFall(IBaritone var1, BetterBlockPos var2, BetterBlockPos var3) {
      super(var1, var2, var3, buildPositionsToBreak(var2, var3));
   }

   @Override
   public MovementState updateState(MovementState var1) {
      super.updateState(var1);
      if (var1.getStatus() != MovementStatus.RUNNING) {
         return var1;
      } else {
         BlockPos var2 = this.ctx.playerFeet();
         Rotation sx = RotationUtils.calcRotationFromVec3d(this.ctx.playerHead(), VecUtils.getBlockPosCenter(this.dest), this.ctx.playerRotations());
         Rotation sxx = null;
         BlockState sxxx = this.ctx.world().getBlockState(this.dest);
         Block sxxxx = sxxx.getBlock();
         if (this.ctx.world().getBlockState(this.dest.below()).is(Blocks.MAGMA_BLOCK)
            && MovementHelper.steppingOnBlocks(this.ctx).stream().allMatch(var1x -> MovementHelper.canWalkThrough(this.ctx, var1x))) {
            var1.setInput(Input.SNEAK, true);
         }

         boolean sxxxxx = sxxx.getFluidState().getType() instanceof WaterFluid;
         if (!sxxxxx && this.willPlaceBucket() && !var2.equals(this.dest)) {
            if (!Inventory.isHotbarSlot(this.ctx.player().getInventory().findSlotMatchingItem(STACK_BUCKET_WATER))
               || this.ctx.world().dimension() == Level.NETHER) {
               return var1.setStatus(MovementStatus.UNREACHABLE);
            }

            if (this.ctx.player().position().y - (double)this.dest.getY() < this.ctx.playerController().getBlockReachDistance()
               && !this.ctx.player().onGround()) {
               this.ctx.player().getInventory().setSelectedSlot(this.ctx.player().getInventory().findSlotMatchingItem(STACK_BUCKET_WATER));
               sxx = new Rotation(sx.getYaw(), 90.0F);
               if (this.ctx.isLookingAt(this.dest) || this.ctx.isLookingAt(this.dest.below())) {
                  var1.setInput(Input.CLICK_RIGHT, true);
               }
            }
         }

         if (sxx != null) {
            var1.setTarget(new MovementState.MovementTarget(sxx, true));
         } else {
            var1.setTarget(new MovementState.MovementTarget(sx, false));
         }

         if (var2.equals(this.dest) && (this.ctx.player().position().y - (double)var2.getY() < 0.094 || sxxxxx)) {
            if (!sxxxxx) {
               return var1.setStatus(MovementStatus.SUCCESS);
            }

            if (Inventory.isHotbarSlot(this.ctx.player().getInventory().findSlotMatchingItem(STACK_BUCKET_EMPTY))) {
               this.ctx.player().getInventory().setSelectedSlot(this.ctx.player().getInventory().findSlotMatchingItem(STACK_BUCKET_EMPTY));
               if (this.ctx.player().getDeltaMovement().y >= 0.0) {
                  return var1.setInput(Input.CLICK_RIGHT, true);
               }

               return var1;
            }

            if (this.ctx.player().getDeltaMovement().y >= 0.0) {
               return var1.setStatus(MovementStatus.SUCCESS);
            }
         }

         Vec3 sxxxxxx = VecUtils.getBlockPosCenter(this.dest);
         if (Math.abs(this.ctx.player().position().x + this.ctx.player().getDeltaMovement().x - sxxxxxx.x) > 0.1
            || Math.abs(this.ctx.player().position().z + this.ctx.player().getDeltaMovement().z - sxxxxxx.z) > 0.1) {
            if (!this.ctx.player().onGround() && Math.abs(this.ctx.player().getDeltaMovement().y) > 0.4) {
               var1.setInput(Input.SNEAK, true);
            }

            var1.setInput(Input.MOVE_FORWARD, true);
         }

         Vec3i sxxxxxxx = Optional.ofNullable(this.avoid()).<Vec3i>map(Direction::getUnitVec3i).orElse(null);
         if (sxxxxxxx == null) {
            sxxxxxxx = this.src.subtract(this.dest);
         } else {
            double sxxxxxxxx = Math.abs((double)sxxxxxxx.getX() * (sxxxxxx.x - (double)sxxxxxxx.getX() / 2.0 - this.ctx.player().position().x))
               + Math.abs((double)sxxxxxxx.getZ() * (sxxxxxx.z - (double)sxxxxxxx.getZ() / 2.0 - this.ctx.player().position().z));
            if (sxxxxxxxx < 0.6) {
               var1.setInput(Input.MOVE_FORWARD, true);
            } else if (!this.ctx.player().onGround()) {
               var1.setInput(Input.SNEAK, false);
            }
         }

         if (sxx == null) {
            Vec3 sxxxxxxxxx = new Vec3(sxxxxxx.x + 0.125 * (double)sxxxxxxx.getX(), sxxxxxx.y, sxxxxxx.z + 0.125 * (double)sxxxxxxx.getZ());
            var1.setTarget(
               new MovementState.MovementTarget(RotationUtils.calcRotationFromVec3d(this.ctx.playerHead(), sxxxxxxxxx, this.ctx.playerRotations()), false)
            );
         }

         return var1;
      }
   }

   @Override
   public boolean safeToCancel(MovementState var1) {
      return this.ctx.playerFeet().equals(this.src) || var1.getStatus() != MovementStatus.RUNNING;
   }

   private static BetterBlockPos[] buildPositionsToBreak(BetterBlockPos var0, BetterBlockPos var1) {
      int var3 = var0.getX() - var1.getX();
      int sx = var0.getZ() - var1.getZ();
      int sxx = Math.abs(var0.getY() - var1.getY());
      BetterBlockPos[] sxxx = new BetterBlockPos[sxx + 2];

      for (int sxxxx = 0; sxxxx < sxxx.length; sxxxx++) {
         sxxx[sxxxx] = new BetterBlockPos(var0.getX() - var3, var0.getY() + 1 - sxxxx, var0.getZ() - sx);
      }

      return sxxx;
   }

   @Override
   protected Set<BetterBlockPos> calculateValidPositions() {
      Set var1 = new HashSet();
      var1.add(this.src);

      for (int sx = this.src.y - this.dest.y; sx >= 0; sx--) {
         var1.add(this.dest.above(sx));
      }

      return var1;
   }

   private boolean willPlaceBucket() {
      CalculationContext var1 = new CalculationContext(this.baritone);
      MutableMoveResult sx = new MutableMoveResult();
      return MovementDescend.dynamicFallCost(
         var1, this.src.x, this.src.y, this.src.z, this.dest.x, this.dest.z, 0.0, var1.get(this.dest.x, this.src.y - 2, this.dest.z), sx
      );
   }
}
