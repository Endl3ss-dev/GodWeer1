package glear.light.ui.gui.elements;

import glear.light.client.ClientColors;
import glear.light.client.utils.render.color.basic.ColorUtils;
import glear.light.client.utils.render.main.core.Renderer2D;
import glear.light.client.utils.render.main.text.FontRegistry;

/**
 * Placeholder for the Scripts tab.
 *
 * <p>Upstream this tab drives the Lua/Python scripting runtime (script
 * instances, console, IDE screen and the MCP bridge). The scripting engine is
 * out of scope for this port, so the tab keeps its layout slot and renders an
 * explanatory panel instead of the real functionality.</p>
 */
public class CsScriptsWidget {

    private static final float WIDTH = 720f;
    private static final float HEIGHT = 600f;
    private static final float PADDING = 18f;
    private static final float HEADER_HEIGHT = 82f;
    private static final float CARD_ROUNDING = 7f;

    private float entranceProgress = 1f;

    public float getWidth() {
        return WIDTH;
    }

    public float getHeight() {
        return HEIGHT;
    }

    public void setEntranceProgress(float progress) {
        entranceProgress = Math.max(0f, Math.min(1f, progress));
    }

    public boolean isConsolePinned() {
        return false;
    }

    public void draw(Renderer2D render, float x, float y, float alpha, int mouseX, int mouseY,
                     float screenW, float screenH) {
        float alphaFactor = Math.max(0f, Math.min(1f, alpha / 255f));

        int textBright = ColorUtils.rgba(228, 228, 234, (int) alpha);
        int textDim = ColorUtils.rgba(161, 161, 170, (int) alpha);
        int cardBg = ColorUtils.rgba(9, 9, 12, (int) (110 * alphaFactor));
        int borderCol = ColorUtils.rgba(39, 39, 42, (int) (190 * alphaFactor));
        int accent = withAlpha(ClientColors.ICON.getRGB(), (int) (255 * alphaFactor));

        if (FontRegistry.DELTA_CLICKGUI_MEDIUM != null) {
            float titleSize = 22f;
            float titleY = y + 34f;
            render.text(FontRegistry.DELTA_CLICKGUI_MEDIUM, x + PADDING, titleY, titleSize, "Scripts", textBright);
        }

        float cardX = x + PADDING;
        float cardY = y + HEADER_HEIGHT + PADDING;
        float cardW = WIDTH - PADDING * 2f;
        float cardH = 120f;

        render.rect(cardX, cardY, cardW, cardH, CARD_ROUNDING, cardBg);
        render.rectOutline(cardX, cardY, cardW, cardH, CARD_ROUNDING, borderCol, 1f);

        if (FontRegistry.DELTA_CLICKGUI_MEDIUM != null) {
            String title = "Скрипты недоступны";
            float titleSize = 18f;
            float titleY = cardY + 34f;
            render.text(FontRegistry.DELTA_CLICKGUI_MEDIUM,
                    cardX + (cardW - FontRegistry.DELTA_CLICKGUI_MEDIUM.getWidth(title, titleSize)) * 0.5f,
                    titleY, titleSize, title, textBright);
        }

        if (FontRegistry.DELTA_CLICKGUI != null) {
            String hint = "Этот раздел не входит в сборку glear";
            float hintSize = 14f;
            float hintY = cardY + 70f;
            render.text(FontRegistry.DELTA_CLICKGUI,
                    cardX + (cardW - FontRegistry.DELTA_CLICKGUI.getWidth(hint, hintSize)) * 0.5f,
                    hintY, hintSize, hint, textDim);

            String hint2 = "Модульная подсистема GUI доступна в полном объёме";
            float hint2Y = cardY + 94f;
            render.text(FontRegistry.DELTA_CLICKGUI,
                    cardX + (cardW - FontRegistry.DELTA_CLICKGUI.getWidth(hint2, hintSize)) * 0.5f,
                    hint2Y, hintSize, hint2, withAlpha(accent, (int) (200 * alphaFactor)));
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button, float x, float y,
                                float screenW, float screenH) {
        return false;
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double verticalAmount, float x, float y,
                                  float screenW, float screenH) {
        return false;
    }

    public boolean keyPressed(int keyCode) {
        return false;
    }

    public boolean charTyped(char c) {
        return false;
    }

    public void mouseReleased(int button) {
    }

    public void tickDrag(double mx, double my) {
    }

    private static int withAlpha(int color, int alpha) {
        return (Math.max(0, Math.min(255, alpha)) << 24) | (color & 0x00FFFFFF);
    }
}
