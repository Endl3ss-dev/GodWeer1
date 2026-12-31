package net.skycore.client.combat;

import java.security.SecureRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.skycore.client.module.combat.ElytraTargetModule;
import net.skycore.client.util.QuantizeHelper;

/** HvH rotation only: the other Aura rotation modes were removed from the client. */
public final class AuraRotation {
   private static final SecureRandom RANDOM = new SecureRandom();

   private void applySkycoreRotation(LocalPlayer player, Vec3 position, boolean condition) {
      Vec3 eyePosition = position.subtract(player.getEyePosition()).normalize();
      float x = (float)Math.toDegrees(Math.atan2(-eyePosition.x, eyePosition.z));
      float y = -((float)Math.toDegrees(Math.asin(eyePosition.y)));
      float value = this.serverYaw(player);
      float value2 = this.serverPitch(player);
      float angle = value + (float)Math.max(Math.min(Mth.wrapDegrees(x - value), 999.0), -999.0);
      float angle2 = Mth.clamp(value2 + (float)Math.max(Math.min(y - value2, 999.0), -999.0), -90.0F, 90.0F);
      Minecraft instance = Minecraft.getInstance();
      int cameraType = !instance.options.smoothCamera && instance.options.getCameraType().isFirstPerson() && player.isScoping() ? 1 : 0;
      double value3 = instance.options.sensitivity().get();
      double computedValue = value3 * 0.6F + 0.2F;
      double computedValue2 = computedValue * computedValue * computedValue * (cameraType != 0 ? 1.0 : 8.0);
      angle = QuantizeHelper.quantize(angle, computedValue2);
      angle2 = QuantizeHelper.quantize(angle2, computedValue2);
      if (RotationManager.updateExact(new Rotation(angle, angle2), 10, 2) && condition) {
         player.setYRot(angle);
         player.setXRot(angle2);
      }
   }

   /**
    * The single rotation mode that is left: the legacy HvH one. Everything else (ReallyWorld,
    * Funtime, Holy World, the Rockstar modes and the movement-correction helpers) was removed
    * with the modules they belonged to.
    */
   public void tick(LocalPlayer player, Entity target, boolean ready) {
      if (player == null || target == null || !target.isAlive()) {
         return;
      }

      if (ElytraTargetModule.INSTANCE.isEnabled() && player.isFallFlying()) {
         Vec3 aim = target instanceof LivingEntity living ? ElytraTargetModule.INSTANCE.predictDonor(living) : target.getBoundingBox().getCenter();
         this.applySkycoreRotation(player, aim, ready);
      } else {
         this.sunwayRotation(player, target);
      }
   }

   public void reset() {
      // The owning module releases its submitted task; resetting geometry must not stop another module.
   }

   private float serverYaw(LocalPlayer player) {
      return RotationController.isActive() ? RotationController.getServerYaw() : player.getYRot();
   }

   private float serverPitch(LocalPlayer player) {
      float pitch;
      if (RotationController.isActive()) {
         pitch = RotationController.getServerPitch();
      } else {
         pitch = player.getXRot();
      }

      return pitch;
   }

   public void onAttack() {
      // HvH keeps no per-hit smoothing state; the hook stays for the module's call site.
   }

   private void sunwayRotation(LocalPlayer player, Entity entity) {
      Vec3 closestVec = CriticalHelper.getClosestVec(entity);
      float value = yawTo(closestVec);
      float value2 = pitchTo(closestVec);
      float value3 = (float)player.fallDistance;
      float computedValue = (RANDOM.nextFloat() - 0.5F) * (2.0F + value3 * 0.5F);
      float computedValue2 = (RANDOM.nextFloat() - 0.5F) * (1.5F + value3 * 0.3F);
      float angle = 4.3543536E13F + RANDOM.nextFloat() * 4.1243535E13F + value3 * 1.3453453E9F;
      float angle2 = 4.1345345E14F + RANDOM.nextFloat() * 1.1345346E10F + value3 * 1.2345345E9F;
      if (value3 > 0.5F) {
         computedValue += (RANDOM.nextFloat() - 0.5F) * 3.0F;
         computedValue2 += (RANDOM.nextFloat() - 0.5F) * 2.0F;
      }

      if (value3 > 1.0F) {
         angle += RANDOM.nextFloat() * 5.0F;
         angle2 += RANDOM.nextFloat() * 3.0F;
      }

      float value4 = this.serverYaw(player);
      float value5 = this.serverPitch(player);
      float computedValue3 = Mth.wrapDegrees(value + computedValue - value4);
      float computedValue4 = Mth.wrapDegrees(value2 + computedValue2 - value5);
      float gCDValue = MouseSensitivity.getGCDValue();
      float yaw = value4 + computedValue3;
      float clampedValue = Mth.clamp(value5 + computedValue4, -90.0F, 90.0F);
      if (gCDValue != 0.0F) {
         yaw -= (yaw - value4) % gCDValue;
         clampedValue -= (clampedValue - value5) % gCDValue;
      }

      RotationManager.update(new Rotation(yaw, clampedValue), angle, angle2, angle, angle2, 5, 5, false);
   }

   private static float yawTo(Vec3 position) {
      double value = Math.toDegrees(Math.atan2(position.z, position.x)) - 90.0;
      return (float)Mth.wrapDegrees(value);
   }

   private static float pitchTo(Vec3 position) {
      double x = Math.atan2(position.y, Math.hypot(position.x, position.z));
      return Mth.clamp((float)(-Math.toDegrees(x)), -90.0F, 90.0F);
   }
}
