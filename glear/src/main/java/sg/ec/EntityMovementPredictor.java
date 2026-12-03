package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class EntityMovementPredictor {
   public static final double хг = 40.0;
   public static final double хЖ = 0.0;
   public static final float Ам = 0.0F;
   private static final double хЭ = 0.0;
   private static final double хЙ = 0.0;
   private static final double хФ = 0.0;
   private static final double хЮ = 0.0;
   private static final double хъ = 0.0;
   private static final double Е7Е = 64.0;
   private static final double Е7З = 1.0E-8;
   private static final double Е7Н = 50.0;
   private static final double Е7Щ = 0.5;
   private static final double Е7а = 12.0;
   private static final double Е7с = 0.3;
   private static final double Е7х = 2.0;
   private static final double Е7必 = 20.0;
   private static final double Е7П = 40.0;
   private static final double Е7ф = 20.0;
   private static final double Е7л = 20.0;
   private static final double Е7Д = 0.3;
   private static final double Е7Ш = 2000.0;
   private static final double Е7Р = 20.0;
   private static final double Е7з = 0.35F;
   private static final double Е7р = 4.0;
   private static final double Е7Г = 20.0;
   private static final double Е7т = 0.65;
   private static final double Е7А = 0.35;
   private static final double Е7г = 0.03;
   private static final double Е7Ж = 0.7;
   private static final double Е7Э = 0.3;
   private static final double Е7Й = 0.65;
   private static final double Е7Ф = 0.25;
   private static final double Е7Ю = 0.35;
   private static final double Е7ъ = 0.25;
   private static final double Е7Л = 0.17;
   private static final double Е7O = 0.03;
   private static final double Е7Т = 0.08;
   private static final double Е7Ч = 0.4;
   private static final double Е7в = 0.45;
   private static final double Е7ж = 2.0;
   private static final double Е7щ = 0.05;
   private static final double Е77 = 0.005;
   private static final double Е7l = 1.0E-8;
   private static final double Е7о = 0.98;
   private static final double Е7Ъ = 1.0E-7;
   private static final double Е7й = 1.0E-7;
   private static final double Е7Я = 1.0E-7;
   private static final double Е7Ц = 1.0E-8;
   private static final double Е74 = 0.92;
   private static final float Е7я = -90.0F;
   private static final float Е75 = 90.0F;
   private static final double Е7э = 1.0E-7;
   private static final double Е72 = 1.0E-7;
   private static final double Е76 = 1.0E-7;
   private static final double Е78 = 0.1;
   private static final double Е7ю = 1.5;
   private static final double Е7м = 0.5;
   private static final double Е7ь = 0.1;
   private static final double Е7и = 1.5;
   private static final double Е7е = 0.5;
   private static final double Е7М = 0.1;
   private static final double Е7ч = 1.5;
   private static final double Е7п = 0.5;
   private static final double Е7Ы = 0.01;
   private static final float Е7诶 = (float) (Math.PI / 180.0);
   private static final double Е7Б = -1.0;
   private static final double Е7西 = 0.75;
   private static final double Е7К = -0.1;
   private static final double Е7弟 = 0.04;
   private static final double Е7О = 3.2;
   private static final double Е7В = 0.1;
   private static final double Е7Ь = 0.1;
   private static final double Е7У = 0.99F;
   private static final double Е7б = 0.98F;
   private static final double Е7С = 0.99F;

   private static List<EntityMovementPredictor.MovementIntent> ш(Vec3 var0, EntityMovementPredictor.MotionModel var1) {
      double var2 = Math.clamp(var1.confidence(), 0.0, 1.0);
      double sx = var0.horizontalDistance();
      if (var1.mode() == EntityMovementPredictor.MovementMode.GLIDING) {
         return var1.glide() == null
            ? List.of(new EntityMovementPredictor.MovementIntent(var0, 1.0))
            : List.of(new EntityMovementPredictor.MovementIntent(var0, 0.65, true), new EntityMovementPredictor.MovementIntent(var0, 0.35));
      } else if (sx < 0.03) {
         return var1.player()
            ? List.of(new EntityMovementPredictor.MovementIntent(var0, 0.7, true), new EntityMovementPredictor.MovementIntent(new Vec3(0.0, var0.y, 0.0), 0.3))
            : List.of(new EntityMovementPredictor.MovementIntent(var0, 1.0, true));
      } else {
         Vec3 sxx = new Vec3(0.0, var1.mode() == EntityMovementPredictor.MovementMode.FLYING ? 0.0 : var0.y, 0.0);
         if (!var1.player()) {
            return ц(
               List.of(
                  new EntityMovementPredictor.MovementIntent(var0, 0.65 + 0.25 * var2, true),
                  new EntityMovementPredictor.MovementIntent(sxx, 0.35 - 0.25 * var2)
               )
            );
         } else {
            double sxxx = (1.0 - var2) * 0.17 + 0.03;
            double sxxxx = (1.0 - var2) * 0.08;
            double sxxxxx = 0.4 + 0.45 * var2;
            double sxxxxxx = 1.0 - sxxxxx - sxxx * 2.0 - sxxxx;
            Vec3 sxxxxxxx = new Vec3(-var0.z, var0.y, var0.x);
            Vec3 sxxxxxxxx = new Vec3(var0.z, var0.y, -var0.x);
            Vec3 sxxxxxxxxx = new Vec3(-var0.x, var0.y, -var0.z);
            List sxxxxxxxxxx = new ArrayList();
            sxxxxxxxxxx.add(new EntityMovementPredictor.MovementIntent(var0, sxxxxx, true));
            sxxxxxxxxxx.add(new EntityMovementPredictor.MovementIntent(sxx, Math.max(0.05, sxxxxxx)));
            sxxxxxxxxxx.add(new EntityMovementPredictor.MovementIntent(sxxxxxxx, sxxx));
            sxxxxxxxxxx.add(new EntityMovementPredictor.MovementIntent(sxxxxxxxx, sxxx));
            if (sxxxx > 0.005) {
               sxxxxxxxxxx.add(new EntityMovementPredictor.MovementIntent(sxxxxxxxxx, sxxxx));
            }

            return ц(sxxxxxxxxxx);
         }
      }
   }

   public static Vec3 ш(Vec3 var0, float var1, float var2, double var3, boolean var5, boolean var6) {
      Vec3 var7 = Vec3.directionFromRotation(var2, var1);
      Vec3 var8 = var0;
      if (var6) {
         var8 = var0.add(
            var7.x * 0.1 + (var7.x * 1.5 - var0.x) * 0.5, var7.y * 0.1 + (var7.y * 1.5 - var0.y) * 0.5, var7.z * 0.1 + (var7.z * 1.5 - var0.z) * 0.5
         );
      }

      double var9 = var8.y <= 0.0 && var5 ? Math.min(var3, 0.01) : var3;
      double var11 = (double)(var2 * (float) (Math.PI / 180.0));
      double var13 = Math.sqrt(var7.x * var7.x + var7.z * var7.z);
      double var15 = var8.horizontalDistance();
      double var17 = Mth.square(Math.cos(var11));
      var8 = var8.add(0.0, var9 * (-1.0 + var17 * 0.75), 0.0);
      if (var8.y < 0.0 && var13 > 0.0) {
         double var19 = var8.y * -0.1 * var17;
         var8 = var8.add(var7.x * var19 / var13, var19, var7.z * var19 / var13);
      }

      if (var11 < 0.0 && var13 > 0.0) {
         double var22 = var15 * (double)(-Mth.sin((double)((float)var11))) * 0.04;
         var8 = var8.add(-var7.x * var22 / var13, var22 * 3.2, -var7.z * var22 / var13);
      }

      if (var13 > 0.0) {
         var8 = var8.add((var7.x / var13 * var15 - var8.x) * 0.1, 0.0, (var7.z / var13 * var15 - var8.z) * 0.1);
      }

      return var8.multiply(0.99F, 0.98F, 0.99F);
   }

   private static EntityMovementPredictor.SimulationFrame ш(
      EntityMovementPredictor.SimulationFrame var0, boolean var1, double var2, EntityMovementPredictor.MotionModel var4, BiFunction<AABB, Vec3, Vec3> var5
   ) {
      if (var4.mode() == EntityMovementPredictor.MovementMode.GLIDING && var4.glide() != null) {
         return Л(var0, var1, var2, var4, var5);
      } else {
         AABB var6 = var0.box;
         Vec3 var7 = var0.velocity;
         Vec3 var8 = var0.desired;
         int var9 = var0.elapsed;
         EntityMovementPredictor.MovementMode var10 = var4.mode();
         boolean var11 = var10 == EntityMovementPredictor.MovementMode.FLYING;

         for (double var12 = var2; var12 > 1.0E-8; var12--) {
            double var14 = Math.min(1.0, var12);
            if (var1) {
               var8 = MotionObservationFilter.Ъ(var8, var4.drift(), var4.turnRate(), var4.confidence(), var9, var11);
               var7 = new Vec3(var8.x, var11 ? var8.y : var7.y, var8.z);
            }

            double var16 = Math.pow(var10.ЗУ, var14);
            double var18 = var8.x + (var7.x - var8.x) * var16;
            double var20 = var8.z + (var7.z - var8.z) * var16;

            double var22 = switch (var10) {
               case GROUND, GLIDING -> var7.y;
               case AIR -> (var7.y - var4.gravity() * var14) * Math.pow(0.98, var14);
               case FLYING -> var8.y + (var7.y - var8.y) * Math.pow(var10.Зб, var14);
            };
            Vec3 var24 = new Vec3(var18, var22, var20).scale(var14);
            Vec3 var25 = var5.apply(var6, var24);
            if (!Double.isFinite(var25.lengthSqr())) {
               return new EntityMovementPredictor.SimulationFrame(var6, Vec3.ZERO, var8, var9, var0.yaw, var0.pitch);
            }

            var6 = var6.move(var25);
            var7 = new Vec3(
               Math.abs(var25.x - var24.x) > 1.0E-7 ? 0.0 : var18,
               Math.abs(var25.y - var24.y) > 1.0E-7 ? 0.0 : var22,
               Math.abs(var25.z - var24.z) > 1.0E-7 ? 0.0 : var20
            );
            if (var1) {
               var8 = new Vec3(var7.x == 0.0 ? 0.0 : var8.x, var8.y, var7.z == 0.0 ? 0.0 : var8.z);
            }

            var9++;
         }

         return new EntityMovementPredictor.SimulationFrame(var6, var7, var8, var9, var0.yaw, var0.pitch);
      }
   }

   public static EntityMovementPredictor.Prediction ш(
      AABB var0, EntityMovementPredictor.MotionModel var1, int var2, int var3, double var4, BiFunction<AABB, Vec3, Vec3> var6
   ) {
      Vec3 var7 = ъ(var1.velocity());
      double var8 = var7.length() * 20.0;
      double var10 = ш(var2, var3, var4);
      if (var8 > 0.0) {
         var10 = Math.min(var10, 40.0 / var7.length());
      }

      double var12 = Math.max(0.0, var10 - 1.0);
      ArrayList var14 = new ArrayList();
      float var15 = var1.glide() != null ? var1.glide().yaw() : 0.0F;
      float var16 = var1.glide() != null ? var1.glide().pitch() : 0.0F;

      for (EntityMovementPredictor.MovementIntent var18 : ш(var7, var1)) {
         EntityMovementPredictor.SimulationFrame var19 = ш(
            new EntityMovementPredictor.SimulationFrame(var0, var7, var18.desired, 0, var15, var16), var18.track, var12, var1, var6
         );
         EntityMovementPredictor.SimulationFrame var20 = ш(var19, var18.track, 1.0, var1, var6);
         EntityMovementPredictor.SimulationFrame var21 = ш(var20, var18.track, 1.0, var1, var6);
         var14.add(new EntityMovementPredictor.WeightedBranch(var19.box, var20.box, var21.box, var19.velocity, var18.weight));
      }

      EntityMovementPredictor.WeightedBranch var22 = (EntityMovementPredictor.WeightedBranch)var14.getFirst();
      return new EntityMovementPredictor.Prediction(var22.box, var22.first, var22.second, var22.velocity, var8, (var12 + 1.0) / 20.0, List.copyOf(var14));
   }

   public static Vec3 ъ(Vec3 var0) {
      double var1 = var0.lengthSqr();
      return Double.isFinite(var1) && !(var1 > 64.0) && !(var1 < 1.0E-8) ? var0 : Vec3.ZERO;
   }

   public static double ш(int var0, int var1, double var2) {
      double var4 = (double)Math.clamp((long)var0, 0, 1000) / 50.0 + (double)Math.clamp((long)var1, 0, 2) + 0.5;
      return Math.min(12.0, var4 * (Double.isFinite(var2) ? Math.clamp(var2, 0.3, 2.0) : 1.0));
   }

   private EntityMovementPredictor() {
   }

   private static List<EntityMovementPredictor.MovementIntent> ц(List<EntityMovementPredictor.MovementIntent> var0) {
      double var1 = 0.0;

      for (EntityMovementPredictor.MovementIntent var4 : var0) {
         var1 += var4.weight;
      }

      if (var1 <= 0.0) {
         return var0;
      } else {
         ArrayList var6 = new ArrayList(var0.size());

         for (EntityMovementPredictor.MovementIntent var5 : var0) {
            var6.add(new EntityMovementPredictor.MovementIntent(var5.desired, var5.weight / var1, var5.track));
         }

         return var6;
      }
   }

   private static EntityMovementPredictor.SimulationFrame Л(
      EntityMovementPredictor.SimulationFrame var0, boolean var1, double var2, EntityMovementPredictor.MotionModel var4, BiFunction<AABB, Vec3, Vec3> var5
   ) {
      EntityMovementPredictor.RotationModel var6 = var4.glide();
      AABB var7 = var0.box;
      Vec3 var8 = var0.velocity;
      float var9 = var0.yaw;
      float var10 = var0.pitch;
      int var11 = var0.elapsed;

      for (double var12 = var2; var12 > 1.0E-8; var12--) {
         double var14 = Math.min(1.0, var12);
         if (var1) {
            double var16 = Math.pow(0.92, (double)var11) * Math.clamp(var4.confidence(), 0.0, 1.0);
            var9 += (float)((double)var6.yawRate() * var16 * var14);
            var10 = Mth.clamp(var10 + (float)((double)var6.pitchRate() * var16 * var14), -90.0F, 90.0F);
         }

         Vec3 var19 = ш(var8, var9, var10, var4.gravity(), var6.slowFalling(), var11 < var6.boostTicks());
         Vec3 var17 = var19.scale(var14);
         Vec3 var18 = var5.apply(var7, var17);
         if (!Double.isFinite(var18.lengthSqr())) {
            return new EntityMovementPredictor.SimulationFrame(var7, Vec3.ZERO, var0.desired, var11, var9, var10);
         }

         var7 = var7.move(var18);
         var8 = new Vec3(
            Math.abs(var18.x - var17.x) > 1.0E-7 ? 0.0 : var19.x,
            Math.abs(var18.y - var17.y) > 1.0E-7 ? 0.0 : var19.y,
            Math.abs(var18.z - var17.z) > 1.0E-7 ? 0.0 : var19.z
         );
         var11++;
      }

      return new EntityMovementPredictor.SimulationFrame(var7, var8, var0.desired, var11, var9, var10);
   }

   public static EntityMovementPredictor.Prediction ш(AABB var0, Vec3 var1, int var2, int var3, int var4, double var5, BiFunction<AABB, Vec3, Vec3> var7) {
      Vec3 var8 = ъ(var1);
      double var9 = var8.length() * 20.0;
      double var11 = Math.min(0.3, (double)(Math.clamp((long)var2, 0, 1000) + Math.clamp((long)var3, 0, 1000)) / 2000.0)
         + (double)Math.clamp((long)var4, 0, 2) / 20.0;
      double var13 = Double.isFinite(var5) ? Math.clamp(var5, 0.0, 1.0) : 0.35F;
      var11 = var9 == 0.0 ? 0.0 : Math.min(var11, 4.0 / var9) * var13;
      EntityMovementPredictor.MotionModel var15 = new EntityMovementPredictor.MotionModel(
         var8, Vec3.ZERO, 0.0, EntityMovementPredictor.MovementMode.GROUND, 0.0, 1.0, false, null
      );
      EntityMovementPredictor.SimulationFrame var16 = ш(
         new EntityMovementPredictor.SimulationFrame(var0, var8, var8, 0, 0.0F, 0.0F), false, var11 * 20.0, var15, var7
      );
      EntityMovementPredictor.SimulationFrame var17 = ш(var16, false, 1.0, var15, var7);
      EntityMovementPredictor.SimulationFrame var18 = ш(var17, false, 1.0, var15, var7);
      EntityMovementPredictor.WeightedBranch var19 = new EntityMovementPredictor.WeightedBranch(var16.box, var17.box, var18.box, var16.velocity, 1.0);
      return new EntityMovementPredictor.Prediction(var19.box, var19.first, var19.second, var19.velocity, var9, var11, List.of(var19));
   }

   public static record MotionModel(
      Vec3 velocity,
      Vec3 drift,
      double turnRate,
      EntityMovementPredictor.MovementMode mode,
      double gravity,
      double confidence,
      boolean player,
      EntityMovementPredictor.RotationModel glide
   ) {
   }

   private static record MovementIntent(Vec3 desired, double weight, boolean track) {
      MovementIntent(Vec3 var1, double var2) {
         this(var1, var2, false);
      }
   }

   public static enum MovementMode {
      GROUND(0.546, 0.546),
      AIR(0.91, 1.0),
      FLYING(0.91, 0.6),
      GLIDING(1.0, 1.0);

      final double ЗУ;
      final double Зб;

      private MovementMode(double var3, double var5) {
         this.ЗУ = var3;
         this.Зб = var5;
      }
   }

   public static record Prediction(
      AABB box, AABB first, AABB second, Vec3 velocity, double bps, double leadSeconds, List<EntityMovementPredictor.WeightedBranch> branches
   ) {
      public AABB sweep() {
         AABB var1 = this.box.minmax(this.first).minmax(this.second);

         for (EntityMovementPredictor.WeightedBranch var3 : this.branches) {
            var1 = var1.minmax(var3.box).minmax(var3.first).minmax(var3.second);
         }

         return var1;
      }

      public double chance(Predicate<EntityMovementPredictor.WeightedBranch> var1) {
         double var2 = 0.0;

         for (EntityMovementPredictor.WeightedBranch var5 : this.branches) {
            if (var1.test(var5)) {
               var2 += var5.weight;
            }
         }

         return var2;
      }

      public AABB at(int var1) {
         return var1 <= 0 ? this.box : (var1 == 1 ? this.first : this.second);
      }
   }

   public static record RotationModel(float yaw, float pitch, float yawRate, float pitchRate, boolean slowFalling, int boostTicks) {
   }

   private static record SimulationFrame(AABB box, Vec3 velocity, Vec3 desired, int elapsed, float yaw, float pitch) {
   }

   public static record WeightedBranch(AABB box, AABB first, AABB second, Vec3 velocity, double weight) {
      public AABB at(int var1) {
         return var1 <= 0 ? this.box : (var1 == 1 ? this.first : this.second);
      }
   }
}
