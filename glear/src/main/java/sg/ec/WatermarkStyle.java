package sg.ec;

/** [+] Local display overrides only. The clock and connection are never modified. */
public final class WatermarkStyle {
   private final MultiToggleSetting elements;
   private final MultiToggleSetting effects = new MultiToggleSetting("Шейдеры Watermark",
      new SettingOption("Blur", true), new SettingOption("Glass", true),
      new SettingOption("LiquidGlass", false), new SettingOption("Darkness", true));
   private final SliderSetting blur = new SliderSetting("Радиус Blur", 4, 0, 12).withStep(.25F);
   private final SliderSetting glass = new SliderSetting("Блик Glass", 28, 0, 100).withStep(1);
   private final SliderSetting rim = new SliderSetting("Контур стекла", 32, 0, 100).withStep(1);
   private final SliderSetting tint = new SliderSetting("Оттенок темы", 8, 0, 100).withStep(1);
   private final SliderSetting liquid = new SliderSetting("Преломление LiquidGlass", 4, 0, 12).withStep(.25F);
   private final SliderSetting speed = new SliderSetting("Скорость волн", .8F, 0, 3).withStep(.05F);
   private final SliderSetting darkness = new SliderSetting("Затемнение Darkness", 75, 0, 100).withStep(1);
   private final BooleanSetting useFps = new BooleanSetting("Кастомный FPS", false);
   private final BooleanSetting useNick = new BooleanSetting("Кастомный NickName", false);
   private final BooleanSetting useTime = new BooleanSetting("Кастомное время", false);
   private final TextSetting fps = new TextSetting("Значение FPS", "240").withInputMode(TextInputMode.NUMBER);
   private final TextSetting nick = new TextSetting("Ник на панели", "").withInputMode(TextInputMode.STRING);
   private final TextSetting time = new TextSetting("Время (ЧЧ:ММ)", "12:00").withInputMode(TextInputMode.STRING);
   final TextSetting order = new TextSetting("Порядок Watermark", WatermarkLayout.DEFAULT).visibleWhen(() -> false);

   public WatermarkStyle(MultiToggleSetting elements) {
      this.elements = elements;
      effects.visibleWhen(this::backdropVisible);
      blur.visibleWhen(() -> backdropVisible() && enabled("Blur"));
      glass.visibleWhen(() -> backdropVisible() && enabled("Glass"));
      rim.visibleWhen(this::hasGlass);
      tint.visibleWhen(this::hasGlass);
      liquid.visibleWhen(() -> backdropVisible() && enabled("LiquidGlass"));
      speed.visibleWhen(() -> backdropVisible() && enabled("LiquidGlass"));
      darkness.visibleWhen(() -> backdropVisible() && enabled("Darkness"));
      useFps.visibleWhen(this::visible);
      useNick.visibleWhen(this::visible);
      useTime.visibleWhen(this::visible);
      fps.visibleWhen(() -> visible() && useFps.getValue());
      nick.visibleWhen(() -> visible() && useNick.getValue());
      time.visibleWhen(() -> visible() && useTime.getValue());
   }

   public Setting<?>[] settings() {
      return new Setting<?>[]{useFps, fps, useNick, nick, useTime, time, effects, blur, glass, rim, tint, liquid, speed, darkness, order};
   }

   private boolean visible() { return elements.isSelected("Логотип"); }
   private boolean backdropVisible() {
      return elements.isSelected("Логотип")
         || elements.isSelected("Горячие клавиши")
         || elements.isSelected("ArrayList");
   }
   private boolean enabled(String name) { return effects.isSelected(name); }
   private boolean hasGlass() { return backdropVisible() && (enabled("Glass") || enabled("LiquidGlass")); }

   // Module.loadSettings uses setRawValue, including for stale or hand-edited profiles.
   private static float value(SliderSetting s) {
      float v = s.getValue();
      return Float.isFinite(v) ? Math.clamp(v, s.getMinimum(), s.getMaximum()) : s.getDefaultValue();
   }

   float blur() { return enabled("Blur") ? value(blur) : 0; }
   float glass() { return enabled("Glass") ? value(glass) * .01F : 0; }
   float liquid() { return enabled("LiquidGlass") ? value(liquid) : 0; }
   float speed() { return enabled("LiquidGlass") ? value(speed) : 0; }
   float darkness() { return enabled("Darkness") ? value(darkness) * .01F : 0; }
   float rim() { return hasGlass() ? value(rim) * .01F : 0; }
   float tint() { return hasGlass() ? value(tint) * .01F : 0; }

   int fps(int live) {
      String text = fps.getValue();
      if (!useFps.getValue() || text == null || text.isEmpty() || text.length() > 6) return live;
      int result = 0;
      for (int i = 0; i < text.length(); i++) {
         int d = text.charAt(i) - '0';
         if (d < 0 || d > 9) return live;
         result = result * 10 + d;
      }
      return result;
   }

   String nickname(String live) {
      String text = nick.getValue();
      if (!useNick.getValue() || text == null || text.length() > 32 || text.isBlank()) return live;
      for (int i = 0; i < text.length(); i++) {
         if (Character.isISOControl(text.charAt(i)) || text.charAt(i) == '§') return live;
      }
      return text;
   }

   int minuteOfDay(int live) {
      String text = time.getValue();
      if (!useTime.getValue() || text == null || text.length() != 5 || text.charAt(2) != ':') return live;
      for (int i = 0; i < 5; i++) {
         if (i != 2 && (text.charAt(i) < '0' || text.charAt(i) > '9')) return live;
      }
      int h = (text.charAt(0) - '0') * 10 + text.charAt(1) - '0';
      int m = (text.charAt(3) - '0') * 10 + text.charAt(4) - '0';
      return h < 24 && m < 60 ? h * 60 + m : live;
   }
}
