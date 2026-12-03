package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.text.Collator;
import java.util.Locale;

public final class ItemCatalogOrdering {
   private static final String SORT_LANGUAGE = new String("ru");
   private static final String SHARD_WORD = new String("осколок");
   private static final String HEAD_ITEM = new String("minecraft:player_head");
   private static final String BALL_PREFIX = new String("шар ");
   private static final String HEAD_PREFIX = new String("голова ");
   private static final String AURA_PREFIX = new String("аура ");
   private static final String TOTEM_ITEM = new String("minecraft:totem_of_undying");
   private static final String TALISMAN_WORD = new String("талисман");
   private static final String POTION_WORD = new String("potion");
   private static final String TIPPED_ARROW_ITEM = new String("minecraft:tipped_arrow");
   private static final String SWORD_SUFFIX = new String("_sword");
   private static final String AXE_SUFFIX = new String("_axe");
   private static final String BOW_ITEM = new String("minecraft:bow");
   private static final String CROSSBOW_ITEM = new String("minecraft:crossbow");
   private static final String TRIDENT_ITEM = new String("minecraft:trident");
   private static final String MACE_ITEM = new String("minecraft:mace");
   private static final String HELMET_SUFFIX = new String("_helmet");
   private static final String CHESTPLATE_SUFFIX = new String("_chestplate");
   private static final String LEGGINGS_SUFFIX = new String("_leggings");
   private static final String BOOTS_SUFFIX = new String("_boots");
   private static final String ELYTRA_ITEM = new String("minecraft:elytra");
   private static final String SHIELD_ITEM = new String("minecraft:shield");
   private static final String PICKAXE_SUFFIX = new String("_pickaxe");
   private static final String SHOVEL_SUFFIX = new String("_shovel");
   private static final String HOE_SUFFIX = new String("_hoe");
   private static final String FISHING_ROD_ITEM = new String("minecraft:fishing_rod");
   private static final String SHEARS_ITEM = new String("minecraft:shears");
   private static final String FURNACE_ITEM = new String("minecraft:furnace");
   private static final String BLAST_FURNACE_ITEM = new String("minecraft:blast_furnace");
   private static final String SMOKER_ITEM = new String("minecraft:smoker");
   private static final String BREWING_STAND_ITEM = new String("minecraft:brewing_stand");

   public static Collator russianCollator() {
      Collator collator = Collator.getInstance(Locale.forLanguageTag(SORT_LANGUAGE));
      collator.setStrength(0);
      return collator;
   }

   public static int group(String displayName, String itemId) {
      String name = displayName.toLowerCase(Locale.ROOT).replace('ё', 'е');
      if (name.contains(SHARD_WORD)) {
         return 1;
      } else if (itemId.equals(HEAD_ITEM) || name.startsWith(BALL_PREFIX) || name.startsWith(HEAD_PREFIX)) {
         return 0;
      } else if (name.startsWith(AURA_PREFIX)) {
         return 6;
      } else if (itemId.equals(TOTEM_ITEM) || name.contains(TALISMAN_WORD)) {
         return 2;
      } else if (itemId.contains(POTION_WORD) || itemId.equals(TIPPED_ARROW_ITEM)) {
         return 5;
      } else if (itemId.endsWith(SWORD_SUFFIX)
         || itemId.endsWith(AXE_SUFFIX)
         || itemId.equals(BOW_ITEM)
         || itemId.equals(CROSSBOW_ITEM)
         || itemId.equals(TRIDENT_ITEM)
         || itemId.equals(MACE_ITEM)) {
         return 3;
      } else if (itemId.endsWith(HELMET_SUFFIX)
         || itemId.endsWith(CHESTPLATE_SUFFIX)
         || itemId.endsWith(LEGGINGS_SUFFIX)
         || itemId.endsWith(BOOTS_SUFFIX)
         || itemId.equals(ELYTRA_ITEM)
         || itemId.equals(SHIELD_ITEM)) {
         return 4;
      } else if (!itemId.endsWith(PICKAXE_SUFFIX)
         && !itemId.endsWith(SHOVEL_SUFFIX)
         && !itemId.endsWith(HOE_SUFFIX)
         && !itemId.equals(FISHING_ROD_ITEM)
         && !itemId.equals(SHEARS_ITEM)) {
         return !itemId.equals(FURNACE_ITEM) && !itemId.equals(BLAST_FURNACE_ITEM) && !itemId.equals(SMOKER_ITEM) && !itemId.equals(BREWING_STAND_ITEM) ? 9 : 8;
      } else {
         return 7;
      }
   }

   private ItemCatalogOrdering() {
   }
}
