package sg.ec;

/** One UI row backed by two ordinary slider keys for config and script compatibility. */
public final class MinMaxSetting extends Setting<SliderSetting> {
   final SliderSetting low, high;
   private String text;
   private float lastLow, lastHigh;

   public MinMaxSetting(String name, SliderSetting low, SliderSetting high) {
      super(name, low);
      this.low = low;
      this.high = high;
      low.maximumFrom(high);
      setVisibility(() -> low.getVisibility().getAsBoolean() && high.getVisibility().getAsBoolean());
   }

   @Override public MinMaxSetting visibleWhen(java.util.function.BooleanSupplier predicate) {
      setVisibility(predicate);
      return this;
   }

   void normalize() {
      float a = low.getValue(), b = high.getValue();
      if (!Float.isFinite(a)) a = low.getDefaultValue();
      if (!Float.isFinite(b)) b = high.getDefaultValue();
      high.setRawValue(high.getBounds().y);
      low.setValue(Math.min(a,b));
      high.setValue(Math.max(a,b));
   }

   public float sample() {
      float min = low.getValue(), max = high.getValue();
      return max <= min ? min : (float)java.util.concurrent.ThreadLocalRandom.current().nextDouble(min,max);
   }

   private float start() { return low.getBounds().x; }
   private float span() { return high.getBounds().y - start(); }
   float fraction(SliderSetting endpoint) {
      return span() <= 0 ? 0 : Math.clamp((endpoint.getValue()-start())/span(), 0f, 1f);
   }

   SliderSetting nearest(float fraction) {
      return fraction <= (fraction(low)+fraction(high))*.5f ? low : high;
   }

   void move(SliderSetting endpoint, float fraction) {
      endpoint.setValue(start() + span()*Math.clamp(fraction, 0f, 1f));
   }

   private static String number(float value) {
      return value == (int)value ? Integer.toString((int)value) : Float.toString(value);
   }

   String label() {
      if (text == null || lastLow != low.getValue() || lastHigh != high.getValue()) {
         lastLow = low.getValue();
         lastHigh = high.getValue();
         text = number(lastLow) + " – " + number(lastHigh);
      }
      return text;
   }
}
