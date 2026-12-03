package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.level.block.Block;

public class NoInteractModule extends Module {
   private static final String MODULE_NAME = new String("NoInteract");
   private final BooleanSetting allBlocksSetting;
   private final MultiToggleSetting blocksSetting;
   private final EventListener<InteractionCheckEvent> interactionListener;
   private static final String MODULE_DESCRIPTION = new String("Запрещает взаимодействие с выбранными блоками и стойками для брони");
   private static final String ALL_BLOCKS_LABEL = new String("Все блоки");
   private static final String BLOCKS_LABEL = new String("Блоки");
   private static final String CHEST_OPTION = new String("Сундуки");
   private static final String ENDER_CHEST_OPTION = new String("Эндер-сундуки");
   private static final String BARREL_OPTION = new String("Бочки");
   private static final String SHULKER_BOX_OPTION = new String("Шалкеры");
   private static final String FURNACE_OPTION = new String("Печи");
   private static final String CRAFTING_TABLE_OPTION = new String("Верстаки");
   private static final String ANVIL_OPTION = new String("Наковальни");
   private static final String HOPPER_OPTION = new String("Воронки");
   private static final String DISPENSER_OPTION = new String("Раздатчики");
   private static final String DROPPER_OPTION = new String("Выбрасыватели");
   private static final String BREWING_STAND_OPTION = new String("Варочные стойки");
   private static final String ENCHANTING_TABLE_OPTION = new String("Столы зачарований");
   private static final String BEACON_OPTION = new String("Маяки");
   private static final String JUKEBOX_OPTION = new String("Проигрыватели");
   private static final String NOTE_BLOCK_OPTION = new String("Нотные блоки");
   private static final String DOOR_OPTION = new String("Двери");
   private static final String TRAPDOOR_OPTION = new String("Люки");
   private static final String FENCE_GATE_OPTION = new String("Калитки");
   private static final String FENCE_OPTION = new String("Заборы");
   private static final String BUTTON_OPTION = new String("Кнопки");
   private static final String LEVER_OPTION = new String("Рычаги");
   private static final String BED_OPTION = new String("Кровати");
   private static final String RESPAWN_ANCHOR_OPTION = new String("Точки возрождения");
   private static final String LECTERN_OPTION = new String("Кафедры");
   private static final String GRINDSTONE_OPTION = new String("Точила");
   private static final String STONECUTTER_OPTION = new String("Камнерезы");
   private static final String SMITHING_TABLE_OPTION = new String("Кузнечные столы");
   private static final String CARTOGRAPHY_TABLE_OPTION = new String("Столы картографа");
   private static final String LOOM_OPTION = new String("Ткацкие станки");
   private static final String COMPOSTER_OPTION = new String("Компостеры");
   private static final String CAKE_OPTION = new String("Торты");
   private static final String BELL_OPTION = new String("Колокола");
   private static final String DECORATED_POT_OPTION = new String("Декорированные горшки");
   private static final String CRAFTER_OPTION = new String("Сборщики");
   private static final String ARMOR_STAND_OPTION = new String("Стойки для брони");
   private static final String CHEST_SELECTION = new String("Сундуки");
   private static final String ENDER_CHEST_SELECTION = new String("Эндер-сундуки");
   private static final String BARREL_SELECTION = new String("Бочки");
   private static final String SHULKER_BOX_SELECTION = new String("Шалкеры");
   private static final String FURNACE_SELECTION = new String("Печи");
   private static final String CRAFTING_TABLE_SELECTION = new String("Верстаки");
   private static final String ANVIL_SELECTION = new String("Наковальни");
   private static final String HOPPER_SELECTION = new String("Воронки");
   private static final String DISPENSER_SELECTION = new String("Раздатчики");
   private static final String DROPPER_SELECTION = new String("Выбрасыватели");
   private static final String BREWING_STAND_SELECTION = new String("Варочные стойки");
   private static final String ENCHANTING_TABLE_SELECTION = new String("Столы зачарований");
   private static final String BEACON_SELECTION = new String("Маяки");
   private static final String JUKEBOX_SELECTION = new String("Проигрыватели");
   private static final String NOTE_BLOCK_SELECTION = new String("Нотные блоки");
   private static final String DOOR_SELECTION = new String("Двери");
   private static final String TRAPDOOR_SELECTION = new String("Люки");
   private static final String FENCE_GATE_SELECTION = new String("Калитки");
   private static final String FENCE_SELECTION = new String("Заборы");
   private static final String BUTTON_SELECTION = new String("Кнопки");
   private static final String LEVER_SELECTION = new String("Рычаги");
   private static final String BED_SELECTION = new String("Кровати");
   private static final String RESPAWN_ANCHOR_SELECTION = new String("Точки возрождения");
   private static final String LECTERN_SELECTION = new String("Кафедры");
   private static final String GRINDSTONE_SELECTION = new String("Точила");
   private static final String STONECUTTER_SELECTION = new String("Камнерезы");
   private static final String SMITHING_TABLE_SELECTION = new String("Кузнечные столы");
   private static final String CARTOGRAPHY_TABLE_SELECTION = new String("Столы картографа");
   private static final String LOOM_SELECTION = new String("Ткацкие станки");
   private static final String COMPOSTER_SELECTION = new String("Компостеры");
   private static final String CAKE_SELECTION = new String("Торты");
   private static final String BELL_SELECTION = new String("Колокола");
   private static final String DECORATED_POT_SELECTION = new String("Декорированные горшки");
   private static final String CRAFTER_SELECTION = new String("Сборщики");
   private static final String ARMOR_STAND_SELECTION = new String("Стойки для брони");
   public static final NoInteractModule INSTANCE = new NoInteractModule();

