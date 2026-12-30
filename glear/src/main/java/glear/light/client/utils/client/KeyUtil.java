package glear.light.client.utils.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

/**
 * Reads the physical state of keys bound to Minecraft key mappings.
 *
 * <p>{@link KeyMapping#isDown()} is only updated by the vanilla keyboard handler when no
 * screen is open, so modules that need the real state (GuiMove, AutoSprint) have to ask
 * GLFW directly. The bound key is taken from {@link KeyMapping#saveString()}, so rebound
 * keys work too.</p>
 */
public final class KeyUtil {
    private KeyUtil() {
    }

    public static boolean isPhysicallyDown(KeyMapping mapping) {
        if (mapping == null) {
            return false;
        }
        InputConstants.Key key = InputConstants.getKey(mapping.saveString());
        if (key == null || key == InputConstants.UNKNOWN) {
            return false;
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc.getWindow() == null) {
            return false;
        }
        long window = mc.getWindow().getWindow();
        if (key.getType() == InputConstants.Type.MOUSE) {
            return GLFW.glfwGetMouseButton(window, key.getValue()) == GLFW.GLFW_PRESS;
        }
        return InputConstants.isKeyDown(window, key.getValue());
    }
}
