package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.ArrayList;
import java.util.function.Consumer;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public class CommandRegistry extends ArrayList<ClientCommand> {
   private final CommandDispatcher<ClientSuggestionProvider> dispatcher = new CommandDispatcher();
   private final Consumer<Throwable> errorHandler = Throwable::printStackTrace;
   private Character prefix = '.';
   private static final String ЗнЯ = new String("Визуальная подмена скина");
   private static final String ЗнЦ = new String("skin <ник> / skin reset");
   private static final String Зн4 = new String("Загрузить или сбросить скин");
   private static final String Зня = new String("Управляет списком блоков Nuker");
   private static final String Зн5 = new String("add <block>");
   private static final String Знэ = new String("Добавить блок, например cobweb или minecraft:cobweb");
   private static final String Зн2 = new String("remove <block>");
   private static final String Зн6 = new String("Удалить блок из списка");
   private static final String Зн8 = new String("list");
   private static final String Зню = new String("Показать список блоков");
   private static final String Знм = new String("clear");
   private static final String Знь = new String("Очистить список блоков");
   private static final String Зни = new String("Участок фарма");
   private static final String Зне = new String("pos1|pos2 me|<x> <y> <z>");
   private static final String ЗнМ = new String("Углы участка");
   private static final String Знч = new String("backcommand <команда>|reset");
   private static final String Знп = new String("Возврат и сброс точек");
   private static final String ЗнЫ = new String("Управляет Java-скриптами");
   private static final String Зн诶 = new String("list|reload|dir|mcp");
   private static final String ЗнБ = new String("Список, перезагрузка, папка, MCP");
   private static final String Зн西 = new String("toggle <id>");
   private static final String ЗнК = new String("Переключить скрипт");
   private static final String Зн弟 = new String("settings <id>");
   private static final String ЗнО = new String("Настройки");
   private static final String ЗнВ = new String("set <id> <setting> <value>");
   private static final String ЗнЬ = new String("Изменить настройку");
   private static final String ЗнУ = new String("Показывает список всех команд и их описания");
   private static final String Знб = new String("Показать список команд клиента");
   private static final String ЗнС = new String("Выделяет регион вокруг участника IRC-пати по синхронизированным координатам");
   private static final String Знд = new String("<nickname> <radius>");
   private static final String ЗнИ = new String("Minecraft-ник участника пати и радиус выделения по всем осям");
   private static final String Зн9 = new String("Сохраняет и загружает конфигурации клиента");
   private static final String Знк = new String("saveall");
   private static final String Зн3 = new String("Сохранить все текущие настройки");
   private static final String Зн衣 = new String("loadall");
   private static final String ЗнХ = new String("Загрузить все основные настройки");
   private static final String Зн1 = new String("save <name>");
   private static final String Знн = new String("Сохранить пользовательский конфиг");
   private static final String Зн_ = new String("load <name>");
   private static final String Зн0 = new String("Загрузить пользовательский конфиг");
   private static final String Зну = new String("load <name> <module>");
   private static final String ЗнI = new String("Загрузить настройки одного модуля из конфига");
   private static final String Зны = new String("remove <name>");
   private static final String Знш = new String("Удалить пользовательский конфиг");
   private static final String Знц = new String("list");
   private static final String З_Е = new String("Показать сохранённые конфиги");
   private static final String З_З = new String("dir");
   private static final String З_Н = new String("Открыть папку конфигов");
   private static final String З_Щ = new String("reset");
   private static final String З_а = new String("Сбросить настройки модулей к значениям по умолчанию");
   private static final String З_с = new String("Задаёт отображаемый ник для NameProtect");
   private static final String З_х = new String("Показать текущий отображаемый ник");
   private static final String З_必 = new String("<ник>");
   private static final String З_П = new String("Установить отображаемый ник; поддерживаются русский и английский");
   private static final String З_ф = new String("off");
   private static final String З_л = new String("Сбросить кастомный ник, не выключая NameProtect");
   private static final String З_Д = new String("Управляет списком друзей");
   private static final String З_Ш = new String("add <nick> [fakeName]");
   private static final String З_Р = new String("Добавить друга; fakeName задаёт отображаемый ник");
   private static final String З_з = new String("remove <nick>");
   private static final String З_р = new String("Удалить друга");
   private static final String З_Г = new String("list");
   private static final String З_т = new String("Показать друзей и их отображаемые ники");
   private static final String З_А = new String("clear");
   private static final String З_г = new String("Очистить список друзей");
   private static final String З_Ж = new String("Фиксирует AttackAura на одном игроке и красит его неймтег");
   private static final String З_Э = new String("Показать текущую цель");
   private static final String З_Й = new String("<ник>");
   private static final String З_Ф = new String("Зафиксировать AttackAura только на этом игроке");
   private static final String З_Ю = new String("off");
   private static final String З_ъ = new String("Снять фиксацию цели");
   private static final String З_Л = new String("Создаёт и удаляет макросы на клавиши");
   private static final String З_O = new String("add <key> <command...>");
   private static final String З_Т = new String("Назначить выполнение команды на клавишу");
   private static final String З_Ч = new String("remove <key>");
   private static final String З_в = new String("Удалить макрос с клавиши");
   private static final String З_ж = new String("clear");
   private static final String З_щ = new String("Удалить все макросы");
   private static final String З_7 = new String("Перемещает игрока по вертикали");
   private static final String З_l = new String("up");
   private static final String З_о = new String("Переместиться вверх");
   private static final String З_Ъ = new String("down");
   private static final String З_й = new String("Переместиться вниз");
   private static final String З_Я = new String("<blocks>");
   private static final String З_Ц = new String("Переместиться на указанное число блоков");
   private static final String З_4 = new String("Перемещает игрока к указанным координатам");
   private static final String З_я = new String("<nick>");
   private static final String З_5 = new String("Телепортироваться к загруженному игроку");
   private static final String З_э = new String("<x> <y> <z>");
   private static final String З_2 = new String("Телепортироваться по координатам");
   private static final String З_6 = new String("rw <nick>");
   private static final String З_8 = new String("Телепортировать ноги в ближайший к игроку блок");
   private static final String З_ю = new String("rw <x> <z>");
   private static final String З_м = new String("Запустить пошаговый маршрут TP RW");
   private static final String З_ь = new String("rwnew <x> <y> <z>");
   private static final String З_и = new String("Телепорт под бедрок на координаты, нужен /fly");
   private static final String З_е = new String("stop");
   private static final String З_М = new String("Остановить активный маршрут TP RW");
   private static final String З_ч = new String("Позволяет узнать ник игрока");
   private static final String З_п = new String("<nick>");
   private static final String З_Ы = new String("Узнать замененный никнейм");
   private static final String З_诶 = new String("Перемещает игрока по горизонтали");
   private static final String З_Б = new String("<distance>");
   private static final String З_西 = new String("Переместиться вперёд на расстояние от 1 до 10000 блоков");
   private static final String З_К = new String("Находит ближайший /home pvp1–pvp30 по координатам X/Z");
   private static final String З_弟 = new String("scan");
   private static final String З_О = new String("Телепортироваться по всем хомам и сохранить координаты");
   private static final String З_В = new String("<x> <z>");
   private static final String З_Ь = new String("Найти ближайший сохранённый хом");
   private static final String З_У = new String("list");
   private static final String З_б = new String("Показать сохранённые хомы");
   private static final String З_С = new String("stop");
   private static final String З_д = new String("Остановить сканирование");
   private static final String З_И = new String("clear");
   private static final String З_9 = new String("Очистить кеш для текущего сервера");
   private static final String З_к = new String("Сохраняет ники и донаты с сервера");
   private static final String З_3 = new String("GRU-наводка: обучение и загрузка модели");
   private static final String З_衣 = new String("train");
   private static final String З_Х = new String("Обучить GRU на записях AiTester и подгрузить");
   private static final String З_1 = new String("train <штраф>");
   private static final String З_н = new String("То же с весом штрафа за промах: 0 — только подражание, 1 — по умолчанию, 1.5 — точнее");
   private static final String З__ = new String("setup");
   private static final String З_0 = new String("Установить Python-окружение для обучения");
   private static final String З_у = new String("reload");
   private static final String З_I = new String("Перечитать models/aim_gru.onnx");
   private static final String З_ы = new String("status");
   private static final String З_ш = new String("Состояние модели и обучения");
   private static final String З_ц = new String("stop");
   private static final String З0Е = new String("Остановить обучение");
   private static final String З0З = new String("Управляет сохранёнными точками мира");
   private static final String З0Н = new String("Показать сохранённые точки");
   private static final String З0Щ = new String("add <name>");
   private static final String З0а = new String("Сохранить текущую позицию");
   private static final String З0с = new String("add <name> <x> <y> <z>");
   private static final String З0х = new String("Сохранить точку с указанными координатами");
   private static final String З0必 = new String("remove <name>");
   private static final String З0П = new String("Удалить точку");
   private static final String З0ф = new String("delete <name>");
   private static final String З0л = new String("Удалить точку");
   private static final String З0Д = new String("list");
   private static final String З0Ш = new String("Показать сохранённые точки");
   private static final String З0Р = new String("clear");
   private static final String З0з = new String("Удалить все точки");
   private static final String З0р = new String("clearall");
   private static final String З0Г = new String("Удалить все точки");
   private static final String З0т = new String("Устанавливает или отключает GPS-указатель");
   private static final String З0А = new String("<x> <z>");
   private static final String З0г = new String("Установить GPS на координаты");
   private static final String З0Ж = new String("info");
   private static final String З0Э = new String("Показать текущую цель GPS");
   private static final String З0Й = new String("off");
   private static final String З0Ф = new String("Отключить GPS");
   private static final String З0Ю = new String("Устанавливает бинды функций на кнопки");
   private static final String З0ъ = new String("add <module> <key>");
   private static final String З0Л = new String("Назначить модулю клавишу");
   private static final String З0O = new String("remove <module|key>");
   private static final String З0Т = new String("Удалить бинд по модулю или клавише");
   private static final String З0Ч = new String("list");
   private static final String З0в = new String("Показать активные бинды");
   private static final String З0ж = new String("clear");
   private static final String З0щ = new String("Очистить бинды; бинд ClickGui сохранится");
   private static final String З07 = new String("Временно отключает клиент до ввода кода восстановления в чат");
   private static final String З0l = new String("Отключить модули, команды и бинды и получить код восстановления");
   private static final String З0о = new String("Перезаходит на текущий гриф через Auto Joiner");
   private static final String З0Ъ = new String("Начать перезаход на текущий гриф или анархию");
   private static final String З0й = new String("<grief>");
   private static final String З0Я = new String("Перезайти на указанный гриф от 1 до 96");
   private static final String З0Ц = new String("Задаёт цель для модуля AutoContract");
   private static final String З04 = new String("Показать текущую цель");
   private static final String З0я = new String("<nickname>");
   private static final String З05 = new String("Установить ник цели");
   private static final String З0э = new String("Ищет предмет в руке на аукционе или выставляет его по цене рынка");
   private static final String З02 = new String("Найти предмет из основной руки на аукционе");
   private static final String З06 = new String("sell");
   private static final String З08 = new String("Выставить донатный предмет по рассчитанной цене");
   private static final String З0ю = new String("sell <процент>");
   private static final String З0м = new String("Выставить предмет со скидкой от рассчитанной цены");
   private static final String З0ь = new String("Управляет списком анархий для Auto Warden");
   private static final String З0и = new String("add <анархия>");
   private static final String З0е = new String("Добавить анархию в список фарма");
   private static final String З0М = new String("remove <анархия>");
   private static final String З0ч = new String("Удалить анархию из списка");
   private static final String З0п = new String("list");
   private static final String З0Ы = new String("Показать список анархий");
   private static final String З0诶 = new String("clear");
   private static final String З0Б = new String("Очистить список анархий");
   private static final String З0西 = new String("Настраивает список предметов ChestStealer");
   private static final String З0К = new String("Показать выбранные предметы");
   private static final String З0弟 = new String("add <item>");
   private static final String З0О = new String("Добавить предмет для лутания");
   private static final String З0В = new String("remove <item>");
   private static final String З0Ь = new String("Удалить предмет из списка");
   private static final String З0У = new String("list");
   private static final String З0б = new String("Показать выбранные предметы");
   private static final String З0С = new String("clear");
   private static final String З0д = new String("Очистить список предметов");
   private static final String З0И = new String("Ищет предмет в сундуках, которые ItemFinder уже кешировал");
   private static final String З09 = new String("<item>");
   private static final String З0к = new String("Показать, в каких сундуках и сколько лежит предмет");
   private static final String З03 = new String("clear");
   private static final String З0衣 = new String("Очистить кеш сундуков");
   private static final String З0Х = new String("Настраивает предмет для HeadSwap");
   private static final String З01 = new String("Показать текущий предмет");
   private static final String З0н = new String("add");
   private static final String З0_ = new String("Добавить предмет из руки");
   private static final String З00 = new String("remove");
   private static final String З0у = new String("Удалить текущий предмет");
   private static final String З0I = new String("clear");
   private static final String З0ы = new String("Удалить текущий предмет");
   private static final String З0ш = new String("list");
   private static final String З0ц = new String("Показать текущий предмет");
   private static final String ЗуЕ = new String("Настраивает подсветку блоков и сущностей");
   private static final String ЗуЗ = new String("add <block|entity> <color> [<флаг> <значение> ...]");
   private static final String ЗуН = new String(
      "Добавить подсветку; цвет — имя или #RRGGBB, флаг — свойство блока: ominous true, vault_state !inactive (исключить inactive)"
   );
   private static final String ЗуЩ = new String("add shulkers <color>");
   private static final String Зуа = new String("Добавить подсветку всех шалкеров");
   private static final String Зус = new String("remove <block|entity> [<флаг> <значение> ...]");
   private static final String Зух = new String("Удалить блок или сущность из подсветки; с флагами — только указанный вариант");
   private static final String Зу必 = new String("list");
   private static final String ЗуП = new String("Показать настройки BlockESP");
   private static final String Зуф = new String("clear");
   private static final String Зул = new String("Очистить настройки BlockESP");
   private static final String ЗуД = new String("Подключает отдельных ботов к серверу (вход по нику без лицензии)");
   private static final String ЗуШ = new String("Справка и список ботов");
   private static final String ЗуР = new String("connect <nick|all>");
   private static final String Зуз = new String("Подключить бота к текущему серверу; all — к сохранённым адресам");
   private static final String Зур = new String("connect <nick|all> <ip[:port]>");
   private static final String ЗуГ = new String("Подключить бота к указанному серверу");
   private static final String Зут = new String("list [nick|all]");
   private static final String ЗуА = new String("Показать ботов и состояние подключения");
   private static final String Зуг = new String("control <nick>");
   private static final String ЗуЖ = new String("Управлять ботом: камера, движение и инвентарь");
   private static final String ЗуЭ = new String("return");
   private static final String ЗуЙ = new String("Вернуться к своему игроку");
   private static final String ЗуФ = new String("chat <nick|all> <текст>");
   private static final String ЗуЮ = new String("Отправить сообщение или /команду от бота");
   private static final String Зуъ = new String("follow <nick|all>");
   private static final String ЗуЛ = new String("Следовать за твоим игроком");
   private static final String ЗуO = new String("come <nick|all>");
   private static final String ЗуТ = new String("Подойти к твоей текущей позиции");
   private static final String ЗуЧ = new String("goto <nick|all> <x> <y> <z>");
   private static final String Зув = new String("Идти к координатам");
   private static final String Зуж = new String("mine <nick|all> <блок>");
   private static final String Зущ = new String("Baritone: добывать блок указанным ботом или всеми");
   private static final String Зу7 = new String("build <nick|all> <схема>");
   private static final String Зуl = new String("Построить схему через Baritone");
   private static final String Зуо = new String("farm <nick|all> [домов]");
   private static final String ЗуЪ = new String("Ферма голов: /home t1…, TPA пачками по 5 и ломание голов");
   private static final String Зуй = new String("farm stop");
   private static final String ЗуЯ = new String("Остановить ферму голов");
   private static final String ЗуЦ = new String("autojoin <nick|all> <гриф|1-88>");
   private static final String Зу4 = new String("Бот сам зайдёт на гриф через компас и меню ReallyWorld 1.21.11");
   private static final String Зуя = new String("autojoin <ник|all> 1-88");
   private static final String Зу5 = new String("Диапазон распределяет ботов по грифам: первому — первый, второму — следующий, дальше по кругу");
   private static final String Зуэ = new String("autojoin stop");
   private static final String Зу2 = new String("Остановить автозаход");
   private static final String Зу6 = new String("explore <nick|all>");
   private static final String Зу8 = new String("Исследовать мир через Baritone");
   private static final String Зую = new String("baritone <nick|all> <команда>");
   private static final String Зум = new String("Выполнить команду Baritone указанным ботом");
   private static final String Зуь = new String("cancel <nick|all>");
   private static final String Зуи = new String("Остановить Baritone указанного бота или всех");
   private static final String Зуе = new String("interact <nick|all> <x> <y> <z>");
   private static final String ЗуМ = new String("Нажать на блок в досягаемости бота");
   private static final String Зуч = new String("break <nick|all> <x> <y> <z>");
   private static final String Зуп = new String("Ломать блок до завершения; stop отменяет");
   private static final String ЗуЫ = new String("slot <nick|all> <1–9>");
   private static final String Зу诶 = new String("Выбрать слот панели");
   private static final String ЗуБ = new String("use <nick|all>");
   private static final String Зу西 = new String("Использовать предмет в основной руке");
   private static final String ЗуК = new String("drop <nick|all> / dropstack <nick|all>");
   private static final String Зу弟 = new String("Выбросить один предмет / всю стопку");
   private static final String ЗуО = new String("inventory <nick|all>");
   private static final String ЗуВ = new String("Показать номера и содержимое слотов контейнера");
   private static final String ЗуЬ = new String("inventory <nick|all> click|quickmove <slot>");
   private static final String ЗуУ = new String("Нажать на слот / быстро переместить предмет");
   private static final String Зуб = new String("inventory <nick|all> move <from> <to>");
   private static final String ЗуС = new String("Переместить предмет между слотами");
   private static final String Зуд = new String("close <nick|all>");
   private static final String ЗуИ = new String("Закрыть контейнер бота");
   private static final String Зу9 = new String("group <group|all> start|stop");
   private static final String Зук = new String("Запустить / отключить группу или всех ботов");
   private static final String Зу3 = new String("group <group|all> chat <текст>");
   private static final String Зу衣 = new String("Отправить сообщение или /команду от группы");
   private static final String ЗуХ = new String("history <nick|all>");
   private static final String Зу1 = new String("Показать последние 20 сообщений бота");
   private static final String Зун = new String("info <nick|all>");
   private static final String Зу_ = new String("Версия, прокси, пинг и причина отключения");
   private static final String Зу0 = new String("proxy check <nick|all>");
   private static final String Зуу = new String("Проверить туннель через прокси до сервера");
   private static final String ЗуI = new String("proxy import <group|all> <file>");
   private static final String Зуы = new String("Распределить прокси из файла по отключённым ботам");
   private static final String Зуш = new String("captcha list|retry|next");
   private static final String Зуц = new String("Очередь капч, повторное открытие и переход к следующей");
   private static final String ЗIЕ = new String("macro reload");
   private static final String ЗIЗ = new String("Перечитать Dimasik/bot-macros.json");
   private static final String ЗIН = new String("macro list");
   private static final String ЗIЩ = new String("Показать имена макросов из файла");
   private static final String ЗIа = new String("macro <nick|all> <имя>");
   private static final String ЗIс = new String("Запустить макрос из файла");
   private static final String ЗIх = new String("macro <nick|all> stop");
   private static final String ЗI必 = new String("Остановить очередь макросов бота");
   private static final String ЗIП = new String("macro <nick|all> status");
   private static final String ЗIф = new String("Шаги в очереди и ожидаемое условие");
   private static final String ЗIл = new String("automsg <nick|all> <секунды> <текст>");
   private static final String ЗIД = new String("Повторять сообщение или /команду с заданным интервалом");
   private static final String ЗIШ = new String("autofish <nick|all> [default|reallyworld]");
   private static final String ЗIР = new String("Обычная рыбалка или варп, поиск водоёма и проверка каждого заброса");
   private static final String ЗIз = new String("staff <nick|all>");
   private static final String ЗIр = new String("Поиск стаффа от имени бота с добавлением в общий стафф-лист");
   private static final String ЗIГ = new String("stop [nick|all]");
   private static final String ЗIт = new String("Выключить автоматические действия и макросы; без аргумента — у всех");
   private static final String ЗIА = new String("reconnect <nick|all>");
   private static final String ЗIг = new String("Повторить последнее подключение бота");
   private static final String ЗIЖ = new String("disconnect <nick|all>");
   private static final String ЗIЭ = new String("Отключить бота (также remove)");
   private static final String ЗIЙ = new String("disconnectall");
   private static final String ЗIФ = new String("Отключить всех ботов");
   private static final String ЗIЮ = new String("Управляет фейковыми игроками и их экипировкой");
   private static final String ЗIъ = new String("Показать фейковых игроков");
   private static final String ЗIЛ = new String("add [name]");
   private static final String ЗIO = new String("Создать фейкового игрока");
   private static final String ЗIТ = new String("remove <name>");
   private static final String ЗIЧ = new String("Удалить фейкового игрока");
   private static final String ЗIв = new String("equip <name> <slot> <item> [count]");
   private static final String ЗIж = new String("Надеть предмет в выбранный слот");
   private static final String ЗIщ = new String("give <name> <item> [count]");
   private static final String ЗI7 = new String("Добавить предмет в инвентарь");
   private static final String ЗIl = new String("copy <name>");
   private static final String ЗIо = new String("Скопировать экипировку на игрока");
   private static final String ЗIЪ = new String("list");
   private static final String ЗIй = new String("Показать фейковых игроков");
   private static final String ЗIЯ = new String("clear");
   private static final String ЗIЦ = new String("Удалить всех фейковых игроков");
   private static final String ЗI4 = new String("Отправляет сообщения в общий IRC-чат клиента");
   private static final String ЗIя = new String("<сообщение...>");
   private static final String ЗI5 = new String("Отправить сообщение; модуль IRC должен быть включён");
   private static final String ЗIэ = new String("Управляет IRC-пати и отправляет сообщения её участникам");
   private static final String ЗI2 = new String("create <name> [password]");
   private static final String ЗI6 = new String("Создать пати с необязательным паролем");
   private static final String ЗI8 = new String("join <name> [password]");
   private static final String ЗIю = new String("Войти в пати; указать пароль, если он установлен");
   private static final String ЗIм = new String("leave");
   private static final String ЗIь = new String("Выйти из пати");
   private static final String ЗIи = new String("disband");
   private static final String ЗIе = new String("Распустить свою пати");
   private static final String ЗIМ = new String("<сообщение...>");
   private static final String ЗIч = new String("Отправить сообщение участникам пати");
   private static final String ЗIп = new String("trace");
   private static final String ЗIЫ = new String("Показать состояние подключения и синхронизации пати");
   private static final String ЗI诶 = new String("Отправляет /tpa участнику пати по его IRC-нику");
   private static final String ЗIБ = new String("<irc-ник>");
   private static final String ЗI西 = new String("Отправить /tpa на майнкрафт-ник участника пати");
   private static final String ЗIК = new String("\\s+");
   private static final String ЗI弟 = new String("Команда не найдена");

   public void setPrefix(Character prefix) {
      this.prefix = prefix;
   }

   public Consumer<Throwable> getErrorHandler() {
      return this.errorHandler;
   }

   private ClientCommand findCommand(String input) {
      String label = input.split(ЗIК, 2)[0];

      for (ClientCommand command : this) {
         if (label.equals(command.getName())) {
            return command;
         }

         for (String alias : command.getAliases()) {
            if (label.equals(alias)) {
               return command;
            }
         }
      }

      return null;
   }

   public CommandRegistry() {
      this.addCommand(new FakeRekSkinCommand(), ЗнЯ, helpEntry(ЗнЦ, Зн4));
      this.addCommand(new NukerCommand(), Зня, helpEntry(Зн5, Знэ), helpEntry(Зн2, Зн6), helpEntry(Зн8, Зню), helpEntry(Знм, Знь));
      this.addCommand(new AutoFarmCommand(), Зни, helpEntry(Зне, ЗнМ), helpEntry(Знч, Знп));
      WaypointManager.getInstance().initialize();
      this.addCommand(new ScriptCommand(), ЗнЫ, helpEntry(Зн诶, ЗнБ), helpEntry(Зн西, ЗнК), helpEntry(Зн弟, ЗнО), helpEntry(ЗнВ, ЗнЬ));
      this.addCommand(new HelpCommand(), ЗнУ, helpEntry("", Знб));
      this.addCommand(
         new ConfigCommand(),
         Зн9,
         helpEntry(Знк, Зн3),
         helpEntry(Зн衣, ЗнХ),
         helpEntry(Зн1, Знн),
         helpEntry(Зн_, Зн0),
         helpEntry(Зну, ЗнI),
         helpEntry(Зны, Знш),
         helpEntry(Знц, З_Е),
         helpEntry(З_З, З_Н),
         helpEntry(З_Щ, З_а)
      );
      this.addCommand(new NameProtectCommand(), З_с, helpEntry("", З_х), helpEntry(З_必, З_П), helpEntry(З_ф, З_л));
      this.addCommand(new FriendCommand(), З_Д, helpEntry(З_Ш, З_Р), helpEntry(З_з, З_р), helpEntry(З_Г, З_т), helpEntry(З_А, З_г));
      this.addCommand(new AttackAuraTargetCommand(), З_Ж, helpEntry("", З_Э), helpEntry(З_Й, З_Ф), helpEntry(З_Ю, З_ъ));
      this.addCommand(new MacroCommand(), З_Л, helpEntry(З_O, З_Т), helpEntry(З_Ч, З_в), helpEntry(З_ж, З_щ));
      this.addCommand(
         new SpeedTestCommand(),
         "Замеряет BPS и траекторию полёта на элитре",
         helpEntry("start [метка]", "Начать замер"),
         helpEntry("stop", "Закончить и записать попытку"),
         helpEntry("list", "Таблица попыток"),
         helpEntry("show", "Траектория последнего замера"),
         helpEntry("clear", "Очистить историю")
      );
      this.addCommand(
         new TestBypassCommand(),
         "Записывает попытки полёта и флаги анти-чита в сессию",
         helpEntry("create <название>", "Создать сессию"),
         helpEntry("del <название>", "Удалить сессию"),
         helpEntry("list", "Сессии и попытки"),
         helpEntry("view <номер>", "Содержимое попытки"),
         helpEntry("folder", "Открыть папку сессий"),
         helpEntry("path", "Показать пути и их состояние"),
         helpEntry("copy", "Скопировать весь лог в буфер обмена"),
         helpEntry("start | stop", "Начать или закончить попытку")
      );
      this.addCommand(new VerticalClipCommand(), З_7, helpEntry(З_l, З_о), helpEntry(З_Ъ, З_й), helpEntry(З_Я, З_Ц));
      this.addCommand(
         new TeleportCommand(),
         З_4,
         helpEntry(З_я, З_5),
         helpEntry(З_э, З_2),
         helpEntry(З_6, З_8),
         helpEntry(З_ю, З_м),
         helpEntry(З_ь, З_и),
         helpEntry(З_е, З_М)
      );
      this.addCommand(new RealNameCommand(), З_ч, helpEntry(З_п, З_Ы));
      this.addCommand(new HorizontalClipCommand(), З_诶, helpEntry(З_Б, З_西));
      this.addCommand(new HomeScannerCommand(), З_К, helpEntry(З_弟, З_О), helpEntry(З_В, З_Ь), helpEntry(З_У, З_б), helpEntry(З_С, З_д), helpEntry(З_И, З_9));
      this.registerLiteral(new TabListExportCommand(), З_к);
      this.addCommand(
         new NeuroCommand(), З_3, helpEntry(З_衣, З_Х), helpEntry(З_1, З_н), helpEntry(З__, З_0), helpEntry(З_у, З_I), helpEntry(З_ы, З_ш), helpEntry(З_ц, З0Е)
      );
      this.addCommand(
         new WaypointCommand(),
         З0З,
         helpEntry("", З0Н),
         helpEntry(З0Щ, З0а),
         helpEntry(З0с, З0х),
         helpEntry(З0必, З0П),
         helpEntry(З0ф, З0л),
         helpEntry(З0Д, З0Ш),
         helpEntry(З0Р, З0з),
         helpEntry(З0р, З0Г)
      );
      this.addCommand(new GpsCommand(), З0т, helpEntry(З0А, З0г), helpEntry(З0Ж, З0Э), helpEntry(З0Й, З0Ф));
      this.addCommand(new BindCommand(), З0Ю, helpEntry(З0ъ, З0Л), helpEntry(З0O, З0Т), helpEntry(З0Ч, З0в), helpEntry(З0ж, З0щ));
      this.addCommand(new UnhookCommand(), З07, helpEntry("", З0l));
      this.addCommand(new ReconnectCommand(), З0о, helpEntry("", З0Ъ), helpEntry(З0й, З0Я));
      this.addCommand(new AutoContractCommand(), З0Ц, helpEntry("", З04), helpEntry(З0я, З05));
      this.addCommand(new AuctionAnarchyCommand(), З0э, helpEntry("", З02), helpEntry(З06, З08), helpEntry(З0ю, З0м));
      this.addCommand(new WardenAnarchyCommand(), З0ь, helpEntry(З0и, З0е), helpEntry(З0М, З0ч), helpEntry(З0п, З0Ы), helpEntry(З0诶, З0Б));
      this.addCommand(new ChestStealerCommand(), З0西, helpEntry("", З0К), helpEntry(З0弟, З0О), helpEntry(З0В, З0Ь), helpEntry(З0У, З0б), helpEntry(З0С, З0д));
      this.addCommand(new ItemFinderCommand(), З0И, helpEntry(З09, З0к), helpEntry(З03, З0衣));
      this.addCommand(new HeadSwapCommand(), З0Х, helpEntry("", З01), helpEntry(З0н, З0_), helpEntry(З00, З0у), helpEntry(З0I, З0ы), helpEntry(З0ш, З0ц));
      this.addCommand(new BlockEspCommand(), ЗуЕ, helpEntry(ЗуЗ, ЗуН), helpEntry(ЗуЩ, Зуа), helpEntry(Зус, Зух), helpEntry(Зу必, ЗуП), helpEntry(Зуф, Зул));
      this.addCommand(
         new BotCommand(),
         ЗуД,
         helpEntry("", ЗуШ),
         helpEntry(ЗуР, Зуз),
         helpEntry(Зур, ЗуГ),
         helpEntry(Зут, ЗуА),
         helpEntry(Зуг, ЗуЖ),
         helpEntry(ЗуЭ, ЗуЙ),
         helpEntry(ЗуФ, ЗуЮ),
         helpEntry(Зуъ, ЗуЛ),
         helpEntry(ЗуO, ЗуТ),
         helpEntry(ЗуЧ, Зув),
         helpEntry(Зуж, Зущ),
         helpEntry(Зу7, Зуl),
         helpEntry(Зуо, ЗуЪ),
         helpEntry(Зуй, ЗуЯ),
         helpEntry(ЗуЦ, Зу4),
         helpEntry(Зуя, Зу5),
         helpEntry(Зуэ, Зу2),
         helpEntry(Зу6, Зу8),
         helpEntry(Зую, Зум),
         helpEntry(Зуь, Зуи),
         helpEntry(Зуе, ЗуМ),
         helpEntry(Зуч, Зуп),
         helpEntry(ЗуЫ, Зу诶),
         helpEntry(ЗуБ, Зу西),
         helpEntry(ЗуК, Зу弟),
         helpEntry(ЗуО, ЗуВ),
         helpEntry(ЗуЬ, ЗуУ),
         helpEntry(Зуб, ЗуС),
         helpEntry(Зуд, ЗуИ),
         helpEntry(Зу9, Зук),
         helpEntry(Зу3, Зу衣),
         helpEntry(ЗуХ, Зу1),
         helpEntry(Зун, Зу_),
         helpEntry(Зу0, Зуу),
         helpEntry(ЗуI, Зуы),
         helpEntry(Зуш, Зуц),
         helpEntry(ЗIЕ, ЗIЗ),
         helpEntry(ЗIН, ЗIЩ),
         helpEntry(ЗIа, ЗIс),
         helpEntry(ЗIх, ЗI必),
         helpEntry(ЗIП, ЗIф),
         helpEntry(ЗIл, ЗIД),
         helpEntry(ЗIШ, ЗIР),
         helpEntry(ЗIз, ЗIр),
         helpEntry(ЗIГ, ЗIт),
         helpEntry(ЗIА, ЗIг),
         helpEntry(ЗIЖ, ЗIЭ),
         helpEntry(ЗIЙ, ЗIФ)
      );
      this.addCommand(
         new FakePlayerCommand(),
         ЗIЮ,
         helpEntry("", ЗIъ),
         helpEntry(ЗIЛ, ЗIO),
         helpEntry(ЗIТ, ЗIЧ),
         helpEntry(ЗIв, ЗIж),
         helpEntry(ЗIщ, ЗI7),
         helpEntry(ЗIl, ЗIо),
         helpEntry(ЗIЪ, ЗIй),
         helpEntry(ЗIЯ, ЗIЦ)
      );
      this.addCommand(new IrcChatCommand(), ЗI4, helpEntry(ЗIя, ЗI5));
      this.addCommand(
         new IrcPartyCommand(),
         ЗIэ,
         helpEntry(ЗI2, ЗI6),
         helpEntry(ЗI8, ЗIю),
         helpEntry(ЗIм, ЗIь),
         helpEntry(ЗIи, ЗIе),
         helpEntry(ЗIМ, ЗIч),
         helpEntry(ЗIп, ЗIЫ)
      );
      this.addCommand(new PartyTeleportRequestCommand(), ЗI诶, helpEntry(ЗIБ, ЗI西));
      this.forEach(this::registerCommand);
   }

   public boolean isCommand(String input) {
      String commandText = input.startsWith(this.prefix.toString()) ? input.substring(1) : input;
      return this.findCommand(commandText) != null;
   }

   public Character getPrefix() {
      return this.prefix;
   }

   public CommandDispatcher<ClientSuggestionProvider> getDispatcher() {
      return this.dispatcher;
   }

   public void execute(String input) {
      try {
         if (DimasikClient.getInstance().getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18().нл()) {
            return;
         }

         if (!input.startsWith(this.prefix.toString())) {
            return;
         }

         input = input.substring(1);
         if (input.isEmpty()) {
            return;
         }

         try {
            this.dispatcher.execute(input, null);
         } catch (CommandSyntaxException var4) {
            ClientCommand command = this.findCommand(input);
            if (command == null) {
               ChatMessages.show(ЗI弟);
            } else {
               command.printHelp(this.prefix.toString());
            }
         }
      } catch (Throwable var5) {
         this.errorHandler.accept(var5);
      }
   }

   private static ClientCommand.HelpEntry helpEntry(String syntax, String description) {
      return new ClientCommand.HelpEntry(syntax, description);
   }

   private void registerLiteral(ClientCommand command, String label) {
      LiteralArgumentBuilder root = command.literal(label);
      command.build(root);
      command.addHelp(root, () -> this.prefix.toString());
      this.dispatcher.register(root);
   }

   private void addCommand(ClientCommand command, String description, ClientCommand.HelpEntry... helpEntries) {
      command.setDescription(description);
      command.setHelpEntries(helpEntries);
      this.add(command);
   }

   private void registerCommand(ClientCommand command) {
      this.registerLiteral(command, command.getName());

      for (String alias : command.getAliases()) {
         this.registerLiteral(command, alias);
      }

      DimasikClient.getInstance().getEventBus().register(command);
   }
}
