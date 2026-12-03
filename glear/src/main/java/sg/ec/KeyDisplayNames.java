package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class KeyDisplayNames {
   private static final String MOUSE_1_LABEL = new String("Mouse 1");
   private static final String MOUSE_2_LABEL = new String("Mouse 2");
   private static final String MOUSE_3_LABEL = new String("Mouse 3");
   private static final String MOUSE_4_LABEL = new String("Mouse 4");
   private static final String MOUSE_5_LABEL = new String("Mouse 5");
   private static final String SPACE_LABEL = new String("Sp");
   private static final String APOSTROPHE_LABEL = new String("Aps");
   private static final String COMMA_LABEL = new String(",");
   private static final String MINUS_LABEL = new String("-");
   private static final String PERIOD_LABEL = new String(".");
   private static final String SLASH_LABEL = new String("/");
   private static final String DIGIT_0_LABEL = new String("0");
   private static final String DIGIT_1_LABEL = new String("1");
   private static final String DIGIT_2_LABEL = new String("2");
   private static final String DIGIT_3_LABEL = new String("3");
   private static final String DIGIT_4_LABEL = new String("4");
   private static final String DIGIT_5_LABEL = new String("5");
   private static final String DIGIT_6_LABEL = new String("6");
   private static final String DIGIT_7_LABEL = new String("7");
   private static final String DIGIT_8_LABEL = new String("8");
   private static final String DIGIT_9_LABEL = new String("9");
   private static final String SEMICOLON_LABEL = new String(";");
   private static final String EQUAL_LABEL = new String("Equal");
   private static final String KEY_A_LABEL = new String("A");
   private static final String KEY_B_LABEL = new String("B");
   private static final String KEY_C_LABEL = new String("C");
   private static final String KEY_D_LABEL = new String("D");
   private static final String KEY_E_LABEL = new String("E");
   private static final String KEY_F_LABEL = new String("F");
   private static final String KEY_G_LABEL = new String("G");
   private static final String KEY_H_LABEL = new String("H");
   private static final String KEY_I_LABEL = new String("I");
   private static final String KEY_J_LABEL = new String("J");
   private static final String KEY_K_LABEL = new String("K");
   private static final String KEY_L_LABEL = new String("L");
   private static final String KEY_M_LABEL = new String("M");
   private static final String KEY_N_LABEL = new String("N");
   private static final String KEY_O_LABEL = new String("O");
   private static final String KEY_P_LABEL = new String("P");
   private static final String KEY_Q_LABEL = new String("Q");
   private static final String KEY_R_LABEL = new String("R");
   private static final String KEY_S_LABEL = new String("S");
   private static final String KEY_T_LABEL = new String("T");
   private static final String KEY_U_LABEL = new String("U");
   private static final String KEY_V_LABEL = new String("V");
   private static final String KEY_W_LABEL = new String("W");
   private static final String KEY_X_LABEL = new String("X");
   private static final String KEY_Y_LABEL = new String("Y");
   private static final String KEY_Z_LABEL = new String("Z");
   private static final String LEFT_BRACKET_LABEL = new String("[");
   private static final String BACKSLASH_LABEL = new String("Bs");
   private static final String RIGHT_BRACKET_LABEL = new String("]");
   private static final String GRAVE_ACCENT_LABEL = new String("`");
   private static final String WORLD_1_LABEL = new String("W1");
   private static final String WORLD_2_LABEL = new String("W2");
   private static final String ESCAPE_LABEL = new String("Esc");
   private static final String ENTER_LABEL = new String("Ent");
   private static final String TAB_LABEL = new String("Tab");
   private static final String BACKSPACE_LABEL = new String("Bs");
   private static final String INSERT_LABEL = new String("Ins");
   private static final String DELETE_LABEL = new String("Del");
   private static final String RIGHT_LABEL = new String("Rt");
   private static final String LEFT_LABEL = new String("Lt");
   private static final String DOWN_LABEL = new String("Dw");
   private static final String UP_LABEL = new String("Up");
   private static final String PAGE_UP_LABEL = new String("RaUp");
   private static final String PAGE_DOWN_LABEL = new String("PaDw");
   private static final String HOME_LABEL = new String("Home");
   private static final String END_LABEL = new String("End");
   private static final String CAPS_LOCK_LABEL = new String("Caps");
   private static final String SCROLL_LOCK_LABEL = new String("Scrll");
   private static final String NUM_LOCK_LABEL = new String("NumLk");
   private static final String PRINT_SCREEN_LABEL = new String("Prt");
   private static final String PAUSE_LABEL = new String("Pause");
   private static final String F1_LABEL = new String("F1");
   private static final String F2_LABEL = new String("F2");
   private static final String F3_LABEL = new String("F3");
   private static final String F4_LABEL = new String("F4");
   private static final String F5_LABEL = new String("F5");
   private static final String F6_LABEL = new String("F6");
   private static final String F7_LABEL = new String("F7");
   private static final String F8_LABEL = new String("F8");
   private static final String F9_LABEL = new String("F9");
   private static final String F10_LABEL = new String("F10");
   private static final String F11_LABEL = new String("F11");
   private static final String F12_LABEL = new String("F12");
   private static final String F13_LABEL = new String("F13");
   private static final String F14_LABEL = new String("F14");
   private static final String F15_LABEL = new String("F15");
   private static final String F16_LABEL = new String("F16");
   private static final String F17_LABEL = new String("F17");
   private static final String F18_LABEL = new String("F18");
   private static final String F19_LABEL = new String("F19");
   private static final String F20_LABEL = new String("F20");
   private static final String F21_LABEL = new String("F21");
   private static final String F22_LABEL = new String("F22");
   private static final String F23_LABEL = new String("F23");
   private static final String F24_LABEL = new String("F24");
   private static final String F25_LABEL = new String("F25");
   private static final String KEYPAD_0_LABEL = new String("NUM 0");
   private static final String KEYPAD_1_LABEL = new String("NUM 1");
   private static final String KEYPAD_2_LABEL = new String("NUM 2");
   private static final String KEYPAD_3_LABEL = new String("NUM 3");
   private static final String KEYPAD_4_LABEL = new String("NUM 4");
   private static final String KEYPAD_5_LABEL = new String("NUM 5");
   private static final String KEYPAD_6_LABEL = new String("NUM 6");
   private static final String KEYPAD_7_LABEL = new String("NUM 7");
   private static final String KEYPAD_8_LABEL = new String("NUM 8");
   private static final String KEYPAD_9_LABEL = new String("NUM 9");
   private static final String KEYPAD_DECIMAL_LABEL = new String("Dcm");
   private static final String KEYPAD_DIVIDE_LABEL = new String("Div");
   private static final String KEYPAD_MULTIPLY_LABEL = new String("Mult");
   private static final String KEYPAD_SUBTRACT_LABEL = new String("Sbt");
   private static final String KEYPAD_ADD_LABEL = new String("Add");
   private static final String KEYPAD_ENTER_LABEL = new String("Enter");
   private static final String KEYPAD_EQUAL_LABEL = new String("=");
   private static final String LEFT_SHIFT_LABEL = new String("LShift");
   private static final String LEFT_CONTROL_LABEL = new String("LCtrl");
   private static final String LEFT_ALT_LABEL = new String("LAlt");
   private static final String LEFT_SUPER_LABEL = new String("LSup");
   private static final String RIGHT_SHIFT_LABEL = new String("RShift");
   private static final String RIGHT_CONTROL_LABEL = new String("RCtrl");
   private static final String RIGHT_ALT_LABEL = new String("RAlt");
   private static final String RIGHT_SUPER_LABEL = new String("RgSup");
   private static final String MENU_LABEL = new String("Menu");
   private static final String UTILITY_CLASS_MESSAGE = new String("This is a utility class and cannot be instantiated");

   private KeyDisplayNames() {
      throw new UnsupportedOperationException(UTILITY_CLASS_MESSAGE);
   }

   public static String getLabel(int keyCode) {
      if (keyCode == -1) {
         return "";
      } else if (keyCode == 0) {
         return MOUSE_1_LABEL;
      } else if (keyCode == 1) {
         return MOUSE_2_LABEL;
      } else if (keyCode == 2) {
         return MOUSE_3_LABEL;
      } else if (keyCode == 3) {
         return MOUSE_4_LABEL;
      } else if (keyCode == 4) {
         return MOUSE_5_LABEL;
      } else if (keyCode == 32) {
         return SPACE_LABEL;
      } else if (keyCode == 39) {
         return APOSTROPHE_LABEL;
      } else if (keyCode == 44) {
         return COMMA_LABEL;
      } else if (keyCode == 45) {
         return MINUS_LABEL;
      } else if (keyCode == 46) {
         return PERIOD_LABEL;
      } else if (keyCode == 47) {
         return SLASH_LABEL;
      } else if (keyCode == 48) {
         return DIGIT_0_LABEL;
      } else if (keyCode == 49) {
         return DIGIT_1_LABEL;
      } else if (keyCode == 50) {
         return DIGIT_2_LABEL;
      } else if (keyCode == 51) {
         return DIGIT_3_LABEL;
      } else if (keyCode == 52) {
         return DIGIT_4_LABEL;
      } else if (keyCode == 53) {
         return DIGIT_5_LABEL;
      } else if (keyCode == 54) {
         return DIGIT_6_LABEL;
      } else if (keyCode == 55) {
         return DIGIT_7_LABEL;
      } else if (keyCode == 56) {
         return DIGIT_8_LABEL;
      } else if (keyCode == 57) {
         return DIGIT_9_LABEL;
      } else if (keyCode == 59) {
         return SEMICOLON_LABEL;
      } else if (keyCode == 61) {
         return EQUAL_LABEL;
      } else if (keyCode == 65) {
         return KEY_A_LABEL;
      } else if (keyCode == 66) {
         return KEY_B_LABEL;
      } else if (keyCode == 67) {
         return KEY_C_LABEL;
      } else if (keyCode == 68) {
         return KEY_D_LABEL;
      } else if (keyCode == 69) {
         return KEY_E_LABEL;
      } else if (keyCode == 70) {
         return KEY_F_LABEL;
      } else if (keyCode == 71) {
         return KEY_G_LABEL;
      } else if (keyCode == 72) {
         return KEY_H_LABEL;
      } else if (keyCode == 73) {
         return KEY_I_LABEL;
      } else if (keyCode == 74) {
         return KEY_J_LABEL;
      } else if (keyCode == 75) {
         return KEY_K_LABEL;
      } else if (keyCode == 76) {
         return KEY_L_LABEL;
      } else if (keyCode == 77) {
         return KEY_M_LABEL;
      } else if (keyCode == 78) {
         return KEY_N_LABEL;
      } else if (keyCode == 79) {
         return KEY_O_LABEL;
      } else if (keyCode == 80) {
         return KEY_P_LABEL;
      } else if (keyCode == 81) {
         return KEY_Q_LABEL;
      } else if (keyCode == 82) {
         return KEY_R_LABEL;
      } else if (keyCode == 83) {
         return KEY_S_LABEL;
      } else if (keyCode == 84) {
         return KEY_T_LABEL;
      } else if (keyCode == 85) {
         return KEY_U_LABEL;
      } else if (keyCode == 86) {
         return KEY_V_LABEL;
      } else if (keyCode == 87) {
         return KEY_W_LABEL;
      } else if (keyCode == 88) {
         return KEY_X_LABEL;
      } else if (keyCode == 89) {
         return KEY_Y_LABEL;
      } else if (keyCode == 90) {
         return KEY_Z_LABEL;
      } else if (keyCode == 91) {
         return LEFT_BRACKET_LABEL;
      } else if (keyCode == 92) {
         return BACKSLASH_LABEL;
      } else if (keyCode == 93) {
         return RIGHT_BRACKET_LABEL;
      } else if (keyCode == 96) {
         return GRAVE_ACCENT_LABEL;
      } else if (keyCode == 161) {
         return WORLD_1_LABEL;
      } else if (keyCode == 162) {
         return WORLD_2_LABEL;
      } else if (keyCode == 256) {
         return ESCAPE_LABEL;
      } else if (keyCode == 257) {
         return ENTER_LABEL;
      } else if (keyCode == 258) {
         return TAB_LABEL;
      } else if (keyCode == 259) {
         return BACKSPACE_LABEL;
      } else if (keyCode == 260) {
         return INSERT_LABEL;
      } else if (keyCode == 261) {
         return DELETE_LABEL;
      } else if (keyCode == 262) {
         return RIGHT_LABEL;
      } else if (keyCode == 263) {
         return LEFT_LABEL;
      } else if (keyCode == 264) {
         return DOWN_LABEL;
      } else if (keyCode == 265) {
         return UP_LABEL;
      } else if (keyCode == 266) {
         return PAGE_UP_LABEL;
      } else if (keyCode == 267) {
         return PAGE_DOWN_LABEL;
      } else if (keyCode == 268) {
         return HOME_LABEL;
      } else if (keyCode == 269) {
         return END_LABEL;
      } else if (keyCode == 280) {
         return CAPS_LOCK_LABEL;
      } else if (keyCode == 281) {
         return SCROLL_LOCK_LABEL;
      } else if (keyCode == 282) {
         return NUM_LOCK_LABEL;
      } else if (keyCode == 283) {
         return PRINT_SCREEN_LABEL;
      } else if (keyCode == 284) {
         return PAUSE_LABEL;
      } else if (keyCode == 290) {
         return F1_LABEL;
      } else if (keyCode == 291) {
         return F2_LABEL;
      } else if (keyCode == 292) {
         return F3_LABEL;
      } else if (keyCode == 293) {
         return F4_LABEL;
      } else if (keyCode == 294) {
         return F5_LABEL;
      } else if (keyCode == 295) {
         return F6_LABEL;
      } else if (keyCode == 296) {
         return F7_LABEL;
      } else if (keyCode == 297) {
         return F8_LABEL;
      } else if (keyCode == 298) {
         return F9_LABEL;
      } else if (keyCode == 299) {
         return F10_LABEL;
      } else if (keyCode == 300) {
         return F11_LABEL;
      } else if (keyCode == 301) {
         return F12_LABEL;
      } else if (keyCode == 302) {
         return F13_LABEL;
      } else if (keyCode == 303) {
         return F14_LABEL;
      } else if (keyCode == 304) {
         return F15_LABEL;
      } else if (keyCode == 305) {
         return F16_LABEL;
      } else if (keyCode == 306) {
         return F17_LABEL;
      } else if (keyCode == 307) {
         return F18_LABEL;
      } else if (keyCode == 308) {
         return F19_LABEL;
      } else if (keyCode == 309) {
         return F20_LABEL;
      } else if (keyCode == 310) {
         return F21_LABEL;
      } else if (keyCode == 311) {
         return F22_LABEL;
      } else if (keyCode == 312) {
         return F23_LABEL;
      } else if (keyCode == 313) {
         return F24_LABEL;
      } else if (keyCode == 314) {
         return F25_LABEL;
      } else if (keyCode == 320) {
         return KEYPAD_0_LABEL;
      } else if (keyCode == 321) {
         return KEYPAD_1_LABEL;
      } else if (keyCode == 322) {
         return KEYPAD_2_LABEL;
      } else if (keyCode == 323) {
         return KEYPAD_3_LABEL;
      } else if (keyCode == 324) {
         return KEYPAD_4_LABEL;
      } else if (keyCode == 325) {
         return KEYPAD_5_LABEL;
      } else if (keyCode == 326) {
         return KEYPAD_6_LABEL;
      } else if (keyCode == 327) {
         return KEYPAD_7_LABEL;
      } else if (keyCode == 328) {
         return KEYPAD_8_LABEL;
      } else if (keyCode == 329) {
         return KEYPAD_9_LABEL;
      } else if (keyCode == 330) {
         return KEYPAD_DECIMAL_LABEL;
      } else if (keyCode == 331) {
         return KEYPAD_DIVIDE_LABEL;
      } else if (keyCode == 332) {
         return KEYPAD_MULTIPLY_LABEL;
      } else if (keyCode == 333) {
         return KEYPAD_SUBTRACT_LABEL;
      } else if (keyCode == 334) {
         return KEYPAD_ADD_LABEL;
      } else if (keyCode == 335) {
         return KEYPAD_ENTER_LABEL;
      } else if (keyCode == 336) {
         return KEYPAD_EQUAL_LABEL;
      } else if (keyCode == 340) {
         return LEFT_SHIFT_LABEL;
      } else if (keyCode == 341) {
         return LEFT_CONTROL_LABEL;
      } else if (keyCode == 342) {
         return LEFT_ALT_LABEL;
      } else if (keyCode == 343) {
         return LEFT_SUPER_LABEL;
      } else if (keyCode == 344) {
         return RIGHT_SHIFT_LABEL;
      } else if (keyCode == 345) {
         return RIGHT_CONTROL_LABEL;
      } else if (keyCode == 346) {
         return RIGHT_ALT_LABEL;
      } else if (keyCode == 347) {
         return RIGHT_SUPER_LABEL;
      } else {
         return keyCode == 348 ? MENU_LABEL : "";
      }
   }
}
