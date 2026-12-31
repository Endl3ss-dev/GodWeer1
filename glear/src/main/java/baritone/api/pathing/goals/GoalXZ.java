package baritone.api.pathing.goals;

import baritone.api.BaritoneAPI;
import baritone.api.utils.BetterBlockPos;
import baritone.api.utils.SettingsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public class GoalXZ implements Goal {
   private static final double SQRT_2 = Math.sqrt(2.0);
   private final int x;
   private final int z;

   public static double calculate(double var0, double var2) {
      double var4 = Math.abs(var0);
      double sx = Math.abs(var2);
      double sxx;
      double sxxx;
      if (var4 < sx) {
         sxx = sx - var4;
         sxxx = var4;
      } else {
         sxx = var4 - sx;
         sxxx = sx;
      }

      sxxx *= SQRT_2;
      return (sxxx + sxx) * BaritoneAPI.getSettings().costHeuristic.value;
   }

   public static GoalXZ fromDirection(Vec3 var0, float var1, double var2) {
      float var4 = (float)Math.toRadians((double)var1);
      double sx = var0.x - (double)Mth.sin((double)var4) * var2;
      double sxx = var0.z + (double)Mth.cos((double)var4) * var2;
      return new GoalXZ(Mth.floor(sx), Mth.floor(sxx));
   }

   public GoalXZ(BetterBlockPos var1) {
      this.x = var1.x;
      this.z = var1.z;
   }

   @Override
   public boolean isInGoal(int var1, int var2, int var3) {
      return var1 == this.x && var3 == this.z;
   }

   public int getX() {
      return this.x;
   }

   @Override
   public double heuristic(int var1, int var2, int var3) {
      int var4 = var1 - this.x;
      int sx = var3 - this.z;
      return calculate((double)var4, (double)sx);
   }

   public GoalXZ(int var1, int var2) {
      this.x = var1;
      this.z = var2;
   }

   @Override
   public String toString() {
      return String.format("GoalXZ{x=%s,z=%s}", SettingsUtil.maybeCensor(this.x), SettingsUtil.maybeCensor(this.z));
   }

   public int getZ() {
      return this.z;
   }

   @Override
   public int hashCode() {
      int var1 = 1791873246;
      var1 = var1 * 222601791 + this.x;
      return var1 * -1331679453 + this.z;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         GoalXZ var2 = (GoalXZ)var1;
         return this.x == var2.x && this.z == var2.z;
      } else {
         return false;
      }
   }
}
