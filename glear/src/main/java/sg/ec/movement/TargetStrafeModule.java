package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoulSandBlock;
import net.minecraft.world.phys.Vec3;

public class TargetStrafeModule extends Module {
   private final SliderSetting distanceSetting;
   private final SliderSetting speedSetting;
   private final BooleanSetting damageBoostSetting;
   private final SliderSetting boostAmountSetting;
   private final SliderSetting boostDurationSetting;
   private final BooleanSetting keepTargetSetting;
   private float Ш8;
   private LivingEntity Э;
   private final TargetStrafeModule.StrafeState field_417__TargetStrafeModule_K0Wxs0mRuCZeUOxW_1dxjt7t;
   private String лс;
   private final StrafeSpeedController field_417__B81sDd54p7WgmD8F_yyk149;
   private final List<Packet<?>> ЗЦ;
   private final EventListener<PlayerMoveEvent> playerMoveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private static final String MODULE_NAME = new String("TargetStrafe");
   private static final String MODULE_DESCRIPTION = new String("Стрейф вокруг цели ауры");
   private static final String аФ诶 = new String("Дистанция");
   private static final float аФБ = 0.1F;
   private static final float аФ西 = 6.0F;
   private static final float аФК = 0.05F;
   private static final String аФ弟 = new String("Скорость");
   private static final float аФО = -0.1F;
   private static final float аФВ = 0.5F;
   private static final float аФЬ = 0.01F;
   private static final String аФУ = new String("Буст с дамагом");
   private static final String аФб = new String("Значение буста");
   private static final float аФС = 1.5F;
   private static final float аФд = 0.1F;
   private static final float аФИ = 5.0F;
   private static final float аФ9 = 0.05F;
   private static final String аФк = new String("Время буста");
   private static final float аФ3 = 10.0F;
   private static final float аФ衣 = 20.0F;
   private static final String аФХ = new String("Сохранять цель");
   private static final float аФ1 = -1.0F;
   private static final float аФн = -1.0F;
   private static final long аФ_ = 100L;
   private static final float аФ0 = 10.0F;
   private static final double аФу = 90.0;

   private boolean method_31_413() {
      return MC.player == null || MC.level == null || MC.player.isShiftKeyDown() || MC.player.isFallFlying() || MC.player.isInWater() || MC.player.isInLava();
   }

   private void мГ(PacketReceiveEvent var1) {
      if (MC.player != null && MC.level != null) {
         this.field_417__TargetStrafeModule_K0Wxs0mRuCZeUOxW_1dxjt7t.нЭ(var1);
         if (var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
            this.field_417__B81sDd54p7WgmD8F_yyk149.method_435__void(0.0);
         }
      }
   }

   private void э(PacketSendEvent var1) {
      if (MC.player != null
         && MC.level != null
         && var1.getPacket() instanceof ServerboundPlayerCommandPacket var2
         && (var2.getAction() == Action.START_SPRINTING || var2.getAction() == Action.STOP_SPRINTING)
         && !this.ЗЦ.remove(var1.getPacket())) {
         boolean var4 = DimasikClient.getInstance().getServices().getOutgoingPlayerState().isSprinting();
         if (this.method_31_419() && var4 != this.field_417__B81sDd54p7WgmD8F_yyk149.ХП()) {
            var1.setCancelled(true);
            this.мн(this.field_417__B81sDd54p7WgmD8F_yyk149.ХП());
         } else if (this.field_417__B81sDd54p7WgmD8F_yyk149.Х0()) {
            var1.setCancelled(true);
            this.мн(!var4);
            this.field_417__B81sDd54p7WgmD8F_yyk149.method_34_446(false);
         }
      }
   }

   private boolean method_39(LivingEntity var1) {
      AttackAuraModule var2 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
      return this.keepTargetSetting.getValue() && var1 != null && this.лс != null && var2 != null && var2.isEnabled();
   }

   private boolean Ю(BlockPos var1) {
      return MC.level.getBlockState(var1).is(Blocks.COBWEB) || MC.level.getBlockState(var1.below()).getBlock() instanceof SoulSandBlock;
   }

