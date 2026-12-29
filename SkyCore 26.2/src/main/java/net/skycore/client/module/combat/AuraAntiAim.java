package net.skycore.client.module.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.Mth;
import net.skycore.client.setting.BooleanSetting;
import net.skycore.client.setting.ModeSetting;
import net.skycore.client.setting.NumberSetting;
import net.skycore.client.setting.Setting;

/** Visual anti-aim values for the local third-person render state; never changes player or packet rotations. */
final class AuraAntiAim {
   record RenderRotation(boolean apply, float bodyYaw, float headYaw, float headPitch) {
   }

   final BooleanSetting enabled = new BooleanSetting("AntiAim",
      "Applies anti-aim visuals to the local avatar render state only.", false);
   final ModeSetting yawMode = new ModeSetting("AntiAim mode", "Spin", "Spin", "Jitter", "Static", "Sideways", "Backwards",
      "Fake Down", "Fake Up", "Spin Pitch", "Random", "Legit");
   final ModeSetting pitchMode = new ModeSetting("AntiAim pitch mode", "Default", "Default", "Down", "Up", "Zero", "Custom", "Jitter");
   final NumberSetting spinSpeed = new NumberSetting("AntiAim spin speed", "", 40.0, 1.0, 100.0, 1.0, "°");
   final NumberSetting yawOffset = new NumberSetting("AntiAim yaw offset", "", 0.0, -180.0, 180.0, 1.0, "°");
   final NumberSetting pitchValue = new NumberSetting("AntiAim pitch value", "", 89.0, -90.0, 90.0, 1.0, "°");
   final NumberSetting headOffset = new NumberSetting("AntiAim head offset", "", 0.0, -180.0, 180.0, 1.0, "°");
   final NumberSetting jitterRange = new NumberSetting("AntiAim jitter range", "", 45.0, 5.0, 180.0, 1.0, "°");
   final NumberSetting changeInterval = new NumberSetting("AntiAim change interval", "", 120.0, 20.0, 500.0, 10.0, " ms");
   final BooleanSetting bodyOnly = new BooleanSetting("AntiAim body only", false);
   final Setting<?>[] settings = {
      this.enabled, this.yawMode, this.pitchMode, this.spinSpeed, this.yawOffset, this.pitchValue, this.headOffset,
      this.jitterRange, this.changeInterval, this.bodyOnly
   };

   private float spinYaw;
   private float jitterYaw;
   private float jitterPitch;
   private float randomYaw;
   private float randomPitch;
   private long lastYawChangeMillis;
   private long lastPitchChangeMillis;
   private long lastSampleMillis = Long.MIN_VALUE;
   private String signature = "";

   AuraAntiAim() {
      this.yawMode.visibleWhen(this.enabled::get);
      this.pitchMode.visibleWhen(this.enabled::get);
      this.spinSpeed.visibleWhen(() -> this.enabled.get()
         && (this.yawMode.is("Spin") || this.yawMode.is("Spin Pitch") || this.yawMode.is("Jitter")));
      this.yawOffset.visibleWhen(() -> this.enabled.get()
         && (this.yawMode.is("Static") || this.yawMode.is("Sideways") || this.yawMode.is("Backwards") || this.yawMode.is("Legit")));
      this.pitchValue.visibleWhen(() -> this.enabled.get()
         && (this.pitchMode.is("Custom") || this.yawMode.is("Static") || this.yawMode.is("Fake Down") || this.yawMode.is("Fake Up")));
      this.headOffset.visibleWhen(() -> this.enabled.get() && !this.bodyOnly.get());
      this.jitterRange.visibleWhen(() -> this.enabled.get() && (this.yawMode.is("Jitter") || this.pitchMode.is("Jitter")));
      this.changeInterval.visibleWhen(() -> this.enabled.get()
         && (this.yawMode.is("Jitter") || this.yawMode.is("Random") || this.pitchMode.is("Jitter")));
      this.bodyOnly.visibleWhen(this.enabled::get);
   }

