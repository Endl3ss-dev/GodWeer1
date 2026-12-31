package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;

public class SmoothAnimation {
   private float current;
   private float previous;
   private float step;
   private float minimum;
   private float maximum;
   private float easedValue;
   private static final float VISIBLE_THRESHOLD = 0.1F;

   public void configure(float minimum, float maximum, float step, FloatEasings.Function easing, float partialTick) {
      this.step = step;
      this.minimum = minimum;
      this.maximum = maximum;
      this.easedValue = easing.Б0(MathUtils.lerp(this.previous, this.current, partialTick));
   }

   public float getPrevious() {
      return this.previous;
   }

   public void setPrevious(float value) {
      this.previous = value;
   }

   public void tick(boolean forward) {
      this.previous = this.current;
      this.current = Mth.clamp(this.current + (forward ? this.step : -this.step), this.minimum, this.maximum);
   }

   public void setCurrent(float value) {
      this.current = value;
   }

   public float getEasedValue() {
      return this.easedValue;
   }

   public boolean isVisible() {
      return this.easedValue > 0.1F;
   }

   public void setEasedValue(float value) {
      this.easedValue = value;
   }

   public float getCurrent() {
      return this.current;
   }
}
