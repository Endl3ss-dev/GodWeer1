package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class FireworkRotationEvent implements Event {
   private float yaw;
   private float pitch;

   public float getPitch() {
      return this.pitch;
   }

   public void setYaw(float yaw) {
      this.yaw = yaw;
   }

   public void setPitch(float pitch) {
      this.pitch = pitch;
   }

   public float getYaw() {
      return this.yaw;
   }

   public FireworkRotationEvent(float yaw, float pitch) {
      this.yaw = yaw;
      this.pitch = pitch;
   }
}