   RenderRotation sample(long nowMillis, float playerYaw, float playerPitch) {
      return this.sample(nowMillis, playerYaw, playerPitch, playerYaw, 0.0F, playerPitch);
   }

   RenderRotation sample(long nowMillis, float playerYaw, float playerPitch, float originalBodyYaw, float originalHeadYaw, float originalHeadPitch) {
      if (!this.enabled.get()) {
         this.reset();
         return new RenderRotation(false, 0.0F, 0.0F, 0.0F);
      }
      this.updateClock(nowMillis, playerYaw);

      float fakeYaw = playerYaw;
      float fakePitch = playerPitch;
      switch (this.yawMode.get()) {
         case "Spin" -> {
            this.spinYaw = Mth.wrapDegrees(this.spinYaw + this.spinSpeed.get().floatValue() * 0.45F);
            fakeYaw = this.spinYaw;
            fakePitch = this.applyPitchMode(89.0F, nowMillis);
         }
         case "Jitter" -> {
            this.updateYawJitter(nowMillis);
            this.spinYaw = Mth.wrapDegrees(this.spinYaw + this.spinSpeed.get().floatValue() * 0.15F);
            fakeYaw = Mth.wrapDegrees(playerYaw + this.spinYaw + this.jitterYaw);
            fakePitch = this.applyPitchMode(Mth.clamp(this.jitterPitch, -89.0F, 89.0F), nowMillis);
         }
         case "Static" -> {
            fakeYaw = Mth.wrapDegrees(playerYaw + this.yawOffset.get().floatValue());
            fakePitch = this.applyPitchMode(this.pitchValue.get().floatValue(), nowMillis);
         }
         case "Sideways" -> {
            float side = this.yawOffset.get() < 0.0 ? -90.0F : 90.0F;
            fakeYaw = Mth.wrapDegrees(playerYaw + side);
            fakePitch = this.applyPitchMode(0.0F, nowMillis);
         }
         case "Backwards" -> {
            fakeYaw = Mth.wrapDegrees(playerYaw + 180.0F + this.yawOffset.get().floatValue());
            fakePitch = this.applyPitchMode(0.0F, nowMillis);
         }
         case "Fake Down" -> {
            fakeYaw = Mth.wrapDegrees(playerYaw + 180.0F);
            float downPitch = this.pitchValue.get() >= 0.0 ? this.pitchValue.get().floatValue() : 89.0F;
            fakePitch = this.applyPitchMode(downPitch, nowMillis);
         }
         case "Fake Up" -> {
            fakeYaw = Mth.wrapDegrees(playerYaw + 180.0F);
            float upPitch = this.pitchValue.get() <= 0.0 ? this.pitchValue.get().floatValue() : -89.0F;
            fakePitch = this.applyPitchMode(upPitch, nowMillis);
         }
         case "Spin Pitch" -> {
            this.spinYaw = Mth.wrapDegrees(this.spinYaw + this.spinSpeed.get().floatValue() * 0.45F);
            fakeYaw = this.spinYaw;
            float pitchWave = (float)Math.sin((double)nowMillis / 180.0) * 89.0F;
            fakePitch = this.applyPitchMode(pitchWave, nowMillis);
         }
         case "Random" -> {
            this.updateRandom(nowMillis);
            fakeYaw = Mth.wrapDegrees(playerYaw + this.randomYaw);
            fakePitch = this.applyPitchMode(this.randomPitch, nowMillis);
         }
         case "Legit" -> {
            float legitOffset = this.yawOffset.get() == 0.0 ? 35.0F : this.yawOffset.get().floatValue() * 0.35F;
            float yawWave = (float)Math.sin((double)nowMillis / 420.0) * 12.0F;
            fakeYaw = Mth.wrapDegrees(playerYaw + legitOffset + yawWave);
            float pitchWave = (float)Math.sin((double)nowMillis / 510.0) * 8.0F;
            fakePitch = this.applyPitchMode(Mth.clamp(playerPitch + pitchWave, -45.0F, 45.0F), nowMillis);
         }
         default -> {
            // ModeSetting rejects unknown values; keep the incoming rotations as a defensive fallback.
         }
      }

      float headYaw = this.bodyOnly.get()
         ? Mth.wrapDegrees(originalBodyYaw + originalHeadYaw - fakeYaw)
         : this.headOffset.get().floatValue();
      float headPitch = this.bodyOnly.get() ? originalHeadPitch : fakePitch;
      return new RenderRotation(true, fakeYaw, headYaw, headPitch);
   }

