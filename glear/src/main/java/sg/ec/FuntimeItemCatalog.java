package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.common.collect.ArrayListMultimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.phys.Vec3;

public final class FuntimeItemCatalog {
   private static final String PRICE_CURRENCY_MARKER = new String("$");
   private static final String PRICE_LABEL = new String("Цена");
   private static final String PRICE_NON_DIGITS = new String("[^0-9]");
   private static final String MILLION_WORD = new String("млн");
   private static final String MILLION_LATIN_SUFFIX = new String("m");
   private static final String MILLION_CYRILLIC_SUFFIX = new String("м");
   private static final String THOUSAND_WORD = new String("тыс");
   private static final String THOUSAND_LATIN_SUFFIX = new String("k");
   private static final String THOUSAND_CYRILLIC_SUFFIX = new String("к");
   private static final String AMOUNT_NON_DIGITS = new String("[^0-9]");
   private static final String PURCHASE_PREFIX = new String("Вы успешно купили ");
   private static final String PURCHASE_PRICE_SEPARATOR = new String(" за ");
   private static final String PURCHASE_NON_DIGITS = new String("[^\\d]");
   private static final String NAME_SECTION_FORMAT_REGEX = new String("(?i)§.");
   private static final long MILLION_MULTIPLIER = 1000000L;
   private static final String NAME_AMPERSAND_FORMAT_REGEX = new String("(?i)&.");
   private static final String NAME_BRACKET_REGEX = new String("\\[[^\\]]*]");
   private static final String BRACKET_REPLACEMENT = new String(" ");
   private static final long THOUSAND_MULTIPLIER = 1000L;
   private static final String NAME_DECORATION_REGEX = new String("[★✦✧✪✫✬✭✮✯✰❄☃⚒☠❤❣♕♛♜♞♟]");
   private static final double PERCENT_SCALE = 100.0;
   private static final long NULL_PURCHASE_PRICE = -1L;
   private static final String DECORATION_REPLACEMENT = new String(" ");
   private static final String NAME_PLACEHOLDER = new String("xxx");
   private static final long MISSING_PURCHASE_PRICE = -1L;
   private static final String PLACEHOLDER_REPLACEMENT = new String(" ");
   private static final long EMPTY_PURCHASE_PRICE = -1L;
   private static final long INVALID_PURCHASE_PRICE = -1L;
   private static final long NULL_COOLDOWN = -1L;
   private static final long MISSING_COOLDOWN = -1L;
   private static final long INVALID_COOLDOWN = -1L;
   private static final String NAME_WHITESPACE_REGEX = new String("\\s+");
   private static final String WHITESPACE_REPLACEMENT = new String(" ");
   private static final String TEXTURE_PROPERTY_KEY = new String("textures");
   private static final String TEXTURE_PROFILE_KEY = new String("textures");
   private static final String HEAD_PROFILE_NAME = new String("FunTimeHead");
   private static final String KELP_ANVIL_SOUND = new String("minecraft:block.anvil.place");
   private static final String SCRAP_WITHER_SOUND = new String("minecraft:entity.wither.break_block");
   private static final String SCRAP_ANVIL_SOUND = new String("minecraft:block.anvil.place");
   private static final String TITLE_FORMAT_REGEX = new String("(?i)§.");
   private static final String TITLE_COLON_WHITESPACE_REGEX = new String("\\s*:\\s*");
   private static final String TITLE_COLON_REPLACEMENT = new String(":");
   private static final String AUCTION_RUSSIAN_TITLE = new String("аукцион");
   private static final String AUCTION_ENGLISH_TITLE = new String("auction");
   private static final double ATTRIBUTE_TOLERANCE = 1.0E-4;
   private static final String SEARCH_RUSSIAN_PREFIX = new String("поиск:");
   private static final float KELP_VOLUME_FIRST = 0.5F;
   private static final float KELP_VOLUME_SECOND = 0.7F;
   private static final float KELP_PITCH_FIRST = 1.1F;
   private static final float KELP_PITCH_SECOND = 0.5F;
   private static final long KELP_DURATION_MILLIS = 20000L;
   private static final String SEARCH_ENGLISH_PREFIX = new String("search:");
   private static final String SEARCH_SHORT_PREFIX = new String("п:");
   private static final float SCRAP_VOLUME_FIRST = 0.7F;
   private static final float SCRAP_VOLUME_ALTERNATE = 0.2F;
   private static final long SCRAP_DURATION_MILLIS = 15000L;
   private static final String SEARCH_GLYPH_PREFIX = new String("漢:");
   private static final int FULLWIDTH_COLON = 65306;
   private static final String MOJIBAKE_TITLE_MARKER = new String("ð\u009f");
   private static final String ALTERNATE_MOJIBAKE_TITLE_MARKER = new String("ð\u009f");
   private static final String SELLER_REGEX = new String("Продавец:\\s*(.+)");
   private static final String FORMAT_REGEX = new String("(?i)§[0-9A-FK-OR]");
   private static final String COOLDOWN_REGEX = new String("(?iu)подождите\\s+(\\d+)\\s*сек");
   private static final String CHAOS_SPHERE_HEAD_NAME = new String("Сфера Хаоса");
   private static final String CHAOS_SPHERE_HEAD_TEXTURE = new String(
      "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODY0MTkwMCwKICAicHJvZmlsZUlkIiA6ICIxNzRjZmRiNGEzY2I0M2I1YmZjZGU0MjRjM2JiMmM2ZSIsCiAgInByb2ZpbGVOYW1lIiA6ICJtYXJhZWwxOCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9lN2E3YWU3Y2RjZjYxNmU4YjdhNDIyMWE2MjFiMjQzNTc1M2M2MGVkNmEyNThlYTA2MGRhZTMwMDJmZmU5ZTI4IiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0="
   );
   private static final String TITAN_SPHERE_HEAD_NAME = new String("Сфера Титана");
   private static final String TITAN_SPHERE_HEAD_TEXTURE = new String(
      "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM1NDQ1NTE5MiwKICAicHJvZmlsZUlkIiA6ICJkOTcwYzEzZTM4YWI0NzlhOTY1OGM1ZDQ1MjZkMTM0YiIsCiAgInByb2ZpbGVOYW1lIiA6ICJDcmltcHlMYWNlODUxMjciLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODFlOTY5ODQ1OGI3ODQxYzk2YWU0ZjI0ZWM4NGFlMDE3MjQxMDA2NDFjNTY0ZTJhN2IxODVmNDA2ZThlZDIzIiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0="
   );
   private static final String ARES_SPHERE_HEAD_NAME = new String("Сфера Ареса");
   private static final String ARES_SPHERE_HEAD_TEXTURE = new String(
      "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzc3NDI1NSwKICAicHJvZmlsZUlkIiA6ICJhZWNkODIxZTQyYzE0ZDJlOThmNTA1OTg1MWI5OWMzNyIsCiAgInByb2ZpbGVOYW1lIiA6ICJqdXNhbXUiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzE2YWRjNmJhZmNiNTdmZDcwN2RlZTdkZDZhNzM2ZmUxMjY3MTFkNTNhMWZkNmNlNzg5ZGE0MWIzYmUxM2YyYSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"
   );
   private static final String BEAST_SPHERE_HEAD_NAME = new String("Сфера Бестии");
   private static final String BEAST_SPHERE_HEAD_TEXTURE = new String(
      "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0MzgzNDkzMCwKICAicHJvZmlsZUlkIiA6ICI1MzUzNWIxN2M0ZDY0NWQ0YWUwY2U2ZjM4Zjk0NTFjYSIsCiAgInByb2ZpbGVOYW1lIiA6ICJVYml2aXMiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTQxMWFjMTczODFiOWZjZTliYWIzYzcyYWZkYjdmMTk4NTcwZGFmNDczMmJkODExZDMxYzIyN2Q4MGZhMzliMSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"
   );
   private static final String HYDRA_SPHERE_HEAD_NAME = new String("Сфера Гидры");
   private static final String HYDRA_SPHERE_HEAD_TEXTURE = new String(
      "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODUzMjE4MywKICAicHJvZmlsZUlkIiA6ICI1OGZmZWI5NTMxNGQ0ODcwYTQwYjVjYjQyZDRlYTU5OCIsCiAgInByb2ZpbGVOYW1lIiA6ICJTa2luREJuZXQiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2UzYzExOGQ2OTZkOTEwZTU0ZGUwMmNhNGQ4MDc1NDNmOWIxOGMwMDhjOTgzOGQyZmY2OTM3NzYyMmZiMWQzMiIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9"
   );
   private static final String ICARUS_SPHERE_HEAD_NAME = new String("Сфера Икара");
   private static final String ICARUS_SPHERE_HEAD_TEXTURE = new String(
      "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODU4MjQ5MSwKICAicHJvZmlsZUlkIiA6ICJhZWNkODIxZTQyYzE0ZDJlOThmNTA1OTg1MWI5OWMzNyIsCiAgInByb2ZpbGVOYW1lIiA6ICJSb2RyaVgyMDc1IiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2M2ODAzZTZkNTY2N2EyZDYxMDYyOGJjM2IzMmY4NjNjZGE0OTVjNDY1NjE2ZGU2NTVjYjMyOTkzM2I2MWFmNzciLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ=="
   );
   private static final String ERIDA_SPHERE_HEAD_NAME = new String("Сфера Эрида");
   private static final String ERIDA_SPHERE_HEAD_TEXTURE = new String(
      "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzg2MTE4NywKICAicHJvZmlsZUlkIiA6ICJlZGUyYzdhMGFjNjM0MTNiYjA5ZDNmMGJlZTllYzhlYyIsCiAgInByb2ZpbGVOYW1lIiA6ICJ0aGVEZXZKYWRlIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzZlNGUyZjEwNDdmM2VjNmU5ZTQ1OTE4NDczOWUzM2I3YzFmYzYzYWQ4MjAyYmRhYjlmMDI0NTA4YWRkMjNlNWIiLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ=="
   );
   private static final String SATYR_SPHERE_HEAD_NAME = new String("Сфера Сатира");
   private static final String SATYR_SPHERE_HEAD_TEXTURE = new String(
      "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODYwODUyOCwKICAicHJvZmlsZUlkIiA6ICJkMTQ4NjFiM2UwZmM0Njk5OTFlMTcyNTllMzdiZjZhZCIsCiAgInByb2ZpbGVOYW1lIiA6ICJyYXhpdG9jbCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS83NzFhOWE0OThiNGZhNWVjNDkzNjJmOWJjODhlZGE0ZjUyYjA0ZGU0OWQ3NWFhM2NhMzMyYTFmZWExYWEwZTU3IiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0="
   );
   private static final String DISORIENTATION_DISPLAY_NAME = new String("Дезориентация");
   private static final String REVEALING_DUST_DISPLAY_NAME = new String("Явная Пыль");
   private static final String GOD_AURA_DISPLAY_NAME = new String("Божья Аура");
   private static final String TRAP_DISPLAY_NAME = new String("Трапка");
   private static final String LAYER_DISPLAY_NAME = new String("Пласт");
   private static final String FREEZING_SNOWBALL_DISPLAY_NAME = new String("Снежок Заморозка");
   private static final String SLEEPING_POTION_DISPLAY_NAME = new String("Снотворное");
   private static final String HOLY_WATER_DISPLAY_NAME = new String("Святая Вода");
   private static final String FIRECRACKER_DISPLAY_NAME = new String("Хлопушка");
   private static final String ASSASSIN_POTION_DISPLAY_NAME = new String("Зелье Ассасина");
   private static final String WRATH_POTION_DISPLAY_NAME = new String("Зелье Гнева");
   private static final String PALADIN_POTION_DISPLAY_NAME = new String("Зелье Палладина");
   private static final String RADIATION_POTION_DISPLAY_NAME = new String("Зелье Радиации");
   private static final String DEMON_TALISMAN_DISPLAY_NAME = new String("Талисман Демона");
   private static final String PUNISHER_TALISMAN_DISPLAY_NAME = new String("Талисман Карателя");
   private static final String CRUSHER_TALISMAN_DISPLAY_NAME = new String("Талисман Крушителя");
   private static final String DARKNESS_TALISMAN_DISPLAY_NAME = new String("Талисман Мрака");
   private static final String DISCORD_TALISMAN_DISPLAY_NAME = new String("Талисман Раздора");
   private static final String SARA_TALISMAN_DISPLAY_NAME = new String("Талисман Сара");
   private static final String SARAS_TALISMAN_DISPLAY_NAME = new String("Талисман Сары");
   private static final String TYRANT_TALISMAN_DISPLAY_NAME = new String("Талисман Тирана");
   private static final String RAGE_TALISMAN_DISPLAY_NAME = new String("Талисман Ярости");
   private static final String GOD_TOUCH_DISPLAY_NAME = new String("Божье Касание");
   private static final String BLOCK_DAMAGER_DISPLAY_NAME = new String("Блок дамагер");
   private static final String MEGA_BULLDOZER_DISPLAY_NAME = new String("Мега Бульдозер");
   private static final String FIRE_TORNADO_DISPLAY_NAME = new String("Огненный Смерч");
   private static final String CURSED_SOUL_DISPLAY_NAME = new String("Проклятая Душа");
   private static final String SPHERE_LOCKPICK_DISPLAY_NAME = new String("Отмычка к Сферам");
   private static final String UNBREAKABLE_ELYTRA_DISPLAY_NAME = new String("Нерушимые Элитры");
   private static final String BEACON_DISPLAY_NAME = new String("Маяк");
   private static final String SILVER_DISPLAY_NAME = new String("Серебро");
   private static final String DRAGON_SKIN_DISPLAY_NAME = new String("Драконий Скин");
   private static final String CRUSHER_HELMET_DISPLAY_NAME = new String("Шлем Крушителя");
   private static final String CRUSHER_CHESTPLATE_DISPLAY_NAME = new String("Нагрудник Крушителя");
   private static final String CRUSHER_LEGGINGS_DISPLAY_NAME = new String("Поножи Крушителя");
   private static final String CRUSHER_BOOTS_DISPLAY_NAME = new String("Ботинки Крушителя");
   private static final String CRUSHER_SWORD_DISPLAY_NAME = new String("Меч Крушителя");
   private static final String CRUSHER_PICKAXE_DISPLAY_NAME = new String("Кирка Крушителя");
   private static final String CRUSHER_MACE_DISPLAY_NAME = new String("Булава Крушителя");
   private static final String CRUSHER_TRIDENT_DISPLAY_NAME = new String("Трезубец Крушителя");
   private static final String CRUSHER_BOW_DISPLAY_NAME = new String("Лук Крушителя");
   private static final String CRUSHER_CROSSBOW_DISPLAY_NAME = new String("Арбалет Крушителя");
   private static final String CRUSHER_FISHING_ROD_DISPLAY_NAME = new String("Удочка Крушителя");
   private static final String CRUSHER_ELYTRA_DISPLAY_NAME = new String("Элитры Крушителя");
   private static final String EXPERIENCE_15_DISPLAY_NAME = new String("Опыт 15");
   private static final String EXPERIENCE_30_DISPLAY_NAME = new String("Опыт 30");
   private static final String EXPERIENCE_45_DISPLAY_NAME = new String("Опыт 45");
   private static final String EXPERIENCE_50_DISPLAY_NAME = new String("Опыт 50");
   private static final String CRUSHER_HELMET_ENCHANTED_NAME = new String("Шлем Крушителя");
   private static final String CRUSHER_CHESTPLATE_ENCHANTED_NAME = new String("Нагрудник Крушителя");
   private static final String CRUSHER_LEGGINGS_ENCHANTED_NAME = new String("Поножи Крушителя");
   private static final String CRUSHER_BOOTS_ENCHANTED_NAME = new String("Ботинки Крушителя");
   private static final String CRUSHER_SWORD_ENCHANTED_NAME = new String("Меч Крушителя");
   private static final String CRUSHER_PICKAXE_ENCHANTED_NAME = new String("Кирка Крушителя");
   private static final String CRUSHER_MACE_ENCHANTED_NAME = new String("Булава Крушителя");
   private static final String CRUSHER_TRIDENT_ENCHANTED_NAME = new String("Трезубец Крушителя");
   private static final String CRUSHER_CROSSBOW_ENCHANTED_NAME = new String("Арбалет Крушителя");
   private static final String CRUSHER_BOW_GLINT_NAME = new String("Лук Крушителя");
   private static final String CRUSHER_ELYTRA_GLINT_NAME = new String("Элитры Крушителя");
   private static final String CRUSHER_FISHING_ROD_GLINT_NAME = new String("Удочка Крушителя");
   private static final String CHAOS_SPHERE_ATTRIBUTE_NAME = new String("Сфера Хаоса");
   private static final String TITAN_SPHERE_ATTRIBUTE_NAME = new String("Сфера Титана");
   private static final String ARES_SPHERE_ATTRIBUTE_NAME = new String("Сфера Ареса");
   private static final String BEAST_SPHERE_ATTRIBUTE_NAME = new String("Сфера Бестии");
   private static final String HYDRA_SPHERE_ATTRIBUTE_NAME = new String("Сфера Гидры");
   private static final String ICARUS_SPHERE_ATTRIBUTE_NAME = new String("Сфера Икара");
   private static final String ERIDA_SPHERE_ATTRIBUTE_NAME = new String("Сфера Эрида");
   private static final String SATYR_SPHERE_ATTRIBUTE_NAME = new String("Сфера Сатира");
   private static final String DEMON_TALISMAN_ATTRIBUTE_NAME = new String("Талисман Демона");
   private static final double CHAOS_SPHERE_ATTACK_DAMAGE = 2.5;
   private static final double CHAOS_SPHERE_MOVEMENT_SPEED = 0.07;
   private static final double CHAOS_SPHERE_ATTACK_SPEED = 0.13;
   private static final double CHAOS_SPHERE_ARMOR = 1.5;
   private static final double CHAOS_SPHERE_MAX_HEALTH = -4.0;
   private static final double CHAOS_SPHERE_GRAVITY = 0.09;
   private static final String PUNISHER_TALISMAN_ATTRIBUTE_NAME = new String("Талисман Карателя");
   private static final double TITAN_SPHERE_ARMOR = 2.5;
   private static final double TITAN_SPHERE_ARMOR_TOUGHNESS = 2.5;
   private static final double TITAN_SPHERE_MOVEMENT_SPEED = -0.15;
   private static final String DARKNESS_TALISMAN_ATTRIBUTE_NAME = new String("Талисман Мрака");
   private static final double ARES_SPHERE_ATTACK_DAMAGE = 6.0;
   private static final double ARES_SPHERE_ARMOR = -2.0;
   private static final double ARES_SPHERE_MAX_HEALTH = -2.0;
   private static final String RAGE_TALISMAN_ATTRIBUTE_NAME = new String("Талисман Ярости");
   private static final double BEAST_SPHERE_MAX_HEALTH = 4.0;
   private static final double BEAST_SPHERE_MOVEMENT_SPEED = 0.1;
   private static final double BEAST_SPHERE_ATTACK_SPEED = 0.1;
   private static final String TYRANT_TALISMAN_ATTRIBUTE_NAME = new String("Талисман Тирана");
   private static final double HYDRA_SPHERE_ARMOR = 2.0;
   private static final double HYDRA_SPHERE_MAX_HEALTH = 4.0;
   private static final double HYDRA_SPHERE_SUBMERGED_MINING_SPEED = 0.5;
   private static final double HYDRA_SPHERE_OXYGEN_BONUS = 0.5;
   private static final String CRUSHER_TALISMAN_ATTRIBUTE_NAME = new String("Талисман Крушителя");
   private static final double ICARUS_SPHERE_ATTACK_DAMAGE = 2.0;
   private static final double ICARUS_SPHERE_MAX_HEALTH = 2.0;
   private static final String DISCORD_TALISMAN_ATTRIBUTE_NAME = new String("Талисман Раздора");
   private static final double ERIDA_SPHERE_MAX_HEALTH = 2.0;
   private static final String SARA_TALISMAN_ATTRIBUTE_NAME = new String("Талисман Сара");
   private static final double SATYR_SPHERE_ATTACK_DAMAGE = 2.0;
   private static final double SATYR_SPHERE_JUMP_STRENGTH = -0.1;
   private static final double SATYR_SPHERE_ATTACK_SPEED = 0.15;
   private static final String SARAS_TALISMAN_ATTRIBUTE_NAME = new String("Талисман Сары");
   private static final double DEMON_TALISMAN_ATTACK_DAMAGE = 2.5;
   private static final double DEMON_TALISMAN_ATTACK_SPEED = 0.1;
   private static final Pattern SELLER_PATTERN = Pattern.compile(SELLER_REGEX);
   private static final double PUNISHER_TALISMAN_ATTACK_DAMAGE = 7.0;
   private static final double PUNISHER_TALISMAN_MAX_HEALTH = -4.0;
   private static final double PUNISHER_TALISMAN_MOVEMENT_SPEED = 0.1;
   private static final Pattern FORMAT_PATTERN = Pattern.compile(FORMAT_REGEX);
   private static final double DARKNESS_TALISMAN_ARMOR = 1.5;
   private static final double DARKNESS_TALISMAN_MAX_HEALTH = 1.5;
   private static final Pattern COOLDOWN_PATTERN = Pattern.compile(COOLDOWN_REGEX);
   private static final double RAGE_TALISMAN_ATTACK_DAMAGE = 5.0;
   private static final double RAGE_TALISMAN_MAX_HEALTH = -4.0;
   private static final Map<String, String> HEAD_TEXTURES = new HashMap<>();
   private static final double TYRANT_TALISMAN_ATTACK_DAMAGE = 2.0;
   private static final double TYRANT_TALISMAN_ARMOR = 2.0;
   private static final double TYRANT_TALISMAN_MAX_HEALTH = -4.0;
   private static final Map<String, ItemStack> HEAD_CACHE = new HashMap<>();
   private static final double CRUSHER_TALISMAN_MAX_HEALTH = 4.0;
   private static final double CRUSHER_TALISMAN_ATTACK_DAMAGE = 3.0;
   private static final double CRUSHER_TALISMAN_ARMOR_TOUGHNESS = 2.0;
   private static final double CRUSHER_TALISMAN_ARMOR = 2.0;
   private static final Map<String, Item> DISPLAY_ITEMS = new HashMap<>();
   private static final double DISCORD_TALISMAN_ATTACK_DAMAGE = 4.0;
   private static final double DISCORD_TALISMAN_MAX_HEALTH = 2.0;
   private static final double DISCORD_TALISMAN_MOVEMENT_SPEED = 0.1;
   private static final double DISCORD_TALISMAN_ATTACK_SPEED = 0.1;
   private static final double DISCORD_TALISMAN_ARMOR = -3.0;
   private static final Map<String, FuntimeItemCatalog.EnchantmentRequirement> ENCHANTMENT_REQUIREMENTS = new HashMap<>();
   private static final double SARA_TALISMAN_MAX_HEALTH = 2.0;
   private static final Map<String, FuntimeItemCatalog.AttributeRequirement> ATTRIBUTE_REQUIREMENTS = new HashMap<>();
   private static final double SARAS_TALISMAN_MAX_HEALTH = 2.0;

