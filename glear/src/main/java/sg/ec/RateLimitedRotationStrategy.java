package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class RateLimitedRotationStrategy extends RotationStrategy {
   private final Vector2f angles = new Vector2f();
   private static final float MIN_STORED_PITCH = -90.0F;
   private static final float MAX_STORED_PITCH = 90.0F;
   private static final float YAW_STEP = 75.0F;
   private static final float PITCH_STEP = 45.0F;
   private static final float MIN_OUTPUT_PITCH = -90.0F;
   private static final float MAX_OUTPUT_PITCH = 90.0F;

   public void setAngles(float yaw, float pitch) {
      this.angles.set(Mth.wrapDegrees(yaw), Mth.clamp(pitch, -90.0F, 90.0F));
      this.returningToCamera = false;
   }

   @Override
   public Vector2f getDesiredRotation() {
      return new Vector2f(this.angles);
   }

   @Override
   public Vector2f step(Vector2f current, Vector2f desired) {
      float yawDelta = Mth.wrapDegrees(desired.x - current.x);
      float pitchDelta = desired.y - current.y;
      float yawStep = 75.0F;
      float pitchStep = 45.0F;
      float yaw = current.x + Mth.clamp(yawDelta, -yawStep, yawStep);
      float pitch = current.y + Mth.clamp(pitchDelta, -pitchStep, pitchStep);
      pitch = Mth.clamp(pitch, -90.0F, 90.0F);
      return new Vector2f(MouseSensitivityMath.snapAngle(yaw), MouseSensitivityMath.snapAngle(pitch));
   }

   public RateLimitedRotationStrategy() {
      super(Vec3.ZERO);
   }
}
