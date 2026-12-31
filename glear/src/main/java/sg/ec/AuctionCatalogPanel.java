package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.text.Collator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;

public final class AuctionCatalogPanel {
   private static final float с西 = 74.0F;
   private static final float сК = 0.0F;
   private static final float с弟 = 0.0F;
   private static final float сО = 0.0F;
   private static final float сВ = 0.0F;
   private static final float сЬ = 0.0F;
   private static final float сУ = 0.0F;
   private static final float сб = 0.0F;
   private static final float сС = 0.0F;
   private static final float сд = 0.0F;
   private static AuctionCatalogPanel field_41d__rwythvCZ5QWeZTuL_1e63swm;
   private static boolean ЩЖ;
   private static String а7;
   private static String аl;
   private static float сИ;
   private static float с9;
   private static float ск;
   private static float с3;
   private final ModuleBrowserScreen moduleBrowserScreen;
   private final TimedAnimation timedAnimation = new TimedAnimation(0.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private final Map<FunTimeModule.Product, TimedAnimation> ЕO = new HashMap<>();
   private final Map<FunTimeModule.Product, TimedAnimation> ЕТ = new HashMap<>();
   private final Map<FunTimeModule.Product, TimedAnimation> ЕЧ = new HashMap<>();
   private final Map<FunTimeModule.Product, TimedAnimation> Ев = new HashMap<>();
   private final List<FunTimeModule.Product> ЕГ = new ArrayList<>();
   private long НШ;
   private float с衣;
   private float сХ;
   private float с1;
   private float сн;
   private FunTimeModule.Product field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7;
   private FunTimeModule.Product field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7;
   private String ао = "";
   private boolean ЩЭ;
   private boolean ЩЙ = true;
   private final Collator field_417__Collator_9b1593 = ItemCatalogOrdering.russianCollator();
   private List<FunTimeModule.Product> Ет = List.of();
   private boolean ЩФ;
   private boolean ЩЮ;
   private FunTimeModule.Product Щ;
   private float с_;
   private static final float с0 = 0.0F;
   private String аЪ = "";
   private boolean Щъ;
   private boolean ЩЛ;
   private static final float ЩпЭ = 8.0F;
   private static final float ЩпЙ = 20.0F;
   private static final float ЩпФ = 8.0F;
   private static final float ЩпЮ = 270.0F;
   private static final float Щпъ = 602.0F;
   private static final float ЩпЛ = 8.0F;
   private static final float ЩпO = 24.0F;
   private static final float ЩпТ = 6.0F;
   private static final float ЩпЧ = 48.0F;
   private static final float Щпв = 10.0F;
   private static final float Щпж = 74.0F;
   private static final float Щпщ = 8.0F;
   private static final float Щп7 = 28.0F;
   private static final float Щпl = 48.0F;
   private static final float Щпо = 56.0F;
   private static final float ЩпЪ = 12.0F;
   private static final float Щпй = 24.0F;
   private static final double ЩпЯ = 22.0;
   private static final float ЩпЦ = 22.0F;
   private static final float Щп4 = 6.0F;
   private static final float Щпя = 0.7F;
   private static final float Щп5 = 0.48F;
   private static final String Щпэ = new String("Поиск предмета...  Ctrl+F");
   private static final long Щп2 = 900L;
   private static final long Щп6 = 450L;
   private static final float Щп8 = 34.0F;
   private static final float Щпю = 5.0F;
   private static final float Щпм = 3.0F;
   private static final float Щпь = 32.0F;
   private static final float Щпи = 4.0F;
   private static final float Щпе = 16.0F;
   private static final float ЩпМ = 3.0F;
   private static final float Щпч = 0.24F;
   private static final float Щпп = 34.0F;
   private static final float ЩпЫ = 7.0F;
   private static final float Щп诶 = 6.0F;
   private static final float ЩпБ = 0.94F;
   private static final String Щп西 = new String("×");
   private static final float ЩпК = 12.0F;
   private static final float Щп弟 = 5.0F;
   private static final float ЩпО = 0.9F;
   private static final String ЩпВ = new String("§.");
   private static final String ЩпЬ = new String("\\s+");
   private static final float ЩпУ = 10.0F;
   private static final String Щпб = new String("id");
   private static final float ЩпС = 12.0F;
   private static final float Щпд = 24.0F;
   private static final float ЩпИ = 65.0F;
   private static final float Щп9 = 3.0F;
   private static final float Щпк = 0.96F;
   private static final String Щп3 = new String("Назад");
   private static final float Щп衣 = 57.0F;
   private static final float ЩпХ = 57.0F;
   private static final float Щп1 = 22.0F;
   private static final String Щпн = new String("Минимальный уровень · 0 = любой");
   private static final float Щп_ = 23.0F;
   private static final float Щп0 = 0.85F;
   private static final float Щпу = 40.0F;
   private static final float ЩпI = 40.0F;
   private static final float Щпы = 30.0F;
   private static final String Щпш = new String("Нет доступных зачарований");
   private static final float Щпц = 0.5F;
   private static final float ЩЫЕ = 12.0F;
   private static final float ЩЫЗ = 0.9F;
   private static final float ЩЫН = 30.0F;
   private static final float ЩЫЩ = 30.0F;
   private static final float ЩЫа = 26.0F;
   private static final float ЩЫс = 5.0F;
   private static final float ЩЫх = 0.38F;
   private static final float ЩЫ必 = 93.0F;
   private static final float ЩЫП = 5.0F;
   private static final float ЩЫф = 8.0F;
   private static final float ЩЫл = 0.94F;
   private static final String ЩЫД = new String("-");
   private static final float ЩЫШ = 84.0F;
   private static final float ЩЫР = 3.0F;
   private static final float ЩЫз = 22.0F;
   private static final float ЩЫр = 20.0F;
   private static final float ЩЫГ = 44.0F;
   private static final float ЩЫт = 8.0F;
   private static final float ЩЫА = 0.98F;
   private static final String ЩЫг = new String("+");
   private static final float ЩЫЖ = 24.0F;
   private static final float ЩЫЭ = 3.0F;
   private static final float ЩЫЙ = 22.0F;
   private static final float ЩЫФ = 20.0F;
   private static final float ЩЫЮ = 12.0F;
   private static final float ЩЫъ = 24.0F;
   private static final float ЩЫЛ = 57.0F;
   private static final double ЩЫO = 57.0;
   private static final double ЩЫТ = 22.0;
   private static final float ЩЫЧ = 40.0F;
   private static final float ЩЫв = 30.0F;
   private static final float ЩЫж = 84.0F;
   private static final float ЩЫщ = 3.0F;
   private static final double ЩЫ7 = 22.0;
   private static final double ЩЫl = 20.0;
   private static final float ЩЫо = 24.0F;
   private static final float ЩЫЪ = 3.0F;
   private static final double ЩЫй = 22.0;
   private static final double ЩЫЯ = 20.0;
   private static final float ЩЫЦ = 140.0F;
   private static final float ЩЫ4 = 100.0F;
   private static final float ЩЫя = 12.0F;
   private static final float ЩЫ5 = 6.0F;
   private static final float ЩЫэ = 6.0F;
   private static final float ЩЫ2 = 0.9F;
   private static final float ЩЫ6 = 0.64F;
   private static final float ЩЫ8 = 12.0F;
   private static final float ЩЫю = 0.5F;
   private static final float ЩЫм = 9.0F;
   private static final float ЩЫь = 0.5F;
   private static final float ЩЫи = 0.94F;
   private static final float ЩЫе = 21.0F;
   private static final String ЩЫМ = new String("за лот");
   private static final String ЩЫч = new String("за штуку");
   private static final float ЩЫп = 12.0F;
   private static final float ЩЫЫ = 48.0F;
   private static final float ЩЫ诶 = 24.0F;
   private static final float ЩЫБ = 22.0F;
   private static final float ЩЫ西 = 12.0F;
   private static final float ЩЫК = 48.0F;
   private static final float ЩЫ弟 = 28.0F;
   private static final float ЩЫО = 0.5F;
   private static final float ЩЫВ = 4.0F;
   private static final double ЩЫЬ = 22.0;
   private static final float ЩЫУ = 22.0F;
   private static final float ЩЫб = 6.0F;
   private static final float ЩЫС = 0.7F;
   private static final float ЩЫд = 0.5F;
   private static final String ЩЫИ = new String("Встроенные");
   private static final String ЩЫ9 = new String("Ванильные");
   private static final float ЩЫк = 0.5F;
   private static final float ЩЫ3 = 6.0F;
   private static final float ЩЫ衣 = 0.95F;
   private static final String ЩЫХ = new String("Порядок: по категориям");
   private static final String ЩЫ1 = new String("Порядок: по алфавиту");
   private static final float ЩЫн = 28.0F;
   private static final float ЩЫ_ = 24.0F;
   private static final float ЩЫ0 = 22.0F;
   private static final float ЩЫу = 92.0F;
   private static final float ЩЫI = 12.0F;
   private static final float ЩЫы = 10.0F;
   private static final long ЩЫш = 150L;
   private static final String ЩЫц = new String("Каталог");
   private static final String Щ诶Е = new String("Кнопка справа меняет сервер");
   private static final String Щ诶З = new String("К покупке · ");
   private static final String Щ诶Н = new String("Цены не заданы · обновление включено");
   private static final String Щ诶Щ = new String("Выбранные предметы");
   private static final String Щ诶а = new String("Ожидает парсер · ПКМ удалить");
   private static final String Щ诶с = new String(" · ПКМ удалить");
   private static final String Щ诶х = new String("Уже добавлен");
   private static final String Щ诶必 = new String("ЛКМ — добавить");
   private static final float Щ诶П = 10.0F;
   private static final float Щ诶ф = 0.015F;
   private static final float Щ诶л = 0.18F;
   private static final float Щ诶Д = 0.18F;
   private static final float Щ诶Ш = 255.0F;
   private static final float Щ诶Р = 16.0F;
   private static final float Щ诶з = 0.38F;
   private static final float Щ诶р = 20.0F;
   private static final float Щ诶Г = 11.0F;
   private static final float Щ诶т = 0.22F;
   private static final float Щ诶А = 11.0F;
   private static final float Щ诶г = 0.18F;
   private static final float Щ诶Ж = 0.3F;
   private static final float Щ诶Э = 13.0F;
   private static final float Щ诶Й = 11.0F;
   private static final float Щ诶Ф = 18.0F;
   private static final float Щ诶Ю = 7.0F;
   private static final float Щ诶ъ = 0.25F;
   private static final float Щ诶Л = 13.0F;
   private static final float Щ诶O = 11.0F;
   private static final float Щ诶Т = 18.0F;
   private static final float Щ诶Ч = 0.86F;
   private static final float Щ诶в = 22.0F;
   private static final float Щ诶ж = 9.0F;
   private static final float Щ诶щ = 0.94F;
   private static final float Щ诶7 = 22.0F;
   private static final float Щ诶l = 27.0F;
   private static final float Щ诶о = 0.72F;
   private static final float Щ诶Ъ = 22.0F;
   private static final float Щ诶й = 12.0F;
   private static final float Щ诶Я = 0.5F;
   private static final float Щ诶Ц = 12.0F;
   private static final float Щ诶4 = 14.0F;
   private static final float Щ诶я = 0.88F;
   private static final float Щ诶5 = 12.0F;
   private static final float Щ诶э = 40.0F;
   private static final float Щ诶2 = 24.0F;
   private static final float Щ诶6 = 0.12F;
   private static final double Щ诶8 = 92.0;
   private static final double Щ诶ю = 25.0;
   private static final float Щ诶м = 92.0F;
   private static final float Щ诶ь = 25.0F;
   private static final float Щ诶и = 7.0F;
   private static final float Щ诶е = 0.52F;
   private static final float Щ诶М = 0.12F;
   private static final String Щ诶ч = new String("AutoBuy: ВКЛ");
   private static final String Щ诶п = new String("AutoBuy: ВЫКЛ");
   private static final float Щ诶Ы = 46.0F;
   private static final float Щ诶诶 = 8.0F;
   private static final float Щ诶Б = 0.5F;
   private static final float Щ诶西 = 0.94F;
   private static final float Щ诶К = 42.0F;
   private static final float Щ诶弟 = 6.0F;
   private static final float Щ诶О = 0.5F;
   private static final float Щ诶В = 5.0F;
   private static final float Щ诶Ь = 10.0F;
   private static final String Щ诶У = new String("Ничего не найдено");
   private static final float Щ诶б = 0.5F;
   private static final float Щ诶С = 20.0F;
   private static final float Щ诶д = 0.9F;
   private static final float Щ诶И = 48.0F;
   private static final float Щ诶9 = 48.0F;
   private static final float Щ诶к = 42.0F;
   private static final double Щ诶3 = 42.0;
   private static final double Щ诶衣 = 42.0;
   private static final float Щ诶Х = 42.0F;
   private static final float Щ诶1 = 42.0F;
   private static final float Щ诶н = 14.0F;
   private static final float Щ诶_ = 11.0F;
   private static final float Щ诶0 = 0.45F;
   private static final float Щ诶у = 0.32F;
   private static final float Щ诶I = 0.42F;
   private static final float Щ诶ы = 0.42F;
   private static final float Щ诶ш = 0.3F;
   private static final float Щ诶ц = 0.18F;
   private static final float ЩБЕ = 0.06F;
   private static final float ЩБЗ = 1.2F;
   private static final float ЩБН = 0.8F;
   private static final float ЩБЩ = 0.01F;
   private static final float ЩБа = 42.0F;
   private static final float ЩБс = 42.0F;
   private static final float ЩБх = 8.0F;
   private static final float ЩБ必 = 0.26F;
   private static final float ЩБП = 42.0F;
   private static final float ЩБф = 42.0F;
   private static final float ЩБл = 8.0F;
   private static final float ЩБД = 25.0F;
   private static final float ЩБШ = 2.5F;
   private static final float ЩБР = 1.5F;
   private static final float ЩБз = 42.0F;
   private static final float ЩБр = 0.5F;
   private static final float ЩБГ = 42.0F;
   private static final float ЩБт = 0.5F;
   private static final float ЩБА = 0.72F;
   private static final float ЩБг = 0.28F;
   private static final double ЩБЖ = 260.0;
   private static final float ЩБЭ = 42.0F;
   private static final float ЩБЙ = 9.0F;
   private static final float ЩБФ = 4.0F;
   private static final float ЩБЮ = 5.0F;
   private static final float ЩБъ = 5.0F;
   private static final float ЩБЛ = 2.5F;
   private static final float ЩБO = 5.0F;
   private static final float ЩБТ = 10.0F;
   private static final float ЩБЧ = 20.0F;
   private static final float ЩБв = 5.0F;
   private static final float ЩБж = 10.0F;
   private static final float ЩБщ = 61.0F;
   private static final float ЩБ7 = 54.0F;
   private static final float ЩБl = 0.01F;
   private static final double ЩБо = 54.0;
   private static final float ЩБЪ = 54.0F;
   private static final float ЩБй = 14.0F;
   private static final float ЩБЯ = 18.0F;
   private static final float ЩБЦ = 1.5F;
   private static final float ЩБ4 = 8.0F;
   private static final float ЩБя = 0.78F;
   private static final float ЩБ5 = 0.34F;
   private static final float ЩБэ = 0.46F;
   private static final float ЩБ2 = 0.46F;
   private static final float ЩБ6 = 0.31F;
   private static final float ЩБ8 = 0.17F;
   private static final float ЩБю = 0.01F;
   private static final float ЩБм = 0.01F;
   private static final float ЩБь = 54.0F;
   private static final float ЩБи = 10.0F;
   private static final float ЩБе = 0.16F;
   private static final float ЩБМ = 0.2F;
   private static final float ЩБч = 54.0F;
   private static final float ЩБп = 9.0F;
   private static final float ЩБЫ = 32.0F;
   private static final float ЩБ诶 = 10.0F;
   private static final float ЩББ = 54.0F;
   private static final float ЩБ西 = 0.5F;
   private static final float ЩБК = 120.0F;
   private static final float ЩБ弟 = 52.0F;
   private static final float ЩБО = 10.0F;
   private static final float ЩБВ = 0.94F;
   private static final float ЩБЬ = 52.0F;
   private static final float ЩБУ = 27.0F;
   private static final float ЩБб = 144.0F;
   private static final float ЩБС = 84.0F;
   private static final float ЩБд = 20.0F;
   private static final float ЩБИ = 5.0F;
   private static final float ЩБ9 = 0.62F;
   private static final float ЩБк = 0.62F;
   private static final long ЩБ3 = 900L;
   private static final long ЩБ衣 = 450L;
   private static final String ЩБХ = new String("|");
   private static final String ЩБ1 = new String("Цена: ");
   private static final float ЩБн = 7.0F;
   private static final float ЩБ_ = 5.0F;
   private static final float ЩБ0 = 0.96F;
   private static final String ЩБу = new String("Ожидает парсер");
   private static final float ЩБI = 52.0F;
   private static final float ЩБы = 31.0F;
   private static final String ЩБш = new String("×");
   private static final float ЩБц = 20.0F;
   private static final float Щ西Е = 18.0F;
   private static final float Щ西З = 0.55F;
   private static final float Щ西Н = 0.45F;
   private static final float Щ西Щ = 76.0F;
   private static final float Щ西а = 31.0F;
   private static final float Щ西с = 68.0F;
   private static final float Щ西х = 18.0F;
   private static final float Щ西必 = 5.0F;
   private static final float Щ西П = 0.5F;
   private static final float Щ西ф = 0.5F;
   private static final float Щ西л = 20.0F;
   private static final float Щ西Д = 40.0F;
   private static final float Щ西Ш = 40.0F;
   private static final float Щ西Р = 40.0F;
   private static final float Щ西з = 12.0F;
   private static final float Щ西р = 0.12F;
   private static final float Щ西Г = 0.06F;
   private static final String Щ西т = new String("+");
   private static final float Щ西А = 31.0F;
   private static final float Щ西г = 0.86F;
   private static final String Щ西Ж = new String("Список покупок пуст");
   private static final float Щ西Э = 12.0F;
   private static final float Щ西Й = 0.9F;
   private static final String Щ西Ф = new String("Нажми на предмет в каталоге");
   private static final float Щ西Ю = 30.0F;
   private static final float Щ西ъ = 0.68F;
   private static final float Щ西Л = 0.66F;
   private static final float Щ西O = 0.34F;
   private static final double Щ西Т = 420.0;
   private static final float Щ西Ч = 28.0F;
   private static final float Щ西в = 0.48F;
   private static final float Щ西ж = 48.0F;
   private static final float Щ西щ = 6.0F;
   private static final float Щ西7 = 61.0F;
   private static final float Щ西l = 7.0F;
   private static final float Щ西о = 16.0F;
   private static final float Щ西Ъ = 0.5F;
   private static final float Щ西й = 10.0F;
   private static final float Щ西Я = 10.0F;
   private static final float Щ西Ц = 24.0F;
   private static final float Щ西4 = 42.0F;
   private static final float Щ西я = 14.0F;
   private static final float Щ西5 = 14.0F;
   private static final float Щ西э = 10.0F;
   private static final float Щ西2 = 255.0F;
   private static final float Щ西6 = 0.32F;
   private static final float Щ西8 = 22.0F;
   private static final float Щ西ю = 8.0F;
   private static final float Щ西м = 0.2F;
   private static final float Щ西ь = 0.45F;
   private static final float Щ西и = 0.55F;
   private static final float Щ西е = 0.45F;
   private static final float Щ西М = 255.0F;
   private static final float Щ西ч = 8.0F;
   private static final float Щ西п = 0.86F;
   private static final float Щ西Ы = 12.0F;
   private static final float Щ西诶 = 8.0F;
   private static final float Щ西Б = 255.0F;
   private static final float Щ西西 = 0.94F;
   private static final float Щ西К = 12.0F;
   private static final float Щ西弟 = 24.0F;
   private static final float Щ西О = 255.0F;
   private static final float Щ西В = 0.76F;
   private static final float Щ西Ь = 12.0F;
   private static final float Щ西У = 24.0F;
   private static final double Щ西б = 22.0;
   private static final float Щ西С = 36.0F;
   private static final float Щ西д = 12.0F;
   private static final float Щ西И = 48.0F;
   private static final float Щ西9 = 28.0F;
   private static final float Щ西к = 24.0F;
   private static final double Щ西3 = 22.0;
   private static final float Щ西衣 = 12.0F;
   private static final float Щ西Х = 48.0F;
   private static final float Щ西1 = 24.0F;
   private static final double Щ西н = 22.0;
   private static final float Щ西_ = 0.5F;
   private static final double Щ西0 = 21.0;
   private static final float Щ西у = 12.0F;
   private static final float Щ西I = 48.0F;
   private static final float Щ西ы = 24.0F;
   private static final double Щ西ш = 22.0;
   private static final double Щ西ц = 92.0;
   private static final double ЩКЕ = 25.0;
   private static final float ЩКЗ = 86.0F;
   private static final float ЩКН = 31.0F;
   private static final double ЩКЩ = 68.0;
   private static final double ЩКа = 18.0;
   private static final float ЩКс = 42.0F;
   private static final float ЩКх = 6.0F;
   private static final float ЩК必 = 0.5F;
   private static final float ЩКП = 48.0F;
   private static final float ЩКф = 48.0F;
   private static final double ЩКл = 42.0;
   private static final double ЩКД = 42.0;
   private static final float ЩКШ = 42.0F;
   private static final float ЩКР = 42.0F;
   private static final float ЩКз = 10.0F;
   private static final float ЩКр = 20.0F;
   private static final float ЩКГ = 61.0F;
   private static final double ЩКт = 54.0;
   private static final float ЩКА = 54.0F;
   private static final float ЩКг = 61.0F;
   private static final long ЩКЖ = 1000000000L;
   private static final float ЩКЭ = 30.0F;
   private static final float ЩКЙ = 42.0F;
   private static final float ЩКФ = 42.0F;
   private static final float ЩКЮ = 0.5F;
   private static final float ЩКъ = 10.0F;

   public static void O(String var0, String var1, float var2, float var3, float var4, float var5) {
      field_41d__rwythvCZ5QWeZTuL_1e63swm = null;
      ЩЖ = true;
      а7 = var0;
      аl = var1;
      сИ = var2;
      с9 = var3;
      ск = var4;
      с3 = var5;
   }

   private int ПФ() {
      return Math.max(1, (int)((this.OК() - 24.0F + 6.0F) / 48.0F));
   }

   private float OЩ() {
      return this.OЭ() + this.Oе() - 92.0F - 12.0F;
   }

   private float Oо() {
      return this.moduleBrowserScreen.getGuiY() + 74.0F;
   }

   private int method_4f__int(FunTimeModule.Product var1) {
      String var2 = var1.vanillaItem() != null
         ? BuiltInRegistries.ITEM.getKey(var1.vanillaItem()).toString()
         : var1.reallyWorldProduct().sample().get(Щпб).getAsString();
      return ItemCatalogOrdering.group(var1.name(), var2);
   }

   private int method_4f__int(float var1, float var2) {
      int var3 = ColorUtils.lerpRgbaVector(this.э(ThemeColorRole.BACKGROUND), this.э(ThemeColorRole.DEACTIVE_STATE), var1);
      return ColorUtils.withOpacity(var3, this.O(ThemeColorRole.BACKGROUND, ThemeColorRole.DEACTIVE_STATE, var1) * var2);
   }

   private FunTimeModule.Product method_4f__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7(float var1, float var2) {
      if (!р((double)var1, (double)var2, (double)this.OЭ(), (double)this.OС(), (double)this.Oе(), (double)this.O8())) {
         return null;
      } else {
         float var3 = this.OЭ() + 10.0F;
         float var4 = this.Oе() - 20.0F;
         float var5 = this.OС() + this.с1;
         float var6 = 0.0F;

         for (int var7 = 0; var7 < this.ЕГ.size(); var7++) {
            FunTimeModule.Product var8 = this.ЕГ.get(var7);
            float var9 = this.Ев.get(var8) == null ? 1.0F : this.Ев.get(var8).getValue();
            float var10 = var5 + var6;
            var6 += 61.0F * var9;
            if (var8.enabled() && р((double)var1, (double)var2, (double)var3, (double)var10, (double)var4, 54.0) && !this.ж(var3, var10, var4, 54.0F)) {
               return var8;
            }
         }

         return null;
      }
   }

   public boolean method_432__boolean(String var1) {
      if (this.Щъ && var1 != null) {
         this.Пй(var1);
         return true;
      } else if (this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 != null && var1 != null) {
         int var2 = 0;

         while (var2 < var1.length()) {
            int var3 = var1.codePointAt(var2);
            var2 += Character.charCount(var3);
            if (var3 >= 48 && var3 <= 57 && this.ао.length() < 10) {
               this.ао = this.ао + (char)var3;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private void 必(float var1, float var2, float var3, float var4) {
      if (!(var3 <= var4)) {
         float var5 = Math.max(28.0F, var4 * var4 / var3);
         float var6 = Mth.clamp(-var2 / (var3 - var4), 0.0F, 1.0F);
         GuiRenderContext.drawRoundedRect(var1, this.OС() + (var4 - var5) * var6, 2.0F, var5, 1.0F, this.ж(ThemeColorRole.SCROLL, 0.48F));
      }
   }

   private void э(List<FunTimeModule.Product> var1) {
      if (this.Щ != null && (!var1.contains(this.Щ) || !this.Щ.enabled())) {
         this.Щ = null;
      }

      this.ЕГ.removeIf(var1xx -> !var1.contains(var1xx));
      if (this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 != null && !var1.contains(this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7)) {
         this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 = null;
      }

      if (this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 != null && !var1.contains(this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7)) {
         this.зж();
      }

      for (FunTimeModule.Product var3 : var1) {
         if (var3.enabled() && !this.ЕГ.contains(var3)) {
            this.ЕГ.add(var3);
            this.Ев.put(var3, new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT));
         }
      }

      Iterator<FunTimeModule.Product> var5 = this.ЕГ.iterator();

      while (var5.hasNext()) {
         FunTimeModule.Product var6 = var5.next();
         TimedAnimation var4 = this.Ев.computeIfAbsent(var6, var1x -> new TimedAnimation(var6.enabled() ? 1.0F : 0.0F, 10.0F, DoubleEasings.CUBIC_OUT));
         var4.update(var6.enabled() ? 1.0F : 0.0F);
         if (!var6.enabled() && var4.getValue() < 0.015F) {
            var5.remove();
            this.Ев.remove(var6);
            this.ЕЧ.remove(var6);
         }
      }

      if (this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 != null && !this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7.enabled()) {
         this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 = null;
      }

      if (this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 != null && !this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7.enabled()) {
         this.зж();
      }
   }

   private void р(FunTimeModule var1, float var2, float var3) {
      float var4 = this.OЩ();
      float var5 = this.OМ();
      boolean var6 = р((double)var2, (double)var3, (double)var4, (double)var5, 92.0, 25.0);
      float var7 = var1.щ6() ? 1.0F : 0.0F;
      int var8 = ColorUtils.lerpRgbaVector(this.э(ThemeColorRole.DEACTIVE_STATE), this.э(ThemeColorRole.SELECTED), var7);
      GuiRenderContext.drawRoundedRect(var4, var5, 92.0F, 25.0F, 7.0F, ColorUtils.withOpacity(var8, 0.52F + (var6 ? 0.12F : 0.0F)));
      this.ж(
         var1.щ6() ? Localization.translate(Щ诶ч) : Localization.translate(Щ诶п),
         var4 + 46.0F,
         var5 + 8.0F,
         9,
         this.ж(var7 > 0.5F ? ThemeColorRole.TEXT : ThemeColorRole.SUR_TEXT, 0.94F)
      );
   }

   private float OС() {
      return this.OЧ() + 28.0F;
   }

   private float OЦ() {
      return this.moduleBrowserScreen.getGuiWidth() - this.moduleBrowserScreen.getSidebarWidth() - 20.0F;
   }

   private float Oм() {
      return this.O4() + this.OК() - this.OХ() - 12.0F;
   }

   public boolean р(float var1, float var2, float var3) {
      if (р((double)var1, (double)var2, (double)this.O4(), (double)this.OС(), (double)this.OК(), (double)this.O8())) {
         if (this.Щ != null) {
            this.с_ += var3 * 30.0F;
            return true;
         } else {
            this.сХ += var3 * 42.0F;
            return true;
         }
      } else if (р((double)var1, (double)var2, (double)this.OЭ(), (double)this.OС(), (double)this.Oе(), (double)this.O8())) {
         this.сн += var3 * 42.0F;
         return true;
      } else {
         return false;
      }
   }

   private List<FunTimeModule.Product> р(List<FunTimeModule.Product> var1) {
      String var2 = method_432__String_10kvj7p(this.аЪ);
      if (var2.isEmpty()) {
         return var1;
      } else {
         String[] var3 = var2.split(ЩпЬ);
         return var1.stream().filter(var1x -> {
            String var2x = method_432__String_10kvj7p(var1x.name() + " " + Localization.translate(var1x.name()));

            for (String var6 : var3) {
               if (!var2x.contains(var6)) {
                  return false;
               }
            }

            return true;
         }).toList();
      }
   }

   public static void зO() {
      if (ЩЖ && а7 != null) {
         float var0 = Math.max(GuiRenderContext.getTextWidth(SdfFonts.medium(), а7, 12), GuiRenderContext.getTextWidth(SdfFonts.medium(), аl, 10)) + 24.0F;
         float var1 = 42.0F;
         float var2 = Math.min(сИ + 14.0F, ск - var0);
         float var3 = Math.min(с9 + 14.0F, с3 - var1);
         GuiRenderContext.drawShadow(
            var2,
            var3,
            var0,
            var1,
            10.0F,
            ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.SHADOW), ThemeEditor.method_37(ThemeColorRole.SHADOW) / 255.0F * 0.32F)
         );
         GuiRenderContext.drawBlur(
            var2,
            var3,
            var0,
            var1,
            22.0F,
            8.0F,
            ColorUtils.packArgb(255, 255, 255, (double)Math.min(60, (int)(ThemeEditor.method_37(ThemeColorRole.BACKGROUND) * 0.2F)))
         );
         int var4 = ColorUtils.lerpRgbaVector(ThemeEditor.Я(ThemeColorRole.BACKGROUND), ThemeEditor.Я(ThemeColorRole.DEACTIVE_STATE), 0.45F);
         float var5 = (ThemeEditor.method_37(ThemeColorRole.BACKGROUND) * 0.55F + ThemeEditor.method_37(ThemeColorRole.DEACTIVE_STATE) * 0.45F) / 255.0F;
         GuiRenderContext.drawRoundedRect(var2, var3, var0, var1, 8.0F, ColorUtils.withOpacity(var4, var5 * 0.86F));
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            а7,
            var2 + 12.0F,
            var3 + 8.0F,
            12,
            ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.TEXT), ThemeEditor.method_37(ThemeColorRole.TEXT) / 255.0F * 0.94F)
         );
         GuiRenderContext.drawText(
            SdfFonts.medium(),
            аl,
            var2 + 12.0F,
            var3 + 24.0F,
            10,
            ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.SUR_TEXT), ThemeEditor.method_37(ThemeColorRole.SUR_TEXT) / 255.0F * 0.76F)
         );
         ЩЖ = false;
         field_41d__rwythvCZ5QWeZTuL_1e63swm = null;
      }
   }

   private float OХ() {
      return Math.min(140.0F, this.OК() - 100.0F);
   }

   private float O(ThemeColorRole var1) {
      return Mth.clamp(ThemeEditor.method_37(var1) / 255.0F, 0.0F, 1.0F);
   }

   private float O4() {
      return this.OБ();
   }

   private void зП() {
      float var1 = this.OЭ() + this.Oе() * 0.5F;
      float var2 = this.OС() + this.O8() * 0.5F;
      float var3 = this.OШ();
      GuiRenderContext.drawRoundedRect(var1 - 20.0F, var2 - 40.0F, 40.0F, 40.0F, 12.0F, this.ж(ThemeColorRole.SELECTED, 0.12F + var3 * 0.06F));
      this.ж(Щ西т, var1, var2 - 31.0F, 18, this.ж(ThemeColorRole.MAIN, 0.86F));
      this.ж(Localization.translate(Щ西Ж), var1, var2 + 12.0F, 12, this.ж(ThemeColorRole.TEXT, 0.9F));
      this.ж(Localization.translate(Щ西Ф), var1, var2 + 30.0F, 9, this.ж(ThemeColorRole.SUR_TEXT, 0.68F));
   }

   private void ж(String var1, float var2, float var3, int var4, int var5) {
      GuiRenderContext.drawText(SdfFonts.medium(), var1, var2 - GuiRenderContext.getTextWidth(SdfFonts.medium(), var1, var4) * 0.5F, var3, var4, var5);
   }

   private float OШ() {
      return 0.66F + 0.34F * (float)Math.sin((double)System.currentTimeMillis() / 420.0);
   }

   private void ПЗ(String var1) {
      this.аЪ = var1;
      this.с衣 = this.сХ = 0.0F;
   }

   private boolean ж(float var1, float var2, float var3, float var4) {
      return this.moduleBrowserScreen.getSearchOverlayAlpha() > 0.5F && this.moduleBrowserScreen.isUnderSearch(var1, var2, var3, var4);
   }

   private void 诶(int var1, int var2) {
      float var3 = Math.max(0.0F, this.Р(var1) - this.O8());
      this.сХ = Math.clamp(this.сХ, -var3, 0.0F);
      this.с衣 = Math.clamp(this.с衣 + (this.сХ - this.с衣) * 0.18F, -var3, 0.0F);
      float var4 = Math.max(0.0F, this.Н(var2) - this.O8());
      this.сн = Math.clamp(this.сн, -var4, 0.0F);
      this.с1 = Math.clamp(this.с1 + (this.сн - this.с1) * 0.18F, -var4, 0.0F);
   }

   private int э(ThemeColorRole var1) {
      return ThemeEditor.Я(var1);
   }

   private float OМ() {
      return this.Oо() + 10.0F;
   }

   private float Р(int var1) {
      int var2 = (var1 + this.ПФ() - 1) / this.ПФ();
      return Math.max(0.0F, (float)var2 * 48.0F - 6.0F);
   }

   private void O(String var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      boolean var8 = р((double)var6, (double)var7, (double)var2, (double)var3, (double)var4, (double)var5);
      GuiRenderContext.drawRoundedRect(var2, var3, var4, var5, 6.0F, this.ж(ThemeColorRole.SELECTED, var8 ? 0.9F : 0.64F));
      this.ж(this.ж(var1, var4 - 12.0F, 9), var2 + var4 * 0.5F, var3 + (var5 - 9.0F) * 0.5F, 9, this.ж(ThemeColorRole.TEXT, var8 ? 1.0F : 0.94F));
   }

   private float OЭ() {
      return this.O4() + this.OК() + 8.0F;
   }

   private void Т(float var1, float var2) {
      float var3 = this.O4() + 12.0F;
      float var4 = this.Oо() + 48.0F;
      float var5 = (this.OК() - 28.0F) * 0.5F;

      for (int var6 = 0; var6 < 2; var6++) {
         float var7 = var3 + (float)var6 * (var5 + 4.0F);
         boolean var8 = this.ЩЭ == (var6 == 1);
         boolean var9 = р((double)var1, (double)var2, (double)var7, (double)var4, (double)var5, 22.0);
         GuiRenderContext.drawRoundedRect(
            var7, var4, var5, 22.0F, 6.0F, this.ж(var8 ? ThemeColorRole.SELECTED : ThemeColorRole.DEACTIVE_STATE, var9 ? 0.7F : 0.5F)
         );
         this.ж(var6 == 0 ? ЩЫИ : ЩЫ9, var7 + var5 * 0.5F, var4 + 6.0F, 9, this.ж(var8 ? ThemeColorRole.TEXT : ThemeColorRole.SUR_TEXT, 0.95F));
      }

      this.O(this.ЩЙ ? ЩЫХ : ЩЫ1, var3, var4 + 28.0F, this.OК() - 24.0F, 22.0F, var1, var2);
   }

   private void method_39(float var1, float var2) {
      float var3 = this.O4() + 12.0F;
      float var4 = this.OЧ();
      float var5 = this.OК() - 24.0F;
      boolean var6 = р((double)var1, (double)var2, (double)var3, (double)var4, (double)var5, 22.0);
      GuiRenderContext.drawRoundedRect(
         var3, var4, var5, 22.0F, 6.0F, this.ж(this.Щъ ? ThemeColorRole.SELECTED : ThemeColorRole.DEACTIVE_STATE, var6 ? 0.7F : 0.48F)
      );
      boolean var7 = this.аЪ.isEmpty();
      String var8 = var7 && !this.Щъ ? Щпэ : this.аЪ;
      if (this.Щъ && System.currentTimeMillis() % 900L < 450L) {
         var8 = var8 + "|";
      }

      while (this.Щъ && var8.length() > 1 && GuiRenderContext.getTextWidth(SdfFonts.medium(), var8, 9) > var5 - 34.0F) {
         var8 = var8.substring(var8.offsetByCodePoints(0, 1));
      }

      if (this.Щъ && this.ЩЛ && !var7) {
         GuiRenderContext.drawRoundedRect(
            var3 + 5.0F,
            var4 + 3.0F,
            Math.min(var5 - 32.0F, GuiRenderContext.getTextWidth(SdfFonts.medium(), var8, 9) + 4.0F),
            16.0F,
            3.0F,
            this.ж(ThemeColorRole.MAIN, 0.24F)
         );
      }

      GuiRenderContext.drawText(
         SdfFonts.medium(),
         this.ж(var8, var5 - 34.0F, 9),
         var3 + 7.0F,
         var4 + 6.0F,
         9,
         this.ж(var7 && !this.Щъ ? ThemeColorRole.SUR_TEXT : ThemeColorRole.TEXT, 0.94F)
      );
      if (!var7) {
         this.ж(Щп西, var3 + var5 - 12.0F, var4 + 5.0F, 11, this.ж(ThemeColorRole.TEXT, 0.9F));
      }
   }

   private int ж(ThemeColorRole var1, float var2) {
      return ColorUtils.withOpacity(this.э(var1), this.O(var1) * var2);
   }

   private void зр() {
      if (this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 != null) {
         try {
            long var1 = this.ао.isBlank() ? 1L : Long.parseLong(this.ао);
            this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7.setting().setClampedValue((float)Math.clamp(var1, 1L, 1000000000L));
         } catch (NumberFormatException var3) {
         }

         this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 = null;
         this.ао = "";
      }
   }

   private float Oи() {
      return this.Oо() + 6.0F;
   }

   private FunTimeModule.Product O(List<FunTimeModule.Product> var1, float var2, float var3) {
      float var4 = (float)this.ПФ() * 42.0F + (float)(this.ПФ() - 1) * 6.0F;
      float var5 = this.O4() + (this.OК() - var4) * 0.5F;
      float var6 = this.OС() + this.с衣;
      float var7 = this.OС() + this.O8();
      FunTimeModule.Product var8 = null;
      GuiRenderContext.pushScissor(this.O4() + 5.0F, this.OС(), this.OК() - 10.0F, this.O8());
      if (var1.isEmpty() && !this.аЪ.isBlank()) {
         this.ж(Щ诶У, this.O4() + this.OК() * 0.5F, this.OС() + 20.0F, 10, this.ж(ThemeColorRole.SUR_TEXT, 0.9F));
      }

      for (int var9 = 0; var9 < var1.size(); var9++) {
         FunTimeModule.Product var10 = var1.get(var9);
         float var11 = var5 + (float)(var9 % this.ПФ()) * 48.0F;
         float var12 = var6 + (float)(var9 / this.ПФ()) * 48.0F;
         if (!(var12 + 42.0F < this.OС()) && !(var12 > var7)) {
            boolean var13 = р((double)var2, (double)var3, (double)var11, (double)var12, 42.0, 42.0)
               && р((double)var2, (double)var3, (double)this.O4(), (double)this.OС(), (double)this.OК(), (double)this.O8())
               && !this.ж(var11, var12, 42.0F, 42.0F);
            float var14 = this.O(this.ЕO, var10, var13, 14.0F);
            float var15 = this.O(this.ЕТ, var10, var10 == this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7, 11.0F);
            float var16 = var10.enabled() ? 1.0F : 0.0F;
            float var17 = Math.max(var15, var16 * 0.45F);
            float var18 = Math.max(var17, var14 * 0.32F);
            int var19 = ColorUtils.lerpRgbaVector(
               ColorUtils.lerpRgbaVector(this.э(ThemeColorRole.BACKGROUND), this.э(ThemeColorRole.DEACTIVE_STATE), 0.42F),
               this.э(ThemeColorRole.SELECTED),
               var18
            );
            float var20 = this.O(ThemeColorRole.BACKGROUND, ThemeColorRole.DEACTIVE_STATE, 0.42F);
            var20 += (this.O(ThemeColorRole.SELECTED) - var20) * var18;
            int var21 = ColorUtils.withOpacity(var19, var20 * (0.3F + var18 * 0.18F + var14 * 0.06F));
            float var22 = var14 * 1.2F + var15 * 0.8F;
            if (var14 > 0.01F) {
               GuiRenderContext.drawShadow(var11, var12 - var22, 42.0F, 42.0F, 8.0F, this.ж(ThemeColorRole.SHADOW, var14 * 0.26F));
            }

            GuiRenderContext.drawRoundedRect(var11, var12 - var22, 42.0F, 42.0F, 8.0F, var21);
            float var23 = 25.0F + var14 * 2.5F + var15 * 1.5F;
            this.O(var10.stack(), var11 + (42.0F - var23) * 0.5F, var12 - var22 + (42.0F - var23) * 0.5F, var23);
            if (var10.enabled()) {
               float var24 = 0.72F + 0.28F * (float)Math.sin((double)System.currentTimeMillis() / 260.0 + (double)var9);
               GuiRenderContext.drawRoundedRect(var11 + 42.0F - 9.0F, var12 - var22 + 4.0F, 5.0F, 5.0F, 2.5F, this.ж(ThemeColorRole.MAIN, var24));
            }

            if (var13) {
               var8 = var10;
            }
         }
      }

      GuiRenderContext.popScissor();
      this.必(this.O4() + this.OК() - 5.0F, this.с衣, this.Р(var1.size()), this.O8());
      return var8;
   }

   public AuctionCatalogPanel(ModuleBrowserScreen moduleBrowserScreen) {
      this.moduleBrowserScreen = moduleBrowserScreen;
   }

   private float Oч() {
      return this.moduleBrowserScreen.getModuleViewportHeight();
   }

   public boolean з(int var1, int var2) {
      boolean var3 = (var2 & 2) != 0;
      if (var3 && var1 == 70) {
         this.зр();
         this.Щ = null;
         this.Щъ = true;
         this.ЩЛ = !this.аЪ.isEmpty();
         return true;
      } else if (this.Щъ) {
         if (var1 == 256 || var1 == 257 || var1 == 335) {
            this.Щъ = false;
            this.ЩЛ = false;
         } else if (var3 && var1 == 65) {
            this.ЩЛ = true;
         } else if (var3 && var1 == 86) {
            this.Пй(Minecraft.getInstance().keyboardHandler.getClipboard());
         } else if (var1 == 259) {
            if (this.ЩЛ) {
               this.ПЗ("");
            } else if (!this.аЪ.isEmpty()) {
               this.ПЗ(this.аЪ.substring(0, this.аЪ.offsetByCodePoints(this.аЪ.length(), -1)));
            }

            this.ЩЛ = false;
         } else if (var1 == 261) {
            this.ПЗ("");
            this.ЩЛ = false;
         }

         return true;
      } else if (this.Щ != null && var1 == 256) {
         this.Щ = null;
         return true;
      } else if (this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 == null) {
         return false;
      } else {
         if (var1 == 257 || var1 == 335) {
            this.зр();
         } else if (var1 == 256) {
            this.зж();
         } else if (var1 == 259) {
            if (!this.ао.isEmpty()) {
               this.ао = this.ао.substring(0, this.ао.length() - 1);
            }
         } else if (var1 == 261) {
            this.ао = "";
         }

         return true;
      }
   }

   private void O(ItemStack var1, float var2, float var3, float var4) {
      GuiRenderContext.drawItem(var1, var2, var3, var4 / 16.0F, false);
   }

   private float OБ() {
      return this.moduleBrowserScreen.getGuiX() + this.moduleBrowserScreen.getSidebarWidth() + 10.0F;
   }

   private void Пй(String var1) {
      if (this.ЩЛ) {
         this.ПЗ("");
      }

      this.ЩЛ = false;
      StringBuilder var2 = new StringBuilder(this.аЪ);
      var1.codePoints().filter(var0 -> !Character.isISOControl(var0)).forEach(var1x -> {
         if (var2.codePointCount(0, var2.length()) < 128) {
            var2.appendCodePoint(var1x);
         }
      });
      this.ПЗ(var2.toString());
   }

   private void l(float var1, float var2) {
      float var3 = this.O4() + 12.0F;
      float var4 = this.OК() - 24.0F;
      float var5 = this.OС();
      GuiRenderContext.drawText(SdfFonts.medium(), this.ж(this.Щ.name(), var4 - 65.0F, 10), var3, var5 + 3.0F, 10, this.ж(ThemeColorRole.TEXT, 0.96F));
      this.O(Щп3, var3 + var4 - 57.0F, var5, 57.0F, 22.0F, var1, var2);
      GuiRenderContext.drawText(SdfFonts.medium(), Щпн, var3, var5 + 23.0F, 8, this.ж(ThemeColorRole.SUR_TEXT, 0.85F));
      float var6 = var5 + 40.0F;
      float var7 = Math.max(0.0F, this.O8() - 40.0F);
      List<AuctionCatalogPanel.EnchantmentEntry> var8 = this.method_442__List_1wvunsu();
      this.с_ = Math.clamp(this.с_, -Math.max(0.0F, (float)var8.size() * 30.0F - var7), 0.0F);
      GuiRenderContext.pushScissor(var3, var6, var4, var7);
      if (var8.isEmpty()) {
         this.ж(Щпш, var3 + var4 * 0.5F, var6 + 12.0F, 9, this.ж(ThemeColorRole.SUR_TEXT, 0.9F));
      }

      for (int var9 = 0; var9 < var8.size(); var9++) {
         AuctionCatalogPanel.EnchantmentEntry var10 = var8.get(var9);
         float var11 = var6 + this.с_ + (float)var9 * 30.0F;
         if (!(var11 + 30.0F < var6) && !(var11 > var6 + var7)) {
            int var12 = this.Щ.enchantments().getLevel(var10.id());
            GuiRenderContext.drawRoundedRect(var3, var11, var4, 26.0F, 5.0F, this.ж(var12 > 0 ? ThemeColorRole.SELECTED : ThemeColorRole.DEACTIVE_STATE, 0.38F));
            GuiRenderContext.drawText(
               SdfFonts.medium(), this.ж(var10.name(), var4 - 93.0F, 9), var3 + 5.0F, var11 + 8.0F, 9, this.ж(ThemeColorRole.TEXT, 0.94F)
            );
            this.O(ЩЫД, var3 + var4 - 84.0F, var11 + 3.0F, 22.0F, 20.0F, var1, var2);
            this.ж(Integer.toString(var12), var3 + var4 - 44.0F, var11 + 8.0F, 9, this.ж(var12 > 0 ? ThemeColorRole.MAIN : ThemeColorRole.SUR_TEXT, 0.98F));
            this.O(ЩЫг, var3 + var4 - 24.0F, var11 + 3.0F, 22.0F, 20.0F, var1, var2);
         }
      }

      GuiRenderContext.popScissor();
   }

   private static boolean р(double var0, double var2, double var4, double var6, double var8, double var10) {
      return var0 >= var4 && var0 <= var4 + var8 && var2 >= var6 && var2 <= var6 + var10;
   }

   private boolean Ь(float var1, float var2, int var3) {
      if (this.Щ != null && р((double)var1, (double)var2, (double)this.O4(), (double)this.OС(), (double)this.OК(), (double)this.O8())) {
         float var4 = this.O4() + 12.0F;
         float var5 = this.OК() - 24.0F;
         if (var3 == 0 && р((double)var1, (double)var2, (double)(var4 + var5 - 57.0F), (double)this.OС(), 57.0, 22.0)) {
            this.Щ = null;
            return true;
         } else {
            float var6 = this.OС() + 40.0F;
            if (var3 == 0 && var2 >= var6) {
               List<AuctionCatalogPanel.EnchantmentEntry> var7 = this.method_442__List_1wvunsu();

               for (int var8 = 0; var8 < var7.size(); var8++) {
                  float var9 = var6 + this.с_ + (float)var8 * 30.0F;
                  AuctionCatalogPanel.EnchantmentEntry var10 = var7.get(var8);
                  int var11 = this.Щ.enchantments().getLevel(var10.id());
                  if (р((double)var1, (double)var2, (double)(var4 + var5 - 84.0F), (double)(var9 + 3.0F), 22.0, 20.0)) {
                     this.Щ.enchantments().setLevel(var10.id(), var11 - 1);
                     break;
                  }

                  if (р((double)var1, (double)var2, (double)(var4 + var5 - 24.0F), (double)(var9 + 3.0F), 22.0, 20.0)) {
                     this.Щ.enchantments().setLevel(var10.id(), var11 + 1);
                     break;
                  }
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private void р(String var1, String var2, float var3, float var4) {
      field_41d__rwythvCZ5QWeZTuL_1e63swm = this;
      ЩЖ = true;
      а7 = var1;
      аl = var2;
      сИ = var3;
      с9 = var4;
      ск = this.moduleBrowserScreen.getGuiX() + this.moduleBrowserScreen.getGuiWidth() - 10.0F;
      с3 = this.moduleBrowserScreen.getGuiY() + this.moduleBrowserScreen.getGuiHeight() - 10.0F;
   }

   private float O8() {
      return this.Oо() + this.Oч() - this.OС() - 10.0F;
   }

   private static String method_432__String_10kvj7p(String var0) {
      return var0.replaceAll(ЩпВ, "").toLowerCase(Locale.ROOT).replace('ё', 'е').trim();
   }

   private float O(ThemeColorRole var1, ThemeColorRole var2, float var3) {
      float var4 = Mth.clamp(var3, 0.0F, 1.0F);
      return this.O(var1) + (this.O(var2) - this.O(var1)) * var4;
   }

   private float OЧ() {
      return this.Oо() + 48.0F + (this.method_440__FunTimeModule_1biqv6() != null && this.method_440__FunTimeModule_1biqv6().щу() ? 56.0F : 0.0F);
   }

   public float Oт() {
      return this.Oч();
   }

   private List<AuctionCatalogPanel.EnchantmentEntry> method_442__List_1wvunsu() {
      ClientLevel var1 = Minecraft.getInstance().level;
      if (var1 != null && this.Щ != null) {
         Optional<Registry<Enchantment>> var2 = var1.registryAccess().lookup(Registries.ENCHANTMENT);
         if (var2.isEmpty()) {
            return List.of();
         } else {
            ItemStack var3 = this.Щ.stack();
            return var2.get()
               .listElements()
               .filter(
                  var2x -> var3.is(Items.ENCHANTED_BOOK)
                        || ((Enchantment)var2x.value()).isSupportedItem(var3)
                        || this.Щ.enchantments().getLevel(var2x.key().identifier().toString()) > 0
               )
               .map(
                  var0 -> {
                     Identifier var1x = var0.key().identifier();
                     return new AuctionCatalogPanel.EnchantmentEntry(
                        var1x.toString(),
                        ReallyWorldItemCatalog.И(
                           "enchantment." + var1x.getNamespace() + "." + var1x.getPath(), ((Enchantment)var0.value()).description().getString()
                        )
                     );
                  }
               )
               .sorted((var1x, var2x) -> this.field_417__Collator_9b1593.compare(var1x.name(), var2x.name()))
               .toList();
         }
      } else {
         return List.of();
      }
   }

   private float Н(int var1) {
      return Math.max(0.0F, (float)var1 * 61.0F - (var1 > 0 ? 7.0F : 0.0F));
   }

   public boolean 必(float var1, float var2, int var3) {
      FunTimeModule var4 = this.method_440__FunTimeModule_1biqv6();
      if (var4 == null) {
         return false;
      } else if (var3 == 0 && р((double)var1, (double)var2, (double)(this.O4() + 12.0F), (double)this.OЧ(), (double)(this.OК() - 24.0F), 22.0)) {
         this.зр();
         this.Щ = null;
         this.Щъ = true;
         this.ЩЛ = false;
         if (var1 >= this.O4() + this.OК() - 36.0F) {
            this.ПЗ("");
         }

         return true;
      } else {
         this.Щъ = false;
         this.ЩЛ = false;
         if (this.Ь(var1, var2, var3)) {
            return true;
         } else if (var4.щу()
            && var3 == 0
            && р((double)var1, (double)var2, (double)(this.O4() + 12.0F), (double)(this.Oо() + 48.0F + 28.0F), (double)(this.OК() - 24.0F), 22.0)) {
            this.зр();
            this.ЩЙ = !this.ЩЙ;
            this.с衣 = this.сХ = 0.0F;
            this.ЕO.clear();
            return true;
         } else if (var4.щу()
            && var3 == 0
            && р((double)var1, (double)var2, (double)(this.O4() + 12.0F), (double)(this.Oо() + 48.0F), (double)(this.OК() - 24.0F), 22.0)) {
            this.зр();
            this.ЩЭ = var1 >= this.O4() + this.OК() * 0.5F;
            this.Щ = null;
            this.с衣 = this.сХ = 0.0F;
            this.ЕO.clear();
            return true;
         } else if (var3 == 0 && р((double)var1, (double)var2, (double)this.Oм(), (double)this.Oи(), (double)this.OХ(), 21.0)) {
            this.зр();
            var4.Щ衣();
            this.ЕГ.clear();
            this.ЕO.clear();
            this.ЕТ.clear();
            this.ЕЧ.clear();
            this.Ев.clear();
            this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 = null;
            this.Щ = null;
            this.с衣 = this.сХ = this.с1 = this.сн = 0.0F;
            return true;
         } else if (var4.щу()
            && var3 == 0
            && р((double)var1, (double)var2, (double)(this.OЭ() + 12.0F), (double)(this.Oо() + 48.0F), (double)(this.Oе() - 24.0F), 22.0)) {
            this.зр();
            var4.ЩК();
            return true;
         } else if (var3 == 0 && р((double)var1, (double)var2, (double)this.OЩ(), (double)this.OМ(), 92.0, 25.0)) {
            if (var4.щ6()) {
               var4.жЙ(false);
            } else {
               if (!var4.isEnabled()) {
                  var4.enable();
               }

               var4.жЙ(true);
            }

            return true;
         } else {
            List<FunTimeModule.Product> var5 = this.O(var4);
            FunTimeModule.Product var6 = this.р(var5, var1, var2);
            if (var6 != null && var3 == 0) {
               this.зр();
               this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 = var6;
               if (!var6.enabled()) {
                  var6.setting().setClampedValue(1.0F);
               }

               return true;
            } else {
               FunTimeModule.Product var7 = this.method_4f__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7(var1, var2);
               if (var7 != null) {
                  if (var7.vanillaItem() != null
                     && var3 == 0
                     && р((double)var1, (double)var2, (double)(this.OЭ() + this.Oе() - 86.0F), (double)(this.method_4f__float(var7) + 31.0F), 68.0, 18.0)) {
                     this.зр();
                     this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 = var7;
                     this.Щ = var7;
                     this.с_ = 0.0F;
                     return true;
                  } else {
                     if (var3 == 1) {
                        if (this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 == var7) {
                           this.зж();
                        }

                        var7.setting().setClampedValue(0.0F);
                        if (this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 == var7) {
                           this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 = null;
                        }
                     } else if (var3 == 0) {
                        this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 = var7;
                        this.method_4f__void(var7);
                     }

                     return true;
                  }
               } else {
                  if (var3 == 0) {
                     this.зр();
                  }

                  return false;
               }
            }
         }
      }
   }

   private float OК() {
      return (this.OЦ() - 8.0F) * 270.0F / 602.0F;
   }

   private void method_4f__void(FunTimeModule.Product var1) {
      if (this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 != null && this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 != var1) {
         this.зр();
      }

      this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 = var1;
      this.ао = var1.price() <= 1L ? "" : Long.toString(var1.price());
   }

   private float Oе() {
      return this.OЦ() - 8.0F - this.OК();
   }

   private FunTimeModule.Product р(List<FunTimeModule.Product> var1, float var2, float var3) {
      if (!р((double)var2, (double)var3, (double)this.O4(), (double)this.OС(), (double)this.OК(), (double)this.O8())) {
         return null;
      } else {
         float var4 = (float)this.ПФ() * 42.0F + (float)(this.ПФ() - 1) * 6.0F;
         float var5 = this.O4() + (this.OК() - var4) * 0.5F;
         float var6 = this.OС() + this.с衣;

         for (int var7 = 0; var7 < var1.size(); var7++) {
            float var8 = var5 + (float)(var7 % this.ПФ()) * 48.0F;
            float var9 = var6 + (float)(var7 / this.ПФ()) * 48.0F;
            if (р((double)var2, (double)var3, (double)var8, (double)var9, 42.0, 42.0) && !this.ж(var8, var9, 42.0F, 42.0F)) {
               return var1.get(var7);
            }
         }

         return null;
      }
   }

   private void method_37(float var1, float var2, float var3, float var4) {
      GuiRenderContext.drawShadow(var1, var2, var3, var4, 16.0F, this.ж(ThemeColorRole.SHADOW, 0.38F));
      GuiRenderContext.drawBlur(
         var1,
         var2,
         var3,
         var4,
         20.0F,
         11.0F,
         ColorUtils.packArgb(255, 255, 255, (double)Math.min(64, (int)(ThemeEditor.method_37(ThemeColorRole.BACKGROUND) * 0.22F)))
      );
      GuiRenderContext.drawRoundedRect(var1, var2, var3, var4, 11.0F, this.method_4f__int(0.18F, 0.3F));
   }

   private float method_4f__float(FunTimeModule.Product var1) {
      float var2 = this.OС() + this.с1;

      for (FunTimeModule.Product var4 : this.ЕГ) {
         if (var4 == var1) {
            return var2;
         }

         float var5 = this.Ев.get(var4) == null ? 1.0F : this.Ев.get(var4).getValue();
         var2 += 61.0F * var5;
      }

      return var2;
   }

   private float O(Map<FunTimeModule.Product, TimedAnimation> var1, FunTimeModule.Product var2, boolean var3, float var4) {
      TimedAnimation var5 = var1.computeIfAbsent(var2, var2x -> new TimedAnimation(var3 ? 1.0F : 0.0F, var4, DoubleEasings.CUBIC_OUT));
      var5.update(var3 ? 1.0F : 0.0F);
      return Mth.clamp(var5.getValue(), 0.0F, 1.0F);
   }

   private String ж(String var1, float var2, int var3) {
      if (GuiRenderContext.getTextWidth(SdfFonts.medium(), var1, var3) <= var2) {
         return var1;
      } else {
         String var4 = var1;

         while (var4.length() > 1 && GuiRenderContext.getTextWidth(SdfFonts.medium(), var4 + "...", var3) > var2) {
            var4 = var4.substring(0, var4.length() - 1);
         }

         return var4 + "...";
      }
   }

   private void зж() {
      this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 = null;
      this.ао = "";
   }

   public void р(GuiGraphicsExtractor var1, float var2, float var3, float var4) {
      FunTimeModule var5 = this.method_440__FunTimeModule_1biqv6();
      if (var5 != null) {
         long var6 = System.currentTimeMillis();
         if (var6 - this.НШ > 150L) {
            this.timedAnimation.reset(0.0F);
         }

         this.НШ = var6;
         this.timedAnimation.update(1.0F);
         float var8 = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(var8 * this.timedAnimation.getValue() * this.moduleBrowserScreen.getLayoutContentAlpha(0));
         List<FunTimeModule.Product> var9 = this.O(var5);
         this.э(var5.жМ());
         this.诶(var9.size(), this.ЕГ.size());
         this.method_37(this.O4(), this.Oо(), this.OК(), this.Oч());
         this.method_37(this.OЭ(), this.Oо(), this.Oе(), this.Oч());
         this.O(this.O4(), this.OК(), Localization.translate(ЩЫц), "", Щ诶Е);
         this.O(this.OЭ(), this.Oе(), Localization.translate(Щ诶З) + var5.и5(), "", var5.щу() && var5.щ6() && var5.и5() == 0 ? Щ诶Н : Localization.translate(Щ诶Щ));
         this.р(var5, var2, var3);
         this.O(var5, var2, var3);
         if (var5.щу()) {
            this.Т(var2, var3);
         }

         this.method_39(var2, var3);
         FunTimeModule.Product var10 = null;
         if (this.Щ != null) {
            this.l(var2, var3);
         } else {
            var10 = this.O(var9, var2, var3);
         }

         FunTimeModule.Product var11 = this.O(this.ЕГ, var2, var3, var5);
         if (var11 != null) {
            String var12 = var11.price() <= 1L ? Localization.translate(Щ诶а) : var5.е(var11.price()) + Localization.translate(Щ诶с);
            this.р(Localization.translate(var11.name()), var12, var2, var3);
         } else if (var10 != null) {
            String var13 = var10.enabled() ? Localization.translate(Щ诶х) : Localization.translate(Щ诶必);
            this.р(Localization.translate(var10.name()), var13, var2, var3);
         } else if (field_41d__rwythvCZ5QWeZTuL_1e63swm == this) {
            field_41d__rwythvCZ5QWeZTuL_1e63swm = null;
            ЩЖ = false;
         }

         GuiRenderContext.setOpacity(var8);
      }
   }

   private void O(FunTimeModule var1, float var2, float var3) {
      this.O("Сменить: " + var1.Ьы(), this.Oм(), this.Oи(), this.OХ(), 21.0F, var2, var3);
      if (var1.щу()) {
         this.O("Цена " + (var1.щ弟() ? ЩЫМ : ЩЫч) + " · Сменить", this.OЭ() + 12.0F, this.Oо() + 48.0F, this.Oе() - 24.0F, 22.0F, var2, var3);
      }
   }

   private List<FunTimeModule.Product> O(FunTimeModule var1) {
      if (!var1.щу()) {
         return this.р(var1.жМ());
      } else {
         List<FunTimeModule.Product> var2 = var1.ъ(this.ЩЭ);
         if (this.ЩФ == this.ЩЭ && this.ЩЮ == this.ЩЙ && this.Ет.size() == var2.size()) {
            return this.р(this.Ет);
         } else {
            ArrayList<FunTimeModule.Product> var3 = new ArrayList<>(var2);
            var3.sort((var1x, var2x) -> {
               if (this.ЩЙ) {
                  int var3x = Integer.compare(this.method_4f__int(var1x), this.method_4f__int(var2x));
                  if (var3x != 0) {
                     return var3x;
                  }
               }

               return this.field_417__Collator_9b1593.compare(var1x.name(), var2x.name());
            });
            this.ЩФ = this.ЩЭ;
            this.ЩЮ = this.ЩЙ;
            this.Ет = List.copyOf(var3);
            return this.р(this.Ет);
         }
      }
   }

   private void O(float var1, float var2, String var3, String var4, String var5) {
      float var6 = this.Oо();
      GuiRenderContext.drawShadow(var1 + 13.0F, var6 + 11.0F, 2.0F, 18.0F, 7.0F, this.ж(ThemeColorRole.MAIN, 0.25F));
      GuiRenderContext.drawRoundedRect(var1 + 13.0F, var6 + 11.0F, 2.0F, 18.0F, 1.0F, this.ж(ThemeColorRole.MAIN, 0.86F));
      GuiRenderContext.drawText(SdfFonts.medium(), var3, var1 + 22.0F, var6 + 9.0F, 13, this.ж(ThemeColorRole.TEXT, 0.94F));
      GuiRenderContext.drawText(SdfFonts.medium(), var5, var1 + 22.0F, var6 + 27.0F, 8, this.ж(ThemeColorRole.SUR_TEXT, 0.72F));
      if (!var4.isEmpty()) {
         float var7 = Math.max(22.0F, GuiRenderContext.getTextWidth(SdfFonts.medium(), var4, 9) + 12.0F);
         this.ж(var4, var1 + var2 - var7 * 0.5F - 12.0F, var6 + 14.0F, 9, this.ж(ThemeColorRole.MAIN, 0.88F));
      }

      GuiRenderContext.drawRoundedRect(var1 + 12.0F, var6 + 40.0F, var2 - 24.0F, 1.0F, 0.0F, this.ж(ThemeColorRole.LINE, 0.12F));
   }

   private FunTimeModule method_440__FunTimeModule_1biqv6() {
      return DimasikClient.getInstance().getManagers().getModules().getFunTime();
   }

   private FunTimeModule.Product O(List<FunTimeModule.Product> var1, float var2, float var3, FunTimeModule var4) {
      float var5 = this.OЭ() + 10.0F;
      float var6 = this.Oе() - 20.0F;
      float var7 = this.OС() + this.с1;
      float var8 = this.OС() + this.O8();
      FunTimeModule.Product var9 = null;
      GuiRenderContext.pushScissor(this.OЭ() + 5.0F, this.OС(), this.Oе() - 10.0F, this.O8());
      if (var1.isEmpty()) {
         this.зП();
      }

      float var10 = 0.0F;

      for (int var11 = 0; var11 < var1.size(); var11++) {
         FunTimeModule.Product var12 = var1.get(var11);
         float var13 = this.Ев.get(var12) == null ? 1.0F : this.Ев.get(var12).getValue();
         float var14 = var7 + var10;
         var10 += 61.0F * var13;
         if (!(var14 + 54.0F < this.OС()) && !(var14 > var8) && !(var13 <= 0.01F)) {
            boolean var15 = var12.enabled();
            boolean var16 = var15
               && р((double)var2, (double)var3, (double)var5, (double)var14, (double)var6, 54.0)
               && р((double)var2, (double)var3, (double)this.OЭ(), (double)this.OС(), (double)this.Oе(), (double)this.O8())
               && !this.ж(var5, var14, var6, 54.0F);
            float var17 = this.O(this.ЕЧ, var12, var16, 14.0F);
            float var18 = var12 == this.field_417__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7 ? 1.0F : 0.0F;
            float var19 = var5 + (1.0F - var13) * 18.0F - var17 * 1.5F;
            float var20 = var6 - (1.0F - var13) * 8.0F;
            float var22 = Math.max(var18 * 0.78F, var17 * 0.34F);
            int var23 = ColorUtils.lerpRgbaVector(
               ColorUtils.lerpRgbaVector(this.э(ThemeColorRole.BACKGROUND), this.э(ThemeColorRole.DEACTIVE_STATE), 0.46F),
               this.э(ThemeColorRole.SELECTED),
               var22
            );
            float var24 = this.O(ThemeColorRole.BACKGROUND, ThemeColorRole.DEACTIVE_STATE, 0.46F);
            var24 += (this.O(ThemeColorRole.SELECTED) - var24) * var22;
            int var25 = ColorUtils.withOpacity(var23, var24 * (0.31F + var22 * 0.17F) * var13);
            float var26 = GuiRenderContext.getOpacity();
            GuiRenderContext.setOpacity(var26 * var13);
            if (var17 > 0.01F || var18 > 0.01F) {
               GuiRenderContext.drawShadow(
                  var19, var14, var20, 54.0F, 10.0F, var18 > var17 ? this.ж(ThemeColorRole.MAIN, var18 * 0.16F) : this.ж(ThemeColorRole.SHADOW, var17 * 0.2F)
               );
            }

            GuiRenderContext.drawRoundedRect(var19, var14, var20, 54.0F, 9.0F, var25);
            float var27 = 32.0F + var17 * 2.0F;
            this.O(var12.stack(), var19 + 10.0F, var14 + (54.0F - var27) * 0.5F, var27);
            GuiRenderContext.drawText(
               SdfFonts.medium(),
               this.ж(Localization.translate(var12.name()), var20 - 120.0F, 11),
               var19 + 52.0F,
               var14 + 10.0F,
               11,
               this.ж(ThemeColorRole.TEXT, var13 * 0.94F)
            );
            if (var12 == this.field_41d__FunTimeModule_UkASiwxO3Na6DwWx_1ynqpv7) {
               float var28 = var19 + 52.0F;
               float var29 = var14 + 27.0F;
               float var30 = var20 - (var12.vanillaItem() != null ? 144.0F : 84.0F);
               GuiRenderContext.drawRoundedRect(var28, var29, var30, 20.0F, 5.0F, this.method_4f__int(0.62F, 0.62F));
               String var31 = System.currentTimeMillis() % 900L < 450L ? ЩБХ : "";
               GuiRenderContext.drawText(
                  SdfFonts.medium(), Localization.translate(ЩБ1) + this.ао + var31, var28 + 7.0F, var29 + 5.0F, 9, this.ж(ThemeColorRole.TEXT, 0.96F)
               );
            } else {
               boolean var33 = var12.price() <= 1L;
               String var34 = var33 ? Localization.translate(ЩБу) : var4.е(var12.price());
               int var35 = var33 ? this.э(ThemeColorRole.SUR_TEXT) : this.э(ThemeColorRole.MAIN);
               GuiRenderContext.drawText(
                  SdfFonts.medium(),
                  var34,
                  var19 + 52.0F,
                  var14 + 31.0F,
                  9,
                  ColorUtils.withOpacity(var35, this.O(var33 ? ThemeColorRole.SUR_TEXT : ThemeColorRole.MAIN) * var13 * (var33 ? this.OШ() : 1.0F))
               );
            }

            GuiRenderContext.drawText(
               SdfFonts.medium(), ЩБш, var19 + var20 - 20.0F, var14 + 18.0F, 13, this.ж(ThemeColorRole.SUR_TEXT, var13 * (0.55F + var17 * 0.45F))
            );
            if (var12.vanillaItem() != null) {
               this.O("Чары: " + var12.enchantments().getLevels().size(), var19 + var20 - 76.0F, var14 + 31.0F, 68.0F, 18.0F, var2, var3);
            }

            GuiRenderContext.setOpacity(var26);
            if (var16) {
               var9 = var12;
            }
         }
      }

      GuiRenderContext.popScissor();
      this.必(this.OЭ() + this.Oе() - 5.0F, this.с1, this.Н(var1.size()), this.O8());
      return var9;
   }

   private static record EnchantmentEntry(String id, String name) {
   }
}