   public static List<FuntimeItemCatalog.SoundMarker> getSoundMarkers(ClientboundSoundPacket packet) {
      List markers = new ArrayList(2);
      if (packet == null) {
         return markers;
      } else {
         String soundId = getSoundId(packet);
         float volume = packet.getVolume();
         float pitch = packet.getPitch();
         Vec3 position = Vec3.atCenterOf(BlockPos.containing(packet.getX(), packet.getY(), packet.getZ()).above());
         if (soundId.contains(KELP_ANVIL_SOUND) && (volume == 0.5F || volume == 0.7F) && (pitch == 1.1F || pitch == 0.5F)) {
            markers.add(new FuntimeItemCatalog.SoundMarker(Items.DRIED_KELP, position, 20000L));
         }

         if ((soundId.contains(SCRAP_WITHER_SOUND) || soundId.contains(SCRAP_ANVIL_SOUND)) && volume == 0.7F || volume == 0.2F && pitch == 1.0F) {
            markers.add(new FuntimeItemCatalog.SoundMarker(Items.NETHERITE_SCRAP, position, 15000L));
         }

         return markers;
      }
   }

   private static boolean hasCustomMetadata(ItemStack stack) {
      return stack.get(DataComponents.LORE) != null || stack.get(DataComponents.CUSTOM_DATA) != null;
   }

