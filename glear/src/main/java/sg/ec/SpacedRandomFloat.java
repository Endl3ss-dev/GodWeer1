package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class SpacedRandomFloat {
   private final Set<Float> excluded;
   private final float spacing;
   private final float minimum;
   private final float maximum;
   private float value = 1.0F;
   private final int capacity;
   private static final float Ебй = 0.01F;

   private boolean isAvailable(float candidate) {
      return this.excluded.stream().noneMatch(var2 -> Math.abs(var2 - candidate) < this.spacing);
   }

   public void next() {
      Random random = new Random();
      if (this.excluded.size() >= this.capacity) {
         this.excluded.clear();
      }

      float candidate;
      do {
         candidate = this.minimum + random.nextFloat() * (this.maximum - this.minimum);
      } while (!this.isAvailable(candidate));

      for (float excludedValue = candidate - this.spacing; excludedValue <= candidate + this.spacing; excludedValue += 0.01F) {
         this.excluded.add(excludedValue);
      }

      this.value = candidate;
   }

   public float get() {
      return this.value;
   }

   public SpacedRandomFloat(float minimum, float maximum, float spacing) {
      this.excluded = new HashSet<>();
      this.spacing = spacing;
      this.minimum = minimum;
      this.maximum = maximum;
      this.capacity = (int)((maximum - minimum) / spacing);
   }
}
