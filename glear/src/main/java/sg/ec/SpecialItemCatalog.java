package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import net.minecraft.core.Holder;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public final class SpecialItemCatalog implements MinecraftAccess {
   private static final String ащ2 = new String("§.");
   private static final String ащ6 = new String("\\s+");
   private static final String ащ8 = new String("\\[\\d+x\\d+]");
   private static final String ащю = new String("⚡");
   private static final String ащм = new String("xxx");
   private static final String ащь = new String("[");
   private static final String ащи = new String("]");
   private static final String аще = new String("★");
   private static final String ащМ = new String("§.");
   private static final String ащч = new String("\\s+");
   private static final String ащп = new String("i");
   private static final String ащЫ = new String("ii");
   private static final String ащ诶 = new String("iii");
   private static final String ащБ = new String("iv");
   private static final String ащ西 = new String("v");
   private static final String ащК = new String("vi");
   private static final String ащ弟 = new String("vii");
   private static final String ащО = new String("viii");
   private static final String ащВ = new String("ix");
   private static final String ащЬ = new String("x");
   private static final String ащУ = new String("[^0-9]");
   private static final String ащб = new String("[★] Хлопушка");
   private static final String ащС = new String("[★] Святая вода");
   private static final String ащд = new String("[★] Зелье Гнева");
   private static final String ащИ = new String("[★] Зелье Палладина");
   private static final String ащ9 = new String("[★] Зелье Ассасина");
   private static final String ащк = new String("[★] Зелье Радиации");
   private static final String ащ3 = new String("[★] Снотворное");
   private static final String ащ衣 = new String("[★] Талисман Крушителя");
   private static final String ащ0 = new String("[★] Талисман Раздора");
   private static final double ащХ = 4.0;
   private static final double ащ1 = 3.0;
   private static final double ащн = 2.0;
   private static final double ащ_ = 2.0;
   private static final String а7Е = new String("[★] Талисман Тирана");
   private static final double ащу = 4.0;
   private static final double ащI = 2.0;
   private static final double ащы = 0.10000001817743467;
   private static final double ащш = 0.10000001817743467;
   private static final double ащц = -3.0;
   private static final String а7а = new String("[★] Талисман Ярости");
   private static final double а7З = 2.0;
   private static final double а7Н = 2.0;
   private static final double а7Щ = -4.0;
   private static final String а7必 = new String("[★] Талисман Вихря");
   private static final double а7с = 5.0;
   private static final double а7х = -4.0;
   private static final String а7Д = new String("[★] Талисман Мрака");
   private static final double а7П = 2.0;
   private static final double а7ф = 0.1500000347540806;
   private static final double а7л = 0.1500000347540806;
   private static final String а7з = new String("[★] Талисман Демона");
   private static final double а7Ш = 1.5;
   private static final double а7Р = 1.5;
   private static final String а7т = new String("[★] Талисман Карателя xxx");
   private static final double а7р = 2.5;
   private static final double а7Г = 0.10000001817743467;
   private static final String а7Э = new String("[★] Сфера Хаоса");
   private static final double а7А = 7.0;
   private static final double а7г = -4.0;
   private static final double а7Ж = 0.10000001817743467;
   private static final String а7Т = new String("[★] Сфера Сатира");
   private static final double а7Й = -4.0;
   private static final double а7Ф = 1.5;
   private static final double а7Ю = 2.5;
   private static final double а7ъ = 0.07000004566537438;
   private static final double а7Л = 0.13000000024761527;
   private static final double а7O = 0.09000001839414021;
   private static final String а7щ = new String("[★] Сфера Бестии");
   private static final double а7Ч = 2.0;
   private static final double а7в = -0.10000000768432185;
   private static final double а7ж = 0.1500000347540806;
   private static final String а7Ъ = new String("[★] Сфера Ареса");
   private static final double а77 = 4.0;
   private static final double а7l = 0.10000001817743467;
   private static final double а7о = 0.10000001817743467;
   private static final String а74 = new String("[★] Сфера Гидры");
   private static final double а7й = 6.0;
   private static final double а7Я = -2.0;
   private static final double а7Ц = -2.0;
   private static final String а76 = new String("[★] Сфера Икара");
   private static final double а7я = 4.0;
   private static final double а75 = 2.0;
   private static final double а7э = 0.5;
   private static final double а72 = 0.5;
   private static final String а7м = new String("[★] Сфера Эрида");
   private static final double а78 = 2.0;
   private static final double а7ю = 2.0;
   private static final String а7и = new String("[★] Сфера Титана");
   private static final double а7ь = 2.0;
   private static final String а7п = new String("[★] Трапка");
   private static final double а7е = 2.5;
   private static final double а7М = 2.5;
   private static final double а7ч = -0.15000007945819008;
   private static final String а7Ы = new String("Каст: Нерушимая клетка");
   private static final String а7诶 = new String("[★] Явная пыль");
   private static final String а7Б = new String("Каст: Световая вспышка");
   private static final String а7西 = new String("[★] Снежок заморозка");
   private static final String а7К = new String("Каст: Ледяная сфера");
   private static final String а7弟 = new String("[★] Божья аура");
   private static final String а7О = new String("Каст: Божественная аура");
   private static final String а7В = new String("[★] Дезориентация");
   private static final String а7Ь = new String("Каст: Звуковая волна");
   private static final String а7У = new String("[★] Пласт");
   private static final String а7б = new String("Каст: Нерушимая стена");
   private static final String а7С = new String("xxx Меч Крушителя xxx");
   private static final String а7д = new String("[★] Оригинальный предмет");
   private static final String а7И = new String("Опытный");
   private static final String а79 = new String("Вампиризм");
   private static final String а7к = new String("Окисление");
   private static final String а73 = new String("Яд");
   private static final String а7衣 = new String("Детекция");
   private static final String а7Х = new String("xxx Булава Крушителя xxx");
   private static final String а71 = new String("[★] Оригинальный предмет");
   private static final String а7н = new String("Опытный");
   private static final String а7_ = new String("Вампиризм");
   private static final String а70 = new String("Окисление");
   private static final String а7у = new String("Яд");
   private static final String а7I = new String("Детекция");
   private static final String а7ы = new String("xxx Трезубец Крушителя xxx");
   private static final String а7ш = new String("[★] Оригинальный предмет");
   private static final String а7ц = new String("Скаут");
   private static final String аlЕ = new String("Ступор");
   private static final String аlЗ = new String("Притяжение");
   private static final String аlН = new String("Возвращение");
   private static final String аlЩ = new String("Подрывник");
   private static final String аlа = new String("xxx Кирка Крушителя xxx");
   private static final String аlс = new String("[★] Оригинальный предмет");
   private static final String аlх = new String("Бульдозер");
   private static final String аl必 = new String("Опытный");
   private static final String аlП = new String("Магнит");
   private static final String аlф = new String("Авто-Плавка");
   private static final String аlл = new String("Паутина");
   private static final String аlД = new String("Пингер");
   private static final String аlШ = new String("xxx Арбалет Крушителя xxx");
   private static final String аlР = new String("[★] Оригинальный предмет");
   private static final String аlз = new String("xxx Шлем Крушителя xxx");
   private static final String аlр = new String("xxx Нагрудник Крушителя xxx");
   private static final String аlГ = new String("xxx Поножи Крушителя xxx");
   private static final String аlт = new String("xxx Ботинки Крушителя xxx");
   private static final String аlА = new String("[★] Отмычка к Сферам");
   private static final String аlг = new String("С Сферами");
   private static final String аlЖ = new String("[★] Божье касание");
   private static final String аlЭ = new String("Может добыть спавнер");
   private static final String аlЙ = new String("[★] Мощный удар");
   private static final String аlФ = new String("Может разрушить бедрок");
   private static final String аlЮ = new String("Обычный мист");
   private static final String аlъ = new String("Уровень лута: Обычный");
   private static final String аlЛ = new String("Богатый мист");
   private static final String аlO = new String("Уровень лута: Богатый");
   private static final String аlТ = new String("Легендарный мист");
   private static final String аlЧ = new String("Уровень лута: Легендарный");
   private static final String аlв = new String("[★] Неизбежный скин");
   private static final String аlж = new String("получаете Неизбежный скин");
   private static final String аlщ = new String("[★] Драконий скин");
   private static final String аl7 = new String("получаете Драконий скин");
   private static final String аll = new String("[★] Прогрузчик чанков [1x1]");
   private static final String аlо = new String("прогружаемой области (1x1)");
   private static final String аlЪ = new String("[★] Прогрузчик чанков [3x3]");
   private static final String аlй = new String("прогружаемой области (3x3)");
   private static final String аlЯ = new String("[★] Прогрузчик чанков [5x5]");
   private static final String аlЦ = new String("прогружаемой области (5x5)");
   private static final String аl4 = new String("[★] Регион 25x25");
   private static final String аlя = new String("Размер: 25x25 блоков");
   private static final String аl5 = new String("[★] Аирдроп");
   private static final String аlэ = new String("призыва Аирдропа");
   private static final String аl2 = new String("[★] Блок дамагер");
   private static final String аl6 = new String("Каст: Нанесение урона");
   private static final String аl8 = new String("[⚡] Модификатор полёта");
   private static final String аlю = new String("Доступ к /fly");
   private static final String аlм = new String("[⚡] Модификатор починки");
   private static final String аlь = new String("Доступ к /fix");
   private static final String аlи = new String("[★] Ключ от кейса с Привилегиями");
   private static final String аlе = new String("Открывает: Кейс с Привилегиями");
   private static final String аlМ = new String("[★] Ключ от кейса с Токенами");
   private static final String аlч = new String("Открывает: Кейс с Токенами");
   private static final String аlп = new String("[★] Вайт");
   private static final String аlЫ = new String("в 10 раз сильнее обычного");
   private static final String аl诶 = new String("способен взорвать обсидиан");
   private static final String аlБ = new String("[★] Блэк");
   private static final String аl西 = new String("способен взорвать обсидиан");
   private static final String аlК = new String("Кровавая стрела");
   private static final String аl弟 = new String("Стрела обледенения");
   private static final String аlО = new String("Мучительная стрела");
   private static final String аlВ = new String("Золотое яблоко");
   private static final String аlЬ = new String("Чарка");
   private static final String аlУ = new String("Спавнер");
   private static final String аlб = new String("Изумрудная руда");
   private static final String аlС = new String("Голова дракона");
   private static final String аlд = new String("Яйцо дракона");
   private static final String аlИ = new String("Элитры");
   private static final String аl9 = new String("Маяк");
   private static final String аlк = new String("Яйцо призыва крестьянина");
   private static final String аl3 = new String("Яйцо призыва эндермена");
   private static final String аl衣 = new String("Отделка незеритовая");
   private static final String аlХ = new String("Алмаз");
   private static final String аl1 = new String("Звезда Незера");
   private static final String аlн = new String("Древние обломки");
   private static final String аl_ = new String("Незеритовый слиток");
   public static final List<SpecialItemCatalog.CatalogItem> З0 = List.of(
      method_35(
         ащб,
         Items.SPLASH_POTION,
         method_35(MobEffects.SLOWNESS, 10, 200),
         method_35(MobEffects.SPEED, 5, 300),
         method_35(MobEffects.BLINDNESS, 10, 100),
         method_35(MobEffects.GLOWING, 1, 3600)
      ),
      method_35(
         ащС,
         Items.SPLASH_POTION,
         method_35(MobEffects.REGENERATION, 2, 900),
         method_35(MobEffects.INVISIBILITY, 2, 12000),
         method_35(MobEffects.INSTANT_HEALTH, 2, 0)
      ),
      method_35(ащд, Items.SPLASH_POTION, method_35(MobEffects.STRENGTH, 5, 600), method_35(MobEffects.SLOWNESS, 4, 600)),
      method_35(
         ащИ,
         Items.SPLASH_POTION,
         method_35(MobEffects.RESISTANCE, 1, 12000),
         method_35(MobEffects.FIRE_RESISTANCE, 1, 12000),
         method_35(MobEffects.HEALTH_BOOST, 3, 1200),
         method_35(MobEffects.INVISIBILITY, 1, 18000)
      ),
      method_35(
         ащ9,
         Items.SPLASH_POTION,
         method_35(MobEffects.STRENGTH, 4, 1200),
         method_35(MobEffects.SPEED, 3, 6000),
         method_35(MobEffects.HASTE, 1, 1200),
         method_35(MobEffects.INSTANT_DAMAGE, 2, 0)
      ),
      method_35(
         ащк,
         Items.SPLASH_POTION,
         method_35(MobEffects.POISON, 2, 300),
         method_35(MobEffects.WITHER, 2, 300),
         method_35(MobEffects.SLOWNESS, 3, 300),
         method_35(MobEffects.HUNGER, 5, 300),
         method_35(MobEffects.GLOWING, 1, 300)
      ),
      method_35(
         ащ3,
         Items.SPLASH_POTION,
         method_35(MobEffects.WEAKNESS, 2, 1800),
         method_35(MobEffects.MINING_FATIGUE, 2, 200),
         method_35(MobEffects.WITHER, 3, 1800),
         method_35(MobEffects.BLINDNESS, 1, 200)
      ),
      method_35(
         ащ衣,
         Items.TOTEM_OF_UNDYING,
         method_35(Attributes.MAX_HEALTH, 4.0, Operation.ADD_VALUE),
         method_35(Attributes.ATTACK_DAMAGE, 3.0, Operation.ADD_VALUE),
         method_35(Attributes.ARMOR_TOUGHNESS, 2.0, Operation.ADD_VALUE),
         method_35(Attributes.ARMOR, 2.0, Operation.ADD_VALUE)
      ),
      method_35(
         ащ0,
         Items.TOTEM_OF_UNDYING,
         method_35(Attributes.ATTACK_DAMAGE, 4.0, Operation.ADD_VALUE),
         method_35(Attributes.MAX_HEALTH, 2.0, Operation.ADD_VALUE),
         method_35(Attributes.MOVEMENT_SPEED, 0.10000001817743467, Operation.ADD_MULTIPLIED_BASE),
         method_35(Attributes.ATTACK_SPEED, 0.10000001817743467, Operation.ADD_MULTIPLIED_BASE),
         method_35(Attributes.ARMOR, -3.0, Operation.ADD_VALUE)
      ),
      method_35(
         а7Е,
         Items.TOTEM_OF_UNDYING,
         method_35(Attributes.ATTACK_DAMAGE, 2.0, Operation.ADD_VALUE),
         method_35(Attributes.ARMOR, 2.0, Operation.ADD_VALUE),
         method_35(Attributes.MAX_HEALTH, -4.0, Operation.ADD_VALUE)
      ),
      method_35(
         а7а,
         Items.TOTEM_OF_UNDYING,
         method_35(Attributes.ATTACK_DAMAGE, 5.0, Operation.ADD_VALUE),
         method_35(Attributes.MAX_HEALTH, -4.0, Operation.ADD_VALUE)
      ),
      method_35(
         а7必,
         Items.TOTEM_OF_UNDYING,
         method_35(Attributes.MAX_HEALTH, 2.0, Operation.ADD_VALUE),
         method_35(Attributes.MOVEMENT_SPEED, 0.1500000347540806, Operation.ADD_MULTIPLIED_BASE),
         method_35(Attributes.ATTACK_SPEED, 0.1500000347540806, Operation.ADD_MULTIPLIED_BASE)
      ),
      method_35(а7Д, Items.TOTEM_OF_UNDYING, method_35(Attributes.ARMOR, 1.5, Operation.ADD_VALUE), method_35(Attributes.MAX_HEALTH, 1.5, Operation.ADD_VALUE)),
      method_35(
         а7з,
         Items.TOTEM_OF_UNDYING,
         method_35(Attributes.ATTACK_DAMAGE, 2.5, Operation.ADD_VALUE),
         method_35(Attributes.ATTACK_SPEED, 0.10000001817743467, Operation.ADD_MULTIPLIED_BASE)
      ),
      method_35(
         а7т,
         Items.TOTEM_OF_UNDYING,
         method_35(Attributes.ATTACK_DAMAGE, 7.0, Operation.ADD_VALUE),
         method_35(Attributes.MAX_HEALTH, -4.0, Operation.ADD_VALUE),
         method_35(Attributes.MOVEMENT_SPEED, 0.10000001817743467, Operation.ADD_MULTIPLIED_BASE)
      ),
      method_35(
         а7Э,
         Items.PLAYER_HEAD,
         method_35(Attributes.MAX_HEALTH, -4.0, Operation.ADD_VALUE),
         method_35(Attributes.ARMOR, 1.5, Operation.ADD_VALUE),
         method_35(Attributes.ATTACK_DAMAGE, 2.5, Operation.ADD_VALUE),
         method_35(Attributes.MOVEMENT_SPEED, 0.07000004566537438, Operation.ADD_MULTIPLIED_BASE),
         method_35(Attributes.ATTACK_SPEED, 0.13000000024761527, Operation.ADD_MULTIPLIED_BASE),
         method_35(Attributes.GRAVITY, 0.09000001839414021, Operation.ADD_MULTIPLIED_BASE)
      ),
      method_35(
         а7Т,
         Items.PLAYER_HEAD,
         method_35(Attributes.ATTACK_DAMAGE, 2.0, Operation.ADD_VALUE),
         method_35(Attributes.JUMP_STRENGTH, -0.10000000768432185, Operation.ADD_MULTIPLIED_BASE),
         method_35(Attributes.ATTACK_SPEED, 0.1500000347540806, Operation.ADD_MULTIPLIED_BASE)
      ),
      method_35(
         а7щ,
         Items.PLAYER_HEAD,
         method_35(Attributes.ARMOR, 1.0, Operation.ADD_VALUE),
         method_35(Attributes.MAX_HEALTH, 4.0, Operation.ADD_VALUE),
         method_35(Attributes.MOVEMENT_SPEED, 0.10000001817743467, Operation.ADD_MULTIPLIED_BASE),
         method_35(Attributes.ATTACK_SPEED, 0.10000001817743467, Operation.ADD_MULTIPLIED_BASE)
      ),
      method_35(
         а7Ъ,
         Items.PLAYER_HEAD,
         method_35(Attributes.ATTACK_DAMAGE, 6.0, Operation.ADD_VALUE),
         method_35(Attributes.ARMOR, -2.0, Operation.ADD_VALUE),
         method_35(Attributes.MAX_HEALTH, -2.0, Operation.ADD_VALUE)
      ),
      method_35(
         а74,
         Items.PLAYER_HEAD,
         method_35(Attributes.MAX_HEALTH, 4.0, Operation.ADD_VALUE),
         method_35(Attributes.ARMOR, 2.0, Operation.ADD_VALUE),
         method_35(Attributes.SUBMERGED_MINING_SPEED, 0.5, Operation.ADD_MULTIPLIED_BASE),
         method_35(Attributes.OXYGEN_BONUS, 0.5, Operation.ADD_MULTIPLIED_BASE)
      ),
      method_35(
         а76, Items.PLAYER_HEAD, method_35(Attributes.ATTACK_DAMAGE, 2.0, Operation.ADD_VALUE), method_35(Attributes.MAX_HEALTH, 2.0, Operation.ADD_VALUE)
      ),
      method_35(
         а7м,
         Items.PLAYER_HEAD,
         method_35(Attributes.LUCK, 1.0, Operation.ADD_VALUE),
         method_35(Attributes.MAX_HEALTH, 2.0, Operation.ADD_VALUE),
         method_35(Attributes.BLOCK_INTERACTION_RANGE, 1.0, Operation.ADD_VALUE)
      ),
      method_35(
         а7и,
         Items.PLAYER_HEAD,
         method_35(Attributes.ARMOR, 2.5, Operation.ADD_VALUE),
         method_35(Attributes.ARMOR_TOUGHNESS, 2.5, Operation.ADD_VALUE),
         method_35(Attributes.MOVEMENT_SPEED, -0.15000007945819008, Operation.ADD_MULTIPLIED_BASE)
      ),
      method_35(а7п, Items.NETHERITE_SCRAP, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(а7Ы)),
      method_35(а7诶, Items.SUGAR, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(а7Б)),
      method_35(а7西, Items.SNOWBALL, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(а7К)),
      method_35(а7弟, Items.PHANTOM_MEMBRANE, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(а7О)),
      method_35(а7В, Items.ENDER_EYE, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(а7Ь)),
      method_35(а7У, Items.DRIED_KELP, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(а7б)),
      method_35(
         а7С,
         Items.NETHERITE_SWORD,
         List.of(),
         List.of(Ъ(Enchantments.KNOCKBACK, 0)),
         List.of(
            method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(а7д),
            method_35(а7И, 3),
            method_35(а79, 2),
            method_35(а7к, 2),
            method_35(а73, 3),
            method_35(а7衣, 3)
         ),
         List.of(),
         List.of()
      ),
      method_35(
         а7Х,
         Items.MACE,
         method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(а71),
         method_35(а7н, 3),
         method_35(а7_, 2),
         method_35(а70, 2),
         method_35(а7у, 3),
         method_35(а7I, 3)
      ),
      method_35(
         а7ы,
         Items.TRIDENT,
         method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(а7ш),
         method_35(а7ц, 3),
         method_35(аlЕ, 3),
         method_35(аlЗ, 2),
         method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlН),
         method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlЩ)
      ),
      method_35(
         аlа,
         Items.NETHERITE_PICKAXE,
         method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlс),
         method_35(аlх, 2),
         method_35(аl必, 3),
         method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlП),
         method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlф),
         method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlл),
         method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlД)
      ),
      method_35(аlШ, Items.CROSSBOW, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlР)),
      method_35(
         аlз,
         Items.NETHERITE_HELMET,
         method_35(Enchantments.PROTECTION, 5),
         method_35(Enchantments.FIRE_PROTECTION, 5),
         method_35(Enchantments.BLAST_PROTECTION, 5),
         method_35(Enchantments.PROJECTILE_PROTECTION, 5),
         method_35(Enchantments.UNBREAKING, 5),
         method_35(Enchantments.MENDING, 1),
         method_35(Enchantments.AQUA_AFFINITY, 1),
         method_35(Enchantments.RESPIRATION, 3),
         Ъ(Enchantments.THORNS, 0)
      ),
      method_35(
         аlр,
         Items.NETHERITE_CHESTPLATE,
         method_35(Enchantments.PROTECTION, 5),
         method_35(Enchantments.FIRE_PROTECTION, 5),
         method_35(Enchantments.BLAST_PROTECTION, 5),
         method_35(Enchantments.PROJECTILE_PROTECTION, 5),
         method_35(Enchantments.UNBREAKING, 5),
         method_35(Enchantments.MENDING, 1),
         Ъ(Enchantments.THORNS, 0)
      ),
      method_35(
         аlГ,
         Items.NETHERITE_LEGGINGS,
         method_35(Enchantments.PROTECTION, 5),
         method_35(Enchantments.FIRE_PROTECTION, 5),
         method_35(Enchantments.BLAST_PROTECTION, 5),
         method_35(Enchantments.PROJECTILE_PROTECTION, 5),
         method_35(Enchantments.UNBREAKING, 5),
         method_35(Enchantments.MENDING, 1),
         Ъ(Enchantments.THORNS, 0)
      ),
      method_35(
         аlт,
         Items.NETHERITE_BOOTS,
         method_35(Enchantments.PROTECTION, 5),
         method_35(Enchantments.FIRE_PROTECTION, 5),
         method_35(Enchantments.BLAST_PROTECTION, 5),
         method_35(Enchantments.PROJECTILE_PROTECTION, 5),
         method_35(Enchantments.UNBREAKING, 5),
         method_35(Enchantments.MENDING, 1),
         method_35(Enchantments.FEATHER_FALLING, 4),
         method_35(Enchantments.SOUL_SPEED, 3),
         method_35(Enchantments.DEPTH_STRIDER, 3),
         Ъ(Enchantments.THORNS, 0)
      ),
      method_35(аlА, Items.TRIPWIRE_HOOK, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlг)),
      method_35(аlЖ, Items.GOLDEN_PICKAXE, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlЭ)),
      method_35(аlЙ, Items.GOLDEN_PICKAXE, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlФ)),
      method_35(аlЮ, Items.CAMPFIRE, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlъ)),
      method_35(аlЛ, Items.CAMPFIRE, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlO)),
      method_35(аlТ, Items.SOUL_CAMPFIRE, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlЧ)),
      method_35(аlв, Items.PAPER, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlж)),
      method_35(аlщ, Items.PAPER, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аl7)),
      method_35(аll, Items.STRUCTURE_BLOCK, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlо)),
      method_35(аlЪ, Items.STRUCTURE_BLOCK, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlй)),
      method_35(аlЯ, Items.STRUCTURE_BLOCK, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlЦ)),
      method_35(аl4, Items.CHAIN_COMMAND_BLOCK, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlя)),
      method_35(аl5, Items.REDSTONE_TORCH, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlэ)),
      method_35(аl2, Items.JIGSAW, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аl6)),
      method_35(аl8, Items.FEATHER, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlю)),
      method_35(аlм, Items.AMETHYST_SHARD, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlь)),
      method_35(аlи, Items.TRIAL_KEY, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlе)),
      method_35(аlМ, Items.TRIAL_KEY, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlч)),
      method_35(аlп, Items.TNT, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аlЫ), Ъ(аl诶)),
      method_35(аlБ, Items.TNT, method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(аl西)),
      method_35(
         аlК,
         Items.TIPPED_ARROW,
         method_35(MobEffects.WEAKNESS, 3, 60),
         method_35(MobEffects.BLINDNESS, 1, 40),
         method_35(MobEffects.MINING_FATIGUE, 1, 40),
         method_35(MobEffects.NAUSEA, 1, 100)
      ),
      method_35(аl弟, Items.TIPPED_ARROW, method_35(MobEffects.SLOWNESS, 10, 100), method_35(MobEffects.MINING_FATIGUE, 3, 40)),
      method_35(аlО, Items.TIPPED_ARROW, method_35(MobEffects.SLOWNESS, 3, 100), method_35(MobEffects.WITHER, 3, 100), method_35(MobEffects.POISON, 3, 100)),
      method_35(аlВ, Items.GOLDEN_APPLE),
      method_35(аlЬ, Items.ENCHANTED_GOLDEN_APPLE),
      method_35(аlУ, Items.SPAWNER),
      method_35(аlб, Items.EMERALD_ORE),
      method_35(аlС, Items.DRAGON_HEAD),
      method_35(аlд, Items.DRAGON_EGG),
      method_35(аlИ, Items.ELYTRA),
      method_35(аl9, Items.BEACON),
      method_35(аlк, Items.VILLAGER_SPAWN_EGG),
      method_35(аl3, Items.ENDERMAN_SPAWN_EGG),
      method_35(аl衣, Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
      method_35(аlХ, Items.DIAMOND),
      method_35(аl1, Items.NETHER_STAR),
      method_35(аlн, Items.ANCIENT_DEBRIS),
      method_35(аl_, Items.NETHERITE_INGOT)
   );

   private static SpecialItemCatalog.CatalogItem method_35(String var0, Item var1, SpecialItemCatalog.PotionRule... var2) {
      return method_35(var0, var1, List.of(), List.of(), List.of(), List.of(), List.of(var2));
   }

   private static SpecialItemCatalog.CatalogItem method_35(String var0, Item var1, SpecialItemCatalog.AttributeRule... var2) {
      return method_35(var0, var1, List.of(var2), List.of(), List.of(), List.of(), List.of());
   }

   private static SpecialItemCatalog.CatalogItem method_35(
      String var0,
      Item var1,
      List<SpecialItemCatalog.AttributeRule> var2,
      List<SpecialItemCatalog.EnchantmentRule> var3,
      List<SpecialItemCatalog.DescriptionRule> var4,
      List<SpecialItemCatalog.NumberValue> var5,
      List<SpecialItemCatalog.PotionRule> var6
   ) {
      return new SpecialItemCatalog.CatalogItem(var0, var1, var2, var3, var4, var5, var6);
   }

   private static SpecialItemCatalog.CatalogItem method_35(String var0, Item var1, SpecialItemCatalog.DescriptionRule... var2) {
      return method_35(var0, var1, List.of(), List.of(), List.of(var2), List.of(), List.of());
   }

   private static SpecialItemCatalog.CatalogItem method_35(String var0, Item var1, SpecialItemCatalog.EnchantmentRule... var2) {
      return method_35(var0, var1, List.of(), List.of(var2), List.of(), List.of(), List.of());
   }

   private static SpecialItemCatalog.DescriptionRule Ъ(String var0) {
      return new SpecialItemCatalog.DescriptionRule(var0, 0, true);
   }

   public static SpecialItemCatalog.CatalogItem method_35(ItemStack var0) {
      for (SpecialItemCatalog.CatalogItem var2 : З0) {
         if (var2.matches(var0)) {
            return var2;
         }
      }

      if (var0.getCustomName() == null) {
         return null;
      } else {
         String var4 = method_32_444(var0.getCustomName().getString());

         for (SpecialItemCatalog.CatalogItem var3 : З0) {
            if (var0.is(var3.item()) && method_32_444(var3.name()).equals(var4)) {
               return var3;
            }
         }

         return null;
      }
   }

   private static SpecialItemCatalog.EnchantmentRule method_35(ResourceKey<Enchantment> var0, int var1) {
      return new SpecialItemCatalog.EnchantmentRule(var0, var1, false);
   }

   private static int Ь(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = method_32_38(var0);
         String[] var2 = new String[]{ащп, ащЫ, ащ诶, ащБ, ащ西, ащК, ащ弟, ащО, ащВ, ащЬ};

         for (int var3 = var2.length - 1; var3 >= 0; var3--) {
            if (var1.contains(var2[var3])) {
               return var3 + 1;
            }
         }

         String var5 = var1.replaceAll(ащУ, "");
         if (!var5.isEmpty()) {
            int var4 = Integer.parseInt(var5);
            if (var4 >= 1 && var4 <= 10) {
               return var4;
            }
         }

         return 0;
      } else {
         return 0;
      }
   }

   private static String method_32_38(String var0) {
      return var0.replaceAll(ащ2, "").toLowerCase().replaceAll(ащ6, "").trim();
   }

   private static String method_32_444(String var0) {
      return var0.replaceAll(ащ8, "")
         .replace(ащю, "")
         .replace(ащм, "")
         .replace(ащь, "")
         .replace(ащи, "")
         .replace(аще, "")
         .replaceAll(ащМ, "")
         .toLowerCase()
         .replaceAll(ащч, "")
         .trim();
   }

   private static SpecialItemCatalog.PotionRule method_35(Holder<MobEffect> var0, int var1, int var2) {
      return new SpecialItemCatalog.PotionRule(var0, var1, var2);
   }

   private static SpecialItemCatalog.CatalogItem method_35(String var0, Item var1) {
      return method_35(var0, var1, List.of(), List.of(), List.of(), List.of(), List.of());
   }

   private static SpecialItemCatalog.AttributeRule method_35(Holder<Attribute> var0, double var1, Operation var3) {
      return new SpecialItemCatalog.AttributeRule(var0, var1, var3);
   }

   private static SpecialItemCatalog.DescriptionRule method_35(String var0, int var1) {
      return new SpecialItemCatalog.DescriptionRule(var0, var1, false);
   }

   private SpecialItemCatalog() {
   }

   private static SpecialItemCatalog.DescriptionRule method_35__R9qDeQhsD3Okzlwl_TulsvUr8hqPV20jr_u2udv1(String var0) {
      return new SpecialItemCatalog.DescriptionRule(var0, 0, false);
   }

   private static SpecialItemCatalog.EnchantmentRule Ъ(ResourceKey<Enchantment> var0, int var1) {
      return new SpecialItemCatalog.EnchantmentRule(var0, var1, true);
   }

   private static record AttributeRule(Holder<Attribute> attribute, double amount, Operation operation) {
      boolean matches(ItemStack var1) {
         ItemAttributeModifiers var2 = (ItemAttributeModifiers)var1.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);

         for (Entry var4 : var2.modifiers()) {
            if (var4.attribute().equals(this.attribute)
               && Math.abs(var4.modifier().amount() - this.amount) < 9.9999942618434E-4
               && var4.modifier().operation() == this.operation) {
               return true;
            }
         }

         return false;
      }
   }

   public static record CatalogItem(
      String name,
      Item item,
      List<SpecialItemCatalog.AttributeRule> attributes,
      List<SpecialItemCatalog.EnchantmentRule> enchantments,
      List<SpecialItemCatalog.DescriptionRule> descriptions,
      List<SpecialItemCatalog.NumberValue> nbt,
      List<SpecialItemCatalog.PotionRule> potions
   ) {
      public boolean matches(ItemStack var1) {
         if (!var1.is(this.item)) {
            return false;
         } else {
            for (SpecialItemCatalog.AttributeRule var3 : this.attributes) {
               if (!var3.matches(var1)) {
                  return false;
               }
            }

            for (SpecialItemCatalog.EnchantmentRule var8 : this.enchantments) {
               if (!var8.matches(var1)) {
                  return false;
               }
            }

            for (SpecialItemCatalog.DescriptionRule var9 : this.descriptions) {
               if (!var9.matches(var1)) {
                  return false;
               }
            }

            for (SpecialItemCatalog.NumberValue var10 : this.nbt) {
               if (!var10.matches(var1)) {
                  return false;
               }
            }

            for (SpecialItemCatalog.PotionRule var11 : this.potions) {
               if (!var11.matches(var1)) {
                  return false;
               }
            }

            return true;
         }
      }

      public ItemStack stack() {
         ItemStack var1 = new ItemStack(this.item);
         if (this.potions.isEmpty()) {
            return var1;
         } else {
            String itemName = this.name;

            Optional var2 = switch (itemName) {
               case "[★] Хлопушка" -> Optional.of(16711680);
               case "[★] Святая вода" -> Optional.of(16777215);
               case "[★] Зелье Гнева" -> Optional.of(10040115);
               case "[★] Зелье Палладина" -> Optional.of(65535);
               case "[★] Зелье Ассасина" -> Optional.of(3355443);
               case "[★] Зелье Радиации" -> Optional.of(3329330);
               case "[★] Снотворное" -> Optional.of(4737096);
               default -> Optional.empty();
            };
            List var5 = this.potions.stream().map(var0 -> new MobEffectInstance(var0.effect(), var0.duration(), var0.level() - 1)).toList();
            var1.set(DataComponents.POTION_CONTENTS, new PotionContents(Optional.empty(), var2, var5, Optional.empty()));
            return var1;
         }
      }
   }

   private static record DescriptionRule(String description, int level, boolean denied) {
      boolean matches(ItemStack var1) {
         String var2 = var1.getTooltipLines(TooltipContext.EMPTY, MinecraftAccess.MC.player, TooltipFlag.NORMAL)
            .stream()
            .skip(1L)
            .map(var0 -> SpecialItemCatalog.method_32_38(var0.getString()))
            .collect(Collectors.joining(""));
         String var3 = SpecialItemCatalog.method_32_38(this.description);
         if (this.denied) {
            return !var2.contains(var3);
         } else if (!var2.contains(var3)) {
            return false;
         } else if (this.level == 0) {
            return true;
         } else {
            String var4 = var2.substring(var2.indexOf(var3) + var3.length()).trim();
            int var5 = var4.indexOf(32);
            int var6 = var4.isEmpty() ? 0 : SpecialItemCatalog.Ь(var5 > 0 ? var4.substring(0, var5) : var4);
            return Math.max(1, var6) >= this.level;
         }
      }
   }

   private static record EnchantmentRule(ResourceKey<Enchantment> enchantment, int level, boolean denied) {
      boolean matches(ItemStack var1) {
         Reference var2 = MinecraftAccess.MC.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(this.enchantment);
         ItemEnchantments var3 = (ItemEnchantments)var1.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
         int var4 = var3.getLevel(var2);
         int var5 = this.level == 0 ? 1 : this.level;
         return this.denied ? var4 < var5 : !var3.isEmpty() && var4 >= var5;
      }
   }

   private static record NumberValue(String value) {
      boolean matches(ItemStack var1) {
         if (MinecraftAccess.MC.level == null) {
            return false;
         } else {
            Tag var2 = (Tag)ItemStack.CODEC
               .encodeStart(MinecraftAccess.MC.level.registryAccess().createSerializationContext(NbtOps.INSTANCE), var1)
               .result()
               .orElse(null);
            return var2 != null && SpecialItemCatalog.method_32_38(var2.toString()).contains(SpecialItemCatalog.method_32_38(this.value));
         }
      }
   }

   private static record PotionRule(Holder<MobEffect> effect, int level, int duration) {
      boolean matches(ItemStack var1) {
         PotionContents var2 = (PotionContents)var1.get(DataComponents.POTION_CONTENTS);
         return var2 == null
            ? false
            : StreamSupport.<MobEffectInstance>stream(var2.getAllEffects().spliterator(), false)
               .anyMatch(var1x -> var1x.getEffect().equals(this.effect) && var1x.getAmplifier() + 1 == this.level && var1x.getDuration() >= this.duration);
      }
   }
}
