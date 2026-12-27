package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;
import sg.mx.LivingEntityAccessor;

public class GrimGlideModule extends Module {
   private static final double хл = 2.08;
   private final ModeSetting modeSetting;
   private int Ар;
   private boolean лЧ;
   private double хД;
   private Object у;
   private long 必п;
   private boolean лв;
   private int АГ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private final EventListener<GlidingVelocityEvent> glidingVelocityEventListener;
   private final EventListener<FireworkBoostEvent> fireworkBoostEventListener;
   private static final String MODULE_NAME = new String("GrimGlide");
   private static final String MODULE_DESCRIPTION = new String("Делает вас быстрее на элитрах на ReallyWorld");
   private static final String Ея弟 = new String("Мод");
   private static final String ЕяО = new String("Old");
   private static final String ЕяВ = new String("Test");
   private static final String ЕяЬ = new String("Test");
   private static final String ЕяУ = new String("Test");
   private static final long Еяб = 400000000L;
   private static final String ЕяС = new String("Old");
   private static final String Еяд = new String("Test");
   private static final float ЕяИ = -30.0F;
   private static final float Ея9 = 30.0F;
   private static final double Еяк = 2.08;
   private static final String Ея3 = new String("Test");
   private static final float Ея衣 = (float) (Math.PI / 180.0);
   private static final double ЕяХ = 0.01;
   private static final double Ея1 = -1.0;
   private static final double Еян = 0.75;
   private static final double Ея_ = -0.1;
   private static final double Ея0 = 0.04F;
   private static final double Еяу = 3.2;
   private static final double ЕяI = 0.1;
   private static final double Еяы = 0.1;
   private static final double Еяш = 0.09F;
   private static final double Еяц = 0.99F;
   private static final double Е5Е = 0.98F;
   private static final double Е5З = 0.99F;
   private static final double Е5Н = 0.03F;
   private static final double Е5Щ = 0.3F;
   private static final double Е5а = 0.3F;
   private static final double Е5с = 0.3F;
   private static final float Е5х = -90.0F;
   private static final float Е5必 = 90.0F;
   private static final double Е5П = 0.045;
   private static final double Е5ф = 0.025;
   private static final double Е5л = 0.82;
   private static final double Е5Д = 0.05;
   private static final double Е5Ш = 0.18;
   private static final double Е5Р = 0.07;
   private static final double Е5з = 0.055;
   private static final double Е5р = 0.05;
   private static final double Е5Г = 0.18;
   private static final double Е5т = 1.0E-18;

   private Vec3 ь(Vec3 var1, float var2, float var3, double var4, double var6) {
      if (Double.isFinite(var1.x + var1.y + var1.z + var4 + var6) && Float.isFinite(var2 + var3)) {
         Vec3 var8 = Vec3.directionFromRotation(Mth.clamp(var3, -90.0F, 90.0F), var2);
         double sx = var1.length();
         double sxx = Math.max(0.0, var4);
         double sxxx = sx < sxx ? Math.min(sxx, sx + 0.045) : Math.max(sxx, sx - 0.025);
         Vec3 sxxxx = var1.scale(0.82).add(var8.scale(Math.max(sx, 0.05) * 0.18));
         double sxxxxx = sxxxx.y;
         if (var3 <= 0.0F) {
            double sxxxxxx = Mth.clamp(var6 * 0.07, 0.0, 0.055);
            sxxxxx = Math.max(0.0, sxxxxx) + sxxxxxx;
            if (var3 < 0.0F) {
               sxxxxx = Math.max(sxxxxx, var8.y * Math.max(sxxx, 0.05) * 0.18);
            }
         }

         sxxxx = new Vec3(sxxxx.x, sxxxxx, sxxxx.z);
         return sxxxx.lengthSqr() < 1.0E-18 ? var8.scale(sxxx) : sxxxx.normalize().scale(sxxx);
      } else {
         return Vec3.ZERO;
      }
   }

   private void э(FireworkBoostEvent var1) {
      if (this.modeSetting.is(ЕяС) && var1.getEntity() == MC.player && MC.player != null) {
         this.АГ = MC.player.tickCount + 60;
      }
   }

