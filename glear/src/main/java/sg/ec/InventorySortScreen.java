package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector2f;

public final class InventorySortScreen extends Screen {
   private static final float Ех = 940.0F;
   private static final float Е必 = 0.0F;
   private static final float ЕП = 0.0F;
   private static final float Еф = 0.0F;
   private static final float Ел = 0.0F;
   private static final float ЕД = 0.0F;
   private static final float ЕШ = 0.0F;
   private static final float ЕР = 0.0F;
   private static final float Ез = 0.0F;
   private static final float Ер = 0.0F;
   private static final float ЕГ = 0.0F;
   private static final float Ет = 0.0F;
   private static final int field_35 = 0;
   private static final int э = 0;
   private static final float ЕА = 0.0F;
   private static final float Ег = 0.0F;
   private static final int field_32 = 0;
   private static final int field_36 = 0;
   private static final int field_38 = 0;
   private static final String сИА = new String("InventorySort");
   private static final String сИЬ = new String("InventorySort");
   private final InventorySortModule inventorySortModule;
   private final TimedAnimation timedAnimation = new TimedAnimation(0.0F, 7.0F, DoubleEasings.CUBIC_OUT);
   private List<InventorySortModule.CatalogEntry> 必 = List.of();
   private List<InventorySortModule.CatalogEntry> П = List.of();
   private float ЕЖ;
   private float ЕЭ;
   private float ЕЙ = 1.0F;
   private float ЕФ;
   private float ЕЮ;
   private int ю;
   private int м;
   private String field_447__String_10kvj7p;
   private String п;
   private boolean field_438__boolean;
   private int ь;
   private float Еъ;
   private InventorySortScreen.DialogMode field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 = InventorySortScreen.DialogMode.NONE;
   private String Ы = "";
   private String 诶 = "";
   private int field_438__int;
   private int field_435__int;
   private String Б = "";
   private boolean field_435__boolean;
   private boolean field_41c__boolean;
   private int field_41c__int = -1;
   private InventorySortModule.CatalogEntry field_417__InventorySortModule_UT4KlN3IPIBrwhJd_1m4kco5;
   private InventorySortModule.InventoryEntry field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2;
   private float ЕЛ;
   private float ЕO;
   private boolean field_447__boolean;
   private static final String сИд = new String("Твой инвентарь. Твой порядок.");
   private static final float сИг = 7.0F;
   private static final float сИЖ = 0.1F;
   private static final float сИЭ = 32.0F;
   private static final float сИЙ = 940.0F;
   private static final float сИФ = 32.0F;
   private static final float сИЮ = 654.0F;
   private static final float сИъ = 940.0F;
   private static final float сИЛ = 0.5F;
   private static final float сИO = 654.0F;
   private static final float сИТ = 0.5F;
   private static final float сИЧ = 255.0F;
   private static final int сИв = -16777216;
   private static final int сИж = -5453057;
   private static final float сИщ = 0.35F;
   private static final float сИ7 = 0.2F;
   private static final int сИl = 1711671568;
   private static final float сИо = 940.0F;
   private static final float сИЪ = 654.0F;
   private static final float сИй = 28.0F;
   private static final int сИЯ = -1207959552;
   private static final float сИЦ = 940.0F;
   private static final float сИ4 = 654.0F;
   private static final float сИя = 18.0F;
   private static final float сИ5 = 20.0F;
   private static final float сИэ = 940.0F;
   private static final float сИ2 = 654.0F;
   private static final float сИ6 = 20.0F;
   private static final int сИ8 = -233629403;
   private static final float сИю = 940.0F;
   private static final float сИм = 654.0F;
   private static final float сИь = 20.0F;
   private static final int сИи = -12958376;
   private static final float сИе = -1.0F;
   private static final float сИМ = -1.0F;
   private static final float сИч = 64.0F;
   private static final float сИп = 64.0F;
   private static final float сИЫ = 24.0F;
   private static final float сИ诶 = 24.0F;
   private static final float сИБ = 40.0F;
   private static final float сИ西 = 40.0F;
   private static final float сИК = 12.0F;
   private static final float сИ弟 = 5.0F;
   private static final float сИО = 5.0F;
   private static final float сИВ = 1.5F;
   private static final String с9а = new String(" / 41 слотов");
   private static final float сИУ = 78.0F;
   private static final float сИб = 23.0F;
   private static final int сИС = -986118;
   private static final String с9Р = new String("×");
   private static final float сИИ = 79.0F;
   private static final float сИ9 = 52.0F;
   private static final int сИк = -6576196;
   private static final float сИ3 = 432.0F;
   private static final float сИ衣 = 26.0F;
   private static final float сИХ = 256.0F;
   private static final float сИ1 = 38.0F;
   private static final float сИн = 11.0F;
   private static final int сИ_ = -15788252;
   private static final float сИ0 = 436.0F;
   private static final float сИу = 126.0F;
   private static final float сИI = 566.0F;
   private static final float сИы = 118.0F;
   private static final float сИш = 706.0F;
   private static final float сИц = 30.0F;
   private static final float с9Е = 142.0F;
   private static final float с9З = 28.0F;
   private static final float с9Н = 14.0F;
   private static final int с9Щ = -14537667;
   private static final String с9Ю = new String("01");
   private static final float с9с = 706.0F;
   private static final float с9х = 38.0F;
   private static final float с9必 = 142.0F;
   private static final int с9П = -6576196;
   private static final float с9ф = 868.0F;
   private static final float с9л = 26.0F;
   private static final float с9Д = 44.0F;
   private static final float с9Ш = 36.0F;
   private static final String с9ъ = new String("Раскладка");
   private static final float с9з = 24.0F;
   private static final float с9р = 84.0F;
   private static final float с9Г = 892.0F;
   private static final int с9т = -13616564;
   private static final float с9А = 24.0F;
   private static final float с9г = 102.0F;
   private static final float с9Ж = 414.0F;
   private static final float с9Э = 394.0F;
   private static final float с9Й = 14.0F;
   private static final int с9Ф = -15130321;
   private static final String с9Т = new String("ЭКИПИРОВКА");
   private static final String с9й = new String("ИНВЕНТАРЬ");
   private static final float с9Л = 38.0F;
   private static final float с9O = 114.0F;
   private static final String с96 = new String("БЫСТРЫЙ ДОСТУП");
   private static final float с9Ч = 38.0F;
   private static final float с9в = 145.0F;
   private static final int с9ж = -6576196;
   private static final float с9щ = 166.0F;
   private static final float с97 = 5.0F;
   private static final float с9l = 209.0F;
   private static final float с9о = 48.0F;
   private static final int с9Ъ = -6576196;
   private static final String с9Б = new String("Зажми ЛКМ и перетащи предмет в нужный слот");
   private static final float с9Я = 38.0F;
   private static final float с9Ц = 227.0F;
   private static final int с94 = -6576196;
   private static final float с9я = 38.0F;
   private static final float с95 = 43.0F;
   private static final float с9э = 244.0F;
   private static final float с92 = 43.0F;
   private static final String с9О = new String("ПКМ / Del  очистить   ·   Ctrl+Z  отменить");
   private static final float с98 = 38.0F;
   private static final float с9ю = 376.0F;
   private static final int с9м = -6576196;
   private static final float с9ь = 38.0F;
   private static final float с9и = 43.0F;
   private static final float с9е = 396.0F;
   private static final float с9М = 38.0F;
   private static final float с9ч = 43.0F;
   private static final float с9п = 439.0F;
   private static final float с9Ы = 38.0F;
   private static final int с9诶 = -6576196;
   private static final String с9ш = new String("−");
   private static final float с9西 = 38.0F;
   private static final float с9К = 458.0F;
   private static final int с9弟 = -6576196;
   private static final String с9ц = new String("+");
   private static final float с9В = 38.0F;
   private static final float с9Ь = 477.0F;
   private static final int с9У = -6576196;
   private static final float с9б = 30.0F;
   private static final float с9С = 30.0F;
   private static final float с9д = 30.0F;
   private static final float с9И = 30.0F;
   private static final float с99 = 8.0F;
   private static final int с9к = -14076085;
   private static final float с93 = 39.0F;
   private static final int с9衣 = -6576196;
   private static final float с9Х = 24.0F;
   private static final float с91 = 100.0F;
   private static final float с9н = 282.0F;
   private static final float с9_ = 36.0F;
   private static final float с90 = 226.0F;
   private static final float с9у = 38.0F;
   private static final float с9I = 111.0F;
   private static final int с9ы = -986118;
   private static final String скх = new String("Сохранить как…");
   private static final String скД = new String("Переименовать");
   private static final float скЕ = 281.0F;
   private static final float скЗ = 111.0F;
   private static final float скН = 320.0F;
   private static final float скЩ = 100.0F;
   private static final float ска = 176.0F;
   private static final float скс = 36.0F;
   private static final String скГ = new String("Удалить");
   private static final float ск必 = 508.0F;
   private static final float скП = 100.0F;
   private static final float скф = 146.0F;
   private static final float скл = 36.0F;
   private static final String скФ = new String("Сохранено");
   private static final float скШ = 666.0F;
   private static final float скР = 100.0F;
   private static final float скз = 94.0F;
   private static final float скр = 36.0F;
   private static final String скж = new String("Повторить запись");
   private static final float скт = 796.0F;
   private static final float скА = 114.0F;
   private static final float скг = 6.0F;
   private static final float скЖ = 6.0F;
   private static final float скЭ = 3.0F;
   private static final int скЙ = -7944026;
   private static final String скщ = new String("Изменения выбранного пресета сохраняются автоматически");
   private static final float скЮ = 812.0F;
   private static final float скъ = 111.0F;
   private static final int скЛ = -7944026;
   private static final float скO = 780.0F;
   private static final float скТ = 100.0F;
   private static final float скЧ = 136.0F;
   private static final float скв = 36.0F;
   private static final String ск7 = new String("Не удалось сохранить на диск. Нажми «Повторить запись».");
   private static final String скш = new String("Сохранить раскладку как…");
   private static final String скц = new String("Переименовать пресет");
   private static final float скl = 38.0F;
   private static final float ско = 143.0F;
   private static final int скЪ = -6576196;
   private static final float скй = 24.0F;
   private static final float скЯ = 140.0F;
   private static final float скЦ = 282.0F;
   private static final float ск4 = 12.0F;
   private static final int скя = -15788252;
   private static final float ск5 = 24.0F;
   private static final float скэ = 140.0F;
   private static final float ск2 = 282.0F;
   private static final float ск6 = 12.0F;
   private static final int ск8 = -11312518;
   private static final float скю = 30.0F;
   private static final float скм = 270.0F;
   private static final float скь = 32.0F;
   private static final float ски = 30.0F;
   private static final float ске = 270.0F;
   private static final float скМ = 32.0F;
   private static final float скч = 8.0F;
   private static final int скп = -14076085;
   private static final float скЫ = 232.0F;
   private static final float ск诶 = 42.0F;
   private static final float скБ = 10.0F;
   private static final int ск西 = -986118;
   private static final float скК = 281.0F;
   private static final float ск弟 = 14.0F;
   private static final float скО = 5.0F;
   private static final float скВ = 5.0F;
   private static final float скЬ = 2.5F;
   private static final float скУ = 302.0F;
   private static final float скб = 148.0F;
   private static final float скС = 214.0F;
   private static final float скд = 940.0F;
   private static final float скИ = 654.0F;
   private static final float ск9 = 20.0F;
   private static final int скк = -1257697768;
   private static final float ск3 = 252.0F;
   private static final float ск衣 = 436.0F;
   private static final float скХ = 226.0F;
   private static final float ск1 = 16.0F;
   private static final int скн = -15129806;
   private static final float ск_ = 252.0F;
   private static final float ск0 = 436.0F;
   private static final float ску = 226.0F;
   private static final float скI = 16.0F;
   private static final int скы = -11312518;
   private static final String с3Е = new String("Удалить пресет?");
   private static final String с3а = new String("Новый пресет получит текущую раскладку");
   private static final String с3с = new String("Название до 32 символов");
   private static final float с3З = 274.0F;
   private static final float с3Н = 22.0F;
   private static final int с3Щ = -986118;
   private static final String с3х = new String("Другие пресеты останутся на месте");
   private static final String с37 = new String("Например, Burrr");
   private static final String с3ь = new String("Отмена");
   private static final float с3必 = 274.0F;
   private static final float с3П = 54.0F;
   private static final int с3ф = -6576196;
   private static final float с3л = 352.0F;
   private static final float с3Д = 274.0F;
   private static final float с3Ш = 94.0F;
   private static final int с3Р = -986118;
   private static final float с3з = 274.0F;
   private static final float с3р = 82.0F;
   private static final float с3Г = 392.0F;
   private static final float с3т = 38.0F;
   private static final float с3А = 9.0F;
   private static final int с3г = -15853788;
   private static final float с3Ж = 274.0F;
   private static final float с3Э = 82.0F;
   private static final float с3Й = 392.0F;
   private static final float с3Ф = 38.0F;
   private static final float с3Ю = 9.0F;
   private static final float с3ъ = 362.0F;
   private static final float с3Л = 284.0F;
   private static final float с3O = 84.0F;
   private static final float с3Т = 372.0F;
   private static final float с3Ч = 34.0F;
   private static final float с3в = 286.0F;
   private static final float с3ж = 91.0F;
   private static final float с3щ = 19.0F;
   private static final String с3п = new String("Удалить");
   private static final float с3l = 286.0F;
   private static final float с3о = 94.0F;
   private static final int с3Ъ = -6576196;
   private static final int с3й = -986118;
   private static final long с3Я = 500L;
   private static final long с3Ц = 2L;
   private static final float с34 = 286.0F;
   private static final float с3я = 91.0F;
   private static final float с35 = 18.0F;
   private static final float с3э = 274.0F;
   private static final float с32 = 132.0F;
   private static final float с36 = 274.0F;
   private static final float с38 = 166.0F;
   private static final float с3ю = 182.0F;
   private static final float с3м = 38.0F;
   private static final String с3Ы = new String("Сохранить");
   private static final float с3и = 468.0F;
   private static final float с3е = 166.0F;
   private static final float с3М = 198.0F;
   private static final float с3ч = 38.0F;
   private static final String с衣Щ = new String("+");
   private static final String с衣а = new String("·");
   private static final float с3诶 = 38.0F;
   private static final float с3Б = 38.0F;
   private static final float с3西 = 38.0F;
   private static final float с3К = 38.0F;
   private static final float с3弟 = 9.0F;
   private static final int с3О = -13615791;
   private static final int с3В = -15656667;
   private static final float с3Ь = 38.0F;
   private static final float с3У = 38.0F;
   private static final float с3б = 9.0F;
   private static final int с3С = -10390643;
   private static final int с3д = -13616564;
   private static final float с3И = 38.0F;
   private static final float с39 = 38.0F;
   private static final float с3к = 9.0F;
   private static final int с33 = -7944026;
   private static final float с3衣 = 6.0F;
   private static final float с3Х = 5.0F;
   private static final float с31 = 26.0F;
   private static final float с3н = 6.0F;
   private static final float с3_ = 38.0F;
   private static final float с30 = 38.0F;
   private static final float с3у = 14.0F;
   private static final float с3I = 12.0F;
   private static final float с3ы = 4.0F;
   private static final int с3ш = -267578336;
   private static final float с3ц = 38.0F;
   private static final float с衣Е = 38.0F;
   private static final float с衣З = 13.0F;
   private static final int с衣Н = -986118;
   private static final String с衣Ш = new String("Перетащи сюда предмет или выбери справа");
   private static final String с衣Р = new String("ЛКМ: перетащить  ·  Колесо: количество");
   private static final float с衣с = 11.0F;
   private static final float с衣х = 38.0F;
   private static final int с衣必 = -12430998;
   private static final float с衣П = 36.0F;
   private static final float с衣ф = 36.0F;
   private static final float с衣л = 8.0F;
   private static final int с衣Д = -1609492187;
   private static final String с衣Ж = new String("02");
   private static final String с衣Э = new String("Предметы");
   private static final float с衣з = 458.0F;
   private static final float с衣р = 102.0F;
   private static final float с衣Г = 458.0F;
   private static final float с衣т = 334.0F;
   private static final float с衣А = 14.0F;
   private static final int с衣г = -15130321;
   private static final String с衣4 = new String("Поиск предметов…");
   private static final String с衣8 = new String("×");
   private static final float с衣Й = 476.0F;
   private static final float с衣Ф = 114.0F;
   private static final float с衣Ю = 678.0F;
   private static final float с衣ъ = 111.0F;
   private static final float с衣Л = 216.0F;
   private static final float с衣O = 28.0F;
   private static final float с衣Т = 8.0F;
   private static final int с衣Ч = -15722203;
   private static final float с衣в = 678.0F;
   private static final float с衣ж = 111.0F;
   private static final float с衣щ = 216.0F;
   private static final float с衣7 = 28.0F;
   private static final float с衣l = 8.0F;
   private static final int с衣о = -13616564;
   private static final float с衣Ъ = 686.0F;
   private static final float с衣й = 116.0F;
   private static final float с衣Я = 174.0F;
   private static final float с衣Ц = 17.0F;
   private static final String с衣у = new String("Перетащи в слот или нажми для выбора");
   private static final float с衣я = 174.0F;
   private static final float с衣5 = 687.0F;
   private static final float с衣э = 120.0F;
   private static final int с衣2 = -6576196;
   private static final int с衣6 = -986118;
   private static final String с衣I = new String("Ничего не найдено");
   private static final float с衣ю = 875.0F;
   private static final float с衣м = 118.0F;
   private static final int с衣ь = -6576196;
   private static final float с衣и = 476.0F;
   private static final float с衣е = 154.0F;
   private static final float с衣М = 414.0F;
   private static final float с衣ч = 274.0F;
   private static final float с衣п = 476.0F;
   private static final float с衣Ы = 70.0F;
   private static final float с衣诶 = 154.0F;
   private static final float с衣Б = 70.0F;
   private static final float с衣西 = 64.0F;
   private static final float с衣К = 154.0F;
   private static final float с衣弟 = 428.0F;
   private static final float с衣О = 476.0F;
   private static final float с衣В = 154.0F;
   private static final float с衣Ь = 414.0F;
   private static final float с衣У = 274.0F;
   private static final float с衣б = 64.0F;
   private static final float с衣С = 64.0F;
   private static final float с衣д = 64.0F;
   private static final float с衣И = 64.0F;
   private static final float с衣9 = 10.0F;
   private static final int с衣к = -13615014;
   private static final int с衣3 = -14537668;
   private static final float с衣衣 = 64.0F;
   private static final float с衣Х = 64.0F;
   private static final float с衣1 = 10.0F;
   private static final float с衣н = 18.0F;
   private static final float с衣_ = 8.0F;
   private static final float с衣0 = 28.0F;
   private static final String сХр = new String(" ");
   private static final String сХ7 = new String("Нажми на предмет, чтобы назначить");
   private static final float с衣ы = 476.0F;
   private static final float с衣ш = 244.0F;
   private static final float с衣ц = 414.0F;
   private static final int сХЕ = -6576196;
   private static final float сХЗ = 75076.0F;
   private static final float сХН = 274.0F;
   private static final float сХЩ = 900.0F;
   private static final float сХа = 154.0F;
   private static final float сХс = 3.0F;
   private static final float сХх = 274.0F;
   private static final float сХ必 = 1.5F;
   private static final int сХП = -13616564;
   private static final float сХф = 900.0F;
   private static final float сХл = 154.0F;
   private static final float сХД = 274.0F;
   private static final float сХШ = 3.0F;
   private static final float сХР = 1.5F;
   private static final float сХз = 58.0F;
   private static final String сХэ = new String("−");
   private static final float сХГ = 3.0F;
   private static final float сХт = 46.0F;
   private static final int сХА = -986118;
   private static final float сХг = 3.0F;
   private static final float сХЖ = 42.0F;
   private static final int сХЭ = -6576196;
   private static final float сХЙ = 3.0F;
   private static final float сХФ = 53.0F;
   private static final int сХЮ = -986118;
   private static final float сХъ = 458.0F;
   private static final float сХЛ = 446.0F;
   private static final float сХO = 458.0F;
   private static final float сХТ = 50.0F;
   private static final float сХЧ = 12.0F;
   private static final int сХв = -14537408;
   private static final float сХж = 474.0F;
   private static final float сХщ = 455.0F;
   private static final String сХ2 = new String("—");
   private static final float сХl = 240.0F;
   private static final float сХо = 474.0F;
   private static final float сХЪ = 474.0F;
   private static final int сХй = -6576196;
   private static final int сХЯ = -986118;
   private static final float сХЦ = 786.0F;
   private static final float сХ4 = 455.0F;
   private static final float сХя = 28.0F;
   private static final float сХ5 = 30.0F;
   private static final String сХч = new String("+");
   private static final String сХВ = new String("Взять текущий инвентарь");
   private static final float сХ6 = 819.0F;
   private static final float сХ8 = 464.0F;
   private static final float сХю = 42.0F;
   private static final int сХм = -986118;
   private static final float сХь = 866.0F;
   private static final float сХи = 455.0F;
   private static final float сХе = 28.0F;
   private static final float сХМ = 30.0F;
   private static final String сХд = new String("Очистить");
   private static final float сХп = 24.0F;
   private static final float сХЫ = 512.0F;
   private static final float сХ诶 = 892.0F;
   private static final int сХБ = -13616564;
   private static final float сХ西 = 24.0F;
   private static final float сХК = 530.0F;
   private static final float сХ弟 = 204.0F;
   private static final float сХО = 38.0F;
   private static final String сХ衣 = new String("Отменить · Ctrl+Z");
   private static final float сХЬ = 238.0F;
   private static final float сХУ = 530.0F;
   private static final float сХб = 100.0F;
   private static final float сХС = 38.0F;
   private static final String сХХ = new String("Колесо: кол-во");
   private static final float сХИ = 350.0F;
   private static final float сХ9 = 530.0F;
   private static final float сХк = 174.0F;
   private static final float сХ3 = 38.0F;
   private static final String сХш = new String("Применить раскладку");
   private static final String с_з = new String("Голова");
   private static final float сХ1 = 544.0F;
   private static final float сХн = 543.0F;
   private static final int сХ_ = -6576196;
   private static final float сХ0 = 704.0F;
   private static final float сХу = 528.0F;
   private static final float сХI = 212.0F;
   private static final float сХы = 42.0F;
   private static final String с_р = new String("Корпус");
   private static final float сХц = 24.0F;
   private static final float с1Е = 24.0F;
   private static final float с1З = 7.0F;
   private static final float с1Н = 6.0F;
   private static final float с1Щ = 24.0F;
   private static final float с1а = 34.0F;
   private static final float с1с = 4.0F;
   private static final int с1х = -986118;
   private static final float с1必 = 0.18F;
   private static final int с1П = -13286050;
   private static final int с1ф = -14471874;
   private static final float с1л = 10.0F;
   private static final float с1Д = 10.0F;
   private static final int с1Ш = -13616564;
   private static final float с1Р = 12.0F;
   private static final float с1з = 0.5F;
   private static final int с1р = -9931123;
   private static final int с1Г = -15722203;
   private static final int с1т = -986118;
   private static final float с1А = 300.0F;
   private static final float с1г = 300.0F;
   private static final float с1Ж = 24.0F;
   private static final float с1Э = 14.0F;
   private static final float с1Й = 8.0F;
   private static final float с1Ф = 940.0F;
   private static final float с1Ю = 8.0F;
   private static final float с1ъ = 18.0F;
   private static final float с1Л = 8.0F;
   private static final float с1O = 600.0F;
   private static final float с1Т = 46.0F;
   private static final float с1Ч = 10.0F;
   private static final int с1в = -15985888;
   private static final float с1ж = 46.0F;
   private static final float с1щ = 10.0F;
   private static final int с17 = -11312518;
   private static final float с1l = 12.0F;
   private static final float с1о = 8.0F;
   private static final int с1Ъ = -986118;
   private static final float с1й = 12.0F;
   private static final float с1Я = 27.0F;
   private static final int с1Ц = -6576196;
   private static final float с14 = 214.0F;
   private static final float с1я = 274.0F;
   private static final float с15 = 166.0F;
   private static final float с1э = 182.0F;
   private static final float с12 = 38.0F;
   private static final float с16 = 468.0F;
   private static final float с18 = 166.0F;
   private static final float с1ю = 198.0F;
   private static final float с1м = 38.0F;
   private static final float с1ь = 274.0F;
   private static final float с1и = 82.0F;
   private static final float с1е = 392.0F;
   private static final float с1М = 38.0F;
   private static final float с1ч = 30.0F;
   private static final float с1п = 146.0F;
   private static final float с1Ы = 270.0F;
   private static final float с1诶 = 146.0F;
   private static final float с1Б = 34.0F;
   private static final float с1西 = 868.0F;
   private static final float с1К = 26.0F;
   private static final float с1弟 = 44.0F;
   private static final float с1О = 36.0F;
   private static final float с1В = 436.0F;
   private static final float с1Ь = 30.0F;
   private static final float с1У = 126.0F;
   private static final float с1б = 30.0F;
   private static final float с1С = 566.0F;
   private static final float с1д = 30.0F;
   private static final float с1И = 118.0F;
   private static final float с19 = 30.0F;
   private static final float с1к = 24.0F;
   private static final float с13 = 100.0F;
   private static final float с1衣 = 282.0F;
   private static final float с1Х = 36.0F;
   private static final float с11 = 320.0F;
   private static final float с1н = 100.0F;
   private static final float с1_ = 176.0F;
   private static final float с10 = 36.0F;
   private static final float с1у = 508.0F;
   private static final float с1I = 100.0F;
   private static final float с1ы = 146.0F;
   private static final float с1ш = 36.0F;
   private static final float с1ц = 666.0F;
   private static final float снЕ = 100.0F;
   private static final float снЗ = 94.0F;
   private static final float снН = 36.0F;
   private static final float снЩ = 780.0F;
   private static final float сна = 100.0F;
   private static final float снс = 136.0F;
   private static final float снх = 36.0F;
   private static final float сн必 = 64.0F;
   private static final float снП = 678.0F;
   private static final float снф = 111.0F;
   private static final float снл = 216.0F;
   private static final float снД = 28.0F;
   private static final float снШ = 868.0F;
   private static final float снР = 111.0F;
   private static final float снз = 26.0F;
   private static final float снр = 28.0F;
   private static final float снГ = 24.0F;
   private static final float снт = 530.0F;
   private static final float снА = 204.0F;
   private static final float снг = 38.0F;
   private static final float снЖ = 238.0F;
   private static final float снЭ = 530.0F;
   private static final float снЙ = 100.0F;
   private static final float снФ = 38.0F;
   private static final float снЮ = 350.0F;
   private static final float снъ = 530.0F;
   private static final float снЛ = 174.0F;
   private static final float снO = 38.0F;
   private static final float снТ = 786.0F;
   private static final float снЧ = 455.0F;
   private static final float снв = 28.0F;
   private static final float снж = 30.0F;
   private static final float снщ = 866.0F;
   private static final float сн7 = 455.0F;
   private static final float снl = 28.0F;
   private static final float сно = 30.0F;
   private static final float снЪ = 704.0F;
   private static final float снй = 528.0F;
   private static final float снЯ = 212.0F;
   private static final float снЦ = 42.0F;
   private static final float сн4 = 20.0F;
   private static final float сня = 20.0F;
   private static final float сн5 = 40.0F;
   private static final float снэ = 40.0F;
   private static final float сн2 = 10.0F;
   private static final int сн6 = -433967808;
   private static final float сн8 = 20.0F;
   private static final float сню = 20.0F;
   private static final float снм = 40.0F;
   private static final float снь = 40.0F;
   private static final float сни = 10.0F;
   private static final float сне = 15.0F;
   private static final float снМ = 16.0F;
   private static final float снч = 30.0F;
   private static final float снп = 8.0F;
   private static final float снЫ = 9.0F;
   private static final int сн诶 = -986118;
   private static final float снБ = 64.0F;
   private static final float сн西 = 16.0F;
   private static final float снК = 64.0F;
   private static final float сн弟 = 16.0F;
   private static final float снО = 64.0F;
   private static final float снВ = 476.0F;
   private static final float снЬ = 154.0F;
   private static final float снУ = 414.0F;
   private static final float снб = 274.0F;
   private static final float снС = 70.0F;
   private static final float снд = 166.0F;
   private static final float снИ = 38.0F;
   private static final float сн9 = 38.0F;
   private static final float снк = 38.0F;
   private static final float сн3 = 43.0F;
   private static final float сн衣 = 244.0F;
   private static final float снХ = 43.0F;
   private static final float сн1 = 38.0F;
   private static final float снн = 38.0F;
   private static final float сн_ = 38.0F;
   private static final float сн0 = 43.0F;
   private static final float сну = 396.0F;
   private static final float снI = 38.0F;
   private static final float сны = 38.0F;
   private static final float снш = 476.0F;
   private static final float снц = 154.0F;
   private static final float с_Е = 414.0F;
   private static final float с_З = 274.0F;
   private static final float с_Н = 476.0F;
   private static final float с_Щ = 70.0F;
   private static final float с_а = 154.0F;
   private static final float с_с = 70.0F;
   private static final float с_х = 64.0F;
   private static final float с_必 = 64.0F;
   private static final float с_П = 70.0F;
   private static final float с_ф = 6.0F;
   private static final float с_л = 274.0F;
   private static final float с_Д = 382.0F;
   private static final float с_Ш = 38.0F;
   private static final float с_Р = 57.0F;
   private static final String с_Г = new String("Ноги");
   private static final String с_т = new String("Ступни");
   private static final String с_А = new String("Левая рука");
   private static final String с_г = new String("Быстрый доступ · ");
   private static final String с_Ж = new String("Инвентарь · ");
   private static final String с_ъ = new String("Голова");
   private static final String с_Л = new String("Корпус");
   private static final int с_Э = 16777215;
   private static final float с_Й = 16.0F;
   private static final float с_Ф = 0.5F;
   private static final float с_Ю = 0.5F;
   private static final String с_O = new String("Ноги");
   private static final String с_Т = new String("Ступни");
   private static final String с_Ч = new String("Левая рука");
   private static final int[] Щ = new int[]{39, 38, 37, 36, 40};
   private static final String[] а = new String[]{с_ъ, с_Л, с_O, с_Т, с_Ч};

