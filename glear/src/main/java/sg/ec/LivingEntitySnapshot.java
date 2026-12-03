package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InterpolationHandler;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class LivingEntitySnapshot implements MinecraftAccess {
   private static final float хц = 0.8F;
   private static final double Н7 = 0.0;
   private static final int хэ = 0;
   private static final String Еж_ = new String("This is a utility class and cannot be instantiated");
   private static final float Ежз = 20.0F;
   private static final float Ежр = (float) (Math.PI / 180.0);
   private static final float ЕжГ = 0.09F;
   private static final float Ежт = 0.02F;
   private static final float ЕжА = 0.1F;
   private static final double Ежг = 0.500001;
   private static final double ЕжЖ = 0.003;
   private static final double ЕжЭ = 0.003;
   private static final double ЕжЙ = 0.003;
   private static final double ЕжФ = 0.500001;
   private static final float ЕжЮ = 0.2F;
   private static final float Ежъ = 0.2F;
   private static final float ЕжЛ = 0.21600002F;
   private static final float ЕжO = 0.025999999F;
   private static final float ЕжТ = 0.02F;
   private static final double ЕжЧ = 1.0E-7;
   private static final double Ежв = 0.01;
   private static final double Ежж = 0.05;
   private static final double Ежщ = 0.05;
   private static final double Еж7 = 0.05;
   private static final double Ежl = 0.05;
   private static final double Ежо = 0.05;
   private static final double ЕжЪ = 0.05;
   private static final double Ежй = 0.05;
   private static final double ЕжЯ = 0.05;
   private static final double ЕжЦ = 0.500001;
   private static final double Еж4 = 0.05;
   private static final double Ежя = 0.2;
   private static final double Еж5 = 0.01;
   private static final float Ежэ = 20.0F;
   private static final double Еж2 = 0.01;
   private static final float Еж6 = -90.0F;
   private static final float Еж8 = 90.0F;
   private static final float Ежю = 0.8F;
   private static final float Ежм = 0.8F;
   private static final double Ежь = 0.546;
   private static final double Ежи = 0.98;
   private static final double Еже = 0.546;
   private static final double ЕжМ = -0.5;
   private static final double Ежч = 1.0E-6;
   private static final double Ежп = 0.04;
   private static final double ЕжЫ = 0.1;
   private static final double Еж诶 = 1.5;
   private static final double ЕжБ = 0.5;
   private static final double Еж西 = 0.1;
   private static final double ЕжК = 1.5;
   private static final double Еж弟 = 0.5;
   private static final double ЕжО = 0.1;
   private static final double ЕжВ = 1.5;
   private static final double ЕжЬ = 0.5;
   private static final float ЕжУ = (float) (Math.PI / 180.0);
   private static final double Ежб = -1.0;
   private static final double ЕжС = 0.75;
   private static final double Ежд = -0.1;
   private static final double ЕжИ = 0.04;
   private static final double Еж9 = 3.2;
   private static final double Ежк = 0.1;
   private static final double Еж3 = 0.1;
   private static final double Еж衣 = 0.99F;
   private static final double ЕжХ = 0.98F;
   private static final double Еж1 = 0.99F;
   private static final float Ежн = 0.5F;
   private static final Map<Integer, LivingEntitySnapshot.InterpolationState> Е2 = new HashMap<>();

   public static void method_426__void(LivingEntity var0, int var1) {
      if (MC.level != null) {
         Е2.keySet().removeIf(var0x -> MC.level.getEntity(var0x) == null);
      }

      LivingEntitySnapshot.InterpolationState var2 = Е2.computeIfAbsent(var0.getId(), var0x -> new LivingEntitySnapshot.InterpolationState());
      boolean sx = var0 == MC.player;
      Vec3 sxx = sx ? var0.position() : method_431__Vec3_1tpvibv(var0);
      float sxxx = Ц(var0);
      float sxxxx = method_431__float(var0);
      if (var2.Еч == null) {
         var2.Еч = sxx;
         var2.АН = sxxx;
         var2.АЩ = sxxxx;
         var2.АА = var1;
         var2.Аг = var1;
      } else {
         if (sxxx == var2.АН && sxxxx == var2.АЩ) {
            if (var1 - var2.Аг > 3) {
               var2.Аа = 0.0F;
               var2.Ас = 0.0F;
            }
         } else {
            int sxxxxx = Math.max(1, var1 - var2.Аг);
            var2.Аа = Mth.wrapDegrees(sxxx - var2.АН) / (float)sxxxxx;
            var2.Ас = (sxxxx - var2.АЩ) / (float)sxxxxx;
            var2.АН = sxxx;
            var2.АЩ = sxxxx;
            var2.Аг = var1;
         }

         if (sxx.equals(var2.Еч)) {
            if (var1 - var2.АА > 3) {
               var2.Еп = Vec3.ZERO;
               var2.л7 = false;
            }
         } else {
            int sxxxxx = Math.max(1, var1 - var2.АА);
            Vec3 sxxxxxx = sxx.subtract(var2.Еч).scale(1.0 / (double)sxxxxx);
            if (var0.isFallFlying() && var2.Еп.lengthSqr() > 1.0E-6) {
               double sxxxxxxx = var0.getAttributeValue(Attributes.GRAVITY);
               Vec3 sxxxxxxxx = var2.Еп;

               for (int sxxxxxxxxx = 0; sxxxxxxxxx < sxxxxx; sxxxxxxxxx++) {
                  sxxxxxxxx = Ц(sxxxxxxxx, sxxx, sxxxx, sxxxxxxx, false);
               }

               var2.л7 = sxxxxxx.length() - sxxxxxxxx.length() > 0.04;
            } else {
               var2.л7 = false;
            }

            var2.Еп = sxxxxxx;
            var2.Еч = sxx;
            var2.АА = var1;
         }
      }
   }

   public static void а4() {
      Е2.clear();
   }

   public static List<LivingEntitySnapshot.MotionState> method_426__List_1wvunsu(LivingEntity var0, int var1) {
      ArrayList var2 = new ArrayList();
      Level var3 = var0.level();
      boolean var4 = var0 == MC.player;
      boolean var5 = var0.isShiftKeyDown();
      boolean var6 = var0.isSprinting();
      boolean var7 = var4 && MC.options.keyJump.isDown();
      boolean var8 = var0.onGround();
      int var9 = 0;
      double var10 = var0.fallDistance;
      int var12 = var0.attackStrengthTicker;
      float var13 = var0 instanceof Player var14 ? var14.getCurrentItemAttackStrengthDelay() : 20.0F;
      Vec3 var61 = var0.position();
      AABB var15 = var0.getBoundingBox();
      float var16 = var0.getYRot() * (float) (Math.PI / 180.0);
      float var17 = Mth.sin((double)var16);
      float var18 = Mth.cos((double)var16);
      double var19 = var4 ? (double)var0.xxa : 0.0;
      double var21 = var4 ? (double)var0.zza : 0.0;
      float var23 = (float)var0.getAttributeValue(Attributes.STEP_HEIGHT);
      float var24 = var0.getSpeed();
      double var25 = var0.getAttributeValue(Attributes.GRAVITY);
      float var27 = (float)var0.getAttributeValue(Attributes.JUMP_STRENGTH);
      float var28 = (float)var0.getAttributeValue(Attributes.FRICTION_MODIFIER);
      float var29 = (float)var0.getAttributeValue(Attributes.AIR_DRAG_MODIFIER);
      float var30 = Mth.clamp(1.0F - 0.09F * var29, 0.0F, 1.0F);
      float var31 = Mth.clamp(1.0F - 0.02F * var29, 0.0F, 1.0F);
      MobEffectInstance var32 = var0.getEffect(MobEffects.LEVITATION);
      MobEffectInstance var33 = var0.getEffect(MobEffects.JUMP_BOOST);
      boolean var34 = var0.hasEffect(MobEffects.SLOW_FALLING);
      float var35 = var33 == null ? 0.0F : 0.1F * (float)(var33.getAmplifier() + 1);
      BlockPos var36 = BlockPos.containing(var61.x, var15.minY - 0.500001, var61.z);
      float var37 = var8 ? Mth.clamp(1.0F - (1.0F - var3.getBlockState(var36).getBlock().getFriction()) * var28, 0.0F, 1.0F) : 1.0F;
      float var38 = var37 * var30;
      Vec3 var39 = var4
         ? var0.getDeltaMovement()
         : new Vec3((var61.x - var0.xo) * (double)var38, (var61.y - var0.yo - var25) * (double)var31, (var61.z - var0.zo) * (double)var38);

      for (int var40 = 0; var40 < var1; var40++) {
         var12++;
         double var41 = Math.abs(var39.x) < 0.003 ? 0.0 : var39.x;
         double var43 = Math.abs(var39.y) < 0.003 ? 0.0 : var39.y;
         double var45 = Math.abs(var39.z) < 0.003 ? 0.0 : var39.z;
         BlockPos var47 = BlockPos.containing(var61.x, var15.minY - 0.500001, var61.z);
         float var48 = var8 ? Mth.clamp(1.0F - (1.0F - var3.getBlockState(var47).getBlock().getFriction()) * var28, 0.0F, 1.0F) : 1.0F;
         float var49 = var48 * var30;
         if (var9 > 0) {
            var9--;
         }

         if (var7 && var8 && var9 == 0) {
            float var50 = var3.getBlockState(BlockPos.containing(var61)).getBlock().getJumpFactor();
            if (var50 == 1.0F) {
               var50 = var3.getBlockState(var47).getBlock().getJumpFactor();
            }

            var43 = Math.max((double)(var27 * var50 + var35), var43);
            if (var6) {
               var41 -= (double)(var17 * 0.2F);
               var45 += (double)(var18 * 0.2F);
            }

            var9 = 10;
         }

         float var65 = var8 ? var24 * (0.21600002F / (var48 * var48 * var48)) : (var6 ? 0.025999999F : 0.02F);
         double var51 = var19 * var19 + var21 * var21;
         if (var51 >= 1.0E-7) {
            double var53 = (double)var65 / Math.sqrt(Math.max(var51, 1.0));
            double var55 = var19 * var53;
            double var57 = var21 * var53;
            var41 += var55 * (double)var18 - var57 * (double)var17;
            var45 += var57 * (double)var18 + var55 * (double)var17;
         } else if (!var4 && var49 > 0.0F) {
            double var66 = Math.sqrt(var41 * var41 + var45 * var45);
            if (var66 > 0.01) {
               double var68 = var66 * (1.0 - (double)var49) / (double)var49;
               double var70 = Math.min((double)var65, var68) / var66;
               var41 += var41 * var70;
               var45 += var45 * var70;
            }
         }

         double var67 = var41;
         double var69 = var45;
         if (var5 && var8 && var43 <= 0.0) {
            while (var67 != 0.0 && var3.noCollision(var0, var15.move(var67, (double)(-var23), 0.0))) {
               var67 = Math.abs(var67) < 0.05 ? 0.0 : var67 - Math.copySign(0.05, var67);
            }

            while (var69 != 0.0 && var3.noCollision(var0, var15.move(0.0, (double)(-var23), var69))) {
               var69 = Math.abs(var69) < 0.05 ? 0.0 : var69 - Math.copySign(0.05, var69);
            }

            while (var67 != 0.0 && var69 != 0.0 && var3.noCollision(var0, var15.move(var67, (double)(-var23), var69))) {
               var67 = Math.abs(var67) < 0.05 ? 0.0 : var67 - Math.copySign(0.05, var67);
               var69 = Math.abs(var69) < 0.05 ? 0.0 : var69 - Math.copySign(0.05, var69);
            }
         }

         Vec3 var71 = Entity.collideBoundingBox(var0, new Vec3(var67, var43, var69), var15, var3, List.of());
         boolean var58 = var43 != var71.y && var43 < 0.0;
         if (var23 > 0.0F && (var58 || var8) && (var67 != var71.x || var69 != var71.z)) {
            Vec3 var59 = Entity.collideBoundingBox(var0, new Vec3(0.0, (double)var23, 0.0), var15, var3, List.of());
            Vec3 var60 = Entity.collideBoundingBox(var0, new Vec3(var67, 0.0, var69), var15.move(var59), var3, List.of()).add(var59);
            if (var60.horizontalDistanceSqr() > var71.horizontalDistanceSqr()) {
               var71 = var60.add(Entity.collideBoundingBox(var0, new Vec3(0.0, -var60.y + var43, 0.0), var15.move(var60), var3, List.of()));
            }
         }

         var15 = var15.move(var71);
         var61 = var61.add(var71);
         var8 = var43 != var71.y && var43 < 0.0;
         if (var8) {
            var10 = 0.0;
         } else if (var71.y < 0.0) {
            var10 -= var71.y;
         }

         if (var67 != var71.x) {
            var41 = 0.0;
         }

         if (var69 != var71.z) {
            var45 = 0.0;
         }

         if (var43 != var71.y) {
            var43 = 0.0;
         }

         float var72 = var3.getBlockState(BlockPos.containing(var61)).getBlock().getSpeedFactor();
         if (var72 == 1.0F) {
            var72 = var3.getBlockState(BlockPos.containing(var61.x, var15.minY - 0.500001, var61.z)).getBlock().getSpeedFactor();
         }

         var41 *= (double)var72;
         var45 *= (double)var72;
         if (var32 != null) {
            var43 += (0.05 * (double)(var32.getAmplifier() + 1) - var43) * 0.2;
         } else {
            var43 -= var34 && var43 <= 0.0 ? Math.min(var25, 0.01) : var25;
         }

         var39 = new Vec3(var41 * (double)var49, var43 * (double)var31, var45 * (double)var49);
         var2.add(new LivingEntitySnapshot.MotionState(var61, var39, var8, var10, var12, var13, var1));
      }

      return var2;
   }

   private static Vec3 method_431__Vec3_1tpvibv(LivingEntity var0) {
      InterpolationHandler var1 = var0.getInterpolation();
      return var1.position();
   }

   private static float Ц(LivingEntity var0) {
      if (var0 == MC.player) {
         return var0.getYRot();
      } else {
         InterpolationHandler var1 = var0.getInterpolation();
         return var1.yRot();
      }
   }

   public static Vec3 Г(LivingEntity var0, float var1) {
      return var0.position()
         .add(0.0, (double)(var0.getBbHeight() / 2.0F + 0.5F), 0.0)
         .add(
            var0.calculateViewVector(((ResolvedEntityTransform)var0).getResolvedPitch(), ((ResolvedEntityTransform)var0).getResolvedYaw()).scale((double)var1)
         );
   }

   public static LivingEntitySnapshot.MotionState б(LivingEntity var0, int var1) {
      Level var2 = var0.level();
      boolean var3 = var0 == MC.player;
      LivingEntitySnapshot.InterpolationState var4 = Е2.get(var0.getId());
      int var5 = var0.attackStrengthTicker + var1;
      float var6 = var0 instanceof Player var7 ? var7.getCurrentItemAttackStrengthDelay() : 20.0F;
      double var29 = var0.fallDistance;
      Vec3 var9 = var3 ? var0.position() : method_431__Vec3_1tpvibv(var0);
      AABB var10 = var0.getBoundingBox().move(var9.subtract(var0.position()));
      Vec3 var11;
      if (var3) {
         var11 = var0.getDeltaMovement();
      } else if (var4 != null && var4.Еп.lengthSqr() > 0.0) {
         var11 = var4.Еп;
      } else {
         var11 = new Vec3(var0.getX() - var0.xo, var0.getY() - var0.yo, var0.getZ() - var0.zo);
      }

      boolean var12 = var4 != null && var4.л7;
      float var13 = Ц(var0);
      float var14 = method_431__float(var0);
      float var15;
      float var16;
      if (var4 != null && !var3) {
         var15 = var4.Аа;
         var16 = var4.Ас;
      } else {
         var15 = Mth.wrapDegrees(var0.getYRot() - var0.yRotO);
         var16 = var0.getXRot() - var0.xRotO;
      }

      double var17 = var0.getAttributeValue(Attributes.GRAVITY);
      boolean var19 = var0.hasEffect(MobEffects.SLOW_FALLING);
      boolean var20 = true;
      boolean var21 = false;

      for (int var22 = 0; var22 < var1; var22++) {
         double var23 = var19 && var11.y <= 0.0 ? Math.min(var17, 0.01) : var17;
         if (var20) {
            var13 += var15;
            var14 = Mth.clamp(var14 + var16, -90.0F, 90.0F);
            var15 *= 0.8F;
            var16 *= 0.8F;
            var11 = Ц(var11, var13, var14, var23, var12);
         } else {
            var11 = new Vec3(var11.x * 0.546, -var23 * 0.98, var11.z * 0.546);
         }

         Vec3 var25 = Entity.collideBoundingBox(var0, var11, var10, var2, List.of());
         var10 = var10.move(var25);
         var9 = var9.add(var25);
         boolean var26 = var11.x != var25.x;
         boolean var27 = var11.y != var25.y;
         boolean var28 = var11.z != var25.z;
         var21 = var27 && var11.y < 0.0;
         var11 = new Vec3(var26 ? 0.0 : var11.x, var27 ? 0.0 : var11.y, var28 ? 0.0 : var11.z);
         if (var21) {
            var29 = 0.0;
            var20 = false;
         } else if (var20 && var11.y > -0.5) {
            var29 = 1.0;
         } else if (var25.y < 0.0) {
            var29 -= var25.y;
         }
      }

      return new LivingEntitySnapshot.MotionState(var9, var11, var21, var29, var5, var6, var1);
   }

   private static Vec3 Ц(Vec3 var0, float var1, float var2, double var3, boolean var5) {
      Vec3 var6 = Vec3.directionFromRotation(var2, var1);
      if (var5) {
         var0 = var0.add(
            var6.x * 0.1 + (var6.x * 1.5 - var0.x) * 0.5, var6.y * 0.1 + (var6.y * 1.5 - var0.y) * 0.5, var6.z * 0.1 + (var6.z * 1.5 - var0.z) * 0.5
         );
      }

      float var7 = var2 * (float) (Math.PI / 180.0);
      double var8 = Math.sqrt(var6.x * var6.x + var6.z * var6.z);
      double var10 = var0.horizontalDistance();
      double var12 = Mth.square(Math.cos((double)var7));
      var0 = var0.add(0.0, var3 * (-1.0 + var12 * 0.75), 0.0);
      if (var0.y < 0.0 && var8 > 0.0) {
         double var14 = var0.y * -0.1 * var12;
         var0 = var0.add(var6.x * var14 / var8, var14, var6.z * var14 / var8);
      }

      if (var7 < 0.0F && var8 > 0.0) {
         double var17 = var10 * (double)(-Mth.sin((double)var7)) * 0.04;
         var0 = var0.add(-var6.x * var17 / var8, var17 * 3.2, -var6.z * var17 / var8);
      }

      if (var8 > 0.0) {
         var0 = var0.add((var6.x / var8 * var10 - var0.x) * 0.1, 0.0, (var6.z / var8 * var10 - var0.z) * 0.1);
      }

      return var0.multiply(0.99F, 0.98F, 0.99F);
   }

   private static float method_431__float(LivingEntity var0) {
      if (var0 == MC.player) {
         return var0.getXRot();
      } else {
         InterpolationHandler var1 = var0.getInterpolation();
         return var1.xRot();
      }
   }

   private LivingEntitySnapshot() {
      throw new UnsupportedOperationException(Еж_);
   }

   public static LivingEntitySnapshot.MotionState method_426__gj3bpRtHCNGJ1zmJ_wHzDkMSbXVGlwDVr_zg3q5m(LivingEntity var0, int var1) {
      return method_426__List_1wvunsu(var0, var1).getLast();
   }

   private static class InterpolationState {
      private Vec3 Еч;
      private Vec3 Еп = Vec3.ZERO;
      private float АН;
      private float АЩ;
      private float Аа;
      private float Ас;
      private int АА;
      private int Аг;
      private boolean л7;
   }

   public static class MotionState {
      private final Vec3 я;
      private final Vec3 field_35;
      private final boolean Нн;
      private final double ЗЬ;
      private final int сА;
      private final float сШ;
      private final int сг;

      public int method_32_44f() {
         return this.сА;
      }

      public int method_32_441() {
         return this.сг;
      }

      public Vec3 method_440__Vec3_1tpvibv() {
         return this.field_35;
      }

      public MotionState(Vec3 var1, Vec3 var2, boolean var3, double var4, int var6, float var7, int var8) {
         this.я = var1;
         this.field_35 = var2;
         this.Нн = var3;
         this.ЗЬ = var4;
         this.сА = var6;
         this.сШ = var7;
         this.сг = var8;
      }

      public double method_41d__double() {
         return this.ЗЬ;
      }

      public Vec3 method_417__Vec3_1tpvibv() {
         return this.я;
      }

      public float чя() {
         return this.сШ;
      }

      public boolean I5() {
         return this.Нн;
      }

      public float с(float var1) {
         return Mth.clamp(((float)this.сА + var1) / this.сШ, 0.0F, 1.0F);
      }
   }
}
