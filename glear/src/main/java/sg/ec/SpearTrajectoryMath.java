package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.Predicate;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class SpearTrajectoryMath {
   private static final double хТ4 = 0.91;
   private static final double хТя = 0.6;
   private static final double хТ5 = 0.91;
   private static final double хТэ = 0.99;
   private static final double хТ2 = 0.91;
   private static final double хТ6 = 0.08;
   private static final double хТ8 = 0.98;
   private static final double хТю = 0.91;
   private static final double хТм = 0.5;
   private static final double хТь = 32.0;
   private static final double хТи = 0.8;
   private static final double хТе = 1.0E-6;
   private static final double хТМ = 1.0E-6;
   private static final double хТч = 2.0;
   private static final double хТп = 0.5;
   private static final double хТЫ = 2.2;
   private static final double хТ诶 = 0.35;
   private static final double хТБ = 2.0;
   private static final double хТ西 = 88.0;
   private static final double хТК = 88.0;
   private static final double хТ弟 = 3.0;
   private static final double хТО = 40.0;
   private static final double хТВ = 2.0;
   private static final double хТЬ = 6.0;
   private static final double хТУ = 1.0E-8;
   private static final double хТб = 40.0;
   private static final double хТС = 0.1;
   private static final double хТд = 0.1;

   public static double л(double var0, double var2, double var4) {
      return Math.max(0.0, Math.min(40.0, var0) - Math.min(var2, var4)) * 2.0;
   }

   public static boolean г(ClientLevel var0, LocalPlayer var1, AABB var2, Vec3 var3) {
      return Н(var2, var3, var2x -> var0.noCollision(var1, var2x));
   }

   public static double 衣(double var0, double var2) {
      return Math.min(88.0, var2 + var0 * 3.0);
   }

   public static double Н(Vec3 var0, EntityMovementPredictor.Prediction var1) {
      if (var1.bps() < 6.0) {
         return 0.0;
      } else {
         double var2 = var0.length() * var1.velocity().length();
         if (var2 < 1.0E-8) {
            return 0.0;
         } else {
            double var4 = Math.abs(var0.dot(var1.velocity())) / var2;
            return (1.0 - var4) * 40.0;
         }
      }
   }

   public static boolean Н(Vec3 var0, Vec3 var1, AABB var2, double var3, double var5) {
      Vec3 var7 = var0.add(var1.scale(var3));
      return var2.contains(var7) || var2.clip(var7, var0.add(var1.scale(var5))).isPresent();
   }

   public static double 西(double var0) {
      return Math.min(32.0, var0 * 0.8);
   }

   public static double Н(EntityMovementPredictor.Prediction var0, Vec3 var1, Vec3 var2, Vec3 var3, Vec3 var4, double var5, double var7) {
      Vec3 var9 = var1.add(var2);
      Vec3 var10 = var9.add(var3);
      double var11 = var7 + Math.max(0.0, var2.dot(var4));
      double var13 = var7 + Math.max(0.0, var3.dot(var4));
      return var0.chance(var9xx -> Н(var9, var4, var9xx.first().inflate(0.1), var5, var11) || Н(var10, var4, var9xx.second().inflate(0.1), var5, var13));
   }

   public static Vec3 Н(LocalPlayer var0, Vec3 var1) {
      if (var0.getAbilities().flying) {
         return new Vec3(var1.x * 0.91, var1.y * 0.6, var1.z * 0.91);
      } else {
         return var0.isFallFlying() ? var1.scale(0.99) : new Vec3(var1.x * 0.91, (var1.y - 0.08) * 0.98, var1.z * 0.91);
      }
   }

   public static boolean Н(Vec3 var0, Vec3 var1, Vec3 var2, double var3) {
      double var5 = var0.dot(var1);
      double var7 = var0.subtract(var2).dot(var1);
      double var9 = 西(var3);
      return Double.isFinite(var5) && Double.isFinite(var7) && var5 + 1.0E-6 >= var9 && var7 + 1.0E-6 >= var9;
   }

   public static boolean Н(Vec3 var0, AABB var1, Vec3 var2, double var3, double var5) {
      double var7 = Math.max(0.0, Math.max(var1.minX - var0.x, var0.x - var1.maxX));
      double var9 = Math.max(0.0, Math.max(var1.minY - var0.y, var0.y - var1.maxY));
      double var11 = Math.max(0.0, Math.max(var1.minZ - var0.z, var0.z - var1.maxZ));
      double var13 = Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
      return var13 > var3 + var5 + var2.length() * 2.0 + 0.5;
   }

   private SpearTrajectoryMath() {
   }

   public static double Н(double var0, double var2, double var4, double var6) {
      double var8 = var4 + 1.0 + (西(var0) + var2) * 2.2;
      double var10 = var4 + 0.35 + Math.max(0.0, var0 - var2) * 2.0;
      return Math.min(88.0, Math.max(var6 + 1.0, Math.min(var8, var10)));
   }

   public static boolean Н(AABB var0, Vec3 var1, Predicate<AABB> var2) {
      double var3 = Math.max(Math.abs(var1.x), Math.max(Math.abs(var1.y), Math.abs(var1.z)));
      int var5 = Math.max(1, (int)Math.ceil(var3 / 0.5));
      Vec3 var6 = var1.scale(1.0 / (double)var5);

      for (int var7 = 0; var7 < var5; var7++) {
         if (!var2.test(var0.move(var6.scale((double)var7)).expandTowards(var6))) {
            return false;
         }
      }

      return true;
   }
}
