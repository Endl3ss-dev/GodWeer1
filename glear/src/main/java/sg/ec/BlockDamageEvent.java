package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

public class BlockDamageEvent extends CancellableEvent implements Event {
   private BlockState blockState;
   private BlockPos position;
   private BlockDamageEvent.Phase phase;
   private Direction face;

   public Direction getFace() {
      return this.face;
   }

   public BlockPos getPosition() {
      return this.position;
   }

   public BlockDamageEvent(BlockState blockState, BlockPos position, BlockDamageEvent.Phase phase, Direction face) {
      this.blockState = blockState;
      this.position = position;
      this.phase = phase;
      this.face = face;
   }

   public void setPosition(BlockPos position) {
      this.position = position;
   }

   public void setPhase(BlockDamageEvent.Phase phase) {
      this.phase = phase;
   }

   public void setBlockState(BlockState blockState) {
      this.blockState = blockState;
   }

   public BlockState getBlockState() {
      return this.blockState;
   }

   public void setFace(Direction face) {
      this.face = face;
   }

   public BlockDamageEvent.Phase getPhase() {
      return this.phase;
   }

   public static enum Phase {
      START,
      STOP;
   }
}
