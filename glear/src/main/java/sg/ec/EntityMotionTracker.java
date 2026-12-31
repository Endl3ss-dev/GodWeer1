package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;

public final class EntityMotionTracker {
   private Vec3 position = Vec3.ZERO;
   private Vec3 movement = Vec3.ZERO;
   private boolean onGround;
   private boolean updated;

   public void reset(Vec3 position, boolean onGround) {
      this.position = position;
      this.onGround = onGround;
      this.movement = Vec3.ZERO;
      this.updated = false;
   }

   public EntityMotionTracker.Snapshot snapshot() {
      return new EntityMotionTracker.Snapshot(this.position, this.movement, this.onGround);
   }

   public void update(Vec3 position, boolean onGround) {
      this.movement = position.subtract(this.position);
      this.position = position;
      this.onGround = onGround;
      this.updated = true;
   }

   public void endTick() {
      if (!this.updated) {
         this.movement = Vec3.ZERO;
      }

      this.updated = false;
   }

   public static record Snapshot(Vec3 position, Vec3 movement, boolean onGround) {
      public Vec3 inherited() {
         return new Vec3(this.movement.x, this.onGround ? 0.0 : this.movement.y, this.movement.z);
      }
   }
}
