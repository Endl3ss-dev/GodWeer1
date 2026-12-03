package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class SpearInterceptSolver {
   public static final double аш = 6.0;
   private static final double ац = 0.0;
   private static final double сЕ = 0.0;
   private static final double ЕыЬ = 6.0;
   private static final double ЕыУ = 1.0E-8;
   private static final double Еыб = -1.0;
   private static final double ЕыС = 1.0E-8;
   private static final double Еыд = 0.95;
   private static final double ЕыИ = 1.5;
   private static final double Еы9 = 0.7;
   private static final double Еык = 0.35;
   private static final double Еы3 = 2.0;
   private static final double Еы衣 = 2.0;
   private static final double ЕыХ = 0.1;
   private static final double Еы1 = 32.0;
   private static final double Еын = 0.5;
   private static final double Еы_ = 0.35;
   private static final double Еы0 = 1.0E-8;
   private static final double Еыу = 0.1;
   private static final double ЕыI = 1.0E-6;
   private static final double Еыы = 0.1;
   private static final double Еыш = 0.1;
   private static final double Еыц = 1.0E-8;
   private static final double ЕшЕ = 0.4;
   private static final double ЕшЗ = 0.03;
   private static final double ЕшН = 1.0E-4;
   private static final double ЕшЩ = 0.5;
   private static final double Еша = 1.0E-4;
   private static final double Ешс = 96.0;
   private static final double Ешх = 1.0E-8;
   private static final double Еш必 = 0.1;

   private static SpearInterceptSolver.InterceptMotion н(
      Vec3 var0,
      EntityMovementPredictor.Prediction var1,
      double var2,
      double var4,
      double var6,
      double var8,
      Predicate<Vec3> var10,
      Predicate<SpearInterceptSolver.InterceptMotion> var11,
      Vec3 var12
   ) {
      SpearInterceptSolver.InterceptMotion var13 = н(var0, var1, var2, var4, var6, var8, 2, var12);
      if (var13 != null
         && н(var0, var1, var13.motion())
         && SpearTrajectoryMath.Н(var13.motion(), var13.look(), var1.velocity(), var6)
         && var11.test(var13)
         && var10.test(var13.motion().scale(2.0))) {
         Vec3 sx = var0.add(var13.motion().scale(2.0));
         Vec3 sxx = var1.at(2).getCenter().subtract(sx).normalize();
         return var13.motion().dot(sxx) > 0.0 && SpearTrajectoryMath.Н(sx, sxx, var1.at(2).inflate(0.1), var2, var4 + Math.max(0.0, var13.motion().dot(sxx)))
            ? var13
            : null;
      } else {
         return null;
      }
   }

   private static List<Vec3> н(Vec3 var0, EntityMovementPredictor.Prediction var1, double var2, double var4) {
      if (!(var1.bps() < 6.0) && !(var1.velocity().lengthSqr() < 1.0E-8)) {
         Vec3 var6 = var1.velocity().normalize();
         Vec3 var7 = var1.at(1).getCenter();
         double var8 = н(var1, var2, var4);
         Vec3 var10 = var6.scale(-1.0);
         boolean var11 = var0.distanceToSqr(var7.add(var10.scale(var8))) <= var0.distanceToSqr(var7.add(var6.scale(var8)));
         return var11 ? List.of(var10, var6) : List.of(var6, var10);
      } else {
         return List.of();
      }
   }

   private SpearInterceptSolver() {
   }

   public static SpearInterceptSolver.InterceptMotion method_33(
      Vec3 var0,
      EntityMovementPredictor.Prediction var1,
      double var2,
      double var4,
      double var6,
      double var8,
      Predicate<Vec3> var10,
      Predicate<SpearInterceptSolver.InterceptMotion> var11
   ) {
      if (Double.isFinite(var6) && !(var6 <= 0.0)) {
         AABB var12 = var1.at(1).inflate(0.1);
         Vec3 var13 = var12.getCenter();
         Vec3 var14 = new Vec3(var13.x, var12.minY - 0.1 + var8, var13.z);
         Vec3 var15 = var14.subtract(var0);
         if (var15.lengthSqr() < 1.0E-8) {
            return null;
         } else {
            Vec3 var16 = var15.normalize();
            double var17 = Math.min(var6, Math.max(0.0, var16.dot(var13.subtract(var0))));
            AABB var19 = var1.at(1).inflate(0.4);
            if (var19.contains(var0)) {
               return null;
            } else {
               Optional<Vec3> var20 = var19.clip(var0, var0.add(var16.scale(var17 + 1.0)));
               if (var20.isPresent()) {
                  var17 = Math.min(var17, var0.distanceTo(var20.get()) - 0.03);
               }

               if (var17 < 1.0E-4) {
                  return null;
               } else {
                  if (!var10.test(var16.scale(var17))) {
                     double var21 = 0.0;
                     double var23 = var17;

                     for (int var25 = 0; var25 < 12; var25++) {
                        double var26 = (var21 + var23) * 0.5;
                        if (var10.test(var16.scale(var26))) {
                           var21 = var26;
                        } else {
                           var23 = var26;
                        }
                     }

                     var17 = var21;
                  }

                  if (var17 < 1.0E-4) {
                     return null;
                  } else {
                     for (int var29 = 96; var29 > 0; var29--) {
                        Vec3 var22 = var16.scale(var17 * (double)var29 / 96.0);
                        Vec3 var30 = var0.add(var22);
                        Vec3 var24 = var13.subtract(var30);
                        if (!(var24.lengthSqr() < 1.0E-8)) {
                           Vec3 var31 = var24.normalize();
                           double var32 = var4 + Math.max(0.0, var22.dot(var31));
                           if (н(var0, var1, var22)
                              && SpearTrajectoryMath.Н(var0, var31, var1.box().inflate(0.1), var2, var4)
                              && SpearTrajectoryMath.Н(var30, var31, var12, var2, var32)) {
                              SpearInterceptSolver.InterceptMotion var28 = new SpearInterceptSolver.InterceptMotion(var22, var31);
                              if (var11.test(var28)) {
                                 return var28;
                              }
                           }
                        }
                     }

                     return null;
                  }
               }
            }
         }
      } else {
         return null;
      }
   }

   public static SpearInterceptSolver.InterceptMotion н(
      Vec3 var0, EntityMovementPredictor.Prediction var1, double var2, double var4, double var6, double var8, int var10, Vec3 var11
   ) {
      var10 = Math.max(1, Math.min(2, var10));
      AABB var12 = var1.at(var10);
      Vec3 var13 = var12.getCenter();
      Vec3 var14;
      if (var11 != null) {
         var14 = var13.add(var11.scale(н(var1, var2, var4)));
      } else {
         Vec3 var15 = new Vec3(var13.x - var0.x, 0.0, var13.z - var0.z).normalize();
         if (var15.lengthSqr() < 0.5) {
            var15 = new Vec3(0.0, 0.0, 1.0);
         }

         double var16 = var2 + 0.35;
         var14 = new Vec3(var13.x - var15.x * var16, var12.minY + var8, var13.z - var15.z * var16);
      }

      Vec3 var22 = var14.subtract(var0).scale(1.0 / (double)var10);
      if (var22.length() > var6) {
         var22 = var22.normalize().scale(var6);
      }

      if (var22.lengthSqr() < 1.0E-8) {
         return null;
      } else {
         Vec3 var23 = var0.add(var22);
         AABB var17 = var1.at(1).inflate(0.1);
         Vec3 var18 = var17.getCenter().subtract(var23).normalize();
         double var19 = var4 + Math.max(0.0, var22.dot(var18));
         return !SpearTrajectoryMath.Н(var23, var18, var17, var2, var19) ? null : new SpearInterceptSolver.InterceptMotion(var22, var18);
      }
   }

   private static boolean н(Vec3 var0, EntityMovementPredictor.Prediction var1, Vec3 var2) {
      return var2.dot(var1.at(1).getCenter().subtract(var0)) > 1.0E-6;
   }

   public static SpearInterceptSolver.InterceptMotion н(
      Vec3 var0, EntityMovementPredictor.Prediction var1, double var2, double var4, double var6, double var8, int var10
   ) {
      return н(var0, var1, var2, var4, var6, var8, var10, null);
   }

   private static SpearInterceptSolver.InterceptMotion method_33(
      Vec3 var0,
      EntityMovementPredictor.Prediction var1,
      double var2,
      double var4,
      double var6,
      double var8,
      Predicate<Vec3> var10,
      Predicate<SpearInterceptSolver.InterceptMotion> var11,
      Vec3 var12
   ) {
      SpearInterceptSolver.InterceptMotion var13 = н(var0, var1, var2, var4, var6, var8, 1, var12);
      if (var13 == null) {
         return null;
      } else {
         double var14 = Math.min(var6, var13.motion().length());

         for (int var16 = 32; var16 > 0; var16--) {
            SpearInterceptSolver.InterceptMotion var17 = var16 == 32 ? var13 : н(var0, var1, var2, var4, var14 * (double)var16 / 32.0, var8, 1, var12);
            if (var17 != null && н(var0, var1, var17.motion()) && var11.test(var17) && var10.test(var17.motion())) {
               return var17;
            }
         }

         return null;
      }
   }

   public static SpearInterceptSolver.InterceptMotion н(
      Vec3 var0,
      EntityMovementPredictor.Prediction var1,
      double var2,
      double var4,
      double var6,
      double var8,
      Predicate<Vec3> var10,
      Predicate<SpearInterceptSolver.InterceptMotion> var11
   ) {
      List<Vec3> var12 = н(var0, var1, var2, var4);

      for (Vec3 var14 : var12) {
         SpearInterceptSolver.InterceptMotion var15 = н(var0, var1, var2, var4, var6, var8, var10, var11, var14);
         if (var15 != null) {
            return var15;
         }
      }

      if (var12.isEmpty() || н(var0, var1)) {
         SpearInterceptSolver.InterceptMotion var16 = method_33(var0, var1, var2, var4, var6, var8, var10, var11);
         if (var16 != null) {
            return var16;
         }
      }

      for (Vec3 var19 : var12) {
         SpearInterceptSolver.InterceptMotion var20 = method_33(var0, var1, var2, var4, var6, var8, var10, var11, var19);
         if (var20 != null) {
            return var20;
         }
      }

      if (var12.isEmpty()) {
         return method_33(var0, var1, var2, var4, var6, var8, var10, var11, null);
      } else {
         SpearInterceptSolver.InterceptMotion var18 = н(var0, var1, var2, var4, var6, var8, var10, var11, null);
         return var18 != null ? var18 : method_33(var0, var1, var2, var4, var6, var8, var10, var11, null);
      }
   }

   private static boolean н(Vec3 var0, EntityMovementPredictor.Prediction var1) {
      Vec3 var2 = var1.at(1).getCenter().subtract(var0);
      double var3 = var2.length() * var1.velocity().length();
      return var3 > 1.0E-8 && Math.abs(var2.dot(var1.velocity())) / var3 >= 0.95;
   }

   public static double н(EntityMovementPredictor.Prediction var0, double var1, double var3) {
      double var5 = Math.clamp(var0.velocity().length() * 1.5, 0.0, Math.max(0.0, var3 - var1 - 0.7));
      return var1 + 0.35 + var5;
   }

   public static record InterceptMotion(Vec3 motion, Vec3 look) {
   }
}
