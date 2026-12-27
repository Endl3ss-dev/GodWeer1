package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import sg.mx.LivingEntityAccessor;

public final class ElytraBoostPredictor {
   private static final double а9 = 1.7;
   private static final double ак = 0.0;
   private static final double а3 = 0.0;
   private static final double а衣 = 0.0;
   private static final double аХ = 0.0;
   private final TickPositionCache tickPositionCache = new TickPositionCache();
   private Player А;
   private Vec3 ЕЧ;
   private static final double ххе = 0.01;
   private static final double ххМ = 0.1;
   private static final double ххч = 1.5;
   private static final double ххп = 0.5;
   private static final double ххЫ = 0.1;
   private static final double хх诶 = 1.5;
   private static final double ххБ = 0.5;
   private static final double хх西 = 0.1;
   private static final double ххК = 1.5;
   private static final double хх弟 = 0.5;
   private static final double ххО = 1.0E-10;
   private static final double ххВ = 1.0E-10;
   private static final double ххЬ = 0.01;
   private static final float ххУ = (float) (Math.PI / 180.0);
   private static final double ххб = -1.0;
   private static final double ххС = 0.75;
   private static final double ххд = 1.0E-10;
   private static final double ххИ = 4.0;
   private static final double хх9 = 4.0;
   private static final double ххк = 4.0;
   private static final double хх3 = 4.0;
   private static final double хх衣 = 0.9999999999;
   private static final double ххХ = 0.01;
   private static final double хх1 = -1.7;
   private static final double ххн = 1.7;
   private static final double хх_ = -0.05;
   private static final double хх0 = -0.05;
   private static final double хху = 0.003;
   private static final double ххI = 1.7;
   private static final double ххы = 1.7;
   private static final double ххш = 0.05;
   private static final double ххц = 0.05;
   private static final double х必Е = 0.003;
   private static final double х必З = 1.0E-10;
   private static final double х必Н = -1.0;
   private static final double х必Щ = -1.0;
   private static final double х必а = 1.0E-10;
   private static final float х必с = (float) (Math.PI / 180.0);
   private static final double х必х = -1.0;
   private static final double х必必 = 0.75;
   private static final double х必П = -0.1;
   private static final double х必ф = 0.04;
   private static final double х必л = 3.2;
   private static final double х必Д = 0.1;
   private static final double х必Ш = 0.1;
   private static final double х必Р = 0.99F;
   private static final double х必з = 0.98F;
   private static final double х必р = 0.99F;

   private static boolean и(double[] var0, double var1, double var3, double var5, double var7) {
      if (!(Math.abs(var1) < 1.0E-10)) {
         double var9 = (var5 - var3) / var1;
         double var11 = (var7 - var3) / var1;
         var0[0] = Math.max(var0[0], Math.min(var9, var11));
         var0[1] = Math.min(var0[1], Math.max(var9, var11));
         return var0[0] <= var0[1];
      } else {
         return var3 >= var5 && var3 <= var7;
      }
   }

   static Vec3 method_36(Vec3 var0, Vec3 var1) {
      if (У(var0) && У(var1)) {
         Vec3 var2 = var1.add(
            var0.x * 0.1 + (var0.x * 1.5 - var1.x) * 0.5, var0.y * 0.1 + (var0.y * 1.5 - var1.y) * 0.5, var0.z * 0.1 + (var0.z * 1.5 - var1.z) * 0.5
         );
         return var2.lengthSqr() >= var1.lengthSqr() ? var2 : var1;
      } else {
         return null;
      }
   }

