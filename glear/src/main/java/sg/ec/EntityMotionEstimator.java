package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class EntityMotionEstimator {
   private int trackedEntityId = Integer.MIN_VALUE;
   private int lastUpdateTick = -1;
   private int lastPositionTick = -1;
   private int lastRotationTick = -1;
   private Vec3 lastPosition;
   private Vec3 velocity = Vec3.ZERO;
   private Vec3 acceleration = Vec3.ZERO;
   private float lastYaw;
   private float lastPitch;
   private float yawRate;
   private float pitchRate;
   private static final int INITIAL_ENTITY_ID = Integer.MIN_VALUE;
   private static final double TELEPORT_DISTANCE_SQUARED = 256.0;
   private static final double INITIAL_SPEED_LIMIT = 8.0;
   private static final double POSITION_EPSILON_SQUARED = 1.0E-8;
   private static final double SPEED_LIMIT = 8.0;
   private static final double ACCELERATION_LIMIT = 0.6;
   private static final double STOP_SPEED_EPSILON_SQUARED = 1.0E-8;
   private static final double YAW_CHANGE_EPSILON = 1.0E-4;
   private static final double PITCH_CHANGE_EPSILON = 1.0E-4;
   private static final float MIN_YAW_RATE = -15.0F;
   private static final float MAX_YAW_RATE = 15.0F;
   private static final float MIN_PITCH_RATE = -10.0F;
   private static final float MAX_PITCH_RATE = 10.0F;
   private static final double AGE_SPEED_EPSILON_SQUARED = 1.0E-8;
   private static final int RESET_ENTITY_ID = Integer.MIN_VALUE;

   private static Vec3 clampLength(Vec3 vector, double maxLength) {
      double length = vector.length();
      if (!Double.isFinite(length)) {
         return Vec3.ZERO;
      } else {
         return length > maxLength ? vector.scale(maxLength / length) : vector;
      }
   }

   public EntityMotionEstimator.Snapshot update(int entityId, int tick, Vec3 position, Vec3 initialVelocity, float yaw, float pitch) {
      if (entityId != this.trackedEntityId
         || this.lastPosition == null
         || tick < this.lastUpdateTick
         || tick - this.lastUpdateTick > 10
         || position.distanceToSqr(this.lastPosition) > 256.0) {
         this.reset();
         this.trackedEntityId = entityId;
         this.lastPosition = position;
         this.velocity = clampLength(initialVelocity, 8.0);
         this.lastPositionTick = this.lastRotationTick = this.lastUpdateTick = tick;
         this.lastYaw = yaw;
         this.lastPitch = pitch;
         return this.snapshot(tick);
      } else if (tick == this.lastUpdateTick) {
         return this.snapshot(tick);
      } else {
         Vec3 displacement = position.subtract(this.lastPosition);
         if (displacement.lengthSqr() > 1.0E-8) {
            int positionTicks = Math.max(1, tick - this.lastPositionTick);
            Vec3 measuredVelocity = clampLength(displacement.scale(1.0 / (double)positionTicks), 8.0);
            Vec3 measuredAcceleration = measuredVelocity.subtract(this.velocity).scale(1.0 / (double)positionTicks);
            this.acceleration = clampLength(measuredAcceleration, 0.6);
            this.velocity = measuredVelocity;
            this.lastPosition = position;
            this.lastPositionTick = tick;
         } else {
            this.acceleration = Vec3.ZERO;
            if (tick - this.lastPositionTick >= 3) {
               this.velocity = Vec3.ZERO;
            }

            if (this.velocity.lengthSqr() < 1.0E-8) {
               this.lastPositionTick = tick;
            }
         }

         float yawDelta = Mth.wrapDegrees(yaw - this.lastYaw);
         float pitchDelta = pitch - this.lastPitch;
         if (!((double)Math.abs(yawDelta) > 1.0E-4) && !((double)Math.abs(pitchDelta) > 1.0E-4)) {
            if (tick - this.lastRotationTick >= 3) {
               this.yawRate = this.pitchRate = 0.0F;
            }

            if (this.yawRate == 0.0F && this.pitchRate == 0.0F) {
               this.lastRotationTick = tick;
            }
         } else {
            int rotationTicks = Math.max(1, tick - this.lastRotationTick);
            this.yawRate = Mth.clamp(yawDelta / (float)rotationTicks, -15.0F, 15.0F);
            this.pitchRate = Mth.clamp(pitchDelta / (float)rotationTicks, -10.0F, 10.0F);
            this.lastYaw = yaw;
            this.lastPitch = pitch;
            this.lastRotationTick = tick;
         }

         this.lastUpdateTick = tick;
         return this.snapshot(tick);
      }
   }

   private EntityMotionEstimator.Snapshot snapshot(int tick) {
      return new EntityMotionEstimator.Snapshot(
         this.lastPosition,
         this.velocity,
         this.acceleration,
         this.yawRate,
         this.pitchRate,
         this.velocity.lengthSqr() < 1.0E-8 ? 0 : Math.clamp((long)(tick - this.lastPositionTick), 0, 2)
      );
   }

   public void reset() {
      this.trackedEntityId = Integer.MIN_VALUE;
      this.lastUpdateTick = this.lastPositionTick = this.lastRotationTick = -1;
      this.lastPosition = null;
      this.velocity = this.acceleration = Vec3.ZERO;
      this.yawRate = this.pitchRate = 0.0F;
   }

   public static record Snapshot(Vec3 position, Vec3 velocity, Vec3 acceleration, float yawRate, float pitchRate, int age) {
   }
}
