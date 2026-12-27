package sg.ec;

/** Shared pointer capture, wheel handling and drawing for both ClickGUI layouts. */
final class MinMaxControl {
   private final MinMaxSetting range;
   private SliderSetting active;
   private double remainder;
   private boolean dragging;

   MinMaxControl(MinMaxSetting range) { this.range = range; }

   void press(float fraction, int button) {
      if (!range.getVisibility().getAsBoolean()) return;
      if (button == 1) {
         release();
         range.high.setRawValue(range.high.getDefaultValue());
         range.low.setRawValue(range.low.getDefaultValue());
      } else if (button == 0) {
         dragging = true;
         // With coincident handles the first motion, not a subpixel click, chooses the side.
         active = null;
         if (range.low.getValue().equals(range.high.getValue()) && Math.abs(fraction-range.fraction(range.low)) < .025f) return;
         drag(fraction);
      }
   }

   boolean drag(float fraction) {
      if (!dragging) return false;
      if (!range.getVisibility().getAsBoolean()) { release(); return false; }
      if (active == null) {
         if (Math.abs(fraction-range.fraction(range.low)) < .001f) return true;
         active = range.nearest(fraction);
      }
      range.move(active, fraction);
      return true;
   }

   void release() { dragging = false; active = null; remainder = 0; }

   boolean scroll(float fraction, double amount) {
      if ((KeyboardModifiers.getMask() & 2) == 0 || !range.getVisibility().getAsBoolean()) return false;
      if (Math.signum(amount) != Math.signum(remainder)) remainder = 0;
      remainder += amount;
      int steps = (int)remainder;
      remainder -= steps;
      SliderSetting endpoint = range.nearest(fraction);
      if (range.low.getValue().equals(range.high.getValue())) endpoint = amount > 0 ? range.high : range.low;
      if (steps != 0) endpoint.setValue(endpoint.getValue() + steps * endpoint.getStep());
      return true;
   }

   void draw(float x, float y, float width, float trackY, int text, int accent, int handle, int background, boolean hover) {
      String value = range.label();
      float w = GuiRenderContext.getTextWidth(SdfFonts.medium(), value, 12);
      GuiRenderContext.drawMarqueeText(SdfFonts.medium(), Localization.translate(range.getName()), x, y, 12, text, hover, Math.max(0, width-w-8));
      GuiRenderContext.drawText(SdfFonts.medium(), value, x+width-w, y, 12, accent);
      float a = x + width*range.fraction(range.low), b = x + width*range.fraction(range.high);
      GuiRenderContext.drawRoundedRect(x, trackY-2, width, 4, 2, background);
      if (b > a) GuiRenderContext.drawRoundedRect(a, trackY-2, b-a, 4, 2, accent);
      knob(a, trackY, handle, active == range.low);
      knob(b, trackY, handle, active == range.high);
   }

   private static void knob(float x, float y, int color, boolean selected) {
      float radius = selected ? 5 : 4;
      GuiRenderContext.drawRoundedRect(x-radius, y-radius, 2*radius, 2*radius, radius, color);
   }
}
