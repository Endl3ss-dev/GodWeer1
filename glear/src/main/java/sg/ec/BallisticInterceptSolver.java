package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Optional;
import java.util.function.DoubleFunction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class BallisticInterceptSolver {
   public static final int ЕС = 64;
   public static final double б = 0.0;
   public static final double С = 0.0;
   public static final double д = 0.0;
   private static final double ЗоШ = 0.05;
   private static final double ЗоР = 0.3;
   private static final double Зоз = 0.5;
   private static final double Зор = 0.72;
   private static final double ЗоГ = 0.28;
   private static final double Зот = 0.025;
   private static final double ЗоА = 0.25;
   private static final double Зог = 64.0;
   private static final double ЗоЖ = 0.5;
   private static final double ЗоЭ = 0.5;
   private static final double ЗоЙ = 0.01;
   private static final double ЗоФ = 0.25;
   private static final double ЗоЮ = 0.6F;
   private static final double Зоъ = 0.99F;
   private static final double ЗоЛ = 1.0E-10;
   private static final double ЗоO = 0.6F;
   private static final double ЗоТ = 0.99F;
   private static final double ЗоЧ = 0.05;
   private static final double Зов = 64.0;
   private static final double Зож = 1.0E-9;
   private static final double Зощ = 1.0E-5;
   private static final double Зо7 = 1.0E-5;
   private static final double Зоl = 0.6F;
   private static final double Зоо = 0.99F;
   private static final double ЗоЪ = -0.05;
   private static final double Зой = 0.5;
   private static final double ЗоЯ = 0.5;

   public BallisticInterceptSolver.AimSolution В(Vec3 var1, Vec3 var2, double var3, DoubleFunction<AABB> var5, BallisticInterceptSolver.CollisionWorld var6) {
      if (Double.isFinite(var3) && !(var3 < 0.3) && В(var1) && В(var2)) {
         for (double var10 : new double[]{0.5, 0.72, 0.28}) {
            double sx = 0.025;
            double sxx = this.В(var1, var2, var3, var5, var6, sx, var10);

            for (double sxxx = 0.25; sxxx <= 64.0; sxxx += 0.25) {
               double sxxxx = this.В(var1, var2, var3, var5, var6, sxxx, var10);
               if (Double.isFinite(sxx) && Double.isFinite(sxxxx) && (sxx <= 0.0 && sxxxx >= 0.0 || sxx >= 0.0 && sxxxx <= 0.0)) {
                  double sxxxxx = sx;
                  double sxxxxxx = sxxx;
                  boolean sxxxxxxx = sxx >= 0.0;

                  for (int sxxxxxxxx = 0; sxxxxxxxx < 22; sxxxxxxxx++) {
                     double sxxxxxxxxx = (sxxxxx + sxxxxxx) * 0.5;
                     double sxxxxxxxxxx = this.В(var1, var2, var3, var5, var6, sxxxxxxxxx, var10);
                     if (sxxxxxxxxxx >= 0.0 == sxxxxxxx) {
                        sxxxxx = sxxxxxxxxx;
                     } else {
                        sxxxxxx = sxxxxxxxxx;
                     }
                  }

                  double sxxxxxxxxx = (sxxxxx + sxxxxxx) * 0.5;
                  Vec3 sxxxxxxxxxx = В(var5.apply(sxxxxxxxxx), var10);
                  Vec3 sxxxxxxxxxxx = this.method_412__Vec3_1tpvibv(var1, sxxxxxxxxxx, sxxxxxxxxx, var6).subtract(var2);
                  if (Math.abs(sxxxxxxxxxxx.length() - var3) < 0.01) {
                     Vec3 sxxxxxxxxxxxx = sxxxxxxxxxxx.normalize();
                     float sxxxxxxxxxxxxx = (float)Math.toDegrees(Math.atan2(-sxxxxxxxxxxxx.x, sxxxxxxxxxxxx.z));
                     float sxxxxxxxxxxxxxx = (float)(-Math.toDegrees(Math.atan2(sxxxxxxxxxxxx.y, sxxxxxxxxxxxx.horizontalDistance())));
                     BallisticInterceptSolver.AimSolution sxxxxxxxxxxxxxxx = new BallisticInterceptSolver.AimSolution(
                        sxxxxxxxxxxxxx, sxxxxxxxxxxxxxx, sxxxxxxxxxx, sxxxxxxxxx
                     );
                     if (this.В(var1, sxxxxxxxxxxxxxxx.direction().scale(var3).add(var2), var5, var6, sxxxxxxxxx + 1.0)) {
                        return sxxxxxxxxxxxxxxx;
                     }
                  }
               }

               sx = sxxx;
               sxx = sxxxx;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private double В(Vec3 var1, Vec3 var2, double var3, DoubleFunction<AABB> var5, BallisticInterceptSolver.CollisionWorld var6, double var7, double var9) {
      return this.method_412__Vec3_1tpvibv(var1, В(var5.apply(var7), var9), var7, var6).subtract(var2).length() - var3;
   }

   public boolean В(Vec3 var1, Vec3 var2, DoubleFunction<AABB> var3, BallisticInterceptSolver.CollisionWorld var4, double var5) {
      Vec3 var7 = var1;

      for (int var8 = 0; (double)var8 < Math.min(64.0, Math.ceil(var5)); var8++) {
         Vec3 var9 = var7.add(var2);
         AABB var10 = var3.apply((double)var8);
         AABB var11 = var3.apply((double)(var8 + 1));
         Vec3 var12 = var11.getCenter().subtract(var10.getCenter());
         Vec3 var13 = var9.subtract(var12);
         Optional var14 = var10.clip(var7, var13);
         if (var10.contains(var7)) {
            return true;
         }

         if (var14.isPresent()) {
            double var15 = var7.distanceTo(var13);
            double var17 = var15 < 1.0E-9 ? 0.0 : var7.distanceTo((Vec3)var14.get()) / var15;
            Vec3 var19 = var7.add(var2.scale(var17));
            return var4.с(var7, var19) + 1.0E-5 >= var7.distanceTo(var19);
         }

         if (var4.с(var7, var9) < var7.distanceTo(var9) - 1.0E-5) {
            return false;
         }

         var2 = var2.scale(var4.т(var7) ? 0.6F : 0.99F).add(0.0, -0.05, 0.0);
         var7 = var9;
      }

      return false;
   }

   private static boolean В(Vec3 var0) {
      return Double.isFinite(var0.lengthSqr());
   }

   private BallisticInterceptSolver.FlightSample method_412__C_0zzPf98yVQfZ15cU_jr5X8HqcSnqqiwem_1bqg3w3(
      Vec3 var1, Vec3 var2, double var3, BallisticInterceptSolver.CollisionWorld var5
   ) {
      Vec3 var6 = var1;
      double var7 = 0.0;
      double var9 = 0.0;
      double var11 = 1.0;
      double var13 = 0.0;

      for (int var15 = 0; (double)var15 < Math.ceil(var3); var15++) {
         double var16 = Math.min(1.0, var3 - (double)var15);
         double var18 = var5.т(var6) ? 0.6F : 0.99F;
         var7 += var11 * var16;
         var9 += var13 * var16;
         var6 = new Vec3(var1.x + var2.x * var7, var1.y + var2.y * var7 - var9, var1.z + var2.z * var7);
         var11 *= var18;
         var13 = var13 * var18 + 0.05;
      }

      return new BallisticInterceptSolver.FlightSample(var7, var9);
   }

   public static BallisticInterceptSolver.FlightSample В(double var0, double var2) {
      int var4 = (int)Math.floor(var0);
      double var5 = var0 - (double)var4;
      double var7 = Math.pow(var2, (double)var4);
      double var9 = (1.0 - var7) / (1.0 - var2);
      return new BallisticInterceptSolver.FlightSample(var9 + var5 * var7, 0.05 / (1.0 - var2) * ((double)var4 - var9 + var5 * (1.0 - var7)));
   }

   private Vec3 method_412__Vec3_1tpvibv(Vec3 var1, Vec3 var2, double var3, BallisticInterceptSolver.CollisionWorld var5) {
      BallisticInterceptSolver.FlightSample var6 = В(var3, var5.т(var1) ? 0.6F : 0.99F);
      Vec3 var7 = var2.subtract(var1).add(0.0, var6.drop(), 0.0).scale(1.0 / var6.distance());

      for (int var8 = 0; var8 < 4; var8++) {
         BallisticInterceptSolver.FlightSample var9 = this.method_412__C_0zzPf98yVQfZ15cU_jr5X8HqcSnqqiwem_1bqg3w3(var1, var7, var3, var5);
         Vec3 var10 = var2.subtract(var1).add(0.0, var9.drop(), 0.0).scale(1.0 / var9.distance());
         if (var10.distanceToSqr(var7) < 1.0E-10) {
            return var10;
         }

         var7 = var10;
      }

      return var7;
   }

   private static Vec3 В(AABB var0, double var1) {
      return new Vec3((var0.minX + var0.maxX) * 0.5, var0.minY + var0.getYsize() * var1, (var0.minZ + var0.maxZ) * 0.5);
   }

   public static record AimSolution(float yaw, float pitch, Vec3 targetPosition, double flightTicks) {
      public Vec3 direction() {
         return Vec3.directionFromRotation(this.pitch, this.yaw);
      }
   }

   public interface CollisionWorld {
      double с(Vec3 var1, Vec3 var2);

      boolean т(Vec3 var1);
   }

   public static record FlightSample(double distance, double drop) {
   }
}
