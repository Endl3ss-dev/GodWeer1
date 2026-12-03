package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public final class KeyboardModifiers {
   private static boolean isEitherPressed(long window, int leftKey, int rightKey) {
      return GLFW.glfwGetKey(window, leftKey) == 1 || GLFW.glfwGetKey(window, rightKey) == 1;
   }

   public static int getMask() {
      long window = Minecraft.getInstance().getWindow().handle();
      byte mask = 0;
      if (isEitherPressed(window, 340, 344)) {
         mask = (byte)(mask | 1);
      }

      if (isEitherPressed(window, 341, 345)) {
         mask = (byte)(mask | 2);
      }

      if (isEitherPressed(window, 342, 346)) {
         mask = (byte)(mask | 4);
      }

      if (isEitherPressed(window, 343, 347)) {
         mask = (byte)(mask | 8);
      }

      return mask;
   }

   private KeyboardModifiers() {
   }
}
