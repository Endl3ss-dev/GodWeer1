package baritone.api.pathing.goals;

import baritone.api.utils.SettingsUtil;
import it.unimi.dsi.fastutil.doubles.DoubleIterator;
import it.unimi.dsi.fastutil.doubles.DoubleOpenHashSet;
import java.util.Arrays;
import java.util.Objects;
import net.minecraft.core.BlockPos;

public class GoalRunAway implements Goal {
   private final BlockPos[] from;
   private final int distanceSq;
   private final Integer maintainY;

   public GoalRunAway(double var1, BlockPos... var3) {
      this(var1, null, var3);
   }

   @Override
   public boolean isInGoal(int var1, int var2, int var3) {
      if (this.maintainY != null && this.maintainY != var2) {
         return false;
      } else {
         for (BlockPos var7 : this.from) {
            int sx = var1 - var7.getX();
            int sxx = var3 - var7.getZ();
            int sxxx = sx * sx + sxx * sxx;
            if (sxxx < this.distanceSq) {
               return false;
            }
         }

         return true;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         GoalRunAway var2 = (GoalRunAway)var1;
         return this.distanceSq == var2.distanceSq && Arrays.equals((Object[])this.from, (Object[])var2.from) && Objects.equals(this.maintainY, var2.maintainY);
      } else {
         return false;
      }
   }

   public GoalRunAway(double var1, Integer var3, BlockPos... var4) {
      if (var4.length == 0) {
         throw new IllegalArgumentException("Positions to run away from must not be empty");
      } else {
         this.from = var4;
         this.distanceSq = (int)(var1 * var1);
         this.maintainY = var3;
      }
   }

   @Override
   public int hashCode() {
      int var1 = Arrays.hashCode((Object[])this.from);
      var1 = var1 * 1196803141 + this.distanceSq;
      return var1 * -2053788840 + this.maintainY;
   }

   @Override
   public String toString() {
      return this.maintainY != null
         ? String.format("GoalRunAwayFromMaintainY y=%s, %s", SettingsUtil.maybeCensor(this.maintainY), Arrays.asList(this.from))
         : "GoalRunAwayFrom" + Arrays.<BlockPos>asList(this.from);
   }

   @Override
   public double heuristic(int var1, int var2, int var3) {
      double var4 = Double.MAX_VALUE;

      for (BlockPos sx : this.from) {
         double sxx = GoalXZ.calculate((double)(sx.getX() - var1), (double)(sx.getZ() - var3));
         if (sxx < var4) {
            var4 = sxx;
         }
      }

      var4 = -var4;
      if (this.maintainY != null) {
         var4 = var4 * 0.6 + GoalYLevel.calculate(this.maintainY, var2) * 1.5;
      }

      return var4;
   }

   @Override
   public double heuristic() {
      int var1 = (int)Math.ceil(Math.sqrt((double)this.distanceSq));
      int sx = Integer.MAX_VALUE;
      int sxx = Integer.MAX_VALUE;
      int sxxx = Integer.MAX_VALUE;
      int sxxxx = Integer.MIN_VALUE;
      int sxxxxx = Integer.MIN_VALUE;
      int sxxxxxx = Integer.MIN_VALUE;

      for (BlockPos sxxxxxxx : this.from) {
         sx = Math.min(sx, sxxxxxxx.getX() - var1);
         sxx = Math.min(sxx, sxxxxxxx.getY() - var1);
         sxxx = Math.min(sxxx, sxxxxxxx.getZ() - var1);
         sxxxx = Math.max(sx, sxxxxxxx.getX() + var1);
         sxxxxx = Math.max(sxx, sxxxxxxx.getY() + var1);
         sxxxxxx = Math.max(sxxx, sxxxxxxx.getZ() + var1);
      }

      DoubleOpenHashSet sxxxxxxx = new DoubleOpenHashSet();
      double sxxxxxxxx = Double.POSITIVE_INFINITY;

      for (int sxxxxxxxxx = sx; sxxxxxxxxx <= sxxxx; sxxxxxxxxx++) {
         for (int sxxxxxxxxxx = sxx; sxxxxxxxxxx <= sxxxxx; sxxxxxxxxxx++) {
            for (int sxxxxxxxxxxx = sxxx; sxxxxxxxxxxx <= sxxxxxx; sxxxxxxxxxxx++) {
               double sxxxxxxxxxxxx = this.heuristic(sxxxxxxxxx, sxxxxxxxxxx, sxxxxxxxxxxx);
               if (sxxxxxxxxxxxx < sxxxxxxxx && this.isInGoal(sxxxxxxxxx, sxxxxxxxxxx, sxxxxxxxxxxx)) {
                  sxxxxxxx.add(sxxxxxxxxxxxx);
               } else {
                  sxxxxxxxx = Math.min(sxxxxxxxx, sxxxxxxxxxxxx);
               }
            }
         }
      }

      double sxxxxxxxxx = Double.NEGATIVE_INFINITY;
      DoubleIterator sxxxxxxxxxx = sxxxxxxx.iterator();

      while (sxxxxxxxxxx.hasNext()) {
         double sxxxxxxxxxxxx = sxxxxxxxxxx.nextDouble();
         if (sxxxxxxxxxxxx < sxxxxxxxx) {
            sxxxxxxxxx = Math.max(sxxxxxxxxx, sxxxxxxxxxxxx);
         }
      }

      return sxxxxxxxxx;
   }
}
