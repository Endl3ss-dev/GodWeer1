package glear.light.client.events.impl.render;

import com.mojang.blaze3d.vertex.PoseStack;
import glear.light.client.events.api.Event;
import glear.light.client.utils.render.main.core.Renderer2D;
import glear.light.client.utils.render.main.text.FontObject;
import net.minecraft.client.gui.screens.Screen;

public class EventRender extends Event {

    public static class World extends EventRender {
        private final PoseStack matrices;
        private final float tickDelta;

        public World(PoseStack matrices, float tickDelta) {
            this.matrices = matrices;
            this.tickDelta = tickDelta;
        }

        public PoseStack getMatrices() {
            return matrices;
        }

        public PoseStack getMatrixStack() {
            return matrices;
        }

        public float getTickDelta() {
            return tickDelta;
        }

        public float getTicks() {
            return tickDelta;
        }
    }

    public static class WorldBackground extends EventRender {
        private final float tickDelta;

        public WorldBackground(float tickDelta) {
            this.tickDelta = tickDelta;
        }

        public float getTickDelta() {
            return tickDelta;
        }

        public float getTicks() {
            return tickDelta;
        }
    }

    public static class Screen extends EventRender {
        private Renderer2D renderer;
        private FontObject defaultFont;
        private int viewportWidth;
        private int viewportHeight;

        protected Screen() {
        }

        public Screen set(Renderer2D renderer, FontObject defaultFont, int viewportWidth, int viewportHeight) {
            this.renderer = renderer;
            this.defaultFont = defaultFont;
            this.viewportWidth = viewportWidth;
            this.viewportHeight = viewportHeight;
            return this;
        }

        public Renderer2D getRenderer() {
            return renderer;
        }

        public FontObject getDefaultFont() {
            return defaultFont;
        }

        public int getViewportWidth() {
            return viewportWidth;
        }

        public int getViewportHeight() {
            return viewportHeight;
        }

        public static class UnderHud extends Screen {
            public UnderHud() {
            }
        }

        public static class Hud extends Screen {
            public Hud() {
            }
        }

        public static class Notifications extends Screen {
            public Notifications() {
            }
        }

        public static class Gui extends Screen {
            public Gui() {
            }
        }

        public static class OverGui extends Screen {
            public OverGui() {
            }
        }
    }
}