   private void modeButton(Vector2f var1, float var2, float var3, InventoryPresetStore.ServerKind var4) {
      boolean var5 = this.inventorySortModule.method_43b__YpFAxwQEeLbbtQjm_W10Mz4pc0Yw631MK_1qz02zu() == var4;
      if (var5 || hovered(var1, var2, 30.0F, var3, 30.0F)) {
         this.rect(var2, 30.0F, var3, 30.0F, 8.0F, var5 ? tint(this.м, 42) : -14076085);
      }

      this.centered(var4.ЦФ(), var2, 39.0F, var3, 12, var5 ? this.м : -6576196);
   }

   private void drawFooter(Vector2f var1) {
      this.rect(24.0F, 512.0F, 892.0F, 1.0F, 0.0F, -13616564);
      this.button(var1, 24.0F, 530.0F, 204.0F, 38.0F, Localization.translate(сХВ), false, true);
      this.button(var1, 238.0F, 530.0F, 100.0F, 38.0F, Localization.translate(сХд), false, this.inventorySortModule.ла());
      this.button(var1, 350.0F, 530.0F, 174.0F, 38.0F, Localization.translate(сХ衣), false, this.inventorySortModule.лй());
      this.text(SdfFonts.regular(), Localization.translate(сХХ), 544.0F, 543.0F, 11, -6576196);
      this.button(var1, 704.0F, 528.0F, 212.0F, 42.0F, Localization.translate(сХш), true, this.inventorySortModule.ла());
   }

