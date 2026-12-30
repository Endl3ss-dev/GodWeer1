package glear;

import glear.client.ClientWindowBranding;
import glear.light.LightClient;
import glear.light.modules.impl.render.ClickGui;
import glear.light.modules.api.ModuleBinds;
import glear.light.ui.gui.BaseClickGui;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Client entrypoint for the glear client.
 *
 * <p>Declared as the {@code client} entrypoint in {@code fabric.mod.json}.</p>
 *
 * <p>Besides the branded window title this wires the ported LightBeta ClickGUI into the
 * Fabric client lifecycle: the GL backend and the fonts are created lazily (they need an
 * existing OpenGL context), the GUI is opened with the bind configured in the GUI's own
 * master settings, and the per-tick update event that drives the GUI animations is
 * published on the ported event bus.</p>
 */
public class GlearClient implements ClientModInitializer {
    public static final String MOD_ID = Glear.MOD_ID;

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static boolean guiInitialized;
    private static boolean openBindHeld;
    private static int autoSaveTicks;
    private static final int AUTO_SAVE_INTERVAL_TICKS = 20 * 10;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Glear client initialized.");

        // Apply the branded window title as soon as the client is up.
        ClientWindowBranding.update(Minecraft.getInstance());

        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            // The OpenGL context exists from here on, so the GUI backend can be built.
            if (LightClient.ensureInitialized()) {
                guiInitialized = true;
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(this::onClientTick);

        // Settings persist across restarts: write the auto-config when the client closes
        // and periodically while it runs, so a crash loses at most a few seconds.
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> LightClient.saveAutoConfig());
    }

    private void onClientTick(Minecraft client) {
        if (!guiInitialized) {
            if (!LightClient.ensureInitialized()) {
                return;
            }
            guiInitialized = true;
        }

        // Drives the GUI animations (open/close transitions, hover states, ...).
        LightClient.postUpdate();

        handleOpenBind(client);
        ModuleBinds.tick(client);

        if (++autoSaveTicks >= AUTO_SAVE_INTERVAL_TICKS) {
            autoSaveTicks = 0;
            LightClient.saveAutoConfig();
        }
    }

    /**
     * Opens or closes the ClickGUI with the bind configured in the GUI master settings.
     *
     * <p>The bind is polled instead of registered as a vanilla key mapping because the GUI
     * allows mouse buttons as well and lets the user rebind it at runtime.</p>
     */
    private void handleOpenBind(Minecraft client) {
        if (client.getWindow() == null || client.screen instanceof BaseClickGui) {
            openBindHeld = false;
            return;
        }

        boolean pressed = ClickGui.isOpenBindPressed(client.getWindow().getWindow());
        if (pressed && !openBindHeld) {
            BaseClickGui.open();
        }
        openBindHeld = pressed;
    }
}
