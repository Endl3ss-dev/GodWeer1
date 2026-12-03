package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
public final class DodgePathSelector {
   private final Set<Integer> trackedThreatIds = new HashSet<>();
   private Vec3 preferredDirection;
   private long expiresAtTick;
   private static final double INITIAL_BEST_RISK = Double.MAX_VALUE;
   private static final double INITIAL_DIRECTION_COST = Double.MAX_VALUE;
   private static final double INITIAL_BEST_CLEARANCE = -1.0;
   private static final int INITIAL_JUMP_COST = Integer.MAX_VALUE;
   private static final double JUMP_RISK_EPSILON = 1.0E-12;
   private static final double INITIAL_CANDIDATE_CLEARANCE = Double.MAX_VALUE;
   private static final double CLEARANCE_MARGIN = 0.1;
   private static final double SEGMENT_LENGTH_SQUARED_EPSILON = 1.0E-9;
   private static final double RISK_IMPROVEMENT_EPSILON = 1.0E-12;
   private static final double RISK_TIE_EPSILON = 1.0E-12;
   private static final double CLEARANCE_IMPROVEMENT = 0.1;
   private static final double CLEARANCE_TIE_EPSILON = 0.1;
   private static final double DIRECTION_COST_EPSILON = 1.0E-6;
   private static final double CURRENT_RISK_EPSILON = 1.0E-12;
   private static final long TRACKING_EXTRA_TICKS = 4L;
   private static final double ACTIVE_SPEED_SQUARED_EPSILON = 1.0E-5;
   private static final double IMMEDIATE_IMPACT_FRACTION = 1.0E-4;
   private static final double HALF_WIDTH_SCALE = 0.5;
   private static final double HALF_HEIGHT_SCALE = 0.5;
   private static final double HALF_DEPTH_SCALE = 0.5;
   private static final double ACTIVE_TARGET_MARGIN = 0.2;
   private static final double MEAN_RISK_WEIGHT = 0.01;

   public boolean hasTrackedThreats() {
      return !this.trackedThreatIds.isEmpty();
   }

   private static double scorePath(List<DodgePathSelector.Threat> threats, List<AABB> path) {
      double maxRisk = 0.0;
      double totalRisk = 0.0;

      for (DodgePathSelector.Threat threat : threats) {
         double risk = ProjectileThreatGeometry.scoreFlight(threat.flight(), path);
         maxRisk = Math.max(maxRisk, risk);
         totalRisk += risk;
      }

      return maxRisk + 0.01 * totalRisk / (double)Math.max(1, threats.size());
   }