   private static void registerAttributes(String name, Item item, Object... pairs) {
      Holder[] attributes = new Holder[pairs.length / 2];
      double[] values = new double[pairs.length / 2];

      for (byte index = 0; index < pairs.length; index = (byte)(index + 2)) {
         attributes[index / 2] = (Holder)pairs[index];
         values[index / 2] = ((Number)pairs[index + 1]).doubleValue();
      }

      ATTRIBUTE_REQUIREMENTS.put(name, new FuntimeItemCatalog.AttributeRequirement(item, attributes, values));
   }

   private static int getEnchantmentLevel(ItemStack stack, ResourceKey<Enchantment> enchantment) {
      ItemEnchantments enchantments = (ItemEnchantments)stack.get(DataComponents.ENCHANTMENTS);
      if (enchantments == null) {
         return 0;
      } else {
         for (Entry entry : enchantments.entrySet()) {
            if (((Holder)entry.getKey()).is(enchantment)) {
               return entry.getIntValue();
            }
         }

         return 0;
      }
   }

   public static boolean matchesItem(String name, ItemStack stack) {
      if (stack == null || stack.isEmpty()) {
         return false;
      } else if (ENCHANTMENT_REQUIREMENTS.containsKey(name)) {
         return matchesEnchantments(name, stack);
      } else {
         FuntimeItemCatalog.AttributeRequirement requirement = ATTRIBUTE_REQUIREMENTS.get(name);
         return requirement != null ? matchesAttributes(requirement, stack) : hasCustomMetadata(stack);
      }
   }

