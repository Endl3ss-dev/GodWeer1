package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;

public final class DeathAnimationState {
   public static final long Зъ = 900L;
   public static final long ЗЛ = 0L;
   private static boolean active;
   private static long startedAtMillis;
   private static long durationMillis;
   private static Vec3 deathPosition = Vec3.ZERO;
   private static float deathYaw;
   private static boolean detachedCamera;
   private static final long MIN_DURATION_MILLIS = 1000L;
   private static final float TRANSITION_MILLIS = 900.0F;
   private static final float TRANSITION_SMOOTHSTEP_FACTOR = 3.0F;
   private static final float SHORT_IMPULSE_MILLIS = 320.0F;
   private static final float LONG_IMPULSE_MILLIS = 1400.0F;
   private static final long BANNER_DELAY_MILLIS = 1100L;
   private static final long BANNER_FADE_START_MILLIS = 1100L;
   private static final float BANNER_FADE_MILLIS = 550.0F;
   private static final float BANNER_FADE_OUT_START = 0.85F;
   private static final float BANNER_FADE_OUT_RANGE = 0.15F;
   private static final float BANNER_SMOOTHSTEP_FACTOR = 3.0F;

   public static void start(Vec3 position, float yaw, long requestedDurationMillis) {
      active = true;
      startedAtMillis = System.currentTimeMillis();
      durationMillis = Math.max(1000L, requestedDurationMillis);
      deathPosition = position;
      deathYaw = yaw;
      detachedCamera = false;
   }

   public static boolean isActive() {
      if (active && elapsedMillis() >= durationMillis) {
         active = false;
      }

      return active;
   }

   public static float getShortImpulse() {
      float progress = (float)elapsedMillis() / 320.0F;
      return progress >= 1.0F ? 0.0F : (1.0F - progress) * (1.0F - progress);
   }

   public static float getDeathYaw() {
      return deathYaw;
   }

   public static float getTransitionProgress() {
      float progress = Math.clamp((float)elapsedMillis() / 900.0F, 0.0F, 1.0F);
      return progress * progress * (3.0F - 2.0F * progress);
   }

   public static float getBannerAlpha() {
      long elapsed = elapsedMillis();
      if (elapsed < 1100L) {
         return 0.0F;
      } else {
         float fadeIn = Math.clamp((float)(elapsed - 1100L) / 550.0F, 0.0F, 1.0F);
         float fadeOut = 1.0F - Math.clamp((getProgress() - 0.85F) / 0.15F, 0.0F, 1.0F);
         return fadeIn * fadeIn * (3.0F - 2.0F * fadeIn) * fadeOut;
      }
   }

   private DeathAnimationState() {
   }

   public static Vec3 getDeathPosition() {
      return deathPosition;
   }

   public static float getLongImpulse() {
      float progress = (float)elapsedMillis() / 1400.0F;
      if (progress >= 1.0F) {
         return 0.0F;
      } else {
         float remaining = 1.0F - progress;
         return remaining * remaining;
      }
   }

   public static void setDetachedCamera(boolean detached) {
      detachedCamera = detached;
   }

   public static void reset() {
      active = false;
      detachedCamera = false;
   }

   public static long elapsedMillis() {
      return System.currentTimeMillis() - startedAtMillis;
   }

   public static float getProgress() {
      return Math.clamp((float)elapsedMillis() / (float)durationMillis, 0.0F, 1.0F);
   }

   public static boolean isDetachedCameraActive() {
      return detachedCamera && active;
   }
}
