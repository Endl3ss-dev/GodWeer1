package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.Window;
import dimasik.script.api.Render2D;
import java.nio.DoubleBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import sg.ec.compat.CharacterEvent;
import sg.ec.compat.KeyEvent;
import sg.ec.compat.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.system.MemoryStack;
public final class ScriptGuiScreen extends Screen {
   private final ScriptManager manager;
   private final ScriptManager.ScriptInstance context;
   private final boolean replaceClickGui;
   private long lastFrameNanos;
   private ScriptSceneRenderer sceneRenderer;
   private final ScriptGuiSoundPlayer soundPlayer = new ScriptGuiSoundPlayer();
   private boolean mouseCaptured;
   private double lastCursorX;
   private double lastCursorY;
   private int sceneDrawsThisFrame;
   private static final float NANOS_PER_SECOND = 1.0E9F;
   private static final float MAX_FRAME_DELTA = 0.1F;
   private static final String SOUNDS_HOOK = new String("gui:sounds");
   private static final String SCENE_HOOK = new String("gui:scene");
   private static final int FOCUSED_ATTRIBUTE = 131073;
   private static final double MIN_MOUSE_DELTA_X = -500.0;
   private static final double MAX_MOUSE_DELTA_X = 500.0;
   private static final double MIN_MOUSE_DELTA_Y = -500.0;
   private static final double MAX_MOUSE_DELTA_Y = 500.0;
   private static final String MOUSE_HOOK = new String("gui:mouse");
   private static final int CURSOR_INPUT_MODE = 208897;
   private static final int CAPTURED_CURSOR_MODE = 212995;
   private static final int NORMAL_CURSOR_MODE = 212993;
   private static final int RESTORE_CURSOR_INPUT_MODE = 208897;
   private static final int RESTORE_CURSOR_MODE = 212993;

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
      if (this.ready()) {
         this.manager.runScript(this.context, () -> this.context.script.onGuiScroll((float)mouseX, (float)mouseY, (float)vertical));
      }

