package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.UnaryOperator;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class ElytraMovementMath {
   public static final double Ей = 1.0E-4;
   public static final double ЕЯ = 0.0;
   private static final double аъП = 0.5;
   private static final double аъф = 0.85;
   private static final double аъл = 9.0E-6;
   private static final double аъД = 0.003;
   private static final double аъШ = 0.003;
   private static final double аъР = 0.003;
   private static final float аъз = (float) (Math.PI / 180.0);
   private static final double аър = 0.4;
   private static final double аъГ = 0.01;
   private static final double аът = 0.01;
   private static final double аъА = -1.0;
   private static final double аъг = 0.75;
   private static final double аъЖ = -0.1;
   private static final double аъЭ = 0.04;
   private static final double аъЙ = 3.2;
   private static final double аъФ = 0.1;
   private static final double аъЮ = 0.1;
   private static final double аъъ = 0.99F;
   private static final double аъЛ = 0.98F;
   private static final double аъO = 0.99F;
   private static final double аъТ = 0.003;
   private static final double аъЧ = 0.5;
   private static final double аъв = 0.85;
   private static final double аъж = 1.0E-12;
   private static final double аъщ = 1.0E-4;
   private static final double аъ7 = 1.0E-4;
   private static final double аъl = 1.0E-4;
   private static final double аъо = 0.99;
   private static final double аъЪ = 2.0;
   private static final double аъй = 2.0;
   private static final double аъЯ = 0.99;
   private static final double аъЦ = 2.0;
   private static final double аъ4 = 0.05;
   private static final double аъя = 0.05;
   private static final double аъ5 = 0.05;
   private static final double аъэ = 0.05;
   private static final double аъ2 = 0.01;
   private static final double аъ6 = 1.0E-12;
   private static final double аъ8 = 1.0E-12;
   private static final double аъю = 1.0E-24;
   private static final double аъм = 1.0E-24;
   private static final double аъь = 1.0E-10;
   private static final double аъи = 0.01;
   private static final double аъе = -2.0;
   private static final double аъМ = 1.0E-10;
   private static final double аъч = -2.0;
   private static final double аъп = 1.0E-12;
   private static final double аъЫ = 1.0E-12;
   private static final double аъ诶 = 0.5;
   private static final double аъБ = 1.0E-14;
   private static final double аъ西 = 1.0E-10;
   private static final double аъК = -2.0;
   private static final double аъ弟 = 1.0E-10;
   private static final double аъО = -2.0;
   private static final double аъВ = 1.0E-8;
   private static final double аъЬ = 0.01;

   public static Vec3 К(Vec3 var0, Vec3 var1, Vec3 var2) {
      return new Vec3(Mth.clamp(var0.x, var1.x, var2.x), Mth.clamp(var0.y, var1.y, var2.y), Mth.clamp(var0.z, var1.z, var2.z));
   }

   public static boolean Ъ(ElytraMovementCandidate var0, ElytraMovementCandidate var1, Vec3 var2, Double var3) {
      if (var1 == null) {
         return true;
      } else if (var3 != null) {
         return var0.movement().distanceToSqr(var2.scale(var3)) < var1.movement().distanceToSqr(var2.scale(var3));
      } else if (var0.aligned() != var1.aligned()) {
         return var0.aligned();
      } else {
         Vec3 var6 = ы(var0.movement(), var2);
         Vec3 var7 = ы(var1.movement(), var2);
         Vec3 var8 = ы(var2, var2).normalize();
         double var9 = var6.length();
         double var11 = var7.length();
         double var13 = var9 > 1.0E-10 ? var6.dot(var8) / var9 : -2.0;
         double var4 = var11 > 1.0E-10 ? var7.dot(var8) / var11 : -2.0;
         return Math.abs(var13 - var4) > 1.0E-8 ? var13 > var4 : var6.dot(var8) > var7.dot(var8);
      }
   }

   public static Vec3 К(Vec3 var0, Vec3 var1) {
      return var0.scale(0.5).add(var1.scale(0.85));
   }

   public static Vec3 Ъ(Vec3 var0, Vec3 var1, Vec3 var2, Double var3) {
      double var4 = 0.0;
      double var6 = Double.POSITIVE_INFINITY;

      for (int var8 = 0; var8 < 3; var8++) {
         double var9 = var8 == 0 ? var0.x : (var8 == 1 ? var0.y : var0.z);
         double var11 = var8 == 0 ? var1.x : (var8 == 1 ? var1.y : var1.z);
         double var13 = var8 == 0 ? var2.x : (var8 == 1 ? var2.y : var2.z);
         if (Math.abs(var9) < 1.0E-10) {
            if (var11 > 0.0 || var13 < 0.0) {
               return null;
            }
         } else {
            var4 = Math.max(var4, Math.min(var11 / var9, var13 / var9));
            var6 = Math.min(var6, Math.max(var11 / var9, var13 / var9));
         }
      }

      return Double.isFinite(var6) && !(var6 <= 0.0) && !(var6 < var4) ? var0.scale(var3 == null ? var6 : Mth.clamp(var3, var4, var6)) : null;
   }

   public static Vec3 Ъ(Vec3 var0, boolean var1) {
      boolean var2 = var0.horizontalDistanceSqr() < 9.0E-6;
      return new Vec3(
         var1 ? (var2 ? 0.0 : var0.x) : (Math.abs(var0.x) < 0.003 ? 0.0 : var0.x),
         Math.abs(var0.y) < 0.003 ? 0.0 : var0.y,
         var1 ? (var2 ? 0.0 : var0.z) : (Math.abs(var0.z) < 0.003 ? 0.0 : var0.z)
      );
   }

   public static Vec3 Ъ(Vec3 var0, Vec3 var1, float var2, double var3, double var5, boolean var7, boolean var8) {
      return Ъ(var0, var1, var2, var3, var5, var7, var8, var8);
   }

   public static Vec3 К(Vec3 var0, Vec3 var1, Vec3 var2, Double var3) {
      if (var3 != null) {
         return К(var0.scale(var3), var1, var2);
      } else if (!(var0.horizontalDistanceSqr() > 0.01)) {
         double var24 = 0.0;
         double var6 = Math.sqrt(
               Math.max(var1.x * var1.x, var2.x * var2.x) + Math.max(var1.y * var1.y, var2.y * var2.y) + Math.max(var1.z * var1.z, var2.z * var2.z)
            )
            + 1.0;

         for (int var8 = 0; var8 < 48; var8++) {
            double var25 = (var24 + var6) * 0.5;
            double var26 = var0.x * var25;
            double var13 = var0.y * var25;
            double var15 = var0.z * var25;
            double var17 = (var26 - Mth.clamp(var26, var1.x, var2.x)) * var0.x
               + (var13 - Mth.clamp(var13, var1.y, var2.y)) * var0.y
               + (var15 - Mth.clamp(var15, var1.z, var2.z)) * var0.z;
            if (var17 <= 1.0E-14) {
               var24 = var25;
            } else {
               var6 = var25;
            }
         }

         return К(var0.scale(var24), var1, var2);
      } else {
         Vec3 var4 = null;
         double var5 = -2.0;
         double var7 = Double.NEGATIVE_INFINITY;
         double var9 = var0.horizontalDistance();

         for (int var11 = 0; var11 < 4; var11++) {
            double var14 = (var11 & 1) == 0 ? var1.x : var2.x;
            double var16 = (var11 & 2) == 0 ? var1.z : var2.z;
            double var18 = Math.hypot(var14, var16);
            double var20 = (var14 * var0.x + var16 * var0.z) / var9;
            double var12 = var18 > 1.0E-10 ? var20 / var18 : -2.0;
            if (var12 > var5 + 1.0E-12 || Math.abs(var12 - var5) <= 1.0E-12 && var20 > var7) {
               var5 = var12;
               var7 = var20;
               var4 = new Vec3(var14, Mth.clamp(var20 * var0.y / var9, var1.y, var2.y), var16);
            }
         }

         return var4;
      }
   }

   public static Vec3 ы(Vec3 var0, Vec3 var1) {
      return var1.horizontalDistanceSqr() > 0.01 ? new Vec3(var0.x, 0.0, var0.z) : var0;
   }

   public static double Ъ(double var0, double var2, int var4, double var5) {
      return Math.min(var5, Math.max(0.003, 0.5 * Math.abs(var0 - var2) * 0.85 * (double)Math.min(var4, 4)));
   }

   public static boolean ь(Vec3 var0) {
      return var0 != null && Double.isFinite(var0.x) && Double.isFinite(var0.y) && Double.isFinite(var0.z);
   }

   public static Vec3 Ъ(Vec3 var0, Vec3 var1, float var2, double var3, double var5, boolean var7, boolean var8, boolean var9) {
      float var12 = var2 * (float) (Math.PI / 180.0);
      double var13 = var1.horizontalDistance();
      double var15 = var0.horizontalDistance();
      double var17 = var8 ? (double)Mth.cos((double)var12) : Math.cos((double)var12);
      var17 = var17 * var17 * Math.min(1.0, var1.length() / 0.4);
      if (var8) {
         var17 = (double)((float)var17);
      }

      if (var3 <= 0.0 && var7) {
         var5 = var9 ? 0.01 : Math.min(var5, 0.01);
      }

      Vec3 var19 = var0.add(0.0, var5 * (-1.0 + var17 * 0.75), 0.0);
      if (var19.y < 0.0 && var13 > 0.0) {
         double var10 = var19.y * -0.1 * var17;
         var19 = var19.add(var1.x * var10 / var13, var10, var1.z * var10 / var13);
      }

      if (var12 < 0.0F && var13 > 0.0) {
         double var20 = var15 * (double)(-Mth.sin((double)var12)) * 0.04;
         var19 = var19.add(-var1.x * var20 / var13, var20 * 3.2, -var1.z * var20 / var13);
      }

      if (var13 > 0.0) {
         var19 = var19.add((var1.x / var13 * var15 - var19.x) * 0.1, 0.0, (var1.z / var13 * var15 - var19.z) * 0.1);
      }

      return var19.multiply(0.99F, 0.98F, 0.99F);
   }

   public static Vec3 Ъ(Vec3 var0, Vec3 var1, Vec3 var2) {
      double var3 = var0.horizontalDistance();
      Vec3 var5 = new Vec3(var0.x / var3, 0.0, var0.z / var3);
      Vec3 var6 = Ъ(var5, new Vec3(var1.x, Double.NEGATIVE_INFINITY, var1.z), new Vec3(var2.x, Double.POSITIVE_INFINITY, var2.z), null);
      if (var6 == null) {
         return null;
      } else {
         double var7 = var6.horizontalDistance() * var0.y / var3;
         return new Vec3(var6.x, Mth.clamp(var7, var1.y, var2.y), var6.z);
      }
   }

   public static ElytraMovementCandidate Ъ(ElytraFlightInput var0, Double var1, UnaryOperator<Vec3> var2) {
      if (ь(var0.start())
         && ь(var0.look())
         && ь(var0.lastLook())
         && !(var0.look().lengthSqr() < 1.0E-12)
         && var0.rockets() > 0
         && Double.isFinite(var0.gravity())
         && Double.isFinite(var0.residualCap())) {
         Vec3 var3 = var0.look().normalize();
         Vec3 var4 = new Vec3(
            Math.max(0.0, Ъ(var0.look().x, var0.lastLook().x, var0.rockets(), var0.residualCap()) + var0.horizontalExtra() - 1.0E-4),
            Math.max(0.0, Ъ(var0.look().y, var0.lastLook().y, var0.rockets(), var0.residualCap()) + var0.verticalExtra() - 1.0E-4),
            Math.max(0.0, Ъ(var0.look().z, var0.lastLook().z, var0.rockets(), var0.residualCap()) + var0.horizontalExtra() - 1.0E-4)
         );
         ElytraMovementCandidate var5 = null;
         boolean var6 = var0.start().lengthSqr() < var0.movementThreshold() * var0.movementThreshold();

         for (int var7 = 0; var7 < (var6 ? 3 : 1); var7++) {
            Vec3 var8 = var7 == 0 ? Ъ(var0.start(), var0.modernClamp()) : (var7 == 1 ? Vec3.ZERO : new Vec3(0.0, var0.start().y, 0.0));
            Vec3 var9 = var7 == 0
               ? var4
               : var4.add(
                  0.99 * var0.movementThreshold() * 2.0 + var0.movementThreshold(),
                  var0.movementThreshold() * 2.0,
                  0.99 * var0.movementThreshold() * 2.0 + var0.movementThreshold()
               );

            for (int var10 = 0; var10 < 2; var10++) {
               Vec3 var11 = var8;
               Vec3 var12 = var10 == 0 ? var0.look() : var0.lastLook();

               for (int var13 = 0; var13 <= var0.rockets(); var13++) {
                  if (var13 > 0) {
                     var11 = К(var11, var12);
                  }

                  Vec3 var17 = Ъ(
                     var11, var0.look(), var0.pitch(), var0.start().y, var0.gravity(), var0.slowFalling(), var0.legacyTrig(), var0.legacySlowGravity()
                  );
                  Vec3 var18 = var17.subtract(var9);
                  Vec3 var19 = var17.add(var9);
                  if (var0.hardEntity()) {
                     var18 = new Vec3(Math.min(var18.x, 0.0) - 0.05, Math.min(var18.y, 0.0), Math.min(var18.z, 0.0) - 0.05);
                     var19 = new Vec3(Math.max(var19.x, 0.0) + 0.05, Math.max(var19.y, 0.0), Math.max(var19.z, 0.0) + 0.05);
                  }

                  Vec3 var14;
                  Vec3 var15;
                  Vec3 var16;
                  if (ь(
                     var16 = var2.apply(
                        var15 = (var14 = var1 == null && var3.horizontalDistanceSqr() > 0.01 ? Ъ(var3, var18, var19) : Ъ(var3, var18, var19, var1)) != null
                           ? var14
                           : К(var3, var18, var19, var1)
                     )
                  )) {
                     Vec3 var20 = ы(var16, var3);
                     Vec3 var21 = ы(var3, var3);
                     boolean var22 = var20.lengthSqr() > 1.0E-12 && var20.dot(var21) > 0.0 && var20.cross(var21).lengthSqr() <= 1.0E-12;
                     ElytraMovementCandidate var23 = new ElytraMovementCandidate(var15, var16, var17, var18, var19, var22);
                     if (Ъ(var23, var5, var3, var1)) {
                        var5 = var23;
                     }

                     if (var13 > 0 && var11.distanceToSqr(К(var11, var12)) < 1.0E-24) {
                        break;
                     }
                  }
               }

               if (var0.look().distanceToSqr(var0.lastLook()) < 1.0E-24) {
                  break;
               }
            }
         }

         return var5;
      } else {
         return null;
      }
   }
}
