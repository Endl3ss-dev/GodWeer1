package glear.light.modules.impl.movement;

import glear.light.client.events.impl.client.UpdateEvent;
import glear.light.client.utils.client.KeyUtil;
import glear.light.client.utils.eventbus.EventHandler;
import glear.light.modules.api.Category;
import glear.light.modules.api.Function;
import glear.light.modules.api.FunctionAdd;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;

/**
 * Lets the player walk and jump while a container or inventory screen is open.
 *
 * <p>Ported from AlphaDLC's {@code GuiMove}, its "Легит" mode: while a screen is open the
 * vanilla keyboard handler stops updating movement key states, so each tick the movement
 * keys are re-synced from the physical keyboard. Text-entry screens (chat, sign editing)
 * are left alone so typing W/A/S/D does not walk the character. The server-specific bypass
 * modes of that module (packet queues for ReallyWorld/FunTime/SpookyTime and similar) are
 * deliberately not ported.</p>
 */
@FunctionAdd(name = "GuiMove", alias = "GuiMove", category = Category.Movement,
        description = "Движение с открытым инвентарём и контейнерами")
public class GuiMove extends Function {

    @Override
    public void onDisable() {
        super.onDisable();
        if (mc.options == null) {
            return;
        }
        // Release the keys we were driving, so nothing stays stuck once the module is off.
        for (KeyMapping key : movementKeys()) {
            key.setDown(false);
        }
    }

    @EventHandler
    public void onUpdate(UpdateEvent event) {
        if (nullCheck() || mc.options == null) {
            return;
        }
        Screen screen = mc.screen;
        if (screen == null || screen instanceof ChatScreen || screen instanceof AbstractSignEditScreen) {
            return;
        }
        for (KeyMapping key : movementKeys()) {
            key.setDown(KeyUtil.isPhysicallyDown(key));
        }
    }

    private KeyMapping[] movementKeys() {
        return new KeyMapping[]{
                mc.options.keyUp,
                mc.options.keyDown,
                mc.options.keyLeft,
                mc.options.keyRight,
                mc.options.keyJump
        };
    }
}
