package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import org.joml.Vector2f;

public class SliderSetting extends Setting<Float> {
   private final Vector2f bounds = new Vector2f();
   private float step = 0.0F;
   private SliderValueType valueType;
   private Supplier<Float> minimumSupplier;
   private Supplier<Float> maximumSupplier;

   public Vector2f getBounds() {
      return this.bounds;
   }

   public SliderSetting withMinimum(Supplier<Float> supplier) {
      this.minimumSupplier = supplier;
      this.setValue(this.getValue());
      return this;
   }

   public float getMaximum() {
      return this.maximumSupplier == null ? this.bounds.y : this.maximumSupplier.get();
   }

   public SliderSetting minimumFrom(SliderSetting setting) {
      return this.withMinimum(setting::getValue);
   }

   public float getMinimum() {
      return this.minimumSupplier == null ? this.bounds.x : this.minimumSupplier.get();
   }

   public SliderSetting withValueType(SliderValueType valueType) {
      this.valueType = valueType;
      return this;
   }

   public void setRawValue(float value) {
      super.setValue(value);
   }

   public Supplier<Float> getMaximumSupplier() {
      return this.maximumSupplier;
   }

   public SliderSetting maximumFrom(SliderSetting setting) {
      this.maximumSupplier = setting::getValue;
      setting.minimumFrom(this);
      this.setValue(this.getValue());
      return this;
   }

   public SliderSetting(String name, float value, float minimum, float maximum) {
      super(name, value);
      this.bounds.set(minimum, maximum);
   }

   public void setValue(Float value) {
      float minimum = this.getMinimum();
      float maximum = this.getMaximum();
      float rounded = this.step > 0.0F ? (float)MathUtils.roundToStep((double)value.floatValue(), (double)this.step) : value;
      super.setValue(Math.clamp(rounded, minimum, maximum));
   }

   public Supplier<Float> getMinimumSupplier() {
      return this.minimumSupplier;
   }

   public SliderSetting withStep(float step) {
      this.step = step;
      return this;
   }

   public SliderSetting withMaximum(Supplier<Float> supplier) {
      this.maximumSupplier = supplier;
      this.setValue(this.getValue());
      return this;
   }

   public SliderValueType getValueType() {
      return this.valueType;
   }

   public SliderSetting visibleWhen(BooleanSupplier visibility) {
      this.setVisibility(visibility);
      return this;
   }

   public void setClampedValue(float value) {
      super.setValue(Math.clamp(value, this.getMinimum(), this.getMaximum()));
   }

   public float getStep() {
      return this.step;
   }
}
