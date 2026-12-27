package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.phys.Vec3;

public final class TrailHistory {
   public static final double HISTORY_SECONDS = 0.8;
   private static final double НФ = 0.0;
   private static final double НЮ = 0.0;
   private final List<TrailHistory.Point> points = new ArrayList<>();
   private TrailHistory.Point latestPoint;
   private double sampleFraction;
   private static final double MAX_TIME_GAP_SECONDS = 0.8;
   private static final double MAX_POSITION_JUMP_SQUARED = 256.0;
   private static final double POSITION_SAMPLE_SPACING = 0.03;
   private static final double TIME_SAMPLE_SPACING = 0.05;
   private static final double RETENTION_SECONDS = 0.8;
   private static final double HEAD_RETENTION_SECONDS = 0.8;
   private static final double HEAD_TRIM_SECONDS = 0.8;

   public void clear() {
      this.points.clear();
      this.latestPoint = null;
      this.sampleFraction = 0.0;
   }

   public TrailHistory.Sample sample(int maxPoints) {
      if (this.latestPoint == null) {
         return new TrailHistory.Sample(List.of(), 0.0);
      } else {
         double headTrimFraction = 0.0;
         if (this.points.size() > 1 && this.points.getFirst().time() < this.latestPoint.time() - 0.8) {
            TrailHistory.Point firstPoint = this.points.getFirst();
            TrailHistory.Point secondPoint = this.points.get(1);
            headTrimFraction = Math.clamp((this.latestPoint.time() - 0.8 - firstPoint.time()) / (secondPoint.time() - firstPoint.time()), 0.0, 1.0);
         }

         double fractionalLength = Math.min((double)(maxPoints - 1), (double)(this.points.size() - 1) + this.sampleFraction - headTrimFraction);
         int pointCount = Math.min(this.points.size(), (int)fractionalLength + 1);
         ArrayList sampledPoints = new ArrayList(pointCount);
         sampledPoints.add(this.latestPoint);

         for (int offset = 1; offset < pointCount; offset++) {
            int pointIndex = this.points.size() - 1 - offset;
            sampledPoints.add(this.points.get(pointIndex).lerp(this.points.get(pointIndex + 1), this.sampleFraction));
         }

         return new TrailHistory.Sample(sampledPoints, fractionalLength + 1.0);
      }
   }

   public void update(Vec3 position, double timeSeconds, int maxPoints) {
      if (this.latestPoint != null
         && (
            timeSeconds < this.latestPoint.time()
               || timeSeconds - this.latestPoint.time() >= 0.8
               || position.distanceToSqr(this.latestPoint.position()) > 256.0
         )) {
         this.clear();
      }

      TrailHistory.Point currentPoint = new TrailHistory.Point(position, timeSeconds);
      if (this.latestPoint == null) {
         this.latestPoint = currentPoint;
         this.points.add(currentPoint);
      } else {
         double sampleDistance = Math.max(position.distanceTo(this.latestPoint.position()) / 0.03, (timeSeconds - this.latestPoint.time()) / 0.05);
         if (sampleDistance > 0.0) {
            double accumulatedFraction = this.sampleFraction + sampleDistance;
            int newPointCount = (int)Math.floor(accumulatedFraction);

            for (int pointOffset = 1; pointOffset <= newPointCount; pointOffset++) {
               this.points.add(this.latestPoint.lerp(currentPoint, ((double)pointOffset - this.sampleFraction) / sampleDistance));
            }

            this.sampleFraction = accumulatedFraction - (double)newPointCount;
         }

         this.latestPoint = currentPoint;
         int trimCount = 0;

         while (trimCount + 1 < this.points.size() && this.points.get(trimCount + 1).time() <= timeSeconds - 0.8) {
            trimCount++;
         }

         trimCount = Math.max(trimCount, this.points.size() - maxPoints - 1);
         if (trimCount > 0) {
            this.points.subList(0, trimCount).clear();
         }
      }
   }

   public static record Point(Vec3 position, double time) {
      private TrailHistory.Point lerp(TrailHistory.Point other, double fraction) {
         return new TrailHistory.Point(this.position.lerp(other.position(), fraction), this.time + (other.time - this.time) * fraction);
      }
   }

   public static record Sample(List<TrailHistory.Point> points, double length) {
   }
}
