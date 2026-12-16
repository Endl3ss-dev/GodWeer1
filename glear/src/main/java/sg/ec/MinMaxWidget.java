package sg.ec;

final class MinMaxWidget extends SettingsWidget<MinMaxSetting> {
   private final MinMaxControl control;
   MinMaxWidget(MinMaxSetting setting) {
      super(setting, 36);
      control = new MinMaxControl(setting);
   }
   private float track() { return Math.max(1, width-10); }
   private float fraction(float mx) { return (mx-x-5)/track(); }
   private boolean over(float mx, float my) { return mx>=x && mx<=x+width && my>=y+16 && my<=y+36; }
   @Override public void resetInteraction() { control.release(); }
   @Override public void tickAnimations() { if (!setting.getVisibility().getAsBoolean()) control.release(); }
   @Override public void render(float mx, float my, float delta) {
      control.drag(fraction(mx));
      control.draw(x+5,y,track(),y+26,WindowThemePalette.getColor(ThemeColorRole.TEXT),
         WindowThemePalette.getColor(ThemeColorRole.MAIN), ColorUtils.opaqueRgb(245,245,245),
         ColorUtils.packArgb(0,0,0,110.0), over(mx,my));
   }
   @Override public void mouseClicked(float mx, float my, int button) {
      if (over(mx,my)) control.press(fraction(mx),button);
   }
   @Override public void mouseReleased(float mx, float my, int button) { control.release(); }
   @Override public boolean mouseScrolled(float mx, float my, double amount) {
      return over(mx,my) && control.scroll(fraction(mx),amount);
   }
}