      return true;
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      return this.mouseClickedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 1, 0), false);
   }

   public boolean mouseClickedOriginalCompat(MouseButtonEvent event, boolean doubleClick) {
      if (this.ready()) {
         this.manager.runScript(this.context, () -> this.context.script.onGuiMouse((float)event.x(), (float)event.y(), event.button(), true));
      }

      return true;
   }

   public void extractBackground(GuiGraphics extractor, int mouseX, int mouseY, float partialTick) {
   }

   private boolean ready() {
      if (this.context.enabled && this.context.script != null && !UnhookState.诶Б() && Minecraft.getInstance().player != null) {
         return true;
      } else {
         this.context.closeGui();
         return false;
      }
   }

   ScriptGuiScreen(ScriptManager manager, ScriptManager.ScriptInstance context) {
      this(manager, context, false);
   }

   @Override
   public boolean keyPressed(int keyCode, int scancode, int modifiers) {
      return this.keyPressedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 1, modifiers));
   }

   public boolean keyPressedOriginalCompat(KeyEvent event) {
      if (this.ready() && this.lastFrameNanos != 0L) {
         boolean[] consumed = new boolean[]{false};
         this.manager.runScript(this.context, () -> consumed[0] = this.context.script.onGuiKey(event.key(), event.modifiers()));
         if (!consumed[0] && event.key() == 256) {
            this.context.closeGui();
         }

         return true;
      } else {
         return true;
      }
   }

   @Override
   public boolean charTyped(char codePoint, int modifiers) {
      return this.charTypedOriginalCompat(new sg.ec.compat.CharacterEvent(codePoint, modifiers));
   }

   public boolean charTypedOriginalCompat(CharacterEvent event) {
      if (this.ready() && !Character.isISOControl(event.codepoint())) {
         this.manager.runScript(this.context, () -> this.context.script.onGuiChar(event.codepointAsString()));
      }

      return true;
   }

   private void mouseLook() {
      long windowHandle = Minecraft.getInstance().getWindow().handle();
      boolean focused = GLFW.glfwGetWindowAttrib(windowHandle, 131073) != 0;
      MemoryStack stack = MemoryStack.stackPush();

      try {
         DoubleBuffer cursorX = stack.mallocDouble(1);
         DoubleBuffer cursorY = stack.mallocDouble(1);
         GLFW.glfwGetCursorPos(windowHandle, cursorX, cursorY);
         float deltaX = this.mouseCaptured && focused ? (float)Math.clamp(cursorX.get(0) - this.lastCursorX, -500.0, 500.0) : 0.0F;
         float deltaY = this.mouseCaptured && focused ? (float)Math.clamp(cursorY.get(0) - this.lastCursorY, -500.0, 500.0) : 0.0F;
         Object result = this.manager.dispatchGuiHook(this.context, MOUSE_HOOK, deltaX, deltaY, focused).result();
         boolean capture = Boolean.TRUE.equals(result) && focused && this.context.enabled && this.context.guiOpen();
         if (capture != this.mouseCaptured) {
            GLFW.glfwSetInputMode(windowHandle, 208897, capture ? 212995 : 212993);
            this.mouseCaptured = capture;
            GLFW.glfwGetCursorPos(windowHandle, cursorX, cursorY);
         }

         this.lastCursorX = cursorX.get(0);
         this.lastCursorY = cursorY.get(0);
      } catch (Throwable var12) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (stack != null) {
         stack.close();
      }
   }

   public void removed() {
      if (this.mouseCaptured) {
         GLFW.glfwSetInputMode(Minecraft.getInstance().getWindow().handle(), 208897, 212993);
      }

      this.mouseCaptured = false;
      this.soundPlayer.close();
      if (this.sceneRenderer != null) {
         this.sceneRenderer.close();
         this.sceneRenderer = null;
      }

      super.removed();
   }

   @Override
   public boolean mouseReleased(double mouseX, double mouseY, int button) {
      return this.mouseReleasedOriginalCompat(new sg.ec.compat.MouseButtonEvent(mouseX, mouseY, new sg.ec.compat.MouseButtonInfo(button, 0), 0, 0));
   }

   public boolean mouseReleasedOriginalCompat(MouseButtonEvent event) {
      if (this.ready()) {
         this.manager.runScript(this.context, () -> this.context.script.onGuiMouse((float)event.x(), (float)event.y(), event.button(), false));
      }

      return true;
   }

   ScriptGuiScreen(ScriptManager manager, ScriptManager.ScriptInstance context, boolean replaceClickGui) {
      super(Component.literal(context.displayName));
      this.manager = manager;
      this.context = context;
      this.replaceClickGui = replaceClickGui;
   }

   void drawScene(float x, float y, float width, float height, int color) {
      if (++this.sceneDrawsThisFrame <= 1
         && !(width < 1.0F)
         && !(height < 1.0F)
         && this.manager.dispatchGuiHook(this.context, SCENE_HOOK).result() instanceof String scene
         && !scene.isEmpty()
         && this.context.enabled
         && this.context.guiOpen()) {
         if (this.sceneRenderer == null) {
            this.sceneRenderer = new ScriptSceneRenderer();
         }

         this.sceneRenderer.弟(scene, x, y, width, height, color);
      }
   }

   boolean replacesClickGui() {
      return this.replaceClickGui;
   }

   boolean owns(ScriptManager.ScriptInstance context) {
      return this.context == context;
   }

   public void render(GuiGraphics extractor, int mouseX, int mouseY, float partialTick) {
      if (this.ready()) {
         long now = System.nanoTime();
         float delta = this.lastFrameNanos == 0L ? 0.0F : Math.clamp((float)(now - this.lastFrameNanos) / 1.0E9F, 0.0F, 0.1F);
         this.lastFrameNanos = now;
         Window window = Minecraft.getInstance().getWindow();
         this.mouseLook();
         if (this.ready()) {
            this.sceneDrawsThisFrame = 0;
            DeferredScriptDraw2D batch = new DeferredScriptDraw2D(new ScriptDraw2DAdapter());
            Render2D render = new Render2D(window.getGuiScaledWidth(), window.getGuiScaledHeight(), batch);
            GuiRenderContext.disableScissor();
            GuiRenderContext.resetOpacity();
            GuiRenderContext.pushScale(0.0F, 0.0F, (float)window.getGuiScale());

            try {
               this.context.drawingBatch = batch;
               this.manager.runScript(this.context, () -> this.context.script.onGuiRender(render, (float)mouseX, (float)mouseY, delta));
               this.context.drawingBatch = null;
               if (this.context.enabled && this.context.guiOpen()) {
                  batch.flush();
                  Object sounds = this.manager.dispatchGuiHook(this.context, SOUNDS_HOOK).result();
                  if (this.context.enabled && this.context.guiOpen()) {
                     this.soundPlayer.consumeQueue(sounds);
                  }
               } else {
                  batch.discard();
               }
            } catch (RuntimeException var15) {
               batch.discard();
               this.manager.runScript(this.context, () -> {
                  throw var15;
               });
            } finally {
               this.context.drawingBatch = null;
               render.close();
               GuiRenderContext.popTransform();
            }
         }
      }
   }

   public boolean isPauseScreen() {
      return false;
   }
}