   private static boolean matchesAttributes(FuntimeItemCatalog.AttributeRequirement requirement, ItemStack stack) {
      if (!stack.is(requirement.item())) {
         return false;
      } else {
         ItemAttributeModifiers modifiers = (ItemAttributeModifiers)stack.get(DataComponents.ATTRIBUTE_MODIFIERS);
         if (modifiers == null) {
            return requirement.attributes().length == 0;
         } else {
            HashMap amounts = new HashMap();
            int count = 0;

            for (net.minecraft.world.item.component.ItemAttributeModifiers.Entry entry : modifiers.modifiers()) {
               count++;
               amounts.put(entry.attribute(), entry.modifier().amount());
            }

            if (count == requirement.attributes().length && amounts.size() == requirement.attributes().length) {
               for (int index = 0; index < requirement.attributes().length; index++) {
                  Double amount = (Double)amounts.get(requirement.attributes()[index]);
                  if (amount == null || Math.abs(amount - requirement.values()[index]) > 1.0E-4) {
                     return false;
                  }
               }

               return true;
            } else {
               return false;
            }
         }
      }
   }

   public static boolean isAuctionTitle(String title) {
      if (title == null) {
         return false;
      } else {
         String normalized = title.replaceAll(TITLE_FORMAT_REGEX, "")
            .replace(' ', ' ')
            .replace('：', ':')
            .replaceAll(TITLE_COLON_WHITESPACE_REGEX, TITLE_COLON_REPLACEMENT)
            .trim()
            .toLowerCase(Locale.ROOT);
         return normalized.contains(AUCTION_RUSSIAN_TITLE)
            || normalized.contains(AUCTION_ENGLISH_TITLE)
            || normalized.contains(SEARCH_RUSSIAN_PREFIX)
            || normalized.contains(SEARCH_ENGLISH_PREFIX)
            || normalized.contains(SEARCH_SHORT_PREFIX)
            || normalized.contains(SEARCH_GLYPH_PREFIX)
            || normalized.contains(MOJIBAKE_TITLE_MARKER)
            || normalized.contains(ALTERNATE_MOJIBAKE_TITLE_MARKER);
      }
   }

