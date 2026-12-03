package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class ClientGuiScreens {
   private final ModuleBrowserScreen moduleBrowser = new ModuleBrowserScreen();
   private final DropdownGuiScreen dropdown = new DropdownGuiScreen();

   public ModuleBrowserScreen getModuleBrowser() {
      return this.moduleBrowser;
   }

   public DropdownGuiScreen getDropdown() {
      return this.dropdown;
   }
}
