package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ThemePresets {
   private static final String 必НМ = new String("Радужная");
   private static final double 必Ню = 255.0;
   private static final double 必Нм = 255.0;
   private static final double 必Нь = 255.0;
   private static final double 必Ни = 255.0;
   private static final double 必Не = 255.0;
   private static final String 必Ны = new String("Алый");
   private static final float 必Нч = 0.85F;
   private static final float 必Нп = 0.16F;
   private static final float 必НЫ = 0.08F;
   private static final float 必Н诶 = 0.1F;
   private static final long 必НБ = 5000L;
   private static final float 必Н西 = 5000.0F;
   private static final double 必НК = 225.0;
   private static final double 必Н弟 = 195.0;
   private static final double 必НО = 170.0;
   private static final double 必НВ = 215.0;
   private static final double 必НЬ = 255.0;
   private static final double 必НУ = 225.0;
   private static final double 必Нб = 255.0;
   private static final double 必НС = 32.0;
   private static final double 必Нд = 28.0;
   private static final double 必НИ = 150.0;
   private static final double 必Н9 = 255.0;
   private static final double 必Нк = 255.0;
   private static final double 必Н3 = 255.0;
   private static final double 必Н衣 = 255.0;
   private static final double 必НХ = 255.0;
   private static final double 必Н1 = 255.0;
   private static final double 必Нн = 255.0;
   private static final double 必Н_ = 255.0;
   private static final double 必Н0 = 255.0;
   private static final double 必Ну = 255.0;
   private static final double 必НI = 255.0;
   private static final String 必Нш = new String("Коралл");
   private static final String 必Нц = new String("Янтарь");
   private static final String 必ЩЕ = new String("Лайм");
   private static final String 必ЩЗ = new String("Изумруд");
   private static final String 必ЩН = new String("Мята");
   private static final String 必ЩЩ = new String("Бирюза");
   private static final String 必Ща = new String("Небо");
   private static final String 必Щс = new String("Лазурь");
   private static final String 必Щх = new String("Индиго");
   private static final String 必Щ必 = new String("Фиалка");
   private static final String 必ЩП = new String("Орхидея");
   private static final String 必Щф = new String("Роза");
   private static final String 必Щл = new String("Сталь");
   private static final String 必ЩД = new String("Снег");
   private static final String 必ЩШ = new String("Рубин");
   private static final String 必ЩР = new String("Персик");
   private static final String 必Щз = new String("Золото");
   private static final String 必Щр = new String("Олива");
   private static final String 必ЩГ = new String("Аквамарин");
   private static final String 必Щт = new String("Кобальт");
   private static final String 必ЩА = new String("Слива");
   private static final String 必Щг = new String("Фуксия");
   private static final String 必ЩЖ = new String("Шоколад");
   private static final String 必ЩЭ = new String("Графит");
   private static final String 必ЩЙ = new String("Радужная");
   private static final String 必ЩФ = new String("Синий + Красный");
   private static final String 必ЩЮ = new String("Океан + Закат");
   private static final String 必Щъ = new String("Лед + Пламя");
   private static final String 必ЩЛ = new String("Мята + Малина");
   private static final String 必ЩO = new String("Лаванда + Персик");
   private static final String 必ЩТ = new String("Изумруд + Золото");
   private static final String 必ЩЧ = new String("Ночь + Неон");
   private static final String 必Щв = new String("Сакура + Индиго");
   private static final String 必Щж = new String("Циан + Пурпур");
   private static final String 必Щщ = new String("Лайм + Ультра");
   private static final String 必Щ7 = new String("Кобальт + Янтарь");
   private static final String 必Щl = new String("Вино + Лёд");
   private static final String 必Що = new String("Лес + Заря");
   private static final String 必ЩЪ = new String("Глубина + Коралл");
   private static final String 必Щй = new String("Фиолет + Бирюза");
   private static final String 必ЩЯ = new String("Рубин + Лёд");
   private static final String 必ЩЦ = new String("Манго + Индиго");
   private static final String 必Щ4 = new String("Олива + Коралл");
   private static final String 必Щя = new String("Черника + Лимон");
   private static final String 必Щ5 = new String("Графит + Неон");
   private static final String 必Щэ = new String("Шоколад + Мята");
   private static final String 必Щ2 = new String("Фуксия + Циан");
   private static final String 必Щ6 = new String("Золото + Фиолет");
   private static final String 必Щ8 = new String("Аква + Роза");
   private static final String 必Щю = new String("Слива + Янтарь");
   private static final List<ThemePresets.Preset> PRESETS = new ArrayList<>();

   private static void addSolid(String name, int red, int green, int blue) {
      int color = ColorUtils.packArgb(red, green, blue, 255.0);
      PRESETS.add(new ThemePresets.Preset(name, ThemePresets.Kind.SOLID, color, color));
   }

   private ThemePresets() {
   }

   public static boolean isRainbow(String name) {
      return name != null && 必НМ.equalsIgnoreCase(name.trim());
   }

   private static void addDual(String name, int primaryRed, int primaryGreen, int primaryBlue, int secondaryRed, int secondaryGreen, int secondaryBlue) {
      PRESETS.add(
         new ThemePresets.Preset(
            name,
            ThemePresets.Kind.DUAL,
            ColorUtils.packArgb(primaryRed, primaryGreen, primaryBlue, 255.0),
            ColorUtils.packArgb(secondaryRed, secondaryGreen, secondaryBlue, 255.0)
         )
      );
   }

   public static float getRainbowPhase() {
      return (float)(System.currentTimeMillis() % 5000L) / 5000.0F;
   }

   private static int[] createPalette(int primary, int secondary) {
      int red = ColorUtils.red(primary);
      int green = ColorUtils.green(primary);
      int blue = ColorUtils.blue(primary);
      int backgroundRed = clamp(11 + red / 32, 11, 20);
      int backgroundGreen = clamp(11 + green / 32, 11, 20);
      int backgroundBlue = clamp(13 + blue / 28, 13, 22);
      int background = ColorUtils.packArgb(backgroundRed, backgroundGreen, backgroundBlue, 225.0);
      int backgroundTwo = ColorUtils.packArgb(backgroundRed, backgroundGreen, backgroundBlue, 195.0);
      int backgroundThree = ColorUtils.packArgb(backgroundRed, backgroundGreen, backgroundBlue, 170.0);
      int shadow = ColorUtils.packArgb(0, 0, 0, 215.0);
      int disabledFill = ColorUtils.packArgb(30, 30, 36, 255.0);
      int selectedFill = ColorUtils.packArgb(30, 30, 37, 225.0);
      int highlight = ColorUtils.packArgb(clamp(red + 35, 0, 255), clamp(green + 30, 0, 255), clamp(blue + 30, 0, 255), 255.0);
      return new int[]{
         primary,
         secondary,
         ColorUtils.packArgb(255, 255, 255, 32.0),
         background,
         shadow,
         ColorUtils.packArgb(255, 255, 255, 28.0),
         ColorUtils.packArgb(red, green, blue, 150.0),
         primary,
         disabledFill,
         highlight,
         selectedFill,
         ColorUtils.packArgb(240, 240, 243, 255.0),
         ColorUtils.packArgb(156, 158, 165, 255.0),
         ColorUtils.packArgb(156, 158, 165, 255.0),
         ColorUtils.packArgb(240, 240, 243, 255.0),
         ColorUtils.packArgb(236, 236, 239, 255.0),
         ColorUtils.packArgb(130, 132, 140, 255.0),
         ColorUtils.packArgb(130, 132, 140, 255.0),
         ColorUtils.packArgb(255, 255, 255, 255.0),
         ColorUtils.packArgb(110, 112, 120, 255.0),
         ColorUtils.packArgb(255, 255, 255, 255.0),
         ColorUtils.packArgb(200, 200, 205, 255.0),
         backgroundTwo,
         backgroundThree,
         backgroundTwo
      };
   }

   public static List<ThemePresets.Preset> getAll() {
      return Collections.unmodifiableList(PRESETS);
   }

   public static int rainbowColor(ThemeColorRole role, int alpha) {
      float phaseOffset = switch (role) {
         case MAIN_TWO -> 0.16F;
         case CIRCLE -> 0.08F;
         case SCROLL -> 0.1F;
         default -> 0.0F;
      };
      return rainbowColor(phaseOffset, alpha);
   }

   private static int clamp(int value, int minimum, int maximum) {
      return Math.max(minimum, Math.min(maximum, value));
   }

   private static void addRainbow(String name) {
      PRESETS.add(
         new ThemePresets.Preset(name, ThemePresets.Kind.SOLID, ColorUtils.packArgb(255, 90, 160, 255.0), ColorUtils.packArgb(80, 210, 255, 255.0), true)
      );
   }

   public static int rainbowColor(float phaseOffset, int alpha) {
      float hue = (getRainbowPhase() + phaseOffset) % 1.0F;
      if (hue < 0.0F) {
         hue++;
      }

      int rgb = Color.HSBtoRGB(hue, 0.85F, 1.0F);
      return ColorUtils.packArgb(ColorUtils.red(rgb), ColorUtils.green(rgb), ColorUtils.blue(rgb), (double)alpha);
   }

   public static List<ThemePresets.Preset> getByKind(ThemePresets.Kind kind) {
      ArrayList presets = new ArrayList();

      for (ThemePresets.Preset preset : PRESETS) {
         if (preset.getKind() == kind) {
            presets.add(preset);
         }
      }

      return presets;
   }

   static {
      addSolid(必Ны, 220, 60, 60);
      addSolid(必Нш, 255, 112, 96);
      addSolid(必Нц, 245, 166, 35);
      addSolid(必ЩЕ, 140, 220, 70);
      addSolid(必ЩЗ, 46, 204, 113);
      addSolid(必ЩН, 80, 220, 180);
      addSolid(必ЩЩ, 45, 190, 200);
      addSolid(必Ща, 100, 180, 255);
      addSolid(必Щс, 64, 120, 255);
      addSolid(必Щх, 110, 90, 255);
      addSolid(必Щ必, 170, 100, 255);
      addSolid(必ЩП, 220, 100, 200);
      addSolid(必Щф, 255, 105, 150);
      addSolid(必Щл, 150, 165, 185);
      addSolid(必ЩД, 230, 235, 245);
      addSolid(必ЩШ, 190, 30, 70);
      addSolid(必ЩР, 255, 160, 110);
      addSolid(必Щз, 230, 190, 50);
      addSolid(必Щр, 140, 170, 50);
      addSolid(必ЩГ, 50, 210, 190);
      addSolid(必Щт, 40, 80, 210);
      addSolid(必ЩА, 130, 60, 150);
      addSolid(必Щг, 255, 50, 180);
      addSolid(必ЩЖ, 140, 85, 50);
      addSolid(必ЩЭ, 90, 100, 115);
      addRainbow(必ЩЙ);
      addDual(必ЩФ, 80, 150, 255, 230, 70, 70);
      addDual(必ЩЮ, 64, 170, 220, 255, 120, 70);
      addDual(必Щъ, 140, 210, 255, 255, 90, 50);
      addDual(必ЩЛ, 70, 220, 180, 235, 70, 120);
      addDual(必ЩO, 170, 130, 255, 255, 170, 120);
      addDual(必ЩТ, 40, 190, 120, 245, 190, 50);
      addDual(必ЩЧ, 90, 110, 255, 0, 245, 180);
      addDual(必Щв, 255, 140, 180, 100, 90, 230);
      addDual(必Щж, 40, 210, 230, 200, 70, 220);
      addDual(必Щщ, 160, 240, 60, 90, 80, 255);
      addDual(必Щ7, 50, 100, 230, 255, 170, 40);
      addDual(必Щl, 180, 50, 90, 150, 210, 255);
      addDual(必Що, 50, 160, 90, 255, 130, 80);
      addDual(必ЩЪ, 40, 80, 180, 255, 110, 100);
      addDual(必Щй, 150, 80, 255, 50, 210, 200);
      addDual(必ЩЯ, 190, 30, 70, 160, 210, 255);
      addDual(必ЩЦ, 255, 160, 40, 90, 80, 230);
      addDual(必Щ4, 130, 165, 50, 255, 110, 100);
      addDual(必Щя, 80, 70, 180, 235, 220, 60);
      addDual(必Щ5, 90, 100, 120, 0, 255, 170);
      addDual(必Щэ, 140, 85, 50, 70, 220, 180);
      addDual(必Щ2, 255, 50, 180, 40, 220, 230);
      addDual(必Щ6, 230, 190, 50, 150, 80, 255);
      addDual(必Щ8, 40, 200, 200, 255, 105, 150);
      addDual(必Щю, 130, 60, 150, 245, 166, 35);
   }

   public static enum Kind {
      SOLID("Однотонные"),
      DUAL("Двухцветные");

      private final String label;

      private Kind(String label) {
         this.label = label;
      }

      public String getLabel() {
         return this.label;
      }
   }

   public static final class Preset {
      private final String name;
      private final ThemePresets.Kind kind;
      private final int[] colors;
      private final int primary;
      private final int secondary;
      private final boolean rainbow;

      private Preset(String name, ThemePresets.Kind kind, int primary, int secondary, boolean rainbow) {
         this.name = name;
         this.kind = kind;
         this.primary = primary;
         this.secondary = secondary;
         this.rainbow = rainbow;
         this.colors = ThemePresets.createPalette(primary, secondary);
      }

      public int getPrimary() {
         return this.primary;
      }

      private Preset(String name, ThemePresets.Kind kind, int primary, int secondary) {
         this(name, kind, primary, secondary, false);
      }

      public ThemePresets.Kind getKind() {
         return this.kind;
      }

      public int getSecondary() {
         return this.secondary;
      }

      public String getName() {
         return this.name;
      }

      public boolean isRainbow() {
         return this.rainbow;
      }

      public int[] getColors() {
         return this.colors;
      }
   }
}
