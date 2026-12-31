package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Arrays;
import java.util.Locale;
import java.util.function.IntPredicate;
import org.lwjgl.glfw.GLFW;

public final class KeyChord {
   private final int[] keys;
   private final String displayName;
   private static final String KEY_SEPARATOR_REGEX = new String("\\+");
   private static final String ЗЛЗ = new String("LALT");
   private static final String ЗЛН = new String("RALT");
   private static final String ЗЛЩ = new String("CTRL");
   private static final String ЗЛа = new String("LCTRL");
   private static final String ЗЛс = new String("CONTROL");
   private static final String ЗЛх = new String("RCTRL");
   private static final String ЗЛ必 = new String("SHIFT");
   private static final String ЗЛП = new String("LSHIFT");
   private static final String ЗЛф = new String("RSHIFT");
   private static final String ЗЛл = new String("ALT");
   private static final String ЗЛД = new String("ESC");
   private static final String ЗЛШ = new String("LEFT_ALT");
   private static final String ЗЛР = new String("RIGHT_ALT");
   private static final String ЗЛз = new String("LEFT_CONTROL");
   private static final String ЗЛр = new String("RIGHT_CONTROL");
   private static final String ЗЛГ = new String("LEFT_SHIFT");
   private static final String ЗЛт = new String("RIGHT_SHIFT");
   private static final String ЗЛА = new String("LEFT_ALT");
   private static final String ЗЛг = new String("ESCAPE");
   private static final String DISPLAY_SPACE = new String(" ");

   public static KeyChord parse(String text) {
      String normalized = text.trim().toUpperCase(Locale.ROOT);
      String[] parts = normalized.split(KEY_SEPARATOR_REGEX, -1);
      int[] keyCodes = new int[parts.length];

      for (int index = 0; index < parts.length; index++) {
         String keyName = parts[index].trim();

         keyName = switch (keyName) {
            case "LALT" -> ЗЛШ;
            case "RALT" -> ЗЛР;
            case "CTRL", "LCTRL", "CONTROL" -> ЗЛз;
            case "RCTRL" -> ЗЛр;
            case "SHIFT", "LSHIFT" -> ЗЛГ;
            case "RSHIFT" -> ЗЛт;
            case "ALT" -> ЗЛА;
            case "ESC" -> ЗЛг;
            default -> keyName;
         };

         try {
            keyCodes[index] = GLFW.class.getField("GLFW_KEY_" + keyName).getInt(null);
         } catch (ReflectiveOperationException var8) {
            throw new IllegalArgumentException("Неизвестная клавиша: " + parts[index]);
         }

         int keyCode = keyCodes[index];
         if (keyCode < 32 || Arrays.stream(keyCodes, 0, index).anyMatch(previousKey -> previousKey == keyCode)) {
            throw new IllegalArgumentException("Недопустимая или повторяющаяся клавиша: " + parts[index]);
         }
      }

      return new KeyChord(keyCodes, normalized.replace(DISPLAY_SPACE, ""));
   }

   private KeyChord(int[] keys, String displayName) {
      this.keys = keys;
      this.displayName = displayName;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public boolean matches(int pressedKey, IntPredicate isDown) {
      return Arrays.stream(this.keys).anyMatch(key -> key == pressedKey)
         && Arrays.stream(this.keys).allMatch(otherKey -> otherKey == pressedKey || isDown.test(otherKey));
   }
}
