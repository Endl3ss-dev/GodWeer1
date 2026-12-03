package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.cursor.CursorType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.server.packs.resources.Resource;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public class CursorModule extends Module {
   private static final int CURSOR_HOTSPOT_X = 18;
   private static final int ЩЗ = 0;
   private long cursorHandle = 0L;
   private boolean loadAttempted;
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private final EventListener<HudRenderEvent.AfterGui> afterGuiListener = this::onAfterGui;
   private static final String MODULE_NAME = new String("Cursor");
   private static final String MODULE_DESCRIPTION = new String("Курсор красной морды");
   private static final String CURSOR_RESOURCE = new String("gui/cursor");
   private static final int WINDOW_CURSOR_MODE = 208897;
   private static final int NORMAL_CURSOR_MODE = 212993;

   private void onPlayerTick(PlayerTickEvent event) {
      this.ensureLoaded();
      this.applyCursor();
   }

   private void applyCursor() {
      if (MC.getWindow() != null) {
         long windowHandle = MC.getWindow().handle();
         if (MC.gui.screen() != null && GLFW.glfwGetInputMode(windowHandle, 208897) == 212993) {
            CursorType resizeCursor = MC.gui.screen() instanceof ModuleBrowserScreen screen ? screen.getResizeCursor() : null;
            if (resizeCursor != null) {
               resizeCursor.select(MC.getWindow());
            } else if (this.cursorHandle != 0L) {
               GLFW.glfwSetCursor(windowHandle, this.cursorHandle);
            }
         }
      }
   }

   private void ensureLoaded() {
      if (!this.loadAttempted && this.cursorHandle == 0L && MC.getWindow() != null && MC.getResourceManager() != null) {
         this.loadAttempted = true;

         try {
            Optional resource = MC.getResourceManager().getResource(ResourceIdentifiers.image(CURSOR_RESOURCE));
            if (resource.isEmpty()) {
               return;
            }

            try (InputStream stream = ((Resource)resource.get()).open()) {
               NativeImage image = NativeImage.read(stream);

               try {
                  int width = image.getWidth();
                  int height = image.getHeight();
                  ByteBuffer pixels = MemoryUtil.memAlloc(width * height * 4);

                  try {
                     for (int y = 0; y < height; y++) {
                        for (int x = 0; x < width; x++) {
                           int argb = image.getPixel(x, y);
                           pixels.put((byte)(argb >> 16 & 0xFF));
                           pixels.put((byte)(argb >> 8 & 0xFF));
                           pixels.put((byte)(argb & 0xFF));
                           pixels.put((byte)(argb >> 24 & 0xFF));
                        }
                     }

                     pixels.flip();
                     MemoryStack stack = MemoryStack.stackPush();

                     try {
                        GLFWImage cursorImage = GLFWImage.malloc(stack);
                        cursorImage.set(width, height, pixels);
                        this.cursorHandle = GLFW.glfwCreateCursor(cursorImage, 18, 1);
                     } catch (Throwable var22) {
                        if (stack != null) {
                           try {
                              stack.close();
                           } catch (Throwable var21) {
                              var22.addSuppressed(var21);
                           }
                        }

                        throw var22;
                     }

                     if (stack != null) {
                        stack.close();
                     }
                  } finally {
                     MemoryUtil.memFree(pixels);
                  }
               } catch (Throwable var24) {
                  if (image != null) {
                     try {
                        image.close();
                     } catch (Throwable var20) {
                        var24.addSuppressed(var20);
                     }
                  }

                  throw var24;
               }

               if (image != null) {
                  image.close();
               }
            }
         } catch (Throwable var26) {
            var26.printStackTrace();
            this.cursorHandle = 0L;
         }
      }
   }

   @Override
   public void onDisable() {
      this.restoreCursor();
   }

   private void onAfterGui(HudRenderEvent.AfterGui event) {
      this.ensureLoaded();
      this.applyCursor();
   }

   @Override
   public void onEnable() {
      this.ensureLoaded();
      this.applyCursor();
   }

   public CursorModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
   }

   private void restoreCursor() {
      if (MC.getWindow() != null) {
         CursorType resizeCursor = MC.gui.screen() instanceof ModuleBrowserScreen screen ? screen.getResizeCursor() : null;
         (resizeCursor != null ? resizeCursor : CursorType.DEFAULT).select(MC.getWindow());
      }
   }
}
