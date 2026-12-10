package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public final class AttackReadinessPredictor implements MinecraftAccess {
   private static final float IП = 6.0F;
   private static final float Iф = 1.5F;
   private static final float Iл = 0.92F;
   private static final double IД = -1.0E-5;
   private static final double IШ = 0.08;
   private static final double IР = 0.98;
   private static final double Iз = 0.99;
   private static final double Iр = 0.98;
   private static final double IГ = 0.99;
   private static final String Iт = new String("This is a utility class and cannot be instantiated");

   private AttackReadinessPredictor() {
      throw new UnsupportedOperationException(Iт);
   }

   public static int findEarliestAttackTick(
      LivingEntity target, boolean requireCritical, boolean allowGroundedCritical, boolean predictElytraTarget, float reach, int maxTicks
   ) {
      if (target != null && MC.player != null && maxTicks >= 0) {
         ElytraTargetModule var6 = DimasikClient.getInstance().getManagers().getModules().getElytraTarget();
         boolean var7 = DimasikClient.getInstance().getManagers().getModules().getAirStuck().isEnabled()
            || DimasikClient.getInstance().getManagers().getModules().getFreeCam().isEnabled();
         if (var7) {
            reach = 6.0F;
         }

         boolean var8 = MC.player.hasEffect(MobEffects.LEVITATION) || MC.player.hasEffect(MobEffects.BLINDNESS);
         boolean var9 = MC.player.isInLava() || MC.player.onClimbable() || MC.player.getAbilities().flying;
         boolean var10 = MC.player.isInWater() && !MC.options.keyJump.isDown();
         Vec3 var11 = MC.player.position();
         Vec3 var12 = target.position();
         Vec3 var13 = MC.player.getDeltaMovement();
         Vec3 var14 = target.getDeltaMovement();
         double var15 = var13.y;
         boolean var17 = MC.player.onGround();
         float var18 = (float)MC.player.fallDistance;
         Vec3 var19 = Vec3.ZERO;
         if (predictElytraTarget && var6.method_416__boolean(target)) {
            Vec3 var20 = var6.Ь(target);
            if (var20 != null) {
               var19 = var20.subtract(target.position());
            }
         }

         for (int var28 = 0; var28 <= maxTicks; var28++) {
            Vec3 var21 = var12.add(var19);
            boolean var22 = var11.distanceTo(var21) <= (double)reach;
            boolean var23 = MC.player.getAttackStrengthScale(1.5F + (float)var28) >= 0.92F;
            boolean var24 = var18 > 0.0F || !var17 && var15 < -1.0E-5;
            boolean var25 = var24 || !requireCritical || allowGroundedCritical && var17 && !MC.options.keyJump.isDown();
            boolean var26 = ((WebSlowdownState)MC.player).dimas$isInWeb() && var24;
            boolean var27 = MC.player.isEyeInFluid(FluidTags.WATER) || var25 || var9 || var8 || var10 || var7 || var26 || MC.player.isFallFlying();
            if (var22 && var23 && var27) {
               return var28;
            }

            if (var28 == maxTicks) {
               break;
            }

            var11 = var11.add(var13);
            var12 = var12.add(var14);
            if (!var17) {
               var15 = (var15 - 0.08) * 0.98;
               var13 = new Vec3(var13.x, var15, var13.z);
               if (var15 < 0.0) {
                  var18 += (float)(-var15);
               }
            }

            var14 = var14.multiply(0.99, 0.98, 0.99);
         }

         return -1;
      } else {
         return -1;
      }
   }
}
