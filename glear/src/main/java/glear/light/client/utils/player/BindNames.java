package glear.light.client.utils.player;

import org.lwjgl.glfw.GLFW;

import java.util.Locale;

/**
 * Human-readable names for key binds.
 *
 * <p>Extracted from LightBeta's {@code PlayerUtils.getBindName(int)} so that the
 * ClickGUI bind widgets keep their exact labels without dragging the whole
 * player-utility module tree into the port.</p>
 */
public final class BindNames {
    public static final int MOUSE_WHEEL_UP = 10001;
    public static final int MOUSE_WHEEL_DOWN = 10002;

    private BindNames() {
    }

    public static boolean isMouseButtonCode(int keyCode) {
        int button = toGlfwMouseButton(keyCode);
        return button > GLFW.GLFW_MOUSE_BUTTON_LEFT && button <= GLFW.GLFW_MOUSE_BUTTON_LAST;
    }

    public static int toGlfwMouseButton(int keyCode) {
        return keyCode >= 1000 && keyCode < 1000 + GLFW.GLFW_MOUSE_BUTTON_LAST + 1 ? keyCode - 1000 : keyCode;
    }

    public static String getBindName(int keyCode) {
        if (keyCode <= 0) {
            return "NONE";
        }
        if (keyCode == MOUSE_WHEEL_UP) {
            return "WHEEL UP";
        }
        if (keyCode == MOUSE_WHEEL_DOWN) {
            return "WHEEL DOWN";
        }
        if (isMouseButtonCode(keyCode)) {
            return switch (toGlfwMouseButton(keyCode)) {
                case GLFW.GLFW_MOUSE_BUTTON_RIGHT -> "RMB";
                case GLFW.GLFW_MOUSE_BUTTON_MIDDLE -> "MMB";
                case GLFW.GLFW_MOUSE_BUTTON_4 -> "M4";
                case GLFW.GLFW_MOUSE_BUTTON_5 -> "M5";
                case GLFW.GLFW_MOUSE_BUTTON_6 -> "M6";
                case GLFW.GLFW_MOUSE_BUTTON_7 -> "M7";
                case GLFW.GLFW_MOUSE_BUTTON_8 -> "M8";
                default -> "M" + (toGlfwMouseButton(keyCode) + 1);
            };
        }
        if (keyCode >= GLFW.GLFW_KEY_A && keyCode <= GLFW.GLFW_KEY_Z) {
            return String.valueOf((char) ('A' + (keyCode - GLFW.GLFW_KEY_A)));
        }
        if (keyCode >= GLFW.GLFW_KEY_0 && keyCode <= GLFW.GLFW_KEY_9) {
            return String.valueOf((char) ('0' + (keyCode - GLFW.GLFW_KEY_0)));
        }
        String name = GLFW.glfwGetKeyName(keyCode, 0);
        if (name != null && !name.isBlank()) {
            return switch (keyCode) {
                case GLFW.GLFW_KEY_APOSTROPHE -> "'";
                case GLFW.GLFW_KEY_COMMA -> ",";
                case GLFW.GLFW_KEY_MINUS -> "-";
                case GLFW.GLFW_KEY_PERIOD -> ".";
                case GLFW.GLFW_KEY_SLASH -> "/";
                case GLFW.GLFW_KEY_SEMICOLON -> ";";
                case GLFW.GLFW_KEY_EQUAL -> "=";
                case GLFW.GLFW_KEY_LEFT_BRACKET -> "[";
                case GLFW.GLFW_KEY_RIGHT_BRACKET -> "]";
                case GLFW.GLFW_KEY_BACKSLASH -> "\\";
                case GLFW.GLFW_KEY_GRAVE_ACCENT -> "`";
                default -> name.toUpperCase(Locale.ENGLISH);
            };
        }
        return switch (keyCode) {
            case GLFW.GLFW_KEY_RIGHT_SHIFT -> "RSHIFT";
            case GLFW.GLFW_KEY_LEFT_SHIFT -> "LSHIFT";
            case GLFW.GLFW_KEY_LEFT_CONTROL -> "LCTRL";
            case GLFW.GLFW_KEY_RIGHT_CONTROL -> "RCTRL";
            case GLFW.GLFW_KEY_LEFT_ALT -> "LALT";
            case GLFW.GLFW_KEY_RIGHT_ALT -> "RALT";
            case GLFW.GLFW_KEY_LEFT_SUPER -> "LSUPER";
            case GLFW.GLFW_KEY_RIGHT_SUPER -> "RSUPER";
            case GLFW.GLFW_KEY_ESCAPE -> "ESC";
            case GLFW.GLFW_KEY_SPACE -> "SPC";
            case GLFW.GLFW_KEY_ENTER -> "ENTER";
            case GLFW.GLFW_KEY_TAB -> "TAB";
            case GLFW.GLFW_KEY_BACKSPACE -> "BS";
            case GLFW.GLFW_KEY_INSERT -> "INS";
            case GLFW.GLFW_KEY_DELETE -> "DEL";
            case GLFW.GLFW_KEY_HOME -> "HOME";
            case GLFW.GLFW_KEY_END -> "END";
            case GLFW.GLFW_KEY_PAGE_UP -> "PGUP";
            case GLFW.GLFW_KEY_PAGE_DOWN -> "PGDN";
            case GLFW.GLFW_KEY_UP -> "UP";
            case GLFW.GLFW_KEY_DOWN -> "DOWN";
            case GLFW.GLFW_KEY_LEFT -> "LEFT";
            case GLFW.GLFW_KEY_RIGHT -> "RIGHT";
            case GLFW.GLFW_KEY_CAPS_LOCK -> "CAPS";
            case GLFW.GLFW_KEY_SCROLL_LOCK -> "SCRLK";
            case GLFW.GLFW_KEY_NUM_LOCK -> "NUMLK";
            case GLFW.GLFW_KEY_PRINT_SCREEN -> "PRTSC";
            case GLFW.GLFW_KEY_PAUSE -> "PAUSE";
            case GLFW.GLFW_KEY_MENU -> "MENU";
            case GLFW.GLFW_KEY_KP_0 -> "KP_0";
            case GLFW.GLFW_KEY_KP_1 -> "KP_1";
            case GLFW.GLFW_KEY_KP_2 -> "KP_2";
            case GLFW.GLFW_KEY_KP_3 -> "KP_3";
            case GLFW.GLFW_KEY_KP_4 -> "KP_4";
            case GLFW.GLFW_KEY_KP_5 -> "KP_5";
            case GLFW.GLFW_KEY_KP_6 -> "KP_6";
            case GLFW.GLFW_KEY_KP_7 -> "KP_7";
            case GLFW.GLFW_KEY_KP_8 -> "KP_8";
            case GLFW.GLFW_KEY_KP_9 -> "KP_9";
            case GLFW.GLFW_KEY_KP_DECIMAL -> "KP_DEC";
            case GLFW.GLFW_KEY_KP_DIVIDE -> "KP_DIV";
            case GLFW.GLFW_KEY_KP_MULTIPLY -> "KP_MUL";
            case GLFW.GLFW_KEY_KP_SUBTRACT -> "KP_SUB";
            case GLFW.GLFW_KEY_KP_ADD -> "KP_ADD";
            case GLFW.GLFW_KEY_KP_ENTER -> "KP_ENTER";
            case GLFW.GLFW_KEY_KP_EQUAL -> "KP_EQ";
            case GLFW.GLFW_KEY_F1 -> "F1";
            case GLFW.GLFW_KEY_F2 -> "F2";
            case GLFW.GLFW_KEY_F3 -> "F3";
            case GLFW.GLFW_KEY_F4 -> "F4";
            case GLFW.GLFW_KEY_F5 -> "F5";
            case GLFW.GLFW_KEY_F6 -> "F6";
            case GLFW.GLFW_KEY_F7 -> "F7";
            case GLFW.GLFW_KEY_F8 -> "F8";
            case GLFW.GLFW_KEY_F9 -> "F9";
            case GLFW.GLFW_KEY_F10 -> "F10";
            case GLFW.GLFW_KEY_F11 -> "F11";
            case GLFW.GLFW_KEY_F12 -> "F12";
            case GLFW.GLFW_KEY_F13 -> "F13";
            case GLFW.GLFW_KEY_F14 -> "F14";
            case GLFW.GLFW_KEY_F15 -> "F15";
            case GLFW.GLFW_KEY_F16 -> "F16";
            case GLFW.GLFW_KEY_F17 -> "F17";
            case GLFW.GLFW_KEY_F18 -> "F18";
            case GLFW.GLFW_KEY_F19 -> "F19";
            case GLFW.GLFW_KEY_F20 -> "F20";
            case GLFW.GLFW_KEY_F21 -> "F21";
            case GLFW.GLFW_KEY_F22 -> "F22";
            case GLFW.GLFW_KEY_F23 -> "F23";
            case GLFW.GLFW_KEY_F24 -> "F24";
            case GLFW.GLFW_KEY_F25 -> "F25";
            default -> "K" + keyCode;
        };
    }
}
