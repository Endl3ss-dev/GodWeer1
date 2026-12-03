package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class MessengerPanel {
   public static final float ЗН = 1000.0F;
   public static final float ЗЩ = 0.0F;
   public static final float За = 0.0F;
   public static final int ЕИ = 0;
   public static final int Е9 = 0;
   public static final int Ек = 0;
   public static final int Е3 = 0;
   public static final int Е衣 = 0;
   public static final int ЕХ = 0;
   public static final int Е1 = 0;
   public static final int Ен = 0;
   public static final int Е_ = 0;
   public static final int Е0 = 0;
   public static final int Еу = 0;
   private MessengerPanel.Painter field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3;
   private MessengerPanel.PanelState field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff;
   private final List<MessengerPanel.HitRegion> Й = new ArrayList<>();
   private final Map<String, List<String>> Ж = new LinkedHashMap<>();
   private final MessengerAnimationContext field_417__ydXYTVWJaJ7fI9Wg_1g55ukv = new MessengerAnimationContext();
   private String ЕШ = "";
   private String ЕР = "";
   private JsonObject а;
   private JsonObject field_441__JsonObject_76xh9f;
   private boolean Еф;
   private int ЕI;
   private float Зс;
   private String Ез = "";
   private float Зх;
   private long field_31;
   private static final String сюМ = new String("window");
   private static final String сю3 = new String("page");
   private static final String сю衣 = new String("reply");
   private static final float сюч = 22.0F;
   private static final float сюп = 16.0F;
   private static final float сюЫ = 10.0F;
   private static final float сю诶 = 1000.0F;
   private static final float сюБ = 700.0F;
   private static final float сю西 = 24.0F;
   private static final float сюК = 35.0F;
   private static final float сю弟 = 1000.0F;
   private static final float сюО = 700.0F;
   private static final float сюВ = 24.0F;
   private static final int сюЬ = -653651936;
   private static final float сюУ = 248.0F;
   private static final float сюб = 700.0F;
   private static final float сюС = 24.0F;
   private static final int сюд = 100663295;
   private static final float сюИ = 248.0F;
   private static final float сю9 = 700.0F;
   private static final int сюк = 234881023;
   private static final String сюХ = new String("page");
   private static final String сюI = new String("emoji");
   private static final String смЕ = new String("id");
   private static final float сю1 = 20.0F;
   private static final float сюн = 249.0F;
   private static final float сю_ = 751.0F;
   private static final float сю0 = 700.0F;
   private static final float сюу = 10.0F;
   private static final String смЗ = new String("id");
   private static final float сюы = 22.0F;
   private static final float сюш = 0.001F;
   private static final float сюц = 6.0F;
   private static final String смН = new String("context");
   private static final String смЩ = new String("context");
   private static final String смф = new String("Чаты");
   private static final String смА = new String("compose");
   private static final float сма = 24.0F;
   private static final float смс = 0.001F;
   private static final float смх = -6.0F;
   private static final float см必 = 0.01F;
   private static final float смП = 10.0F;
   private static final String смо = new String("Поиск...");
   private static final float смл = 18.0F;
   private static final float смД = 18.5F;
   private static final float смШ = 16.0F;
   private static final float смР = 206.0F;
   private static final float смз = 14.0F;
   private static final float смр = 28.0F;
   private static final float смГ = 28.0F;
   private static final float смт = 8.0F;
   private static final String смЪ = new String("search");
   private static final float смг = 213.0F;
   private static final float смЖ = 21.0F;
   private static final float смЭ = 14.0F;
   private static final float смЙ = 14.0F;
   private static final float смФ = 206.0F;
   private static final float смЮ = 14.0F;
   private static final float смъ = 28.0F;
   private static final float смЛ = 28.0F;
   private static final float смO = 56.0F;
   private static final float смТ = 248.0F;
   private static final int смЧ = 234881023;
   private static final float смв = 14.0F;
   private static final float смж = 68.0F;
   private static final float смщ = 220.0F;
   private static final float см7 = 36.0F;
   private static final float смl = 10.0F;
   private static final String см5 = new String("scroll:chats");
   private static final String см2 = new String("chat");
   private static final float смй = 12.0F;
   private static final float смЯ = 114.0F;
   private static final float смЦ = 246.0F;
   private static final float см4 = 516.0F;
   private static final float смя = 114.0F;
   private static final String см6 = new String("global");
   private static final float смэ = 18.0F;
   private static final String смп = new String("Общий чат");
   private static final String смЫ = new String("title");
   private static final float см8 = 56.0F;
   private static final float смю = 54.0F;
   private static final float смм = 114.0F;
   private static final float смь = 630.0F;
   private static final float сми = 18.0F;
   private static final float сме = 244.0F;
   private static final float смМ = 10.0F;
   private static final int смч = 543201279;
   private static final String см诶 = new String("G");
   private static final String смК = new String("time");
   private static final String смХ = new String("SUB");
   private static final float смБ = 12.0F;
   private static final float см西 = 36.0F;
   private static final String смц = new String("unread");
   private static final float см弟 = 106.0F;
   private static final float смО = 110.0F;
   private static final float смВ = 13.0F;
   private static final float смЬ = 58.0F;
   private static final float смУ = 31.0F;
   private static final float смб = 13.0F;
   private static final int смС = -1073741825;
   private static final float смд = 168.0F;
   private static final float смИ = 12.5F;
   private static final float см9 = 30.0F;
   private static final float смк = 16.0F;
   private static final float см3 = 8.0F;
   private static final int см衣 = -10446849;
   private static final String сьЕ = new String("preview");
   private static final float см1 = 183.0F;
   private static final float смн = 15.0F;
   private static final float см_ = 9.0F;
   private static final float см0 = 198.0F;
   private static final float сму = 9.0F;
   private static final float смI = 14.0F;
   private static final float смы = 9.0F;
   private static final int смш = 1090519039;
   private static final String сьЗ = new String("Начните переписку");
   private static final String сьШ = new String("99+");
   private static final String сьв = new String("Чаты");
   private static final float сьН = 121.0F;
   private static final float сьЩ = 174.0F;
   private static final float сьа = 10.0F;
   private static final float сьс = 58.0F;
   private static final float сьх = 31.0F;
   private static final float сь必 = 19.0F;
   private static final float сьП = 10.0F;
   private static final int сьф = 1627389951;
   private static final int сьл = 1090519039;
   private static final long сьД = 99L;
   private static final String сьж = new String("Контакты");
   private static final float сьР = 208.0F;
   private static final float сьз = 27.0F;
   private static final float сьр = 26.0F;
   private static final float сьГ = 17.0F;
   private static final float сьт = 8.5F;
   private static final int сьА = 543201279;
   private static final float сьг = 221.0F;
   private static final float сьЖ = 29.5F;
   private static final float сьЭ = 9.0F;
   private static final int сьЙ = -10446849;
   private static final float сьФ = 114.0F;
   private static final float сьЮ = 244.0F;
   private static final float сьъ = 630.0F;
   private static final float сьЛ = 114.0F;
   private static final float сьO = 630.0F;
   private static final float сьТ = 248.0F;
   private static final int сьЧ = 234881023;
   private static final String сьщ = new String("Профиль");
   private static final String сь7 = new String("chat");
   private static final String сьl = new String("contacts");
   private static final String сьо = new String("profile");
   private static final String сьЪ = new String("navigation");
   private static final String сь2 = new String("_active");
   private static final String сьБ = new String("chat");
   private static final float сьй = 18.0F;
   private static final float сьЯ = 18.0F;
   private static final float сьЦ = 644.5F;
   private static final float сь4 = 36.0F;
   private static final float сья = 28.0F;
   private static final float сь5 = 10.0F;
   private static final int сьэ = 543201279;
   private static final String сь西 = new String("global");
   private static final float сь6 = 8.0F;
   private static final float сь8 = 650.5F;
   private static final float сью = 16.0F;
   private static final float сьм = 16.0F;
   private static final float сьь = 675.5F;
   private static final float сьи = 9.0F;
   private static final int сье = -10446849;
   private static final int сьМ = 1090519039;
   private static final float сьч = 30.0F;
   private static final float сьп = 639.0F;
   private static final float сьЫ = 60.0F;
   private static final float сь诶 = 56.0F;
   private static final String сьК = new String("global");
   private static final String сь弟 = new String("chats");
   private static final String сьО = new String("chat");
   private static final String сьВ = new String("id");
   private static final String сьЬ = new String("global");
   private static final String сьУ = new String("chat");
   private static final String сьб = new String("peer");
   private static final String сьС = new String("Общий чат");
   private static final String сьд = new String("name");
   private static final String сь0 = new String("online");
   private static final String сьу = new String("в чате");
   private static final float сьИ = 249.0F;
   private static final float сь9 = 751.0F;
   private static final float ськ = 56.0F;
   private static final int сь3 = 67108863;
   private static final float сь衣 = 620.0F;
   private static final float сьХ = 14.0F;
   private static final float сь1 = 267.0F;
   private static final float сьн = 12.0F;
   private static final float сь_ = 14.0F;
   private static final String сьI = new String("Недавно");
   private static final String сиЩ = new String("id");
   private static final String сиР = new String("phone");
   private static final float сьы = 610.0F;
   private static final float сьш = 10.0F;
   private static final float сьц = 267.0F;
   private static final float сиЕ = 32.0F;
   private static final float сиЗ = 10.0F;
   private static final int сиН = 1090519039;
   private static final String сиO = new String("video");
   private static final float сиа = 267.0F;
   private static final float сис = 7.0F;
   private static final float сих = 610.0F;
   private static final float си必 = 42.0F;
   private static final float сиП = 916.0F;
   private static final float сиф = 13.0F;
   private static final float сил = 30.0F;
   private static final float сиД = 30.0F;
   private static final float сиШ = 8.0F;
   private static final String си4 = new String("pinned");
   private static final float сиз = 924.0F;
   private static final float сир = 21.0F;
   private static final float сиГ = 14.0F;
   private static final float сит = 14.0F;
   private static final float сиА = 916.0F;
   private static final float сиг = 13.0F;
   private static final float сиЖ = 30.0F;
   private static final float сиЭ = 30.0F;
   private static final float сиЙ = 952.0F;
   private static final float сиФ = 13.0F;
   private static final float сиЮ = 30.0F;
   private static final float сиъ = 30.0F;
   private static final float сиЛ = 8.0F;
   private static final String сия = new String("id");
   private static final float сиТ = 960.0F;
   private static final float сиЧ = 21.0F;
   private static final float сив = 14.0F;
   private static final float сиж = 14.0F;
   private static final float сищ = 952.0F;
   private static final float си7 = 13.0F;
   private static final float сиl = 30.0F;
   private static final float сио = 30.0F;
   private static final float сиЪ = 249.0F;
   private static final float сий = 56.0F;
   private static final float сиЯ = 751.0F;
   private static final int сиЦ = 234881023;
   private static final String си6 = new String("id");
   private static final String сие = new String("Закреплённое сообщение");
   private static final float си5 = 142.0F;
   private static final float сиэ = 110.0F;
   private static final float си2 = 564.0F;
   private static final String сиМ = new String("text");
   private static final float си8 = 267.0F;
   private static final float сию = 68.0F;
   private static final float сим = 715.0F;
   private static final float сиь = 32.0F;
   private static final float сии = 10.0F;
   private static final String сиб = new String("id");
   private static final String сид = new String("hasMore");
   private static final float сич = 680.0F;
   private static final float сип = 11.0F;
   private static final float сиЫ = 282.0F;
   private static final float си诶 = 77.0F;
   private static final float сиБ = 11.0F;
   private static final int си西 = 1627389951;
   private static final float сиК = 267.0F;
   private static final float си弟 = 68.0F;
   private static final float сиО = 715.0F;
   private static final float сиВ = 32.0F;
   private static final float сиЬ = 53.0F;
   private static final float сиУ = 53.0F;
   private static final String сиИ = new String("Ранние сообщения");
   private static final float сиС = 20.0F;
   private static final String сиц = new String("id");
   private static final String сеЩ = new String("Пока нет сообщений");
   private static final float си9 = 624.5F;
   private static final float сик = 73.0F;
   private static final float си3 = 10.0F;
   private static final int си衣 = -10446849;
   private static final float сиХ = 524.0F;
   private static final float си1 = 63.0F;
   private static final float син = 201.0F;
   private static final float си_ = 29.0F;
   private static final float си0 = 250.0F;
   private static final float сиу = 100.0F;
   private static final float сиI = 749.0F;
   private static final float сиы = 480.0F;
   private static final float сиш = 100.0F;
   private static final String сеа = new String("Загружаем переписку…");
   private static final float сеЕ = 18.0F;
   private static final float сеЗ = 8.0F;
   private static final float сеН = 53.0F;
   private static final String сеГ = new String("latest");
   private static final String сеЖ = new String("К новым сообщениям");
   private static final float сес = 12.0F;
   private static final float сех = 36.0F;
   private static final float се必 = 624.5F;
   private static final float сеП = 301.0F;
   private static final float сеф = 35.0F;
   private static final float сел = 20.0F;
   private static final float сеД = 624.5F;
   private static final float сеШ = 311.0F;
   private static final float сеР = 12.0F;
   private static final int сез = 1627389951;
   private static final float сер = 100.0F;
   private static final String сеЯ = new String("id");
   private static final float сет = 20.0F;
   private static final float сеА = 0.001F;
   private static final float сег = 4.0F;
   private static final String сеЦ = new String("id");
   private static final float сеЭ = 798.0F;
   private static final float сеЙ = 537.0F;
   private static final float сеФ = 184.0F;
   private static final float сеЮ = 30.0F;
   private static final float сеъ = 12.0F;
   private static final float сеЛ = 890.0F;
   private static final float сеO = 546.0F;
   private static final float сеТ = 10.0F;
   private static final int сеЧ = -10446849;
   private static final float сев = 798.0F;
   private static final float сеж = 537.0F;
   private static final float сещ = 184.0F;
   private static final float се7 = 30.0F;
   private static final float сеl = 249.0F;
   private static final float сео = 580.0F;
   private static final float сеЪ = 751.0F;
   private static final int сей = 234881023;
   private static final String се4 = new String("reply");
   private static final String сея = new String("reply");
   private static final String се6 = new String("Изменить: ");
   private static final String се8 = new String("Ответ: ");
   private static final float се5 = 22.0F;
   private static final float сеэ = 0.001F;
   private static final float се2 = 5.0F;
   private static final String сею = new String("text");
   private static final String сеп = new String("×");
   private static final String сеИ = new String("smile");
   private static final float сем = 565.0F;
   private static final float сеь = 10.0F;
   private static final float сеи = 335.0F;
   private static final float сее = 595.0F;
   private static final float сеМ = 10.0F;
   private static final int сеч = -10446849;
   private static final String сец = new String("Сообщение");
   private static final float сеЫ = 910.0F;
   private static final float се诶 = 590.0F;
   private static final float сеБ = 17.0F;
   private static final int се西 = 1627389951;
   private static final float сеК = 900.0F;
   private static final float се弟 = 584.0F;
   private static final float сеО = 28.0F;
   private static final float сеВ = 29.0F;
   private static final float сеЬ = 279.0F;
   private static final float сеУ = 624.5F;
   private static final float себ = 32.0F;
   private static final float сеС = 32.0F;
   private static final float сед = 10.0F;
   private static final String сМ必 = new String("send");
   private static final float се9 = 287.0F;
   private static final float сек = 632.5F;
   private static final float се3 = 16.0F;
   private static final float се衣 = 16.0F;
   private static final float сеХ = 279.0F;
   private static final float се1 = 624.5F;
   private static final float сен = 32.0F;
   private static final float се_ = 32.0F;
   private static final float се0 = 321.0F;
   private static final float сеу = 620.5F;
   private static final float сеI = 607.0F;
   private static final float сеы = 40.0F;
   private static final float сеш = 12.0F;
   private static final String сМГ = new String("people");
   private static final float сМЕ = 13.0F;
   private static final float сМЗ = 938.0F;
   private static final float сМН = 624.5F;
   private static final float сМЩ = 32.0F;
   private static final float сМа = 32.0F;
   private static final float сМс = 10.0F;
   private static final int сМх = -10446849;
   private static final String сМт = new String("online");
   private static final float сМП = 946.0F;
   private static final float сМф = 632.5F;
   private static final float сМл = 16.0F;
   private static final float сМД = 16.0F;
   private static final float сМШ = 938.0F;
   private static final float сМР = 624.5F;
   private static final float сМз = 32.0F;
   private static final float сМр = 32.0F;
   private static final String сМА = new String("name");
   private static final String сМг = new String("id");
   private static final String сМЖ = new String("Сообщество Dimasik");
   private static final String сМЭ = new String(", ");
   private static final String сМЙ = new String("deleted");
   private static final String сМФ = new String("Сообщение удалено");
   private static final String сМЮ = new String("text");
   private static final String сМв = new String("time");
   private static final String сМо = new String("global");
   private static final float сМъ = 464.0F;
   private static final float сМЛ = 12.0F;
   private static final float сМO = 195.0F;
   private static final float сМТ = 12.0F;
   private static final float сМЧ = 32.0F;
   private static final String сМй = new String("reply");
   private static final float сМж = 10.0F;
   private static final float сМщ = 20.0F;
   private static final float сМ7 = 12.0F;
   private static final float сМl = 32.0F;
   private static final String сМЦ = new String("forwarded");
   private static final float сМЪ = 20.0F;
   private static final String сМя = new String("reactions");
   private static final float сМЯ = 36.0F;
   private static final String сМэ = new String("id");
   private static final float сМ4 = 20.0F;
   private static final String сМ8 = new String("author");
   private static final float сМ5 = 27.0F;
   private static final String сМе = new String("name");
   private static final float сМ2 = 20.0F;
   private static final float сМ6 = 540.0F;
   private static final String сММ = new String("author");
   private static final float сМю = 947.0F;
   private static final float сМм = 302.0F;
   private static final float сМь = 20.0F;
   private static final float сМи = 9.0F;
   private static final String сМК = new String("forwarded");
   private static final String сМ弟 = new String("Переслано от ");
   private static final float сМч = 32.0F;
   private static final float сМп = 10.0F;
   private static final float сМЫ = 16.0F;
   private static final float сМ诶 = 10.0F;
   private static final int сМБ = -10446849;
   private static final float сМ西 = 20.0F;
   private static final String сМО = new String("forwarded");
   private static final String сМИ = new String("reply");
   private static final String сМ衣 = new String("replyName");
   private static final float сМВ = 32.0F;
   private static final float сМЬ = 10.0F;
   private static final float сМУ = 16.0F;
   private static final float сМб = 10.0F;
   private static final int сМС = -10446849;
   private static final float сМд = 20.0F;
   private static final String сМу = new String("replyText");
   private static final float сМ9 = 16.0F;
   private static final float сМк = 27.0F;
   private static final int сМ3 = -10446849;
   private static final String счс = new String("deleted");
   private static final float сМХ = 45.0F;
   private static final float сМ1 = 10.0F;
   private static final float сМн = 24.0F;
   private static final float сМ_ = 10.0F;
   private static final int сМ0 = -10446849;
   private static final String счП = new String("edited");
   private static final float сМI = 45.0F;
   private static final float сМы = 10.0F;
   private static final float сМш = 24.0F;
   private static final float сМц = 13.0F;
   private static final float счЕ = 10.0F;
   private static final int счЗ = 1627389951;
   private static final float счН = 36.0F;
   private static final float счЩ = 16.0F;
   private static final float сча = 12.0F;
   private static final String счф = new String("ред. ");
   private static final int счх = 1627389951;
   private static final float сч必 = 16.0F;
   private static final String счл = new String("time");
   private static final String счр = new String("pending");
   private static final String счг = new String("reactions");
   private static final float счД = 16.0F;
   private static final float счШ = 10.0F;
   private static final float счР = 14.0F;
   private static final float счз = 10.0F;
   private static final String счЖ = new String("emoji");
   private static final int счГ = 1627389951;
   private static final int счт = -10446849;
   private static final float счА = 16.0F;
   private static final String счЭ = new String("count");
   private static final String счЮ = new String("id");
   private static final String счв = new String("mine");
   private static final float счЙ = 33.0F;
   private static final float счФ = 9.0F;
   private static final String счэ = new String("pending");
   private static final float счъ = 20.0F;
   private static final float счЛ = 3.0F;
   private static final float счO = 25.0F;
   private static final float счТ = 20.0F;
   private static final float счЧ = 8.0F;
   private static final String счч = new String("menu_tip");
   private static final int счж = 543201279;
   private static final int счщ = 150994943;
   private static final float сч7 = 5.0F;
   private static final float счl = 23.0F;
   private static final float счо = 16.0F;
   private static final float счЪ = 24.0F;
   private static final float счй = 20.0F;
   private static final float счЯ = 9.0F;
   private static final int счЦ = 1627389951;
   private static final float сч4 = 25.0F;
   private static final float счя = 20.0F;
   private static final float сч5 = 4.0F;
   private static final String счд = new String("reply");
   private static final float сч2 = 100.0F;
   private static final float сч6 = 564.0F;
   private static final float сч8 = 249.0F;
   private static final float счю = 751.0F;
   private static final float счм = 700.0F;
   private static final float счь = 267.0F;
   private static final float счи = 822.0F;
   private static final float сче = 68.0F;
   private static final float счМ = 424.0F;
   private static final String счИ = new String("forward");
   private static final float счп = 98.0F;
   private static final float счЫ = 9.0F;
   private static final float сч诶 = 18.0F;
   private static final float счБ = 9.0F;
   private static final float сч西 = 160.0F;
   private static final float счК = 156.0F;
   private static final float сч弟 = 20.0F;
   private static final float счО = 16.0F;
   private static final float счВ = 160.0F;
   private static final float счЬ = 156.0F;
   private static final float счУ = 20.0F;
   private static final int счб = -233168591;
   private static final int счС = 1082167464;
   private static final String сч9 = new String("copy");
   private static final String счк = new String("delete");
   private static final String сч3 = new String("Ответить");
   private static final String сч衣 = new String("Переслать");
   private static final String счХ = new String("Скопировать");
   private static final String сч1 = new String("Удалить");
   private static final String спФ = new String("Переслать сообщение");
   private static final String спЮ = new String("Контакты");
   private static final float счн = 16.0F;
   private static final float сч_ = 59.0F;
   private static final float сч0 = 87.0F;
   private static final float счу = 130.0F;
   private static final float счI = 7.0F;
   private static final float счы = 50.0F;
   private static final float счш = 78.0F;
   private static final float счц = 121.0F;
   private static final float спЕ = 14.0F;
   private static final float спЗ = 14.0F;
   private static final float спН = 14.0F;
   private static final float спЩ = 42.0F;
   private static final float спа = 4.0F;
   private static final float спс = 14.0F;
   private static final int спх = -38551;
   private static final int сп必 = -419430401;
   private static final float спП = 5.0F;
   private static final float спф = 150.0F;
   private static final float спл = 28.0F;
   private static final float спД = 14.0F;
   private static final float спШ = 43.0F;
   private static final float спР = 132.0F;
   private static final int спз = 553648127;
   private static final float спр = 14.0F;
   private static final float спГ = 114.0F;
   private static final float спт = 132.0F;
   private static final int спА = 553648127;
   private static final float спг = 471.0F;
   private static final float спЖ = 105.0F;
   private static final float спЭ = 308.0F;
   private static final float спЙ = 490.0F;
   private static final String спъ = new String("contacts_active");
   private static final String спж = new String("Поиск...");
   private static final String спщ = new String("search");
   private static final float спЛ = 489.0F;
   private static final float спO = 169.0F;
   private static final float спТ = 272.0F;
   private static final float спЧ = 36.0F;
   private static final float спв = 10.0F;
   private static final String спЦ = new String("scroll:contacts");
   private static final String сп2 = new String("name");
   private static final float сп7 = 12.0F;
   private static final float спl = 482.0F;
   private static final float спо = 216.0F;
   private static final float спЪ = 279.0F;
   private static final float спй = 325.0F;
   private static final float спЯ = 216.0F;
   private static final String сп6 = new String("id");
   private static final float сп4 = 18.0F;
   private static final float спя = 54.0F;
   private static final float сп5 = 216.0F;
   private static final float спэ = 541.0F;
   private static final String спп = new String("online");
   private static final String спЫ = new String("В сети");
   private static final float сп8 = 492.0F;
   private static final float спю = 9.0F;
   private static final float спм = 205.0F;
   private static final float спь = 13.0F;
   private static final float спи = 538.0F;
   private static final float спе = 11.5F;
   private static final float спМ = 13.0F;
   private static final int спч = -1073741825;
   private static final String сп诶 = new String("Недавно");
   private static final String спИ = new String("Никого не найдено");
   private static final String сп0 = new String("Добавить Контакт");
   private static final float спБ = 538.0F;
   private static final float сп西 = 30.5F;
   private static final float спК = 10.0F;
   private static final int сп弟 = 1090519039;
   private static final float спО = 482.0F;
   private static final float спВ = 216.0F;
   private static final float спЬ = 279.0F;
   private static final float спУ = 541.0F;
   private static final float спб = 54.0F;
   private static final float спС = 216.0F;
   private static final float спд = 65.0F;
   private static final String сЫЩ = new String("Закрыть");
   private static final float сп9 = 625.0F;
   private static final float спк = 260.0F;
   private static final float сп3 = 12.0F;
   private static final int сп衣 = 1627389951;
   private static final float спХ = 472.0F;
   private static final float сп1 = 541.0F;
   private static final float спн = 306.0F;
   private static final int сп_ = 234881023;
   private static final String сЫШ = new String("id");
   private static final float спу = 493.0F;
   private static final float спI = 559.0F;
   private static final float спы = 14.0F;
   private static final int спш = -10446849;
   private static final float спц = 489.0F;
   private static final float сЫЕ = 548.0F;
   private static final float сЫЗ = 155.0F;
   private static final float сЫН = 36.0F;
   private static final String сЫР = new String("id");
   private static final float сЫа = 758.0F;
   private static final float сЫс = 559.0F;
   private static final float сЫх = 14.0F;
   private static final int сЫ必 = -10446849;
   private static final float сЫП = 682.0F;
   private static final float сЫф = 548.0F;
   private static final float сЫл = 82.0F;
   private static final float сЫД = 36.0F;
   private static final String сЫз = new String("global");
   private static final String сЫр = new String("name");
   private static final String сЫГ = new String("Общий чат");
   private static final String сЫт = new String("global");
   private static final String сЫА = new String("chats");
   private static final String сЫг = new String("profile");
   private static final String сЫЖ = new String("chat");
   private static final String сЫЭ = new String("id");
   private static final String сЫЙ = new String("name");
   private static final String сЫФ = new String("title");
   private static final String сЫЮ = new String("people");
   private static final String сЫъ = new String("id");
   private static final String сЫв = new String("Новый контакт");
   private static final String сЫж = new String("contacts_active");
   private static final float сЫЛ = 471.0F;
   private static final float сЫO = 267.0F;
   private static final float сЫТ = 308.0F;
   private static final float сЫЧ = 166.0F;
   private static final String сЫй = new String("Имя");
   private static final String сЫЯ = new String("contact_name");
   private static final float сЫщ = 489.0F;
   private static final float сЫ7 = 331.0F;
   private static final float сЫl = 272.0F;
   private static final float сЫо = 36.0F;
   private static final float сЫЪ = 10.0F;
   private static final String сЫ2 = new String("Добавить");
   private static final String сЫь = new String("Отмена");
   private static final float сЫЦ = 12.0F;
   private static final float сЫ4 = 472.0F;
   private static final float сЫя = 378.0F;
   private static final float сЫ5 = 306.0F;
   private static final int сЫэ = 234881023;
   private static final String сЫС = new String("Профиль");
   private static final float сЫ6 = 492.0F;
   private static final float сЫ8 = 395.5F;
   private static final float сЫю = 14.0F;
   private static final int сЫм = -10446849;
   private static final String сЫд = new String("profile_active");
   private static final float сЫи = 760.0F;
   private static final float сЫе = 395.5F;
   private static final float сЫМ = 14.0F;
   private static final int сЫч = -10446849;
   private static final float сЫп = 485.0F;
   private static final float сЫЫ = 386.0F;
   private static final float сЫ诶 = 105.0F;
   private static final float сЫБ = 35.0F;
   private static final float сЫ西 = 696.0F;
   private static final float сЫК = 386.0F;
   private static final float сЫ弟 = 70.0F;
   private static final float сЫО = 35.0F;
   private static final float сЫВ = 471.0F;
   private static final float сЫЬ = 294.0F;
   private static final float сЫУ = 308.0F;
   private static final float сЫб = 112.0F;
   private static final String сЫИ = new String("id");
   private static final String сЫ9 = new String("name");
   private static final String с诶Н = new String("role");
   private static final String с诶Щ = new String("USER");
   private static final float сЫк = 489.0F;
   private static final float сЫ3 = 358.0F;
   private static final float сЫ衣 = 210.0F;
   private static final float сЫХ = 110.0F;
   private static final float сЫ1 = 10.0F;
   private static final float сЫн = 13.0F;
   private static final float сЫ_ = 534.0F;
   private static final float сЫ0 = 360.0F;
   private static final float сЫу = 13.0F;
   private static final float сЫI = 110.0F;
   private static final float сЫы = 10.0F;
   private static final float сЫш = 749.0F;
   private static final float сЫц = 361.0F;
   private static final float с诶Е = 10.0F;
   private static final int с诶З = -10446849;
   private static final String с诶а = new String("status");
   private static final String с诶с = new String("status");
   private static final String с诶Ш = new String("date");
   private static final String с诶Р = new String("created");
   private static final float с诶х = 120.0F;
   private static final float с诶必 = 10.0F;
   private static final float с诶П = 534.0F;
   private static final float с诶ф = 379.0F;
   private static final float с诶л = 10.0F;
   private static final int с诶Д = 1627389951;
   private static final String с诶з = new String("dd.MM.yyyy");
   private static final String с诶р = new String("created");
   private static final String с诶щ = new String("Статус");
   private static final String с诶7 = new String("profile_active");
   private static final float с诶Г = 751.0F;
   private static final float с诶т = 379.0F;
   private static final float с诶А = 10.0F;
   private static final int с诶г = 1627389951;
   private static final float с诶Ж = 669.0F;
   private static final float с诶Э = 353.0F;
   private static final float с诶Й = 91.0F;
   private static final float с诶Ф = 41.0F;
   private static final float с诶Ю = 489.0F;
   private static final float с诶ъ = 353.0F;
   private static final float с诶Л = 170.0F;
   private static final float с诶O = 46.0F;
   private static final float с诶Т = 471.0F;
   private static final float с诶Ч = 267.0F;
   private static final float с诶в = 308.0F;
   private static final float с诶ж = 166.0F;
   private static final String с诶Ц = new String("Ваш статус");
   private static final String с诶6 = new String("Сохранить");
   private static final float с诶l = 489.0F;
   private static final float с诶о = 331.0F;
   private static final float с诶Ъ = 272.0F;
   private static final float с诶й = 36.0F;
   private static final float с诶Я = 10.0F;
   private static final String с诶и = new String("Отмена");
   private static final float с诶4 = 12.0F;
   private static final float с诶я = 472.0F;
   private static final float с诶5 = 378.0F;
   private static final float с诶э = 306.0F;
   private static final int с诶2 = 234881023;
   private static final String с诶Х = new String("Подключение…");
   private static final float с诶8 = 492.0F;
   private static final float с诶ю = 395.5F;
   private static final float с诶м = 14.0F;
   private static final int с诶ь = -10446849;
   private static final String с诶1 = new String("notice");
   private static final float с诶е = 760.0F;
   private static final float с诶М = 395.5F;
   private static final float с诶ч = 14.0F;
   private static final int с诶п = -10446849;
   private static final float с诶Ы = 485.0F;
   private static final float с诶诶 = 386.0F;
   private static final float с诶Б = 105.0F;
   private static final float с诶西 = 35.0F;
   private static final float с诶К = 696.0F;
   private static final float с诶弟 = 386.0F;
   private static final float с诶О = 70.0F;
   private static final float с诶В = 35.0F;
   private static final float с诶Ь = 279.0F;
   private static final float с诶У = 577.0F;
   private static final float с诶б = 245.0F;
   private static final float с诶С = 36.0F;
   private static final float с诶д = 12.0F;
   private static final float с诶И = 585.0F;
   private static final float с诶9 = 20.0F;
   private static final float с诶к = 579.0F;
   private static final float с诶3 = 31.0F;
   private static final float с诶衣 = 32.0F;
   private static final String с诶_ = new String("notice");
   private static final String сБА = new String("?");
   private static final int с诶н = 1627389951;
   private static final String сБМ = new String("chat");
   private static final float с诶0 = 18.0F;
   private static final float с诶у = 0.001F;
   private static final float с诶I = 4.0F;
   private static final float с诶ы = 680.0F;
   private static final float с诶ш = 10.0F;
   private static final float с诶ц = 624.5F;
   private static final float сБЕ = 679.0F;
   private static final float сБЗ = 650.0F;
   private static final float сБН = 10.0F;
   private static final float сБЩ = 26.0F;
   private static final float сБа = 21.0F;
   private static final float сБс = 18.0F;
   private static final float сБх = 14.0F;
   private static final float сБ必 = 272.0F;
   private static final float сБП = 19.0F;
   private static final float сБф = 16.0F;
   private static final float сБл = 16.0F;
   private static final float сБД = 52.0F;
   private static final int сБШ = 234881023;
   private static final float сБР = 36.0F;
   private static final float сБз = 36.0F;
   private static final float сБр = 18.0F;
   private static final int сБГ = 1080072191;
   private static final int сБт = 285212671;
   private static final String сБч = new String("id");
   private static final float сБг = 18.0F;
   private static final float сБЖ = 10.0F;
   private static final float сБЭ = 13.0F;
   private static final int сБЙ = -10446849;
   private static final int сБФ = -2130706433;
   private static final int сБЮ = 150994943;
   private static final int сБъ = 318767103;
   private static final float сБЛ = 18.0F;
   private static final int сБO = -10446849;
   private static final float сБТ = 0.65F;
   private static final float сБЧ = 14.0F;
   private static final float сБв = 32.0F;
   private static final float сБж = 12.0F;
   private static final float сБщ = 12.0F;
   private static final float сБ7 = 12.0F;
   private static final float сБl = 12.0F;
   private static final float сБо = 14.0F;
   private static final float сБЪ = 14.0F;
   private static final float сБй = 1.21F;
   private static final float сБЯ = 4.0F;
   private static final float сБЦ = 8.0F;
   private static final float сБ4 = 8.0F;
   private static final float сБя = 8.0F;
   private static final float сБ5 = 16.0F;
   private static final int сБэ = 543201279;
   private static final int сБ2 = 654311423;
   private static final float сБ6 = 24.0F;
   private static final float сБ8 = 10.0F;
   private static final float сБю = 20.0F;
   private static final int сБм = -10446849;
   private static final int сБь = 184549375;
   private static final int сБи = 234881023;
   private static final float сБе = 248.0F;
   private static final String сБУ = new String("\n");
   private static final String сБб = new String(" ");
   private static final float сБп = 18.0F;
   private static final float сБЫ = 28.0F;
   private static final float сБ诶 = 10.0F;
   private static final float сББ = 0.5F;
   private static final int сБ西 = 285212671;
   private static final float сБК = 9.0F;
   private static final float сБ弟 = 0.5F;
   private static final int сБО = -10446849;
   private static final float сБВ = 0.45F;
   private static final int сБЬ = 16777215;
   private static final String сБС = new String("name");
   private static final String сБд = new String("name");
   private static final String сБИ = new String("id");
   private static final String сБк = new String("id");
   private static final String сБ3 = new String("chat");
   private static final float сБ9 = 249.0F;
   private static final String сБ衣 = new String("global");
   private static final String сБХ = new String("Общий чат");
   private static final String сБ1 = new String("title");
   private static final String сБн = new String("chat");
   private static final String сБ_ = new String("title");
   private static final String сБ0 = new String("name");
   private static final String сБу = new String("profile");
   private static final String сБI = new String("❤");
   private static final String сБы = new String("ð");
   private static final String сБш = new String("ð");
   private static final String сБц = new String("ð");
   private static final String с西Е = new String("ð");
   private static final String с西З = new String("ð");
   private static final String с西Н = new String("ð");
   private static final String с西Щ = new String("HH:mm");
   private static final String[] field_441__String_10kvj7pArray1 = new String[]{сБI, сБы, сБш, сБц, с西Е, с西З, с西Н};
   private static final DateTimeFormatter field_417__DateTimeFormatter_swfmrw = DateTimeFormatter.ofPattern(с西Щ);

   private List<String> method_421__List_1wvunsu(String var1, float var2, float var3, int var4) {
      String var5 = var2 + ":" + var3 + ":" + var4 + ":" + var1;
      List<String> sx = this.Ж.get(var5);
      if (sx != null) {
         return sx;
      } else {
         List sxx = new ArrayList();

         for (String sxxx : var1.split(сБУ, -1)) {
            StringBuilder sxxxx = new StringBuilder();

            for (int sxxxxx : sxxx.codePoints().toArray()) {
               String sxxxxxx = Character.toString(sxxxxx);

               while (!sxxxx.isEmpty() && this.С(sxxxx + sxxxxxx, var3, var4) > var2) {
                  int sxxxxxxx = sxxxx.lastIndexOf(сБб);
                  if (sxxxxxxx > 0) {
                     sxx.add(sxxxx.substring(0, sxxxxxxx));
                     sxxxx.delete(0, sxxxxxxx + 1);
                  } else {
                     sxx.add(sxxxx.toString());
                     sxxxx.setLength(0);
                  }
               }

               sxxxx.append(sxxxxxx);
            }

            sxx.add(sxxxx.toString());
         }

         if (this.Ж.size() >= 512) {
            this.Ж.clear();
         }

         this.Ж.put(var5, sxx);
         return sxx;
      }
   }

   private void С0() {
      this.С(this.ъ(смф), 18.0F, 18.5F, 16.0F, 600, -1);
      this.Ж(206.0F, 14.0F, 28.0F, 28.0F, 8.0F);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ъ(смА, 213.0F, 21.0F, 14.0F, 14.0F);
      this.С(206.0F, 14.0F, 28.0F, 28.0F, MessengerPanel.Action.NEW_CONTACT, null);
      this.З(0.0F, 56.0F, 248.0F, 1.0F, 0.0F, 234881023);
      this.С(
         this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_qeY5TtrqWsqMIuHX_hh8jdk,
         14.0F,
         68.0F,
         220.0F,
         36.0F,
         10.0F,
         this.ъ(смо),
         смЪ,
         12.0F,
         600,
         MessengerPanel.Action.SEARCH
      );
      List<JsonObject> var1 = this.method_44a__List_1wvunsu();
      this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аи = Math.clamp(
         this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аи, 0.0F, (float)Math.max(0, var1.size() * 56 + 2 - 516)
      );
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ю(1.0F, 114.0F, 246.0F, 516.0F);
      float var2 = 114.0F
         - this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv
            .м(см5, this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аи, this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аи, 18.0F);

      for (JsonObject var4 : var1) {
         String var5 = Б(var4, см2, "");
         boolean var6 = var5.equals(см6);
         boolean var7 = var5.equals(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ);
         float var8 = var6 ? 56.0F : 54.0F;
         if (var2 + var8 > 114.0F && var2 < 630.0F) {
            float var9 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м("selected:" + var5, var7 ? 1.0F : 0.0F, var7 ? 1.0F : 0.0F, 18.0F);
            this.З(2.0F, var2, 244.0F, var8, 10.0F, С(543201279, var9));
            String var10 = var6 ? this.ъ(смп) : Б(var4, смЫ, var5);
            this.С(var6 ? см诶 : var10, 12.0F, var2 + (var8 - 36.0F) / 2.0F, var7);
            String var11 = С(method_417__long(var4, смК));
            float var12 = var6 ? 106.0F : 110.0F;
            this.С(this.method_421__String_10kvj7p(var10, var12, 13.0F, 600), 58.0F, var2 + (var8 - 31.0F) / 2.0F, 13.0F, 600, var7 ? -1 : -1073741825);
            if (var6) {
               this.З(168.0F, var2 + 12.5F, 30.0F, 16.0F, 8.0F, -10446849);
               this.З(смХ, 183.0F, var2 + 15.0F, 9.0F, 700, -1);
            } else if (!var11.isEmpty()) {
               this.С(var11, 198.0F - this.С(var11, 9.0F, 600), var2 + 14.0F, 9.0F, 600, 1090519039);
            }

            long var13 = method_417__long(var4, смц);
            String var15 = Б(var4, сьЕ, "");
            if (var15.isBlank()) {
               var15 = this.ъ(сьЗ);
            }

            this.С(
               this.method_421__String_10kvj7p(var15, var13 > 0L ? 121.0F : 174.0F, 10.0F, 500),
               58.0F,
               var2 + (var8 - 31.0F) / 2.0F + 19.0F,
               10.0F,
               500,
               var7 ? 1627389951 : 1090519039
            );
            if (var13 > 0L) {
               String var16 = var13 > 99L ? сьШ : Long.toString(var13);
               this.З(208.0F, var2 + 27.0F, 26.0F, 17.0F, 8.5F, 543201279);
               this.З(var16, 221.0F, var2 + 29.5F, 9.0F, 700, -10446849);
            }

            this.С(2.0F, Math.max(114.0F, var2), 244.0F, Math.min(630.0F, var2 + var8) - Math.max(114.0F, var2), MessengerPanel.Action.CHAT, var4);
         }

         var2 += var8 + 2.0F;
      }

      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ЧЛ();
      this.З(0.0F, 630.0F, 248.0F, 1.0F, 0.0F, 234881023);

      byte var17 = switch (this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp) {
         case CONTACTS, NEW_CONTACT, FORWARD -> 1;
         case PROFILE, STATUS -> 2;
         default -> 0;
      };
      String[] var18 = new String[]{this.ъ(сьв), this.ъ(сьж), this.ъ(сьщ)};
      String[] var19 = new String[]{сь7, сьl, сьо};
      MessengerPanel.Action[] var20 = new MessengerPanel.Action[]{
         MessengerPanel.Action.CLOSE_PANEL, MessengerPanel.Action.CONTACTS, MessengerPanel.Action.PROFILE
      };
      float var21 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(сьЪ, (float)(54 + 70 * var17), (float)(54 + 70 * var17), 18.0F);
      this.З(var21 - 18.0F, 644.5F, 36.0F, 28.0F, 10.0F, 543201279);

      for (int var22 = 0; var22 < 3; var22++) {
         float var23 = (float)(54 + 70 * var22);
         this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ъ(var19[var22] + (var22 == var17 ? сь2 : ""), var23 - 8.0F, 650.5F, 16.0F, 16.0F);
         this.З(var18[var22], var23, 675.5F, 9.0F, 600, var22 == var17 ? -10446849 : 1090519039);
         this.С(var23 - 30.0F, 639.0F, 60.0F, 56.0F, var20[var22], null);
      }
   }

   private void ш(boolean var1) {
      this.С(471.0F, 105.0F, 308.0F, 490.0F, var1 ? this.ъ(спФ) : this.ъ(спЮ), спъ);
      this.С(
         this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Н,
         489.0F,
         169.0F,
         272.0F,
         36.0F,
         10.0F,
         this.ъ(спж),
         спщ,
         12.0F,
         600,
         MessengerPanel.Action.CONTACT_SEARCH
      );
      List<JsonObject> var2 = this.С(var1);
      this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ае = Math.clamp(
         this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ае, 0.0F, (float)Math.max(0, var2.size() * 65 - 325)
      );
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ю(482.0F, 216.0F, 279.0F, 325.0F);
      float var3 = 216.0F
         - this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv
            .м(спЦ, this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ае, this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ае, 18.0F);

      for (JsonObject var5 : var2) {
         if (var3 + 54.0F > 216.0F && var3 < 541.0F) {
            String var6 = Б(var5, сп2, Б(var5, сп6, ""));
            this.С(var6, 492.0F, var3 + 9.0F, false);
            this.С(this.method_421__String_10kvj7p(var6, 205.0F, 13.0F, 600), 538.0F, var3 + 11.5F, 13.0F, 600, -1073741825);
            this.С(method_417__boolean(var5, спп) ? this.ъ(спЫ) : this.ъ(сп诶), 538.0F, var3 + 30.5F, 10.0F, 500, 1090519039);
            this.С(
               482.0F,
               Math.max(216.0F, var3),
               279.0F,
               Math.min(541.0F, var3 + 54.0F) - Math.max(216.0F, var3),
               var1 ? MessengerPanel.Action.FORWARD_TO : MessengerPanel.Action.CHAT,
               var5
            );
         }

         var3 += 65.0F;
      }

      if (var2.isEmpty()) {
         this.З(this.ъ(спИ), 625.0F, 260.0F, 12.0F, 500, 1627389951);
      }

      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ЧЛ();
      this.З(472.0F, 541.0F, 306.0F, 1.0F, 0.0F, 234881023);
      if (!var1) {
         this.С(this.ъ(сп0), 493.0F, 559.0F, 14.0F, 600, -10446849);
         this.С(489.0F, 548.0F, 155.0F, 36.0F, MessengerPanel.Action.NEW_CONTACT, null);
      }

      this.Б(this.ъ(сЫЩ), 758.0F, 559.0F, 14.0F, 600, -10446849);
      this.С(682.0F, 548.0F, 82.0F, 36.0F, MessengerPanel.Action.CLOSE_PANEL, null);
   }

   private void З(float var1, float var2, float var3, float var4, float var5, int var6) {
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.х(var1, var2, var3, var4, var5, var6);
   }

   public List<MessengerPanel.HitRegion> С(MessengerPanel.Painter var1, MessengerPanel.PanelState var2) {
      this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.б(var1);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv;
      this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff = var2;
      this.Й.clear();
      this.Зс = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(сюМ, var2.л0 ? 0.0F : 1.0F, 0.0F, var2.л0 ? 22.0F : 16.0F);
      this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.б(0.0F, (1.0F - this.Зс) * 10.0F, this.Зс, !var2.л0);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.Э(0.0F, 0.0F, 1000.0F, 700.0F, 24.0F, 35.0F);
      this.З(0.0F, 0.0F, 1000.0F, 700.0F, 24.0F, -653651936);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.а(248.0F, 700.0F, 24.0F, 100663295);
      this.З(248.0F, 0.0F, 1.0F, 700.0F, 0.0F, 234881023);
      this.С0();
      String var3 = var2.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp + ":" + var2.ЛШ;
      if (!this.ЕШ.equals(var3)) {
         this.ЕШ = var3;
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(сю3, 0.0F);
         if (var2.Ж == null && var2.Э == null) {
            this.field_441__JsonObject_76xh9f = null;
            this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(сю衣, 0.0F);
         }
      }

      float var4 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(сюХ, 1.0F, 0.0F, 20.0F);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ю(249.0F, 0.0F, 751.0F, 700.0F);
      this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.б((1.0F - var4) * 10.0F, 0.0F, var4, true);
      switch (var2.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp) {
         case CHATS:
            this.СЧ();
            break;
         case CONTACTS:
            this.ш(false);
            break;
         case NEW_CONTACT:
            this.См();
            break;
         case PROFILE:
            this.С_();
            break;
         case FORWARD:
            this.ш(true);
            break;
         case STATUS:
            this.С4();
      }

      this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.ХЕ();
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ЧЛ();
      float var5 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv
         .м(сюI, var2.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp == MessengerPanel.PanelMode.CHATS && var2.лн ? 1.0F : 0.0F, 0.0F, 22.0F);
      if (var2.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp == MessengerPanel.PanelMode.CHATS && var5 > 0.001F) {
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.б(0.0F, (1.0F - var5) * 6.0F, var5, var2.лн);
         this.Сз();
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.ХЕ();
      }

      this.Се();
      if (var2.г != null) {
         if (this.а == null || method_417__long(this.а, смЕ) != method_417__long(var2.г, смЗ)) {
            this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(смН, 0.0F);
         }

         this.а = var2.г;
      }

      boolean var6 = var2.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp == MessengerPanel.PanelMode.CHATS && var2.г != null;
      float var7 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(смЩ, var6 ? 1.0F : 0.0F, 0.0F, 24.0F);
      if (var2.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp == MessengerPanel.PanelMode.CHATS && this.а != null && var7 > 0.001F) {
         this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.Чб();
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.б(0.0F, (1.0F - var7) * -6.0F, var7, var6);
         this.С(this.а, var6);
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.ХЕ();
      } else if (!var6) {
         this.а = null;
      }

      this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.ХЕ();
      return List.copyOf(this.Й);
   }

   private void С(float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      this.З(var1, var2, var3, var4, var5, var6);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.р(var1, var2, var3, var4, var5, 1.0F, var7);
   }

   private void С(JsonObject var1, MessengerPanel.MessageLayout var2, float var3, boolean var4) {
      boolean var5 = Б(var1, сМ8, "").equals(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛР);
      float var6 = var5 ? 947.0F - var2.width : 302.0F;
      this.Ж(var6, var3, var2.width, var2.height, 20.0F);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ю(var6, var3, var2.width, var2.height);
      float var7 = var3 + 9.0F;
      if (var4) {
         this.С(this.method_421__String_10kvj7p(Б(var1, сМе, Б(var1, сММ, "")), var2.width - 32.0F, 10.0F, 700), var6 + 16.0F, var7, 10.0F, 700, -10446849);
         var7 += 20.0F;
      }

      if (!Б(var1, сМК, "").isEmpty()) {
         this.С(this.method_421__String_10kvj7p(this.ъ(сМ弟) + Б(var1, сМО, ""), var2.width - 32.0F, 10.0F, 500), var6 + 16.0F, var7, 10.0F, 500, -10446849);
         var7 += 20.0F;
      }

      if (method_417__long(var1, сМИ) > 0L) {
         this.З(var6 + 16.0F, var7, 2.0F, 27.0F, 1.0F, -10446849);
         this.С(this.method_421__String_10kvj7p(Б(var1, сМ衣, ""), var2.width - 45.0F, 10.0F, 600), var6 + 24.0F, var7, 10.0F, 600, -10446849);
         this.С(this.method_421__String_10kvj7p(Б(var1, сМу, ""), var2.width - 45.0F, 10.0F, 500), var6 + 24.0F, var7 + 13.0F, 10.0F, 500, 1627389951);
         var7 += 36.0F;
      }

      for (String var9 : var2.lines) {
         this.С(var9, var6 + 16.0F, var7, 12.0F, 600, method_417__boolean(var1, счс) ? 1627389951 : -1);
         var7 += 16.0F;
      }

      String var18 = (method_417__long(var1, счП) > 0L ? this.ъ(счф) : "") + С(method_417__long(var1, счл));
      this.С(var18, var6 + var2.width - 16.0F - this.С(var18, 10.0F, 800), var7 - 14.0F, 10.0F, 800, method_417__boolean(var1, счр) ? 1627389951 : -10446849);
      float var19 = var6 + 16.0F;

      for (JsonElement var11 : Б(var1, счг)) {
         JsonObject var12 = var11.getAsJsonObject();
         String var13 = Б(var12, счЖ, "");
         String var14 = Long.toString(method_417__long(var12, счЭ));
         int var15 = List.of(field_441__String_10kvj7pArray1).indexOf(var13);
         float var16 = 33.0F + this.С(var14, 9.0F, 600);
         float var17 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv
            .м("reaction:" + this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ + ":" + method_417__long(var1, счЮ) + ":" + var13, 1.0F, 0.0F, 20.0F);
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.б(0.0F, (1.0F - var17) * 3.0F, var17, true);
         this.З(var19, var3 + var2.height - 25.0F, var16, 20.0F, 8.0F, method_417__boolean(var12, счв) ? 543201279 : 150994943);
         if (var15 >= 0) {
            this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ъ(var15, var19 + 5.0F, var3 + var2.height - 23.0F, 16.0F);
         }

         this.С(var14, var19 + 24.0F, var3 + var2.height - 20.0F, 9.0F, 600, 1627389951);
         this.С(var19, var3 + var2.height - 25.0F, var16, 20.0F, MessengerPanel.Action.REACT, var1, null, var15);
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.ХЕ();
         var19 += var16 + 4.0F;
      }

      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ЧЛ();
      if (!method_417__boolean(var1, счэ)) {
         float var20 = Math.max(100.0F, var3);
         float var21 = Math.min(564.0F, var3 + var2.height);
         this.С(var6, var20, var2.width, var21 - var20, null, var1, MessengerPanel.Action.CONTEXT, 0);
      }
   }

   private void Сз() {
      this.Ж(279.0F, 577.0F, 245.0F, 36.0F, 12.0F);

      for (int var1 = 0; var1 < field_441__String_10kvj7pArray1.length; var1++) {
         this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ъ(var1, (float)(289 + var1 * 33), 585.0F, 20.0F);
         this.С((float)(283 + var1 * 33), 579.0F, 31.0F, 32.0F, MessengerPanel.Action.SMILE, null, null, var1 + 1);
      }
   }

   private void Се() {
      String var1 = !this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Лз.isEmpty()
         ? this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Лз
         : (
            !this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Лр.isEmpty()
               ? this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Лр
               : (!this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.л衣 ? this.ъ(с诶Х) : "")
         );
      if (!var1.isEmpty()) {
         if (!var1.equals(this.ЕР)) {
            this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(с诶1, 0.0F);
         }

         this.ЕР = var1;
         this.ЕI = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Лз.isEmpty() ? 1627389951 : -27500;
      }

      float var2 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(с诶_, var1.isEmpty() ? 0.0F : 1.0F, 0.0F, 18.0F);
      if (!(var2 <= 0.001F)) {
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.б(0.0F, (1.0F - var2) * 4.0F, var2, false);
         this.З(
            this.method_421__String_10kvj7p(this.ЕР, 680.0F, 10.0F, 500),
            624.5F,
            this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp == MessengerPanel.PanelMode.CHATS
               ? 679.0F
               : 650.0F,
            10.0F,
            500,
            this.ЕI
         );
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.ХЕ();
      }
   }

   private static JsonObject method_417__JsonObject_76xh9f(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).isJsonObject() ? var0.getAsJsonObject(var1) : new JsonObject();
   }

   private void З(String var1, float var2, float var3, float var4, int var5, int var6) {
      this.С(var1, var2 - this.С(var1, var4, var5) / 2.0F, var3, var4, var5, var6);
   }

   private void Ж(float var1, float var2, float var3, float var4, float var5) {
      this.С(var1, var2, var3, var4, var5, 184549375, 234881023);
   }

   private void С_() {
      JsonObject var1 = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.А;
      this.С(471.0F, 294.0F, 308.0F, 112.0F, this.ъ(сЫС), сЫд);
      String var2 = Б(var1, сЫИ, this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛР);
      String var3 = Б(var1, сЫ9, var2);
      this.С(var3, 489.0F, 358.0F, true);
      String var4 = "@" + var2;
      this.С(this.method_421__String_10kvj7p(var3, 210.0F - Math.min(110.0F, this.С(var4, 10.0F, 700)), 13.0F, 600), 534.0F, 360.0F, 13.0F, 600, -1);
      this.Б(this.method_421__String_10kvj7p(var4, 110.0F, 10.0F, 700), 749.0F, 361.0F, 10.0F, 700, -10446849);
      String var5 = Б(
         var1,
         с诶Н,
         var2.equals(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛР) ? this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛГ : с诶Щ
      );
      this.С(this.method_421__String_10kvj7p(Б(var1, с诶а, "").isBlank() ? var5 : Б(var1, с诶с, ""), 120.0F, 10.0F, 500), 534.0F, 379.0F, 10.0F, 500, 1627389951);
      String var6 = Б(var1, с诶Ш, "");
      if (var6.isBlank() && method_417__long(var1, с诶Р) > 0L) {
         var6 = DateTimeFormatter.ofPattern(с诶з).format(Instant.ofEpochMilli(method_417__long(var1, с诶р)).atZone(ZoneId.systemDefault()));
      }

      this.Б(var6, 751.0F, 379.0F, 10.0F, 500, 1627389951);
      this.С(669.0F, 353.0F, 91.0F, 41.0F, MessengerPanel.Action.COPY_ID, var1);
      this.С(
         489.0F,
         353.0F,
         170.0F,
         46.0F,
         var2.equals(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛР) ? MessengerPanel.Action.EDIT_STATUS : MessengerPanel.Action.CHAT,
         var1
      );
   }

   private void С(float var1, float var2, float var3, float var4, String var5, String var6) {
      this.Ж(var1, var2, var3, var4, 26.0F);
      this.С(var5, var1 + 21.0F, var2 + 18.0F, 14.0F, 600, -1);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ъ(var6, var1 + 272.0F, var2 + 19.0F, 16.0F, 16.0F);
      this.З(var1 + 1.0F, var2 + 52.0F, var3 - 2.0F, 1.0F, 0.0F, 234881023);
   }

   private static String С(long var0) {
      return var0 <= 0L ? "" : field_417__DateTimeFormatter_swfmrw.format(Instant.ofEpochMilli(var0).atZone(ZoneId.systemDefault()));
   }

   private static JsonArray Б(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).isJsonArray() ? var0.getAsJsonArray(var1) : new JsonArray();
   }

   private static int С(int var0, float var1) {
      return var0 & 16777215 | Math.round((float)(var0 >>> 24) * Math.clamp(var1, 0.0F, 1.0F)) << 24;
   }

   private static String Б(JsonObject var0, String var1, String var2) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : var2;
   }

   private void С(String var1, float var2, float var3, boolean var4) {
      this.З(var2, var3, 36.0F, 36.0F, 18.0F, var4 ? 1080072191 : 285212671);
      String var5 = var1.isBlank() ? сБА : var1.substring(0, var1.offsetByCodePoints(0, 1)).toUpperCase(Locale.ROOT);
      this.З(var5, var2 + 18.0F, var3 + 10.0F, 13.0F, 700, var4 ? -10446849 : -2130706433);
   }

   private void С(float var1, float var2, float var3, float var4, MessengerPanel.Action var5, JsonObject var6, MessengerPanel.Action var7, int var8) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         MessengerPanel.HitRegion var9 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv
            .б(new MessengerPanel.HitRegion(var1, var2, var3, var4, var5, var6, var7, var8));
         if (var9 != null) {
            this.Й.add(var9);
            if (var5 != MessengerPanel.Action.CLOSE_CONTEXT) {
               boolean var10 = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.г != null && var1 >= 248.0F;
               boolean var11 = var5 == MessengerPanel.Action.REPLY
                  || var5 == MessengerPanel.Action.FORWARD
                  || var5 == MessengerPanel.Action.COPY
                  || var5 == MessengerPanel.Action.DELETE;
               boolean var12 = var9.contains(
                     this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ап, this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.АЫ
                  )
                  && (!var10 || var11);
               String var13 = var6 == null ? "" : Б(var6, сБМ, Б(var6, сБч, ""));
               String var14 = "control:"
                  + this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp
                  + ":"
                  + var5
                  + ":"
                  + var7
                  + ":"
                  + var13
                  + ":"
                  + Math.round(var1)
                  + ":"
                  + (var5 != MessengerPanel.Action.REACT && var5 != MessengerPanel.Action.SMILE ? 0 : var8);
               float var15 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(var14, var12 ? 1.0F : 0.0F, 0.0F, 18.0F);
               float var16 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv
                  .м(var14 + ":press", var12 && this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лу ? 1.0F : 0.0F, 0.0F, 28.0F);
               this.З(var1, var2, var3, var4, Math.min(10.0F, var4 * 0.5F), С(285212671, var15));
               this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3
                  .р(
                     var1 + 1.0F,
                     var2 + 1.0F,
                     Math.max(0.0F, var3 - 2.0F),
                     Math.max(0.0F, var4 - 2.0F),
                     Math.min(9.0F, var4 * 0.5F),
                     1.0F,
                     С(-10446849, var16 * 0.45F)
                  );
            }
         }
      }
   }

   private static long method_417__long(JsonObject var0, String var1) {
      return var0.has(var1) ? var0.get(var1).getAsLong() : 0L;
   }

   private float С(String var1, float var2, int var3) {
      return this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.В(var1, var2, var3);
   }

   private String ъ(String var1) {
      return this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.method_36_425(var1);
   }

   private void С(float var1, float var2, float var3, float var4, MessengerPanel.Action var5, JsonObject var6) {
      this.С(var1, var2, var3, var4, var5, var6, null, 0);
   }

   private MessengerPanel.MessageLayout method_421__C_7pZNH7m3tn41tTLl_RxwJSTXbG5MDBqKv_1vdl6ew(JsonObject var1) {
      String var2 = method_417__boolean(var1, сМЙ) ? this.ъ(сМФ) : Б(var1, сМЮ, "");
      List<String> var3 = this.method_421__List_1wvunsu(var2, 464.0F, 12.0F, 600);
      float var4 = 195.0F;
      float var5 = 0.0F;

      for (String var7 : var3) {
         var4 = Math.max(var4, this.С(var7, 12.0F, 600) + 32.0F);
      }

      float var10 = this.С(С(method_417__long(var1, сМв)), 10.0F, 800) + 20.0F;
      var4 = Math.max(var4, this.С(var3.getLast(), 12.0F, 600) + var10 + 32.0F);
      if (this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ.equals(сМо)) {
         var5 += 20.0F;
      }

      if (method_417__long(var1, сМй) > 0L) {
         var5 += 36.0F;
      }

      if (!Б(var1, сМЦ, "").isEmpty()) {
         var5 += 20.0F;
      }

      float var11 = Б(var1, сМя).isEmpty() ? 0.0F : 27.0F;
      float var8 = (float)(33 + (var3.size() - 1) * 16) + var5 + var11;
      var8 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv
         .м("height:" + this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ + ":" + method_417__long(var1, сМэ), var8, var8, 20.0F);
      return new MessengerPanel.MessageLayout(var3, Math.min(540.0F, var4), var8, var5, var11);
   }

   private void С(JsonObject var1, boolean var2) {
      if (var2) {
         this.Й.removeIf(var0 -> var0.x >= 249.0F);
         this.С(249.0F, 0.0F, 751.0F, 700.0F, MessengerPanel.Action.CLOSE_CONTEXT, null);
      }

      float var3 = Math.clamp(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.АМ, 267.0F, 822.0F);
      float var4 = Math.clamp(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ач, 68.0F, 424.0F);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ъ(счч, var3 + 98.0F, var4 - 9.0F, 18.0F, 9.0F);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.Э(var3, var4, 160.0F, 156.0F, 20.0F, 16.0F);
      this.С(var3, var4, 160.0F, 156.0F, 20.0F, -233168591, 1082167464);
      MessengerPanel.Action[] var5 = new MessengerPanel.Action[]{
         MessengerPanel.Action.REPLY, MessengerPanel.Action.FORWARD, MessengerPanel.Action.COPY, MessengerPanel.Action.DELETE
      };
      String[] var6 = new String[]{счд, счИ, сч9, счк};
      String[] var7 = new String[]{this.ъ(сч3), this.ъ(сч衣), this.ъ(счХ), this.ъ(сч1)};
      float[] var8 = new float[]{16.0F, 59.0F, 87.0F, 130.0F};
      float[] var9 = new float[]{7.0F, 50.0F, 78.0F, 121.0F};

      for (int var10 = 0; var10 < 4; var10++) {
         this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ъ(var6[var10], var3 + 14.0F, var4 + var8[var10] - 2.0F, 14.0F, 14.0F);
         this.С(var7[var10], var3 + 42.0F, var4 + var8[var10] - 4.0F, 14.0F, 600, var10 == 3 ? -38551 : -419430401);
         this.С(var3 + 5.0F, var4 + var9[var10], 150.0F, 28.0F, var5[var10], var1);
      }

      this.З(var3 + 14.0F, var4 + 43.0F, 132.0F, 1.0F, 0.0F, 553648127);
      this.З(var3 + 14.0F, var4 + 114.0F, 132.0F, 1.0F, 0.0F, 553648127);
   }

   private void С(
      MessengerPanel.TextState var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      String var7,
      String var8,
      float var9,
      int var10,
      MessengerPanel.Action var11
   ) {
      this.С(var2, var3, var4, var5, var6, 150994943, 318767103);
      float var12 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м("focus:" + var11, var1.focused ? 1.0F : 0.0F, 0.0F, 18.0F);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.р(var2, var3, var4, var5, var6, 1.0F, С(-10446849, var12 * 0.65F));
      float var13 = var8 == null ? 14.0F : 32.0F;
      if (var8 != null) {
         this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ъ(var8, var2 + 12.0F, var3 + (var5 - 12.0F) / 2.0F, 12.0F, 12.0F);
      }

      int var14 = Math.clamp((long)var1.cursor, 0, var1.value.length());
      int var15 = 0;

      while (var15 < var14 && this.С(var1.value.substring(var15, var14), var9, var10) > var4 - var13 - 14.0F) {
         var15 = var1.value.offsetByCodePoints(var15, 1);
      }

      String var16 = this.method_421__String_10kvj7p(var1.value.substring(var15), var4 - var13 - 14.0F, var9, var10);
      float var17 = var3 + (var5 - (float)Math.ceil((double)(var9 * 1.21F))) / 2.0F;
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ю(var2 + var13, var3 + 4.0F, var4 - var13 - 8.0F, var5 - 8.0F);
      if (var1.focused && var1.selection != var14) {
         int var18 = Math.max(var15, Math.min(var14, var1.selection));
         int var19 = Math.max(var18, Math.min(var1.value.length(), Math.max(var14, var1.selection)));
         this.З(
            var2 + var13 + this.С(var1.value.substring(var15, var18), var9, var10),
            var3 + 8.0F,
            this.С(var1.value.substring(var18, var19), var9, var10),
            var5 - 16.0F,
            2.0F,
            543201279
         );
      }

      this.С(var1.value.isEmpty() ? var7 : var16, var2 + var13, var17, var9, var10, var1.value.isEmpty() ? 654311423 : -1);
      float var20 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv
         .м("caret:" + var11, var1.focused && this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.л_ ? 1.0F : 0.0F, 0.0F, 24.0F);
      if (var1.focused) {
         this.З(var2 + var13 + this.С(var1.value.substring(var15, var14), var9, var10), var3 + 10.0F, 1.0F, var5 - 20.0F, 0.0F, С(-10446849, var20));
      }

      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ЧЛ();
      this.С(var2, var3, var4, var5, var11, null, null, var15);
   }

   private void С(String var1, float var2, float var3, float var4, int var5, int var6) {
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.а(var1, var2, var3, var4, var5, var6);
   }

   public float Щ(float var1) {
      return var1 - (1.0F - this.Зс) * 10.0F;
   }

   public boolean ДЧ() {
      return this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff != null
         && this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.л0
         && this.Зс < 0.01F;
   }

   private List<JsonObject> method_44a__List_1wvunsu() {
      LinkedHashMap<String, JsonObject> var1 = new LinkedHashMap<>();
      JsonObject var2 = new JsonObject();
      var2.addProperty(сьБ, сь西);
      var1.put(сьК, var2);

      for (JsonElement var4 : Б(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, сь弟)) {
         JsonObject var5 = var4.getAsJsonObject();
         var1.put(Б(var5, сьО, ""), var5);
      }

      for (JsonObject var8 : this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Не) {
         String var9 = Б(var8, сьВ, "");
         if (var9.equals(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ)) {
            var1.computeIfAbsent(var9, var2x -> {
               JsonObject var3 = new JsonObject();
               var3.addProperty(сБн, var9);
               var3.addProperty(сБ_, Б(var8, сБ0, var9));
               var3.add(сБу, var8);
               return var3;
            });
         }
      }

      String var7 = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff
         .field_417__C_7pZNH7m3tn41tTLl_qeY5TtrqWsqMIuHX_hh8jdk
         .value
         .strip()
         .toLowerCase(Locale.ROOT);
      return var1.values().stream().filter(var2x -> {
         String var3 = Б(var2x, сБ3, "");
         String var4x = var3.equals(сБ衣) ? this.ъ(сБХ) : Б(var2x, сБ1, var3);
         return var7.isEmpty() || var4x.toLowerCase(Locale.ROOT).contains(var7) || var3.contains(var7);
      }).toList();
   }

   private List<JsonObject> С(boolean var1) {
      LinkedHashMap<String, JsonObject> var2 = new LinkedHashMap<>();

      for (JsonObject var4 : this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Не) {
         var2.put(Б(var4, сЫШ, ""), var4);
      }

      if (var1) {
         JsonObject var9 = new JsonObject();
         var9.addProperty(сЫР, сЫз);
         var9.addProperty(сЫр, this.ъ(сЫГ));
         var2.put(сЫт, var9);

         for (JsonElement var5 : Б(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, сЫА)) {
            JsonObject var6 = var5.getAsJsonObject();
            JsonObject var7 = method_417__JsonObject_76xh9f(var6, сЫг).deepCopy();
            String var8 = Б(var6, сЫЖ, "");
            var7.addProperty(сЫЭ, var8);
            var7.addProperty(сЫЙ, Б(var6, сЫФ, var8));
            var2.putIfAbsent(var8, var7);
         }

         for (JsonElement var13 : Б(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, сЫЮ)) {
            JsonObject var14 = var13.getAsJsonObject();
            var2.putIfAbsent(Б(var14, сЫъ, ""), var14);
         }
      }

      String var10 = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Н.value.strip().toLowerCase(Locale.ROOT);
      return var2.values()
         .stream()
         .filter(var1x -> Б(var1x, сБд, "").toLowerCase(Locale.ROOT).contains(var10) || Б(var1x, сБИ, "").contains(var10))
         .sorted(Comparator.comparing(var0 -> Б(var0, сБС, "").toLowerCase(Locale.ROOT)))
         .toList();
   }

   private void Б(String var1, float var2, float var3, float var4, int var5, int var6) {
      this.С(var1, var2 - this.С(var1, var4, var5), var3, var4, var5, var6);
   }

   private void СЧ() {
      boolean var1 = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ.equals(сьЬ);
      boolean var2 = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff
         .ЛШ
         .equals(Б(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, сьУ, ""));
      JsonObject var3 = var2
         ? method_417__JsonObject_76xh9f(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, сьб)
         : this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff
            .Не
            .stream()
            .filter(var1x -> Б(var1x, сБк, "").equals(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ))
            .findFirst()
            .orElseGet(JsonObject::new);
      String var4 = var1 ? this.ъ(сьС) : Б(var3, сьд, this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ);
      this.З(249.0F, 0.0F, 751.0F, 56.0F, 0.0F, 67108863);
      this.С(this.method_421__String_10kvj7p(var4, 620.0F, 14.0F, 600), 267.0F, 12.0F, 14.0F, 600, -1);
      String var5 = var1 ? this.ДЙ() : (method_417__boolean(var3, сь0) ? this.ъ(сьу) : this.ъ(сьI));
      this.С(this.method_421__String_10kvj7p(var5, 610.0F, 10.0F, 500), 267.0F, 32.0F, 10.0F, 500, 1090519039);
      if (!var1 && var3.has(сиЩ)) {
         this.С(267.0F, 7.0F, 610.0F, 42.0F, MessengerPanel.Action.PROFILE, var3);
      }

      this.Ж(916.0F, 13.0F, 30.0F, 30.0F, 8.0F);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ъ(сиР, 924.0F, 21.0F, 14.0F, 14.0F);
      this.С(916.0F, 13.0F, 30.0F, 30.0F, MessengerPanel.Action.CALL, null);
      this.Ж(952.0F, 13.0F, 30.0F, 30.0F, 8.0F);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ъ(сиO, 960.0F, 21.0F, 14.0F, 14.0F);
      this.С(952.0F, 13.0F, 30.0F, 30.0F, MessengerPanel.Action.CALL, null);
      this.З(249.0F, 56.0F, 751.0F, 1.0F, 0.0F, 234881023);
      JsonObject var6 = method_417__JsonObject_76xh9f(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, си4);
      float var7 = var2 && var6.has(сия) ? 142.0F : 110.0F;
      float var8 = 564.0F;
      if (var2 && var6.has(си6)) {
         this.Ж(267.0F, 68.0F, 715.0F, 32.0F, 10.0F);
         this.С(this.method_421__String_10kvj7p(this.ъ(сие) + ": " + Б(var6, сиМ, ""), 680.0F, 11.0F, 500), 282.0F, 77.0F, 11.0F, 500, 1627389951);
         this.С(267.0F, 68.0F, 715.0F, 32.0F, MessengerPanel.Action.CONTEXT, var6);
      }

      List<JsonObject> var9 = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.НМ;
      float var10 = 0.0F;
      ArrayList var11 = new ArrayList();

      for (JsonObject var13 : var9) {
         MessengerPanel.MessageLayout var14 = this.method_421__C_7pZNH7m3tn41tTLl_RxwJSTXbG5MDBqKv_1vdl6ew(var13);
         var11.add(var14);
         var10 += var14.height + 53.0F;
      }

      if (!var9.isEmpty()) {
         var10 -= 53.0F;
      }

      long var21 = var9.isEmpty() ? 0L : method_417__long(var9.getLast(), сиб);
      if (this.Ез.equals(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ)
         && this.Зх > 0.0F
         && var21 != this.field_31
         && this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь > 0.0F
         && var10 > this.Зх) {
         this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь + (var10 - this.Зх);
      }

      this.Ез = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ;
      this.Зх = var10;
      this.field_31 = var21;
      this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь = Math.clamp(
         this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь, 0.0F, Math.max(0.0F, var10 - (var8 - var7))
      );
      float var22 = var10 <= var8 - var7 ? var7 : var8 - var10 + this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь;
      float var15 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv
         .м("messages:position:" + this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ, var22, var22, 20.0F);
      if (var2 && method_417__boolean(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, сид)) {
         String var16 = this.ъ(сиИ);
         this.З(var16, 624.5F, 73.0F, 10.0F, 600, -10446849);
         this.С(524.0F, 63.0F, 201.0F, 29.0F, MessengerPanel.Action.OLDER, null);
      }

      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ю(250.0F, 100.0F, 749.0F, 480.0F);

      for (int var23 = 0; var23 < var9.size(); var23++) {
         JsonObject var17 = var9.get(var23);
         MessengerPanel.MessageLayout var18 = (MessengerPanel.MessageLayout)var11.get(var23);
         if (var15 + var18.height > 100.0F && var15 < var8) {
            float var19 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv
               .м("message:" + this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.ЛШ + ":" + method_417__long(var17, сиц), 1.0F, 0.0F, 18.0F);
            this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.б(0.0F, (1.0F - var19) * 8.0F, var19, true);
            this.С(var17, var18, var15, var1);
            this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.ХЕ();
         }

         var15 += var18.height + 53.0F;
      }

      if (var9.isEmpty()) {
         String var24 = var2 ? this.ъ(сеЩ) : this.ъ(сеа);
         float var26 = this.С(var24, 12.0F, 600) + 36.0F;
         this.Ж(624.5F - var26 / 2.0F, 301.0F, var26, 35.0F, 20.0F);
         this.З(var24, 624.5F, 311.0F, 12.0F, 600, 1627389951);
      }

      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ЧЛ();
      boolean var25 = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.лХ || this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Аь > 100.0F;
      float var27 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(сеГ, var25 ? 1.0F : 0.0F, 0.0F, 20.0F);
      if (var27 > 0.001F) {
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.б(0.0F, (1.0F - var27) * 4.0F, var27, var25);
         String var28 = this.ъ(сеЖ);
         this.Ж(798.0F, 537.0F, 184.0F, 30.0F, 12.0F);
         this.З(var28, 890.0F, 546.0F, 10.0F, 600, -10446849);
         this.С(798.0F, 537.0F, 184.0F, 30.0F, MessengerPanel.Action.LATEST, null);
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.ХЕ();
      }

      this.З(249.0F, 580.0F, 751.0F, 1.0F, 0.0F, 234881023);
      boolean var29 = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ж != null
         || this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Э != null;
      if (var29) {
         JsonObject var30 = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Э != null
            ? this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Э
            : this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Ж;
         if (this.field_441__JsonObject_76xh9f == null || method_417__long(this.field_441__JsonObject_76xh9f, сеЯ) != method_417__long(var30, сеЦ)) {
            this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(се4, 0.0F);
         }

         this.field_441__JsonObject_76xh9f = var30;
         this.Еф = this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Э != null;
      }

      float var31 = this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.м(сея, var29 ? 1.0F : 0.0F, 0.0F, 22.0F);
      if (this.field_441__JsonObject_76xh9f != null && var31 > 0.001F) {
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.б(0.0F, (1.0F - var31) * 5.0F, var31, var29);
         String var20 = this.ъ(this.Еф ? се6 : се8) + Б(this.field_441__JsonObject_76xh9f, сею, "");
         this.С(this.method_421__String_10kvj7p(var20, 565.0F, 10.0F, 500), 335.0F, 595.0F, 10.0F, 500, -10446849);
         this.С(сеп, 910.0F, 590.0F, 17.0F, 500, 1627389951);
         this.С(900.0F, 584.0F, 28.0F, 29.0F, MessengerPanel.Action.CANCEL_REPLY, null);
         this.field_417__ydXYTVWJaJ7fI9Wg_1g55ukv.ХЕ();
      } else if (!var29) {
         this.field_441__JsonObject_76xh9f = null;
      }

      this.Ж(279.0F, 624.5F, 32.0F, 32.0F, 10.0F);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ъ(сеИ, 287.0F, 632.5F, 16.0F, 16.0F);
      this.С(279.0F, 624.5F, 32.0F, 32.0F, MessengerPanel.Action.SMILE, null);
      this.С(
         this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.а,
         321.0F,
         620.5F,
         607.0F,
         40.0F,
         12.0F,
         this.ъ(сец),
         null,
         13.0F,
         500,
         MessengerPanel.Action.COMPOSER
      );
      this.З(938.0F, 624.5F, 32.0F, 32.0F, 10.0F, -10446849);
      this.field_417__C_7pZNH7m3tn41tTLl_VGpZO7CApyRapjYX_167o0p3.ъ(сМ必, 946.0F, 632.5F, 16.0F, 16.0F);
      this.С(938.0F, 624.5F, 32.0F, 32.0F, MessengerPanel.Action.SEND, null);
   }

   private void См() {
      this.С(471.0F, 267.0F, 308.0F, 166.0F, this.ъ(сЫв), сЫж);
      this.С(
         this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.Щ,
         489.0F,
         331.0F,
         272.0F,
         36.0F,
         10.0F,
         this.ъ(сЫй),
         сЫЯ,
         12.0F,
         600,
         MessengerPanel.Action.CONTACT_NAME
      );
      this.З(472.0F, 378.0F, 306.0F, 1.0F, 0.0F, 234881023);
      this.С(this.ъ(сЫ2), 492.0F, 395.5F, 14.0F, 600, -10446849);
      this.Б(this.ъ(сЫь), 760.0F, 395.5F, 14.0F, 600, -10446849);
      this.С(485.0F, 386.0F, 105.0F, 35.0F, MessengerPanel.Action.ADD_CONTACT, null);
      this.С(696.0F, 386.0F, 70.0F, 35.0F, MessengerPanel.Action.CONTACTS, null);
   }

   private String ДЙ() {
      ArrayList var1 = new ArrayList();

      for (JsonElement var3 : Б(this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.т, сМГ)) {
         JsonObject var4 = var3.getAsJsonObject();
         if (method_417__boolean(var4, сМт)) {
            var1.add(Б(var4, сМА, Б(var4, сМг, "")));
         }

         if (var1.size() == 5) {
            break;
         }
      }

      return var1.isEmpty() ? this.ъ(сМЖ) : String.join(сМЭ, var1);
   }

   private String method_421__String_10kvj7p(String var1, float var2, float var3, int var4) {
      if (var2 <= 0.0F) {
         return "";
      } else if (this.С(var1, var3, var4) <= var2) {
         return var1;
      } else {
         int var5 = var1.length();

         while (var5 > 0 && this.С(var1.substring(0, var5) + "…", var3, var4) > var2) {
            var5 = var1.offsetByCodePoints(var5, -1);
         }

         return var1.substring(0, var5) + "…";
      }
   }

   private static boolean method_417__boolean(JsonObject var0, String var1) {
      return var0.has(var1) && var0.get(var1).getAsBoolean();
   }

   private void С4() {
      this.С(471.0F, 267.0F, 308.0F, 166.0F, this.ъ(с诶щ), с诶7);
      this.С(
         this.field_417__C_7pZNH7m3tn41tTLl_fK36WmXQntwYsiDe_6d92ff.с,
         489.0F,
         331.0F,
         272.0F,
         36.0F,
         10.0F,
         this.ъ(с诶Ц),
         null,
         12.0F,
         500,
         MessengerPanel.Action.STATUS_FIELD
      );
      this.З(472.0F, 378.0F, 306.0F, 1.0F, 0.0F, 234881023);
      this.С(this.ъ(с诶6), 492.0F, 395.5F, 14.0F, 600, -10446849);
      this.Б(this.ъ(с诶и), 760.0F, 395.5F, 14.0F, 600, -10446849);
      this.С(485.0F, 386.0F, 105.0F, 35.0F, MessengerPanel.Action.SAVE_STATUS, null);
      this.С(696.0F, 386.0F, 70.0F, 35.0F, MessengerPanel.Action.PROFILE, null);
   }

   public static enum Action {
      CHAT,
      CONTACTS,
      NEW_CONTACT,
      PROFILE,
      CLOSE_PANEL,
      ADD_CONTACT,
      SEARCH,
      CONTACT_SEARCH,
      CONTACT_NAME,
      COMPOSER,
      STATUS_FIELD,
      SMILE,
      SEND,
      CONTEXT,
      CLOSE_CONTEXT,
      REPLY,
      FORWARD,
      FORWARD_TO,
      COPY,
      DELETE,
      OLDER,
      LATEST,
      REACT,
      COPY_ID,
      EDIT_STATUS,
      SAVE_STATUS,
      CANCEL_REPLY,
      CALL;
   }

   public static record HitRegion(
      float x, float y, float width, float height, MessengerPanel.Action action, JsonObject item, MessengerPanel.Action secondary, int argument
   ) {
      public boolean contains(float var1, float var2) {
         return var1 >= this.x && var2 >= this.y && var1 < this.x + this.width && var2 < this.y + this.height;
      }
   }

   private static record MessageLayout(List<String> lines, float width, float height, float prefix, float reactions) {
   }

   public interface Painter {
      default void Й(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         this.Э(var1, var2, var3, var4, var5, var6 * var7);
      }

      void ЧЛ();

      void ю(float var1, float var2, float var3, float var4);

      void а(float var1, float var2, float var3, int var4);

      void ъ(int var1, float var2, float var3, float var4);

      void р(float var1, float var2, float var3, float var4, float var5, float var6, int var7);

      default void Чб() {
      }

      void х(float var1, float var2, float var3, float var4, float var5, int var6);

      float В(String var1, float var2, int var3);

      default void ъ(int var1, float var2, float var3, float var4, float var5) {
         this.ъ(var1, var2, var3, var4);
      }

      void а(String var1, float var2, float var3, float var4, int var5, int var6);

      void ъ(String var1, float var2, float var3, float var4, float var5);

      default void Ъ(String var1, float var2, float var3, float var4, float var5, float var6) {
         this.ъ(var1, var2, var3, var4, var5);
      }

      default void Ч(float var1, float var2, float var3, float var4, float var5, int var6) {
         this.х(var1, var2, var3, var4, var5, var6);
      }

      void Э(float var1, float var2, float var3, float var4, float var5, float var6);

      String method_36_425(String var1);
   }

   public static enum PanelMode {
      CHATS,
      CONTACTS,
      NEW_CONTACT,
      PROFILE,
      FORWARD,
      STATUS;
   }

   public static final class PanelState {
      public JsonObject т = new JsonObject();
      public JsonObject А = new JsonObject();
      public JsonObject г;
      public JsonObject Ж;
      public JsonObject Э;
      public MessengerPanel.PanelMode field_417__C_7pZNH7m3tn41tTLl_JEqvuMFRy6i7n1xj_1qxgigp = MessengerPanel.PanelMode.CHATS;
      public String ЛШ;
      public String ЛР;
      public String Лз;
      public String Лр;
      public String ЛГ;
      public List<JsonObject> Не;
      public List<JsonObject> НМ;
      public MessengerPanel.TextState field_417__C_7pZNH7m3tn41tTLl_qeY5TtrqWsqMIuHX_hh8jdk;
      public MessengerPanel.TextState Н;
      public MessengerPanel.TextState Щ;
      public MessengerPanel.TextState а;
      public MessengerPanel.TextState с;
      public float Аь;
      public float Аи;
      public float Ае;
      public float АМ;
      public float Ач;
      public boolean л衣;
      public boolean лХ;
      public boolean л1;
      public boolean лн;
      public boolean л_;
      public boolean л0;
      public boolean лу;
      public float Ап;
      public float АЫ;
      private static final String ЩЭМ = new String("global");
      private static final String ЩЭч = new String("USER");

      public PanelState() {
         this.ЛШ = ЩЭМ;
         this.ЛР = "";
         this.Лз = "";
         this.Лр = "";
         this.ЛГ = ЩЭч;
         this.Не = List.of();
         this.НМ = List.of();
         this.field_417__C_7pZNH7m3tn41tTLl_qeY5TtrqWsqMIuHX_hh8jdk = MessengerPanel.TextState.empty();
         this.Н = MessengerPanel.TextState.empty();
         this.Щ = MessengerPanel.TextState.empty();
         this.а = MessengerPanel.TextState.empty();
         this.с = MessengerPanel.TextState.empty();
         this.Ап = Float.NaN;
         this.АЫ = Float.NaN;
      }
   }

   public static record TextState(String value, int cursor, int selection, boolean focused) {
      public static MessengerPanel.TextState empty() {
         return new MessengerPanel.TextState("", 0, 0, false);
      }
   }
}
