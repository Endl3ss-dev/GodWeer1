package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.item.Items;

public class NoDelayModule extends Module {
   private final MultiToggleSetting elementsSetting;
   private final EventListener<PlayerTickEvent> tickListener;
   private static final String MODULE_NAME = new String("NoDelay");
   private static final String MODULE_DESCRIPTION = new String("Убирает задержки");
   private static final String ELEMENTS_LABEL = new String("Элементы");
   private static final String JUMP_OPTION = new String("Прыжок");
   private static final String RIGHT_CLICK_OPTION = new String("ПКМ");
   private static final String EXPERIENCE_BOTTLE_OPTION = new String("Бутыльки с опытом");
   private static final String JUMP_SELECTION = new String("Прыжок");
   private static final String RIGHT_CLICK_SELECTION = new String("ПКМ");
   private static final String EXPERIENCE_BOTTLE_SELECTION = new String("Бутыльки с опытом");

   public NoDelayModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.elementsSetting = new MultiToggleSetting(
         ELEMENTS_LABEL, new SettingOption(JUMP_OPTION, true), new SettingOption(RIGHT_CLICK_OPTION, false), new SettingOption(EXPERIENCE_BOTTLE_OPTION, true)
      );
      this.tickListener = this::onPlayerTick;
      this.addSettings(new Setting[]{this.elementsSetting});
   }

   public void onPlayerTick(PlayerTickEvent event) {
      if (this.elementsSetting.isSelected(JUMP_SELECTION)) {
         MC.player.noJumpDelay = 0;
      }

      if (this.elementsSetting.isSelected(RIGHT_CLICK_SELECTION)) {
         MC.rightClickDelay = 0;
      }

      if (this.elementsSetting.isSelected(EXPERIENCE_BOTTLE_SELECTION)) {
         boolean holdingExperienceBottle = MC.player.getMainHandItem().getItem() == Items.EXPERIENCE_BOTTLE
            || MC.player.getOffhandItem().getItem() == Items.EXPERIENCE_BOTTLE;
         if (holdingExperienceBottle) {
            MC.rightClickDelay = 0;
         }
      }
   }
}
