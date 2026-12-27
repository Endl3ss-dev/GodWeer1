package baritone.api.pathing.goals;

import baritone.api.BaritoneAPI;

public class GoalAxis implements Goal {
   private static final double SQRT_2_OVER_2 = Math.sqrt(2.0) / 2.0;

   @Override
   public boolean isInGoal(int var1, int var2, int var3) {
      return var2 == BaritoneAPI.getSettings().axisHeight.value && (var1 == 0 || var3 == 0 || Math.abs(var1) == Math.abs(var3));
   }

   @Override
   public String toString() {
      return "GoalAxis";
   }

   @Override
   public boolean equals(Object var1) {
      return var1.getClass() == GoalAxis.class;
   }

   @Override
   public double heuristic(int var1, int var2, int var3) {
      int var4 = Math.abs(var1);
      int sx = Math.abs(var3);
      int sxx = Math.min(var4, sx);
      int sxxx = Math.max(var4, sx);
      int sxxxx = sxxx - sxx;
      double sxxxxx = Math.min((double)var4, Math.min((double)sx, (double)sxxxx * SQRT_2_OVER_2));
      return sxxxxx * BaritoneAPI.getSettings().costHeuristic.value + GoalYLevel.calculate(BaritoneAPI.getSettings().axisHeight.value, var2);
   }

   @Override
   public int hashCode() {
      return 201385781;
   }
}
