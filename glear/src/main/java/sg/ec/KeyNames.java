package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.lwjgl.glfw.GLFW;

public class KeyNames {
   private static final String аиЗ = new String("A");
   private static final String аиН = new String("B");
   private static final String аиЩ = new String("C");
   private static final String аиа = new String("D");
   private static final String аис = new String("E");
   private static final String аих = new String("F");
   private static final String аи必 = new String("G");
   private static final String аиП = new String("H");
   private static final String аиф = new String("I");
   private static final String аил = new String("J");
   private static final String аиД = new String("K");
   private static final String аиШ = new String("L");
   private static final String аиР = new String("M");
   private static final String аиз = new String("N");
   private static final String аир = new String("O");
   private static final String аиГ = new String("P");
   private static final String аит = new String("Q");
   private static final String аиА = new String("R");
   private static final String аиг = new String("S");
   private static final String аиЖ = new String("T");
   private static final String аиЭ = new String("U");
   private static final String аиЙ = new String("V");
   private static final String аиФ = new String("W");
   private static final String аиЮ = new String("X");
   private static final String аиъ = new String("Y");
   private static final String аиЛ = new String("Z");
   private static final String аиO = new String("0");
   private static final String аиТ = new String("1");
   private static final String аиЧ = new String("2");
   private static final String аив = new String("3");
   private static final String аиж = new String("4");
   private static final String аищ = new String("5");
   private static final String аи7 = new String("6");
   private static final String аиl = new String("7");
   private static final String аио = new String("8");
   private static final String аиЪ = new String("9");
   private static final String аий = new String("F1");
   private static final String аиЯ = new String("F2");
   private static final String аиЦ = new String("F3");
   private static final String аи4 = new String("F4");
   private static final String аия = new String("F5");
   private static final String аи5 = new String("F6");
   private static final String аиэ = new String("F7");
   private static final String аи2 = new String("F8");
   private static final String аи6 = new String("F9");
   private static final String аи8 = new String("F10");
   private static final String аию = new String("F11");
   private static final String аим = new String("F12");
   private static final String аиь = new String("NUMPAD1");
   private static final String аии = new String("NUMPAD2");
   private static final String аие = new String("NUMPAD3");
   private static final String аиМ = new String("NUMPAD4");
   private static final String аич = new String("NUMPAD5");
   private static final String аип = new String("NUMPAD6");
   private static final String аиЫ = new String("NUMPAD7");
   private static final String аи诶 = new String("NUMPAD8");
   private static final String аиБ = new String("NUMPAD9");
   private static final String аи西 = new String("SPACE");
   private static final String аиК = new String("ENTER");
   private static final String аи弟 = new String("ESCAPE");
   private static final String аиО = new String("HOME");
   private static final String аиВ = new String("INSERT");
   private static final String аиЬ = new String("DELETE");
   private static final String аиУ = new String("END");
   private static final String аиб = new String("PAGEUP");
   private static final String аиС = new String("PAGEDOWN");
   private static final String аид = new String("RIGHT");
   private static final String аиИ = new String("LEFT");
   private static final String аи9 = new String("DOWN");
   private static final String аик = new String("UP");
   private static final String аи3 = new String("RIGHT_SHIFT");
   private static final String аи衣 = new String("LEFT_SHIFT");
   private static final String аиХ = new String("RIGHT_CONTROL");
   private static final String аи1 = new String("LEFT_CONTROL");
   private static final String аин = new String("RIGHT_ALT");
   private static final String аи_ = new String("LEFT_ALT");
   private static final String аи0 = new String("RIGHT_SUPER");
   private static final String аиу = new String("LEFT_SUPER");
   private static final String аиI = new String("MENU");
   private static final String аиы = new String("CAPS_LOCK");
   private static final String аиш = new String("NUM_LOCK");
   private static final String аиц = new String("SCROLL_LOCK");
   private static final String аеЕ = new String("KP_DECIMAL");
   private static final String аеЗ = new String("KP_DIVIDE");
   private static final String аеН = new String("KP_MULTIPLY");
   private static final String аеЩ = new String("KP_SUBTRACT");
   private static final String аеа = new String("KP_PLUS");
   private static final String аес = new String("KP_ENTER");
   private static final String аех = new String("KP_EQUAL");
   private static final String ае必 = new String("APOSTROPHE");
   private static final String аеП = new String("SLASH");
   private static final String аеф = new String("-");
   private static final String аел = new String("+");
   private static final String аеД = new String("BACK");
   private static final String аеШ = new String("BACKSLASH");
   private static final String аеР = new String(".");
   private static final String аез = new String("COMMA");
   private static final String аер = new String("PAUSE");
   private static final String аеГ = new String("M1");
   private static final String ает = new String("M2");
   private static final String аеА = new String("M3");
   private static final String аег = new String("M4");
   private static final String аеЖ = new String("M5");
   private static final String аеЭ = new String("GRAVE");
   public static final Map<String, Integer> CODES_BY_NAME = new HashMap<>();
   public static final Map<Integer, String> NAMES_BY_CODE = new HashMap<>();

   public static int findNativeKeyCode(String name) {
      for (int keyCode = 30; keyCode < 348; keyCode++) {
         String nativeName = GLFW.glfwGetKeyName(keyCode, -1);
         if (nativeName != null && nativeName.equalsIgnoreCase(name)) {
            return keyCode;
         }
      }

      return -1;
   }

   private static void populateReverseNames() {
      for (Entry entry : CODES_BY_NAME.entrySet()) {
         NAMES_BY_CODE.put((Integer)entry.getValue(), (String)entry.getKey());
      }
   }

