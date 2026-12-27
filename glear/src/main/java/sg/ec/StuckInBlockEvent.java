package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public class StuckInBlockEvent extends CancellableEvent implements Event {
   private Vec3 slowdown;
   private final BlockPos position;

   public void setSlowdown(Vec3 slowdown) {
      this.slowdown = slowdown;
   }

   public Vec3 getSlowdown() {
      return this.slowdown;
   }

   public BlockPos getPosition() {
      return this.position;
   }

   public StuckInBlockEvent(Vec3 slowdown, BlockPos position) {
      this.slowdown = slowdown;
      this.position = position;
   }
}
