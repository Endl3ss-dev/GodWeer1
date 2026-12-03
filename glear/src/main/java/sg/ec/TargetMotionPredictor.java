package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.BiFunction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InterpolationHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.component.Fireworks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import sg.mx.FireworkRocketEntityAccessor;

public final class TargetMotionPredictor {
   private static final int с2 = 3;
   private final Map<LivingEntity, TargetMotionPredictor.TargetState> ЕЛ = new WeakHashMap<>();
   private int с6 = -1;
   private double Зш = 1.0;
   private double Зц = Double.NaN;
   private static final double ЗНЛ = 3.0;

   public void з(int var1, double var2) {
      this.с6 = var1;
      this.Зш = var2;
   }

   public void method_5f(LivingEntity var1) {
      this.ЕЛ.remove(var1);
   }

   public EntityMovementPredictor.Prediction з(LivingEntity var1, LocalPlayer var2) {
      Vec3 var3 = var1.getPositionCodec().getBase();
      TargetMotionPredictor.TargetState var4 = this.ЕЛ.computeIfAbsent(var1, var0 -> new TargetMotionPredictor.TargetState());
      InterpolationHandler var5 = var1.getInterpolation();
      boolean var6 = var5 != null && var5.hasActiveInterpolation();
      float var7 = var6 ? var5.yRot() : var1.getYRot();
      float var8 = var6 ? var5.xRot() : var1.getXRot();
      MotionObservationFilter.Observation var9 = var4.А(var1.getId(), var2.tickCount, var3, var1.getDeltaMovement(), var7, var8);
      AABB var10 = var1.getBoundingBox().move(var9.position().subtract(var1.position()));
      BiFunction<AABB, Vec3, Vec3> var11 = (var1xx, var2x) -> Entity.collideBoundingBox(var1, var2x, var1xx, var1.level(), List.of());
      int var12 = this.с6 >= 0 ? this.с6 : з(var2);
      if (!Double.isNaN(this.Зц)) {
         int var17 = var1 instanceof Player var14 ? з(var14) : 0;
         return EntityMovementPredictor.ш(var10, var9.velocity(), var12, var17, var9.age(), this.Зц, var11);
      } else {
         double var13 = var1.isNoGravity() ? 0.0 : var1.getGravity();
         EntityMovementPredictor.RotationModel var15 = var1.isFallFlying()
            ? new EntityMovementPredictor.RotationModel(
               var7, var8, var9.yawRate(), var9.pitchRate(), var1.hasEffect(MobEffects.SLOW_FALLING), method_437__int(var1)
            )
            : null;
         EntityMovementPredictor.MotionModel var16 = new EntityMovementPredictor.MotionModel(
            var9.velocity(), var9.drift(), var9.turnRate(), var4.А(var1, var9, var13, var2.tickCount), var13, var9.confidence(), var1 instanceof Player, var15
         );
         return EntityMovementPredictor.ш(var10, var16, var12, var9.age(), this.Зш, var11);
      }
   }

   private static int method_437__int(LivingEntity var0) {
      int var1 = 0;

      for (FireworkRocketEntity var3 : var0.level()
         .getEntitiesOfClass(
            FireworkRocketEntity.class, var0.getBoundingBox().inflate(3.0), var1x -> ((FireworkRocketEntityAccessor)var1x).dimasik$getAttachedEntity() == var0
         )) {
         Fireworks var4 = (Fireworks)var3.getItem().get(DataComponents.FIREWORKS);
         int var5 = var4 == null ? 0 : Math.max(0, var4.flightDuration());
         var1 = Math.max(var1, 10 * (var5 + 1) + 5 - var3.tickCount);
      }

      return var1;
   }

   public static int з(Player var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (!var1.hasSingleplayerServer() && var1.getConnection() != null) {
         PlayerInfo var2 = var1.getConnection().getPlayerInfo(var0.getUUID());
         return var2 == null ? 0 : Math.max(0, var2.getLatency());
      } else {
         return 0;
      }
   }

   public void 衣у() {
      this.ЕЛ.clear();
   }

   public void а(double var1) {
      this.Зц = var1;
   }

   private static final class TargetState {
      private final MotionObservationFilter З = new MotionObservationFilter();
      private Vec3 Ю;
      private int ЩO;
      private int ЩТ = -1;
      private int ЩЧ = -1073741824;
      private static final int Щ8ц = -1073741824;
      private static final double ЩюЕ = 256.0;
      private static final double ЩюЗ = 0.98;
      private static final double ЩюН = 0.02;
      private static final double ЩюЩ = 0.025;
      private static final double Щюа = 0.2;

      MotionObservationFilter.Observation А(int var1, int var2, Vec3 var3, Vec3 var4, float var5, float var6) {
         if (this.Ю != null && var3.distanceToSqr(this.Ю) > 256.0) {
            this.З.й西();
            var4 = Vec3.ZERO;
            this.ЩТ = -1;
         }

         if (this.Ю != null && (var2 < this.ЩO || var2 - this.ЩO > 10)) {
            var4 = Vec3.ZERO;
         }

         this.Ю = var3;
         this.ЩO = var2;
         return this.З.ж(var1, var2, var3, EntityMovementPredictor.ъ(var4), var5, var6);
      }

      EntityMovementPredictor.MovementMode А(LivingEntity var1, MotionObservationFilter.Observation var2, double var3, int var5) {
         if (var1.isFallFlying()) {
            return EntityMovementPredictor.MovementMode.GLIDING;
         } else {
            boolean var6 = var1.onGround() || var1.isInWater() || var1.onClimbable();
            if (var6) {
               this.ЩТ = -1;
               return EntityMovementPredictor.MovementMode.GROUND;
            } else if (var3 <= 0.0) {
               return EntityMovementPredictor.MovementMode.FLYING;
            } else {
               if (this.ЩТ < 0) {
                  this.ЩТ = var5;
               }

               if (!(var1 instanceof Player)) {
                  return EntityMovementPredictor.MovementMode.AIR;
               } else {
                  if (var2.moved()) {
                     double var7 = -var3 * 0.98 - var2.velocity().y * 0.02;
                     if (Math.abs(var2.acceleration().y - var7) < 0.025 || var2.acceleration().y > 0.2) {
                        this.ЩЧ = var5;
                     }
                  }

                  if (var5 - this.ЩЧ <= 3) {
                     return EntityMovementPredictor.MovementMode.AIR;
                  } else {
                     return var5 - this.ЩТ >= 3 ? EntityMovementPredictor.MovementMode.FLYING : EntityMovementPredictor.MovementMode.AIR;
                  }
               }
            }
         }
      }
   }
}
