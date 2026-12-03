package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class CarPoseGeometry {
   public static final float с必 = 1.18F;
   public static final float сП = 0.0F;
   public static final float сф = 0.0F;
   public static final float BODY_PITCH_RADIANS = (float)Math.toRadians(25.0);
   public static final float сД = 0.0F;
   private static final float BODY_PIVOT_Y = 0.38F;
   private static final float BODY_PIVOT_Z = -0.72F;
   private static final float BODY_PIVOT_RESTORE_Y = 0.38F;
   private static final float BODY_PIVOT_RESTORE_Z = -0.72F;
   private static final float WHEEL_GRIP_SIDE_OFFSET = 0.43F;
   private static final float WHEEL_GRIP_Y_OFFSET = 0.03F;
   private static final float WHEEL_GRIP_Z_OFFSET = 0.01F;
   private static final float MAX_STEERING_DEGREES = 28.0F;
   private static final float WHEEL_CENTER_Y = 1.21F;
   private static final float WHEEL_CENTER_Z = 0.49F;
   private static final float SHOULDER_SIDE_OFFSET = 0.375F;
   private static final float SHOULDER_BASE_Y = 1.18F;
   private static final float SHOULDER_PITCH_RADIUS_Y = 0.625F;
   private static final float SHOULDER_BASE_Z = -0.28F;
   private static final float SHOULDER_PITCH_RADIUS_Z = 0.625F;
   private static final float EYE_BASE_Y = 1.18F;
   private static final float EYE_PITCH_RADIUS_Y = 0.75F;
   private static final float EYE_HEIGHT_OFFSET = 0.12F;
   private static final float EYE_BASE_Z = -0.28F;
   private static final float EYE_PITCH_RADIUS_Z = 0.75F;
   private static final float MIN_ARM_LENGTH = 1.0E-5F;
   private static final float ARM_WIDTH_SCALE = 0.85F;
   private static final float ARM_REFERENCE_LENGTH = 0.625F;
   private static final float ARM_DEPTH_SCALE = 0.85F;
   private static final float ARM_SIDE_MODEL_UNITS = 16.0F;
   private static final float DIRECTION_MODEL_SCALE_X = 16.0F;
   private static final float DIRECTION_MODEL_SCALE_Y = -16.0F;
   private static final float DIRECTION_MODEL_SCALE_Z = -16.0F;
   private static final float ORIGIN_MODEL_SCALE_X = 16.0F;
   private static final float MODEL_SHOULDER_Y = 12.0F;
   private static final float MODEL_BASE_Y = 1.18F;
   private static final float ORIGIN_MODEL_SCALE_Y = 16.0F;
   private static final float MODEL_BASE_Z = -0.28F;
   private static final float ORIGIN_MODEL_SCALE_Z = 16.0F;
   private static final float ARM_MODEL_LENGTH = 10.0F;
   private static final double BODY_PITCH_DEGREES = 25.0;

   public static Matrix4f createArmMatrix(Vector3f shoulder, Vector3f grip, int side) {
      Vector3f direction = new Vector3f(grip).sub(shoulder);
      float length = direction.length();
      return length < 1.0E-5F
         ? new Matrix4f().translation(shoulder)
         : new Matrix4f()
            .translation(shoulder)
            .rotate(new Quaternionf().rotationTo(new Vector3f(0.0F, 1.0F, 0.0F), direction.div(length)))
            .scale(0.85F, length / 0.625F, 0.85F)
            .translate((float)(-side) / 16.0F, 0.0F, 0.0F);
   }

   public static Vector3f getShoulderPosition(int side) {
      return new Vector3f(
         (float)side * 0.375F, 1.18F + 0.625F * (float)Math.cos((double)BODY_PITCH_RADIANS), -0.28F + 0.625F * (float)Math.sin((double)BODY_PITCH_RADIANS)
      );
   }

   public static CarPoseGeometry.ArmPose calculateArmPose(int side, float steering) {
      Vector3f shoulder = getShoulderPosition(side);
      Vector3f grip = getWheelGripPosition(side, steering);
      Vector3f direction = new Vector3f(grip).sub(shoulder).mul(16.0F, -16.0F, -16.0F);
      float pitch = (float)Math.atan2((double)direction.z, Math.hypot((double)direction.x, (double)direction.y));
      float roll = (float)Math.atan2((double)(-direction.x), (double)direction.y);
      Vector3f sideOffset = new Vector3f((float)side, 0.0F, 0.0F).rotateX(pitch).rotateZ(roll);
      return new CarPoseGeometry.ArmPose(
         shoulder.x * 16.0F - sideOffset.x,
         12.0F - (shoulder.y - 1.18F) * 16.0F - sideOffset.y,
         -(shoulder.z - -0.28F) * 16.0F - sideOffset.z,
         pitch,
         roll,
         direction.length() / 10.0F
      );
   }

   public static Vector3f getWheelGripPosition(int side, float steering) {
      return new Vector3f((float)side * 0.43F, 0.03F, 0.01F).rotateY((float)Math.toRadians((double)(-steering * 28.0F))).add(0.0F, 1.21F, 0.49F);
   }

   public static Vector3f getEyePosition() {
      return new Vector3f(
         0.0F, 1.18F + 0.75F * (float)Math.cos((double)BODY_PITCH_RADIANS) + 0.12F, -0.28F + 0.75F * (float)Math.sin((double)BODY_PITCH_RADIANS)
      );
   }

   private CarPoseGeometry() {
   }

   public static Vector3f transformLocalPosition(Vector3f position, float pitchDegrees, float rollDegrees, float suspensionOffset) {
      return new Vector3f(position)
         .sub(0.0F, 0.38F, -0.72F)
         .rotateX((float)Math.toRadians((double)pitchDegrees))
         .add(0.0F, 0.38F, -0.72F)
         .rotateZ((float)Math.toRadians((double)rollDegrees))
         .add(0.0F, -suspensionOffset, 0.0F);
   }

   public static record ArmPose(float x, float y, float z, float pitch, float roll, float lengthScale) {
   }
}
