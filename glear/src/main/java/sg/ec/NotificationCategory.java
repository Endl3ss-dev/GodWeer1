package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public enum NotificationCategory {
   ARMOR("Броня"),
   EFFECTS("Эффекты зелий"),
   SELF_USE("Мои предметы"),
   PLAYER_USE("Предметы игроков"),
   TNT("TNT рядом"),
   MODULES("Модули"),
   OTHER("Прочее");

   private final String label;

   private NotificationCategory(String label) {
      this.label = label;
   }

   public boolean isEnabled(MultiToggleSetting setting) {
      return setting.isSelected(this.label);
   }

   public static MultiToggleSetting createSetting() {
      NotificationCategory[] categories = values();
      SettingOption[] options = new SettingOption[categories.length];

      for (int index = 0; index < categories.length; index++) {
         options[index] = new SettingOption(categories[index].label, true);
      }

      return new MultiToggleSetting("Типы уведомлений", options);
   }
}
