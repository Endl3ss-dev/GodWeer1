package glear.light.modules.impl.movement;

import glear.light.client.events.impl.client.UpdateEvent;
import glear.light.client.utils.client.KeyUtil;
import glear.light.client.utils.eventbus.EventHandler;
import glear.light.modules.api.Category;
import glear.light.modules.api.Function;
import glear.light.modules.api.FunctionAdd;
import net.minecraft.client.gui.screens.ChatScreen;

/**
 * Keeps the sprint key held while the forward key is held.
 *
 * <p>Ported from Kimiko's {@code AutoSprint}, which is the cleanest of the sprint modules
 * surveyed in the repository: it only presses sprint while the physical forward key is
 * down, never while typing in chat, and hands the sprint key back to the player's own
 * physical state when it stops or when the module is disabled.</p>
 */
@FunctionAdd(name = "AutoSprint", alias = "AutoSprint", category = Category.Movement,
        description = "Удерживает спринт при движении вперёд")
public class AutoSprint extends Function {
    private boolean heldByUs;

    @Override
    public void onDisable() {
        super.onDisable();
        releaseSprint();
    }

    @EventHandler
    public void onUpdate(UpdateEvent event) {
        if (nullCheck() || mc.options == null) {
            releaseSprint();
            return;
        }
        boolean forward = KeyUtil.isPhysicallyDown(mc.options.keyUp);
        if (forward && !(mc.screen instanceof ChatScreen)) {
            mc.options.keySprint.setDown(true);
            heldByUs = true;
        } else {
            releaseSprint();
        }
    }

    private void releaseSprint() {
        if (!heldByUs) {
            return;
        }
        heldByUs = false;
        if (mc.options != null) {
            mc.options.keySprint.setDown(KeyUtil.isPhysicallyDown(mc.options.keySprint));
        }
    }
}
