package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.item.component.KineticWeapon.Condition;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class SpearApproachPlanner {
   private final ArrayDeque<Vec3> field_445__ArrayDeque_tt8jl3 = new ArrayDeque<>();
   private ClientLevel ф;
   private LivingEntity field_445__LivingEntity_2zo57r;
   private Vec3 O = Vec3.ZERO;
   private int Щк = -1073741824;
   private boolean Зк;
   private static final int НнА = -1073741824;
   private static final int Ннг = -1073741824;
   private static final double НнЖ = 0.2;
   private static final double НнЭ = 1.0E-6;
   private static final double НнЙ = 20.0;
   private static final double НнФ = 20.0;
   private static final double НнЮ = 20.0;
   private static final double Ннъ = 20.0;
   private static final double НнЛ = 20.0;
   private static final double НнO = 20.0;

   SpearApproachPlanner.ApproachResult К(
      LocalPlayer var1,
      LivingEntity var2,
      EntityMovementPredictor.Prediction var3,
      AttackRange var4,
      double var5,
      double var7,
      KineticWeapon var9,
      double var10
   ) {
      ClientLevel var12 = (ClientLevel)var1.level();
      Vec3 var13 = var1.position();
      if (К(var1, var3, var4, var5, var9, 0) != null) {
         this.field_445__ArrayDeque_tt8jl3.clear();
         this.Зк = false;
         return new SpearApproachPlanner.ApproachResult(Vec3.ZERO, true, false);
      } else {
         Vec3 var14 = var3.at(2).getCenter();
         boolean var15 = this.ф != var12 || this.field_445__LivingEntity_2zo57r != var2;
         boolean var16 = var14.distanceToSqr(this.O) > 1.0;
         int var17 = var1.tickCount - this.Щк;
         if (var15 || var17 >= 8 || var17 >= 2 && (var16 || this.field_445__ArrayDeque_tt8jl3.isEmpty())) {
            Vec3 var18 = var1.getEyePosition().subtract(var13);
            AABB var19 = var1.getBoundingBox();
            double var20 = (double)var4.effectiveMaxRange(var1);
            boolean var22 = !var1.getAbilities().flying && !var1.isFallFlying();
            PositionPathSearch.Route var23 = PositionPathSearch.诶(var13, var14, var7, var5x -> {
               if (!var12.hasChunkAt(BlockPos.containing(var5x))) {
                  return false;
               } else {
                  AABB var6 = var19.move(var5x.subtract(var13));
                  return var12.noCollision(var1, var6) && (!var22 || var5x.y > (double)var12.getMinY());
               }
            }, (var4x, var5x) -> SpearTrajectoryMath.г(var12, var1, var19.move(var4x.subtract(var13)), var5x.subtract(var4x)), var13xx -> {
               Vec3 var14x = var13xx.add(var18);
               double var15x = var14x.subtract(var14).horizontalDistance();
               if (var15x > SpearTrajectoryMath.衣(var5, var20)) {
                  return Double.POSITIVE_INFINITY;
               } else if (var12.clip(new ClipContext(var14x, var14, Block.COLLIDER, Fluid.NONE, var1)).getType() != Type.MISS) {
                  return Double.POSITIVE_INFINITY;
               } else {
                  AABB var17x = var19.move(var13xx.subtract(var13));
                  SpearInterceptSolver.InterceptMotion var18x = К(var1, var14x, var17x, var3, var4, var5, var9, 0);
                  if (var18x == null) {
                     return Double.POSITIVE_INFINITY;
                  } else {
                     double var19x = var18x.motion().dot(var18x.look()) * 20.0;
                     double var21x = Math.max(0.0, var19x - var3.velocity().dot(var18x.look()) * 20.0);
                     return SpearTrajectoryMath.л(var5, var19x / 20.0, var21x / 20.0) + SpearTrajectoryMath.Н(var18x.look(), var3);
                  }
               }
            });
            this.field_445__ArrayDeque_tt8jl3.clear();
            this.field_445__ArrayDeque_tt8jl3.addAll(var23.points());
            this.Зк = var23.attackPosition();
            this.ф = var12;
            this.field_445__LivingEntity_2zo57r = var2;
            this.O = var14;
            this.Щк = var1.tickCount;
         }

         while (!this.field_445__ArrayDeque_tt8jl3.isEmpty() && this.field_445__ArrayDeque_tt8jl3.peek().distanceTo(var13) < 0.2) {
            this.field_445__ArrayDeque_tt8jl3.remove();
         }

         if (!this.field_445__ArrayDeque_tt8jl3.isEmpty()) {
            Vec3 var24 = this.field_445__ArrayDeque_tt8jl3.peek().subtract(var13);
            double var25 = var24.length();
            Vec3 var21 = var24.scale(Math.min(var10, var25) / Math.max(var25, 1.0E-6));
            return new SpearApproachPlanner.ApproachResult(var21, false, true);
         } else {
            return new SpearApproachPlanner.ApproachResult(Vec3.ZERO, this.Зк && !var16, false);
         }
      }
   }

   public static AttackRange К(LivingEntity var0, ItemStack var1) {
      AttackRange var2 = (AttackRange)var1.get(DataComponents.ATTACK_RANGE);
      return var2 != null ? var2 : AttackRange.defaultFor(var0);
   }

   public static SpearInterceptSolver.InterceptMotion К(
      LocalPlayer var0, EntityMovementPredictor.Prediction var1, AttackRange var2, double var3, KineticWeapon var5, int var6
   ) {
      return К(var0, var0.getEyePosition(), var0.getBoundingBox(), var1, var2, var3, var5, var6);
   }

   public void 衣л() {
      this.field_445__ArrayDeque_tt8jl3.clear();
      this.ф = null;
      this.field_445__LivingEntity_2zo57r = null;
      this.O = Vec3.ZERO;
      this.Щк = -1073741824;
      this.Зк = false;
   }

   private static SpearInterceptSolver.InterceptMotion К(
      LocalPlayer var0, Vec3 var1, AABB var2, EntityMovementPredictor.Prediction var3, AttackRange var4, double var5, KineticWeapon var7, int var8
   ) {
      if (var7.damageConditions().isEmpty()) {
         return null;
      } else {
         Condition var9 = (Condition)var7.damageConditions().get();
         ClientLevel var10 = (ClientLevel)var0.level();
         BlockHitResult var11 = var10.clip(new ClipContext(var1, var3.at(1).getCenter(), Block.COLLIDER, Fluid.NONE, var0));
         return var11.getType() != Type.MISS
            ? null
            : SpearInterceptSolver.н(
               var1,
               var3,
               (double)var4.effectiveMinRange(var0),
               (double)var4.effectiveMaxRange(var0),
               var5,
               var0.getEyePosition().y - var0.getY(),
               var3x -> SpearTrajectoryMath.г(var10, var0, var2, var3x),
               var3xx -> {
                  double var4x = var3xx.motion().dot(var3xx.look()) * 20.0;
                  double var6 = Math.max(0.0, var3xx.motion().subtract(var3.velocity()).dot(var3xx.look()) * 20.0);
                  return var4x > 0.0 && var6 > 0.0 && var9.test(Math.max(0, var8), var4x, var6, 1.0);
               }
            );
      }
   }

   public static record ApproachResult(Vec3 motion, boolean ready, boolean moving) {
   }
}
