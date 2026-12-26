package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;

public class HudModule extends Module {
   public MultiToggleSetting elementsSetting;
   private final WatermarkStyle watermark;
   private final List<Setting<?>> hudSettings;

   public WatermarkStyle getWatermark() { return watermark; }
   /** Совместимая «выключенная» настройка для геттеров blur/свечения (см. ниже). */
   private static final BooleanSetting DISABLED_FLAG = new BooleanSetting("Размытие", false);
   private final BooleanSetting lockHotbarSetting;
   private final BooleanSetting showMovementSetting;
   private final BooleanSetting customScoreboardSetting;
   private final MultiToggleSetting arrayListHiddenCategoriesSetting;
   private final SliderSetting arrayListSpacingSetting;
   private static final String MODULE_NAME = new String("Hud");
   private static final String MODULE_DESCRIPTION = new String("Интерфейс клиента");
   private static final String ELEMENTS_LABEL = new String("Элементы");
   private static final String WATERMARK_OPTION = new String("Логотип");
   private static final String KEYBINDS_OPTION = new String("Горячие клавиши");
   private static final String ARRAY_LIST_OPTION = new String("ArrayList");
   private static final String ARRAY_LIST_HIDDEN_CATEGORIES_LABEL = new String("Скрыть категории ArrayList");
   private static final String ARRAY_LIST_SPACING_LABEL = new String("Отступ ArrayList");
   private static final String POTIONS_OPTION = new String("Активные зелья");
   private static final String STAFF_OPTION = new String("Персонал");
   private static final String COOLDOWNS_OPTION = new String("Задержки");
   private static final String TARGET_OPTION = new String("Информация о цели");
   private static final String TOTEMS_OPTION = new String("Кол-во тотемов");
   private static final String ARMOR_OPTION = new String("Броня");
   private static final String SPEED_OPTION = new String("Скорость");
   private static final String COORDINATES_OPTION = new String("Координаты");
   private static final String TIMER_OPTION = new String("Таймер");
   private static final String ITEM_INDICATOR_OPTION = new String("Индикатор предметов");
   private static final String INVENTORY_OPTION = new String("Инвентарь");
   private static final String NOTIFICATIONS_OPTION = new String("Уведомления");
   private static final String LOCK_HOTBAR_LABEL = new String("Закрепить хотбар");
   private static final String SHOW_MOVEMENT_LABEL = new String("Показ Перемещения");
   private static final String SCOREBOARD_LABEL = new String("Кастомный scoreboard");
   private static final String HOTBAR_SELECTION = new String("Хотбар");

   public HudModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.elementsSetting = new MultiToggleSetting(
         ELEMENTS_LABEL,
         new SettingOption(WATERMARK_OPTION, true),
         new SettingOption(KEYBINDS_OPTION, true),
         new SettingOption(ARRAY_LIST_OPTION, true),
         new SettingOption(POTIONS_OPTION, true),
         new SettingOption(STAFF_OPTION, true),
         new SettingOption(COOLDOWNS_OPTION, true),
         new SettingOption(TARGET_OPTION, true),
         new SettingOption(TOTEMS_OPTION, true),
         new SettingOption(ARMOR_OPTION, true),
         new SettingOption(SPEED_OPTION, true),
         new SettingOption(COORDINATES_OPTION, true),
         new SettingOption(TIMER_OPTION, false),
         new SettingOption(ITEM_INDICATOR_OPTION, true),
         new SettingOption(INVENTORY_OPTION, false),
         new SettingOption(NOTIFICATIONS_OPTION, true)
      );
      this.lockHotbarSetting = new BooleanSetting(LOCK_HOTBAR_LABEL, false).visibleWhen(() -> this.elementsSetting.isSelected(HOTBAR_SELECTION));
      this.showMovementSetting = new BooleanSetting(SHOW_MOVEMENT_LABEL, false);
      this.customScoreboardSetting = new BooleanSetting(SCOREBOARD_LABEL, true);
      this.arrayListHiddenCategoriesSetting = new MultiToggleSetting(
         ARRAY_LIST_HIDDEN_CATEGORIES_LABEL,
         new SettingOption(ModuleCategory.COMBAT.getDisplayName(), false),
         new SettingOption(ModuleCategory.MOVEMENT.getDisplayName(), false),
         new SettingOption(ModuleCategory.RENDER.getDisplayName(), false),
         new SettingOption(ModuleCategory.MISC.getDisplayName(), false),
         new SettingOption(ModuleCategory.AUTOBUY.getDisplayName(), false)
      ).visibleWhen(() -> this.elementsSetting.isSelected(ARRAY_LIST_OPTION));
      this.arrayListSpacingSetting = new SliderSetting(ARRAY_LIST_SPACING_LABEL, 5.0F, 1.0F, 16.0F)
         .withStep(0.5F)
         .visibleWhen(() -> this.elementsSetting.isSelected(ARRAY_LIST_OPTION));
      this.addSettings(
         new Setting[]{
            this.elementsSetting,
            this.showMovementSetting,
            this.lockHotbarSetting,
            this.customScoreboardSetting,
            this.arrayListHiddenCategoriesSetting,
            this.arrayListSpacingSetting
         }
      );
      // [+] HudLayout appends popup settings later. Keep those out of the module page.
      this.watermark = new WatermarkStyle(this.elementsSetting);
      Setting<?>[] options = this.watermark.settings();
      this.addSettings(options);
      var page = new java.util.ArrayList<Setting<?>>(
         List.of(
            this.elementsSetting,
            this.showMovementSetting,
            this.customScoreboardSetting,
            this.arrayListHiddenCategoriesSetting,
            this.arrayListSpacingSetting
         )
      );
      java.util.Collections.addAll(page, options);
      this.hudSettings = List.copyOf(page);
   }

   public MultiToggleSetting getArrayListHiddenCategoriesSetting() {
      return this.arrayListHiddenCategoriesSetting;
   }

   public SliderSetting getArrayListSpacingSetting() {
      return this.arrayListSpacingSetting;
   }

   public BooleanSetting getLockHotbarSetting() {
      return this.lockHotbarSetting;
   }

   public BooleanSetting getCustomScoreboardSetting() {
      return this.customScoreboardSetting;
   }

   /**
    * [!] Минимальный HUD: blur удалён. Совместимый геттер для внешних панелей —
    * всегда false, чтобы ветки размытия в них не выполнялись.
    */
   public BooleanSetting getBlurSetting() {
      return DISABLED_FLAG;
   }

   /** [!] Стили сведены к одному плоскому виду — геттер удалён. */

   public BooleanSetting getShowMovementSetting() {
      return this.showMovementSetting;
   }

   /**
    * [!] Минимальный HUD: тени/свечение удалены. Совместимый геттер для внешних
    * панелей — всегда false, чтобы ветки теней в них не выполнялись.
    */
   public BooleanSetting getGlowSetting() {
      return DISABLED_FLAG;
   }

   public float getHudScale() {
      return 1.0F;
   }

   public MultiToggleSetting getElementsSetting() {
      return this.elementsSetting;
   }

   @Override
   public void onDisable() {
      DimasikClient.getInstance().getManagers().getHudLayout().Чэ();
   }

   @Override
   public void onEnable() {
      try {
         DimasikClient.getInstance().getManagers().getThemes().repairTransparentInterfaceColors();
      } catch (Throwable var2) {
      }

      DimasikClient.getInstance().getManagers().getHudLayout().ЧЫ();
   }

   @Override
   public List<Setting<?>> getSettings() {
      return this.hudSettings;
   }
}
