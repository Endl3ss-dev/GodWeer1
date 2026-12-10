package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.player.PlayerSkin;

/**
 * Тонкая заглушка вместо модуля {@code FakeRek}.
 *
 * <p>Модуль удалён, поэтому подмены ников и скинов больше нет: методы возвращают исходные значения.
 * Класс оставлен ради миксинов скина и таб-листа, которые обращаются к нему напрямую.
 */
public final class FakeRekText {
   public static boolean isEnabled() {
      return false;
   }

   public static FormattedCharSequence transformSequence(FormattedCharSequence sequence) {
      return sequence;
   }

   public static Component transformComponent(Component component) {
      return component;
   }

   public static String transformText(String text) {
      return text;
   }

   public static PlayerSkin getPlayerSkin(String playerName, PlayerSkin fallback) {
      return fallback;
   }

   public static void invalidateCaches() {
   }

   private FakeRekText() {
   }
}
