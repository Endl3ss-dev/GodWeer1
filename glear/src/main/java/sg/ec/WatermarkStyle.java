package sg.ec;

/** [+] Local display overrides only. The clock and connection are never modified. */
public final class WatermarkStyle {
   private final MultiToggleSetting elements;
   private final BooleanSetting logoThemed = new BooleanSetting("Логотип в цвете темы", false);
   private final BooleanSetting useFps = new BooleanSetting("Кастомный FPS", false);
   private final BooleanSetting useNick = new BooleanSetting("Кастомный NickName", false);
   private final BooleanSetting useTime = new BooleanSetting("Кастомное время", false);
   private final TextSetting fps = new TextSetting("Значение FPS", "240").withInputMode(TextInputMode.NUMBER);
   private final TextSetting nick = new TextSetting("Ник на панели", "").withInputMode(TextInputMode.STRING);
   private final TextSetting time = new TextSetting("Время (ЧЧ:ММ)", "12:00").withInputMode(TextInputMode.STRING);
   final TextSetting order = new TextSetting("Порядок Watermark", WatermarkLayout.DEFAULT).visibleWhen(() -> false);

   public WatermarkStyle(MultiToggleSetting elements) {
      this.elements = elements;
      logoThemed.visibleWhen(this::visible);
      useFps.visibleWhen(this::visible);
      useNick.visibleWhen(this::visible);
      useTime.visibleWhen(this::visible);
      fps.visibleWhen(() -> visible() && useFps.getValue());
      nick.visibleWhen(() -> visible() && useNick.getValue());
      time.visibleWhen(() -> visible() && useTime.getValue());
   }

   public Setting<?>[] settings() {
      return new Setting<?>[]{logoThemed, useFps, fps, useNick, nick, useTime, time, order};
   }

   private boolean visible() { return elements.isSelected("Логотип"); }

   boolean themedLogo() { return logoThemed.getValue(); }

   // Backdrop shader settings were removed; default is pure Darkness 100.
   float blur() { return 0.0F; }
   float glass() { return 0.0F; }
   float liquid() { return 0.0F; }
   float speed() { return 0.0F; }
   float darkness() { return 1.0F; }
   float rim() { return 0.0F; }
   float tint() { return 0.0F; }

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
