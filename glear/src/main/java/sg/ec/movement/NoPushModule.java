package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class NoPushModule extends Module {
   public MultiToggleSetting ignoredPushTypes;
   private static final String MODULE_NAME = new String("NoPush");
   private static final String MODULE_DESCRIPTION = new String("Убирает отталкивание от блоков и игроков");
   private static final String PUSH_TYPES_LABEL = new String("Отталкивания");
   private static final String PLAYERS_LABEL = new String("Игроки");
   private static final String BLOCKS_LABEL = new String("Блоки");
   private static final String WATER_LABEL = new String("Вода");
   private static final String FISHING_ROD_LABEL = new String("Удочка");

   public NoPushModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.ignoredPushTypes = new MultiToggleSetting(
         PUSH_TYPES_LABEL,
         new SettingOption(PLAYERS_LABEL, true),
         new SettingOption(BLOCKS_LABEL, false),
         new SettingOption(WATER_LABEL, false),
         new SettingOption(FISHING_ROD_LABEL, false)
      );
      this.addSettings(new Setting[]{this.ignoredPushTypes});
   }
}
