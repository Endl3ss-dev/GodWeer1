package glear.light.client.utils.client;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.util.Arrays;

/**
 * Minimal chat-logging helper.
 *
 * <p>The upstream version builds its prefix through {@code GradientUtil}, which pulls in the
 * whole gradient renderer. The GUI port only needs plain chat messages, so this version keeps the
 * same call surface ({@code logDirect}) with a static prefix.</p>
 */
public interface ILogger {

    static Component getPrefix() {
        return Component.literal("[glear] ")
                .withStyle(ChatFormatting.DARK_GRAY, ChatFormatting.BOLD)
                .append(Component.literal("> ").withStyle(ChatFormatting.GRAY));
    }

    default void logDirect(Component... components) {
        Minecraft client = Minecraft.getInstance();
        if (client == null || client.gui == null || client.player == null) {
            return;
        }
        MutableComponent message = Component.empty();
        message.append(getPrefix());
        message.append(Component.literal(" "));
        Arrays.stream(components).forEach(message::append);
        client.gui.getChat().addMessage(message);
    }

    default void logDirect(String message, ChatFormatting color) {
        for (String line : message.split("\n")) {
            logDirect(Component.literal(line.replace("\t", "    ")).withStyle(color));
        }
    }

    default void logDirect(String message) {
        logDirect(message, ChatFormatting.GRAY);
    }
}
