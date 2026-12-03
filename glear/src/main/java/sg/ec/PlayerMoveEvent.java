package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;

public class PlayerMoveEvent extends CancellableEvent implements Event {
   private Vec3 movement;

   public Vec3 getMovement() {
      return this.movement;
   }

   public void setMovement(Vec3 movement) {
      this.movement = movement;
   }

   public PlayerMoveEvent(Vec3 movement) {
      this.movement = movement;
   }
}
