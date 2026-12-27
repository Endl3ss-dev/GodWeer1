package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public enum BackpackVariant {
   LEATHER("Кожаный", 10511680),
   WHITE("Белый", 16383998),
   ORANGE("Оранжевый", 16351261),
   MAGENTA("Пурпурный", 13061821),
   LIGHT_BLUE("Голубой", 3847130),
   YELLOW("Жёлтый", 16701501),
   LIME("Лаймовый", 8439583),
   PINK("Розовый", 15961002),
   GRAY("Серый", 4673362),
   LIGHT_GRAY("Светло-серый", 10329495),
   CYAN("Бирюзовый", 1481884),
   PURPLE("Фиолетовый", 8991416),
   BLUE("Синий", 3949738),
   BROWN("Коричневый", 8606770),
   GREEN("Зелёный", 6192150),
   RED("Красный", 11546150),
   BLACK("Чёрный", 1908001);

   private final String displayName;
   private final int rgb;

   private BackpackVariant(String displayName, int rgb) {
      this.displayName = displayName;
      this.rgb = rgb;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public float getRed() {
      return (float)(this.rgb >> 16 & 0xFF) / 255.0F;
   }

   public float getGreen() {
      return (float)(this.rgb >> 8 & 0xFF) / 255.0F;
   }

   public float getBlue() {
      return (float)(this.rgb & 0xFF) / 255.0F;
   }
}