   private void section(String var1, String var2, float var3, float var4) {
      this.rect(var3, var4, 24.0F, 24.0F, 7.0F, tint(this.м, 28));
      this.centered(var1, var3, var4 + 6.0F, 24.0F, 11, this.м);
      this.text(SdfFonts.medium(), var2, var3 + 34.0F, var4 + 4.0F, 16, -986118);
   }

   private static String slotName(int var0) {
      return switch (var0) {
         case 36 -> Localization.translate(с_т);
         case 37 -> Localization.translate(с_Г);
         case 38 -> Localization.translate(с_р);
         case 39 -> Localization.translate(с_з);
         case 40 -> Localization.translate(с_А);
         default -> var0 < 9 ? Localization.translate(с_г) + (var0 + 1) : Localization.translate(с_Ж) + (var0 - 8);
      };
   }

   private void filterEntries() {
      String var1 = this.Б.toLowerCase(Locale.ROOT).replace('ё', 'е').strip();
      this.必 = this.П
         .stream()
         .filter(
            var1xx -> var1xx.label().toLowerCase(Locale.ROOT).replace('ё', 'е').contains(var1)
                  || Localization.translate(var1xx.label()).toLowerCase(Locale.ROOT).replace('ё', 'е').contains(var1)
         )
         .toList();
      this.ЕФ = this.ЕЮ = 0.0F;
   }

