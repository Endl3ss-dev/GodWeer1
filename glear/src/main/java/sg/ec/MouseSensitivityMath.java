package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class MouseSensitivityMath implements MinecraftAccess {
   private static final String INVALID_SENSITIVITY_MESSAGE = new String("Sensitivity must be within 0..1");
   private static final double SENSITIVITY_SCALE = 0.6F;
   private static final double SENSITIVITY_OFFSET = 0.2F;
   private static final double NORMAL_GAIN_MULTIPLIER = 8.0;
   private static final float ROTATION_PER_DELTA = 0.15F;
   private static final String INVALID_DELTA_MESSAGE = new String("Invalid mouse delta or gain");
   private static final double QUANTIZATION_SCALE = 0.15F;
   private static final double DELTA_COUNT_SCALE = 0.15F;

   public static float quantize(float angle, double gain) {
      if (Float.isFinite(angle) && Double.isFinite(gain) && !(gain <= 0.0)) {
         double step = gain * 0.15F;
         return rotationFromDelta(Math.round((double)angle / step), gain);
      } else {
         throw new IllegalArgumentException(INVALID_DELTA_MESSAGE);
      }
   }

   public static float snapAngle(float angle) {
      return quantizeCurrent(angle);
   }

   private MouseSensitivityMath() {
   }

   public static float getGainFloat() {
      return (float)getCurrentGain();
   }

   public static double getCurrentGain() {
      boolean scopedFirstPerson = MC.player != null && !MC.options.smoothCamera && MC.options.getCameraType().isFirstPerson() && MC.player.isScoping();
      return gainForSensitivity((Double)MC.options.sensitivity().get(), scopedFirstPerson);
   }

   public static float rotationFromDelta(long delta, double gain) {
      return (float)((double)delta * gain) * 0.15F;
   }

   public static float quantizeCurrent(float angle) {
      return quantize(angle, getCurrentGain());
   }

   public static float getMouseGain() {
      return getGainFloat();
   }

   public static float getRotationStep() {
      return rotationFromDelta(1L, getCurrentGain());
   }

   public static float toMouseDeltaCount(float angle) {
      return (float)Math.round((double)angle / (getCurrentGain() * 0.15F));
   }

   public static float rotationStep() {
      return getRotationStep();
   }

   public static float mouseDeltaCount(float angle) {
      return toMouseDeltaCount(angle);
   }

   public static double gainForSensitivity(double sensitivity, boolean scoped) {
      if (Double.isFinite(sensitivity) && !(sensitivity < 0.0) && !(sensitivity > 1.0)) {
         double base = sensitivity * 0.6F + 0.2F;
         return base * base * base * (scoped ? 1.0 : 8.0);
      } else {
         throw new IllegalArgumentException(INVALID_SENSITIVITY_MESSAGE);
      }
   }
}