   public boolean shouldBlockInteraction(Block block) {
      return this.isTargetBlocked(InteractionCheckEvent.TargetType.fromBlock(block));
   }

   private boolean isTargetBlocked(InteractionCheckEvent.TargetType targetType) {
      if (!this.isEnabled() || targetType == null) {
         return false;
      } else if (this.allBlocksSetting.getValue()) {
         return true;
      } else {
         return switch (targetType) {
            case CHEST -> this.blocksSetting.isSelected(CHEST_SELECTION);
            case ENDER_CHEST -> this.blocksSetting.isSelected(ENDER_CHEST_SELECTION);
            case BARREL -> this.blocksSetting.isSelected(BARREL_SELECTION);
            case SHULKER_BOX -> this.blocksSetting.isSelected(SHULKER_BOX_SELECTION);
            case FURNACE -> this.blocksSetting.isSelected(FURNACE_SELECTION);
            case CRAFTING_TABLE -> this.blocksSetting.isSelected(CRAFTING_TABLE_SELECTION);
            case ANVIL -> this.blocksSetting.isSelected(ANVIL_SELECTION);
            case HOPPER -> this.blocksSetting.isSelected(HOPPER_SELECTION);
            case DISPENSER -> this.blocksSetting.isSelected(DISPENSER_SELECTION);
            case DROPPER -> this.blocksSetting.isSelected(DROPPER_SELECTION);
            case BREWING_STAND -> this.blocksSetting.isSelected(BREWING_STAND_SELECTION);
            case ENCHANTING_TABLE -> this.blocksSetting.isSelected(ENCHANTING_TABLE_SELECTION);
            case BEACON -> this.blocksSetting.isSelected(BEACON_SELECTION);
            case JUKEBOX -> this.blocksSetting.isSelected(JUKEBOX_SELECTION);
            case NOTE_BLOCK -> this.blocksSetting.isSelected(NOTE_BLOCK_SELECTION);
            case DOOR -> this.blocksSetting.isSelected(DOOR_SELECTION);
            case TRAPDOOR -> this.blocksSetting.isSelected(TRAPDOOR_SELECTION);
            case FENCE_GATE -> this.blocksSetting.isSelected(FENCE_GATE_SELECTION);
            case FENCE -> this.blocksSetting.isSelected(FENCE_SELECTION);
            case BUTTON -> this.blocksSetting.isSelected(BUTTON_SELECTION);
            case LEVER -> this.blocksSetting.isSelected(LEVER_SELECTION);
            case BED -> this.blocksSetting.isSelected(BED_SELECTION);
            case RESPAWN_ANCHOR -> this.blocksSetting.isSelected(RESPAWN_ANCHOR_SELECTION);
            case LECTERN -> this.blocksSetting.isSelected(LECTERN_SELECTION);
            case GRINDSTONE -> this.blocksSetting.isSelected(GRINDSTONE_SELECTION);
            case STONECUTTER -> this.blocksSetting.isSelected(STONECUTTER_SELECTION);
            case SMITHING_TABLE -> this.blocksSetting.isSelected(SMITHING_TABLE_SELECTION);
            case CARTOGRAPHY_TABLE -> this.blocksSetting.isSelected(CARTOGRAPHY_TABLE_SELECTION);
            case LOOM -> this.blocksSetting.isSelected(LOOM_SELECTION);
            case COMPOSTER -> this.blocksSetting.isSelected(COMPOSTER_SELECTION);
            case CAKE -> this.blocksSetting.isSelected(CAKE_SELECTION);
            case BELL -> this.blocksSetting.isSelected(BELL_SELECTION);
            case DECORATED_POT -> this.blocksSetting.isSelected(DECORATED_POT_SELECTION);
            case CRAFTER -> this.blocksSetting.isSelected(CRAFTER_SELECTION);
            case ARMOR_STAND -> this.blocksSetting.isSelected(ARMOR_STAND_SELECTION);
         };
      }
   }

