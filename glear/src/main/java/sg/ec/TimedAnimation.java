package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;

public class TimedAnimation {
   private float value;
   private float target;
   private float startValue;
   private float speed;
   private EasingFunction easing;
   private long startNanos;
   private double durationSeconds;
   private boolean active;
   private static final double UPDATE_DURATION_FACTOR = 2.0;
   private static final double NANOS_PER_SECOND = 1.0E9;

   public void setSpeed(float speed) {
      this.speed = speed;
      this.durationSeconds = 1.0 / (double)speed;
   }

   public boolean isRunning() {
      return !this.isFinished();
   }

   private double progress() {
      if (!this.active) {
         return 1.0;
      } else {
         long nowNanos = System.nanoTime();
         double elapsedSeconds = (double)(nowNanos - this.startNanos) / 1.0E9;
         return Mth.clamp(elapsedSeconds / this.durationSeconds, 0.0, 1.0);
      }
   }

   public TimedAnimation(float value, float speed) {
      this(value, speed, DoubleEasings.LINEAR);
   }

   public void reset(float value) {
      this.value = value;
      this.target = value;
      this.startValue = value;
      this.active = false;
   }

   public float getTarget() {
      return this.target;
   }

   public float getValue() {
      return this.value;
   }

   public void setEasing(EasingFunction easing) {
      this.easing = easing != null ? easing : DoubleEasings.LINEAR;
   }

   public void update(float target) {
      if (this.target != target || !this.active) {
         this.target = target;
         this.startValue = this.value;
         this.startNanos = System.nanoTime();
         this.durationSeconds = 1.0 / (double)this.speed * 2.0;
         this.active = true;
      }

      if (this.isFinished()) {
         this.value = this.target;
         this.active = false;
      } else {
         double progress = this.progress();
         float easedProgress = (float)this.easing.к(progress);
         this.value = Mth.lerp(easedProgress, this.startValue, this.target);
      }
   }

   public boolean isFinished() {
      return this.progress() >= 1.0;
   }

   public TimedAnimation(float value, float speed, EasingFunction easing) {
      this.value = value;
      this.target = value;
      this.startValue = value;
      this.speed = speed;
      this.easing = easing != null ? easing : DoubleEasings.LINEAR;
      this.startNanos = 0L;
      this.durationSeconds = 0.0;
      this.active = false;
   }
}
