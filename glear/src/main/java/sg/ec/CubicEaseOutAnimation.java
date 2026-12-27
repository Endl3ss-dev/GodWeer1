package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;
public final class CubicEaseOutAnimation {
   private double value;
   private double startValue;
   private double targetValue;
   private long durationMs;
   private long startedAtNanos;
   private static final double NANOS_PER_MILLISECOND = 1000000.0;
   private static final double EASING_EXPONENT = 3.0;

   void snapTo(double nextValue) {
      this.value = this.startValue = this.targetValue = nextValue;
   }

   double value() {
      return this.value;
   }

   void animateTo(double targetValue) {
      if (this.targetValue != targetValue) {
         this.startValue = this.value;
         this.targetValue = targetValue;
         this.startedAtNanos = System.nanoTime();
      }
   }

   CubicEaseOutAnimation(long durationMs) {
      this.durationMs = durationMs;
   }

   void update() {
      double progress = Math.clamp((double)(System.nanoTime() - this.startedAtNanos) / ((double)this.durationMs * 1000000.0), 0.0, 1.0);
      this.value = this.startValue + (this.targetValue - this.startValue) * (1.0 - Math.pow(1.0 - progress, 3.0));
   }

   void setDurationMs(long durationMs) {
      this.durationMs = durationMs;
   }
}
