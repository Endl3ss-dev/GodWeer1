package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class FixedRotationStrategy extends RotationStrategy {
   private final Vector2f angles = new Vector2f();
   private static final float PRESERVE_CURRENT_YAW = -1.0F;
   private static final float PRESERVE_CURRENT_PITCH = -1.0F;

   @Override
   public Vector2f step(Vector2f current, Vector2f desired) {
      if (this.returningToCamera) {
         float desiredYaw = desired.x;
         float desiredPitch = desired.y;
         float currentYaw = current.x;
         float currentPitch = current.y;
         double yawDelta = (double)Mth.wrapDegrees(desiredYaw - currentYaw);
         double pitchDelta = (double)(desiredPitch - currentPitch);
         return new Vector2f((float)((double)currentYaw + yawDelta), (float)((double)currentPitch + pitchDelta));
      } else {
         return new Vector2f(this.angles.x == -1.0F ? current.x : this.angles.x, this.angles.y == -1.0F ? current.y : this.angles.y);
      }
   }

   public FixedRotationStrategy(float yaw, float pitch) {
      super(Vec3.ZERO);
      this.angles.set(yaw, pitch);
   }
}
