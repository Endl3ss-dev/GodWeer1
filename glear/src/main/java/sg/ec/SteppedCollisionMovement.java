package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class SteppedCollisionMovement {
   private static final double ЗД = 0.08;
   private static final double MAX_HORIZONTAL_SUBSTEP = 0.08;
   private static final double GROUND_PROBE_OFFSET = -0.3;
   private static final double INITIAL_STEP_HEIGHT = 0.125;
   private static final double MAX_STEP_HEIGHT_TOLERANCE = 1.001;
   private static final double SUPPORT_PROBE_OFFSET = -0.13;
   private static final double INITIAL_CLEARANCE_HEIGHT = 0.08;
   private static final double HEIGHT_EPSILON = 1.0E-8;
   private static final double CLEARANCE_INCREMENT = 0.08;
   private static final double STEP_SETTLE_OFFSET = -0.13;
   private static final double STEP_HEIGHT_INCREMENT = 0.125;
   private static final double MAX_VERTICAL_SUBSTEP = 0.08;
   private static final double BINARY_SEARCH_MIDPOINT = 0.5;

   private SteppedCollisionMovement() {
   }

   public static SteppedCollisionMovement.Position moveHorizontal(
      SteppedCollisionMovement.Position position, double deltaX, double deltaZ, SteppedCollisionMovement.PositionTest positionTest
   ) {
      int substeps = Math.max(1, (int)Math.ceil(Math.hypot(deltaX, deltaZ) / 0.08));
      double stepX = deltaX / (double)substeps;
      double stepZ = deltaZ / (double)substeps;

      for (int substep = 0; substep < substeps; substep++) {
         SteppedCollisionMovement.Position candidate = position.add(stepX, 0.0, stepZ);
         if (positionTest.isClear(candidate)) {
            position = candidate;
         } else {
            if (positionTest.isClear(position.add(0.0, -0.3, 0.0))) {
               break;
            }

            SteppedCollisionMovement.Position steppedPosition = null;

            for (double stepHeight = 0.125; stepHeight <= 1.001; stepHeight += 0.125) {
               SteppedCollisionMovement.Position raisedCandidate = candidate.add(0.0, stepHeight, 0.0);
               if (positionTest.isClear(raisedCandidate) && !positionTest.isClear(raisedCandidate.add(0.0, -0.13, 0.0))) {
                  boolean clearanceAvailable = true;

                  for (double clearanceHeight = Math.min(0.08, stepHeight);
                     clearanceHeight <= stepHeight + 1.0E-8;
                     clearanceHeight = Math.min(clearanceHeight + 0.08, stepHeight)
                  ) {
                     if (!positionTest.isClear(position.add(0.0, clearanceHeight, 0.0))) {
                        clearanceAvailable = false;
                        break;
                     }

                     if (clearanceHeight >= stepHeight) {
                        break;
                     }
                  }

                  if (clearanceAvailable) {
                     steppedPosition = moveVertical(raisedCandidate, -0.13, positionTest);
                     break;
                  }
               }
            }

            if (steppedPosition == null) {
               break;
            }

            position = steppedPosition;
         }
      }

      return position;
   }

   public static SteppedCollisionMovement.Position moveVertical(
      SteppedCollisionMovement.Position position, double deltaY, SteppedCollisionMovement.PositionTest positionTest
   ) {
      int substeps = Math.max(1, (int)Math.ceil(Math.abs(deltaY) / 0.08));
      double stepY = deltaY / (double)substeps;

      for (int substep = 0; substep < substeps; substep++) {
         SteppedCollisionMovement.Position candidate = position.add(0.0, stepY, 0.0);
         if (!positionTest.isClear(candidate)) {
            double clearFraction = 0.0;
            double blockedFraction = 1.0;

            for (int iteration = 0; iteration < 16; iteration++) {
               double midpoint = (clearFraction + blockedFraction) * 0.5;
               if (positionTest.isClear(position.add(0.0, stepY * midpoint, 0.0))) {
                  clearFraction = midpoint;
               } else {
                  blockedFraction = midpoint;
               }
            }

            return position.add(0.0, stepY * clearFraction, 0.0);
         }

         position = candidate;
      }

      return position;
   }

   public static record Position(double x, double y, double z) {
      public SteppedCollisionMovement.Position add(double deltaX, double deltaY, double deltaZ) {
         return new SteppedCollisionMovement.Position(this.x + deltaX, this.y + deltaY, this.z + deltaZ);
      }
   }

   @FunctionalInterface
   public interface PositionTest {
      boolean isClear(SteppedCollisionMovement.Position var1);
   }
}
