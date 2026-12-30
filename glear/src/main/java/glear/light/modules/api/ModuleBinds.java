package glear.light.modules.api;

import glear.light.LightClient;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

import java.util.HashSet;
import java.util.Set;

/**
 * Toggles modules when their bound key or mouse button is pressed.
 *
 * <p>Bind values follow the ClickGUI convention: {@code -1} or {@code 0} means unbound,
 * {@code 1000 + n} is mouse button {@code n}, anything else is a GLFW key code. The state
 * is polled once per client tick and a module is toggled only on the press edge, so
 * holding the key does not flicker it. Binds are ignored while any screen is open so that
 * typing in chat or in the GUI does not toggle modules.</p>
 */
public final class ModuleBinds {
    private static final int MOUSE_OFFSET = 1000;
    private static final Set<Function> held = new HashSet<>();

    private ModuleBinds() {
    }

    public static void tick(Minecraft mc) {
        if (mc.getWindow() == null || mc.screen != null || LightClient.getFunctionManager() == null) {
            held.clear();
            return;
        }
        long window = mc.getWindow().getWindow();
        for (Function function : LightClient.getFunctionManager().getFunctions()) {
            int bind = function.getBind();
            if (bind <= 0) {
                held.remove(function);
                continue;
            }
            boolean down = isDown(window, bind);
            if (down && held.add(function)) {
                function.toggle();
            } else if (!down) {
                held.remove(function);
            }
        }
    }

    private static boolean isDown(long window, int bind) {
        if (bind >= MOUSE_OFFSET) {
            int button = bind - MOUSE_OFFSET;
            return button >= 0 && GLFW.glfwGetMouseButton(window, button) == GLFW.GLFW_PRESS;
        }
        return GLFW.glfwGetKey(window, bind) == GLFW.GLFW_PRESS;
    }
}