   static Vec3 method_438__Vec3_1tpvibv(Vec3 var0, Vec3 var1, Vec3 var2, float var3, double var4, boolean var6) {
      if (У(var0) && У(var1) && У(var2) && Float.isFinite(var3) && Double.isFinite(var4) && !(var4 < 0.0) && !(var0.lengthSqr() < 1.0E-10)) {
         var0 = var0.normalize();
         var1 = var1.lengthSqr() < 1.0E-10 ? var0 : var1.normalize();
         ElytraBoostPredictor.VelocityInterval var7 = method_438__cZxXlsxxIbcygoWc_RhxgYR0rI7UyfFgQ_szg13d(var0, var1, var2, var3, var4, var6);
         double var8 = var6 && var0.y <= 0.0 ? Math.min(var4, 0.01) : var4;
         double var10 = (double)(var3 * (float) (Math.PI / 180.0));
         double var12 = Math.cos(var10);
         double var14 = var8 * (-1.0 + var12 * var12 * 0.75);
         double var16 = var0.y > 1.0E-10 ? Math.clamp(-var14 / var0.y, 0.0, 4.0) : 4.0;
         double var18 = и(var0, var3, var8, var7, 0.0, var16);
         if (var16 < 4.0) {
            var18 = Math.max(var18, и(var0, var3, var8, var7, var16, 4.0));
         }

         return var18 > 0.0 ? var0.scale(var18 * 0.9999999999) : null;
      } else {
         return null;
      }
   }

   private static double и(Vec3 var0, float var1, double var2, ElytraBoostPredictor.VelocityInterval var4, double var5, double var7) {
      if (var7 - var5 < 1.0E-10) {
         return -1.0;
      } else {
         Vec3 var9 = и(var0.scale(var5), var0, var1, var2);
         Vec3 var10 = и(var0.scale(var7), var0, var1, var2);
         Vec3 var11 = var10.subtract(var9).scale(1.0 / (var7 - var5));
         Vec3 var12 = var9.subtract(var11.scale(var5));
         double[] var13 = new double[]{var5, var7};
         return и(var13, var11.x, var12.x, var4.min.x, var4.max.x)
               && и(var13, var11.y, var12.y, var4.min.y, var4.max.y)
               && и(var13, var11.z, var12.z, var4.min.z, var4.max.z)
            ? var13[1]
            : -1.0;
      }
   }

   private static boolean У(Vec3 var0) {
      return var0 != null && Double.isFinite(var0.x) && Double.isFinite(var0.y) && Double.isFinite(var0.z);
   }

   private static double Ъ(double var0, double var2) {
      return Math.max(-1.7, 1.7 * (Math.min(-0.05, var0) + Math.min(-0.05, var2))) + 0.003;
   }

   static ElytraBoostPredictor.VelocityInterval method_438__cZxXlsxxIbcygoWc_RhxgYR0rI7UyfFgQ_szg13d(
      Vec3 var0, Vec3 var1, Vec3 var2, float var3, double var4, boolean var6
   ) {
      ElytraBoostPredictor.VelocityInterval var7 = и(var0, var1);
      double var8 = var6 && var2.y <= 0.0 ? Math.min(var4, 0.01) : var4;
      Vec3 var10 = и(var2, var0, var3, var8);
      return new ElytraBoostPredictor.VelocityInterval(
         var10.add(Math.min(0.0, var7.min.x - var2.x), Math.min(0.0, var7.min.y - var2.y), Math.min(0.0, var7.min.z - var2.z)),
         var10.add(Math.max(0.0, var7.max.x - var2.x), Math.max(0.0, var7.max.y - var2.y), Math.max(0.0, var7.max.z - var2.z))
      );
   }

   static Vec3 и(Vec3 var0, Vec3 var1, float var2, double var3) {
      float var5 = var2 * (float) (Math.PI / 180.0);
      double var6 = Math.hypot(var1.x, var1.z);
      double var8 = Math.hypot(var0.x, var0.z);
      double var10 = Math.cos((double)var5);
      double var12 = var10 * var10;
      var0 = var0.add(0.0, var3 * (-1.0 + var12 * 0.75), 0.0);
      if (var0.y < 0.0 && var6 > 0.0) {
         double var14 = var0.y * -0.1 * var12;
         var0 = var0.add(var1.x * var14 / var6, var14, var1.z * var14 / var6);
      }

      if (var5 < 0.0F && var6 > 0.0) {
         double var17 = var8 * (double)(-Mth.sin((double)var5)) * 0.04;
         var0 = var0.add(-var1.x * var17 / var6, var17 * 3.2, -var1.z * var17 / var6);
      }

      if (var6 > 0.0) {
         var0 = var0.add((var1.x / var6 * var8 - var0.x) * 0.1, 0.0, (var1.z / var6 * var8 - var0.z) * 0.1);
      }

      return var0.multiply(0.99F, 0.98F, 0.99F);
   }

