package glear.client;

import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;

/**
 * Keeps the native window title in sync with the active client identity.
 *
 * <p>Ported from the 26.2 client ({@code sg.ec.ClientWindowBranding} /
 * {@code sg.ec.BuildInfoFormatter}) where the branded title was applied from the
 * lifecycle mixin. The {@code 26.2} version marker is replaced with {@code 1.21.4}
 * to match the Minecraft version this client targets.</p>
 */
public final class ClientWindowBranding {
    private static String lastTitle;
    private static long nextUpdateNanos;

    private ClientWindowBranding() {
    }

    /**
     * The branded window title, e.g. {@code "glear • 1.21.4 • Steve"}.
     *
     * @return the title that should be shown in the native window
     */
    public static String activeWindowTitle() {
        String playerName = Minecraft.getInstance().getUser().getName();
        return "glear • 1.21.4 • " + playerName;
    }

    /**
     * Applies the branded title to the native window, at most once every 16ms.
     *
     * @param minecraft the running client
     */
    public static void update(Minecraft minecraft) {
        if (minecraft == null || minecraft.getWindow() == null) {
            return;
        }

        long now = System.nanoTime();
        if (now < nextUpdateNanos) {
            return;
        }
        nextUpdateNanos = now + 16_000_000L;

        String title = activeWindowTitle();
        if (!title.equals(lastTitle)) {
            minecraft.getWindow().setTitle(title);
            lastTitle = title;
        }
    }

    /**
     * The plain vanilla title, used when the client identity is unhooked.
     *
     * @return {@code "Minecraft <version>"}
     */
    public static String vanillaWindowTitle() {
        return "Minecraft " + SharedConstants.getCurrentVersion().getName();
    }

    /**
     * Clears the cached title so the next update re-applies it.
     */
    public static void reset() {
        lastTitle = null;
        nextUpdateNanos = 0L;
    }
}
