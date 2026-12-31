package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Vector2f;

public interface GuiViewportContext {
   float getGuiY();

   float getSidebarWidth();

   float getModuleViewportHeight();

   float getModuleViewportY();

   GuiGraphicsExtractor getFrameContext();

   float getGuiX();

   float getModuleViewportX();

   float getGuiHeight();

   default Vector2f toScreenPosition(float x, float y) {
      return new Vector2f(x, y);
   }

   float getGuiWidth();

   float getModuleViewportWidth();
}
