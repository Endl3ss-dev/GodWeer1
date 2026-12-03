package baritone.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import sg.ec.UnknownNullability;

public final class BlockStateInterfaceAccessWrapper implements BlockGetter {
   private final BlockStateInterface bsi;

   BlockStateInterfaceAccessWrapper(BlockStateInterface var1) {
      this.bsi = var1;
   }

   public FluidState getFluidState(BlockPos var1) {
      return this.getBlockState(var1).getFluidState();
   }

   public int getMinY() {
      return this.bsi.world.getMinY();
   }

   public int getHeight() {
      return this.bsi.world.getHeight();
   }

   @UnknownNullability
   public BlockEntity getBlockEntity(BlockPos var1) {
      return null;
   }

   public BlockState getBlockState(BlockPos var1) {
      return this.bsi.get0(var1.getX(), var1.getY(), var1.getZ());
   }
}
