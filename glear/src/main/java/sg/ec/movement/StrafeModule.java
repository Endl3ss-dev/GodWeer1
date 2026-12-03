package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class StrafeModule extends Module {
   private final ModeSetting typeSetting;
   private final ModeSetting modeSetting;
   private final SliderSetting speedSetting;
   private final BooleanSetting pullSetting;
   private final BooleanSetting Н7;
   private final BooleanSetting damageBoostSetting;
   private final SliderSetting boostStrengthSetting;
   private final BooleanSetting entityBoostSetting;
   private final SliderSetting entityStrengthSetting;
   private final BooleanSetting targetPredictionSetting;
   private final SliderSetting predictionDistanceSetting;
   private final BooleanSetting jumpBoostSetting;
   private final SliderSetting jumpStrengthSetting;
   private boolean Пц;
   private long хБ;
   private boolean фЕ;
   private final EventListener<PlayerSyncEvent> playerSyncEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private static final String MODULE_NAME = new String("Strafe");
   private static final String MODULE_DESCRIPTION = new String("Быстрое перемещение");
   private static final String НлХ = new String("Тип");
   private static final String Нл1 = new String("MetaHvH");
   private static final String Нлн = new String("Meta Strafe");
   private static final String Нл_ = new String("Режим");
   private static final String Нл0 = new String("Smart");
   private static final String Нлу = new String("Custom");
   private static final String НлI = new String("Скорость");
   private static final float Нлы = 0.8F;
   private static final float Нлш = 0.3F;
   private static final float Нлц = 1.5F;
   private static final float НДЕ = 0.01F;
   private static final String НДЗ = new String("Притягивание");
   private static final String НДН = new String("Ускорение таймера");
   private static final String НДЩ = new String("Буст с дамагом");
   private static final String НДа = new String("Сила буста");
   private static final float НДс = 0.01F;
   private static final String НДх = new String("Буст от энтити");
   private static final String НД必 = new String("Сила энтити");
   private static final float НДП = 0.5F;
   private static final float НДф = 0.1F;
   private static final float НДл = 0.01F;
   private static final String НДД = new String("Предикт цели");
   private static final String НДШ = new String("Дистанция предикта");
   private static final float НДР = 6.0F;
   private static final float НДз = 0.1F;
   private static final String НДр = new String("Буст прыжка");
   private static final String НДГ = new String("Сила прыжка");
   private static final float НДт = 1.5F;
   private static final float НДА = 1.5F;
   private static final float НДг = 0.05F;
   private static final String НДЖ = new String("MetaHvH");
   private static final float НДЭ = 0.19F;
   private static final float НДЙ = 0.25F;
   private static final float НДФ = 0.37F;
   private static final float НДЮ = 0.46F;
   private static final float НДъ = 0.7F;
   private static final float НДЛ = 0.75F;
   private static final float НДO = 0.05F;
   private static final float НДТ = 0.1F;
   private static final String НДЧ = new String("Meta Strafe");
   private static final String НДв = new String("Smart");
   private static final String НДж = new String("Custom");
   private static final float НДщ = 0.2245F;
   private static final float НД7 = 0.0055F;
   private static final double НДl = 0.004999F;
   private static final float НДо = 1.03F;
   private static final double НДЪ = 0.1;
   private static final double НДй = 0.08;
   private static final float НДЯ = 0.2245F;
   private static final long НДЦ = 50L;
   private static final float НД4 = 0.365F;
   private static final float НДя = 1.65F;
   private static final float НД5 = 1.41F;
   private static final float НДэ = 1.21F;
   private static final float НД2 = 0.66F;
   private static final String НД6 = new String("Шар CHAMPION");
   private static final float НД8 = 1.05F;
   private static final String НДю = new String("Шар KING");
   private static final float НДм = 1.1F;
   private static final String НДь = new String("Шар GOD");
   private static final float НДи = 1.15F;
   private static final String НДе = new String("Шар YT");
   private static final String НДМ = new String("Шар HELPER");
   private static final String НДч = new String("Шар Скорости");
   private static final float НДп = 1.2F;
   private static final String НДЫ = new String("Шлем GLADIATOR");
   private static final String НД诶 = new String("Шлем Мага");
   private static final float НДБ = 1.15F;
   private static final float НД西 = -45.0F;
   private static final float НДК = 45.0F;
   private static final float НД弟 = 45.0F;
   private static final float НДО = -45.0F;
   private static final float НДВ = -1.0F;
   private static final float НДЬ = 90.0F;
   private static final float НДУ = -45.0F;
   private static final float НДб = 45.0F;
   private static final float НДС = 45.0F;
   private static final float НДд = -45.0F;
   private static final float НДИ = -1.0F;
   private static final float НД9 = 90.0F;
   private static final double НДк = 2.0;
   private static final double НД3 = 0.199;
   private static final double НД衣 = 0.199;
   private static final float НДХ = 90.0F;
   private static final double НД1 = 0.3;
   private static final double НДн = 0.3;
   private static final double НД_ = 0.3;
   private static final double НД0 = 0.3;
   private static final double НДу = 0.3;
   private static final double НДI = 0.1;
   private static final double НДы = 0.3;
   private static final double НДш = 0.3;
   private static final double НДц = 1.1;
   private static final double НШЕ = 0.3;
   private static final String НШЗ = new String("Meta Strafe");
   private static final String НШН = new String("Meta Strafe");
   private static final String НШЩ = new String("Meta Strafe");
   private static final String НШа = new String("Meta Strafe");
   private static final String НШс = new String("Meta Strafe");
   private static final String НШх = new String("Meta Strafe");
   private static final String НШ必 = new String("Meta Strafe");
   private static final String НШП = new String("Meta Strafe");
   private static final String НШф = new String("Meta Strafe");
   private static final String НШл = new String("Meta Strafe");
   private static final String НШД = new String("Meta Strafe");
   private static final String НШШ = new String("Custom");
   private static final String НШР = new String("Meta Strafe");

   private void method_30(float var1, float var2) {
      if (this.damageBoostSetting.getValue() && MC.player.hurtTime > 0) {
         float var3 = this.boostStrengthSetting.getValue();
         var1 *= var3;
         var2 *= var3;
      }

      boolean var8 = MC.player.onGround();
      boolean sx = MC.options.keyJump.isDown();
      long sxx = System.currentTimeMillis();
      if (var8 && sx && !this.Пц) {
         if (this.фЕ) {
            this.фЕ = false;
         } else {
            this.хБ = sxx + 50L;
         }
      }

      if (var8 && !sx) {
         this.фЕ = true;
      }

      if (this.jumpBoostSetting.getValue() && sxx < this.хБ) {
         float sxxx = this.jumpStrengthSetting.getValue();
         var2 *= sxxx;
         var1 *= sxxx;
      }

      if (sx && !this.Ъе()) {
         this.шШ(var2);
      }

      if (var8 && !this.Ъе()) {
         this.шШ(var1);
      }

      this.Пц = var8 && sx;
   }

   private float ЖР() {
      AttackAuraModule var1 = this.method_416__AttackAuraModule_1jwj91e();
      return this.targetPredictionSetting.getValue() && var1 != null && var1.isEnabled() && var1.method_420__LivingEntity_2zo57r() != null
         ? this.П(var1.method_420__LivingEntity_2zo57r())
         : MC.player.getYRot();
   }

   private void Ьд() {
      if (FlightMovementHelper.method_37_42d() && !MC.player.isInWater() && !MC.player.isFallFlying()) {
         MobEffectInstance var1 = MC.player.getEffect(MobEffects.SPEED);
         MobEffectInstance var2 = MC.player.getEffect(MobEffects.SLOWNESS);
         String var3 = MC.player.getOffhandItem().getHoverName().getString();
         ItemStack var4 = MC.player.getItemBySlot(EquipmentSlot.HEAD);
         String var5 = var4.getHoverName().getString();
         float var6 = this.Щ(var1, var2, var3, var5);
         this.method_30(var6 - 0.2245F, var6);
      } else {
         this.Пц = MC.player.onGround();
         this.хБ = 0L;
         this.фЕ = true;
      }
   }

   private void шO(PlayerTickEvent var1) {
      if (this.typeSetting.is(НДЧ) && MC.player != null && MC.level != null) {
         if (this.modeSetting.is(НДв)) {
            this.Ьд();
         }

         if (this.modeSetting.is(НДж)) {
            if (!FlightMovementHelper.method_37_42d() || MC.player.isInWater() || MC.player.isFallFlying()) {
               this.Пц = MC.player.onGround();
               this.хБ = 0L;
               this.фЕ = true;
               if (this.Н7.getValue()) {
                  TickRateScale.setBaseScale(1.0F);
               }

               return;
            }

            float var2 = this.speedSetting.getValue() - 0.2245F;
            float var3 = this.speedSetting.getValue() - 0.0055F;
            this.method_30(var2, var3);
         }

         LivingEntity var8 = this.method_38();
         if (!MC.player.horizontalCollision
            && !this.ЪЗ()
            && MC.player.getEffect(MobEffects.SLOWNESS) == null
            && this.pullSetting.getValue()
            && var8 == null
            && !this.Ъе()) {
            Vec3 var9 = MC.player.getDeltaMovement();
            MC.player.setDeltaMovement(var9.x, var9.y - 0.004999F, var9.z);
         }

         if (MC.player.getDeltaMovement().y < 0.0 && this.Н7.getValue() && var8 == null && !this.Ъе()) {
            TickRateScale.setBaseScale(1.03F);
         } else if (this.Н7.getValue()) {
            TickRateScale.setBaseScale(1.0F);
         }

         if (this.entityBoostSetting.getValue() && !this.Ъе()) {
            AABB var10 = MC.player.getBoundingBox().inflate(0.1);
            boolean var4 = false;

            for (Entity var6 : MC.level.entitiesForRendering()) {
               if (var6 != MC.player
                  && !(var6 instanceof ArmorStand)
                  && (var6 instanceof LivingEntity || var6 instanceof Boat)
                  && var10.intersects(var6.getBoundingBox())) {
                  var4 = true;
                  break;
               }
            }

            double[] var11 = this.Ж(0.08 * (double)(var4 ? 1 : 0));
            double var12 = (double)this.entityStrengthSetting.getValue().floatValue();
            MC.player.push(var11[0] * var12, 0.0, var11[1] * var12);
         }
      }
   }

   private float Щ(MobEffectInstance var1, MobEffectInstance var2, String var3, String var4) {
      float var5 = 0.365F;
      if (var1 != null) {
         int var6 = var1.getAmplifier();
         if (var6 == 2) {
            var5 *= 1.65F;
         } else if (var6 == 1) {
            var5 *= 1.41F;
         } else if (var6 == 0) {
            var5 *= 1.21F;
         }
      }

      if (var2 != null) {
         var5 *= 0.66F;
      }

      if (var3 != null) {
         if (var3.contains(НД6)) {
            var5 *= 1.05F;
         }

         if (var3.contains(НДю)) {
            var5 *= 1.1F;
         }

         if (var3.contains(НДь)) {
            var5 *= 1.15F;
         }

         if (var3.contains(НДе) || var3.contains(НДМ) || var3.contains(НДч)) {
            var5 *= 1.2F;
         }
      }

      if (var4 != null && (var4.contains(НДЫ) || var4.contains(НД诶))) {
         var5 *= 1.15F;
      }

      return var5;
   }

   private float П(LivingEntity var1) {
      Vec3 var2 = var1.position();
      double var3 = var2.x - MC.player.getX();
      double var5 = var2.y + (double)var1.getEyeHeight(var1.getPose()) / 2.0 - (MC.player.getY() + (double)MC.player.getEyeHeight(MC.player.getPose()));
      double var7 = var2.z - MC.player.getZ();
      Vec3 var9 = new Vec3(var3, var5, var7);
      if (!MC.player.isFallFlying()) {
         boolean var10 = FlightMovementHelper.method_37_42d();
         boolean var11 = Math.abs(var2.x - var1.xo) > 0.199 || Math.abs(var2.z - var1.zo) > 0.199;
         if (var10 && var11) {
            float var12 = var1.getYRot();
            float var13 = var1.getXRot();
            double var14 = -Math.sin(Math.toRadians((double)var12)) * Math.cos(Math.toRadians((double)var13));
            double var16 = -Math.sin(Math.toRadians((double)var13));
            double var18 = Math.cos(Math.toRadians((double)var12)) * Math.cos(Math.toRadians((double)var13));
            var9 = var9.add(new Vec3(var14, var16, var18).scale((double)this.predictionDistanceSetting.getValue().floatValue()));
         }
      }

      return (float)Math.toDegrees(Math.atan2(var9.z, var9.x)) - 90.0F;
   }

   private double[] Ж(double var1) {
      Vec2 var3 = MC.player.input.getMoveVector();
      float var4 = var3.y;
      float var5 = var3.x;
      float var6 = this.ЖР();
      if (var4 != 0.0F) {
         if (var5 > 0.0F) {
            var6 += var4 > 0.0F ? -45.0F : 45.0F;
         } else if (var5 < 0.0F) {
            var6 += var4 > 0.0F ? 45.0F : -45.0F;
         }

         var5 = 0.0F;
         if (var4 > 0.0F) {
            var4 = 1.0F;
         } else if (var4 < 0.0F) {
            var4 = -1.0F;
         }
      }

      double var7 = Math.toRadians((double)(var6 + 90.0F));
      double var9 = Math.sin(var7);
      double var11 = Math.cos(var7);
      return new double[]{(double)var4 * var1 * var11 + (double)var5 * var1 * var9, (double)var4 * var1 * var9 - (double)var5 * var1 * var11};
   }

   private boolean Ъе() {
      return MC.player.isInWater() || MC.player.isInLava() || MC.player.isFallFlying();
   }

   public StrafeModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.typeSetting = new ModeSetting(НлХ, new SettingOption(Нл1), new SettingOption(Нлн));
      this.modeSetting = new ModeSetting(Нл_, new SettingOption(Нл0), new SettingOption(Нлу)).visibleWhen(() -> this.typeSetting.is(НШР));
      this.speedSetting = new SliderSetting(НлI, 0.8F, 0.3F, 1.5F).withStep(0.01F).visibleWhen(() -> this.typeSetting.is(НШД) && this.modeSetting.is(НШШ));
      this.pullSetting = new BooleanSetting(НДЗ, false).visibleWhen(() -> this.typeSetting.is(НШл));
      this.Н7 = new BooleanSetting(НДН, false).visibleWhen(() -> this.typeSetting.is(НШф));
      this.damageBoostSetting = new BooleanSetting(НДЩ, false).visibleWhen(() -> this.typeSetting.is(НШП));
      this.boostStrengthSetting = new SliderSetting(НДа, 1.0F, 1.0F, 2.0F)
         .withStep(0.01F)
         .visibleWhen(() -> this.typeSetting.is(НШ必) && this.damageBoostSetting.getValue());
      this.entityBoostSetting = new BooleanSetting(НДх, false).visibleWhen(() -> this.typeSetting.is(НШх));
      this.entityStrengthSetting = new SliderSetting(НД必, 0.5F, 0.1F, 1.0F)
         .withStep(0.01F)
         .visibleWhen(() -> this.typeSetting.is(НШс) && this.entityBoostSetting.getValue());
      this.targetPredictionSetting = new BooleanSetting(НДД, false).visibleWhen(() -> this.typeSetting.is(НШа));
      this.predictionDistanceSetting = new SliderSetting(НДШ, 1.0F, 1.0F, 6.0F)
         .withStep(0.1F)
         .visibleWhen(() -> this.typeSetting.is(НШЩ) && this.targetPredictionSetting.getValue());
      this.jumpBoostSetting = new BooleanSetting(НДр, true).visibleWhen(() -> this.typeSetting.is(НШН));
      this.jumpStrengthSetting = new SliderSetting(НДГ, 1.5F, 1.0F, 1.5F)
         .withStep(0.05F)
         .visibleWhen(() -> this.typeSetting.is(НШЗ) && this.jumpBoostSetting.getValue());
      this.фЕ = true;
      this.playerSyncEventListener = this::l;
      this.playerTickEventListener = this::шO;
      this.addSettings(
         new Setting[]{
            this.typeSetting,
            this.modeSetting,
            this.speedSetting,
            this.pullSetting,
            this.Н7,
            this.damageBoostSetting,
            this.boostStrengthSetting,
            this.entityBoostSetting,
            this.entityStrengthSetting,
            this.targetPredictionSetting,
            this.predictionDistanceSetting,
            this.jumpBoostSetting,
            this.jumpStrengthSetting
         }
      );
   }

   private void шШ(float var1) {
      Vec2 var2 = MC.player.input.getMoveVector();
      float var3 = var2.y;
      float var4 = var2.x;
      float var5 = this.ЖР();
      if (var3 == 0.0F && var4 == 0.0F) {
         MC.player.setDeltaMovement(0.0, MC.player.getDeltaMovement().y, 0.0);
      } else {
         if (var3 != 0.0F) {
            if (var4 > 0.0F) {
               var5 += var3 > 0.0F ? -45.0F : 45.0F;
            } else if (var4 < 0.0F) {
               var5 += var3 > 0.0F ? 45.0F : -45.0F;
            }

            var4 = 0.0F;
            var3 = var3 > 0.0F ? 1.0F : -1.0F;
         }

         double var6 = Math.toRadians((double)(var5 + 90.0F));
         double var8 = (double)(var3 * var1) * Math.cos(var6) + (double)(var4 * var1) * Math.sin(var6);
         double var10 = (double)(var3 * var1) * Math.sin(var6) - (double)(var4 * var1) * Math.cos(var6);
         MC.player.setDeltaMovement(var8, MC.player.getDeltaMovement().y, var10);
      }
   }

   private AttackAuraModule method_416__AttackAuraModule_1jwj91e() {
      return DimasikClient.getInstance() != null
            && DimasikClient.getInstance().getManagers() != null
            && DimasikClient.getInstance().getManagers().getModules() != null
         ? DimasikClient.getInstance().getManagers().getModules().getAttackAura()
         : null;
   }

   private LivingEntity method_38() {
      AttackAuraModule var1 = this.method_416__AttackAuraModule_1jwj91e();
      return var1 != null && var1.isEnabled() ? var1.method_420__LivingEntity_2zo57r() : null;
   }

   @Override
   public void onDisable() {
      TickRateScale.setBaseScale(1.0F);
      this.Пц = false;
      this.хБ = 0L;
      this.фЕ = true;
      super.onDisable();
   }

   private boolean ЪЗ() {
      if (MC.level != null && MC.player != null) {
         double var1 = MC.player.getX();
         double var3 = MC.player.getY();
         double var5 = MC.player.getZ();
         double var7 = (double)MC.player.getBbHeight();
         AABB var9 = new AABB(var1 - 0.3, var3, var5 - 0.3, var1 + 0.3, var3 + var7, var5 + 0.3);
         AABB var10 = new AABB(var1 - 0.3, var3 + var7 + 0.1, var5 - 0.3, var1 + 0.3, var3 + var7 + 1.1, var5 + 0.3);
         boolean var11 = true;

         for (VoxelShape var13 : MC.level.getBlockCollisions(MC.player, var9)) {
            if (!var13.isEmpty()) {
               var11 = false;
               break;
            }
         }

         boolean var15 = false;

         for (VoxelShape var14 : MC.level.getBlockCollisions(MC.player, var10)) {
            if (!var14.isEmpty()) {
               var15 = true;
               break;
            }
         }

         return var11 && var15;
      } else {
         return false;
      }
   }

   public void l(PlayerSyncEvent var1) {
      if (MC.player != null
         && this.typeSetting.is(НДЖ)
         && !MC.player.isFallFlying()
         && (!MC.player.isInWater() || !MC.player.isSwimming())
         && FlightMovementHelper.method_37_42d()) {
         float var2 = 0.19F;
         MobEffectInstance var3 = MC.player.getEffect(MobEffects.SPEED);
         if (var3 != null) {
            int var4 = var3.getAmplifier();
            switch (var4) {
               case 0:
                  var2 = 0.25F;
                  break;
               case 1:
                  var2 = 0.37F;
                  break;
               case 2:
                  var2 = 0.46F;
                  break;
               case 3:
                  var2 = 0.7F;
                  break;
               default:
                  var2 = 0.75F + (float)(var4 - 3) * 0.05F;
            }
         }

         if (MC.options.keyJump.isDown()) {
            var2 += 0.1F;
         }

         FlightMovementHelper.Э((double)var2);
      }
   }
}
