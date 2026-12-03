package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.ScreenArea;

public final class GuiScreenAreaList<E> extends ArrayList<E> {
   public GuiScreenAreaList(int capacity) {
      super(capacity);
   }

   public static boolean intersectsAny(ScreenRectangle rectangle, List<? extends ScreenArea> areas) {
      if (areas != null && rectangle != null) {
         int index = 0;

         for (int count = areas.size(); index < count; index++) {
            ScreenRectangle bounds = areas.get(index).bounds();
            if (bounds != null && bounds.intersects(rectangle)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
