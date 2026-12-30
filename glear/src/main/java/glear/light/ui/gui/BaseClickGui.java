package glear.light.ui.gui;

import glear.light.LightClient;
import glear.light.client.events.impl.render.EventRender;
import glear.light.client.utils.eventbus.EventHandler;
import glear.light.client.utils.render.CursorHelper;
import glear.light.client.utils.render.animations.Easings;
import glear.light.client.utils.render.animations.impl.SimpleLinearAnimation;
import glear.light.client.utils.render.color.ColorUtils;
import glear.light.client.utils.render.main.core.Renderer2D;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import static glear.light.client.utils.client.IMinecraft.mc;

public abstract class BaseClickGui extends Screen {
    protected static BaseClickGui INSTANCE = null;

    public static double rawMouseX = 0;
    public static double rawMouseY = 0;

    protected final SimpleLinearAnimation guiOpenAnimation = new SimpleLinearAnimation(240);
    protected boolean closing = false;
    protected long openStartMs = System.currentTimeMillis();
    protected long closeStartMs = 0L;
    protected double lastMouseX = 0;
    protected double lastMouseY = 0;
    protected boolean closeBindGuard = false;
    /** Runs once after the close animation finishes (e.g. open Script IDE). */
    private Runnable afterCloseAction = null;

    protected BaseClickGui() {
        super(Component.literal("ClickGui"));
        guiOpenAnimation.setEasing(Easings.EASE_OUT_CUBIC);
        guiOpenAnimation.show();
        CursorHelper.init();

        if (mc != null && mc.getWindow() != null) {
            closeBindGuard = glear.light.modules.impl.render.ClickGui.isOpenBindPressed(mc.getWindow().getWindow());
        }
    }

    private static final EventRender.Screen.Gui GUI_EVENT = new EventRender.Screen.Gui();

    @EventHandler
    public static void onGuiRender(EventRender.Screen.Gui event) {
        if (!(mc.screen instanceof BaseClickGui gui)) return;
        gui.render(event.getRenderer(), gui.width, gui.height);
    }

    private void render(Renderer2D r, int vw, int vh) {
        CursorHelper.ensureVisible();

        if (closeBindGuard && mc.getWindow() != null
                && !glear.light.modules.impl.render.ClickGui.isOpenBindPressed(mc.getWindow().getWindow())) {
            closeBindGuard = false;
        }

        if (closing) {
            guiOpenAnimation.hide();
            if (guiOpenAnimation.isFinished()) {
                Runnable next = afterCloseAction;
                afterCloseAction = null;
                closing = false;
                if (next != null) {
                    next.run();
                } else {
                    mc.setScreen(null);
                }
                return;
            }
        }
        renderGui(r, vw, vh);
    }

    protected abstract void renderGui(Renderer2D r, int vw, int vh);

    @Override
    public void render(GuiGraphics context, int mouseX, int mouseY, float deltaTicks) {
        this.lastMouseX = mouseX;
        this.lastMouseY = mouseY;
        double sf = mc.getWindow().getGuiScale();
        rawMouseX = mouseX * sf;
        rawMouseY = mouseY * sf;
        super.render(context, mouseX, mouseY, deltaTicks);
        renderOverlay();
    }

    /**
     * Draws the GUI with the ported 2D renderer.
     *
     * <p>The upstream client renders the overlay from a mixin that runs after the vanilla
     * framebuffer blit. Minecraft 1.21.4 renders the GUI straight into the main render
     * target while the screen is drawn, so the overlay pass runs here instead. The
     * event-driven part is kept: the frame is still published as an
     * {@link EventRender.Screen.Gui} event and picked up by the registered handler.</p>
     */
    private void renderOverlay() {
        if (!LightClient.ensureInitialized()) {
            return;
        }
        Renderer2D renderer = LightClient.getRenderer2D();
        if (renderer == null || mc == null || mc.getWindow() == null) {
            return;
        }

        com.mojang.blaze3d.platform.Window window = mc.getWindow();
        glear.mixins.client.WindowAccessor windowAccessor = (glear.mixins.client.WindowAccessor) (Object) window;
        int framebufferWidth = windowAccessor.glear$getFramebufferWidth();
        int framebufferHeight = windowAccessor.glear$getFramebufferHeight();
        if (framebufferWidth <= 0 || framebufferHeight <= 0) {
            return;
        }

        renderer.setLazyBlurSource(blurSourceTexture(), framebufferWidth, framebufferHeight, 8f);
        renderer.begin(framebufferWidth, framebufferHeight);
        try {
            LightClient.getEventBus().post(
                    GUI_EVENT.set(renderer, LightClient.getUiFont(), framebufferWidth, framebufferHeight));
        } finally {
            renderer.end();
        }
    }