   public NoInteractModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.allBlocksSetting = new BooleanSetting(ALL_BLOCKS_LABEL, true);
      this.blocksSetting = new MultiToggleSetting(
         BLOCKS_LABEL,
         new SettingOption(CHEST_OPTION, true),
         new SettingOption(ENDER_CHEST_OPTION, true),
         new SettingOption(BARREL_OPTION, true),
         new SettingOption(SHULKER_BOX_OPTION, true),
         new SettingOption(FURNACE_OPTION, true),
         new SettingOption(CRAFTING_TABLE_OPTION, true),
         new SettingOption(ANVIL_OPTION, true),
         new SettingOption(HOPPER_OPTION, true),
         new SettingOption(DISPENSER_OPTION, true),
         new SettingOption(DROPPER_OPTION, true),
         new SettingOption(BREWING_STAND_OPTION, true),
         new SettingOption(ENCHANTING_TABLE_OPTION, true),
         new SettingOption(BEACON_OPTION, true),
         new SettingOption(JUKEBOX_OPTION, true),
         new SettingOption(NOTE_BLOCK_OPTION, true),
         new SettingOption(DOOR_OPTION, true),
         new SettingOption(TRAPDOOR_OPTION, true),
         new SettingOption(FENCE_GATE_OPTION, true),
         new SettingOption(FENCE_OPTION, true),
         new SettingOption(BUTTON_OPTION, true),
         new SettingOption(LEVER_OPTION, true),
         new SettingOption(BED_OPTION, true),
         new SettingOption(RESPAWN_ANCHOR_OPTION, true),
         new SettingOption(LECTERN_OPTION, true),
         new SettingOption(GRINDSTONE_OPTION, true),
         new SettingOption(STONECUTTER_OPTION, true),
         new SettingOption(SMITHING_TABLE_OPTION, true),
         new SettingOption(CARTOGRAPHY_TABLE_OPTION, true),
         new SettingOption(LOOM_OPTION, true),
         new SettingOption(COMPOSTER_OPTION, true),
         new SettingOption(CAKE_OPTION, true),
         new SettingOption(BELL_OPTION, true),
         new SettingOption(DECORATED_POT_OPTION, true),
         new SettingOption(CRAFTER_OPTION, true),
         new SettingOption(ARMOR_STAND_OPTION, true)
      );
      this.interactionListener = var1 -> {
         if (this.isTargetBlocked(var1.getTargetType())) {
            var1.setCancelled(true);
         }
      };
      this.blocksSetting.setVisibility(() -> !this.allBlocksSetting.getValue());
      this.addSettings(new Setting[]{this.allBlocksSetting, this.blocksSetting});
   }
}