   private void мO(PlayerTickEvent var1) {
      if (MC.player.onGround() && !MC.options.keyJump.isDown() && this.Э != null && this.Э.isAlive()) {
         MC.player.jumpFromGround();
      }
   }

   private boolean method_31_442() {
      return !MC.player.getAbilities().flying && !MC.player.hasEffect(MobEffects.LEVITATION);
   }

   private LivingEntity Й(LivingEntity var1) {
      for (Entity var3 : MC.level.entitiesForRendering()) {
         if (var3 instanceof Player && var3.getName().getString().equalsIgnoreCase(this.лс)) {
            return (LivingEntity)var3;
         }
      }

      return var1;
   }

   @Override
   public void onEnable() {
      this.field_417__B81sDd54p7WgmD8F_yyk149.method_435__void(0.0);
      this.Э = null;
      super.onEnable();
   }

   private boolean Й(BlockPos var1, BlockPos var2) {
      return MC.level.getBlockState(var1).isAir() && MC.level.getBlockState(var2).is(Blocks.WATER);
   }

   public TargetStrafeModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.distanceSetting = new SliderSetting(аФ诶, 1.0F, 0.1F, 6.0F).withStep(0.05F);
      this.speedSetting = new SliderSetting(аФ弟, 0.0F, -0.1F, 0.5F).withStep(0.01F);
      this.damageBoostSetting = new BooleanSetting(аФУ, true);
      this.boostAmountSetting = new SliderSetting(аФб, 1.5F, 0.1F, 5.0F).withStep(0.05F).visibleWhen(this.damageBoostSetting::getValue);
      this.boostDurationSetting = new SliderSetting(аФк, 10.0F, 1.0F, 20.0F).withStep(1.0F).visibleWhen(this.damageBoostSetting::getValue);
      this.keepTargetSetting = new BooleanSetting(аФХ, true);
      this.Ш8 = 1.0F;
      this.field_417__TargetStrafeModule_K0Wxs0mRuCZeUOxW_1dxjt7t = new TargetStrafeModule.StrafeState();
      this.лс = "";
      this.field_417__B81sDd54p7WgmD8F_yyk149 = new StrafeSpeedController();
      this.ЗЦ = new ArrayList<>();
      this.playerMoveEventListener = this::б;
      this.playerTickEventListener = this::мO;
      this.packetReceiveEventListener = this::мГ;
      this.packetSendEventListener = this::э;
      this.addSettings(
         new Setting[]{
            this.distanceSetting, this.speedSetting, this.keepTargetSetting, this.damageBoostSetting, this.boostAmountSetting, this.boostDurationSetting
         }
      );
   }

   private void мн(boolean var1) {
      ServerboundPlayerCommandPacket var2 = new ServerboundPlayerCommandPacket(MC.player, var1 ? Action.START_SPRINTING : Action.STOP_SPRINTING);
      this.ЗЦ.add(var2);
      MC.player.connection.send(var2);
   }

   private void б(PlayerMoveEvent var1) {
      if (MC.player != null && MC.level != null && MC.player.tickCount >= 10) {
         boolean var2 = MC.options.keyLeft.isDown();
         boolean var3 = MC.options.keyRight.isDown();
         LivingEntity var4 = this.method_43b__LivingEntity_2zo57r();
         if (var4 != null) {
            this.лс = var4.getName().getString();
         }

         if (this.method_39(var4)) {
            this.Э = this.Й(this.Э);
         } else {
            this.Э = var4;
         }

         if (this.Э != null && this.Э.isAlive() && this.Э.getHealth() > 0.0F) {
            if (MC.player.horizontalCollision) {
               this.Ш8 *= -1.0F;
            }

            if (var2) {
               this.Ш8 = 1.0F;
            }

            if (var3) {
               this.Ш8 = -1.0F;
            }

            double var5 = Math.atan2(MC.player.getZ() - this.Э.getZ(), MC.player.getX() - this.Э.getX());
            double var7 = Math.hypot(MC.player.getDeltaMovement().x, MC.player.getDeltaMovement().z);
            var5 += var7 / (double)Math.max(MC.player.distanceTo(this.Э), this.distanceSetting.getMinimum()) * (double)this.Ш8;
            double var9 = this.Э.getX() + (double)this.distanceSetting.getValue().floatValue() * Math.cos(var5);
            double var11 = this.Э.getZ() + (double)this.distanceSetting.getValue().floatValue() * Math.sin(var5);
            double var13 = this.Й(MC.player, var9, var11);
            this.field_417__TargetStrafeModule_K0Wxs0mRuCZeUOxW_1dxjt7t.method_430__boolean(this.boostDurationSetting.getValue().longValue() * 100L);
            float var15 = this.boostAmountSetting.getValue() / 10.0F;
            double var16 = this.field_417__B81sDd54p7WgmD8F_yyk149
                  .у(var1, this.damageBoostSetting.getValue(), this.field_417__TargetStrafeModule_K0Wxs0mRuCZeUOxW_1dxjt7t.ЭЧ(), true, var15)
               + (double)this.speedSetting.getValue().floatValue();
            Vec3 var18 = var1.getMovement();
            var1.setMovement(new Vec3(var16 * -Math.sin(Math.toRadians(var13)), var18.y, var16 * Math.cos(Math.toRadians(var13))));
            this.field_417__B81sDd54p7WgmD8F_yyk149.弟(Math.hypot(var1.getMovement().x, var1.getMovement().z));
         }
      }
   }

   private LivingEntity method_43b__LivingEntity_2zo57r() {
      AttackAuraModule var1 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
      return var1 != null && var1.isEnabled() ? var1.method_420__LivingEntity_2zo57r() : null;
   }

   private double Й(LivingEntity var1, double var2, double var4) {
      return Math.toDegrees(Math.atan2(var4 - var1.getZ(), var2 - var1.getX())) - 90.0;
   }

   public boolean method_31_419() {
      if (this.method_31_413()) {
         return false;
      } else {
         BlockPos var1 = MC.player.blockPosition();
         BlockPos var2 = var1.above();
         BlockPos var3 = var1.below();
         return this.Й(var2, var3) ? false : !this.Ю(var1) && this.method_31_442();
      }
   }

   private static class StrafeState implements MinecraftAccess {
      private long хз = System.currentTimeMillis();
      private boolean 必у;
      private boolean 必I;
      private boolean 必ы;
      private boolean 必ш;
      private boolean 必ц;

      private boolean method_430__boolean(long var1) {
         if (this.必у) {
            if (System.currentTimeMillis() - this.хз > var1) {
               this.必у = false;
               this.хз = System.currentTimeMillis();
               return true;
            }
         } else {
            this.хз = System.currentTimeMillis();
         }

         return false;
      }

      private void method_30_449() {
         this.必I = false;
         this.必ы = false;
         this.必ш = false;
         this.必ц = false;
      }

      private boolean Эй() {
         return MC.player != null
            && (MC.player.hasEffect(MobEffects.POISON) || MC.player.hasEffect(MobEffects.WITHER) || MC.player.hasEffect(MobEffects.INSTANT_DAMAGE));
      }

      private boolean ЭЧ() {
         return this.必у;
      }

      private void нЭ(PacketReceiveEvent var1) {
         boolean var2 = this.必I || this.必ш || this.必ы || this.必ц;
         if (!this.Эй()) {
            if (var1.getPacket() instanceof ClientboundExplodePacket) {
               this.必ы = true;
            }

            if (!var2) {
               if (var1.getPacket() instanceof ClientboundEntityEventPacket var3 && var3.getEventId() == 2 && var3.getEntity(MC.level) == MC.player) {
                  this.必у = true;
               }
            } else if (MC.player.hurtTime > 0) {
               this.必у = false;
               this.method_30_449();
            }
         }
      }
   }
}
