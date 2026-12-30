package glear.light.modules.api;

import glear.light.LightClient;
import glear.light.client.utils.client.IMinecraft;
import glear.light.modules.api.settings.api.Setting;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Base class of a client function (module).
 *
 * <p>Ported from LightBeta's {@code Function}. The upstream version reaches into
 * the notification HUD, the sound module and the {@code com.adl.nativeprotect}
 * licence check; those are dropped here because this port ships the GUI without
 * the module system. Lombok annotations were replaced by explicit members.</p>
 */
public abstract class Function implements IMinecraft {
    private final String name;
    private final String description;
    private final Category category;
    private final boolean needPremium;
    private final boolean needDev;
    private volatile boolean state;
    private int bind;
    private final List<Setting<?>> settings = new ArrayList<>();

    public Function() {
        FunctionAdd annotation = getClass().getAnnotation(FunctionAdd.class);
        this.name = annotation.name();
        this.description = annotation.description();
        this.category = annotation.category();
        this.bind = annotation.key();
        this.needPremium = annotation.needPremium();
        this.needDev = annotation.needDev();
    }

    public void addSettings(Setting<?>... settings) {
        this.settings.addAll(List.of(settings));
    }

    public void onEnable() {
        try {
            LightClient.getEventBus().subscribe(this);
        } catch (Exception e) {
            LightClient.LOGGER.error("[Function] Failed to subscribe {} to EventBus", name, e);
        }
    }

    public void onDisable() {
        try {
            LightClient.getEventBus().unsubscribe(this);
        } catch (Exception e) {
            LightClient.LOGGER.error("[Function] Failed to unsubscribe {} from EventBus", name, e);
        }
    }

    public String getAlias() {
        return getClass().getAnnotation(FunctionAdd.class).alias();
    }

    public final void toggle() {
        setState(!state);
    }

    public final void setState(boolean newState) {
        if (state == newState) {
            return;
        }
        if (newState && needDev && !isDevUser()) {
            return;
        }
        try {
            if (newState) {
                onEnable();
            } else {
                onDisable();
            }
            state = newState;
        } catch (Exception e) {
            LightClient.LOGGER.error("[Function] Exception in setState for {}", name, e);
        }
    }

    public static void sendMessage(String message) {
        if (mc.player == null) {
            return;
        }
        if (Minecraft.getInstance().gui != null) {
            Minecraft.getInstance().gui.getChat().addMessage(Component.literal(message));
        }
    }

    public boolean nullCheck() {
        return mc.player == null || mc.level == null;
    }

    public boolean getState() {
        return state;
    }

    public boolean isState() {
        return state;
    }

    /**
     * Whether the module is shown in the GUI.
     */
    public boolean isVisible() {
        return !needDev || isDevUser();
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public boolean isNeedPremium() {
        return needPremium;
    }

    public boolean isNeedDev() {
        return needDev;
    }

    public int getBind() {
        return bind;
    }

    public void setBind(int bind) {
        this.bind = bind;
    }

    public List<Setting<?>> getSettings() {
        return settings;
    }

    /**
     * Dev-only modules stay hidden. The upstream client checks a licence server
     * for this; the port keeps the modules visible.
     */
    public static boolean isDevUser() {
        return true;
    }

    private String categoryLightIcon() {
        return switch (category) {
            case Combat -> "e";
            case Movement -> "b";
            case Render -> "i";
            case Player -> "w";
            case Utilities -> "y";
        };
    }
}