   public static long applyDiscount(long price, int percent) {
      double fraction = (double)percent / 100.0;
      long discount = (long)((double)price * fraction);
      return Math.max(1L, price - discount);
   }

   public static long parseAmount(String text) {
      if (text == null) {
         return 0L;
      } else {
         String normalized = text.replace(' ', ' ').toLowerCase(Locale.ROOT).trim();
         long multiplier = 1L;
         if (normalized.contains(MILLION_WORD) || normalized.endsWith(MILLION_LATIN_SUFFIX) || normalized.endsWith(MILLION_CYRILLIC_SUFFIX)) {
            multiplier = 1000000L;
         } else if (normalized.contains(THOUSAND_WORD) || normalized.endsWith(THOUSAND_LATIN_SUFFIX) || normalized.endsWith(THOUSAND_CYRILLIC_SUFFIX)) {
            multiplier = 1000L;
         }

         String digits = normalized.replaceAll(AMOUNT_NON_DIGITS, "");
         if (digits.isEmpty()) {
            return 0L;
         } else {
            try {
               return Math.multiplyExact(Long.parseLong(digits), multiplier);
            } catch (NumberFormatException | ArithmeticException var6) {
               return 0L;
            }
         }
      }
   }

   public static String getSeller(ItemStack stack) {
      if (stack != null && !stack.isEmpty()) {
         ItemLore lore = (ItemLore)stack.getComponents().get(DataComponents.LORE);
         if (lore == null) {
            return null;
         } else {
            for (Component line : lore.lines()) {
               String text = FORMAT_PATTERN.matcher(line.getString()).replaceAll("");
               Matcher matcher = SELLER_PATTERN.matcher(text);
               if (matcher.find()) {
                  return matcher.group(1).trim();
               }
            }

            return null;
         }
      } else {
         return null;
      }
   }

   private FuntimeItemCatalog() {
   }

   public static long getPrice(ItemStack stack) {
      if (stack != null && !stack.isEmpty()) {
         ItemLore lore = (ItemLore)stack.getComponents().get(DataComponents.LORE);
         if (lore == null) {
            return 0L;
         } else {
            for (Component line : lore.lines()) {
               String text = line.getString();
               if (text.contains(PRICE_CURRENCY_MARKER) || text.contains(PRICE_LABEL)) {
                  String digits = text.replaceAll(PRICE_NON_DIGITS, "");
                  if (!digits.isEmpty()) {
                     try {
                        return Long.parseLong(digits);
                     } catch (NumberFormatException var7) {
                        return 0L;
                     }
                  }
               }
            }

            return 0L;
         }
      } else {
         return 0L;
      }
   }

   public static ItemStack createDisplayStack(String name) {
      ItemStack head = getHeadStack(name);
      if (head != null) {
         return head.copy();
      } else {
         Item item = DISPLAY_ITEMS.get(name);
         return item == null ? null : new ItemStack(item);
      }
   }

   public static long parseCooldownSeconds(String text) {
      if (text == null) {
         return -1L;
      } else {
         Matcher matcher = COOLDOWN_PATTERN.matcher(FORMAT_PATTERN.matcher(text).replaceAll(""));
         if (!matcher.find()) {
            return -1L;
         } else {
            try {
               return Long.parseLong(matcher.group(1));
            } catch (NumberFormatException var3) {
               return -1L;
            }
         }
      }
   }

   public static String getHeadTexture(String name) {
      return HEAD_TEXTURES.get(name);
   }

   private static String getSoundId(ClientboundSoundPacket packet) {
      ResourceLocation id = ((SoundEvent)packet.getSound().value()).location();
      return id == null ? "" : id.toString();
   }

   public static ItemStack getHeadStack(String name) {
      if (name == null) {
         return null;
      } else if (HEAD_CACHE.containsKey(name)) {
         return HEAD_CACHE.get(name);
      } else {
         String texture = HEAD_TEXTURES.get(name);
         if (texture == null) {
            HEAD_CACHE.put(name, null);
            return null;
         } else {
            ItemStack stack = new ItemStack(Items.PLAYER_HEAD);
            ArrayListMultimap properties = ArrayListMultimap.create();
            properties.put(TEXTURE_PROPERTY_KEY, new Property(TEXTURE_PROFILE_KEY, texture));
            GameProfile profile = new GameProfile(UUID.randomUUID(), HEAD_PROFILE_NAME, new PropertyMap(properties));
            stack.set(DataComponents.PROFILE, ResolvableProfile.createResolved(profile));
            HEAD_CACHE.put(name, stack);
            return stack;
         }
      }
   }

