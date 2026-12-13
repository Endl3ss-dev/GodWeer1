package sg.ec;

import com.mojang.blaze3d.platform.Window;
import java.nio.IntBuffer;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.system.MemoryStack;

/** Adds an underdamped spring to the native window's ordinary title-bar dragging. */
public final class WindowInertiaController {
   private static final double SPRING_STIFFNESS = 48.0;
   private static final double SPRING_DAMPING = 8.5;
   private static final double SETTLE_DISTANCE = 0.35;
   private static final double SETTLE_SPEED = 3.0;
   private static final long DRAG_STOP_TIMEOUT_NANOS = 100_000_000L;

   private static boolean initialized;
   private static boolean receivingDragUpdates;
   private static double targetX;
   private static double targetY;
   private static double positionX;
   private static double positionY;
   private static double velocityX;
   private static double velocityY;
   private static int lastSetX;
   private static int lastSetY;
   private static long lastDragUpdateNanos;
   private static long previousNanos;

   private WindowInertiaController() {
   }

   public static void tick(Minecraft minecraft) {
      if (minecraft == null || minecraft.getWindow() == null) {
         return;
      }

      Window window = minecraft.getWindow();
      long handle = window.handle();
      if (window.isFullscreen() || GLFW.glfwGetWindowAttrib(handle, GLFW.GLFW_MAXIMIZED) == GLFW.GLFW_TRUE) {
         reset(window);
         return;
      }

      try (MemoryStack stack = MemoryStack.stackPush()) {
         IntBuffer nativeX = stack.mallocInt(1);
         IntBuffer nativeY = stack.mallocInt(1);
         GLFW.glfwGetWindowPos(handle, nativeX, nativeY);
         int actualX = nativeX.get(0);
         int actualY = nativeY.get(0);
         long now = System.nanoTime();

         if (!initialized) {
            positionX = targetX = actualX;
            positionY = targetY = actualY;
            lastSetX = actualX;
            lastSetY = actualY;
            previousNanos = now;
            initialized = true;
            return;
         }

         // GLFW reports OS title-bar drags as native position changes. Remember that destination,
         // then put the window back on its spring path for this frame.
         if (actualX != lastSetX || actualY != lastSetY) {
            targetX = actualX;
            targetY = actualY;
            lastDragUpdateNanos = now;
            receivingDragUpdates = true;
         } else if (receivingDragUpdates && now - lastDragUpdateNanos > DRAG_STOP_TIMEOUT_NANOS) {
            receivingDragUpdates = false;
         }

         double deltaSeconds = Math.clamp((now - previousNanos) / 1_000_000_000.0, 0.0, 0.05);
         previousNanos = now;
         if (deltaSeconds > 0.0) {
            double accelerationX = (targetX - positionX) * SPRING_STIFFNESS - velocityX * SPRING_DAMPING;
            double accelerationY = (targetY - positionY) * SPRING_STIFFNESS - velocityY * SPRING_DAMPING;
            velocityX += accelerationX * deltaSeconds;
            velocityY += accelerationY * deltaSeconds;
            positionX += velocityX * deltaSeconds;
            positionY += velocityY * deltaSeconds;
         }

         if (!receivingDragUpdates && Math.hypot(targetX - positionX, targetY - positionY) < SETTLE_DISTANCE
            && Math.hypot(velocityX, velocityY) < SETTLE_SPEED) {
            positionX = targetX;
            positionY = targetY;
            velocityX = 0.0;
            velocityY = 0.0;
            int settledX = (int)Math.round(targetX);
            int settledY = (int)Math.round(targetY);
            if (settledX != actualX || settledY != actualY) {
               GLFW.glfwSetWindowPos(handle, settledX, settledY);
            }
            lastSetX = settledX;
            lastSetY = settledY;
            initialized = false;
            return;
         }

         int nextX = (int)Math.round(positionX);
         int nextY = (int)Math.round(positionY);
         if (nextX != actualX || nextY != actualY) {
            GLFW.glfwSetWindowPos(handle, nextX, nextY);
         }
         lastSetX = nextX;
         lastSetY = nextY;
      }
   }

   private static void reset(Window window) {
      if (window != null) {
         try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer nativeX = stack.mallocInt(1);
            IntBuffer nativeY = stack.mallocInt(1);
            GLFW.glfwGetWindowPos(window.handle(), nativeX, nativeY);
            positionX = targetX = lastSetX = nativeX.get(0);
            positionY = targetY = lastSetY = nativeY.get(0);
         }
      }
      initialized = false;
      receivingDragUpdates = false;
      velocityX = 0.0;
      velocityY = 0.0;
      previousNanos = 0L;
      lastDragUpdateNanos = 0L;
   }
}
