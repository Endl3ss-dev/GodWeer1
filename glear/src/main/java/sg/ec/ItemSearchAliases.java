package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ItemSearchAliases {
   private static final String DIRT_QUERY = new String("земля");
   private static final String DIRT_PATH = new String("dirt");
   private static final String GRASS_BLOCK_QUERY = new String("трава");
   private static final String GRASS_BLOCK_PATH = new String("grass_block");
   private static final String STONE_QUERY = new String("камень");
   private static final String STONE_PATH = new String("stone");
   private static final String COBBLESTONE_QUERY = new String("булыжник");
   private static final String COBBLESTONE_PATH = new String("cobblestone");
   private static final String SMOOTH_STONE_QUERY = new String("гладкий камень");
   private static final String SMOOTH_STONE_PATH = new String("smooth_stone");
   private static final String ANDESITE_QUERY = new String("андезит");
   private static final String ANDESITE_PATH = new String("andesite");
   private static final String DIORITE_QUERY = new String("диорит");
   private static final String DIORITE_PATH = new String("diorite");
   private static final String GRANITE_QUERY = new String("гранит");
   private static final String GRANITE_PATH = new String("granite");
   private static final String SAND_QUERY = new String("песок");
   private static final String SAND_PATH = new String("sand");
   private static final String RED_SAND_QUERY = new String("красный песок");
   private static final String RED_SAND_PATH = new String("red_sand");
   private static final String GRAVEL_QUERY = new String("гравий");
   private static final String GRAVEL_PATH = new String("gravel");
   private static final String CLAY_QUERY = new String("глина");
   private static final String CLAY_PATH = new String("clay");
   private static final String OBSIDIAN_QUERY = new String("обсидиан");
   private static final String OBSIDIAN_PATH = new String("obsidian");
   private static final String CRYING_OBSIDIAN_QUERY = new String("плачущий обсидиан");
   private static final String CRYING_OBSIDIAN_PATH = new String("crying_obsidian");
   private static final String BEDROCK_QUERY = new String("бедрок");
   private static final String BEDROCK_PATH = new String("bedrock");
   private static final String LAVA_QUERY = new String("лава");
   private static final String LAVA_PATH = new String("lava");
   private static final String WATER_QUERY = new String("вода");
   private static final String WATER_PATH = new String("water");
   private static final String ICE_QUERY = new String("лёд");
   private static final String ICE_PATH = new String("ice");
   private static final String ICE_QUERY_2 = new String("лед");
   private static final String ICE_PATH_2 = new String("ice");
   private static final String SNOW_QUERY = new String("снег");
   private static final String SNOW_PATH = new String("snow");
   private static final String OAK_LOG_QUERY = new String("дуб");
   private static final String OAK_LOG_PATH = new String("oak_log");
   private static final String OAK_PLANKS_QUERY = new String("доски дуба");
   private static final String OAK_PLANKS_PATH = new String("oak_planks");
   private static final String BIRCH_LOG_QUERY = new String("берёза");
   private static final String BIRCH_LOG_PATH = new String("birch_log");
   private static final String BIRCH_LOG_QUERY_2 = new String("береза");
   private static final String BIRCH_LOG_PATH_2 = new String("birch_log");
   private static final String SPRUCE_LOG_QUERY = new String("ель");
   private static final String SPRUCE_LOG_PATH = new String("spruce_log");
   private static final String DARK_OAK_LOG_QUERY = new String("тёмный дуб");
   private static final String DARK_OAK_LOG_PATH = new String("dark_oak_log");
   private static final String DARK_OAK_LOG_QUERY_2 = new String("темный дуб");
   private static final String DARK_OAK_LOG_PATH_2 = new String("dark_oak_log");
   private static final String JUNGLE_LOG_QUERY = new String("джунгли");
   private static final String JUNGLE_LOG_PATH = new String("jungle_log");
   private static final String ACACIA_LOG_QUERY = new String("акация");
   private static final String ACACIA_LOG_PATH = new String("acacia_log");
   private static final String MANGROVE_LOG_QUERY = new String("мангровое дерево");
   private static final String MANGROVE_LOG_PATH = new String("mangrove_log");
   private static final String CHERRY_LOG_QUERY = new String("вишня");
   private static final String CHERRY_LOG_PATH = new String("cherry_log");
   private static final String BAMBOO_QUERY = new String("бамбук");
   private static final String BAMBOO_PATH = new String("bamboo");
   private static final String DIAMOND_QUERY = new String("алмаз");
   private static final String DIAMOND_PATH = new String("diamond");
   private static final String DIAMOND_ORE_QUERY = new String("алмазная руда");
   private static final String DIAMOND_ORE_PATH = new String("diamond_ore");
   private static final String DIAMOND_BLOCK_QUERY = new String("алмазный блок");
   private static final String DIAMOND_BLOCK_PATH = new String("diamond_block");
   private static final String GOLD_INGOT_QUERY = new String("золото");
   private static final String GOLD_INGOT_PATH = new String("gold_ingot");
   private static final String GOLD_INGOT_QUERY_2 = new String("золотой слиток");
   private static final String GOLD_INGOT_PATH_2 = new String("gold_ingot");
   private static final String GOLD_ORE_QUERY = new String("золотая руда");
   private static final String GOLD_ORE_PATH = new String("gold_ore");
   private static final String GOLD_BLOCK_QUERY = new String("золотой блок");
   private static final String GOLD_BLOCK_PATH = new String("gold_block");
   private static final String GOLDEN_APPLE_QUERY = new String("золотое яблоко");
   private static final String GOLDEN_APPLE_PATH = new String("golden_apple");
   private static final String GOLDEN_CARROT_QUERY = new String("золотая морковь");
   private static final String GOLDEN_CARROT_PATH = new String("golden_carrot");
   private static final String IRON_INGOT_QUERY = new String("железо");
   private static final String IRON_INGOT_PATH = new String("iron_ingot");
   private static final String IRON_INGOT_QUERY_2 = new String("железный слиток");
   private static final String IRON_INGOT_PATH_2 = new String("iron_ingot");
   private static final String IRON_ORE_QUERY = new String("железная руда");
   private static final String IRON_ORE_PATH = new String("iron_ore");
   private static final String IRON_BLOCK_QUERY = new String("железный блок");
   private static final String IRON_BLOCK_PATH = new String("iron_block");
   private static final String COPPER_INGOT_QUERY = new String("медь");
   private static final String COPPER_INGOT_PATH = new String("copper_ingot");
   private static final String COPPER_INGOT_QUERY_2 = new String("медный слиток");
   private static final String COPPER_INGOT_PATH_2 = new String("copper_ingot");
   private static final String COAL_QUERY = new String("уголь");
   private static final String COAL_PATH = new String("coal");
   private static final String COAL_ORE_QUERY = new String("угольная руда");
   private static final String COAL_ORE_PATH = new String("coal_ore");
   private static final String CHARCOAL_QUERY = new String("древесный уголь");
   private static final String CHARCOAL_PATH = new String("charcoal");
   private static final String EMERALD_QUERY = new String("изумруд");
   private static final String EMERALD_PATH = new String("emerald");
   private static final String EMERALD_ORE_QUERY = new String("изумрудная руда");
   private static final String EMERALD_ORE_PATH = new String("emerald_ore");
   private static final String EMERALD_BLOCK_QUERY = new String("изумрудный блок");
   private static final String EMERALD_BLOCK_PATH = new String("emerald_block");
   private static final String LAPIS_LAZULI_QUERY = new String("лазурит");
   private static final String LAPIS_LAZULI_PATH = new String("lapis_lazuli");
   private static final String LAPIS_ORE_QUERY = new String("лазуритовая руда");
   private static final String LAPIS_ORE_PATH = new String("lapis_ore");
   private static final String REDSTONE_QUERY = new String("редстоун");
   private static final String REDSTONE_PATH = new String("redstone");
   private static final String REDSTONE_QUERY_2 = new String("редстоуновая пыль");
   private static final String REDSTONE_PATH_2 = new String("redstone");
   private static final String REDSTONE_BLOCK_QUERY = new String("редстоуновый блок");
   private static final String REDSTONE_BLOCK_PATH = new String("redstone_block");
   private static final String NETHERITE_INGOT_QUERY = new String("незерит");
   private static final String NETHERITE_INGOT_PATH = new String("netherite_ingot");
   private static final String NETHERITE_INGOT_QUERY_2 = new String("незеритовый слиток");
   private static final String NETHERITE_INGOT_PATH_2 = new String("netherite_ingot");
   private static final String ANCIENT_DEBRIS_QUERY = new String("незеритовые обломки");
   private static final String ANCIENT_DEBRIS_PATH = new String("ancient_debris");
   private static final String QUARTZ_QUERY = new String("кварц");
   private static final String QUARTZ_PATH = new String("quartz");
   private static final String GLOWSTONE_QUERY = new String("светокамень");
   private static final String GLOWSTONE_PATH = new String("glowstone");
   private static final String GLOWSTONE_DUST_QUERY = new String("светящаяся пыль");
   private static final String GLOWSTONE_DUST_PATH = new String("glowstone_dust");
   private static final String ENDER_PEARL_QUERY = new String("эндер жемчуг");
   private static final String ENDER_PEARL_PATH = new String("ender_pearl");
   private static final String ENDER_PEARL_QUERY_2 = new String("жемчуг эндера");
   private static final String ENDER_PEARL_PATH_2 = new String("ender_pearl");
   private static final String ENDER_PEARL_QUERY_3 = new String("жемчуг");
   private static final String ENDER_PEARL_PATH_3 = new String("ender_pearl");
   private static final String ENDER_EYE_QUERY = new String("око эндера");
   private static final String ENDER_EYE_PATH = new String("ender_eye");
   private static final String ENDER_CHEST_QUERY = new String("эндер сундук");
   private static final String ENDER_CHEST_PATH = new String("ender_chest");
   private static final String CHEST_QUERY = new String("сундук");
   private static final String CHEST_PATH = new String("chest");
   private static final String TRAPPED_CHEST_QUERY = new String("ловушечный сундук");
   private static final String TRAPPED_CHEST_PATH = new String("trapped_chest");
   private static final String BARREL_QUERY = new String("бочка");
   private static final String BARREL_PATH = new String("barrel");
   private static final String SHULKER_BOX_QUERY = new String("шалкер");
   private static final String SHULKER_BOX_PATH = new String("shulker_box");
   private static final String SHULKER_BOX_QUERY_2 = new String("шалкеровый ящик");
   private static final String SHULKER_BOX_PATH_2 = new String("shulker_box");
   private static final String CHEST_QUERY_2 = new String("ящик");
   private static final String CHEST_PATH_2 = new String("chest");
   private static final String FURNACE_QUERY = new String("печь");
   private static final String FURNACE_PATH = new String("furnace");
   private static final String BLAST_FURNACE_QUERY = new String("плавильная печь");
   private static final String BLAST_FURNACE_PATH = new String("blast_furnace");
   private static final String SMOKER_QUERY = new String("коптильня");
   private static final String SMOKER_PATH = new String("smoker");
   private static final String CRAFTING_TABLE_QUERY = new String("верстак");
   private static final String CRAFTING_TABLE_PATH = new String("crafting_table");
   private static final String ENCHANTING_TABLE_QUERY = new String("стол для зачарований");
   private static final String ENCHANTING_TABLE_PATH = new String("enchanting_table");
   private static final String ANVIL_QUERY = new String("наковальня");
   private static final String ANVIL_PATH = new String("anvil");
   private static final String GRINDSTONE_QUERY = new String("точильный станок");
   private static final String GRINDSTONE_PATH = new String("grindstone");
   private static final String STONECUTTER_QUERY = new String("каменный станок");
   private static final String STONECUTTER_PATH = new String("stonecutter");
   private static final String WHITE_BED_QUERY = new String("кровать");
   private static final String WHITE_BED_PATH = new String("white_bed");
   private static final String TORCH_QUERY = new String("факел");
   private static final String TORCH_PATH = new String("torch");
   private static final String LANTERN_QUERY = new String("фонарь");
   private static final String LANTERN_PATH = new String("lantern");
   private static final String LADDER_QUERY = new String("лестница");
   private static final String LADDER_PATH = new String("ladder");
   private static final String GLASS_QUERY = new String("стекло");
   private static final String GLASS_PATH = new String("glass");
   private static final String GLASS_PANE_QUERY = new String("стеклянная панель");
   private static final String GLASS_PANE_PATH = new String("glass_pane");
   private static final String BRICK_QUERY = new String("кирпич");
   private static final String BRICK_PATH = new String("brick");
   private static final String BRICKS_QUERY = new String("кирпичи");
   private static final String BRICKS_PATH = new String("bricks");
   private static final String BOOK_QUERY = new String("книга");
   private static final String BOOK_PATH = new String("book");
   private static final String BOOKSHELF_QUERY = new String("книжная полка");
   private static final String BOOKSHELF_PATH = new String("bookshelf");
   private static final String PAPER_QUERY = new String("бумага");
   private static final String PAPER_PATH = new String("paper");
   private static final String STICK_QUERY = new String("палка");
   private static final String STICK_PATH = new String("stick");
   private static final String SWORD_QUERY = new String("меч");
   private static final String SWORD_PATH = new String("sword");
   private static final String PICKAXE_QUERY = new String("кирка");
   private static final String PICKAXE_PATH = new String("pickaxe");
   private static final String AXE_QUERY = new String("топор");
   private static final String AXE_PATH = new String("axe");
   private static final String SHOVEL_QUERY = new String("лопата");
   private static final String SHOVEL_PATH = new String("shovel");
   private static final String HOE_QUERY = new String("мотыга");
   private static final String HOE_PATH = new String("hoe");
   private static final String BOW_QUERY = new String("лук");
   private static final String BOW_PATH = new String("bow");
   private static final String CROSSBOW_QUERY = new String("арбалет");
   private static final String CROSSBOW_PATH = new String("crossbow");
   private static final String ARROW_QUERY = new String("стрела");
   private static final String ARROW_PATH = new String("arrow");
   private static final String TRIDENT_QUERY = new String("трезубец");
   private static final String TRIDENT_PATH = new String("trident");
   private static final String SHIELD_QUERY = new String("щит");
   private static final String SHIELD_PATH = new String("shield");
   private static final String IRON_HELMET_QUERY = new String("шлем");
   private static final String IRON_HELMET_PATH = new String("iron_helmet");
   private static final String IRON_CHESTPLATE_QUERY = new String("нагрудник");
   private static final String IRON_CHESTPLATE_PATH = new String("iron_chestplate");
   private static final String IRON_LEGGINGS_QUERY = new String("поножи");
   private static final String IRON_LEGGINGS_PATH = new String("iron_leggings");
   private static final String IRON_BOOTS_QUERY = new String("ботинки");
   private static final String IRON_BOOTS_PATH = new String("iron_boots");
   private static final String ELYTRA_QUERY = new String("элитры");
   private static final String ELYTRA_PATH = new String("elytra");
   private static final String TOTEM_OF_UNDYING_QUERY = new String("тотем");
   private static final String TOTEM_OF_UNDYING_PATH = new String("totem_of_undying");
   private static final String COMPASS_QUERY = new String("компас");
   private static final String COMPASS_PATH = new String("compass");
   private static final String CLOCK_QUERY = new String("часы");
   private static final String CLOCK_PATH = new String("clock");
   private static final String MAP_QUERY = new String("карта");
   private static final String MAP_PATH = new String("map");
   private static final String BUCKET_QUERY = new String("ведро");
   private static final String BUCKET_PATH = new String("bucket");
   private static final String WATER_BUCKET_QUERY = new String("ведро воды");
   private static final String WATER_BUCKET_PATH = new String("water_bucket");
   private static final String LAVA_BUCKET_QUERY = new String("ведро лавы");
   private static final String LAVA_BUCKET_PATH = new String("lava_bucket");
   private static final String BREAD_QUERY = new String("хлеб");
   private static final String BREAD_PATH = new String("bread");
   private static final String APPLE_QUERY = new String("яблоко");
   private static final String APPLE_PATH = new String("apple");
   private static final String CARROT_QUERY = new String("морковь");
   private static final String CARROT_PATH = new String("carrot");
   private static final String POTATO_QUERY = new String("картофель");
   private static final String POTATO_PATH = new String("potato");
   private static final String BAKED_POTATO_QUERY = new String("запечённый картофель");
   private static final String BAKED_POTATO_PATH = new String("baked_potato");
   private static final String PUMPKIN_QUERY = new String("тыква");
   private static final String PUMPKIN_PATH = new String("pumpkin");
   private static final String MELON_SLICE_QUERY = new String("арбуз");
   private static final String MELON_SLICE_PATH = new String("melon_slice");
   private static final String SUGAR_QUERY = new String("сахар");
   private static final String SUGAR_PATH = new String("sugar");
   private static final String CAKE_QUERY = new String("торт");
   private static final String CAKE_PATH = new String("cake");
   private static final String COOKED_BEEF_QUERY = new String("стейк");
   private static final String COOKED_BEEF_PATH = new String("cooked_beef");
   private static final String COOKED_CHICKEN_QUERY = new String("курица");
   private static final String COOKED_CHICKEN_PATH = new String("cooked_chicken");
   private static final String COOKED_PORKCHOP_QUERY = new String("свинина");
   private static final String COOKED_PORKCHOP_PATH = new String("cooked_porkchop");
   private static final String COD_QUERY = new String("рыба");
   private static final String COD_PATH = new String("cod");
   private static final String POTION_QUERY = new String("зелье");
   private static final String POTION_PATH = new String("potion");
   private static final String SLIME_BALL_QUERY = new String("слизь");
   private static final String SLIME_BALL_PATH = new String("slime_ball");
   private static final String GUNPOWDER_QUERY = new String("порох");
   private static final String GUNPOWDER_PATH = new String("gunpowder");
   private static final String BONE_QUERY = new String("кость");
   private static final String BONE_PATH = new String("bone");
   private static final String FEATHER_QUERY = new String("перо");
   private static final String FEATHER_PATH = new String("feather");
   private static final String WHITE_WOOL_QUERY = new String("шерсть");
   private static final String WHITE_WOOL_PATH = new String("white_wool");
   private static final String ROTTEN_FLESH_QUERY = new String("гнилая плоть");
   private static final String ROTTEN_FLESH_PATH = new String("rotten_flesh");
   private static final String COBWEB_QUERY = new String("паутина");
   private static final String COBWEB_PATH = new String("cobweb");
   private static final String TNT_QUERY = new String("динамит");
   private static final String TNT_PATH = new String("tnt");
   private static final String TNT_QUERY_2 = new String("тнт");
   private static final String TNT_PATH_2 = new String("tnt");
   private static final String MINECART_QUERY = new String("вагонетка");
   private static final String MINECART_PATH = new String("minecart");
   private static final String RAIL_QUERY = new String("рельсы");
   private static final String RAIL_PATH = new String("rail");
   private static final String PISTON_QUERY = new String("поршень");
   private static final String PISTON_PATH = new String("piston");
   private static final String EGG_QUERY = new String("яйцо");
   private static final String EGG_PATH = new String("egg");
   private static final String DRAGON_EGG_QUERY = new String("дракониное яйцо");
   private static final String DRAGON_EGG_PATH = new String("dragon_egg");
   private static final String PLAYER_HEAD_QUERY = new String("голова");
   private static final String PLAYER_HEAD_PATH = new String("player_head");
   private static final String SKELETON_SKULL_QUERY = new String("череп");
   private static final String SKELETON_SKULL_PATH = new String("skeleton_skull");
   private static final String HEART_OF_THE_SEA_QUERY = new String("сердце моря");
   private static final String HEART_OF_THE_SEA_PATH = new String("heart_of_the_sea");
   private static final String NETHER_STAR_QUERY = new String("звезда нижнего мира");
   private static final String NETHER_STAR_PATH = new String("nether_star");
   private static final String NETHER_BRICK_QUERY = new String("адский кирпич");
   private static final String NETHER_BRICK_PATH = new String("nether_brick");
   private static final String NETHERRACK_QUERY = new String("адский камень");
   private static final String NETHERRACK_PATH = new String("netherrack");
   private static final String SOUL_SAND_QUERY = new String("душа песок");
   private static final String SOUL_SAND_PATH = new String("soul_sand");
   private static final String END_STONE_QUERY = new String("эндер камень");
   private static final String END_STONE_PATH = new String("end_stone");
   private static final String PURPUR_BLOCK_QUERY = new String("пурпурный блок");
   private static final String PURPUR_BLOCK_PATH = new String("purpur_block");
   private static final String SEA_LANTERN_QUERY = new String("морской фонарь");
   private static final String SEA_LANTERN_PATH = new String("sea_lantern");
   private static final String BEACON_QUERY = new String("маяк");
   private static final String BEACON_PATH = new String("beacon");
   private static final String DANDELION_QUERY = new String("одуванчик");
   private static final String DANDELION_PATH = new String("dandelion");
   private static final String POPPY_QUERY = new String("роза");
   private static final String POPPY_PATH = new String("poppy");
   private static final String CACTUS_QUERY = new String("кактус");
   private static final String CACTUS_PATH = new String("cactus");
   private static final String RED_MUSHROOM_QUERY = new String("красный гриб");
   private static final String RED_MUSHROOM_PATH = new String("red_mushroom");
   private static final String BROWN_MUSHROOM_QUERY = new String("коричневый гриб");
   private static final String BROWN_MUSHROOM_PATH = new String("brown_mushroom");
   private static final String OAK_SAPLING_QUERY = new String("саженец");
   private static final String OAK_SAPLING_PATH = new String("oak_sapling");
   private static final String WHEAT_SEEDS_QUERY = new String("семена");
   private static final String WHEAT_SEEDS_PATH = new String("wheat_seeds");
   private static final String WHEAT_QUERY = new String("пшеница");
   private static final String WHEAT_PATH = new String("wheat");
   private static final String BONE_MEAL_QUERY = new String("костная мука");
   private static final String BONE_MEAL_PATH = new String("bone_meal");
   private static final String HAY_BLOCK_QUERY = new String("сено");
   private static final String HAY_BLOCK_PATH = new String("hay_block");
   private static final String PUMPKIN_PIE_QUERY = new String("тыквенный пирог");
   private static final String PUMPKIN_PIE_PATH = new String("pumpkin_pie");
   private static final String MILK_BUCKET_QUERY = new String("молоко");
   private static final String MILK_BUCKET_PATH = new String("milk_bucket");
   private static final String SNOWBALL_QUERY = new String("снежок");
   private static final String SNOWBALL_PATH = new String("snowball");
   private static final String OAK_BOAT_QUERY = new String("лодка");
   private static final String OAK_BOAT_PATH = new String("oak_boat");
   private static final String SADDLE_QUERY = new String("седло");
   private static final String SADDLE_PATH = new String("saddle");
   private static final String LEAD_QUERY = new String("поводок");
   private static final String LEAD_PATH = new String("lead");
   private static final String ITEM_FRAME_QUERY = new String("рамка");
   private static final String ITEM_FRAME_PATH = new String("item_frame");
   private static final String PAINTING_QUERY = new String("картина");
   private static final String PAINTING_PATH = new String("painting");
   private static final String FLINT_AND_STEEL_QUERY = new String("огниво");
   private static final String FLINT_AND_STEEL_PATH = new String("flint_and_steel");
   private static final String FLINT_QUERY = new String("кремень");
   private static final String FLINT_PATH = new String("flint");
   private static final String GLASS_BOTTLE_QUERY = new String("стеклянная бутылка");
   private static final String GLASS_BOTTLE_PATH = new String("glass_bottle");
   private static final String STRING_QUERY = new String("нить");
   private static final String STRING_PATH = new String("string");
   private static final String LOOM_QUERY = new String("ткацкий станок");
   private static final String LOOM_PATH = new String("loom");
   private static final String[][] ALIASES = new String[][]{
      {DIRT_QUERY, DIRT_PATH},
      {GRASS_BLOCK_QUERY, GRASS_BLOCK_PATH},
      {STONE_QUERY, STONE_PATH},
      {COBBLESTONE_QUERY, COBBLESTONE_PATH},
      {SMOOTH_STONE_QUERY, SMOOTH_STONE_PATH},
      {ANDESITE_QUERY, ANDESITE_PATH},
      {DIORITE_QUERY, DIORITE_PATH},
      {GRANITE_QUERY, GRANITE_PATH},
      {SAND_QUERY, SAND_PATH},
      {RED_SAND_QUERY, RED_SAND_PATH},
      {GRAVEL_QUERY, GRAVEL_PATH},
      {CLAY_QUERY, CLAY_PATH},
      {OBSIDIAN_QUERY, OBSIDIAN_PATH},
      {CRYING_OBSIDIAN_QUERY, CRYING_OBSIDIAN_PATH},
      {BEDROCK_QUERY, BEDROCK_PATH},
      {LAVA_QUERY, LAVA_PATH},
      {WATER_QUERY, WATER_PATH},
      {ICE_QUERY, ICE_PATH},
      {ICE_QUERY_2, ICE_PATH_2},
      {SNOW_QUERY, SNOW_PATH},
      {OAK_LOG_QUERY, OAK_LOG_PATH},
      {OAK_PLANKS_QUERY, OAK_PLANKS_PATH},
      {BIRCH_LOG_QUERY, BIRCH_LOG_PATH},
      {BIRCH_LOG_QUERY_2, BIRCH_LOG_PATH_2},
      {SPRUCE_LOG_QUERY, SPRUCE_LOG_PATH},
      {DARK_OAK_LOG_QUERY, DARK_OAK_LOG_PATH},
      {DARK_OAK_LOG_QUERY_2, DARK_OAK_LOG_PATH_2},
      {JUNGLE_LOG_QUERY, JUNGLE_LOG_PATH},
      {ACACIA_LOG_QUERY, ACACIA_LOG_PATH},
      {MANGROVE_LOG_QUERY, MANGROVE_LOG_PATH},
      {CHERRY_LOG_QUERY, CHERRY_LOG_PATH},
      {BAMBOO_QUERY, BAMBOO_PATH},
      {DIAMOND_QUERY, DIAMOND_PATH},
      {DIAMOND_ORE_QUERY, DIAMOND_ORE_PATH},
      {DIAMOND_BLOCK_QUERY, DIAMOND_BLOCK_PATH},
      {GOLD_INGOT_QUERY, GOLD_INGOT_PATH},
      {GOLD_INGOT_QUERY_2, GOLD_INGOT_PATH_2},
      {GOLD_ORE_QUERY, GOLD_ORE_PATH},
      {GOLD_BLOCK_QUERY, GOLD_BLOCK_PATH},
      {GOLDEN_APPLE_QUERY, GOLDEN_APPLE_PATH},
      {GOLDEN_CARROT_QUERY, GOLDEN_CARROT_PATH},
      {IRON_INGOT_QUERY, IRON_INGOT_PATH},
      {IRON_INGOT_QUERY_2, IRON_INGOT_PATH_2},
      {IRON_ORE_QUERY, IRON_ORE_PATH},
      {IRON_BLOCK_QUERY, IRON_BLOCK_PATH},
      {COPPER_INGOT_QUERY, COPPER_INGOT_PATH},
      {COPPER_INGOT_QUERY_2, COPPER_INGOT_PATH_2},
      {COAL_QUERY, COAL_PATH},
      {COAL_ORE_QUERY, COAL_ORE_PATH},
      {CHARCOAL_QUERY, CHARCOAL_PATH},
      {EMERALD_QUERY, EMERALD_PATH},
      {EMERALD_ORE_QUERY, EMERALD_ORE_PATH},
      {EMERALD_BLOCK_QUERY, EMERALD_BLOCK_PATH},
      {LAPIS_LAZULI_QUERY, LAPIS_LAZULI_PATH},
      {LAPIS_ORE_QUERY, LAPIS_ORE_PATH},
      {REDSTONE_QUERY, REDSTONE_PATH},
      {REDSTONE_QUERY_2, REDSTONE_PATH_2},
      {REDSTONE_BLOCK_QUERY, REDSTONE_BLOCK_PATH},
      {NETHERITE_INGOT_QUERY, NETHERITE_INGOT_PATH},
      {NETHERITE_INGOT_QUERY_2, NETHERITE_INGOT_PATH_2},
      {ANCIENT_DEBRIS_QUERY, ANCIENT_DEBRIS_PATH},
      {QUARTZ_QUERY, QUARTZ_PATH},
      {GLOWSTONE_QUERY, GLOWSTONE_PATH},
      {GLOWSTONE_DUST_QUERY, GLOWSTONE_DUST_PATH},
      {ENDER_PEARL_QUERY, ENDER_PEARL_PATH},
      {ENDER_PEARL_QUERY_2, ENDER_PEARL_PATH_2},
      {ENDER_PEARL_QUERY_3, ENDER_PEARL_PATH_3},
      {ENDER_EYE_QUERY, ENDER_EYE_PATH},
      {ENDER_CHEST_QUERY, ENDER_CHEST_PATH},
      {CHEST_QUERY, CHEST_PATH},
      {TRAPPED_CHEST_QUERY, TRAPPED_CHEST_PATH},
      {BARREL_QUERY, BARREL_PATH},
      {SHULKER_BOX_QUERY, SHULKER_BOX_PATH},
      {SHULKER_BOX_QUERY_2, SHULKER_BOX_PATH_2},
      {CHEST_QUERY_2, CHEST_PATH_2},
      {FURNACE_QUERY, FURNACE_PATH},
      {BLAST_FURNACE_QUERY, BLAST_FURNACE_PATH},
      {SMOKER_QUERY, SMOKER_PATH},
      {CRAFTING_TABLE_QUERY, CRAFTING_TABLE_PATH},
      {ENCHANTING_TABLE_QUERY, ENCHANTING_TABLE_PATH},
      {ANVIL_QUERY, ANVIL_PATH},
      {GRINDSTONE_QUERY, GRINDSTONE_PATH},
      {STONECUTTER_QUERY, STONECUTTER_PATH},
      {WHITE_BED_QUERY, WHITE_BED_PATH},
      {TORCH_QUERY, TORCH_PATH},
      {LANTERN_QUERY, LANTERN_PATH},
      {LADDER_QUERY, LADDER_PATH},
      {GLASS_QUERY, GLASS_PATH},
      {GLASS_PANE_QUERY, GLASS_PANE_PATH},
      {BRICK_QUERY, BRICK_PATH},
      {BRICKS_QUERY, BRICKS_PATH},
      {BOOK_QUERY, BOOK_PATH},
      {BOOKSHELF_QUERY, BOOKSHELF_PATH},
      {PAPER_QUERY, PAPER_PATH},
      {STICK_QUERY, STICK_PATH},
      {SWORD_QUERY, SWORD_PATH},
      {PICKAXE_QUERY, PICKAXE_PATH},
      {AXE_QUERY, AXE_PATH},
      {SHOVEL_QUERY, SHOVEL_PATH},
      {HOE_QUERY, HOE_PATH},
      {BOW_QUERY, BOW_PATH},
      {CROSSBOW_QUERY, CROSSBOW_PATH},
      {ARROW_QUERY, ARROW_PATH},
      {TRIDENT_QUERY, TRIDENT_PATH},
      {SHIELD_QUERY, SHIELD_PATH},
      {IRON_HELMET_QUERY, IRON_HELMET_PATH},
      {IRON_CHESTPLATE_QUERY, IRON_CHESTPLATE_PATH},
      {IRON_LEGGINGS_QUERY, IRON_LEGGINGS_PATH},
      {IRON_BOOTS_QUERY, IRON_BOOTS_PATH},
      {ELYTRA_QUERY, ELYTRA_PATH},
      {TOTEM_OF_UNDYING_QUERY, TOTEM_OF_UNDYING_PATH},
      {COMPASS_QUERY, COMPASS_PATH},
      {CLOCK_QUERY, CLOCK_PATH},
      {MAP_QUERY, MAP_PATH},
      {BUCKET_QUERY, BUCKET_PATH},
      {WATER_BUCKET_QUERY, WATER_BUCKET_PATH},
      {LAVA_BUCKET_QUERY, LAVA_BUCKET_PATH},
      {BREAD_QUERY, BREAD_PATH},
      {APPLE_QUERY, APPLE_PATH},
      {CARROT_QUERY, CARROT_PATH},
      {POTATO_QUERY, POTATO_PATH},
      {BAKED_POTATO_QUERY, BAKED_POTATO_PATH},
      {PUMPKIN_QUERY, PUMPKIN_PATH},
      {MELON_SLICE_QUERY, MELON_SLICE_PATH},
      {SUGAR_QUERY, SUGAR_PATH},
      {CAKE_QUERY, CAKE_PATH},
      {COOKED_BEEF_QUERY, COOKED_BEEF_PATH},
      {COOKED_CHICKEN_QUERY, COOKED_CHICKEN_PATH},
      {COOKED_PORKCHOP_QUERY, COOKED_PORKCHOP_PATH},
      {COD_QUERY, COD_PATH},
      {POTION_QUERY, POTION_PATH},
      {SLIME_BALL_QUERY, SLIME_BALL_PATH},
      {GUNPOWDER_QUERY, GUNPOWDER_PATH},
      {BONE_QUERY, BONE_PATH},
      {FEATHER_QUERY, FEATHER_PATH},
      {WHITE_WOOL_QUERY, WHITE_WOOL_PATH},
      {ROTTEN_FLESH_QUERY, ROTTEN_FLESH_PATH},
      {COBWEB_QUERY, COBWEB_PATH},
      {TNT_QUERY, TNT_PATH},
      {TNT_QUERY_2, TNT_PATH_2},
      {MINECART_QUERY, MINECART_PATH},
      {RAIL_QUERY, RAIL_PATH},
      {PISTON_QUERY, PISTON_PATH},
      {EGG_QUERY, EGG_PATH},
      {DRAGON_EGG_QUERY, DRAGON_EGG_PATH},
      {PLAYER_HEAD_QUERY, PLAYER_HEAD_PATH},
      {SKELETON_SKULL_QUERY, SKELETON_SKULL_PATH},
      {HEART_OF_THE_SEA_QUERY, HEART_OF_THE_SEA_PATH},
      {NETHER_STAR_QUERY, NETHER_STAR_PATH},
      {NETHER_BRICK_QUERY, NETHER_BRICK_PATH},
      {NETHERRACK_QUERY, NETHERRACK_PATH},
      {SOUL_SAND_QUERY, SOUL_SAND_PATH},
      {END_STONE_QUERY, END_STONE_PATH},
      {PURPUR_BLOCK_QUERY, PURPUR_BLOCK_PATH},
      {SEA_LANTERN_QUERY, SEA_LANTERN_PATH},
      {BEACON_QUERY, BEACON_PATH},
      {DANDELION_QUERY, DANDELION_PATH},
      {POPPY_QUERY, POPPY_PATH},
      {CACTUS_QUERY, CACTUS_PATH},
      {RED_MUSHROOM_QUERY, RED_MUSHROOM_PATH},
      {BROWN_MUSHROOM_QUERY, BROWN_MUSHROOM_PATH},
      {OAK_SAPLING_QUERY, OAK_SAPLING_PATH},
      {WHEAT_SEEDS_QUERY, WHEAT_SEEDS_PATH},
      {WHEAT_QUERY, WHEAT_PATH},
      {BONE_MEAL_QUERY, BONE_MEAL_PATH},
      {HAY_BLOCK_QUERY, HAY_BLOCK_PATH},
      {PUMPKIN_PIE_QUERY, PUMPKIN_PIE_PATH},
      {MILK_BUCKET_QUERY, MILK_BUCKET_PATH},
      {SNOWBALL_QUERY, SNOWBALL_PATH},
      {OAK_BOAT_QUERY, OAK_BOAT_PATH},
      {SADDLE_QUERY, SADDLE_PATH},
      {LEAD_QUERY, LEAD_PATH},
      {ITEM_FRAME_QUERY, ITEM_FRAME_PATH},
      {PAINTING_QUERY, PAINTING_PATH},
      {FLINT_AND_STEEL_QUERY, FLINT_AND_STEEL_PATH},
      {FLINT_QUERY, FLINT_PATH},
      {GLASS_BOTTLE_QUERY, GLASS_BOTTLE_PATH},
      {STRING_QUERY, STRING_PATH},
      {LOOM_QUERY, LOOM_PATH}
   };

   private ItemSearchAliases() {
   }

   public static List<String> findItemPaths(String query) {
      ArrayList matches = new ArrayList();
      if (query == null) {
         return matches;
      } else {
         String normalizedQuery = query.trim().toLowerCase(Locale.ROOT);
         if (normalizedQuery.length() < 2) {
            return matches;
         } else {
            for (String[] alias : ALIASES) {
               if (alias[0].contains(normalizedQuery) && !matches.contains(alias[1])) {
                  matches.add(alias[1]);
               }
            }

            return matches;
         }
      }
   }
}
