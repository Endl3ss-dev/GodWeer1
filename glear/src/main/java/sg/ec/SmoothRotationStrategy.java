package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class SmoothRotationStrategy extends RotationStrategy {
   private static final double MAX_YAW_STEP = 360.0;
   private static final double MAX_PITCH_STEP = 360.0;
   private static final float YAW_JITTER_AMPLITUDE = 3.0F;
   private static final float PITCH_JITTER_AMPLITUDE = 3.0F;

   @Override
   public Vector2f step(Vector2f currentRotation, Vector2f targetRotation) {
      float nextYaw = targetRotation.x;
      float nextPitch = targetRotation.y;
      float currentYaw = currentRotation.x;
      float currentPitch = currentRotation.y;
      double yawDelta = (double)Mth.wrapDegrees(nextYaw - currentYaw);
      double pitchDelta = (double)(nextPitch - currentPitch);
      double angularDistance = Math.sqrt(yawDelta * yawDelta + pitchDelta * pitchDelta);
      if (angularDistance == 0.0) {
         return new Vector2f(currentRotation.x, currentRotation.y);
      } else {
         double yawWeight = Math.abs(yawDelta / angularDistance);
         double pitchWeight = Math.abs(pitchDelta / angularDistance);
         double yawStepLimit = 360.0 * yawWeight;
         double pitchStepLimit = 360.0 * pitchWeight;
         float yawStep = (float)Math.clamp(yawDelta, -yawStepLimit, yawStepLimit);
         float pitchStep = (float)Math.clamp(pitchDelta, -pitchStepLimit, pitchStepLimit);
         float yawJitter = !this.returningToCamera ? this.randomSignedOffset(3.0F) : 0.0F;
         float pitchJitter = !this.returningToCamera ? this.randomSignedOffset(3.0F) : 0.0F;
         nextYaw = currentYaw + yawStep + yawJitter;
         nextPitch = currentPitch + pitchStep + pitchJitter;
         return new Vector2f(MouseSensitivityMath.quantizeCurrent(nextYaw), MouseSensitivityMath.quantizeCurrent(nextPitch));
      }
   }

   public SmoothRotationStrategy(Vec3 targetPosition) {
      super(targetPosition, RotationStrategy.UpdateRate.SLOWNESS);
   }
}