   private static void populateKeyCodes() {
      CODES_BY_NAME.put(аиЗ, 65);
      CODES_BY_NAME.put(аиН, 66);
      CODES_BY_NAME.put(аиЩ, 67);
      CODES_BY_NAME.put(аиа, 68);
      CODES_BY_NAME.put(аис, 69);
      CODES_BY_NAME.put(аих, 70);
      CODES_BY_NAME.put(аи必, 71);
      CODES_BY_NAME.put(аиП, 72);
      CODES_BY_NAME.put(аиф, 73);
      CODES_BY_NAME.put(аил, 74);
      CODES_BY_NAME.put(аиД, 75);
      CODES_BY_NAME.put(аиШ, 76);
      CODES_BY_NAME.put(аиР, 77);
      CODES_BY_NAME.put(аиз, 78);
      CODES_BY_NAME.put(аир, 79);
      CODES_BY_NAME.put(аиГ, 80);
      CODES_BY_NAME.put(аит, 81);
      CODES_BY_NAME.put(аиА, 82);
      CODES_BY_NAME.put(аиг, 83);
      CODES_BY_NAME.put(аиЖ, 84);
      CODES_BY_NAME.put(аиЭ, 85);
      CODES_BY_NAME.put(аиЙ, 86);
      CODES_BY_NAME.put(аиФ, 87);
      CODES_BY_NAME.put(аиЮ, 88);
      CODES_BY_NAME.put(аиъ, 89);
      CODES_BY_NAME.put(аиЛ, 90);
      CODES_BY_NAME.put(аиO, 48);
      CODES_BY_NAME.put(аиТ, 49);
      CODES_BY_NAME.put(аиЧ, 50);
      CODES_BY_NAME.put(аив, 51);
      CODES_BY_NAME.put(аиж, 52);
      CODES_BY_NAME.put(аищ, 53);
      CODES_BY_NAME.put(аи7, 54);
      CODES_BY_NAME.put(аиl, 55);
      CODES_BY_NAME.put(аио, 56);
      CODES_BY_NAME.put(аиЪ, 57);
      CODES_BY_NAME.put(аий, 290);
      CODES_BY_NAME.put(аиЯ, 291);
      CODES_BY_NAME.put(аиЦ, 292);
      CODES_BY_NAME.put(аи4, 293);
      CODES_BY_NAME.put(аия, 294);
      CODES_BY_NAME.put(аи5, 295);
      CODES_BY_NAME.put(аиэ, 296);
      CODES_BY_NAME.put(аи2, 297);
      CODES_BY_NAME.put(аи6, 298);
      CODES_BY_NAME.put(аи8, 299);
      CODES_BY_NAME.put(аию, 300);
      CODES_BY_NAME.put(аим, 301);
      CODES_BY_NAME.put(аиь, 321);
      CODES_BY_NAME.put(аии, 322);
      CODES_BY_NAME.put(аие, 323);
      CODES_BY_NAME.put(аиМ, 324);
      CODES_BY_NAME.put(аич, 325);
      CODES_BY_NAME.put(аип, 326);
      CODES_BY_NAME.put(аиЫ, 327);
      CODES_BY_NAME.put(аи诶, 328);
      CODES_BY_NAME.put(аиБ, 329);
      CODES_BY_NAME.put(аи西, 32);
      CODES_BY_NAME.put(аиК, 257);
      CODES_BY_NAME.put(аи弟, 256);
      CODES_BY_NAME.put(аиО, 268);
      CODES_BY_NAME.put(аиВ, 260);
      CODES_BY_NAME.put(аиЬ, 261);
      CODES_BY_NAME.put(аиУ, 269);
      CODES_BY_NAME.put(аиб, 266);
      CODES_BY_NAME.put(аиС, 267);
      CODES_BY_NAME.put(аид, 262);
      CODES_BY_NAME.put(аиИ, 263);
      CODES_BY_NAME.put(аи9, 264);
      CODES_BY_NAME.put(аик, 265);
      CODES_BY_NAME.put(аи3, 344);
      CODES_BY_NAME.put(аи衣, 340);
      CODES_BY_NAME.put(аиХ, 345);
      CODES_BY_NAME.put(аи1, 341);
      CODES_BY_NAME.put(аин, 346);
      CODES_BY_NAME.put(аи_, 342);
      CODES_BY_NAME.put(аи0, 347);
      CODES_BY_NAME.put(аиу, 343);
      CODES_BY_NAME.put(аиI, 348);
      CODES_BY_NAME.put(аиы, 280);
      CODES_BY_NAME.put(аиш, 282);
      CODES_BY_NAME.put(аиц, 281);
      CODES_BY_NAME.put(аеЕ, 330);
      CODES_BY_NAME.put(аеЗ, 331);
      CODES_BY_NAME.put(аеН, 332);
      CODES_BY_NAME.put(аеЩ, 333);
      CODES_BY_NAME.put(аеа, 334);
      CODES_BY_NAME.put(аес, 335);
      CODES_BY_NAME.put(аех, 336);
      CODES_BY_NAME.put(ае必, 39);
      CODES_BY_NAME.put(аеП, 47);
      CODES_BY_NAME.put(аеф, 45);
      CODES_BY_NAME.put(аел, 61);
      CODES_BY_NAME.put(аеД, 259);
      CODES_BY_NAME.put(аеШ, 92);
      CODES_BY_NAME.put(аеР, 46);
      CODES_BY_NAME.put(аез, 44);
      CODES_BY_NAME.put(аер, 284);
      CODES_BY_NAME.put(аеГ, 0);
      CODES_BY_NAME.put(ает, 1);
      CODES_BY_NAME.put(аеА, 2);
      CODES_BY_NAME.put(аег, 3);
      CODES_BY_NAME.put(аеЖ, 4);
      CODES_BY_NAME.put(аеЭ, 96);
   }

   static {
      populateKeyCodes();
      populateReverseNames();
   }
}
