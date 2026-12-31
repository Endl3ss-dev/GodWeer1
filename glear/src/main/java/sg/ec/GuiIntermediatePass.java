package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;

public final class GuiIntermediatePass {
   private static boolean rendering;

   public static void render() {
      rendering = true;

      try {
         Minecraft.getInstance().gameRenderer.guiRenderer.render();
      } finally {
         rendering = false;
      }
   }

   public static boolean isRendering() {
      return rendering;
   }

   private GuiIntermediatePass() {
   }
}
