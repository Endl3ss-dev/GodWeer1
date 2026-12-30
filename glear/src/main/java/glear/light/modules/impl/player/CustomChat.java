package glear.light.modules.impl.player;

import glear.light.modules.api.Category;
import glear.light.modules.api.Function;
import glear.light.modules.api.FunctionAdd;
import glear.light.modules.api.settings.impl.BooleanSetting;
import glear.light.modules.api.settings.impl.StringSetting;

/**
 * Decorates outgoing chat messages: optional Small Caps latin letters, plus a prefix and
 * a postfix.
 *
 * <p>Ported from the {@code CustomChatModule} of the author's previous project
 * (glearold). Commands ({@code /...}, {@code #...}) are never touched, and a message is
 * never truncated: if the decorated text would exceed the 256-character chat limit, the
 * original message is sent unchanged.</p>
 *
 * <p>The hook lives in {@code ClientPacketListenerMixin} and is applied on
 * {@code sendChat}; commands go through {@code sendCommand} and bypass it.</p>
 */
@FunctionAdd(name = "CustomChat", alias = "CustomChat", category = Category.Player,
        description = "Оформляет латиницу и добавляет префикс/постфикс к сообщениям в чат")
public class CustomChat extends Function {
    private static final int CHAT_LIMIT = 256;

    /** Small-capital forms of a..z. Unicode has no small capital X, so a plain x is used. */
    private static final String SMALL_CAPS = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ";

    public final BooleanSetting smallCaps = new BooleanSetting("Стиль латиницы: Small Caps", true);
    public final StringSetting prefix = new StringSetting("Префикс", "");
    public final StringSetting postfix = new StringSetting("Постфикс", "");

    public CustomChat() {
        super.addSettings(smallCaps, prefix, postfix);
    }

    /**
     * Returns the message as it should be sent. Safe to call with any text; returns the
     * input unchanged when the module is off or nothing applies.
     */
    public String decorate(String message) {
        if (message == null || message.isBlank() || isCommand(message.stripLeading().charAt(0))) {
            return message;
        }
        String body = smallCaps.get() ? toSmallCaps(message) : message;

        String before = prefix.get() == null ? "" : prefix.get().strip();
        String after = postfix.get() == null ? "" : postfix.get().strip();
        if (before.isEmpty() && after.isEmpty()) {
            return body;
        }
        // Never truncate the player's message to fit the chat protocol limit.
        int length = body.length() + before.length() + after.length()
                + (before.isEmpty() ? 0 : 1) + (after.isEmpty() ? 0 : 1);
        if (length > CHAT_LIMIT) {
            return message;
        }
        if (!before.isEmpty()) {
            body = before + " " + body;
        }
        return after.isEmpty() ? body : body + " " + after;
    }

    private static boolean isCommand(char first) {
        return first == '/' || first == '#';
    }

    private static String toSmallCaps(String text) {
        StringBuilder out = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            char lower = Character.toLowerCase(c);
            if (c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z') {
                out.append(SMALL_CAPS.charAt(lower - 'a'));
            } else {
                out.append(c);
            }
        }
        return out.toString();
    }
}
