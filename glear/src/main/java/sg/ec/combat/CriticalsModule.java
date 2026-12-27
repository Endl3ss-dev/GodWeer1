package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;

public class CriticalsModule extends Module {
   private static final float Дщ = 0.001F;
   private static final double Щц = 0.0;
   private final MultiToggleSetting activationConditionsSetting;
   private final BooleanSetting attackAccelerationSetting;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private boolean хШ;
   private static final String MODULE_NAME = new String("Criticals");
   private static final String MODULE_DESCRIPTION = new String("Позволяет наносить критические удары");
   private static final String Зы诶 = new String("Работать если");
   private static final String ЗыБ = new String("В паутине");
   private static final String Зы西 = new String("С плавным падением");
   private static final String ЗыК = new String("Ускорение ударов");
   private static final String Зы弟 = new String("С плавным падением");
   private static final String ЗыО = new String("В паутине");
   private static final double ЗыВ = 1.0E-9;
   private static final double ЗыЬ = 0.001F;
   private static final double ЗыУ = 0.001F;
   private static final String Зыб = new String("С плавным падением");
   private static final float ЗыС = 2.5F;
   private static final double Зыд = -0.085F;
   private static final double ЗыИ = -0.15F;
   private static final float Зы9 = 0.6F;
   private static final String Зык = new String("С плавным падением");

   private void ЖХ(PlayerTickEvent var1) {
      if (MC.player == null || MC.level == null) {
         this.method_41b_43f__void();
      } else if (MC.player.isFallFlying() || MC.player.isInWater() || MC.player.isInLava()) {
         this.method_41b_43f__void();
      } else if (DimasikClient.getInstance().getManagers().getModules().getAttackAura().method_420__LivingEntity_2zo57r() == null) {
         this.method_41b_43f__void();
      } else {
         this.method_41b_30__void();
      }
   }

   private boolean method_39_43c() {
      if (MC.player != null && MC.level != null) {
         if (((WebSlowdownState)MC.player).dimas$isInWeb()) {
            return true;
         } else {
            AABB var1 = MC.player.getBoundingBox();
            int var2 = Mth.floor(var1.minX);
            int var3 = Mth.floor(var1.minY);
            int var4 = Mth.floor(var1.minZ);
            int var5 = Mth.floor(var1.maxX);
            int var6 = Mth.floor(var1.maxY);
            int var7 = Mth.floor(var1.maxZ);
            MutableBlockPos var8 = new MutableBlockPos();

            for (int var9 = var2; var9 <= var5; var9++) {
               for (int var10 = var3; var10 <= var6; var10++) {
                  for (int var11 = var4; var11 <= var7; var11++) {
                     if (MC.level.getBlockState(var8.set(var9, var10, var11)).is(Blocks.COBWEB)) {
                        return true;
                     }
                  }
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public void onEnable() {
      this.хШ = false;
   }

   public CriticalsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.activationConditionsSetting = new MultiToggleSetting(Зы诶, new SettingOption(ЗыБ, true), new SettingOption(Зы西, true));
      this.attackAccelerationSetting = new BooleanSetting(ЗыК, false).visibleWhen(() -> this.activationConditionsSetting.isSelected(Зык));
      this.attackEntityEventListener = this::method_35;
      this.playerTickEventListener = this::ЖХ;
      this.addSettings(new Setting[]{this.activationConditionsSetting, this.attackAccelerationSetting});
   }

   /**
    * sk 26.2 {@code CriticalsModule.usesSlowFallingMode}: the same conditions minus one. sk also
    * requires {@code !player.isFallFlying()}, so the slow-fall crit route does not claim the player
    * while gliding. AttackAura uses this flag to decide whether the per-tick attack has to wait for
    * the end-of-tick pass; without the elytra exclusion the elytra branch and the post-tick pass
    * could both fire, spending two swings on one attack.
    */
   public boolean method_39_423() {
      return this.isEnabled()
         && this.activationConditionsSetting.isSelected(Зы弟)
         && MC.player != null
         && MC.player.hasEffect(MobEffects.SLOW_FALLING)
         && !MC.player.isFallFlying();
   }

   private void method_41b_43f__void() {
      if (this.хШ) {
         TickRateScale.setBaseScale(1.0F);
         this.хШ = false;
      }
   }

   private void Лк() {
      if (MC.player.fallDistance <= 0.0) {
         MC.player.fallDistance = 0.001F;
      }
   }

   @Override
   public void onDisable() {
      this.method_41b_43f__void();
   }

   private void method_41b_30__void() {
      if (!this.attackAccelerationSetting.getValue() || !this.activationConditionsSetting.isSelected(Зыб)) {
         this.method_41b_43f__void();
      } else if (MC.player.hasEffect(MobEffects.SLOW_FALLING) && !MC.player.onGround()) {
         AttackAuraModule var1 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
         if (var1 != null && var1.method_420__LivingEntity_2zo57r() != null) {
            if (MC.player.distanceTo(var1.method_420__LivingEntity_2zo57r()) > 2.5F) {
               this.method_41b_43f__void();
            } else {
               double var2 = MC.player.getDeltaMovement().y;
               if (var2 <= -0.085F && var2 >= -0.15F) {
                  TickRateScale.setBaseScale(0.6F);
                  this.хШ = true;
               } else {
                  this.method_41b_43f__void();
               }
            }
         } else {
            this.method_41b_43f__void();
         }
      } else {
         this.method_41b_43f__void();
      }
   }

   private void method_35(AttackEntityEvent var1) {
      if (var1.getStage() == AttackEntityEvent.Stage.PRE
         && MC.player != null
         && MC.level != null
         && var1.getTarget() instanceof LivingEntity
         && !MC.player.isFallFlying()
         && !MC.player.isInWater()
         && !MC.player.isInLava()) {
         double var2 = MC.player.getX();
         double var4 = MC.player.getY();
         double var6 = MC.player.getZ();
         if (this.activationConditionsSetting.isSelected(ЗыО) && this.method_39_43c()) {
            MC.player.connection.send(new Pos(var2, var4 - 1.0E-9, var6, false, MC.player.horizontalCollision));
            if (MC.player.fallDistance <= 0.0) {
               MC.player.fallDistance = 0.001F;
            }
         }
      }
   }
}
