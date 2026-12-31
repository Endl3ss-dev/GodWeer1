package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class RemovalsModule extends Module {
   private static volatile boolean hideMaps;
   private static volatile boolean hideFluidFog;
   private final MultiToggleSetting applyToSetting;
   private boolean previousGrassSelection;
   private final EventListener<VisualEffectEvent> effectListener;
   private final EventListener<PlayerTickEvent> tickListener;
   private static final String MODULE_NAME = new String("Removals");
   private static final String MODULE_DESCRIPTION = new String("Убирает выбранные визуальные элементы");
   private static final String APPLY_TO_LABEL = new String("Применять на");
   private static final String HURT_CAMERA_OPTION = new String("Тряска камеры");
   private static final String SCOREBOARD_OPTION = new String("Скорборд");
   private static final String BOSSBAR_OPTION = new String("Босс-бар");
   private static final String DESTROY_PARTICLES_OPTION = new String("Частицы разрушения");
   private static final String RAIN_OPTION = new String("Дождь");
   private static final String CAMERA_CLIP_OPTION = new String("Камера клип");
   private static final String SHADOWS_OPTION = new String("Тени");
   private static final String SMOKE_OPTION = new String("Дым");
   private static final String TOTEM_OPTION = new String("Снесение тотема");
   private static final String VIGNETTE_OPTION = new String("Виньетка");
   private static final String HOLOGRAMS_OPTION = new String("Голограммы");
   private static final String HEALTH_OPTION = new String("Эффект здоровья");
   private static final String GRASS_OPTION = new String("Трава");
   private static final String BAD_EFFECTS_OPTION = new String("Плохие эффекты");
   private static final String GLOWING_OPTION = new String("Свечение игроков");
   private static final String UNDERWATER_BLUR_OPTION = new String("Размытие под водой");
   private static final String FLUID_FOG_OPTION = new String("Туман в воде и лаве");
   private static final String FIRE_OPTION = new String("Огонь");
   private static final String POWDER_SNOW_OPTION = new String("Рыхлый Снег");
   private static final String DYNAMIC_FOV_OPTION = new String("Динамический ФОВ");
   private static final String TITLE_OPTION = new String("Тайтлы");
   private static final String MAPS_OPTION = new String("Карты");
   private static final String FIRE_SELECTION = new String("Огонь");
   private static final String BOSSBAR_SELECTION = new String("Босс-бар");
   private static final String SCOREBOARD_SELECTION = new String("Скорборд");
   private static final String TITLE_SELECTION = new String("Тайтлы");
   private static final String TOTEM_SELECTION = new String("Снесение тотема");
   private static final String HURT_CAMERA_SELECTION = new String("Тряска камеры");
   private static final String CAMERA_CLIP_SELECTION = new String("Камера клип");
   private static final String DESTROY_PARTICLES_SELECTION = new String("Частицы разрушения");
   private static final String RAIN_SELECTION = new String("Дождь");
   private static final String SHADOWS_SELECTION = new String("Тени");
   private static final String GLOWING_SELECTION = new String("Свечение игроков");
   private static final String SMOKE_SELECTION = new String("Дым");
   private static final String VIGNETTE_SELECTION = new String("Виньетка");
   private static final String HOLOGRAMS_SELECTION = new String("Голограммы");
   private static final String GRASS_SELECTION = new String("Трава");
   private static final String HEALTH_SELECTION = new String("Эффект здоровья");
   private static final String BAD_EFFECTS_SELECTION = new String("Плохие эффекты");
   private static final String UNDERWATER_BLUR_SELECTION = new String("Размытие под водой");
   private static final String DYNAMIC_FOV_SELECTION = new String("Динамический ФОВ");
   private static final String POWDER_SNOW_SELECTION = new String("Рыхлый Снег");
   private static final String GRASS_TICK_SELECTION = new String("Трава");
   private static final String GRASS_ENABLE_SELECTION = new String("Трава");
   private static final String MAPS_SELECTION = new String("Карты");
   private static final String FLUID_FOG_SELECTION = new String("Туман в воде и лаве");

   public static boolean shouldHideFluidFog() {
      return hideFluidFog;
   }

   private void rebuildWorldGeometry() {
      if (MC.level != null) {
         MC.levelExtractor.allChanged();
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.previousGrassSelection = this.applyToSetting.isSelected(GRASS_ENABLE_SELECTION);
      this.updateCachedSelections();
      this.rebuildWorldGeometry();
   }

   public RemovalsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.applyToSetting = new MultiToggleSetting(
         APPLY_TO_LABEL,
         new SettingOption(HURT_CAMERA_OPTION, true),
         new SettingOption(SCOREBOARD_OPTION, true),
         new SettingOption(BOSSBAR_OPTION, true),
         new SettingOption(DESTROY_PARTICLES_OPTION, true),
         new SettingOption(RAIN_OPTION, true),
         new SettingOption(CAMERA_CLIP_OPTION, true),
         new SettingOption(SHADOWS_OPTION, true),
         new SettingOption(SMOKE_OPTION, true),
         new SettingOption(TOTEM_OPTION, true),
         new SettingOption(VIGNETTE_OPTION, true),
         new SettingOption(HOLOGRAMS_OPTION, true),
         new SettingOption(HEALTH_OPTION, true),
         new SettingOption(GRASS_OPTION, true),
         new SettingOption(BAD_EFFECTS_OPTION, true),
         new SettingOption(GLOWING_OPTION, true),
         new SettingOption(UNDERWATER_BLUR_OPTION, true),
         new SettingOption(FLUID_FOG_OPTION, true),
         new SettingOption(FIRE_OPTION, true),
         new SettingOption(POWDER_SNOW_OPTION, true),
         new SettingOption(DYNAMIC_FOV_OPTION, true),
         new SettingOption(TITLE_OPTION, true),
         new SettingOption(MAPS_OPTION, true)
      );
      this.effectListener = this::onVisualEffect;
      this.tickListener = this::onPlayerTick;
      this.addSettings(new Setting[]{this.applyToSetting});
   }

   public static boolean shouldHideMaps() {
      return hideMaps;
   }

   @Override
   public void onDisable() {
      hideMaps = false;
      hideFluidFog = false;
      this.rebuildWorldGeometry();
      super.onDisable();
   }

   private void onPlayerTick(PlayerTickEvent event) {
      this.updateCachedSelections();
      boolean grassSelected = this.applyToSetting.isSelected(GRASS_TICK_SELECTION);
      if (grassSelected != this.previousGrassSelection) {
         this.previousGrassSelection = grassSelected;
         this.rebuildWorldGeometry();
      }
   }

   private void onVisualEffect(VisualEffectEvent event) {
      boolean selected = switch (event.getType()) {
         case FIRE -> this.applyToSetting.isSelected(FIRE_SELECTION);
         case BOSSBAR -> this.applyToSetting.isSelected(BOSSBAR_SELECTION);
         case SCOREBOARD -> this.applyToSetting.isSelected(SCOREBOARD_SELECTION);
         case TITLE -> this.applyToSetting.isSelected(TITLE_SELECTION);
         case TOTEM -> this.applyToSetting.isSelected(TOTEM_SELECTION);
         case HURT_TIME -> this.applyToSetting.isSelected(HURT_CAMERA_SELECTION);
         case CAMERA_CLIP -> this.applyToSetting.isSelected(CAMERA_CLIP_SELECTION);
         case DESTROY_PARTICLES -> this.applyToSetting.isSelected(DESTROY_PARTICLES_SELECTION);
         case RAIN -> this.applyToSetting.isSelected(RAIN_SELECTION);
         case SHADOWS -> this.applyToSetting.isSelected(SHADOWS_SELECTION);
         case GLOWING -> this.applyToSetting.isSelected(GLOWING_SELECTION);
         case SMOKE -> this.applyToSetting.isSelected(SMOKE_SELECTION);
         case VIGNETTE -> this.applyToSetting.isSelected(VIGNETTE_SELECTION);
         case HOLOGRAMS -> this.applyToSetting.isSelected(HOLOGRAMS_SELECTION);
         case GRASS -> this.applyToSetting.isSelected(GRASS_SELECTION);
         case HEALTH -> this.applyToSetting.isSelected(HEALTH_SELECTION);
         case BAD_EFFECTS -> this.applyToSetting.isSelected(BAD_EFFECTS_SELECTION);
         case UNDERWATER_BLUR -> this.applyToSetting.isSelected(UNDERWATER_BLUR_SELECTION);
         case DYNAMIC_FOV -> this.applyToSetting.isSelected(DYNAMIC_FOV_SELECTION);
         case POWDER_SNOW -> this.applyToSetting.isSelected(POWDER_SNOW_SELECTION);
      };
      if (selected) {
         event.setCancelled(true);
      }
   }

   private void updateCachedSelections() {
      hideMaps = this.applyToSetting.isSelected(MAPS_SELECTION);
      hideFluidFog = this.applyToSetting.isSelected(FLUID_FOG_SELECTION);
   }
}
