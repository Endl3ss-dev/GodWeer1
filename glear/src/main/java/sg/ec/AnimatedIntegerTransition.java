package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class AnimatedIntegerTransition {
   private int previousValue;
   private int currentValue;
   private float progress = 1.0F;
   private String previousText;
   private String currentText;
   private static final String INITIAL_PREVIOUS_TEXT = new String("0");
   private static final String INITIAL_CURRENT_TEXT = new String("0");
   private static final float PENDING_DURATION_SECONDS = 0.14F;
   private static final float TRANSITION_DURATION_SECONDS = 0.22F;
   private static final float SMOOTHSTEP_COEFFICIENT = 3.0F;

   public AnimatedIntegerTransition() {
      this.previousText = INITIAL_PREVIOUS_TEXT;
      this.currentText = INITIAL_CURRENT_TEXT;
   }

   public float easedProgress() {
      return this.progress * this.progress * (3.0F - 2.0F * this.progress);
   }

   public String getCurrentText() {
      return this.currentText;
   }

   public void update(int value, float deltaSeconds) {
      int clampedValue = Math.max(0, value);
      if (this.progress >= 1.0F && clampedValue != this.currentValue) {
         this.previousValue = this.currentValue;
         this.currentValue = clampedValue;
         this.previousText = this.currentText;
         this.currentText = Integer.toString(this.currentValue);
         this.progress = 0.0F;
      }

      float duration = clampedValue != this.currentValue ? 0.14F : 0.22F;
      this.progress = Math.min(1.0F, this.progress + Math.max(0.0F, deltaSeconds) / duration);
   }

   public String getPreviousText() {
      return this.previousText;
   }

   public int direction() {
      return Integer.compare(this.previousValue, this.currentValue);
   }

   public void reset(int value) {
      this.previousValue = this.currentValue = Math.max(0, value);
      this.previousText = this.currentText = Integer.toString(this.currentValue);
      this.progress = 1.0F;
   }

   public boolean isAnimating() {
      return this.progress < 1.0F;
   }
}
