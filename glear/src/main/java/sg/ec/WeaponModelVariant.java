package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public enum WeaponModelVariant {
   MELEE_BAYOAUTO("Bayonet | Autotronic", "evovis_bayoauto"),
   MELEE_BUTTERFLY("Butterfly", "evovis_butterfly"),
   MELEE_BUEMERALD("Butterfly | Emerald", "evovis_buemerald"),
   MELEE_BUSNOWFALL("Butterfly | Snowfall", "evovis_busnowfall"),
   MELEE_CSS("Classic Knife", "evovis_css"),
   MELEE_KARAMBIT("Karambit", "evovis_karambit"),
   MELEE_KAROBSIDIAN("Karambit | Obsidian", "evovis_karobsidian"),
   MELEE_M9("M9 Bayonet", "evovis_m9"),
   MELEE_M9AUTO("M9 Bayonet | Autotronic", "evovis_m9auto"),
   MELEE_M9AMETHYST("M9 Bayonet | Amethyst", "evovis_m9amethyst"),
   MELEE_M9EMERALD("M9 Bayonet | Emerald", "evovis_m9emerald"),
   MELEE_M9SAPPHIRE("M9 Bayonet | Sapphire", "evovis_m9sapphire"),
   MELEE_M9HOLY("M9 Bayonet | Holy", "evovis_m9holy"),
   MELEE_PUSH("Push", "evovis_push"),
   MELEE_SKELETON("Skeleton", "evovis_skeleton"),
   MELEE_STILETTO("Stiletto", "evovis_stiletto"),
   MELEE_STILETTOSAPPHIRE("Stiletto | Sapphire", "evovis_stilettosapphire"),
   MELEE_STILETTOTT("Stiletto | Tiger tooth", "evovis_stilettott"),
   MELEE_STILETTOHOLY("Stiletto | Holy", "evovis_stilettoholy"),
   MELEE_TACTICAL("Huntsman", "evovis_tactical"),
   MELEE_TALON("Talon", "evovis_talon"),
   RW_AXE("RW axe", "rw_axe"),
   RW_EASTER_SWORD("RW easter sword", "rw_easter_sword"),
   RW_LOLLYPOP("RW lollypop", "rw_lollypop"),
   RW_MAGE("RW mage", "rw_mage"),
   RW_SCYTHE("RW scythe", "rw_scythe"),
   RW_TECHNO_SWORD("RW techno sword", "rw_techno_sword"),
   RW_TRIDENT("RW trident", "rw_trident"),
   NOVA_BAGUETTE("Хрустящий аргумент", "nova_baguette"),
   NOVA_BONE_CLUB("Реликт титана", "nova_bone_club"),
   NOVA_CANDY_CANE("Карамельный крюк", "nova_candy_cane"),
   NOVA_CRYSTAL_SWORD("Осколок призмы", "nova_crystal_sword"),
   NOVA_ENERGY_SABER("Импульсный клинок", "nova_energy_saber"),
   NOVA_FISH_SWORD("Глубинный трофей", "nova_fish_sword"),
   NOVA_FLAME_SWORD("Жар-перо", "nova_flame_sword"),
   NOVA_FROST_BLADE("Полярный осколок", "nova_frost_blade"),
   NOVA_KATANA_BLADE("Стальной лепесток", "nova_katana_blade"),
   NOVA_MORNING_STAR("Шипастая комета", "nova_morning_star"),
   NOVA_PIRATE_CUTLASS("Абордажный рассвет", "nova_pirate_cutlass"),
   NOVA_REAPER_SCYTHE("Серп сумерек", "nova_reaper_scythe"),
   NOVA_ROYAL_SCEPTER("Скипетр созвездий", "nova_royal_scepter"),
   NOVA_SAKURA_BRANCH("Ветвь весны", "nova_sakura_branch"),
   NOVA_SEA_TRIDENT("Зубец прилива", "nova_sea_trident"),
   NOVA_SQUEAKY_HAMMER("Пружинный молот", "nova_squeaky_hammer"),
   NOVA_THUNDER_HAMMER("Громовой раскат", "nova_thunder_hammer"),
   NOVA_VIKING_AXE("Северный раскол", "nova_viking_axe"),
   NOVA_WITCH_BROOM("Метла лунного ветра", "nova_witch_broom"),
   GLADIATOR_SWORD("Меч гладиатора", "gladiator_sword"),
   ABOMINABLE_BLADE("Abominable Blade", "abominableblade"),
   ABOMINABLE_GREATSABER("Abominable Greatsaber", "abominablegreatsaber"),
   ABOMINABLE_SCYTHE("Abominable Scythe", "abominablescythe"),
   ACID_DEMON("Acid Demon", "aciddemon"),
   AMETHYST_SHURIKEN("Amethyst Shuriken", "amethyst_shuriken"),
   ANCIENT_ROYAL_GREATSWORD("Ancient Royal Greatsword", "ancient_royal_great_sword"),
   AQUANTIC_SACRED_BLADE("Aquantic Sacred Blade", "aquantic_sacred_blade"),
   AQUANTIC_TRIDENT("Aquantic Trident", "aquantictrident"),
   ARCANYTHEST("Arcanethyst", "arcanethyst"),
   ASHURA_BLADE("Ashura Blade", "ashura_blade"),
   AWAKENED_LICHBLADE("Awakened Lichblade", "awakened_lichblade"),
   BLOOD_EDGE("Blood Edge", "bloodedge"),
   BLOODY_DEATH("Bloody Death", "bloodydeath"),
   BRAMBLETHORN("Bramblethorn", "bramblethorn"),
   BRIMSTONE_CLAYMORE("Brimstone Claymore", "brimstone_claymore"),
   CARIAN_SWORD("Carian Sword", "cariansword"),
   CHRONO_BLADE("Chrono Blade", "chrono_blade"),
   CORRUPTED_MYTHIC_BLADE("Corrupted Mythic Blade", "corruptedmythicblade"),
   CREATION_SPLITTER("Creation Splitter", "creationsplitter"),
   CRESCENT_ROSE("Crescent Rose", "crescentrose"),
   CYBER_KATANA("Cyber Katana", "cyberkatana"),
   CYBER_MANTIS_BLADE("Cyber Mantis Blade", "cybermantisblade"),
   CYBERNETIC_KATANA("Cybernetic Katana", "cybernetickatana"),
   CYBERNETIC_KNIFE("Cybernetic Knife", "cyberneticknife"),
   CYBERNETIC_SAWBLADE("Cybernetic Sawblade", "cyberneticsawblade"),
   CYBER_SWORD("Cyber Sword", "cybersword"),
   DAINSLEIF("Dainsleif", "dainsleif"),
   DARK_BLADE("Dark Blade", "dark_blade"),
   DARK_CLEAVER("Dark Cleaver", "dark_cleaver"),
   DEATH_KNIGHT_DAGGER("Death Knight Dagger", "death_knight_dagger"),
   DEATH_KNIGHT_SWORD("Death Knight Sword", "death_knight_sword"),
   DEMIGODS_UNHOLY_BLADE("Demigod's Unholy Blade", "demigodsunholyblade"),
   DEMIGODS_UNHOLY_HALBERD("Demigod's Unholy Halberd", "demigodsunholyhalberd"),
   DEMONIC_BLADE("Demonic Blade", "demonicblade"),
   DEMONIC_CLEAVER("Demonic Cleaver", "demoniccleaver"),
   DEMON_LORDS_GREAT_AXE("Demon Lord's Great Axe", "demonlordsgreataxe"),
   DEMON_LORDS_SWORD("Demon Lord's Sword", "demonlordsword"),
   DIVINE_JUSTICE("Divine Justice", "divine_justice"),
   DIVINE_REAPER("Divine Reaper", "divine_reaper"),
   DIVINE_AXE_RHITTA("Divine Axe Rhitta", "divineaxerhitta"),
   DIVINE_PUNISHER("Divine Punisher", "divinepunisher"),
   DRAGON_SLAYING_BLADE("Dragon Slaying Blade", "dragonslayingblade"),
   EDGE_OF_THE_ASTRAL_PLANE("Edge of the Astral Plane", "edgeoftheastralplane"),
   EMBERBLADE("Emberblade", "emberblade"),
   ENIGMA("Enigma", "enigma"),
   EPIC_SWORD("Epic Sword", "epicsword"),
   ESTOC("Estoc", "estoc"),
   EXCALIBUR("Excalibur", "excalibur"),
   FALLEN_GOD_SPEAR("Fallen God Spear", "fallengodspear"),
   FALLEN_GOD_SWORD("Fallen God Sword", "fallengodsword"),
   FLORAL_LONGSWORD("Floral Longsword", "floral_longsword"),
   FLORAL_SABRE("Floral Sabre", "floral_sabre"),
   FOREST_GUARDIAN_GLAIVE("Forest Guardian Glaive", "forest_guardian_glaive"),
   FROST_AXE("Frost Axe", "frostaxe"),
   FROSTBLADE("Frostblade", "frostblade"),
   FROST_SCYTHE("Frost Scythe", "frostscythe"),
   GREEN_SCYTHE("Green Scythe", "greenscythe"),
   HEARTHFLAME("Hearthflame", "hearthflame"),
   HERO_SWORD("Hero Sword", "herosword"),
   HOLY_MOONLIGHT_SWORD("Holy Moonlight Sword", "holymoonlightsword"),
   HORNETS_NEEDLE("Hornet's Needle", "hornetsneedle"),
   ICE_WHISPER("Ice Whisper", "icewhisper"),
   JADE_HALBERD("Jade Halberd", "jadehalberd"),
   KATANA("Katana", "katana"),
   LEGENDARY_SWORD("Legendary Sword", "legendarysword"),
   LONGSWORD("Longsword", "longsword"),
   MAGI_SCYTHE("Magi Scythe", "magiscythe"),
   MASAMUNE("Masamune", "masamune"),
   MJOLNIR("Mjolnir", "mjolnir"),
   MOLTEN_BLADE("Molten Blade", "moltenblade"),
   MOLTEN_SWORD("Molten Sword", "moltensword"),
   MURAMASA("Muramasa", "muramasa"),
   MYSTICAL_SPELLBLADE("Mystical Spellblade", "mysticalspellblade"),
   MYTHIC_BLADE("Mythic Blade", "mythicblade"),
   PARTISAN("Partisan", "partisan"),
   PHARAOHS_TREASURE("Pharaoh's Treasure", "pharaohs_treasure"),
   PHOENIX_GRACE("Phoenix Grace", "pheonixgrace"),
   POWERFUSE_HAMMER("Powerfuse Hammer", "powerfusehammer"),
   POWERFUSE_SWORD("Powerfuse Sword", "powerfusesword"),
   REQUIEM_OF_HELL("Requiem of Hell", "requiem_of_hell"),
   RIBBON_CLEAVER("Ribbon Cleaver", "ribboncleaver"),
   RIGHTEOUS_RELIC("Righteous Relic", "righteous_relic"),
   RIVERS_OF_BLOOD("Rivers of Blood", "riversofblood"),
   ROYAL_CHAKRAM("Royal Chakram", "royalchakram"),
   ROYAL_RAPIER("Royal Rapier", "royalrapier"),
   SABRE("Sabre", "sabre"),
   SCISSOR_BLADE("Scissor Blade", "scissorblade"),
   SCULK_CLEAVER("Sculk Cleaver", "sculkcleaver"),
   SCULK_SCYTHE("Sculk Scythe", "sculkscythe"),
   SCULK_SWORD("Sculk Sword", "sculksword"),
   SENTINELS_WILL("Sentinel's Will", "sentinels_will"),
   SILVERINE_BLADE("Silverine Blade", "silverine_blade"),
   SOUL_CLAWS("Soul Claws", "soulclaws"),
   SOUL_EDGE("Soul Edge", "souledge"),
   SOUL_HARVESTER("Soul Harvester", "soulharvester"),
   SOUL_RENDER("Soul Render", "soulrender"),
   SOUL_STEALER("Soul Stealer", "soulstealer"),
   SOUL_COLLECTOR("Soul Collector", "soul_collector"),
   SOUL_DEVOURER("Soul Devourer", "soul_devourer"),
   STARS_EDGE("Star's Edge", "stars_edge"),
   STEEL_SWORD("Steel Sword", "steelsword"),
   STOP_SIGN("Stop Sign", "stop_sign"),
   STORMBRINGER("Stormbringer", "stormbringer"),
   STORMS_EDGE("Storm's Edge", "storms_edge"),
   SUNBREAK("Sunbreak", "sunbreak"),
   TENGENS_BLADE("Tengen's Blade", "tengensblade"),
   TERRABLADE("Terrablade", "terrablade"),
   THOUSAND_DEMON_DAGGERS("Thousand Demon Daggers", "thousanddemondaggers"),
   THUNDERBRAND("Thunderbrand", "thunderbrand"),
   THUNDERBRINGER("Thunderbringer", "thunderbringer"),
   TOXIC_LONGSWORD("Toxic Longsword", "toxic_longsword"),
   VAMPIRIC_NEEDLE("Vampiric Needle", "vampiricneedle"),
   WAKIZASHI("Wakizashi", "wakizashi"),
   WATCHER_CLAYMORE("Watcher Claymore", "watcher_claymore"),
   WATCHING_WARGLAIVE("Watching Warglaive", "watching_warglaive"),
   WAXWEAVER("Waxweaver", "waxweaver"),
   WHISPERWIND("Whisperwind", "whisperwind"),
   WICKPIERCER("Wickpiercer", "wickpiercer"),
   YORU("Yoru", "yoru");

   private static final Map<String, WeaponModelVariant> byDisplayName = new HashMap<>();
   private final String displayName;
   private final ResourceLocation modelId;

   private WeaponModelVariant(String displayName, String modelName) {
      this.displayName = displayName;
      this.modelId = ResourceLocation.fromNamespaceAndPath("minecraft", modelName);
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public boolean isKnife() {
      return this.name().startsWith("MELEE_");
   }

   public ResourceLocation getModelId() {
      return this.modelId;
   }

   public static WeaponModelVariant findByDisplayName(String displayName) {
      return displayName != null && !displayName.isEmpty() ? byDisplayName.get(displayName.toLowerCase(Locale.ROOT)) : null;
   }

   static {
      for (WeaponModelVariant var3 : values()) {
         byDisplayName.put(var3.displayName.toLowerCase(Locale.ROOT), var3);
      }
   }
}
