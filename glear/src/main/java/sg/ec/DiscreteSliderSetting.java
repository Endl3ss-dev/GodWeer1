package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Arrays;
import java.util.function.Supplier;

public class DiscreteSliderSetting extends SliderSetting {
   private final float[] stops;
   private final Supplier<Float> maximumSupplier;
   private int revision;
   private static final float INITIAL_DISTANCE = Float.MAX_VALUE;
   private static final float TIE_EPSILON = 1.0E-6F;

   public int getRevision() {
      return this.revision;
   }

   public DiscreteSliderSetting(String name, float value, float minimum, float maximum, float step, Supplier<Float> maximumSupplier, float... stops) {
      super(name, value, minimum, maximum);
      this.withStep(step);
      this.maximumSupplier = maximumSupplier;
      this.stops = Arrays.copyOf(stops, stops.length);
      Arrays.sort(this.stops);
   }

   public void snapToStop() {
      float value = this.getValue();
      float maximum = this.maximumSupplier == null ? this.getMaximum() : this.maximumSupplier.get();
      float selectedStop = this.stops.length == 0 ? value : this.stops[0];
      float bestDistance = Float.MAX_VALUE;
      boolean found = false;

      for (float stop : this.stops) {
         if (!(stop < this.getMinimum()) && !(stop > this.getMaximum()) && !(stop > maximum)) {
            float distance = Math.abs(value - stop);
            if (!found || distance < bestDistance || Math.abs(distance - bestDistance) < 1.0E-6F && stop > selectedStop) {
               selectedStop = stop;
               bestDistance = distance;
               found = true;
            }
         }
      }

      if (!found) {
         selectedStop = this.getMinimum();
      }

      this.setValue(Float.valueOf(selectedStop));
      this.revision++;
   }
}
