package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class MotionProjection {
   private static final double GROUND_VERTICAL_SPEED_LIMIT = 0.03;
   private static final double ROTATION_HORIZON_SCALE = 3.0;
   private static final double ROTATION_DECAY_TICKS = 3.0;
   private static final float MIN_PITCH = -90.0F;
   private static final float MAX_PITCH = 90.0F;
   private static final double SLOW_FALL_GRAVITY_LIMIT = 0.01;
   private static final double GLIDE_CORRECTION_LIMIT_SQUARED = 0.16;
   private static final double GLIDE_CORRECTION_DECAY_TICKS = 2.0;
   private static final double FREE_ACCELERATION_DECAY_TICKS = 2.0;
   private static final double GROUND_VERTICAL_MOTION = -0.08;
   private static final double LEVITATION_SPEED_PER_LEVEL = 0.05;
   private static final double LEVITATION_INTERPOLATION = 0.2;
   private static final double WALK_ACCELERATION_DECAY_TICKS = 2.0;
   private static final double GROUND_SPEED_MARGIN = 0.03;
   private static final double MIN_CLIMB_X_SPEED = -0.15;
   private static final double MAX_CLIMB_X_SPEED = 0.15;
   private static final double MIN_CLIMB_Y_SPEED = -0.15;
   private static final double MIN_CLIMB_Z_SPEED = -0.15;
   private static final double MAX_CLIMB_Z_SPEED = 0.15;
   private static final double SLOWDOWN_X_SCALE = 0.25;
   private static final double SLOWDOWN_Y_SCALE = 0.05;
   private static final double SLOWDOWN_Z_SCALE = 0.25;
   private static final double STEP_DISTANCE_EPSILON = 1.0E-7;
   private static final double GROUND_COLLISION_EPSILON = 1.0E-7;
   private static final double COLLISION_X_EPSILON = 1.0E-7;
   private static final double COLLISION_Y_EPSILON = 1.0E-7;
   private static final double COLLISION_Z_EPSILON = 1.0E-7;
   private static final double GLIDE_LIFT_COSINE_POWER = 2.0;
   private static final double GLIDE_GRAVITY_OFFSET = -1.0;
   private static final double GLIDE_LIFT_SCALE = 0.75;
   private static final double GLIDE_DESCENT_DIRECTION_EPSILON = 1.0E-8;
   private static final double GLIDE_DESCENT_LIFT_SCALE = 0.1;
   private static final double GLIDE_ASCENT_DIRECTION_EPSILON = 1.0E-8;
   private static final double GLIDE_ASCENT_SPEED_SCALE = 0.04;
   private static final double GLIDE_ASCENT_LIFT_SCALE = 3.2;
   private static final double GLIDE_STEERING_DIRECTION_EPSILON = 1.0E-8;
   private static final double GLIDE_X_STEERING = 0.1;
   private static final double GLIDE_Z_STEERING = 0.1;
   private static final double GLIDE_X_DRAG = 0.99F;
   private static final double GLIDE_Y_DRAG = 0.98F;
   private static final double GLIDE_Z_DRAG = 0.99F;
   private static final double BOOST_VELOCITY_SCALE = 0.5;
   private static final double BOOST_DIRECTION_SCALE = 0.85;
   private static final double HORIZONTAL_COLLISION_X_EPSILON = 1.0E-7;
   private static final double HORIZONTAL_COLLISION_Z_EPSILON = 1.0E-7;

   public static Vec3 applyFireworkBoost(Vec3 velocity, float yaw, float pitch) {
      return velocity.scale(0.5).add(Vec3.directionFromRotation(pitch, yaw).scale(0.85));
   }

   public static List<AABB> projectBounds(
      AABB initialBounds,
      EntityMotionEstimator.Snapshot motion,
      MotionProjection.Physics physics,
      int tickCount,
      MotionProjection.CollisionResolver collisionResolver,
      Predicate<AABB> slowdownPredicate
   ) {
      ArrayList boxes = new ArrayList();
      AABB bounds = initialBounds;
      Vec3 velocity = motion.velocity();
      boolean grounded = physics.grounded() && velocity.y <= 0.03;
      boolean gliding = physics.gliding();
      boxes.add(initialBounds);

      for (int tick = 1; tick <= Math.clamp((long)tickCount, 0, 80); tick++) {
         double rotationHorizon = 3.0 * (1.0 - Math.exp((double)(-tick) / 3.0));
         float yaw = physics.yaw() + (float)((double)motion.yawRate() * rotationHorizon);
         float pitch = Mth.clamp(physics.pitch() + (float)((double)motion.pitchRate() * rotationHorizon), -90.0F, 90.0F);
         double gravity = physics.slowFalling() && velocity.y <= 0.0 ? Math.min(0.01, physics.gravity()) : physics.gravity();
         Vec3 requestedMovement;
         if (gliding && !grounded && !physics.fluid()) {
            if (physics.boosted() && tick <= 8) {
               velocity = applyFireworkBoost(velocity, yaw, pitch);
            }

            requestedMovement = applyGlidePhysics(velocity, yaw, pitch, gravity);
            if (!physics.boosted()) {
               Vec3 previousGlideVelocity = applyGlidePhysics(motion.velocity().subtract(motion.acceleration()), physics.yaw(), physics.pitch(), gravity);
               Vec3 glideCorrection = motion.velocity().subtract(previousGlideVelocity);
               if (glideCorrection.lengthSqr() < 0.16) {
                  requestedMovement = requestedMovement.add(glideCorrection.scale(Math.exp((double)(-tick) / 2.0)));
               }
            }
         } else if (!physics.flying() && !physics.fluid()) {
            double verticalMotion = grounded ? -0.08 : (velocity.y - gravity) * physics.verticalDrag();
            if (physics.levitation() >= 0) {
               verticalMotion = (velocity.y + (0.05 * (double)(physics.levitation() + 1) - velocity.y) * 0.2) * physics.verticalDrag();
            }

            double accelerationDecay = Math.exp((double)(-tick) / 2.0);
            double motionX = grounded
               ? velocity.x + motion.acceleration().x * accelerationDecay
               : velocity.x * physics.horizontalDrag() + (motion.acceleration().x + motion.velocity().x * (1.0 - physics.horizontalDrag())) * accelerationDecay;
            double motionZ = grounded
               ? velocity.z + motion.acceleration().z * accelerationDecay
               : velocity.z * physics.horizontalDrag() + (motion.acceleration().z + motion.velocity().z * (1.0 - physics.horizontalDrag())) * accelerationDecay;
            if (grounded) {
               double horizontalSpeed = Math.hypot(motionX, motionZ);
               double speedLimit = motion.velocity().horizontalDistance() + 0.03;
               if (horizontalSpeed > speedLimit) {
                  motionX *= speedLimit / horizontalSpeed;
                  motionZ *= speedLimit / horizontalSpeed;
               }
            }

            requestedMovement = new Vec3(motionX, verticalMotion, motionZ);
            if (physics.climbing()) {
               requestedMovement = new Vec3(Mth.clamp(motionX, -0.15, 0.15), Math.max(verticalMotion, -0.15), Mth.clamp(motionZ, -0.15, 0.15));
            }
         } else {
            requestedMovement = velocity.add(motion.acceleration().scale(Math.exp((double)(-tick) / 2.0)));
         }

         if (slowdownPredicate.test(bounds)) {
            requestedMovement = requestedMovement.multiply(0.25, 0.05, 0.25);
         }

         Vec3 resolvedMovement = collisionResolver.resolve(bounds, requestedMovement);
         if (grounded && physics.stepHeight() > 0.0 && hasHorizontalCollision(requestedMovement, resolvedMovement)) {
            Vec3 stepUpMovement = collisionResolver.resolve(bounds, new Vec3(0.0, physics.stepHeight(), 0.0));
            Vec3 stepHorizontalMovement = collisionResolver.resolve(bounds.move(stepUpMovement), new Vec3(requestedMovement.x, 0.0, requestedMovement.z));
            Vec3 stepDownMovement = collisionResolver.resolve(
               bounds.move(stepUpMovement).move(stepHorizontalMovement), new Vec3(0.0, requestedMovement.y - stepUpMovement.y, 0.0)
            );
            Vec3 stepMovement = stepUpMovement.add(stepHorizontalMovement).add(stepDownMovement);
            if (stepMovement.horizontalDistanceSqr() > resolvedMovement.horizontalDistanceSqr() + 1.0E-7) {
               resolvedMovement = stepMovement;
            }
         }

         grounded = requestedMovement.y < 0.0 && resolvedMovement.y > requestedMovement.y + 1.0E-7;
         if (grounded) {
            gliding = false;
         }

         bounds = bounds.move(resolvedMovement);
         boxes.add(bounds);
         velocity = new Vec3(
            Math.abs(resolvedMovement.x - requestedMovement.x) > 1.0E-7 ? 0.0 : requestedMovement.x,
            Math.abs(resolvedMovement.y - requestedMovement.y) > 1.0E-7 ? 0.0 : requestedMovement.y,
            Math.abs(resolvedMovement.z - requestedMovement.z) > 1.0E-7 ? 0.0 : requestedMovement.z
         );
      }

      return boxes;
   }

   public static Vec3 applyGlidePhysics(Vec3 velocity, float yaw, float pitch, double gravity) {
      Vec3 lookDirection = Vec3.directionFromRotation(pitch, yaw);
      double lookHorizontalLength = lookDirection.horizontalDistance();
      double horizontalSpeed = velocity.horizontalDistance();
      double pitchRadians = Math.toRadians((double)pitch);
      double liftFactor = Math.pow(Math.cos(pitchRadians), 2.0);
      Vec3 nextVelocity = velocity.add(0.0, gravity * (-1.0 + liftFactor * 0.75), 0.0);
      if (nextVelocity.y < 0.0 && lookHorizontalLength > 1.0E-8) {
         double descentLift = -nextVelocity.y * 0.1 * liftFactor;
         nextVelocity = nextVelocity.add(
            lookDirection.x * descentLift / lookHorizontalLength, descentLift, lookDirection.z * descentLift / lookHorizontalLength
         );
      }

      if (pitch < 0.0F && lookHorizontalLength > 1.0E-8) {
         double ascentLift = horizontalSpeed * -Math.sin(pitchRadians) * 0.04;
         nextVelocity = nextVelocity.add(
            -lookDirection.x * ascentLift / lookHorizontalLength, ascentLift * 3.2, -lookDirection.z * ascentLift / lookHorizontalLength
         );
      }

      if (lookHorizontalLength > 1.0E-8) {
         nextVelocity = nextVelocity.add(
            (lookDirection.x / lookHorizontalLength * horizontalSpeed - nextVelocity.x) * 0.1,
            0.0,
            (lookDirection.z / lookHorizontalLength * horizontalSpeed - nextVelocity.z) * 0.1
         );
      }

      return nextVelocity.multiply(0.99F, 0.98F, 0.99F);
   }

   public static AABB interpolateBounds(List<AABB> boxes, double tick) {
      double clampedTick = Mth.clamp(tick, 0.0, (double)(boxes.size() - 1));
      int index = (int)clampedTick;
      AABB bounds = boxes.get(index);
      if (index == boxes.size() - 1) {
         return bounds;
      } else {
         Vec3 offset = boxes.get(index + 1).getCenter().subtract(bounds.getCenter()).scale(clampedTick - (double)index);
         return bounds.move(offset);
      }
   }

   private MotionProjection() {
   }

   private static boolean hasHorizontalCollision(Vec3 requestedMovement, Vec3 resolvedMovement) {
      return Math.abs(requestedMovement.x - resolvedMovement.x) > 1.0E-7 || Math.abs(requestedMovement.z - resolvedMovement.z) > 1.0E-7;
   }

   @FunctionalInterface
   public interface CollisionResolver {
      Vec3 resolve(AABB var1, Vec3 var2);
   }

   public static record Physics(
      boolean grounded,
      boolean gliding,
      boolean flying,
      boolean fluid,
      boolean climbing,
      boolean slowFalling,
      int levitation,
      boolean boosted,
      double gravity,
      double horizontalDrag,
      double verticalDrag,
      double stepHeight,
      float yaw,
      float pitch
   ) {
   }
}
