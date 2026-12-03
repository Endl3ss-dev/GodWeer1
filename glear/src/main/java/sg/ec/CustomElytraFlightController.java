package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BooleanSupplier;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
public final class CustomElytraFlightController implements MinecraftAccess {
   private BooleanSupplier ф = () -> false;
   private final BooleanSetting customSpeedSetting;
   private final SliderSetting speedXSetting;
   private final SliderSetting speedZSetting;
   private final SliderSetting verticalSpeedSetting;
   private final SliderSetting accelerationMillisSetting;
   private final SliderSetting horizontalSpeedSetting;
   private final SliderSetting initialAscentSpeedSetting;
   private final SliderSetting maxAscentSpeedSetting;
   private final SliderSetting descentSpeedSetting;
   private final BooleanSetting НЬ;
   private final BooleanSetting autoTakeoffSetting;
   private final BooleanSetting autoFireworkSetting;
   private final SliderSetting fireworkDelayMillisSetting;
   private final SliderSetting pauseAfterHitTicksSetting;
   private Object 衣;
   private Object Х;
   private volatile long 必х;
   private volatile boolean ф7;
   private volatile boolean фl;
   private int Г5;
   private boolean фо;
   private int Гэ;
   private int Г2;
   private int Г6;
   private long 必必;
   private float Гв;
   private final TickVectorSmoother tickVectorSmoother;
   private static final String ЩЖУ = new String("Кастомная скорость");
   private static final String ЩЖб = new String("Скорость X");
   private static final float ЩЖС = 0.15F;
   private static final float ЩЖд = 5.0F;
   private static final float ЩЖИ = 0.05F;
   private static final String ЩЖ9 = new String("Скорость Z");
   private static final float ЩЖк = 0.15F;
   private static final float ЩЖ3 = 5.0F;
   private static final float ЩЖ衣 = 0.05F;
   private static final String ЩЖХ = new String("Скорость Y");
   private static final float ЩЖ1 = 0.7F;
   private static final float ЩЖн = 5.0F;
   private static final float ЩЖ_ = 0.05F;
   private static final String ЩЖ0 = new String("Время разгона, мс");
   private static final float ЩЖу = 800.0F;
   private static final float ЩЖI = 100.0F;
   private static final float ЩЖы = 5000.0F;
   private static final float ЩЖш = 50.0F;
   private static final String ЩЖц = new String("Скорость по горизонтали");
   private static final float ЩЭЕ = 0.15F;
   private static final float ЩЭЗ = 0.05F;
   private static final float ЩЭН = 0.8F;
   private static final float ЩЭЩ = 0.05F;
   private static final String ЩЭа = new String("Начальная скорость подъёма");
   private static final float ЩЭс = 0.35F;
   private static final float ЩЭх = 0.1F;
   private static final float ЩЭ必 = 1.3F;
   private static final float ЩЭП = 0.05F;
   private static final String ЩЭф = new String("Максимальная скорость подъёма");
   private static final float ЩЭл = 0.7F;
   private static final float ЩЭД = 0.1F;
   private static final float ЩЭШ = 1.3F;
   private static final float ЩЭР = 0.05F;
   private static final String ЩЭз = new String("Скорость снижения");
   private static final float ЩЭр = 0.25F;
   private static final float ЩЭГ = 0.1F;
   private static final float ЩЭт = 0.05F;
   private static final String ЩЭА = new String("Обход падения");
   private static final String ЩЭг = new String("Автовзлёт");
   private static final String ЩЭЖ = new String("Авто фейерверк");
   private static final String ЩЭЭ = new String("Задержка фейерверка, мс");
   private static final float ЩЭЙ = 400.0F;
   private static final float ЩЭФ = 100.0F;
   private static final float ЩЭЮ = 1500.0F;
   private static final float ЩЭъ = 50.0F;
   private static final String ЩЭЛ = new String("Пауза после удара, тики");
   private static final float ЩЭO = 4.0F;
   private static final float ЩЭТ = 10.0F;
   private static final int ЩЭЧ = Integer.MIN_VALUE;
   private static final int ЩЭв = Integer.MIN_VALUE;
   private static final int ЩЭж = Integer.MIN_VALUE;
   private static final int ЩЭщ = Integer.MIN_VALUE;
   private static final long ЩЭ7 = 1000000L;
   private static final int ЩЭl = Integer.MIN_VALUE;
   private static final float ЩЭо = 0.012F;
   private static final double ЩЭЪ = 0.42;
   private static final double ЩЭй = 0.08;
   private static final long ЩЭЯ = 4L;
   private static final long ЩЭЦ = 50000000L;
   private static final long ЩЭ4 = 50000000L;
   private static final long ЩЭя = 50000000L;
   private static final int ЩЭ5 = Integer.MIN_VALUE;
   private static final int ЩЭэ = Integer.MIN_VALUE;

