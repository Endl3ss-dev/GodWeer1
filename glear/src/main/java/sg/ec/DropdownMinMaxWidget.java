package sg.ec;

final class DropdownMinMaxWidget extends DropdownComponent {
   private final MinMaxSetting range;
   private final MinMaxControl control;
   DropdownMinMaxWidget(MinMaxSetting range) {
      this.range = range;
      control = new MinMaxControl(range);
      setHeight(26);
   }
   private float track() { return Math.max(1,getWidth()-20); }
   private float fraction(double mx) { return (float)(mx-getX()-10)/track(); }
   @Override public boolean isVisible() { return range.getVisibility().getAsBoolean(); }
   @Override public void render(float mx, float my, float opacity) {
      float alpha = opacity*getVisibilityAnimation().getValue();
      control.draw(getX()+10,getY(),track(),getY()+20,ThemeAlphaColors.text(122.4+132.6*alpha),
         ColorUtils.lerpRgbaVector(ThemeAlphaColors.text(30.6),ThemeEditor.Я(ThemeColorRole.MAIN),alpha),
         ThemeAlphaColors.text(61.2+193.8*alpha),ThemeAlphaColors.outline(10.2),contains(mx,my));
   }
   @Override public void mouseClicked(float mx, float my, int button) {
      if (contains(mx,my) && my>=getY()+13) control.press(fraction(mx),button);
   }
   @Override public void mouseReleased(float mx, float my, int button) { control.release(); }
   @Override public void clearFocus() { control.release(); }
   @Override public boolean mouseDragged(double mx, double my, int button, double dx, double dy) {
      return button == 0 && control.drag(fraction(mx));
   }
   @Override public boolean mouseScrolled(double mx, double my, double amount) {
      return contains((float)mx,(float)my) && control.scroll(fraction(mx),amount);
   }
}
