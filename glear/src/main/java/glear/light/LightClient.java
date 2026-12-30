package glear.light;

import glear.light.client.events.impl.client.UpdateEvent;
import glear.light.client.utils.client.IMinecraft;
import glear.light.client.utils.config.ConfigStorage;
import glear.light.client.utils.eventbus.EventBus;
import glear.light.client.utils.render.main.core.Renderer2D;
import glear.light.client.utils.render.gif.GifManager;
import glear.light.client.utils.render.main.gl.GlBackend;
import glear.light.client.utils.render.main.text.FontObject;
import glear.light.client.utils.render.main.text.FontRegistry;
import glear.light.modules.api.FunctionManager;
import glear.light.modules.impl.movement.AirStuck;
import glear.light.modules.impl.movement.AutoSprint;
import glear.light.modules.impl.movement.GuiMove;
import glear.light.modules.impl.player.CustomChat;
import glear.light.modules.impl.player.NoDelay;
import glear.light.modules.impl.render.ClickGui;
import glear.light.client.utils.config.ConfigStorage;
import glear.light.ui.gui.BaseClickGui;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandles;

/**
 * LightBeta client context, reduced to what the ported ClickGUI actually needs.
 *
 * <p>The upstream {@code tech.lightclient.LightClient} is the root of the whole
 * cheat client: it wires the module system, scripting, HUD, commands and the
 * Discord integration. The ported GUI only touches a handful of those entry
 * points, so this class provides exactly those and nothing else.</p>
 */
public final class LightClient {
    public static final String MOD_ID = "glear";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    /** Set while the GUI is open, so the client can suppress its own rendering. */
    public static boolean noNeedSounds = false;

    private static final EventBus EVENT_BUS = new EventBus();
    private static final FunctionManager FUNCTION_MANAGER = new FunctionManager();

    private static ConfigStorage configStorage;
    private static Renderer2D renderer2D;
    private static GlBackend glBackend;
    private static FontObject uiFont;
    private static boolean initialized;

    private LightClient() {
    }

    public static EventBus getEventBus() {
        return EVENT_BUS;
    }

    public static FunctionManager getFunctionManager() {
        return FUNCTION_MANAGER;
    }

    public static ConfigStorage getConfigStorage() {
        return configStorage;
    }

    public static void setConfigStorage(ConfigStorage storage) {
        configStorage = storage;
    }

    public static Renderer2D getRenderer2D() {
        return renderer2D;
    }

    public static void setRenderer2D(Renderer2D renderer) {
        renderer2D = renderer;
    }

    public static GlBackend getGlBackend() {
        return glBackend;
    }

    /** Font used for the generic UI text rendering. */
    public static FontObject getUiFont() {
        return uiFont;
    }

    /**
     * Creates the GL backend, the 2D renderer and the font registry.
     *
     * <p>Must run on the render thread and only after the Minecraft window
     * exists, because the backend compiles shaders and allocates GL objects.
     * The caller therefore triggers this lazily from the first client tick or
     * from the first GUI frame.</p>
     *
     * @return {@code true} when the client is ready to render the GUI
     */
    public static synchronized boolean ensureInitialized() {
        if (initialized) {
            return true;
        }
        try {
            EVENT_BUS.registerLambdaFactory(
                    "glear.light",
                    (lookupInMethod, klass) -> (MethodHandles.Lookup) lookupInMethod.invoke(
                            null,
                            klass,
                            MethodHandles.lookup()));

            glBackend = new GlBackend();
            renderer2D = new Renderer2D(glBackend);
            setRenderer2D(renderer2D);

            FontRegistry.initialize(glBackend, renderer2D);
            uiFont = FontRegistry.DELTA_CLICKGUI;

            configStorage = new ConfigStorage();
            try {
                configStorage.init();
            } catch (java.io.IOException e) {
                LOGGER.warn("Could not prepare the glear config folder", e);
            }

            // The GUI's own master settings live in a regular function, so the
            // settings grid has something to show even without cheat modules.
            FUNCTION_MANAGER.registerAll(new ClickGui(), new AutoSprint(), new GuiMove(), new CustomChat(), new NoDelay(), new AirStuck());

            // Static GUI render handler (EventRender.Screen.Gui) + GIF frame ticking.
            loadAutoConfig();

            EVENT_BUS.subscribe(BaseClickGui.class);
            EVENT_BUS.subscribe(GifManager.getInstance());

            initialized = true;
            LOGGER.info("Glear GUI backend ready (font: {})", uiFont != null ? uiFont.id : "none");
            return true;
        } catch (Throwable t) {
            LOGGER.error("Failed to initialise the glear GUI backend", t);
            return false;
        }
    }

    /** Name of the automatically maintained configuration (stored as backup.json). */
    private static final String AUTO_CONFIG = "backup";
    private static String lastAutoConfigJson;

    /** Restores module states, binds and settings from the auto-config, if one exists. */
    public static void loadAutoConfig() {
        if (configStorage == null) {
            return;
        }
        try {
            configStorage.loadConfiguration(AUTO_CONFIG);
        } catch (RuntimeException e) {
            LOGGER.warn("Could not load the auto-config", e);
        }
    }

    /** Writes the auto-config when anything changed since the last write. */
    public static synchronized void saveAutoConfig() {
        if (!initialized || configStorage == null) {
            return;
        }
        try {
            String json = ConfigStorage.serializeConfiguration(AUTO_CONFIG);
            if (json.equals(lastAutoConfigJson)) {
                return;
            }
            ConfigStorage.saveConfiguration(AUTO_CONFIG);
            lastAutoConfigJson = json;
        } catch (RuntimeException e) {
            LOGGER.warn("Could not save the auto-config", e);
        }
    }

    /** Posts the per-tick update event that drives GUI animations. */
    public static void postUpdate() {
        EVENT_BUS.post(new UpdateEvent());
    }

    /** The client folder name used for on-disk data. */
    public static String getName() {
        return MOD_ID;
    }

    /** Whether the client is currently hidden (no GUI, no HUD). */
    public static boolean isHide() {
        return false;
    }
}
