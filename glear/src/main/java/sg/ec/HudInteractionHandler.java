package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public interface HudInteractionHandler {
   default void closeInteractions() {
   }

   boolean mouseClicked(float var1, float var2, int var3);

   default boolean mouseScrolled(float mouseX, float mouseY, double scrollDelta) {
      return false;
   }

   default void releaseMouse() {
   }
}
