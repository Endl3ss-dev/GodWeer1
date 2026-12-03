package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Arrays;

public final class AdaptiveHitTimingSelector {
   private static final double[] field_417__doubleArray1 = new double[]{0.55, 0.75, 1.0, 1.25, 1.5};
   private static final int Ц = 2;
   private static final double Ъ = 0.0;
   private final int[] field_417__intArray1 = new int[field_417__doubleArray1.length];
   private final int[] Н = new int[field_417__doubleArray1.length];
   private int field_34 = 2;
   private int я = -1;
   private static final double ЩДц = 0.75;
   private static final double ЩШЕ = 0.55;
   private static final double ЩШЗ = 0.45;
   private static final double ЩШН = 2.0;
   private static final double ЩШЩ = 0.55;
   private static final double ЩШа = 0.75;
   private static final double ЩШс = 1.25;
   private static final double ЩШх = 1.5;

   public void method_419__void() {
      this.я = -1;
   }

   private void method_444__void() {
      int var1 = 0;

      for (int var5 : this.field_417__intArray1) {
         var1 += var5;
      }

      double var11 = Double.NEGATIVE_INFINITY;

      for (int var12 = 0; var12 < field_417__doubleArray1.length; var12++) {
         double var13 = var12 == 2 ? 1.0 : (Math.abs(var12 - 2) == 1 ? 0.75 : 0.55);
         double var7 = ((double)this.Н[var12] + var13) / ((double)this.field_417__intArray1[var12] + 1.0);
         double var9 = var7 + 0.45 * Math.sqrt(Math.log((double)var1 + 2.0) / ((double)this.field_417__intArray1[var12] + 1.0));
         if (var9 > var11) {
            var11 = var9;
            this.field_34 = var12;
         }
      }
   }

   public void С(boolean var1) {
      if (this.я >= 0) {
         this.field_417__intArray1[this.я]++;
         if (var1) {
            this.Н[this.я]++;
         }

         this.я = -1;
         this.method_444__void();
      }
   }

   public void method_413__void() {
      this.я = this.field_34;
   }

   public double method_441__double() {
      return field_417__doubleArray1[this.field_34];
   }

   public void П() {
      Arrays.fill(this.field_417__intArray1, 0);
      Arrays.fill(this.Н, 0);
      this.field_34 = 2;
      this.я = -1;
   }
}
