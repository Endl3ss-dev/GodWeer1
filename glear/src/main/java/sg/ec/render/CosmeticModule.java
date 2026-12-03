package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.screens.Screen;

public final class CosmeticModule extends Module {
   private static final String MODULE_NAME = new String("Cosmetic");
   private static final String MODULE_DESCRIPTION = new String("Меню косметики");
   private static final String OPEN_LABEL = new String("Открыть");

   public CosmeticModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.addSettings(new Setting[]{new ActionSetting(OPEN_LABEL).onAction(this::openCosmetics)});
   }

   @Override
   public void toggle() {
      this.openCosmetics();
   }

   private void openCosmetics() {
      Screen screen = MC.gui.screen();
      if (!(screen instanceof ModuleBrowserScreen)) {
         DimasikClient.getInstance().getGuiScreens().getModuleBrowser().openCosmetics(screen);
      }
   }
}