   public void Т5() {
      if (MC.player != null && MC.level != null && MC.getConnection() != null) {
         if (this.衣 != MC.level || this.Х != MC.player) {
            this.Тй();
            this.衣 = MC.level;
            this.Х = MC.player;
         }

         this.ТА();
      }
   }

   public void Ю(PacketSendEvent var1) {
      if (this.СВ() && !this.фо && !var1.isCancelled() && var1.getPacket() instanceof ServerboundMovePlayerPacket var2) {
         if (this.Гэ == MC.player.tickCount) {
            var1.setCancelled(true);
         } else if (var2 instanceof PosRot) {
            this.Гэ = MC.player.tickCount;
         } else {
            var1.setCancelled(true);
            this.Б(var2.getYRot(MC.player.getYRot()), var2.getXRot(MC.player.getXRot()));
         }
      }
   }

   private void Тй() {
      this.tickVectorSmoother.reset();
      this.ф7 = false;
      this.衣 = this.Х = null;
      this.必х = 0L;
      this.фо = false;
      this.фl = false;
      this.Г5 = Integer.MIN_VALUE;
      this.Гэ = this.Г2 = this.Г6 = Integer.MIN_VALUE;
      this.必必 = 0L;
      this.Гв = this.initialAscentSpeedSetting.getValue();
   }

   public void Т弟() {
      if (this.СВ()) {
         MC.player.setDeltaMovement(this.method_436__Vec3_1tpvibv());
      }
   }

   public void Тз() {
      this.Тй();
   }

   public void Та() {
      this.ф7 = false;
      this.Тй();
   }

   public CustomElytraFlightController(BooleanSupplier var1) {
      this.customSpeedSetting = new BooleanSetting(ЩЖУ, false).visibleWhen(() -> this.ф.getAsBoolean());
      this.speedXSetting = new SliderSetting(ЩЖб, 0.15F, 0.0F, 5.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.ф.getAsBoolean() && this.customSpeedSetting.getValue());
      this.speedZSetting = new SliderSetting(ЩЖ9, 0.15F, 0.0F, 5.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.ф.getAsBoolean() && this.customSpeedSetting.getValue());
      this.verticalSpeedSetting = new SliderSetting(ЩЖХ, 0.7F, 0.0F, 5.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.ф.getAsBoolean() && this.customSpeedSetting.getValue());
      this.accelerationMillisSetting = new SliderSetting(ЩЖ0, 800.0F, 100.0F, 5000.0F)
         .withStep(50.0F)
         .visibleWhen(() -> this.ф.getAsBoolean() && this.customSpeedSetting.getValue());
      this.horizontalSpeedSetting = new SliderSetting(ЩЖц, 0.15F, 0.05F, 0.8F)
         .withStep(0.05F)
         .visibleWhen(() -> this.ф.getAsBoolean() && !this.customSpeedSetting.getValue());
      this.initialAscentSpeedSetting = new SliderSetting(ЩЭа, 0.35F, 0.1F, 1.3F)
         .withStep(0.05F)
         .visibleWhen(() -> this.ф.getAsBoolean() && !this.customSpeedSetting.getValue());
      this.maxAscentSpeedSetting = new SliderSetting(ЩЭф, 0.7F, 0.1F, 1.3F)
         .withStep(0.05F)
         .visibleWhen(() -> this.ф.getAsBoolean() && !this.customSpeedSetting.getValue());
      this.descentSpeedSetting = new SliderSetting(ЩЭз, 0.25F, 0.1F, 1.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.ф.getAsBoolean() && !this.customSpeedSetting.getValue());
      this.НЬ = new BooleanSetting(ЩЭА, false).visibleWhen(() -> this.ф.getAsBoolean());
      this.autoTakeoffSetting = new BooleanSetting(ЩЭг, true).visibleWhen(() -> this.ф.getAsBoolean());
      this.autoFireworkSetting = new BooleanSetting(ЩЭЖ, true).visibleWhen(() -> this.ф.getAsBoolean());
      this.fireworkDelayMillisSetting = new SliderSetting(ЩЭЭ, 400.0F, 100.0F, 1500.0F)
         .withStep(50.0F)
         .visibleWhen(() -> this.ф.getAsBoolean() && this.autoFireworkSetting.getValue());
      this.pauseAfterHitTicksSetting = new SliderSetting(ЩЭЛ, 4.0F, 2.0F, 10.0F).withStep(1.0F).visibleWhen(() -> this.ф.getAsBoolean());
      this.Г5 = Integer.MIN_VALUE;
      this.Гэ = Integer.MIN_VALUE;
      this.Г2 = Integer.MIN_VALUE;
      this.Г6 = Integer.MIN_VALUE;
      this.tickVectorSmoother = new TickVectorSmoother();
      this.ф = var1;
   }