    /**
     * The colour attachment of the main render target; it is the source for the
     * background blur effect.
     */
    private static int blurSourceTexture() {
        try {
            com.mojang.blaze3d.pipeline.RenderTarget target = mc.getMainRenderTarget();
            if (target == null) {
                return 0;
            }
            return ((glear.mixins.client.RenderTargetAccessor) target).glear$getColorTextureId();
        } catch (Throwable t) {
            return 0;
        }
    }

    @Override
    public void renderBackground(GuiGraphics context, int mouseX, int mouseY, float deltaTicks) {}

    @Override
    public boolean isPauseScreen() { return false; }

    @Override
    public void onClose() { startClosing(); }

    protected void startClosing() {
        if (closing) return;
        closing = true;
        closeStartMs = System.currentTimeMillis();
        guiOpenAnimation.hide();
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE || glear.light.modules.impl.render.ClickGui.isOpenBindKeyboardKey(keyCode)) {
            if (glear.light.modules.impl.render.ClickGui.isOpenBindKeyboardKey(keyCode) && closeBindGuard) return true;
            startClosing();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        double scale = mc.getWindow().getGuiScale();
        double scaledX = mouseX * scale;
        double scaledY = mouseY * scale;
        if (handleMouseClicked(scaledX, scaledY, button)) return true;
        return super.mouseClicked(mouseX, mouseY, button);
    }

    protected abstract boolean handleMouseClicked(double mouseX, double mouseY, int button);

    public static void open() {
        if (LightClient.isHide()) return;

        if (!(INSTANCE instanceof ClickGui)) {
            INSTANCE = new ClickGui();
        } else {
            INSTANCE.resetAnimations();
        }

        mc.setScreen(INSTANCE);
    }

    /**
     * Plays the ClickGUI close animation, then runs {@code next}
     * (used to open Script IDE only after the panel has fully disappeared).
     */
    public static void closeThen(Runnable next) {
        if (mc != null && mc.screen instanceof BaseClickGui gui) {
            gui.afterCloseAction = next;
            gui.startClosing();
            return;
        }
        if (next != null) {
            next.run();
        }
    }

    protected void resetAnimations() {
        closing = false;
        afterCloseAction = null;
        openStartMs = System.currentTimeMillis();
        closeStartMs = 0L;
        // Force a fresh open tween even if the previous session left the
        // animation fully shown (e.g. IDE replaced this screen without hide()).
        guiOpenAnimation.setImmediate(false);
        guiOpenAnimation.show();

        if (mc != null && mc.getWindow() != null) {
            closeBindGuard = glear.light.modules.impl.render.ClickGui.isOpenBindPressed(mc.getWindow().getWindow());
        }
    }

    protected int scaledMouseX() {
        return (int) Math.round(lastMouseX * mc.getWindow().getGuiScale());
    }

    protected int scaledMouseY() {
        return (int) Math.round(lastMouseY * mc.getWindow().getGuiScale());
    }

    protected static int fadeColor(int color, int alpha) {
        return ColorUtils.multAlpha(color, Math.max(0f, Math.min(1f, alpha / 255f)));
    }

    protected static int fadeColor(int color, float alphaProgress) {
        return ColorUtils.multAlpha(color, Math.max(0f, Math.min(1f, alphaProgress)));
    }
}

