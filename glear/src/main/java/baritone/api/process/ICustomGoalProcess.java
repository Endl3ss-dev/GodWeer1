package baritone.api.process;

import baritone.api.pathing.goals.Goal;

public interface ICustomGoalProcess extends IBaritoneProcess {
   Goal mostRecentGoal();

   void setGoal(Goal var1);

   void path();

   default void setGoalAndPath(Goal var1) {
      this.setGoal(var1);
      this.path();
   }

   Goal getGoal();
}
