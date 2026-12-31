package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;

public class CameraPositionEvent extends CancellableEvent implements Event {
   public Vec3 position;
   public final float partialTick;

   public CameraPositionEvent(Vec3 position, float partialTick) {
      this.position = position;
      this.partialTick = partialTick;
   }

   public void setPosition(Vec3 position) {
      this.position = position;
   }

   public float getPartialTick() {
      return this.partialTick;
   }

   public Vec3 getPosition() {
      return this.position;
   }
}