   private void Тх() {
      if (!MC.player.isFallFlying() && ElytraInventoryActions.canUseInventory() && !MC.player.onGround() && (long)MC.player.tickCount - (long)this.Г2 >= 4L) {
         int var1 = ElytraInventoryActions.findItemSlot(Items.ELYTRA, 9);
         boolean var2 = MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
         if (var2 || var1 >= 0) {
            if (!var2) {
               ElytraInventoryActions.swapChestSlot(var1);
            }

            try {
               if (this.НЬ.getValue() && (MC.player.tickCount <= this.Г6 || MC.player.tickCount <= this.Г5)) {
                  this.Б(MC.player.getYRot(), MC.player.getXRot());
               }

               MC.getConnection().send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
            } finally {
               if (!var2) {
                  ElytraInventoryActions.swapChestSlot(var1);
               }
            }

            this.Г2 = MC.player.tickCount;
         }
      }
   }

   private boolean СВ() {
      return this.ф.getAsBoolean()
         && this.ф7
         && this.衣 == MC.level
         && this.Х == MC.player
         && MC.player != null
         && MC.player.isAlive()
         && System.nanoTime() >= this.必х
         && !MC.player.isPassenger();
   }

   private Vec3 O(Vec3 var1) {
      if (!this.НЬ.getValue() || MC.options.keyShift.isDown()) {
         return var1;
      } else if (MC.player.tickCount <= this.Г6) {
         return new Vec3(var1.x, Math.max(0.42, var1.y), var1.z);
      } else {
         return MC.player.tickCount <= this.Г5 ? new Vec3(var1.x, Math.max(0.08, var1.y), var1.z) : var1;
      }
   }

   public Setting<?>[] method_437__Setting_fi8brtArray1() {
      return new Setting[]{
         this.customSpeedSetting,
         this.speedXSetting,
         this.speedZSetting,
         this.verticalSpeedSetting,
         this.accelerationMillisSetting,
         this.horizontalSpeedSetting,
         this.initialAscentSpeedSetting,
         this.maxAscentSpeedSetting,
         this.descentSpeedSetting,
         this.НЬ,
         this.autoTakeoffSetting,
         this.autoFireworkSetting,
         this.fireworkDelayMillisSetting,
         this.pauseAfterHitTicksSetting
      };
   }

   private Vec3 method_436__Vec3_1tpvibv() {
      if (MC.gui.screen() != null) {
         this.tickVectorSmoother.reset();
         return Vec3.ZERO;
      } else {
         double var1 = (double)((MC.options.keyUp.isDown() ? 1 : 0) - (MC.options.keyDown.isDown() ? 1 : 0));
         double var3 = (double)((MC.options.keyLeft.isDown() ? 1 : 0) - (MC.options.keyRight.isDown() ? 1 : 0));
         double var5 = Math.hypot(var1, var3);
         if (var5 > 0.0) {
            var1 /= var5;
            var3 /= var5;
         }

         double var7 = Math.toRadians((double)MC.player.getYRot());
         double var9 = (double)this.horizontalSpeedSetting.getValue().floatValue();
         if (this.customSpeedSetting.getValue()) {
            double var15 = MC.options.keyShift.isDown()
               ? (double)(-this.verticalSpeedSetting.getValue())
               : (!MC.options.keyJump.isDown() && MC.player.tickCount > this.Г6 ? 0.0 : (double)this.verticalSpeedSetting.getValue().floatValue());
            Vec3 var13 = new Vec3(
               (var3 * Math.cos(var7) - var1 * Math.sin(var7)) * (double)this.speedXSetting.getValue().floatValue(),
               var15,
               (var1 * Math.cos(var7) + var3 * Math.sin(var7)) * (double)this.speedZSetting.getValue().floatValue()
            );
            Vec3 var14 = this.tickVectorSmoother
               .update(MC.player.tickCount, var13, (double)this.accelerationMillisSetting.getValue().floatValue(), MC.player.getDeltaMovement());
            return this.O(var14);
         } else {
            this.tickVectorSmoother.reset();
            double var11 = MC.options.keyShift.isDown()
               ? (double)(-this.descentSpeedSetting.getValue())
               : (!MC.options.keyJump.isDown() && MC.player.tickCount > this.Г6 ? 0.0 : (double)this.Гв);
            return this.O(new Vec3((var3 * Math.cos(var7) - var1 * Math.sin(var7)) * var9, var11, (var1 * Math.cos(var7) + var3 * Math.sin(var7)) * var9));
         }
      }
   }