   public static boolean matchesEnchantments(String name, ItemStack stack) {
      FuntimeItemCatalog.EnchantmentRequirement requirement = ENCHANTMENT_REQUIREMENTS.get(name);
      if (requirement == null) {
         return true;
      } else if (stack != null && !stack.isEmpty() && stack.is(requirement.item())) {
         if (requirement.needGlint() && !stack.isEnchanted()) {
            return false;
         } else {
            for (int index = 0; index < requirement.enchants().length; index++) {
               if (getEnchantmentLevel(stack, requirement.enchants()[index]) < requirement.levels()[index]) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public static long parsePurchasePrice(String message) {
      if (message == null) {
         return -1L;
      } else {
         String prefix = PURCHASE_PREFIX;
         String separator = PURCHASE_PRICE_SEPARATOR;
         int prefixIndex = message.indexOf(prefix);
         int separatorIndex = message.indexOf(separator);
         if (prefixIndex != -1 && separatorIndex != -1) {
            String digits = message.substring(separatorIndex + separator.length()).replaceAll(PURCHASE_NON_DIGITS, "").trim();
            if (digits.isEmpty()) {
               return -1L;
            } else {
               try {
                  return Long.parseLong(digits);
               } catch (NumberFormatException var7) {
                  return -1L;
               }
            }
         } else {
            return -1L;
         }
      }
   }

   public static String normalizeName(String text) {
      return text == null
         ? ""
         : text.replaceAll(NAME_SECTION_FORMAT_REGEX, "")
            .replaceAll(NAME_AMPERSAND_FORMAT_REGEX, "")
            .replaceAll(NAME_BRACKET_REGEX, BRACKET_REPLACEMENT)
            .replaceAll(NAME_DECORATION_REGEX, DECORATION_REPLACEMENT)
            .replace(NAME_PLACEHOLDER, PLACEHOLDER_REPLACEMENT)
            .replaceAll(NAME_WHITESPACE_REGEX, WHITESPACE_REPLACEMENT)
            .trim();
   }

   private static void registerGlintItem(String name, Item item) {
      ENCHANTMENT_REQUIREMENTS.put(name, new FuntimeItemCatalog.EnchantmentRequirement(item, new ResourceKey[0], new int[0], true));
   }

   private static void registerEnchantments(String name, Item item, Object... pairs) {
      ResourceKey[] enchantments = new ResourceKey[pairs.length / 2];
      int[] levels = new int[pairs.length / 2];

      for (byte index = 0; index < pairs.length; index = (byte)(index + 2)) {
         enchantments[index / 2] = (ResourceKey)pairs[index];
         levels[index / 2] = (Integer)pairs[index + 1];
      }

      ENCHANTMENT_REQUIREMENTS.put(name, new FuntimeItemCatalog.EnchantmentRequirement(item, enchantments, levels, false));
   }

   static {
      HEAD_TEXTURES.put(CHAOS_SPHERE_HEAD_NAME, CHAOS_SPHERE_HEAD_TEXTURE);
      HEAD_TEXTURES.put(TITAN_SPHERE_HEAD_NAME, TITAN_SPHERE_HEAD_TEXTURE);
      HEAD_TEXTURES.put(ARES_SPHERE_HEAD_NAME, ARES_SPHERE_HEAD_TEXTURE);
      HEAD_TEXTURES.put(BEAST_SPHERE_HEAD_NAME, BEAST_SPHERE_HEAD_TEXTURE);
      HEAD_TEXTURES.put(HYDRA_SPHERE_HEAD_NAME, HYDRA_SPHERE_HEAD_TEXTURE);
      HEAD_TEXTURES.put(ICARUS_SPHERE_HEAD_NAME, ICARUS_SPHERE_HEAD_TEXTURE);
      HEAD_TEXTURES.put(ERIDA_SPHERE_HEAD_NAME, ERIDA_SPHERE_HEAD_TEXTURE);
      HEAD_TEXTURES.put(SATYR_SPHERE_HEAD_NAME, SATYR_SPHERE_HEAD_TEXTURE);
      DISPLAY_ITEMS.put(DISORIENTATION_DISPLAY_NAME, Items.ENDER_EYE);
      DISPLAY_ITEMS.put(REVEALING_DUST_DISPLAY_NAME, Items.SUGAR);
      DISPLAY_ITEMS.put(GOD_AURA_DISPLAY_NAME, Items.PHANTOM_MEMBRANE);
      DISPLAY_ITEMS.put(TRAP_DISPLAY_NAME, Items.NETHERITE_SCRAP);
      DISPLAY_ITEMS.put(LAYER_DISPLAY_NAME, Items.DRIED_KELP);
      DISPLAY_ITEMS.put(FREEZING_SNOWBALL_DISPLAY_NAME, Items.SNOWBALL);
      DISPLAY_ITEMS.put(SLEEPING_POTION_DISPLAY_NAME, Items.SPLASH_POTION);
      DISPLAY_ITEMS.put(HOLY_WATER_DISPLAY_NAME, Items.SPLASH_POTION);
      DISPLAY_ITEMS.put(FIRECRACKER_DISPLAY_NAME, Items.SPLASH_POTION);
      DISPLAY_ITEMS.put(ASSASSIN_POTION_DISPLAY_NAME, Items.SPLASH_POTION);
      DISPLAY_ITEMS.put(WRATH_POTION_DISPLAY_NAME, Items.SPLASH_POTION);
      DISPLAY_ITEMS.put(PALADIN_POTION_DISPLAY_NAME, Items.SPLASH_POTION);
      DISPLAY_ITEMS.put(RADIATION_POTION_DISPLAY_NAME, Items.SPLASH_POTION);
      DISPLAY_ITEMS.put(DEMON_TALISMAN_DISPLAY_NAME, Items.TOTEM_OF_UNDYING);
      DISPLAY_ITEMS.put(PUNISHER_TALISMAN_DISPLAY_NAME, Items.TOTEM_OF_UNDYING);
      DISPLAY_ITEMS.put(CRUSHER_TALISMAN_DISPLAY_NAME, Items.TOTEM_OF_UNDYING);
      DISPLAY_ITEMS.put(DARKNESS_TALISMAN_DISPLAY_NAME, Items.TOTEM_OF_UNDYING);
      DISPLAY_ITEMS.put(DISCORD_TALISMAN_DISPLAY_NAME, Items.TOTEM_OF_UNDYING);
      DISPLAY_ITEMS.put(SARA_TALISMAN_DISPLAY_NAME, Items.TOTEM_OF_UNDYING);
      DISPLAY_ITEMS.put(SARAS_TALISMAN_DISPLAY_NAME, Items.TOTEM_OF_UNDYING);
      DISPLAY_ITEMS.put(TYRANT_TALISMAN_DISPLAY_NAME, Items.TOTEM_OF_UNDYING);
      DISPLAY_ITEMS.put(RAGE_TALISMAN_DISPLAY_NAME, Items.TOTEM_OF_UNDYING);
      DISPLAY_ITEMS.put(GOD_TOUCH_DISPLAY_NAME, Items.GOLDEN_PICKAXE);
      DISPLAY_ITEMS.put(BLOCK_DAMAGER_DISPLAY_NAME, Items.JIGSAW);
      DISPLAY_ITEMS.put(MEGA_BULLDOZER_DISPLAY_NAME, Items.NETHERITE_PICKAXE);
      DISPLAY_ITEMS.put(FIRE_TORNADO_DISPLAY_NAME, Items.FIRE_CHARGE);
      DISPLAY_ITEMS.put(CURSED_SOUL_DISPLAY_NAME, Items.SOUL_LANTERN);
      DISPLAY_ITEMS.put(SPHERE_LOCKPICK_DISPLAY_NAME, Items.TRIPWIRE_HOOK);
      DISPLAY_ITEMS.put(UNBREAKABLE_ELYTRA_DISPLAY_NAME, Items.ELYTRA);
      DISPLAY_ITEMS.put(BEACON_DISPLAY_NAME, Items.BEACON);
      DISPLAY_ITEMS.put(SILVER_DISPLAY_NAME, Items.IRON_NUGGET);
      DISPLAY_ITEMS.put(DRAGON_SKIN_DISPLAY_NAME, Items.PAPER);
      DISPLAY_ITEMS.put(CRUSHER_HELMET_DISPLAY_NAME, Items.NETHERITE_HELMET);
      DISPLAY_ITEMS.put(CRUSHER_CHESTPLATE_DISPLAY_NAME, Items.NETHERITE_CHESTPLATE);
      DISPLAY_ITEMS.put(CRUSHER_LEGGINGS_DISPLAY_NAME, Items.NETHERITE_LEGGINGS);
      DISPLAY_ITEMS.put(CRUSHER_BOOTS_DISPLAY_NAME, Items.NETHERITE_BOOTS);
      DISPLAY_ITEMS.put(CRUSHER_SWORD_DISPLAY_NAME, Items.NETHERITE_SWORD);
      DISPLAY_ITEMS.put(CRUSHER_PICKAXE_DISPLAY_NAME, Items.NETHERITE_PICKAXE);
      DISPLAY_ITEMS.put(CRUSHER_MACE_DISPLAY_NAME, Items.MACE);
      DISPLAY_ITEMS.put(CRUSHER_TRIDENT_DISPLAY_NAME, Items.TRIDENT);
      DISPLAY_ITEMS.put(CRUSHER_BOW_DISPLAY_NAME, Items.BOW);
      DISPLAY_ITEMS.put(CRUSHER_CROSSBOW_DISPLAY_NAME, Items.CROSSBOW);
      DISPLAY_ITEMS.put(CRUSHER_FISHING_ROD_DISPLAY_NAME, Items.FISHING_ROD);
      DISPLAY_ITEMS.put(CRUSHER_ELYTRA_DISPLAY_NAME, Items.ELYTRA);
      DISPLAY_ITEMS.put(EXPERIENCE_15_DISPLAY_NAME, Items.EXPERIENCE_BOTTLE);
      DISPLAY_ITEMS.put(EXPERIENCE_30_DISPLAY_NAME, Items.EXPERIENCE_BOTTLE);
      DISPLAY_ITEMS.put(EXPERIENCE_45_DISPLAY_NAME, Items.EXPERIENCE_BOTTLE);
      DISPLAY_ITEMS.put(EXPERIENCE_50_DISPLAY_NAME, Items.EXPERIENCE_BOTTLE);
      registerEnchantments(
         CRUSHER_HELMET_ENCHANTED_NAME,
         Items.NETHERITE_HELMET,
         Enchantments.UNBREAKING,
         5,
         Enchantments.MENDING,
         1,
         Enchantments.FIRE_PROTECTION,
         5,
         Enchantments.PROJECTILE_PROTECTION,
         5,
         Enchantments.BLAST_PROTECTION,
         5,
         Enchantments.AQUA_AFFINITY,
         1,
         Enchantments.RESPIRATION,
         3,
         Enchantments.PROTECTION,
         5
      );
      registerEnchantments(
         CRUSHER_CHESTPLATE_ENCHANTED_NAME,
         Items.NETHERITE_CHESTPLATE,
         Enchantments.BLAST_PROTECTION,
         5,
         Enchantments.MENDING,
         1,
         Enchantments.FIRE_PROTECTION,
         5,
         Enchantments.PROJECTILE_PROTECTION,
         5,
         Enchantments.PROTECTION,
         5,
         Enchantments.UNBREAKING,
         5
      );
      registerEnchantments(
         CRUSHER_LEGGINGS_ENCHANTED_NAME,
         Items.NETHERITE_LEGGINGS,
         Enchantments.BLAST_PROTECTION,
         5,
         Enchantments.MENDING,
         1,
         Enchantments.FIRE_PROTECTION,
         5,
         Enchantments.PROJECTILE_PROTECTION,
         5,
         Enchantments.PROTECTION,
         5,
         Enchantments.UNBREAKING,
         5
      );
      registerEnchantments(
         CRUSHER_BOOTS_ENCHANTED_NAME,
         Items.NETHERITE_BOOTS,
         Enchantments.MENDING,
         1,
         Enchantments.FIRE_PROTECTION,
         5,
         Enchantments.DEPTH_STRIDER,
         3,
         Enchantments.PROJECTILE_PROTECTION,
         5,
         Enchantments.FEATHER_FALLING,
         4,
         Enchantments.SOUL_SPEED,
         3,
         Enchantments.BLAST_PROTECTION,
         5,
         Enchantments.PROTECTION,
         5,
         Enchantments.UNBREAKING,
         5
      );
      registerEnchantments(
         CRUSHER_SWORD_ENCHANTED_NAME,
         Items.NETHERITE_SWORD,
         Enchantments.UNBREAKING,
         5,
         Enchantments.MENDING,
         1,
         Enchantments.SMITE,
         7,
         Enchantments.SWEEPING_EDGE,
         3,
         Enchantments.FIRE_ASPECT,
         2,
         Enchantments.BANE_OF_ARTHROPODS,
         7,
         Enchantments.SHARPNESS,
         7,
         Enchantments.LOOTING,
         5
      );
      registerEnchantments(
         CRUSHER_PICKAXE_ENCHANTED_NAME,
         Items.NETHERITE_PICKAXE,
         Enchantments.UNBREAKING,
         5,
         Enchantments.MENDING,
         1,
         Enchantments.EFFICIENCY,
         10,
         Enchantments.FORTUNE,
         5
      );
      registerEnchantments(
         CRUSHER_MACE_ENCHANTED_NAME,
         Items.MACE,
         Enchantments.SHARPNESS,
         7,
         Enchantments.SMITE,
         7,
         Enchantments.BANE_OF_ARTHROPODS,
         7,
         Enchantments.DENSITY,
         5,
         Enchantments.BREACH,
         3,
         Enchantments.SWEEPING_EDGE,
         3,
         Enchantments.FIRE_ASPECT,
         2,
         Enchantments.LOOTING,
         5,
         Enchantments.UNBREAKING,
         5,
         Enchantments.MENDING,
         1
      );
      registerEnchantments(
         CRUSHER_TRIDENT_ENCHANTED_NAME,
         Items.TRIDENT,
         Enchantments.UNBREAKING,
         5,
         Enchantments.MENDING,
         1,
         Enchantments.CHANNELING,
         1,
         Enchantments.FIRE_ASPECT,
         2,
         Enchantments.IMPALING,
         5,
         Enchantments.SHARPNESS,
         7,
         Enchantments.LOYALTY,
         3
      );
      registerEnchantments(
         CRUSHER_CROSSBOW_ENCHANTED_NAME,
         Items.CROSSBOW,
         Enchantments.QUICK_CHARGE,
         3,
         Enchantments.MENDING,
         1,
         Enchantments.PIERCING,
         5,
         Enchantments.UNBREAKING,
         3,
         Enchantments.MULTISHOT,
         1
      );
      registerGlintItem(CRUSHER_BOW_GLINT_NAME, Items.BOW);
      registerGlintItem(CRUSHER_ELYTRA_GLINT_NAME, Items.ELYTRA);
      registerGlintItem(CRUSHER_FISHING_ROD_GLINT_NAME, Items.FISHING_ROD);
      registerAttributes(
         CHAOS_SPHERE_ATTRIBUTE_NAME,
         Items.PLAYER_HEAD,
         Attributes.ATTACK_DAMAGE,
         2.5,
         Attributes.MOVEMENT_SPEED,
         0.07,
         Attributes.ATTACK_SPEED,
         0.13,
         Attributes.ARMOR,
         1.5,
         Attributes.MAX_HEALTH,
         -4.0,
         Attributes.GRAVITY,
         0.09
      );
      registerAttributes(
         TITAN_SPHERE_ATTRIBUTE_NAME, Items.PLAYER_HEAD, Attributes.ARMOR, 2.5, Attributes.ARMOR_TOUGHNESS, 2.5, Attributes.MOVEMENT_SPEED, -0.15
      );
      registerAttributes(ARES_SPHERE_ATTRIBUTE_NAME, Items.PLAYER_HEAD, Attributes.ATTACK_DAMAGE, 6.0, Attributes.ARMOR, -2.0, Attributes.MAX_HEALTH, -2.0);
      registerAttributes(
         BEAST_SPHERE_ATTRIBUTE_NAME,
         Items.PLAYER_HEAD,
         Attributes.ARMOR,
         1.0,
         Attributes.MAX_HEALTH,
         4.0,
         Attributes.MOVEMENT_SPEED,
         0.1,
         Attributes.ATTACK_SPEED,
         0.1
      );
      registerAttributes(
         HYDRA_SPHERE_ATTRIBUTE_NAME,
         Items.PLAYER_HEAD,
         Attributes.ARMOR,
         2.0,
         Attributes.MAX_HEALTH,
         4.0,
         Attributes.SUBMERGED_MINING_SPEED,
         0.5,
         Attributes.OXYGEN_BONUS,
         0.5
      );
      registerAttributes(ICARUS_SPHERE_ATTRIBUTE_NAME, Items.PLAYER_HEAD, Attributes.ATTACK_DAMAGE, 2.0, Attributes.MAX_HEALTH, 2.0);
      registerAttributes(
         ERIDA_SPHERE_ATTRIBUTE_NAME, Items.PLAYER_HEAD, Attributes.LUCK, 1.0, Attributes.MAX_HEALTH, 2.0, Attributes.BLOCK_INTERACTION_RANGE, 1.0
      );
      registerAttributes(
         SATYR_SPHERE_ATTRIBUTE_NAME, Items.PLAYER_HEAD, Attributes.ATTACK_DAMAGE, 2.0, Attributes.JUMP_STRENGTH, -0.1, Attributes.ATTACK_SPEED, 0.15
      );
      registerAttributes(DEMON_TALISMAN_ATTRIBUTE_NAME, Items.TOTEM_OF_UNDYING, Attributes.ATTACK_DAMAGE, 2.5, Attributes.ATTACK_SPEED, 0.1);
      registerAttributes(
         PUNISHER_TALISMAN_ATTRIBUTE_NAME, Items.TOTEM_OF_UNDYING, Attributes.ATTACK_DAMAGE, 7.0, Attributes.MAX_HEALTH, -4.0, Attributes.MOVEMENT_SPEED, 0.1
      );
      registerAttributes(DARKNESS_TALISMAN_ATTRIBUTE_NAME, Items.TOTEM_OF_UNDYING, Attributes.ARMOR, 1.5, Attributes.MAX_HEALTH, 1.5);
      registerAttributes(RAGE_TALISMAN_ATTRIBUTE_NAME, Items.TOTEM_OF_UNDYING, Attributes.ATTACK_DAMAGE, 5.0, Attributes.MAX_HEALTH, -4.0);
      registerAttributes(
         TYRANT_TALISMAN_ATTRIBUTE_NAME, Items.TOTEM_OF_UNDYING, Attributes.ATTACK_DAMAGE, 2.0, Attributes.ARMOR, 2.0, Attributes.MAX_HEALTH, -4.0
      );
      registerAttributes(
         CRUSHER_TALISMAN_ATTRIBUTE_NAME,
         Items.TOTEM_OF_UNDYING,
         Attributes.MAX_HEALTH,
         4.0,
         Attributes.ATTACK_DAMAGE,
         3.0,
         Attributes.ARMOR_TOUGHNESS,
         2.0,
         Attributes.ARMOR,
         2.0
      );
      registerAttributes(
         DISCORD_TALISMAN_ATTRIBUTE_NAME,
         Items.TOTEM_OF_UNDYING,
         Attributes.ATTACK_DAMAGE,
         4.0,
         Attributes.MAX_HEALTH,
         2.0,
         Attributes.MOVEMENT_SPEED,
         0.1,
         Attributes.ATTACK_SPEED,
         0.1,
         Attributes.ARMOR,
         -3.0
      );
      registerAttributes(SARA_TALISMAN_ATTRIBUTE_NAME, Items.TOTEM_OF_UNDYING, Attributes.MAX_HEALTH, 2.0);
      registerAttributes(SARAS_TALISMAN_ATTRIBUTE_NAME, Items.TOTEM_OF_UNDYING, Attributes.MAX_HEALTH, 2.0);
   }

   private static record AttributeRequirement(Item item, Holder<Attribute>[] attributes, double[] values) {
   }

   private static record EnchantmentRequirement(Item item, ResourceKey<Enchantment>[] enchants, int[] levels, boolean needGlint) {
   }

   public static record SoundMarker(Item item, Vec3 position, long durationMs) {
   }
}
