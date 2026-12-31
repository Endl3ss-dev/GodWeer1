package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class ScriptKeyBindings {
   KeyMapping keyMapping;

   @ScriptMemberName("isKeyPressed")
   public boolean isKeyPressed(int keyCode) {
      if (keyCode == 0) {
         return false;
      } else {
         long var2 = Minecraft.getInstance().getWindow().handle();
         return GLFW.glfwGetKey(var2, keyCode) == 1;
      }
   }
}
