package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class TickRateScale {
   private static final String CONSTRUCTOR_ERROR = new String("This is a utility class and cannot be instantiated");
   private static volatile float baseScale = 1.0F;
   private static volatile long overrideDeadlineNanos;
   private static final long NANOS_PER_MILLISECOND = 1000000L;
   private static volatile float temporaryScale = 1.0F;

   public static void setBaseScale(float scale) {
      baseScale = scale;
   }

   public static void clearOverride() {
      overrideDeadlineNanos = 0L;
      temporaryScale = 1.0F;
   }

   public static void override(float scale, long durationMillis) {
      temporaryScale = scale;
      overrideDeadlineNanos = System.nanoTime() + durationMillis * 1000000L;
   }

   public static float get() {
      long deadline = overrideDeadlineNanos;
      if (deadline != 0L) {
         if (System.nanoTime() < deadline) {
            return temporaryScale;
         }

         overrideDeadlineNanos = 0L;
         temporaryScale = 1.0F;
      }

      return baseScale;
   }

   private TickRateScale() {
      throw new UnsupportedOperationException(CONSTRUCTOR_ERROR);
   }
}
