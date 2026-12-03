package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Optional;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
public final class ProjectileThreatGeometry {
   private static final double INPUT_LENGTH_EPSILON = 1.0E-6;
   private static final double DIRECT_TARGET_MARGIN = 0.1;
   private static final double SWEPT_TARGET_MARGIN = 0.1;
   private static final double SEGMENT_LENGTH_SQUARED_EPSILON = 1.0E-9;
   private static final double DIRECT_TICK_DISCOUNT = 0.45;
   private static final double TARGET_DISPLACEMENT_SQUARED_EPSILON = 1.0E-9;
   private static final double SPLASH_X_RADIUS = 4.0;
   private static final double SPLASH_Y_RADIUS = 2.0;
   private static final double SPLASH_Z_RADIUS = 4.0;
   private static final double SPLASH_DISTANCE_LIMIT = 4.0;
   private static final double SPLASH_TICK_DISCOUNT = 0.45;
   private static final double MIN_SPLASH_WEIGHT = 0.05;
   private static final double SPLASH_DISTANCE_SCALE = 4.0;

   public static Vec3 inputDirection(float yaw, float forward, float strafe) {
      double inputLength = Math.hypot((double)forward, (double)strafe);
      if (inputLength < 1.0E-6) {
         return Vec3.ZERO;
      } else {
         double yawRadians = Math.toRadians((double)yaw);
         double normalizedForward = (double)forward / inputLength;
         double normalizedStrafe = (double)strafe / inputLength;
         return new Vec3(
            normalizedStrafe * Math.cos(yawRadians) - normalizedForward * Math.sin(yawRadians),
            0.0,
            normalizedForward * Math.cos(yawRadians) + normalizedStrafe * Math.sin(yawRadians)
         );
      }
   }

   private ProjectileThreatGeometry() {
   }

   public static double scoreFlight(ProjectileThreatGeometry.Flight flight, List<AABB> targetBoxes) {
      int stepCount = Math.min(flight.steps().size(), targetBoxes.size() - 1);
      int tick = 0;

      while (tick < stepCount) {
         ProjectileThreatGeometry.Step step = flight.steps().get(tick);
         AABB startBounds = targetBoxes.get(tick);
         AABB endBounds = targetBoxes.get(tick + 1);
         Vec3 targetDisplacement = endBounds.getCenter().subtract(startBounds.getCenter());
         Vec3 relativeEnd = step.to().subtract(targetDisplacement.scale(step.fraction()));
         AABB expandedBounds = startBounds.inflate(flight.radius() + 0.1);
         AABB impactBounds = startBounds.move(targetDisplacement.scale(step.fraction()));
         AABB sweptBounds = startBounds.minmax(impactBounds).inflate(flight.radius() + 0.1);
         Optional intersection = expandedBounds.clip(step.from(), relativeEnd);
         if (!expandedBounds.contains(step.from())
            && !intersection.isPresent()
            && !sweptBounds.contains(step.from())
            && !sweptBounds.clip(step.from(), step.to()).isPresent()) {
            if (step.impact() && flight.splash()) {
               AABB splashImpactBounds = startBounds.move(targetDisplacement.scale(step.fraction()));
               Vec3 startFootPosition = new Vec3(startBounds.getCenter().x, startBounds.minY, startBounds.getCenter().z);
               Vec3 impactFootPosition = new Vec3(splashImpactBounds.getCenter().x, splashImpactBounds.minY, splashImpactBounds.getCenter().z);
               Vec3 footDisplacement = impactFootPosition.subtract(startFootPosition);
               double nearestFootFraction = footDisplacement.lengthSqr() < 1.0E-9
                  ? 0.0
                  : Math.clamp(step.to().subtract(startFootPosition).dot(footDisplacement) / footDisplacement.lengthSqr(), 0.0, 1.0);
               double splashDistance = startFootPosition.add(footDisplacement.scale(nearestFootFraction)).distanceTo(step.to());
               AABB splashBounds = new AABB(step.to(), step.to()).inflate(4.0, 2.0, 4.0);
               if (splashDistance < 4.0 && splashBounds.intersects(startBounds.minmax(splashImpactBounds))) {
                  return Math.pow(0.45, (double)tick) * Math.max(0.05, 1.0 - splashDistance / 4.0);
               }
            }

            if (!step.impact()) {
               tick++;
               continue;
            }
            break;
         }

         Vec3 relativeSegment = relativeEnd.subtract(step.from());
         double segmentLengthSquared = relativeSegment.lengthSqr();
         double nearestFraction = segmentLengthSquared < 1.0E-9
            ? 0.0
            : Math.clamp(startBounds.getCenter().subtract(step.from()).dot(relativeSegment) / segmentLengthSquared, 0.0, 1.0);
         double centerDistanceSquared = startBounds.getCenter().distanceToSqr(step.from().add(relativeSegment.scale(nearestFraction)));
         double directWeight = 1.0 + 1.0 / (1.0 + centerDistanceSquared);
         return Math.pow(0.45, (double)tick) * directWeight;
      }

      return 0.0;
   }

   public static record Flight(List<ProjectileThreatGeometry.Step> steps, boolean splash, double radius) {
   }

   public static record Step(Vec3 from, Vec3 to, double fraction, boolean impact) {
   }
}