   public void и(FireworkBoostEvent var1, Player var2) {
      if (var2.isFallFlying()) {
         Vec3 var3 = this.tickPositionCache.get(var2, var2.tickCount);
         if (var3 == null) {
            var1.setReplacementVelocity(method_36(var1.getLookVector(), var1.getCurrentVelocity()));
         } else {
            Vec3 var4 = и(var2, var1.getLookVector(), var3);
            if (var4 != null) {
               var1.setReplacementVelocity(var4);
               this.tickPositionCache.storeCurrent(var2, var2.tickCount, var3);
            } else {
               var1.setReplacementVelocity(method_36(var1.getLookVector(), var1.getCurrentVelocity()));
            }
         }
      }
   }

   public void и(GlidingVelocityEvent var1, Player var2) {
      Vec3 var3 = this.tickPositionCache.getPrevious(var2, var2.tickCount);
      if (var3 != null && var2.isFallFlying()) {
         Vec3 var4 = var2.getLookAngle();
         Vec3 var5 = и(var2, var4, var3);
         if (var5 != null) {
            double var6 = var5.y <= 0.0 && var2.hasEffect(MobEffects.SLOW_FALLING)
               ? Math.min(((LivingEntityAccessor)var2).dimasik$getEffectiveGravity(), 0.01)
               : ((LivingEntityAccessor)var2).dimasik$getEffectiveGravity();
            var1.setVelocity(и(var5, var4.normalize(), var2.getXRot(), var6));
         }
      }
   }

   private static double Ц(double var0, double var2) {
      return Math.min(1.7, 1.7 * (Math.max(0.05, var0) + Math.max(0.05, var2))) - 0.003;
   }

   private static Vec3 и(Player var0, Vec3 var1, Vec3 var2) {
      Vec3 var3 = var1;
      if (var0 instanceof LocalPlayer var4 && var4.connection != null) {
         ObservedMovementPackets.Snapshot var5 = ObservedMovementPackets.ш(
            var4.connection.getConnection(), var0.getX(), var0.getY(), var0.getZ(), var0.getYRot(), var0.getXRot(), var0.onGround(), var0.horizontalCollision
         );
         ObservedMovementPackets.Observation var6 = ObservedMovementPackets.ш(var5);
         if (var6.usableRotation()) {
            var3 = Vec3.directionFromRotation(var6.pitch(), var6.yaw());
         }
      }

      return method_438__Vec3_1tpvibv(
         var1, var3, var2, var0.getXRot(), ((LivingEntityAccessor)var0).dimasik$getEffectiveGravity(), var0.hasEffect(MobEffects.SLOW_FALLING)
      );
   }

   public void ьЙ() {
      this.tickPositionCache.clear();
      this.А = null;
      this.ЕЧ = null;
   }

   public void Ж(Player var1) {
      this.А = var1;
      this.ЕЧ = var1.position();
   }

   public void и(Player var1, PlayerSyncEvent.Post var2) {
      if (var1 == this.А && this.ЕЧ != null && var2.isConnectionOpen() && var2.isPositionMatched() && var2.isMovementObserved()) {
         this.tickPositionCache.storeFallback(var1, var1.tickCount, var1.position().subtract(this.ЕЧ));
      }
   }

   static ElytraBoostPredictor.VelocityInterval и(Vec3 var0, Vec3 var1) {
      return new ElytraBoostPredictor.VelocityInterval(
         new Vec3(Ъ(var0.x, var1.x), Ъ(var0.y, var1.y), Ъ(var0.z, var1.z)), new Vec3(Ц(var0.x, var1.x), Ц(var0.y, var1.y), Ц(var0.z, var1.z))
      );
   }

   static record VelocityInterval(Vec3 min, Vec3 max) {
      boolean contains(Vec3 var1) {
         return var1.x >= this.min.x - 1.0E-10
            && var1.x <= this.max.x + 1.0E-10
            && var1.y >= this.min.y - 1.0E-10
            && var1.y <= this.max.y + 1.0E-10
            && var1.z >= this.min.z - 1.0E-10
            && var1.z <= this.max.z + 1.0E-10;
      }
   }
}
