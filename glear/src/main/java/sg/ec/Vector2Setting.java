package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BooleanSupplier;
import org.joml.Vector2f;

public class Vector2Setting extends Setting<Vector2f> {
   private final Vector2f bounds = new Vector2f();
   private float step = 0.0F;
   private float minimumGap = 0.0F;
   private SliderValueType valueType;

   public Vector2Setting visibleWhen(BooleanSupplier visibility) {
      this.setVisibility(visibility);
      return this;
   }

   public float getStep() {
      return this.step;
   }

   public Vector2f getBounds() {
      return this.bounds;
   }

   public Vector2Setting(String name, Vector2f value, float minimum, float maximum) {
      super(name, value);
      this.bounds.set(minimum, maximum);
   }

   public float getMinimumGap() {
      return this.minimumGap;
   }

   public Vector2Setting withValueType(SliderValueType valueType) {
      this.valueType = valueType;
      return this;
   }

   public Vector2Setting withStep(float step) {
      this.step = step;
      return this;
   }

   public SliderValueType getValueType() {
      return this.valueType;
   }

   public Vector2Setting withMinimumGap(float minimumGap) {
      this.minimumGap = minimumGap;
      return this;
   }
}
