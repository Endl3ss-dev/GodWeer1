package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public interface ModuleLayoutContext extends GuiViewportContext {
   default float getLayoutContentAlpha(int index) {
      return 1.0F;
   }

   default float getLayoutOffset(int index) {
      return 0.0F;
   }

   default float getGuiAlpha() {
      return 1.0F;
   }

   float getGuiScroll();

   default float getSidebarLabelAlpha() {
      return 1.0F;
   }

   void resetGuiScroll();

   default boolean method_41a__boolean() {
      return false;
   }
}
