package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public final class MotionObservationFilter {
   public static final double аК = 0.5;
   public static final double а弟 = 0.0;
   public static final double аО = 0.0;
   private static final double аВ = 0.0;
   private static final double аЬ = 0.0;
   private static final double аУ = 0.0;
   private static final double аб = Math.toRadians(12.0);
   private static final double аС = 0.0;
   private int РС = Integer.MIN_VALUE;
   private int Рд = -1;
   private int РИ = -1;
   private int Р9 = -1;
   private Vec3 Еъ;
   private Vec3 ЕЛ = Vec3.ZERO;
   private Vec3 ЕO = Vec3.ZERO;
   private Vec3 ЕТ = Vec3.ZERO;
   private double ад;
   private float РЗ;
   private float РН;
   private float РЩ;
   private float Ра;
   private double аИ = 0.5;
   private boolean 必弟;
   private static final int Щмы = Integer.MIN_VALUE;
   private static final double Щмш = 0.5;
   private static final double Щмц = 256.0;
   private static final double ЩьЕ = 8.0;
   private static final double ЩьЗ = 1.0E-8;
   private static final double ЩьН = 8.0;
   private static final double ЩьЩ = 0.6;
   private static final double Щьа = 0.5;
   private static final double Щьс = 0.4;
   private static final double Щьх = 1.0E-4;
   private static final double Щь必 = 1.0E-8;
   private static final double ЩьП = 1.0E-4;
   private static final double Щьф = 1.0E-4;
   private static final float Щьл = -15.0F;
   private static final float ЩьД = 15.0F;
   private static final float ЩьШ = -10.0F;
   private static final float ЩьР = 10.0F;
   private static final double Щьз = 0.02;
   private static final double Щьр = 0.25;
   private static final double ЩьГ = 1.0E-8;
   private static final int Щьт = Integer.MIN_VALUE;
   private static final double ЩьА = 0.5;
   private static final double Щьг = 0.9;
   private static final double ЩьЖ = 0.75;
   private static final double ЩьЭ = 0.0025000000000000005;
   private static final double ЩьЙ = 0.0025000000000000005;
   private static final double ЩьФ = 12.0;

   public static Vec3 Ъ(Vec3 var0, Vec3 var1, double var2, double var4, int var6) {
      Vec3 var7 = var0;
      Vec3 sx = Vec3.ZERO;

      for (int sxx = 0; sxx < var6; sxx++) {
         var7 = Ъ(var7, var1, var2, var4, sxx, true);
         sx = sx.add(var7);
      }

      return sx;
   }

   private void Ъ(Vec3 var1, int var2) {
      Vec3 var3 = Ъ(this.ЕЛ, this.ЕТ, this.ад, this.аИ, var2);
      double var4 = Math.max(var3.length(), var1.length());
      if (!(var4 < 0.02)) {
         double var6 = Math.clamp(1.0 - var1.distanceTo(var3) / var4, 0.0, 1.0);
         this.аИ = this.аИ + (var6 - this.аИ) * 0.25;
      }
   }

   MotionObservationFilter.Observation ж(int var1, int var2, Vec3 var3, Vec3 var4, float var5, float var6) {
      this.必弟 = false;
      if (var1 != this.РС || this.Еъ == null || var2 < this.Рд || var2 - this.Рд > 10 || var3.distanceToSqr(this.Еъ) > 256.0) {
         this.й西();
         this.РС = var1;
         this.Еъ = var3;
         this.ЕЛ = Ь(var4, 8.0);
         this.РИ = this.Р9 = this.Рд = var2;
         this.РЗ = var5;
         this.РН = var6;
         return this.Ъ(var2);
      } else if (var2 == this.Рд) {
         return this.Ъ(var2);
      } else {
         Vec3 var7 = var3.subtract(this.Еъ);
         if (var7.lengthSqr() > 1.0E-8) {
            int var8 = Math.max(1, var2 - this.РИ);
            this.Ъ(var7, var8);
            Vec3 var9 = Ь(var7.scale(1.0 / (double)var8), 8.0);
            Vec3 var10 = var9.subtract(this.ЕЛ).scale(1.0 / (double)var8);
            this.ЕO = Ь(var10, 0.6);
            this.ЕТ = this.ЕТ.add(this.ЕO.subtract(this.ЕТ).scale(0.5));
            this.ад = this.ад + (method_34(this.ЕЛ, var9) / (double)var8 - this.ад) * 0.4;
            this.ЕЛ = var9;
            this.Еъ = var3;
            this.РИ = var2;
            this.必弟 = true;
         } else {
            this.ЕO = Vec3.ZERO;
            if (var2 - this.РИ >= 3) {
               if (this.ЕЛ.lengthSqr() > 1.0E-4) {
                  this.Ъ(Vec3.ZERO, var2 - this.РИ);
               }

               this.ЕЛ = Vec3.ZERO;
               this.ЕТ = Vec3.ZERO;
               this.ад = 0.0;
            }

            if (this.ЕЛ.lengthSqr() < 1.0E-8) {
               this.РИ = var2;
            }
         }

         float var11 = Mth.wrapDegrees(var5 - this.РЗ);
         float var12 = var6 - this.РН;
         if (!((double)Math.abs(var11) > 1.0E-4) && !((double)Math.abs(var12) > 1.0E-4)) {
            if (var2 - this.Р9 >= 3) {
               this.РЩ = this.Ра = 0.0F;
            }

            if (this.РЩ == 0.0F && this.Ра == 0.0F) {
               this.Р9 = var2;
            }
         } else {
            int var13 = Math.max(1, var2 - this.Р9);
            this.РЩ = Mth.clamp(var11 / (float)var13, -15.0F, 15.0F);
            this.Ра = Mth.clamp(var12 / (float)var13, -10.0F, 10.0F);
            this.РЗ = var5;
            this.РН = var6;
            this.Р9 = var2;
         }

         this.Рд = var2;
         return this.Ъ(var2);
      }
   }

   private MotionObservationFilter.Observation Ъ(int var1) {
      return new MotionObservationFilter.Observation(
         this.Еъ,
         this.ЕЛ,
         this.ЕO,
         this.ЕТ,
         this.ад,
         this.РЩ,
         this.Ра,
         this.ЕЛ.lengthSqr() < 1.0E-8 ? 0 : Math.clamp((long)(var1 - this.РИ), 0, 2),
         this.аИ,
         this.必弟
      );
   }

   public void й西() {
      this.РС = Integer.MIN_VALUE;
      this.Рд = this.РИ = this.Р9 = -1;
      this.Еъ = null;
      this.ЕЛ = this.ЕO = this.ЕТ = Vec3.ZERO;
      this.ад = 0.0;
      this.РЩ = this.Ра = 0.0F;
      this.аИ = 0.5;
      this.必弟 = false;
   }

   private static Vec3 Ь(Vec3 var0, double var1) {
      double var3 = var0.length();
      if (!Double.isFinite(var3)) {
         return Vec3.ZERO;
      } else {
         return var3 > var1 ? var0.scale(var1 / var3) : var0;
      }
   }

   public static Vec3 Ъ(Vec3 var0, Vec3 var1, double var2, double var4, int var6, boolean var7) {
      double var8 = Math.clamp(var4, 0.0, 1.0);
      double var10 = var2 * var8 * Math.pow(0.9, (double)var6);
      double var12 = var8 * Math.pow(0.75, (double)var6);
      double var14 = Math.cos(var10);
      double var16 = Math.sin(var10);
      double var18 = var0.x * var14 - var0.z * var16 + var1.x * var12;
      double var20 = var0.x * var16 + var0.z * var14 + var1.z * var12;
      double var22 = var7 ? var0.y + var1.y * var12 : var0.y;
      return new Vec3(var18, var22, var20);
   }

   private static double method_34(Vec3 var0, Vec3 var1) {
      double var2 = var0.x;
      double var4 = var0.z;
      double var6 = var1.x;
      double var8 = var1.z;
      if (!(var2 * var2 + var4 * var4 < 0.0025000000000000005) && !(var6 * var6 + var8 * var8 < 0.0025000000000000005)) {
         double var10 = Math.atan2(var2 * var8 - var4 * var6, var2 * var6 + var4 * var8);
         return Math.clamp(var10, -аб, аб);
      } else {
         return 0.0;
      }
   }

   public static record Observation(
      Vec3 position, Vec3 velocity, Vec3 acceleration, Vec3 drift, double turnRate, float yawRate, float pitchRate, int age, double confidence, boolean moved
   ) {
   }
}