   public void Щ西(PacketReceiveEvent var1) {
      if (MC.player != null && MC.level != null && !var1.isCancelled()) {
         long var2 = System.nanoTime();
         if (var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
            this.必х = Math.max(this.必х, var2 + this.pauseAfterHitTicksSetting.getValue().longValue() * 50000000L);
         } else {
            if (var1.getPacket() instanceof ClientboundSetEntityMotionPacket var4 && var4.id() == MC.player.getId()) {
               if (this.НЬ.getValue()) {
                  this.фl = true;
               } else {
                  this.必х = Math.max(this.必х, var2 + this.pauseAfterHitTicksSetting.getValue().longValue() * 50000000L);
               }

               return;
            }

            if (var1.getPacket() instanceof ClientboundDamageEventPacket var5 && var5.entityId() == MC.player.getId()) {
               if (this.НЬ.getValue()) {
                  this.фl = true;
               } else if (var2 >= this.必х) {
                  this.必х = var2 + 50000000L;
               }
            }
         }
      }
   }

   public void method_35(LivingEntityTravelEvent var1) {
      if (var1.getEntity() == MC.player && this.СВ()) {
         MC.player.setDeltaMovement(this.method_436__Vec3_1tpvibv());
      }
   }

   public void ТК() {
      if (this.СВ()) {
         if (this.Гэ != MC.player.tickCount) {
            this.Б(MC.player.getYRot(), MC.player.getXRot());
         }

         this.Тх();
         if (this.autoFireworkSetting.getValue()
            && MC.player.isFallFlying()
            && ElytraInventoryActions.canUseInventory()
            && System.nanoTime() - this.必必 >= this.fireworkDelayMillisSetting.getValue().longValue() * 1000000L
            && ElytraInventoryActions.findItemSlot(Items.FIREWORK_ROCKET, 36) >= 0) {
            ElytraInventoryActions.useFirework();
            this.必必 = System.nanoTime();
         }
      }
   }

   private void Б(float var1, float var2) {
      this.фо = true;

      try {
         MC.getConnection()
            .send(new PosRot(MC.player.getX(), MC.player.getY(), MC.player.getZ(), var1, var2, MC.player.onGround(), MC.player.horizontalCollision));
         this.Гэ = MC.player.tickCount;
      } finally {
         this.фо = false;
      }
   }

   private void ТА() {
      if (MC.player.isAlive()
         && !MC.player.isSpectator()
         && !MC.player.isPassenger()
         && !MC.player.isInWater()
         && !MC.player.isInLava()
         && !MC.player.onClimbable()
         && !MC.player.getAbilities().flying) {
         if (this.фl) {
            this.фl = false;
            if (this.НЬ.getValue()) {
               this.Г5 = MC.player.tickCount + 8;
               this.Г2 = Integer.MIN_VALUE;
               this.tickVectorSmoother.reset();
            }
         }

         if (System.nanoTime() < this.必х) {
            this.Гв = this.initialAscentSpeedSetting.getValue();
            this.tickVectorSmoother.reset();
         } else {
            boolean var1 = MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
            boolean var2 = var1 || ElytraInventoryActions.findItemSlot(Items.ELYTRA, 9) >= 0;
            if (!var2) {
               this.ф7 = false;
               this.tickVectorSmoother.reset();
            } else {
               if (MC.player.onGround()) {
                  this.ф7 = false;
                  this.Гв = this.initialAscentSpeedSetting.getValue();
                  this.tickVectorSmoother.reset();
                  if (MC.gui.screen() == null && (this.autoTakeoffSetting.getValue() || MC.options.keyJump.isDown())) {
                     MC.player.jumpFromGround();
                     this.Г6 = MC.player.tickCount + (this.НЬ.getValue() ? 6 : 1);
                     this.ф7 = true;
                  }
               } else {
                  this.ф7 = true;
               }

               if (MC.gui.screen() == null && MC.options.keyJump.isDown()) {
                  this.Гв = Math.min(
                     Math.max(this.initialAscentSpeedSetting.getValue(), this.maxAscentSpeedSetting.getValue()),
                     Math.max(this.initialAscentSpeedSetting.getValue(), this.Гв) + 0.012F
                  );
               } else {
                  this.Гв = this.initialAscentSpeedSetting.getValue();
               }
            }
         }
      } else {
         this.ф7 = false;
         this.tickVectorSmoother.reset();
      }
   }

   public void к(PlayerMoveEvent var1) {
      if (this.СВ()) {
         var1.setMovement(this.method_436__Vec3_1tpvibv());
      }
   }
}
