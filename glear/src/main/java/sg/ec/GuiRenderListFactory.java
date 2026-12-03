package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;

public final class GuiRenderListFactory {
   private GuiRenderListFactory() {
   }

   public static ArrayList createTextList() {
      return new GuiScreenAreaList(32);
   }

   public static ArrayList createGlyphList() {
      return new ArrayList(64);
   }

   public static ArrayList createElementList() {
      return new GuiScreenAreaList(32);
   }
}