   private void method_38_446(PacketReceiveEvent var1) {
      if (this.modeSetting.is(ЕяУ)) {
         if (MC.player != null && var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
            this.Ар = 2;
            this.лЧ = true;
         }
      } else if (var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
         this.必п = System.nanoTime() + 400000000L;
         this.лв = true;
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.Ар = 0;
      this.лЧ = false;
      this.хД = Double.NaN;
      this.у = null;
      this.必п = 0L;
      this.лв = false;
      this.АГ = 0;
   }

   private void Э(GlidingVelocityEvent var1) {
      if (this.modeSetting.is(Еяд)) {
         this.Т(var1);
      } else if (MC.player != null && MC.player.isFallFlying() && !MC.player.onGround()) {
         if (!Double.isFinite(this.хД) || this.лв) {
            this.хД = MC.player.getY();
            this.лв = false;
         }

         if (MC.player.getXRot() < -30.0F || MC.player.getXRot() > 30.0F) {
            this.хД = MC.player.getY();
         }

         if (System.nanoTime() < this.必п) {
            this.хД = MC.player.getY();
         } else {
            Vec3 var2 = var1.getVelocity();
            var1.setVelocity(this.ь(var2, MC.player.getYRot(), MC.player.getXRot(), 2.08, this.хД - MC.player.getY()));
         }
      } else {
         this.хД = Double.NaN;
      }
   }

   private void ьВ(PlayerTickEvent var1) {
      if (this.modeSetting.is(ЕяЬ)) {
         if (MC.player == null || MC.level == null) {
            this.Ар = 0;
            this.лЧ = false;
         } else if (this.Ар > 0) {
            this.Ар--;
         }
      } else if (MC.player != null) {
         if (this.у != MC.player) {
            this.у = MC.player;
            this.хД = Double.NaN;
            this.必п = 0L;
            this.АГ = 0;
         }

         if (!MC.player.isFallFlying() || MC.player.onGround()) {
            this.хД = Double.NaN;
         }
      }
   }

   private void Т(GlidingVelocityEvent var1) {
      if (MC.player != null && MC.player.isFallFlying()) {
         Vec3 var2 = MC.player.getDeltaMovement();
         Vec3 var3 = MC.player.getLookAngle();
         float var4 = MC.player.getXRot() * (float) (Math.PI / 180.0);
         double var5 = Math.sqrt(var3.x * var3.x + var3.z * var3.z);
         double var7 = var2.horizontalDistance();
         double var9 = ((LivingEntityAccessor)MC.player).dimasik$getEffectiveGravity();
         if (var2.y <= 0.0 && MC.player.hasEffect(MobEffects.SLOW_FALLING)) {
            var9 = Math.min(var9, 0.01);
         }

         double var11 = Mth.square(Math.cos((double)var4));
         var2 = var2.add(0.0, var9 * (-1.0 + var11 * 0.75), 0.0);
         if (var2.y < 0.0 && var5 > 0.0) {
            double var13 = var2.y * -0.1 * var11;
            var2 = var2.add(var3.x * var13 / var5, var13, var3.z * var13 / var5);
         }

         if (var4 < 0.0F && var5 > 0.0) {
            double var18 = var7 * (double)(-Mth.sin((double)var4)) * 0.04F;
            var2 = var2.add(-var3.x * var18 / var5, var18 * 3.2, -var3.z * var18 / var5);
         }

         if (var5 > 0.0) {
            var2 = var2.add((var3.x / var5 * var7 - var2.x) * 0.1, 0.0, (var3.z / var5 * var7 - var2.z) * 0.1);
         }

         if (this.Ар >= 1) {
            double var19 = Math.toRadians((double)MC.player.getYRot());
            double var15 = 0.09F;
            var1.setVelocity(var2.multiply(0.99F, 0.98F, 0.99F).add(-Math.sin(var19) * var15, 0.03F, Math.cos(var19) * var15));
         } else {
            var1.setVelocity(var2.multiply(0.3F, 0.3F, 0.3F));
         }
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.Ар = 0;
      this.лЧ = false;
      this.хД = Double.NaN;
      this.у = null;
      this.必п = 0L;
      this.лв = false;
      this.АГ = 0;
   }

   public GrimGlideModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.modeSetting = new ModeSetting(Ея弟, new SettingOption(ЕяО), new SettingOption(ЕяВ));
      this.хД = Double.NaN;
      this.playerTickEventListener = this::ьВ;
      this.packetReceiveEventListener = this::method_38_446;
      this.packetSendEventListener = this::ы;
      this.glidingVelocityEventListener = this::Э;
      this.fireworkBoostEventListener = this::э;
      this.addSettings(new Setting[]{this.modeSetting});
   }

   private void ы(PacketSendEvent var1) {
      if (this.modeSetting.is(Ея3) && MC.player != null && var1.getPacket() instanceof ServerboundMovePlayerPacket) {
         if (MC.player.isFallFlying() && this.Ар == 0 && !this.лЧ) {
            SilentPacketSender.sendSilently(new StatusOnly(true, true));
            var1.setCancelled(true);
         }

         this.лЧ = false;
      }
   }
}
