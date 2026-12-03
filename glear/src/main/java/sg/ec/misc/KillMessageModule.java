package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Random;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class KillMessageModule extends Module {
   private BooleanSetting Нл;
   LivingEntity Й;
   private int РК;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private static final String MODULE_NAME = new String("KillMessage");
   private static final String MODULE_DESCRIPTION = new String("Пишет кастомные сообщения после убийства и сноса тотема");
   private static final String ЩЩш = new String("Троллить при сносе тотема");
   private static final String ЩЩц = new String("спи (-_-)");
   private static final String ЩаЕ = new String("изи (o_o)");
   private static final String ЩаЗ = new String("1 (>_<)");
   private static final String ЩаН = new String("1 спи пока я катаю с Dimasik Client (T_T)");
   private static final String ЩаЩ = new String("изи, ставь лайк если жив (0_0)");
   private static final String Щаа = new String("спи спокойно, респавн рядом (^_^)");
   private static final String Щас = new String("ПРОДАЮТСЯ щенки с тремя хп, цена ноль тотемов (u_u)");
   private static final String Щах = new String("продаётся твой кфг, состояние мусорка, цена ноль рублей (x_x)");
   private static final String Ща必 = new String("Dimasik Client наглядно объяснил тебе что такое ПВП (;_;)");
   private static final String ЩаП = new String("abemish наглядно объяснил о важности кристаллов в ПВП (b-d)");
   private static final String Щаф = new String("прощать не сложно, сложно заново выжить (._.)");
   private static final String Щал = new String("запомни братишка одну благодать, тебя ждёт не победа, а респавн (>:D)");
   private static final String ЩаД = new String("кто имеет Dimasik Client, тот всегда достаточно богат (@_@)");
   private static final String ЩаШ = new String("бедному нужен миллион, богатому нужен abemish (0-0)");
   private static final String ЩаР = new String("мне хватило пяти хп чтобы забрать твои шесть (-_-)");
   private static final String Щаз = new String("в моём детстве не было кристаллов, но я знал что будет Dimasik Client (o_o)");
   private static final String Щар = new String("не спорь со мной, мой пинг непобедим (>_<)");
   private static final String ЩаГ = new String("хахах просто лёгкий фраг (T_T)");
   private static final String Щат = new String("ты чё там вредитель ахахах (0_0)");
   private static final String ЩаА = new String("пастер вышел на связь и сразу вышел из игры (^_^)");
   private static final String Щаг = new String("тебя убили, не расстраивайся, это лучшая часть твоего дня (u_u)");
   private static final String ЩаЖ = new String("найс кфг, дай угадаю, скачал с форума за пять минут (x_x)");
   private static final String ЩаЭ = new String("твой резольвер решил что сегодня выходной (;_;)");
   private static final String ЩаЙ = new String("скажи спасибо что я включил только половину сил (b-d)");
   private static final String ЩаФ = new String("мне даже не пришлось нажимать кнопку, всё само (._.)");
   private static final String ЩаЮ = new String("это не чит, это абсолютная форма руки (>:D)");
   private static final String Щаъ = new String("привет с пересдачи, ты опять не сдал (@_@)");
   private static final String ЩаЛ = new String("в тебе столько же шансов, сколько в моём ауте мимо (0-0)");
   private static final String ЩаO = new String("вернись в лобби и подумай о своём поведении (-_-)");
   private static final String ЩаТ = new String("ты упал, а мой Dimasik Client даже не прогрелся (o_o)");
   private static final String ЩаЧ = new String("лови подарок от abemish, он сегодня щедрый (>_<)");
   private static final String Щав = new String("отдохни братан, респавн бесплатный (T_T)");
   private static final String Щаж = new String("в ПВП как в жизни, кто не успел тот опоздал (0_0)");
   private static final String Щащ = new String("новый сезон, старые проблемы у тебя в голове (^_^)");
   private static final String Ща7 = new String("я сегодня как смурф на паблике, а ты как обычно (u_u)");
   private static final String Щаl = new String("тебя не жалко, жалко только килл фид (x_x)");
   private static final String Щао = new String("ты не проиграл, ты сделал мне хорошую разминку (;_;)");
   private static final String ЩаЪ = new String("тебя убил тот самый ник, которого ты боялся (b-d)");
   private static final String Щай = new String("ты хотел быть как я, но у тебя нет Dimasik Client (._.)");
   private static final String ЩаЯ = new String("абсолютный топ это abemish, а ты пока на стажировке (>:D)");
   private static final String ЩаЦ = new String("у меня есть план, и в нём ты уже мёртв (@_@)");
   private static final String Ща4 = new String("когда играешь с Dimasik Client, друзей заводить не нужно (0-0)");
   private static final String Щая = new String("привет тиммейтам, пока ты летишь на спаун (-_-)");
   private static final String Ща5 = new String("ловил хедшот и думал что это лаг (o_o)");
   private static final String Щаэ = new String("сколько это стоит, спросил ты, ровно один килл (>_<)");
   private static final String Ща2 = new String("ты как мой тренировочный манекен, только дороже (T_T)");
   private static final String Ща6 = new String("спи сладко, завтра будет так же (0_0)");
   private static final String Ща8 = new String("изи катка, изи жизнь, изи ты (^_^)");
   private static final String Щаю = new String("1 по хп, 0 по скиллу (u_u)");
   private static final String Щам = new String("спи малыш, взрослые заняты (x_x)");
   private static final String Щаь = new String("ты опоздал на свой бой на пять секунд (;_;)");
   private static final String Щаи = new String("ПРОДАЮ свой скилл, тебе он явно нужнее (b-d)");
   private static final String Щае = new String("ИЩУ соперника, а это был ты, извини (._.)");
   private static final String ЩаМ = new String("ТРЕБУЕТСЯ нормальный игрок, ты не прошёл собеседование (>:D)");
   private static final String Щач = new String("ОБЪЯВЛЕНИЕ: ты теперь в спектаторах навсегда (@_@)");
   private static final String Щап = new String("РЕКЛАМА: Dimasik Client, ломает таких как ты (0-0)");
   private static final String ЩаЫ = new String("только сегодня abemish раздаёт килы бесплатно, ты первый (-_-)");
   private static final String Ща诶 = new String("скидка на смерть пятьдесят процентов, ты уже воспользовался (o_o)");
   private static final String ЩаБ = new String("акция: убей соперника и получи ещё один респавн (>_<)");
   private static final String Ща西 = new String("внимание, потерян игрок, нашёлся на спауне (T_T)");
   private static final String ЩаК = new String("дорогой дневник, сегодня опять изи (0_0)");
   private static final String Ща弟 = new String("кто не рискует, тот не пьёт чай, а ты не рискнул вовремя (^_^)");
   private static final String ЩаО = new String("мудрость дня: не лезь в бой без Dimasik Client (u_u)");
   private static final String ЩаВ = new String("жизнь как кристалл, взорвалась и всё (x_x)");
   private static final String ЩаЬ = new String("сила не в руках, сила в кфг (;_;)");
   private static final String ЩаУ = new String("не бойся проиграть, бойся проиграть мне (b-d)");
   private static final String Щаб = new String("слабые ищут оправдания, сильные ищут abemish (._.)");
   private static final String ЩаС = new String("упал семь раз, встал шесть, а в седьмой я не дал (>:D)");
   private static final String Щад = new String("каждая смерть делает тебя на один килл ближе к моему счёту (@_@)");
   private static final String ЩаИ = new String("тот кто смеётся последним, обычно я (0-0)");
   private static final String Ща9 = new String("всё что тебя не убивает, делает меня злее, но тебя убило (-_-)");
   private static final String Щак = new String("ты пришёл с мечом, а я с Dimasik Client (o_o)");
   private static final String Ща3 = new String("твоя броня красивая, шкурка дороже, чем ты сам (>_<)");
   private static final String Ща衣 = new String("ты как погода в ноябре, быстро и плохо (T_T)");
   private static final String ЩаХ = new String("заходи ещё, у меня как раз кончились цели (0_0)");
   private static final String Ща1 = new String("опять ты, а я думал сегодня выходной (^_^)");
   private static final String Щан = new String("дай угадаю, это был лаг, да (u_u)");
   private static final String Ща_ = new String("это не удача, это стиль (x_x)");
   private static final String Ща0 = new String("сегодня без боли, только факты, ты проиграл (;_;)");
   private static final String Щау = new String("я не токсичный, я просто честный (b-d)");
   private static final String ЩаI = new String("ну и кто тут мейн (._.)");
   private static final String Щаы = new String("ты в этой катке просто декорация (>:D)");
   private static final String Щаш = new String("мимо тебя не пройдёшь, потому что ты на пути у моего меча (@_@)");
   private static final String Щац = new String("пока ты думал, я уже всё сделал (0-0)");
   private static final String ЩсЕ = new String("а ведь мог выбрать другую профессию (-_-)");
   private static final String ЩсЗ = new String("уровень сложности для тебя слишком высокий, выбери лёгкий (o_o)");
   private static final String ЩсН = new String("пожалуйста, не обижайся, это просто игра, ты просто проиграл (>_<)");
   private static final String ЩсЩ = new String("поздравляю, ты стал частью моей статистики (T_T)");
   private static final String Щса = new String("абсолютно ноль сопротивления, мои поздравления (0_0)");
   private static final String Щсс = new String("твой пинг тоже сдался, не только ты (^_^)");
   private static final String Щсх = new String("это был не бой, это была экскурсия (u_u)");
   private static final String Щс必 = new String("надеюсь тебе понравилось, мне да (x_x)");
   private static final String ЩсП = new String("привет от abemish, он гордится мной, а я гордился бы тобой, но нечем (;_;)");
   private static final String Щсф = new String("abemish сказал бей, и я не промахнулся (b-d)");
   private static final String Щсл = new String("всё что я умею, я взял у abemish (._.)");
   private static final String ЩсД = new String("спасибо abemish за кфг, спасибо тебе за килл (>:D)");
   private static final String ЩсШ = new String("Dimasik Client не просит, он забирает (@_@)");
   private static final String ЩсР = new String("с Dimasik Client даже сон покажется слишком долгим для тебя (0-0)");
   private static final String Щсз = new String("Dimasik Client в деле, ты в спектаторе (-_-)");
   private static final String Щср = new String("без Dimasik Client ты был бы ещё слабее, хотя куда уж (o_o)");
   private static final String ЩсГ = new String("Dimasik Client рекомендует тебе отдохнуть (>_<)");
   private static final String Щст = new String("скачай Dimasik Client и перестань проигрывать (T_T)");
   private static final String ЩсА = new String("даже с обновой ты проиграл, а это уже талант (0_0)");
   private static final String Щсг = new String("такими темпами ты скоро станешь легендой, только не той (^_^)");
   private static final String ЩсЖ = new String("давай ещё раз, мне нравится смотреть как ты падаешь (u_u)");
   private static final String ЩсЭ = new String("ты как интернет в деревне, был и пропал (x_x)");
   private static final String ЩсЙ = new String("ты как понедельник, никто тебя не ждал (;_;)");
   private static final String ЩсФ = new String("ты как невыключенный утюг, всем только проблемы (b-d)");
   private static final String ЩсЮ = new String("тебя нужно сохранить в историю как пример (._.)");
   private static final String Щсъ = new String("не плачь, у тебя ещё есть респавн (>:D)");
   private static final String ЩсЛ = new String("умер, но красиво, в самом плохом смысле (@_@)");
   private static final String ЩсO = new String("ты так старался, что даже я проникся, но убил (0-0)");
   private static final String ЩсТ = new String("ну хоть попытался, это уже хорошо (-_-)");
   private static final String ЩсЧ = new String("в следующий раз бери с собой друзей, вам вместе будет не так обидно (o_o)");
   private static final String Щсв = new String("это я ещё в полсилы (>_<)");
   private static final String Щсж = new String("ты что, думал это тренировка (T_T)");
   private static final String Щсщ = new String("бой окончен, ты можешь расходиться (0_0)");
   private static final String Щс7 = new String("а ты забавный, пока не бьёшься (^_^)");
   private static final String Щсl = new String("ты как розетка без света, толку нет (u_u)");
   private static final String Щсо = new String("тебе бы в поддержку, тут ты бесполезен (x_x)");
   private static final String ЩсЪ = new String("даже мой ник сильнее твоего скилла (;_;)");
   private static final String Щсй = new String("счёт открыт, ты в минусе (b-d)");
   private static final String ЩсЯ = new String("ты теперь просто строчка в чате (._.)");
   private static final String ЩсЦ = new String("добро пожаловать в клуб проигравших, абонемент бесплатный (>:D)");
   private static final String Щс4 = new String("сегодняшний урок: не лезть ко мне, завтра закрепим (@_@)");
   private static final String Щся = new String("это был мастер класс, спасибо что был зрителем (0-0)");
   private static final String Щс5 = new String("всё ещё жив, но только в твоих мечтах (-_-)");
   private static final String Щсэ = new String("ты проиграл битву, но выиграл опыт (o_o)");
   private static final String Щс2 = new String("в следующий раз выйди с нормальным настроем, а не с этим (>_<)");
   private static final String Щс6 = new String("ты хотя бы красиво держал меч, пока падал (T_T)");
   private static final String Щс8 = new String("я бы пожал руку, но ты уже на спауне (0_0)");

   public int эи() {
      return this.РК;
   }

   private void Зт(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundEntityEventPacket var2) {
         Entity var7 = var2.getEntity(MC.level);
         if (var7 != null && var7 != MC.player && var7 instanceof LivingEntity var4 && var2.getEventId() == 35 && var4 == this.Й && this.Нл.getValue()) {
            this.РК++;
            String[] var5 = new String[]{
               this.РК + " тотемов потеряно, а скилла как не было, так и нет (-_-)",
               "уже " + this.РК + " тотемов, ты хоть считаешь (o_o)",
               this.РК + " тотемов, а резольвер тебе всё равно не поможет (>_<)",
               "ты сжёг " + this.РК + " тотемов, как эко раунд без шансов (T_T)",
               "тотем номер " + this.РК + " улетел, овервотч уже в пути (0_0)",
               this.РК + " тотемов на ветер, как гранаты в стену (^_^)",
               "ещё один тотем, итого " + this.РК + ", бэктрек тебя не вернёт (u_u)",
               "ты потерял " + this.РК + " тотемов и ни одного клатча (x_x)",
               "после " + this.РК + " тотемов даже смурф тебя пожалел бы (;_;)",
               this.РК + " тотемов, а прайма у тебя всё равно нет (b-d)",
               "твой кфг сломан так же, как и " + this.РК + " тотемов (._.)",
               this.РК + " тотемов сгорело, раш не удался (>:D)",
               "ты попнул " + this.РК + " тотемов, а я даже не вспотел (@_@)",
               "тотемов потеряно " + this.РК + ", промахов у меня ноль (0-0)",
               "на " + this.РК + " тотемов хватило, а на хедшот не хватило (-_-)",
               this.РК + " тотемов позади, дефьюзить уже нечего (o_o)",
               "ты тратишь тотемы как деньги на закупке, уже " + this.РК + " (>_<)",
               "каждый тотем это раунд, у тебя их уже " + this.РК + " проиграно (T_T)",
               this.РК + " тотемов, и ты всё ещё думаешь что это лаг (0_0)",
               "хвх щик из тебя так себе, " + this.РК + " тотемов потеряно (^_^)",
               "тотем " + this.РК + " лопнул, как твоя уверенность (u_u)",
               "ты как бот на эко: " + this.РК + " тотемов и ноль фрагов (x_x)",
               "сколько можно, уже " + this.РК + " тотемов, пора в лобби (;_;)",
               "тебя тащит только тотем, но снёс я уже " + this.РК + " (b-d)",
               this.РК + " тотемов, и каждый раз мимо скилла (._.)",
               this.РК + " тотемов, твой хитбокс больше, чем твой скилл (>:D)",
               "кристалл взорвался, тотем " + this.РК + " тоже (@_@)",
               "якорь рядом, а тотемов уже " + this.РК + " слито (0-0)",
               "ты как рандом в матчмейкинге: " + this.РК + " тотемов и ноль пользы (-_-)",
               this.РК + " тотемов в офхенде и ни одного умного хода (o_o)",
               "тотем " + this.РК + " сломан, дальше только респавн (>_<)",
               "стоишь на тотемах как на читах без обновы, уже " + this.РК + " (T_T)",
               "снёс " + this.РК + " тотемов, снесу и тебя (0_0)",
               "у тебя " + this.РК + " тотемов потеряно, а у меня ни царапины (^_^)",
               "тотем " + this.РК + " ушёл, как ушла твоя надежда на клатч (u_u)",
               "ты платишь тотемами за ошибки, уже " + this.РК + " (x_x)",
               this.РК + " тотемов слито, сходи хоть на аим тренер (;_;)",
               "ещё тотем, ещё минус, счёт " + this.РК + " (b-d)",
               "тотемы кончаются, итого " + this.РК + ", скоро кончишься и ты (._.)",
               this.РК + " тотемов, а ты всё ещё называешь себя про игроком (>:D)",
               "ты как эко на форс закупе: " + this.РК + " тотемов и ноль толку (@_@)",
               "считай сам, я уже сбился на " + this.РК + " тотемах (0-0)",
               this.РК + " тотемов сгорело, а ты даже не понял как (-_-)",
               "тотем номер " + this.РК + " принял удар вместо тебя, герой (o_o)",
               "у тебя тотемов было много, а стало на " + this.РК + " меньше (>_<)",
               "ты не живой, ты на тотемах, их ушло " + this.РК + " (T_T)",
               this.РК + " тотемов, я просто фармлю твои тотемы (0_0)",
               "ты как смурф без рангов: " + this.РК + " тотемов и ноль побед (^_^)",
               "после " + this.РК + " тотемов пора менять кфг и голову (u_u)",
               "тотем " + this.РК + " в мусорку, как и твой скилл (x_x)",
               this.РК + " тотемов, я бы на твоём месте уже вышел (;_;)",
               "ты раздаёшь тотемы как скины из кейсов, уже " + this.РК + " (b-d)",
               "тотем номер " + this.РК + " лопнул, привет от овервотча (._.)",
               "ещё один тотем в минус, всего " + this.РК + " (>:D)",
               "у меня ноль потерь, у тебя " + this.РК + " тотемов (@_@)",
               this.РК + " тотемов, а ты всё ещё в игре, удивительно (0-0)",
               "тебя спасает инвентарь, но уже " + this.РК + " тотемов слито (-_-)",
               "ты как команда в проигрыше: " + this.РК + " тотемов и ноль тактики (o_o)",
               this.РК + " тотемов, и ни одного нормального удара в ответ (>_<)",
               "тотем " + this.РК + " снесён, вызывай подмогу (T_T)",
               "после " + this.РК + " тотемов тебе пора в тренировочный режим (0_0)",
               "ты как бомба без дефа: " + this.РК + " тотемов и взрыв (^_^)",
               "ты слил " + this.РК + " тотемов, а я только разогрелся (u_u)",
               "тотем " + this.РК + " улетел, следующий твой ход последний (x_x)",
               this.РК + " тотемов потрачено, а толку как от пустой обоймы (;_;)",
               "я попадаю, ты теряешь тотемы, уже " + this.РК + " (b-d)",
               "ты как тиммейт в афк: " + this.РК + " тотемов и никакой пользы (._.)",
               "тотем " + this.РК + " в утиль, ты следующий (>:D)",
               this.РК + " тотемов, и всё это без единого шанса на камбэк (@_@)",
               "ты слил " + this.РК + " тотемов, пора нажимать на выход (0-0)",
               "тотем " + this.РК + " в минус, ты почти без защиты (-_-)",
               "ты как шлак на пабликах: " + this.РК + " тотемов и нулевой скилл (o_o)",
               this.РК + " тотемов слито, а я даже не включал максимум (>_<)",
               "тотем " + this.РК + " разбит, как твои мечты о победе (T_T)",
               "у тебя " + this.РК + " тотемов в минусе, у меня ноль (0_0)",
               "ты снова попнул, итого " + this.РК + ", я начинаю скучать (^_^)",
               this.РК + " тотемов, и всё равно я выиграл (u_u)",
               "тотем " + this.РК + " сломан, расходимся (x_x)"
            };
            String var6 = var5[new Random().nextInt(var5.length)];
            MC.getConnection().sendChat("!" + this.Й.getName().getString() + " " + var6);
         }

         if (var2.getEventId() == 3 && var7 instanceof LivingEntity var8 && !(var8 instanceof LocalPlayer) && var8.equals(this.Й)) {
            String[] var9 = new String[]{
               ЩЩц,
               ЩаЕ,
               ЩаЗ,
               ЩаН,
               ЩаЩ,
               Щаа,
               Щас,
               Щах,
               Ща必,
               ЩаП,
               Щаф,
               Щал,
               ЩаД,
               ЩаШ,
               ЩаР,
               Щаз,
               Щар,
               ЩаГ,
               Щат,
               ЩаА,
               Щаг,
               ЩаЖ,
               ЩаЭ,
               ЩаЙ,
               ЩаФ,
               ЩаЮ,
               Щаъ,
               ЩаЛ,
               ЩаO,
               ЩаТ,
               ЩаЧ,
               Щав,
               Щаж,
               Щащ,
               Ща7,
               Щаl,
               Щао,
               ЩаЪ,
               Щай,
               ЩаЯ,
               ЩаЦ,
               Ща4,
               Щая,
               Ща5,
               Щаэ,
               Ща2,
               Ща6,
               Ща8,
               Щаю,
               Щам,
               Щаь,
               Щаи,
               Щае,
               ЩаМ,
               Щач,
               Щап,
               ЩаЫ,
               Ща诶,
               ЩаБ,
               Ща西,
               ЩаК,
               Ща弟,
               ЩаО,
               ЩаВ,
               ЩаЬ,
               ЩаУ,
               Щаб,
               ЩаС,
               Щад,
               ЩаИ,
               Ща9,
               Щак,
               Ща3,
               Ща衣,
               ЩаХ,
               Ща1,
               Щан,
               Ща_,
               Ща0,
               Щау,
               ЩаI,
               Щаы,
               Щаш,
               Щац,
               ЩсЕ,
               ЩсЗ,
               ЩсН,
               ЩсЩ,
               Щса,
               Щсс,
               Щсх,
               Щс必,
               ЩсП,
               Щсф,
               Щсл,
               ЩсД,
               ЩсШ,
               ЩсР,
               Щсз,
               Щср,
               ЩсГ,
               Щст,
               ЩсА,
               Щсг,
               ЩсЖ,
               ЩсЭ,
               ЩсЙ,
               ЩсФ,
               ЩсЮ,
               Щсъ,
               ЩсЛ,
               ЩсO,
               ЩсТ,
               ЩсЧ,
               Щсв,
               Щсж,
               Щсщ,
               Щс7,
               Щсl,
               Щсо,
               ЩсЪ,
               Щсй,
               ЩсЯ,
               ЩсЦ,
               Щс4,
               Щся,
               Щс5,
               Щсэ,
               Щс2,
               Щс6,
               Щс8
            };
            String var10 = var9[new Random().nextInt(var9.length)];
            MC.getConnection().sendChat("!" + this.Й.getName().getString() + " " + var10);
         }
      }
   }

   public KillMessageModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.Нл = new BooleanSetting(ЩЩш, false);
      this.РК = 0;
      this.packetReceiveEventListener = this::Зт;
      this.playerTickEventListener = this::З弟;
      this.addSettings(new Setting[]{this.Нл});
   }

   @Override
   public void onDisable() {
      this.Й = null;
   }

   public LivingEntity method_8863__LivingEntity_2zo57r() {
      return this.Й;
   }

   public EventListener<PacketReceiveEvent> method_41c__EventListener_1gvw892() {
      return this.packetReceiveEventListener;
   }

   public EventListener<PlayerTickEvent> method_42e__EventListener_1gvw892() {
      return this.playerTickEventListener;
   }

   private void З弟(PlayerTickEvent var1) {
      AttackAuraModule var2 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
      if (var2.method_420__LivingEntity_2zo57r() != null && this.Й != var2.method_420__LivingEntity_2zo57r()) {
         this.Й = var2.method_420__LivingEntity_2zo57r();
         this.РК = 0;
      }
   }

   public BooleanSetting П() {
      return this.Нл;
   }
}