   public DodgePathSelector.Candidate select(
      long tick, List<DodgePathSelector.Threat> threats, DodgePathSelector.Candidate current, List<DodgePathSelector.Candidate> candidates
   ) {
      if (tick > this.expiresAtTick) {
         this.reset();
      }

      AABB currentBounds = current.path().getFirst();
      this.trackedThreatIds
         .removeIf(
            trackedId -> threats.stream().noneMatch(remainingThreat -> remainingThreat.id() == trackedId && isApproaching(remainingThreat, currentBounds))
         );
      boolean keepDirection = this.preferredDirection != null && !this.trackedThreatIds.isEmpty();
      double currentRisk = scorePath(threats, current.path());
      if (currentRisk <= 0.0 && !keepDirection) {
         this.reset();
         return current;
      } else {
         Vec3 preferred = keepDirection ? this.preferredDirection : current.direction();
         int directThreatCount = 0;

         for (DodgePathSelector.Threat directThreat : threats) {
            if (!directThreat.flight().splash() && isApproaching(directThreat, currentBounds)) {
               directThreatCount++;
            }
         }

         boolean multipleDirectThreats = directThreatCount > 1;
         DodgePathSelector.Candidate bestCandidate = null;
         double bestRisk = Double.MAX_VALUE;
         double bestDirectionCost = Double.MAX_VALUE;
         double bestClearance = -1.0;
         int bestJumpCost = Integer.MAX_VALUE;

         for (DodgePathSelector.Candidate candidate : candidates) {
            if (candidate.safe()) {
               double risk = scorePath(threats, candidate.path());
               double directionCost = candidate.direction().subtract(preferred).lengthSqr();
               int jumpCost = candidate.jump() && !current.jump() ? 1 : 0;
               if (jumpCost == 0 || !multipleDirectThreats && !(risk > 1.0E-12)) {
                  double clearance = Double.MAX_VALUE;

                  for (DodgePathSelector.Threat candidateThreat : threats) {
                     int stepCount = Math.min(candidateThreat.flight().steps().size(), candidate.path().size() - 1);

                     for (int stepIndex = 0; stepIndex < stepCount; stepIndex++) {
                        ProjectileThreatGeometry.Step step = candidateThreat.flight().steps().get(stepIndex);
                        AABB sweptBounds = candidate.path()
                           .get(stepIndex)
                           .minmax(candidate.path().get(stepIndex + 1))
                           .inflate(candidateThreat.flight().radius() + 0.1);
                        Vec3 segment = step.to().subtract(step.from());
                        double nearestFraction = segment.lengthSqr() < 1.0E-9
                           ? 0.0
                           : Math.clamp(sweptBounds.getCenter().subtract(step.from()).dot(segment) / segment.lengthSqr(), 0.0, 1.0);
                        double distance = Math.sqrt(sweptBounds.distanceToSqr(step.from().add(segment.scale(nearestFraction))));
                        clearance = Math.min(clearance, distance);
                     }
                  }

                  if (risk < bestRisk - 1.0E-12
                     || Math.abs(risk - bestRisk) <= 1.0E-12
                        && (
                           jumpCost < bestJumpCost
                              || jumpCost == bestJumpCost
                                 && (
                                    clearance > bestClearance + 0.1 || Math.abs(clearance - bestClearance) <= 0.1 && directionCost < bestDirectionCost - 1.0E-6
                                 )
                        )) {
                     bestCandidate = candidate;
                     bestRisk = risk;
                     bestDirectionCost = directionCost;
                     bestJumpCost = jumpCost;
                     bestClearance = clearance;
                  }
               }
            }
         }

         if (bestCandidate != null && (keepDirection || !(bestRisk >= currentRisk - 1.0E-12))) {
            for (DodgePathSelector.Threat trackedThreat : threats) {
               if (ProjectileThreatGeometry.scoreFlight(trackedThreat.flight(), current.path()) > 0.0) {
                  this.trackedThreatIds.add(trackedThreat.id());
                  this.expiresAtTick = tick + (long)current.path().size() + 4L;
               }
            }

            this.preferredDirection = bestCandidate.direction();
            return bestCandidate;
         } else {
            return current;
         }
      }
   }

   public void reset() {
      this.trackedThreatIds.clear();
      this.preferredDirection = null;
      this.expiresAtTick = 0L;
   }

   private static boolean isApproaching(DodgePathSelector.Threat threat, AABB bounds) {
      if (!(threat.velocity().lengthSqr() < 1.0E-5) && !threat.flight().steps().isEmpty()) {
         ProjectileThreatGeometry.Step firstStep = threat.flight().steps().getFirst();
         if (!threat.flight().splash() && firstStep.impact() && firstStep.fraction() < 1.0E-4) {
            return false;
         } else if (threat.flight().splash()) {
            return true;
         } else {
            Vec3 direction = threat.velocity().normalize();
            double projectedRadius = Math.abs(direction.x) * (bounds.maxX - bounds.minX) * 0.5
               + Math.abs(direction.y) * (bounds.maxY - bounds.minY) * 0.5
               + Math.abs(direction.z) * (bounds.maxZ - bounds.minZ) * 0.5
               + threat.flight().radius()
               + 0.2;
            double forwardDistance = bounds.getCenter().subtract(threat.position()).dot(direction);
            return forwardDistance >= -projectedRadius;
         }
      } else {
         return false;
      }
   }

   public static record Candidate(float forward, float strafe, boolean jump, Vec3 direction, List<AABB> path, boolean safe) {
   }

   public static record Threat(int id, Vec3 position, Vec3 velocity, ProjectileThreatGeometry.Flight flight) {
   }
}