   private void drawEntryLabel(String var1, float var2, float var3) {
      float var4 = 58.0F;
      if (!(textWidth(SdfFonts.medium(), var1, 10) <= var4) && var1.contains(сХр)) {
         int var5 = var1.indexOf(32);

         for (int var6 = var1.indexOf(32, var5 + 1);
            var6 >= 0 && !(textWidth(SdfFonts.medium(), var1.substring(0, var6), 9) > var4);
            var6 = var1.indexOf(32, var6 + 1)
         ) {
            var5 = var6;
         }

         this.centered(fit(var1.substring(0, var5), var4, 9), var2 + 3.0F, var3 + 42.0F, var4, 9, -6576196);
         this.centered(fit(var1.substring(var5 + 1), var4, 9), var2 + 3.0F, var3 + 53.0F, var4, 9, -986118);
      } else {
         this.centered(fit(var1, var4, 10), var2 + 3.0F, var3 + 46.0F, var4, 10, -986118);
      }
   }

   private static String fit(String var0, float var1, int var2) {
      if (textWidth(SdfFonts.medium(), var0, var2) <= var1) {
         return var0;
      } else {
         int var3 = var0.length();

         while (var3 > 0 && textWidth(SdfFonts.medium(), var0.substring(0, var3) + "…", var2) > var1) {
            var3--;
         }

         return var0.substring(0, var3) + "…";
      }
   }

   protected void init() {
      this.cancelDrag();
      this.refreshEntries();
      this.layout();
   }

   public boolean mouseReleased(MouseButtonEvent var1) {
      if (var1.button() == 0 && this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2 != null) {
         Vector2f var2 = this.mouse(var1.x(), var1.y());
         var2.y -= 64.0F;
         this.field_447__boolean = this.field_447__boolean | var2.distanceSquared(this.ЕЛ, this.ЕO) >= 16.0F;
         int var3 = this.inventorySlot(var2);
         if (this.field_447__boolean && this.validDrop(var3)) {
            if (this.field_41c__int >= 0) {
               this.inventorySortModule.method_31(this.field_41c__int, var3);
            } else {
               this.inventorySortModule
                  .л(
                     var3,
                     this.field_417__InventorySortModule_UT4KlN3IPIBrwhJd_1m4kco5.stack(),
                     this.field_417__InventorySortModule_UT4KlN3IPIBrwhJd_1m4kco5.name(),
                     this.field_417__InventorySortModule_UT4KlN3IPIBrwhJd_1m4kco5.kind()
                  );
            }

            this.ю = var3;
         } else if (!this.field_447__boolean && this.field_417__InventorySortModule_UT4KlN3IPIBrwhJd_1m4kco5 != null) {
            int var4 = this.pickerEntry(var2);
            if (var4 >= 0 && this.必.get(var4) == this.field_417__InventorySortModule_UT4KlN3IPIBrwhJd_1m4kco5) {
               this.inventorySortModule
                  .л(
                     this.ю,
                     this.field_417__InventorySortModule_UT4KlN3IPIBrwhJd_1m4kco5.stack(),
                     this.field_417__InventorySortModule_UT4KlN3IPIBrwhJd_1m4kco5.name(),
                     this.field_417__InventorySortModule_UT4KlN3IPIBrwhJd_1m4kco5.kind()
                  );
            }
         }

         this.cancelDrag();
         return true;
      } else {
         return super.mouseReleased(var1);
      }
   }

   private void drawDialog(Vector2f var1) {
      float var2 = 214.0F;
      this.rect(0.0F, 0.0F, 940.0F, 654.0F, 20.0F, -1257697768);
      this.rect(252.0F, var2, 436.0F, 226.0F, 16.0F, -15129806);
      this.outline(252.0F, var2, 436.0F, 226.0F, 16.0F, -11312518);

      String var3 = switch (this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3) {
         case CREATE -> Localization.translate(скш);
         case RENAME -> Localization.translate(скц);
         default -> Localization.translate(с3Е);
      };
      this.text(SdfFonts.medium(), var3, 274.0F, var2 + 22.0F, 19, -986118);
      this.text(
         SdfFonts.regular(),
         this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 == InventorySortScreen.DialogMode.CREATE
            ? Localization.translate(с3а)
            : (
               this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 == InventorySortScreen.DialogMode.RENAME
                  ? Localization.translate(с3с)
                  : Localization.translate(с3х)
            ),
         274.0F,
         var2 + 54.0F,
         12,
         -6576196
      );
      if (this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 == InventorySortScreen.DialogMode.DELETE) {
         this.text(SdfFonts.medium(), "«" + fit(this.inventorySortModule.method_35_411(), 352.0F, 15) + "»", 274.0F, var2 + 94.0F, 15, -986118);
      } else {
         this.rect(274.0F, var2 + 82.0F, 392.0F, 38.0F, 9.0F, -15853788);
         this.outline(274.0F, var2 + 82.0F, 392.0F, 38.0F, 9.0F, this.м);
         int var4 = 0;

         while (var4 < this.field_438__int && textWidth(SdfFonts.regular(), this.Ы.substring(var4, this.field_438__int), 13) > 362.0F) {
            var4 = this.Ы.offsetByCodePoints(var4, 1);
         }

         GuiRenderContext.pushScissor(this.px(284.0F), this.py(var2 + 84.0F), 372.0F * this.ЕЙ, 34.0F * this.ЕЙ);

         try {
            int var5 = Math.max(var4, Math.min(this.field_438__int, this.field_435__int));
            int var6 = Math.max(var4, Math.max(this.field_438__int, this.field_435__int));
            float var7 = 286.0F + textWidth(SdfFonts.regular(), this.Ы.substring(var4, var5), 13);
            if (var5 != var6) {
               this.rect(var7, var2 + 91.0F, textWidth(SdfFonts.regular(), this.Ы.substring(var5, var6), 13), 19.0F, 2.0F, tint(this.м, 75));
            }

            this.text(
               SdfFonts.regular(),
               this.Ы.isEmpty() ? Localization.translate(с37) : this.Ы.substring(var4),
               286.0F,
               var2 + 94.0F,
               13,
               this.Ы.isEmpty() ? -6576196 : -986118
            );
            if (System.currentTimeMillis() / 500L % 2L == 0L) {
               this.rect(286.0F + textWidth(SdfFonts.regular(), this.Ы.substring(var4, this.field_438__int), 13), var2 + 91.0F, 1.0F, 18.0F, 0.0F, this.м);
            }
         } finally {
            GuiRenderContext.popScissor();
         }
      }

      this.text(SdfFonts.regular(), Localization.translate(this.诶), 274.0F, var2 + 132.0F, 11, -20310);
      this.button(var1, 274.0F, var2 + 166.0F, 182.0F, 38.0F, Localization.translate(с3ь), false, true);
      this.button(
         var1,
         468.0F,
         var2 + 166.0F,
         198.0F,
         38.0F,
         this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 == InventorySortScreen.DialogMode.DELETE
            ? Localization.translate(с3п)
            : Localization.translate(с3Ы),
         true,
         true
      );
   }

