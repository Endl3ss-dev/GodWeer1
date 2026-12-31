package baritone.api.behavior;

import baritone.api.pathing.calc.IPath;
import baritone.api.pathing.calc.IPathFinder;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.path.IPathExecutor;
import java.util.Optional;

public interface IPathingBehavior extends IBehavior {
   boolean cancelEverything();

   Goal getGoal();

   boolean isPathing();

   IPathExecutor getNext();

   default Optional<Double> ticksRemainingInSegment() {
      return this.ticksRemainingInSegment(true);
   }

   Optional<? extends IPathFinder> getInProgress();

   Optional<Double> estimatedTicksToGoal();

   IPathExecutor getCurrent();

   void forceCancel();

   default Optional<IPath> getPath() {
      return Optional.ofNullable(this.getCurrent()).map(IPathExecutor::getPath);
   }

   default boolean hasPath() {
      return this.getCurrent() != null;
   }

   default Optional<Double> ticksRemainingInSegment(boolean var1) {
      IPathExecutor var2 = this.getCurrent();
      if (var2 == null) {
         return Optional.empty();
      } else {
         int sx = var1 ? var2.getPosition() : var2.getPosition() + 1;
         return Optional.of(var2.getPath().ticksRemainingFrom(sx));
      }
   }
}
