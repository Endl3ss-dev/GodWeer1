package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;

public class GlidingVelocityEvent implements Event {
   private Vec3 velocity;

   public GlidingVelocityEvent(Vec3 velocity) {
      this.velocity = velocity;
   }

   public void setVelocity(Vec3 velocity) {
      this.velocity = velocity;
   }

   public Vec3 getVelocity() {
      return this.velocity;
   }
}