   private void text(SdfFont var1, String var2, float var3, float var4, int var5, int var6) {
      GuiRenderContext.drawStyledText(var1, var2, this.px(var3), this.py(var4), (float)var5 * this.ЕЙ, var6, 0.0F, 0.5F, 1.0F);
   }

   private void centered(String var1, float var2, float var3, float var4, int var5, int var6) {
      this.text(SdfFonts.medium(), var1, var2 + (var4 - textWidth(SdfFonts.medium(), var1, var5)) * 0.5F, var3, var5, var6);
   }

   private static boolean hovered(Vector2f var0, float var1, float var2, float var3, float var4) {
      return var0.x >= var1 && var0.x < var1 + var3 && var0.y >= var2 && var0.y < var2 + var4;
   }

   private void selectMode(InventoryPresetStore.ServerKind var1) {
      this.cancelDrag();
      this.Б = "";
      this.field_435__boolean = this.field_41c__boolean = false;
      this.inventorySortModule.л(var1);
      this.refreshEntries();
   }

   private static float textWidth(SdfFont var0, String var1, int var2) {
      return GuiRenderContext.getTextWidth(var0, var1, var2);
   }

   private int pickerEntry(Vector2f var1) {
      if (!hovered(var1, 476.0F, 154.0F, 414.0F, 274.0F)) {
         return -1;
      } else {
         for (int var2 = 0; var2 < this.必.size(); var2++) {
            if (hovered(var1, 476.0F + (float)(var2 % 6) * 70.0F, 154.0F + (float)(var2 / 6) * 70.0F - this.ЕФ, 64.0F, 64.0F)) {
               return var2;
            }
         }

         return -1;
      }
   }

   private void beginDrag(Vector2f var1, int var2, InventorySortModule.CatalogEntry var3, InventorySortModule.InventoryEntry var4) {
      this.field_41c__int = var2;
      this.field_417__InventorySortModule_UT4KlN3IPIBrwhJd_1m4kco5 = var3;
      this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2 = var4;
      this.ЕЛ = var1.x;
      this.ЕO = var1.y;
      this.field_447__boolean = false;
      this.setDragging(true);
   }

   private void drawTooltip(Vector2f var1) {
      if (this.field_447__String_10kvj7p != null) {
         String var2 = fit(this.field_447__String_10kvj7p, 300.0F, 12);
         String var3 = fit(this.п == null ? "" : this.п, 300.0F, 10);
         float var4 = Math.max(textWidth(SdfFonts.medium(), var2, 12), textWidth(SdfFonts.medium(), var3, 10)) + 24.0F;
         float var5 = Math.clamp(var1.x + 14.0F, 8.0F, 940.0F - var4 - 8.0F);
         float var6 = Math.clamp(var1.y + 18.0F, 8.0F, 600.0F);
         this.rect(var5, var6, var4, 46.0F, 10.0F, -15985888);
         this.outline(var5, var6, var4, 46.0F, 10.0F, -11312518);
         this.text(SdfFonts.medium(), var2, var5 + 12.0F, var6 + 8.0F, 12, -986118);
         this.text(SdfFonts.medium(), var3, var5 + 12.0F, var6 + 27.0F, 10, -6576196);
      }
   }

   private void drawSlot(Vector2f var1, int var2, float var3, float var4) {
      boolean var5 = var2 == this.ю;
      boolean var6 = hovered(var1, var3, var4, 38.0F, 38.0F);
      this.rect(var3, var4, 38.0F, 38.0F, 9.0F, var5 ? tint(this.м, 42) : (var6 ? -13615791 : -15656667));
      this.outline(var3, var4, 38.0F, 38.0F, 9.0F, var5 ? this.м : (var6 ? -10390643 : -13616564));
      if (this.field_447__boolean && var6) {
         this.outline(var3, var4, 38.0F, 38.0F, 9.0F, this.validDrop(var2) ? -7944026 : -29299);
      }

      InventorySortModule.InventoryEntry var7 = this.inventorySortModule.method_43b__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1()[var2];
      if (var7 != null && !var7.stack().isEmpty()) {
         this.stack(var7.stack(), var3 + 6.0F, var4 + 5.0F, 26.0F);
         if (var7.count() > 1) {
            String var8 = String.valueOf(var7.count());
            float var9 = textWidth(SdfFonts.medium(), var8, 10) + 6.0F;
            this.rect(var3 + 38.0F - var9 - 2.0F, var4 + 38.0F - 14.0F, var9, 12.0F, 4.0F, -267578336);
            this.text(SdfFonts.medium(), var8, var3 + 38.0F - var9 + 1.0F, var4 + 38.0F - 13.0F, 10, -986118);
         }
      } else {
         this.centered(var5 ? с衣Щ : с衣а, var3, var4 + 11.0F, 38.0F, 17, var5 ? this.м : -12430998);
      }

      if (this.field_447__boolean && this.field_41c__int == var2) {
         this.rect(var3 + 1.0F, var4 + 1.0F, 36.0F, 36.0F, 8.0F, -1609492187);
      }

      if (var6) {
         this.field_447__String_10kvj7p = var7 == null ? slotName(var2) : Localization.translate(var7.label());
         this.п = var7 == null ? Localization.translate(с衣Ш) : Localization.translate(с衣Р);
      }
   }

   private int inventorySlot(Vector2f var1) {
      for (int var2 = 0; var2 < Щ.length; var2++) {
         if (hovered(var1, equipmentX(var2), 166.0F, 38.0F, 38.0F)) {
            return Щ[var2];
         }
      }

      for (int var3 = 0; var3 < 27; var3++) {
         if (hovered(var1, 38.0F + (float)(var3 % 9) * 43.0F, 244.0F + (float)(var3 / 9) * 43.0F, 38.0F, 38.0F)) {
            return var3 + 9;
         }
      }

      for (int var4 = 0; var4 < 9; var4++) {
         if (hovered(var1, 38.0F + (float)var4 * 43.0F, 396.0F, 38.0F, 38.0F)) {
            return var4;
         }
      }

      return -1;
   }

   private void drawSelection(Vector2f var1) {
      InventorySortModule.InventoryEntry var2 = this.inventorySortModule.method_43b__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1()[this.ю];
      this.rect(458.0F, 446.0F, 458.0F, 50.0F, 12.0F, -14537408);
      this.text(SdfFonts.medium(), slotName(this.ю), 474.0F, 455.0F, 12, this.м);
      this.text(
         SdfFonts.regular(),
         var2 == null ? Localization.translate(сХ7) : fit(Localization.translate(var2.label()), 240.0F, 11),
         474.0F,
         474.0F,
         11,
         var2 == null ? -6576196 : -986118
      );
      this.button(var1, 786.0F, 455.0F, 28.0F, 30.0F, сХэ, false, var2 != null && var2.count() > 1);
      this.centered(var2 == null ? сХ2 : String.valueOf(var2.count()), 819.0F, 464.0F, 42.0F, 12, -986118);
      this.button(var1, 866.0F, 455.0F, 28.0F, 30.0F, сХч, false, var2 != null && var2.count() < var2.stack().getMaxStackSize());
   }

   private void stack(ItemStack var1, float var2, float var3, float var4) {
      GuiRenderContext.drawItem(var1, this.px(var2), this.py(var3), var4 / 16.0F * this.ЕЙ, false);
   }

   private static float equipmentX(int var0) {
      return var0 == 4 ? 382.0F : 38.0F + (float)var0 * 57.0F;
   }

   private void insertSearch(String var1) {
      if (this.field_41c__boolean) {
         this.Б = "";
      }

      this.field_41c__boolean = false;
      StringBuilder var2 = new StringBuilder(this.Б);
      var1.codePoints()
         .filter(var0 -> !Character.isISOControl(var0) && var0 != 167)
         .limit((long)Math.max(0, 40 - this.Б.codePointCount(0, this.Б.length())))
         .forEach(var2::appendCodePoint);
      this.Б = var2.toString();
      this.filterEntries();
   }

   protected void extractBlurredBackground(GuiGraphicsExtractor var1) {
   }

   public void onClose() {
      this.cancelDrag();
      super.onClose();
   }

   private void drawDrag(Vector2f var1) {
      if (this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2 != null) {
         this.rect(var1.x - 20.0F, var1.y - 20.0F, 40.0F, 40.0F, 10.0F, -433967808);
         this.outline(var1.x - 20.0F, var1.y - 20.0F, 40.0F, 40.0F, 10.0F, this.м);
         this.stack(this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2.stack(), var1.x - 15.0F, var1.y - 16.0F, 30.0F);
         if (this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2.count() > 1) {
            this.text(
               SdfFonts.medium(),
               String.valueOf(this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2.count()),
               var1.x + 8.0F,
               var1.y + 9.0F,
               10,
               -986118
            );
         }
      }
   }

