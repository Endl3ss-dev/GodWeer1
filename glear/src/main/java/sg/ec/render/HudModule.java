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
   public BooleanSetting glowSetting;
   public BooleanSetting blurSetting;
   private final ModeSetting styleSetting;
   private final BooleanSetting lockHotbarSetting;
   private final BooleanSetting showMovementSetting;
   private final BooleanSetting customScoreboardSetting;
   private static final String MODULE_NAME = new String("Hud");
   private static final String MODULE_DESCRIPTION = new String("Интерфейс клиента");
   private static final String ELEMENTS_LABEL = new String("Элементы");
   private static final String WATERMARK_OPTION = new String("Логотип");
   private static final String KEYBINDS_OPTION = new String("Горячие клавиши");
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
   private static final String ARRAY_LIST_OPTION = new String("АррейЛист");
   private static final String GLOW_LABEL = new String("Свечение");
   private static final String BLUR_LABEL = new String("Размытие");
   private static final String STYLE_LABEL = new String("Стиль");
   private static final String GLASS_STYLE = new String("Стекло");
   private static final String GRAPHITE_STYLE = new String("Графит");
   private static final String BLUR_STYLE = new String("Блюр");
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
         new SettingOption(NOTIFICATIONS_OPTION, true),
         new SettingOption(ARRAY_LIST_OPTION, false)
      );
      this.glowSetting = new BooleanSetting(GLOW_LABEL, true).visibleWhen(() -> false);
      this.blurSetting = new BooleanSetting(BLUR_LABEL, false).visibleWhen(() -> false);
      this.styleSetting = new ModeSetting(STYLE_LABEL, new SettingOption(GLASS_STYLE), new SettingOption(GRAPHITE_STYLE), new SettingOption(BLUR_STYLE))
         .visibleWhen(() -> false);
      this.lockHotbarSetting = new BooleanSetting(LOCK_HOTBAR_LABEL, false).visibleWhen(() -> this.elementsSetting.isSelected(HOTBAR_SELECTION));
      this.showMovementSetting = new BooleanSetting(SHOW_MOVEMENT_LABEL, false);
      this.customScoreboardSetting = new BooleanSetting(SCOREBOARD_LABEL, true);
      this.addSettings(
         new Setting[]{
            this.elementsSetting,
            this.styleSetting,
            this.glowSetting,
            this.blurSetting,
            this.showMovementSetting,
            this.lockHotbarSetting,
            this.customScoreboardSetting
         }
      );
   }

   public BooleanSetting getLockHotbarSetting() {
      return this.lockHotbarSetting;
   }

   public BooleanSetting getCustomScoreboardSetting() {
      return this.customScoreboardSetting;
   }

   public BooleanSetting getBlurSetting() {
      this.blurSetting.setValue(Boolean.valueOf(false));
      return this.blurSetting;
   }

   public BooleanSetting getShowMovementSetting() {
      return this.showMovementSetting;
   }

   public ModeSetting getStyleSetting() {
      return this.styleSetting;
   }

   public BooleanSetting getGlowSetting() {
      return this.glowSetting;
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
      return List.of(this.elementsSetting, this.showMovementSetting, this.customScoreboardSetting);
   }
}
