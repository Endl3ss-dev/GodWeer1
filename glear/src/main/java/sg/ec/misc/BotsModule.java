package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class BotsModule extends Module {
   private final BotManagerPanel З = new BotManagerPanel();
   private static final String MODULE_NAME = new String("Bots");
   private static final String MODULE_DESCRIPTION = new String("Подключение и управление ботами");
   private static final String OPEN_MENU_LABEL = new String("Открыть меню ботов");

   @Override
   public void toggle() {
      this.openBotMenu();
   }

   private void openBotMenu() {
      if (!(MC.screen instanceof BotManagerScreen)) {
         MC.setScreen(new BotManagerScreen(MC.screen, this.З));
      }
   }

   public BotsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.addSettings(new Setting[]{new ActionSetting(OPEN_MENU_LABEL).onAction(this::openBotMenu)});
   }
}