   private float py(float var1) {
      return this.ЕЭ + (var1 + this.Еъ) * this.ЕЙ;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 != InventorySortScreen.DialogMode.NONE
         || this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2 != null) {
         return true;
      } else if (var7 == 0.0) {
         return false;
      } else {
         Vector2f var9 = this.mouse(var1, var3);
         if (this.field_438__boolean) {
            this.ь = Math.clamp((long)(this.ь + (var7 < 0.0 ? 1 : -1)), 0, Math.max(0, this.inventorySortModule.method_38().size() - 6));
            return true;
         } else {
            var9.y -= 64.0F;
            int var10 = this.inventorySlot(var9);
            if (var10 >= 0) {
               this.ю = var10;
               this.inventorySortModule.ф(var10, var7 > 0.0 ? 1 : -1);
            } else if (hovered(var9, 476.0F, 154.0F, 414.0F, 274.0F)) {
               this.ЕЮ = Math.clamp(this.ЕЮ - (float)var7 * 70.0F, 0.0F, this.maxScroll());
            }

            return true;
         }
      }
   }

   private boolean validDrop(int var1) {
      return this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2 != null
         && (
            this.field_41c__int >= 0
               ? this.inventorySortModule.Н(this.field_41c__int, var1)
               : this.inventorySortModule.л(var1, this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2.stack())
         );
   }

   public boolean keyPressed(KeyEvent var1) {
      if (this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 != InventorySortScreen.DialogMode.NONE) {
         return this.dialogKey(var1);
      } else if (this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2 != null && var1.key() == 256) {
         this.cancelDrag();
         return true;
      } else if (this.field_438__boolean) {
         if (var1.key() == 256) {
            this.field_438__boolean = false;
         }

         return true;
      } else {
         boolean var2 = (var1.modifiers() & 2) != 0;
         if (!var2 || var1.key() != 90 && var1.key() != 89) {
            if (!this.field_435__boolean) {
               if (var1.key() != 261 && var1.key() != 259) {
                  return super.keyPressed(var1);
               } else {
                  this.inventorySortModule.К(this.ю);
                  return true;
               }
            } else {
               if (var1.key() == 256 || var1.key() == 257) {
                  this.field_435__boolean = false;
               } else if (var2 && var1.key() == 65) {
                  this.field_41c__boolean = true;
               } else if (var2 && var1.key() == 86) {
                  this.insertSearch(this.minecraft.keyboardHandler.getClipboard());
               } else if (var1.key() == 259 || var1.key() == 261) {
                  if (this.field_41c__boolean) {
                     this.Б = "";
                  } else if (!this.Б.isEmpty()) {
                     this.Б = this.Б.substring(0, this.Б.offsetByCodePoints(this.Б.length(), -1));
                  }

                  this.field_41c__boolean = false;
                  this.filterEntries();
               }

               return true;
            }
         } else {
            this.cancelDrag();
            if (var1.key() != 89 && (var1.modifiers() & 1) == 0) {
               this.inventorySortModule.НН();
            } else {
               this.inventorySortModule.НЙ();
            }

            return true;
         }
      }
   }

   private void drawInventory(Vector2f var1) {
      this.rect(24.0F, 102.0F, 414.0F, 394.0F, 14.0F, -15130321);
      this.section(с9Ю, Localization.translate(с9ъ), 38.0F, 114.0F);
      this.text(SdfFonts.regular(), Localization.translate(с9Т), 38.0F, 145.0F, 10, -6576196);

      for (int var2 = 0; var2 < Щ.length; var2++) {
         float var3 = equipmentX(var2);
         this.drawSlot(var1, Щ[var2], var3, 166.0F);
         this.centered(Localization.translate(а[var2]), var3 - 5.0F, 209.0F, 48.0F, 9, -6576196);
      }

      this.text(SdfFonts.regular(), Localization.translate(с9й), 38.0F, 227.0F, 10, -6576196);

      for (int var4 = 0; var4 < 27; var4++) {
         this.drawSlot(var1, var4 + 9, 38.0F + (float)(var4 % 9) * 43.0F, 244.0F + (float)(var4 / 9) * 43.0F);
      }

      this.text(SdfFonts.regular(), Localization.translate(с96), 38.0F, 376.0F, 10, -6576196);

      for (int var5 = 0; var5 < 9; var5++) {
         this.drawSlot(var1, var5, 38.0F + (float)var5 * 43.0F, 396.0F);
         this.centered(String.valueOf(var5 + 1), 38.0F + (float)var5 * 43.0F, 439.0F, 38.0F, 10, this.ю == var5 ? this.м : -6576196);
      }

      this.text(SdfFonts.regular(), Localization.translate(с9Б), 38.0F, 458.0F, 11, -6576196);
      this.text(SdfFonts.regular(), Localization.translate(с9О), 38.0F, 477.0F, 10, -6576196);
   }

   private void layout() {
      float var1 = (float)this.minecraft.getWindow().getScreenWidth();
      float var2 = (float)this.minecraft.getWindow().getScreenHeight();
      this.ЕЙ = Math.max(0.1F, Math.min(1.0F, Math.min((var1 - 32.0F) / 940.0F, (var2 - 32.0F) / 654.0F)));
      this.ЕЖ = (var1 - 940.0F * this.ЕЙ) * 0.5F;
      this.ЕЭ = (var2 - 654.0F * this.ЕЙ) * 0.5F;
   }

   private void drawHeader(Vector2f var1) {
      this.rect(24.0F, 24.0F, 40.0F, 40.0F, 12.0F, tint(this.м, 36));

      for (int var2 = 0; var2 < 9; var2++) {
         this.rect((float)(34 + var2 % 3 * 8), (float)(34 + var2 / 3 * 8), 5.0F, 5.0F, 1.5F, this.м);
      }

      this.text(SdfFonts.medium(), сИЬ, 78.0F, 23.0F, 23, -986118);
      this.text(SdfFonts.regular(), Localization.translate(сИд), 79.0F, 52.0F, 12, -6576196);
      this.rect(432.0F, 26.0F, 256.0F, 38.0F, 11.0F, -15788252);
      this.modeButton(var1, 436.0F, 126.0F, InventoryPresetStore.ServerKind.REALLY_WORLD);
      this.modeButton(var1, 566.0F, 118.0F, InventoryPresetStore.ServerKind.FUNTIME);
      int var7 = 0;

      for (InventorySortModule.InventoryEntry var6 : this.inventorySortModule.method_43b__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1()) {
         if (var6 != null && !var6.stack().isEmpty()) {
            var7++;
         }
      }

      this.rect(706.0F, 30.0F, 142.0F, 28.0F, 14.0F, -14537667);
      this.centered(var7 + Localization.translate(с9а), 706.0F, 38.0F, 142.0F, 12, -6576196);
      this.button(var1, 868.0F, 26.0F, 44.0F, 36.0F, с9Р, false, true);
      this.rect(24.0F, 84.0F, 892.0F, 1.0F, 0.0F, -13616564);
   }

   private Vector2f mouse(double var1, double var3) {
      Vector2f var5 = ScreenProjection.guiToPixels(var1, var3);
      return new Vector2f((var5.x - this.ЕЖ) / this.ЕЙ, (var5.y - this.ЕЭ) / this.ЕЙ);
   }

   public void clearFocus() {
   }

   private static int tint(int var0, int var1) {
      return var0 & 16777215 | var1 << 24;
   }

   private boolean dialogKey(KeyEvent var1) {
      int var2 = var1.key();
      if (var2 == 256) {
         this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 = InventorySortScreen.DialogMode.NONE;
         return true;
      } else if (var2 == 257 || var2 == 335) {
         this.confirmDialog();
         return true;
      } else if (this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 == InventorySortScreen.DialogMode.DELETE) {
         return true;
      } else {
         boolean var3 = (var1.modifiers() & 2) != 0;
         boolean var4 = (var1.modifiers() & 1) != 0;
         if (var3 && var2 == 65) {
            this.field_435__int = 0;
            this.field_438__int = this.Ы.length();
         } else if (var3 && var2 == 86) {
            this.insertName(this.minecraft.keyboardHandler.getClipboard());
         } else if (!var3 || var2 != 67 && var2 != 88) {
            if (var2 != 259 && var2 != 261) {
               if (var2 == 268 || var2 == 269 || var2 == 263 || var2 == 262) {
                  if (var2 == 268) {
                     this.field_438__int = 0;
                  } else if (var2 == 269) {
                     this.field_438__int = this.Ы.length();
                  } else if (!var4 && this.field_438__int != this.field_435__int) {
                     this.field_438__int = var2 == 263
                        ? Math.min(this.field_438__int, this.field_435__int)
                        : Math.max(this.field_438__int, this.field_435__int);
                  } else if (var2 == 263 && this.field_438__int > 0) {
                     this.field_438__int = this.Ы.offsetByCodePoints(this.field_438__int, -1);
                  } else if (var2 == 262 && this.field_438__int < this.Ы.length()) {
                     this.field_438__int = this.Ы.offsetByCodePoints(this.field_438__int, 1);
                  }

                  if (!var4) {
                     this.field_435__int = this.field_438__int;
                  }
               }
            } else {
               if (this.field_438__int == this.field_435__int) {
                  if (var2 == 259 && this.field_438__int > 0) {
                     this.field_435__int = this.Ы.offsetByCodePoints(this.field_438__int, -1);
                  }

                  if (var2 == 261 && this.field_438__int < this.Ы.length()) {
                     this.field_435__int = this.Ы.offsetByCodePoints(this.field_438__int, 1);
                  }
               }

               this.insertName("");
            }
         } else if (this.field_438__int != this.field_435__int) {
            this.minecraft
               .keyboardHandler
               .setClipboard(this.Ы.substring(Math.min(this.field_438__int, this.field_435__int), Math.max(this.field_438__int, this.field_435__int)));
            if (var2 == 88) {
               this.insertName("");
            }
         }

         return true;
      }
   }

   private void outline(float var1, float var2, float var3, float var4, float var5, int var6) {
      GuiRenderContext.drawOutline(this.px(var1), this.py(var2), var3 * this.ЕЙ, var4 * this.ЕЙ, this.ЕЙ, var5 * this.ЕЙ, var6);
   }

   private void cancelDrag() {
      this.field_41c__int = -1;
      this.field_417__InventorySortModule_UT4KlN3IPIBrwhJd_1m4kco5 = null;
      this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2 = null;
      this.field_447__boolean = false;
      this.setDragging(false);
   }

   public boolean isPauseScreen() {
      return false;
   }

   private void drawPresetBar(Vector2f var1) {
      this.button(var1, 24.0F, 100.0F, 282.0F, 36.0F, "", false, true);
      this.text(SdfFonts.medium(), fit(this.inventorySortModule.method_35_411(), 226.0F, 13), 38.0F, 111.0F, 13, -986118);
      this.text(SdfFonts.medium(), this.field_438__boolean ? с9ш : с9ц, 281.0F, 111.0F, 13, this.м);
      this.button(var1, 320.0F, 100.0F, 176.0F, 36.0F, Localization.translate(скх), false, true);
      this.button(var1, 508.0F, 100.0F, 146.0F, 36.0F, Localization.translate(скД), false, true);
      this.button(var1, 666.0F, 100.0F, 94.0F, 36.0F, Localization.translate(скГ), false, this.inventorySortModule.method_38().size() > 1);
      if (this.inventorySortModule.лЙ()) {
         this.rect(796.0F, 114.0F, 6.0F, 6.0F, 3.0F, -7944026);
         this.text(SdfFonts.medium(), Localization.translate(скФ), 812.0F, 111.0F, 12, -7944026);
      } else {
         this.button(var1, 780.0F, 100.0F, 136.0F, 36.0F, Localization.translate(скж), false, true);
      }

      this.text(
         SdfFonts.regular(),
         this.inventorySortModule.лЙ() ? Localization.translate(скщ) : Localization.translate(ск7),
         38.0F,
         143.0F,
         10,
         this.inventorySortModule.лЙ() ? -6576196 : -20310
      );
   }

   private void button(Vector2f var1, float var2, float var3, float var4, float var5, String var6, boolean var7, boolean var8) {
      boolean var9 = var8 && hovered(var1, var2, var3, var4, var5);
      int var10 = var7 && var8 ? (var9 ? ColorUtils.lerpRgba(this.м, -1, 0.18F) : this.м) : (var9 ? -13286050 : -14471874);
      this.rect(var2, var3, var4, var5, 10.0F, var10);
      if (!var7) {
         this.outline(var2, var3, var4, var5, 10.0F, var9 ? tint(this.м, 140) : -13616564);
      }

      this.centered(var6, var2, var3 + (var5 - 12.0F) * 0.5F - 1.0F, var4, 12, !var8 ? -9931123 : (var7 ? -15722203 : -986118));
   }

   private void openDialog(InventorySortScreen.DialogMode var1) {
      this.cancelDrag();
      this.field_435__boolean = false;
      this.field_438__boolean = false;
      this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 = var1;
      this.诶 = "";
      this.Ы = var1 == InventorySortScreen.DialogMode.RENAME ? this.inventorySortModule.method_35_411() : "";
      this.field_438__int = this.Ы.length();
      this.field_435__int = 0;
   }

   private void rect(float var1, float var2, float var3, float var4, float var5, int var6) {
      GuiRenderContext.drawRoundedRect(this.px(var1), this.py(var2), var3 * this.ЕЙ, var4 * this.ЕЙ, var5 * this.ЕЙ, var6);
   }

   private void drawPresetList(Vector2f var1) {
      List var2 = this.inventorySortModule.method_38();
      int var3 = Math.min(6, var2.size());
      this.ь = Math.clamp((long)this.ь, 0, Math.max(0, var2.size() - var3));
      this.rect(24.0F, 140.0F, 282.0F, (float)(var3 * 34 + 12), 12.0F, -15788252);
      this.outline(24.0F, 140.0F, 282.0F, (float)(var3 * 34 + 12), 12.0F, -11312518);

      for (int var4 = 0; var4 < var3; var4++) {
         String var5 = (String)var2.get(this.ь + var4);
         float var6 = (float)(146 + var4 * 34);
         boolean var7 = var5.equals(this.inventorySortModule.method_35_411());
         if (var7 || hovered(var1, 30.0F, var6, 270.0F, 32.0F)) {
            this.rect(30.0F, var6, 270.0F, 32.0F, 8.0F, var7 ? tint(this.м, 40) : -14076085);
         }

         this.text(SdfFonts.medium(), fit(var5, 232.0F, 12), 42.0F, var6 + 10.0F, 12, var7 ? this.м : -986118);
         if (var7) {
            this.rect(281.0F, var6 + 14.0F, 5.0F, 5.0F, 2.5F, this.м);
         }
      }

      if (var2.size() > var3) {
         float var8 = (float)(var3 * 34 - 4);
         float var9 = var8 * (float)var3 / (float)var2.size();
         this.rect(302.0F, 148.0F + (var8 - var9) * (float)this.ь / (float)(var2.size() - var3), 2.0F, var9, 1.0F, this.м);
      }
   }

   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      if (var1.button() == 0 && this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2 != null) {
         Vector2f var6 = this.mouse(var1.x(), var1.y());
         var6.y -= 64.0F;
         if (var6.distanceSquared(this.ЕЛ, this.ЕO) >= 16.0F) {
            this.field_447__boolean = true;
         }

         return true;
      } else {
         return super.mouseDragged(var1, var2, var4);
      }
   }

   private void refreshEntries() {
      this.П = this.inventorySortModule.method_424__List_1wvunsu();
      this.filterEntries();
   }

   private void insertName(String var1) {
      int var2 = Math.min(this.field_438__int, this.field_435__int);
      int var3 = Math.max(this.field_438__int, this.field_435__int);
      int var4 = 32 - this.Ы.codePointCount(0, var2) - this.Ы.codePointCount(var3, this.Ы.length());
      StringBuilder var5 = new StringBuilder();
      var1.codePoints().filter(var0 -> !Character.isISOControl(var0) && var0 != 167).limit((long)Math.max(0, var4)).forEach(var5::appendCodePoint);
      this.Ы = this.Ы.substring(0, var2) + var5 + this.Ы.substring(var3);
      this.field_438__int = var2 + var5.length();
      this.field_435__int = this.field_438__int;
      this.诶 = "";
   }

   private float px(float var1) {
      return this.ЕЖ + var1 * this.ЕЙ;
   }

   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      Vector2f var3 = this.mouse(var1.x(), var1.y());
      if (this.field_417__InventorySortModule_cecScndIg9tEJpgs_yx66e2 != null && var1.button() != 0) {
         this.cancelDrag();
         return true;
      } else if (this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 != InventorySortScreen.DialogMode.NONE) {
         float var8 = 214.0F;
         if (var1.button() == 0) {
            if (hovered(var3, 274.0F, var8 + 166.0F, 182.0F, 38.0F)) {
               this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 = InventorySortScreen.DialogMode.NONE;
            } else if (hovered(var3, 468.0F, var8 + 166.0F, 198.0F, 38.0F)) {
               this.confirmDialog();
            } else if (this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 != InventorySortScreen.DialogMode.DELETE
               && hovered(var3, 274.0F, var8 + 82.0F, 392.0F, 38.0F)) {
               this.field_438__int = this.Ы.length();
               this.field_435__int = var2 ? 0 : this.field_438__int;
            }
         }

         return true;
      } else if (this.field_438__boolean) {
         if (var1.button() == 0 && hovered(var3, 30.0F, 146.0F, 270.0F, (float)(Math.min(6, this.inventorySortModule.method_38().size()) * 34))) {
            int var7 = this.ь + (int)((var3.y - 146.0F) / 34.0F);
            this.inventorySortModule.У(this.inventorySortModule.method_38().get(var7));
            this.Б = "";
            this.refreshEntries();
         }

         this.field_438__boolean = false;
         return true;
      } else {
         if (var1.button() == 0) {
            this.cancelDrag();
            this.field_435__boolean = false;
            if (hovered(var3, 868.0F, 26.0F, 44.0F, 36.0F)) {
               this.onClose();
               return true;
            }

            if (hovered(var3, 436.0F, 30.0F, 126.0F, 30.0F)) {
               this.selectMode(InventoryPresetStore.ServerKind.REALLY_WORLD);
               return true;
            }

            if (hovered(var3, 566.0F, 30.0F, 118.0F, 30.0F)) {
               this.selectMode(InventoryPresetStore.ServerKind.FUNTIME);
               return true;
            }

            if (hovered(var3, 24.0F, 100.0F, 282.0F, 36.0F)) {
               this.field_438__boolean = true;
               this.ь = Math.clamp(
                  (long)this.inventorySortModule.method_38().indexOf(this.inventorySortModule.method_35_411()),
                  0,
                  Math.max(0, this.inventorySortModule.method_38().size() - 6)
               );
               return true;
            }

            if (hovered(var3, 320.0F, 100.0F, 176.0F, 36.0F)) {
               this.openDialog(InventorySortScreen.DialogMode.CREATE);
               return true;
            }

            if (hovered(var3, 508.0F, 100.0F, 146.0F, 36.0F)) {
               this.openDialog(InventorySortScreen.DialogMode.RENAME);
               return true;
            }

            if (hovered(var3, 666.0F, 100.0F, 94.0F, 36.0F) && this.inventorySortModule.method_38().size() > 1) {
               this.openDialog(InventorySortScreen.DialogMode.DELETE);
               return true;
            }

            if (hovered(var3, 780.0F, 100.0F, 136.0F, 36.0F) && !this.inventorySortModule.лЙ()) {
               this.inventorySortModule.НЗ();
               return true;
            }
         }

         var3.y -= 64.0F;
         if (var1.button() == 0 && hovered(var3, 678.0F, 111.0F, 216.0F, 28.0F)) {
            this.field_435__boolean = true;
            this.field_41c__boolean = var2;
            if (hovered(var3, 868.0F, 111.0F, 26.0F, 28.0F)) {
               this.Б = "";
               this.filterEntries();
            }

            return true;
         } else {
            int var4 = this.inventorySlot(var3);
            if (var4 < 0 || var1.button() != 0 && var1.button() != 1) {
               if (var1.button() != 0) {
                  return super.mouseClicked(var1, var2);
               } else {
                  int var5 = this.pickerEntry(var3);
                  if (var5 >= 0) {
                     InventorySortModule.CatalogEntry var6 = this.必.get(var5);
                     this.beginDrag(var3, -1, var6, new InventorySortModule.InventoryEntry(var6.stack(), var6.name(), 1, var6.kind()));
                  } else if (hovered(var3, 24.0F, 530.0F, 204.0F, 38.0F)) {
                     this.inventorySortModule.НШ();
                     this.refreshEntries();
                  } else if (hovered(var3, 238.0F, 530.0F, 100.0F, 38.0F)) {
                     this.inventorySortModule.Н诶();
                  } else if (hovered(var3, 350.0F, 530.0F, 174.0F, 38.0F)) {
                     this.inventorySortModule.НН();
                  } else if (hovered(var3, 786.0F, 455.0F, 28.0F, 30.0F)) {
                     this.inventorySortModule.ф(this.ю, -1);
                  } else if (hovered(var3, 866.0F, 455.0F, 28.0F, 30.0F)) {
                     this.inventorySortModule.ф(this.ю, 1);
                  } else if (hovered(var3, 704.0F, 528.0F, 212.0F, 42.0F) && this.inventorySortModule.ла()) {
                     this.inventorySortModule.Ны();
                     this.onClose();
                  }

                  return true;
               }
            } else {
               this.ю = var4;
               if (var1.button() == 1) {
                  this.inventorySortModule.К(var4);
               } else if (this.inventorySortModule.method_43b__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1()[var4] != null) {
                  this.beginDrag(var3, var4, null, this.inventorySortModule.method_43b__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1()[var4]);
               }

               return true;
            }
         }
      }
   }

   private void drawPicker(Vector2f var1) {
      this.rect(458.0F, 102.0F, 458.0F, 334.0F, 14.0F, -15130321);
      this.section(с衣Ж, Localization.translate(с衣Э), 476.0F, 114.0F);
      this.rect(678.0F, 111.0F, 216.0F, 28.0F, 8.0F, -15722203);
      this.outline(678.0F, 111.0F, 216.0F, 28.0F, 8.0F, this.field_435__boolean ? this.м : -13616564);
      if (this.field_435__boolean && this.field_41c__boolean) {
         this.rect(686.0F, 116.0F, 174.0F, 17.0F, 2.0F, tint(this.м, 60));
      }

      this.text(
         SdfFonts.regular(),
         this.Б.isEmpty() ? Localization.translate(с衣4) : fit(this.Б, 174.0F, 11),
         687.0F,
         120.0F,
         11,
         this.Б.isEmpty() ? -6576196 : -986118
      );
      if (!this.Б.isEmpty()) {
         this.text(SdfFonts.medium(), с衣8, 875.0F, 118.0F, 13, -6576196);
      }

      GuiRenderContext.pushScissor(this.px(476.0F), this.py(154.0F), 414.0F * this.ЕЙ, 274.0F * this.ЕЙ);

      try {
         for (int var2 = 0; var2 < this.必.size(); var2++) {
            float var3 = 476.0F + (float)(var2 % 6) * 70.0F;
            float var4 = 154.0F + (float)(var2 / 6) * 70.0F - this.ЕФ;
            if (!(var4 + 64.0F <= 154.0F) && !(var4 >= 428.0F)) {
               InventorySortModule.CatalogEntry var5 = this.必.get(var2);
               boolean var6 = hovered(var1, 476.0F, 154.0F, 414.0F, 274.0F) && hovered(var1, var3, var4, 64.0F, 64.0F);
               InventorySortModule.InventoryEntry var7 = this.inventorySortModule.method_43b__InventorySortModule_cecScndIg9tEJpgs_yx66e2Array1()[this.ю];
               boolean var8 = var7 != null && var7.kind() == var5.kind() && var7.name().equals(var5.name());
               this.rect(var3, var4, 64.0F, 64.0F, 10.0F, var6 ? -13615014 : (var8 ? tint(this.м, 28) : -14537668));
               if (var6 || var8) {
                  this.outline(var3, var4, 64.0F, 64.0F, 10.0F, var6 ? this.м : tint(this.м, 110));
               }

               this.stack(var5.stack(), var3 + 18.0F, var4 + 8.0F, 28.0F);
               this.drawEntryLabel(Localization.translate(var5.label()), var3, var4);
               if (var6) {
                  this.field_447__String_10kvj7p = Localization.translate(var5.label());
                  this.п = Localization.translate(с衣у);
               }
            }
         }

         if (this.必.isEmpty()) {
            this.centered(Localization.translate(с衣I), 476.0F, 244.0F, 414.0F, 13, -6576196);
         }
      } finally {
         GuiRenderContext.popScissor();
      }

      if (this.maxScroll() > 0.0F) {
         float var12 = 75076.0F / (274.0F + this.maxScroll());
         this.rect(900.0F, 154.0F, 3.0F, 274.0F, 1.5F, -13616564);
         this.rect(900.0F, 154.0F + this.ЕФ / this.maxScroll() * (274.0F - var12), 3.0F, var12, 1.5F, this.м);
      }
   }

   public InventorySortScreen(InventorySortModule inventorySortModule) {
      super(Component.literal(сИА));
      this.inventorySortModule = inventorySortModule;
   }

   public boolean charTyped(CharacterEvent var1) {
      if (this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 == InventorySortScreen.DialogMode.CREATE
         || this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 == InventorySortScreen.DialogMode.RENAME) {
         this.insertName(var1.codepointAsString());
         return true;
      } else if (this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 == InventorySortScreen.DialogMode.NONE
         && this.field_435__boolean
         && !this.field_438__boolean) {
         this.insertSearch(var1.codepointAsString());
         return true;
      } else {
         return this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 != InventorySortScreen.DialogMode.NONE || super.charTyped(var1);
      }
   }

   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      this.layout();
      GuiRenderContext.clearTransform();
      GuiRenderContext.disableScissor();
      this.timedAnimation.update(1.0F);
      GuiRenderContext.setOpacity(255.0F * Math.clamp(this.timedAnimation.getValue(), 0.0F, 1.0F));

      try {
         Vector2f var5 = this.mouse((double)var2, (double)var3);
         this.field_447__String_10kvj7p = null;
         this.п = null;
         this.м = ColorUtils.lerpRgba(ThemeEditor.Я(ThemeColorRole.MAIN) | 0xFF000000, -5453057, 0.35F);
         this.ЕЮ = Math.clamp(this.ЕЮ, 0.0F, this.maxScroll());
         this.ЕФ = this.ЕФ + (this.ЕЮ - this.ЕФ) * 0.2F;
         GuiRenderContext.drawRoundedRect(
            0.0F, 0.0F, (float)this.minecraft.getWindow().getScreenWidth(), (float)this.minecraft.getWindow().getScreenHeight(), 0.0F, 1711671568
         );
         GuiRenderContext.drawShadow(this.ЕЖ, this.ЕЭ, 940.0F * this.ЕЙ, 654.0F * this.ЕЙ, 28.0F * this.ЕЙ, -1207959552);
         GuiRenderContext.drawBlur(this.ЕЖ, this.ЕЭ, 940.0F * this.ЕЙ, 654.0F * this.ЕЙ, 18.0F, 20.0F * this.ЕЙ, -1);
         this.rect(0.0F, 0.0F, 940.0F, 654.0F, 20.0F, -233629403);
         this.outline(0.0F, 0.0F, 940.0F, 654.0F, 20.0F, -12958376);
         this.drawHeader(var5);
         this.drawPresetBar(var5);
         Vector2f var6 = this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 == InventorySortScreen.DialogMode.NONE && !this.field_438__boolean
            ? new Vector2f(var5.x, var5.y - 64.0F)
            : new Vector2f(-1.0F, -1.0F);
         this.Еъ = 64.0F;
         this.drawInventory(var6);
         this.drawPicker(var6);
         this.drawSelection(var6);
         this.drawFooter(var6);
         this.Еъ = 0.0F;
         if (this.field_447__boolean) {
            this.drawDrag(var5);
         } else if (this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 == InventorySortScreen.DialogMode.NONE && !this.field_438__boolean) {
            this.drawTooltip(var5);
         }

         if (this.field_438__boolean) {
            this.drawPresetList(var5);
         }

         if (this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 != InventorySortScreen.DialogMode.NONE) {
            this.drawDialog(var5);
         }
      } finally {
         this.Еъ = 0.0F;
         GuiRenderContext.disableScissor();
         GuiRenderContext.resetOpacity();
         GuiRenderContext.clearTransform();
      }
   }

   private void confirmDialog() {
      try {
         switch (this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3) {
            case CREATE:
               this.inventorySortModule.Э(this.Ы);
               break;
            case RENAME:
               this.inventorySortModule.method_44c__void(this.Ы);
               break;
            case DELETE:
               this.inventorySortModule.Нl();
               break;
            default:
               return;
         }

         this.field_417__e7YNjtybkacOoitA_YqqlNqlETvlpJQm9_1r2jmk3 = InventorySortScreen.DialogMode.NONE;
         this.refreshEntries();
      } catch (IllegalArgumentException var2) {
         this.诶 = var2.getMessage();
      }
   }

   private float maxScroll() {
      int var1 = (this.必.size() + 6 - 1) / 6;
      return Math.max(0.0F, (float)var1 * 70.0F - 6.0F - 274.0F);
   }

   private static enum DialogMode {
      NONE,
      CREATE,
      RENAME,
      DELETE;
   }
}