   void reset() {
      this.spinYaw = 0.0F;
      this.jitterYaw = 0.0F;
      this.jitterPitch = 0.0F;
      this.randomYaw = 0.0F;
      this.randomPitch = 0.0F;
      this.lastYawChangeMillis = 0L;
      this.lastPitchChangeMillis = 0L;
      this.lastSampleMillis = Long.MIN_VALUE;
      this.signature = "";
   }

   private float applyPitchMode(float fallback, long nowMillis) {
      return switch (this.pitchMode.get()) {
         case "Down" -> 89.0F;
         case "Up" -> -89.0F;
         case "Zero" -> 0.0F;
         case "Custom" -> this.pitchValue.get().floatValue();
         case "Jitter" -> {
            if (nowMillis - this.lastPitchChangeMillis >= this.changeInterval.get().longValue()) {
               float range = this.jitterRange.get().floatValue();
               this.jitterPitch = randomFloat(-range, range);
               this.lastPitchChangeMillis = nowMillis;
            }
            yield Mth.clamp(this.jitterPitch, -89.0F, 89.0F);
         }
         default -> fallback;
      };
   }

   private void updateYawJitter(long nowMillis) {
      if (nowMillis - this.lastYawChangeMillis >= this.changeInterval.get().longValue()) {
         float range = this.jitterRange.get().floatValue();
         this.jitterYaw = randomFloat(-range, range);
         this.jitterPitch = randomFloat(-range * 0.5F, range * 0.5F);
         this.lastYawChangeMillis = nowMillis;
      }
   }

   private void updateRandom(long nowMillis) {
      if (nowMillis - this.lastYawChangeMillis >= this.changeInterval.get().longValue()) {
         this.randomYaw = randomFloat(-180.0F, 180.0F);
         this.randomPitch = randomFloat(-89.0F, 89.0F);
         if (Math.abs(this.randomPitch) < 30.0F) {
            this.randomPitch = ThreadLocalRandom.current().nextBoolean() ? 89.0F : -89.0F;
         }
         this.lastYawChangeMillis = nowMillis;
      }
   }

   private void updateClock(long nowMillis, float playerYaw) {
      String nextSignature = this.yawMode.get() + "|" + this.pitchMode.get() + "|" + this.spinSpeed.get() + "|" + this.yawOffset.get()
         + "|" + this.pitchValue.get() + "|" + this.headOffset.get() + "|" + this.jitterRange.get() + "|" + this.changeInterval.get()
         + "|" + this.bodyOnly.get();
      boolean stale = this.lastSampleMillis != Long.MIN_VALUE
         && (nowMillis < this.lastSampleMillis || nowMillis - this.lastSampleMillis > 5_000L);
      if (!nextSignature.equals(this.signature) || stale || this.lastSampleMillis == Long.MIN_VALUE) {
         this.spinYaw = playerYaw;
         this.jitterYaw = 0.0F;
         this.jitterPitch = 0.0F;
         this.randomYaw = 0.0F;
         this.randomPitch = 0.0F;
         this.lastYawChangeMillis = 0L;
         this.lastPitchChangeMillis = 0L;
      }
      this.signature = nextSignature;
      this.lastSampleMillis = nowMillis;
   }

   private static float randomFloat(float min, float max) {
      return ThreadLocalRandom.current().nextFloat(min, max);
   }
}
