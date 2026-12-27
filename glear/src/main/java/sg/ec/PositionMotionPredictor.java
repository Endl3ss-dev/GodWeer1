package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.function.Predicate;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class PositionMotionPredictor {
   public static final double НЪ = 3.0;
   private int trackedEntityId = Integer.MIN_VALUE;
   private PositionMotionPredictor.Sample currentSample;
   private PositionMotionPredictor.Sample previousSample;
   private static final int INITIAL_ENTITY_ID = Integer.MIN_VALUE;
   private static final double TELEPORT_DISTANCE_SQUARED = 256.0;
   private static final double INITIAL_SPEED_LIMIT = 6.0;
   private static final double SAME_TICK_POSITION_EPSILON_SQUARED = 1.0E-10;
   private static final double FALLBACK_SPEED_LIMIT = 6.0;
   private static final double POSITION_EPSILON_SQUARED = 1.0E-8;
   private static final double SPEED_LIMIT = 6.0;
   private static final double ACCELERATION_LIMIT = 0.3;
   private static final double STOP_SPEED_EPSILON_SQUARED = 1.0E-8;
   private static final double AGE_SPEED_EPSILON_SQUARED = 1.0E-8;
   private static final double MAX_LEAD_TICKS = 8.0;
   private static final double BASE_LEAD_TICKS = 0.5;
   private static final double SUPPORT_INTERVALS = 2.0;
   private static final double EXTRA_HORIZON_TICKS = 3.0;
   private static final int RESET_ENTITY_ID = Integer.MIN_VALUE;

   public EntityMotionEstimator.Snapshot update(int entityId, int tick, Vec3 position, Vec3 initialVelocity) {
      if (this.currentSample == null
         || entityId != this.trackedEntityId
         || tick < this.currentSample.tick()
         || tick - this.currentSample.tick() > 10
         || position.distanceToSqr(this.currentSample.position()) > 256.0) {
         this.reset();
         this.trackedEntityId = entityId;
         this.currentSample = new PositionMotionPredictor.Sample(tick, tick, position, clampLength(initialVelocity, 6.0), Vec3.ZERO);
         return this.snapshot();
      } else if (tick == this.currentSample.tick() && position.distanceToSqr(this.currentSample.position()) < 1.0E-10) {
         return this.snapshot();
      } else {
         if (tick > this.currentSample.tick()) {
            this.previousSample = this.currentSample;
         }

         PositionMotionPredictor.Sample previous = this.previousSample;
         if (previous == null) {
            this.currentSample = new PositionMotionPredictor.Sample(tick, tick, position, clampLength(initialVelocity, 6.0), Vec3.ZERO);
            return this.snapshot();
         } else {
            Vec3 displacement = position.subtract(previous.position());
            int positionTicks = Math.max(1, tick - previous.positionTick());
            Vec3 acceleration = Vec3.ZERO;
            int positionTick = previous.positionTick();
            Vec3 velocity;
            if (displacement.lengthSqr() > 1.0E-8) {
               velocity = clampLength(displacement.scale(1.0 / (double)positionTicks), 6.0);
               double velocityAlignment = velocity.x * previous.velocity().x + velocity.z * previous.velocity().z;
               if (velocityAlignment > 0.0) {
                  Vec3 measuredAcceleration = velocity.subtract(previous.velocity()).scale(1.0 / (double)positionTicks);
                  if (measuredAcceleration.x * velocity.x + measuredAcceleration.z * velocity.z >= 0.0) {
                     acceleration = clampLength(measuredAcceleration, 0.3);
                  }
               }

               positionTick = tick;
            } else {
               velocity = positionTicks >= 3 ? Vec3.ZERO : previous.velocity();
               if (velocity.lengthSqr() < 1.0E-8) {
                  positionTick = tick;
               }
            }

            this.currentSample = new PositionMotionPredictor.Sample(tick, positionTick, position, velocity, acceleration);
            return this.snapshot();
         }
      }
   }

   public void reset() {
      this.trackedEntityId = Integer.MIN_VALUE;
      this.currentSample = this.previousSample = null;
   }

   public static PositionMotionPredictor.Timeline predictTimeline(
      AABB bounds,
      EntityMotionEstimator.Snapshot motion,
      MotionProjection.Physics physics,
      double requestedLeadTicks,
      boolean extraDelay,
      MotionProjection.CollisionResolver collisionResolver,
      Predicate<AABB> slowdownPredicate
   ) {
      double clampedLeadTicks = Math.clamp(requestedLeadTicks, 0.0, 8.0);
      double leadTicks = clampedLeadTicks + (double)motion.age() + 0.5 + (double)(extraDelay ? 1 : 0);
      double supportTicks = Math.max(1.0, Math.ceil(clampedLeadTicks)) + 1.0 + (double)(extraDelay ? 1 : 0);
      int horizonTicks = (int)Math.ceil(leadTicks + 2.0 * supportTicks + 3.0 + 1.0);
      List boxes = MotionProjection.projectBounds(bounds, motion, physics, horizonTicks, collisionResolver, slowdownPredicate);
      return new PositionMotionPredictor.Timeline(boxes, leadTicks, supportTicks);
   }

   private static Vec3 clampLength(Vec3 vector, double maxLength) {
      double length = vector.length();
      if (!Double.isFinite(length)) {
         return Vec3.ZERO;
      } else {
         return length > maxLength ? vector.scale(maxLength / length) : vector;
      }
   }

   private EntityMotionEstimator.Snapshot snapshot() {
      int age = this.currentSample.velocity().lengthSqr() < 1.0E-8
         ? 0
         : Math.clamp((long)(this.currentSample.tick() - this.currentSample.positionTick()), 0, 2);
      return new EntityMotionEstimator.Snapshot(
         this.currentSample.position(), this.currentSample.velocity(), this.currentSample.acceleration(), 0.0F, 0.0F, age
      );
   }

   public static AABB translateBounds(AABB bounds, Vec3 originPosition, Vec3 targetPosition) {
      return bounds.move(targetPosition.subtract(originPosition));
   }

   private static record Sample(int tick, int positionTick, Vec3 position, Vec3 velocity, Vec3 acceleration) {
   }

   public static record Timeline(List<AABB> boxes, double leadTicks, double supportTicks) {
      public double readyAt(int index) {
         return this.leadTicks + (double)Math.max(0, index - 1) * this.supportTicks;
      }
   }
}
