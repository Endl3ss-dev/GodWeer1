package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public interface DropdownGuiElement {
   default boolean keyPressed(int key, int scancode, int modifiers) {
      return false;
   }

   default void render(float mouseX, float mouseY, float opacity) {
   }

   default void clearFocus() {
   }

   default boolean mouseScrolled(double mouseX, double mouseY, double amount) {
      return false;
   }

   default boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
      return false;
   }

   default boolean charTyped(char character, int modifiers) {
      return false;
   }

   default boolean captureBinding(int keyOrButton) {
      return false;
   }

   default void mouseReleased(float mouseX, float mouseY, int button) {
   }

   default void mouseClicked(float mouseX, float mouseY, int button) {
   }
}
