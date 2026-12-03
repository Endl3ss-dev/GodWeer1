package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.textures.FilterMode;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector4f;
import org.joml.Vector4i;

public final class BotManagerPanel {
   private static final String ЕЩЩ = new String("*");
   private static final String ЕЩа = new String("profile");
   private static final int field_417_42d__int = -40333;
   private static final int field_417_419__int = 0;
   private static final String ЕЩф = new String("\ue12a");
   private final BotPlayerPreviewRenderer playerPreviews = new BotPlayerPreviewRenderer();
   private static final String ЕЩщ = new String("Боты");
   private final List<BotManagerPanel.ClickRegion> Ю = new ArrayList<>();
   private final Map<String, TimedAnimation> field_44a__Map_i9eozg = new HashMap<>();
   private final TimedAnimation я = new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation field_35 = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final BotManagerPanel.EditorState field_417__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj = new BotManagerPanel.EditorState(16);
   private final BotManagerPanel.EditorState field_41d__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj = new BotManagerPanel.EditorState(255);
   private final BotManagerPanel.EditorState Щ = new BotManagerPanel.EditorState(256);
   private final BotManagerPanel.EditorState а = new BotManagerPanel.EditorState(512);
   private final BotManagerPanel.EditorState с = new BotManagerPanel.EditorState(255);
   private final BotManagerPanel.EditorState х = new BotManagerPanel.EditorState(5);
   private final BotManagerPanel.EditorState 必 = new BotManagerPanel.EditorState(255);
   private final BotManagerPanel.EditorState П = new BotManagerPanel.EditorState(255);
   private BotProxySettings.Type type = BotProxySettings.Type.SOCKS5;
   private final BotManagerPanel.EditorState ф = new BotManagerPanel.EditorState(32);
   private final BotManagerPanel.EditorState field_43b__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj = new BotManagerPanel.EditorState(100);
   private final BotManagerPanel.EditorState field_414__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj = new BotManagerPanel.EditorState(3);
   private final BotManagerPanel.EditorState Ш = new BotManagerPanel.EditorState(3);
   private final BotManagerPanel.EditorState Р = new BotManagerPanel.EditorState(512);
   private final BotManagerPanel.EditorState з = new BotManagerPanel.EditorState(512);
   private boolean field_415_419__boolean;
   private String ЕА = ЕЩЩ;
   private String Ег = ЕЩа;
   private String ЕЖ = "";
   private int field_417_424__int;
   private float ЗР;
   private BackgroundClientOptions backgroundClientOptions;
   private List<String> field_44a__List_1wvunsu = List.of();
   private List<BotManagerPanel.RichText> Л = List.of();
   private float Зз;
   private BotManagerPanel.EditorState р;
   private String ЕЭ = "";
   private String field_415_419__String_10kvj7p = "";
   private String field_415_424__String_10kvj7p = "";
   private String field_415_42e__String_10kvj7p = "";
   private String Еъ = "";
   private String ЕЛ = "";
   private boolean field_415_424__boolean;
   private boolean field_415_42e__boolean;
   private float Зр;
   private float ЗГ;
   private float Зт;
   private float ЗА;
   private float Зг;
   private float ЗЖ;
   private float field_417_42d__float;
   private float field_417_419__float;
   private float field_417_424__float;
   private float ЗЮ;
   private float Зъ;
   private float ЗЛ;
   private float ЗO;
   private float ЗТ;
   private float ЗЧ;
   private float Зв;
   private float Зж;
   private long ЕН;
   private long ЕЩ;
   private static final float ЕЩЗ = 12.0F;
   private static final float ЕЩН = 10.0F;
   private static final String ЕЩl = new String("Подключение и управление");
   private static final String ЕЩй = new String(" в сети / ");
   private static final float ЕЩс = 255.0F;
   private static final float ЕЩх = 13.0F;
   private static final float ЕЩ必 = 15.0F;
   private static final float ЕЩП = 10.0F;
   private static final String ЕЩЯ = new String("return");
   private static final float ЕЩл = 0.15625F;
   private static final float ЕЩД = 0.5F;
   private static final float ЕЩШ = 8.0F;
   private static final float ЕЩР = 12.0F;
   private static final float ЕЩз = 14.0F;
   private static final float ЕЩр = 0.45F;
   private static final long ЕЩГ = 4500L;
   private static final long ЕЩт = 200L;
   private static final float ЕЩА = 16.0F;
   private static final float ЕЩг = 76.0F;
   private static final float ЕЩЖ = 32.0F;
   private static final float ЕЩЭ = 90.0F;
   private static final float ЕЩЙ = 0.46F;
   private static final float ЕЩФ = 280.0F;
   private static final float ЕЩЮ = 360.0F;
   private static final float ЕЩъ = 76.0F;
   private static final float ЕЩЛ = 126.0F;
   private static final float ЕЩO = 12.0F;
   private static final float ЕЩТ = 12.0F;
   private static final float ЕЩЧ = 6.0F;
   private static final float ЕЩв = 6.0F;
   private static final float ЕЩж = 18.0F;
   private static final String ЕЩЦ = new String("К себе");
   private static final float ЕЩ7 = 40.0F;
   private static final String ЕЩ6 = new String("settings");
   private static final float ЕЩо = 40.0F;
   private static final float ЕЩЪ = 19.0F;
   private static final String ЕЩ8 = new String("Настройки");
   private static final String ЕЩи = new String("add");
   private static final String ЕЩе = new String("+ Добавить");
   private static final float ЕЩ4 = 270.0F;
   private static final float ЕЩя = 70.0F;
   private static final float ЕЩ5 = 30.0F;
   private static final float ЕЩэ = 204.0F;
   private static final float ЕЩ2 = 8.0F;
   private static final String ЕЩ西 = new String("*");
   private static final String ЕЩК = new String("Сообщение получат все боты в сети");
   private static final float ЕЩю = 192.0F;
   private static final float ЕЩм = 90.0F;
   private static final float ЕЩь = 30.0F;
   private static final String ЕЩ弟 = new String("Enter — отправить выбранному боту");
   private static final String ЕЩВ = new String("ПРОФИЛИ");
   private static final float ЕЩМ = 94.0F;
   private static final float ЕЩч = 94.0F;
   private static final float ЕЩп = 30.0F;
   private static final float ЕЩЫ = 0.55F;
   private static final float ЕЩ诶 = 0.45F;
   private static final float ЕЩБ = 10.0F;
   private static final String ЕаШ = new String("Предпросмотр в мире");
   private static final String Еат = new String("Добавлен ");
   private static final String ЕаА = new String("Дата неизвестна");
   private static final float ЕЩО = 10.0F;
   private static final String ЕаЭ = new String("—");
   private static final float ЕЩЬ = 12.0F;
   private static final float ЕЩУ = 11.0F;
   private static final float ЕЩб = 23.0F;
   private static final float ЕЩС = 11.0F;
   private static final float ЕЩд = 34.0F;
   private static final float ЕЩИ = 80.0F;
   private static final float ЕЩ9 = 290.0F;
   private static final float ЕЩк = 8.0F;
   private static final float ЕЩ3 = 20.0F;
   private static final float ЕЩ衣 = 194.0F;
   private static final float ЕЩХ = 4.0F;
   private static final float ЕЩ1 = 8.0F;
   private static final float ЕЩн = 10.0F;
   private static final float ЕЩ_ = 0.45F;
   private static final float ЕЩ0 = 10.0F;
   private static final float ЕЩу = 0.25F;
   private static final float ЕЩI = 0.3F;
   private static final float ЕЩы = 10.0F;
   private static final float ЕЩш = 0.75F;
   private static final float ЕЩц = 0.5F;
   private static final float ЕаЕ = 0.5F;
   private static final double ЕаЗ = 500.0;
   private static final float ЕаН = 13.0F;
   private static final float ЕаЩ = 8.0F;
   private static final float Еаа = 5.0F;
   private static final float Еас = 5.0F;
   private static final float Еах = 2.5F;
   private static final float Еа必 = 12.0F;
   private static final float ЕаП = 8.0F;
   private static final float Еаф = 9.0F;
   private static final float Еал = 16.0F;
   private static final float ЕаД = 113.0F;
   private static final String ЕаЙ = new String("—");
   private static final float ЕаР = 16.0F;
   private static final float Еаз = 61.0F;
   private static final float Еар = 16.0F;
   private static final float ЕаГ = 128.0F;
   private static final String Еаl = new String("Пока нет ботов");
   private static final String Еао = new String("Ничего не найдено");
   private static final float Еаг = 12.0F;
   private static final float ЕаЖ = 147.0F;
   private static final String Еа4 = new String("edit");
   private static final String Еая = new String("Изменить");
   private static final float ЕаФ = 13.0F;
   private static final float ЕаЮ = 170.0F;
   private static final int Еаъ = -40333;
   private static final float ЕаЛ = 13.0F;
   private static final float ЕаO = 16.0F;
   private static final float ЕаТ = 170.0F;
   private static final int ЕаЧ = -2711448;
   private static final float Еав = 30.0F;
   private static final float Еаж = 28.0F;
   private static final float Еащ = 30.0F;
   private static final float Еа7 = 0.6F;
   private static final String Еа6 = new String("delete");
   private static final String Еа8 = new String("Удалить");
   private static final float ЕаЪ = 72.0F;
   private static final float Еай = 24.0F;
   private static final float ЕаЯ = 4.0F;
   private static final float ЕаЦ = 28.0F;
   private static final String Еаи = new String("%.1f");
   private static final String Еа诶 = new String("Твоя команда ботов");
   private static final float Еа5 = 10.0F;
   private static final float Еаэ = 34.0F;
   private static final float Еа2 = 24.0F;
   private static final String ЕаБ = new String("Добавь ник и адрес сервера");
   private static final String Еа西 = new String("Профили сохранятся между запусками");
   private static final float Еаю = 18.0F;
   private static final float Еам = 34.0F;
   private static final float Еаь = 24.0F;
   private static final String ЕаК = new String("empty:add");
   private static final float Еае = 11.0F;
   private static final float ЕаМ = 11.0F;
   private static final float Еач = 0.4F;
   private static final float Еап = 16.0F;
   private static final float ЕаЫ = 0.45F;
   private static final String Еа弟 = new String("+ Добавить бота");
   private static final String ЕаИ = new String("Ты играешь");
   private static final String Еа9 = new String("В фоне");
   private static final String Еак = new String("Загрузка");
   private static final String Еа3 = new String("Выключен");
   private static final float ЕаО = 144.0F;
   private static final float ЕаВ = 51.0F;
   private static final float ЕаЬ = 144.0F;
   private static final float ЕаУ = 30.0F;
   private static final float Еаб = 116.0F;
   private static final float ЕаС = 12.0F;
   private static final float Еад = 11.0F;
   private static final String Еац = new String("connectionInfo");
   private static final String ЕсЕ = new String("Сведения");
   private static final String Есс = new String("Подключаемся к серверу");
   private static final String Есх = new String("Готов к подключению");
   private static final float Еа衣 = 16.0F;
   private static final float ЕаХ = 12.0F;
   private static final float Еа1 = 11.0F;
   private static final float Еан = 20.0F;
   private static final float Еа_ = 6.0F;
   private static final float Еа0 = 4.0F;
   private static final float Еау = 14.0F;
   private static final float ЕаI = 103.0F;
   private static final float Еаы = 12.0F;
   private static final float Еаш = 35.0F;
   private static final String Ес必 = new String("Запусти бота, чтобы увидеть его мир");
   private static final String ЕсП = new String("Ник и адрес уже сохранены");
   private static final float ЕсЗ = 86.0F;
   private static final float ЕсН = 32.0F;
   private static final float ЕсЩ = 74.0F;
   private static final float Еса = 20.0F;
   private static final String Есл = new String("start");
   private static final String ЕсД = new String("Подключение…");
   private static final String ЕсШ = new String("Запустить");
   private static final String ЕсГ = new String("cancel");
   private static final float Есф = 32.0F;
   private static final String Ест = new String("Отключить");
   private static final String Есщ = new String("Еда");
   private static final String Есl = new String("Броня");
   private static final float ЕсР = 12.0F;
   private static final float Есз = 42.0F;
   private static final float Еср = 28.0F;
   private static final String ЕсЪ = new String("Действие");
   private static final String Есй = new String("Управление");
   private static final float ЕсА = 20.0F;
   private static final float Есг = 42.0F;
   private static final float ЕсЖ = 28.0F;
   private static final float ЕсЭ = 87.0F;
   private static final float ЕсЙ = 12.0F;
   private static final float ЕсФ = 49.0F;
   private static final float ЕсЮ = 75.0F;
   private static final float Есъ = 55.0F;
   private static final float ЕсЛ = 4.0F;
   private static final float ЕсO = 75.0F;
   private static final float ЕсТ = 55.0F;
   private static final float ЕсЧ = 4.0F;
   private static final float Есв = 36.0F;
   private static final float Есж = 3.0F;
   private static final String Есм = new String("ИНВЕНТАРЬ");
   private static final float Ес7 = 12.0F;
   private static final String ЕсБ = new String("play");
   private static final float Есо = 18.0F;
   private static final String Ес西 = new String("Вернуться к себе");
   private static final String ЕсК = new String("Играть за бота");
   private static final float ЕсЯ = 24.0F;
   private static final float ЕсЦ = 126.0F;
   private static final float Ес4 = 34.0F;
   private static final float Еся = 48.0F;
   private static final float Ес5 = 9.0F;
   private static final float Есэ = 214.0F;
   private static final float Ес2 = 4.0F;
   private static final float Ес6 = 18.0F;
   private static final float Ес8 = 9.0F;
   private static final float Есю = 24.0F;
   private static final String ЕсВ = new String("disconnect");
   private static final float Есь = 108.0F;
   private static final float Еси = 85.0F;
   private static final float Есе = 102.0F;
   private static final float ЕсМ = 15.0F;
   private static final float Есч = 3.0F;
   private static final float Есп = 3.0F;
   private static final float ЕсЫ = 67.0F;
   private static final float Ес诶 = 32.0F;
   private static final String ЕсЬ = new String("Отключить");
   private static final String Еск = new String("За мной");
   private static final String Ес3 = new String("Ко мне");
   private static final float Ес弟 = 12.0F;
   private static final float ЕсО = 27.0F;
   private static final String Ес衣 = new String("Стоп");
   private static final String ЕсХ = new String("Baritone");
   private static final float ЕсУ = 20.0F;
   private static final float Есб = 27.0F;
   private static final float ЕсС = 36.0F;
   private static final float Есд = 3.0F;
   private static final float ЕсИ = 42.0F;
   private static final float Ес9 = 4.0F;
   private static final String Ес1 = new String("follow");
   private static final String Есн = new String("come");
   private static final String Ес_ = new String("stop");
   private static final String Ес0 = new String("baritone");
   private static final String ЕхЪ = new String("Сообщение или /команда…");
   private static final String Ехй = new String("recipients");
   private static final String ЕхЯ = new String("*");
   private static final String ЕхЦ = new String("Всем ботам");
   private static final float Есу = 12.0F;
   private static final float ЕсI = 6.0F;
   private static final float Есы = 33.0F;
   private static final float Есш = 23.0F;
   private static final float Есц = 72.0F;
   private static final float ЕхЕ = 180.0F;
   private static final float ЕхЗ = 16.0F;
   private static final float ЕхН = 11.0F;
   private static final float ЕхЩ = 32.0F;
   private static final float Еха = 0.8F;
   private static final float Ехс = 8.0F;
   private static final float Ехх = 14.0F;
   private static final float Ех必 = 24.0F;
   private static final float ЕхП = 28.0F;
   private static final float Ехф = 69.0F;
   private static final float Ехл = 28.0F;
   private static final float ЕхД = 93.0F;
   private static final float ЕхШ = 28.0F;
   private static final float ЕхР = 113.0F;
   private static final float Ехз = 10.0F;
   private static final float Ехр = 111.0F;
   private static final float ЕхГ = 20.0F;
   private static final float Ехт = 18.0F;
   private static final float ЕхА = 69.0F;
   private static final float Ехг = 31.0F;
   private static final float ЕхЖ = 6.0F;
   private static final float ЕхЭ = 8.0F;
   private static final float ЕхЙ = 73.0F;
   private static final float ЕхФ = 16.0F;
   private static final float ЕхЮ = 8.0F;
   private static final float Ехъ = 83.0F;
   private static final float ЕхЛ = 4.0F;
   private static final float ЕхO = 0.5F;
   private static final float ЕхТ = 5.0F;
   private static final float ЕхЧ = 16.0F;
   private static final float Ехв = 16.0F;
   private static final float Ехж = 16.0F;
   private static final float Ехщ = 11.0F;
   private static final float Ех7 = 40.0F;
   private static final float Ехl = 166.0F;
   private static final float Ехо = 27.0F;
   private static final String Ех4 = new String("Группе");
   private static final String Ехя = new String("Выбранному");
   private static final String Ех6 = new String("send");
   private static final String Ех8 = new String("→");
   private static final String Ехи = new String("Сначала запусти бота и дождись входа на сервер");
   private static final String Ехе = new String("Отправлено ботам: ");
   private static final float Ех5 = 158.0F;
   private static final float Ехэ = 99.0F;
   private static final float Ех2 = 27.0F;
   private static final String ЕхМ = new String("Отправлено от ");
   private static final String Ехч = new String("1080");
   private static final float Ехю = 51.0F;
   private static final float Ехм = 51.0F;
   private static final float Ехь = 27.0F;
   private static final String Ехп = new String("*");
   private static final String ЕхЫ = new String("profile");
   private static final String ЕхИ = new String("settings");
   private static final String Ех9 = new String("history");
   private static final String Ехк = new String("captcha");
   private static final String Ех3 = new String("proxies");
   private static final float Ех诶 = 15.0F;
   private static final float ЕхБ = 20.0F;
   private static final double Ех西 = 255.0;
   private static final float ЕхК = 430.0F;
   private static final float Ех弟 = 32.0F;
   private static final float ЕхО = 360.0F;
   private static final float ЕхВ = 24.0F;
   private static final float ЕхЬ = 10.0F;
   private static final float ЕхУ = 10.0F;
   private static final float Ехб = 16.0F;
   private static final float ЕхС = 15.0F;
   private static final float Ехд = 22.0F;
   private static final String Ех衣 = new String("info");
   private static final String ЕхХ = new String("baritone");
   private static final String Ех1 = new String("Настройки всех ботов");
   private static final String Ехн = new String("Очередь капч");
   private static final String Ех_ = new String("Импорт прокси");
   private static final String Ех0 = new String("Добавить бота");
   private static final String Еху = new String("Профиль бота");
   private static final String Ехц = new String("profile");
   private static final String Е必Е = new String("settings");
   private static final String Е必З = new String("history");
   private static final String Е必Н = new String("captcha");
   private static final float ЕхI = 65.0F;
   private static final float Ехы = 49.0F;
   private static final float Ехш = 17.0F;
   private static final String Е必Щ = new String("proxies");
   private static final String Е必а = new String("info");
   private static final String Е必с = new String("baritone");
   private static final String Е必ф = new String("dismiss");
   private static final String Е必л = new String("Закрыть");
   private static final String Е必р = new String("profile");
   private static final String Е必Г = new String("save");
   private static final float Е必х = 32.0F;
   private static final float Е必必 = 16.0F;
   private static final float Е必П = 58.0F;
   private static final String Е必т = new String("Сохранить");
   private static final String Е必Й = new String("settings");
   private static final float Е必Д = 16.0F;
   private static final float Е必Ш = 38.0F;
   private static final float Е必Р = 88.0F;
   private static final float Е必з = 25.0F;
   private static final String Е必Ф = new String("save");
   private static final String Е必Ю = new String("Сохранить");
   private static final String Е必Ч = new String("history");
   private static final float Е必А = 124.0F;
   private static final float Е必г = 38.0F;
   private static final float Е必Ж = 108.0F;
   private static final float Е必Э = 25.0F;
   private static final String Е必в = new String("clearChat");
   private static final String Е必ж = new String("Очистить историю");
   private static final String Е必Ц = new String("Запустить");
   private static final float Е必ъ = 124.0F;
   private static final float Е必Л = 38.0F;
   private static final float Е必O = 108.0F;
   private static final float Е必Т = 25.0F;
   private static final String Е必4 = new String("Отключить");
   private static final String Е必я = new String("Прокси");
   private static final String Е必5 = new String("Чат");
   private static final float Е必щ = 146.0F;
   private static final float Е必7 = 38.0F;
   private static final float Е必l = 130.0F;
   private static final float Е必о = 25.0F;
   private static final float Е必Ъ = 41.0F;
   private static final float Е必й = 24.0F;
   private static final float Е必Я = 5.0F;
   private static final String Е必6 = new String("history");
   private static final String Е必ю = new String("settings");
   private static final String Е必м = new String("proxies");
   private static final String Е必ь = new String("baritone");
   private static final float Е必э = 6.0F;
   private static final float Е必2 = 25.0F;
   private static final String Е必Б = new String("Подключение");
   private static final float Е必8 = -1.0F;
   private static final String Е必西 = new String("Авторизация");
   private static final String Е必К = new String("Прокси");
   private static final String Е必弟 = new String("Ник");
   private static final float Е必и = 44.0F;
   private static final float Е必е = 16.0F;
   private static final float Е必М = 6.0F;
   private static final float Е必ч = 50.0F;
   private static final float Е必п = 24.0F;
   private static final float Е必Ы = 17.0F;
   private static final float Е必诶 = 27.0F;
   private static final String Е必О = new String("DimasikBot");
   private static final String Е必б = new String("Адрес сервера");
   private static final String Е必С = new String("example.org:25565");
   private static final String Е必к = new String("current");
   private static final String Е必3 = new String("Текущий сервер");
   private static final float Е必В = 16.0F;
   private static final float Е必Ь = 92.0F;
   private static final float Е必У = 32.0F;
   private static final String Е必_ = new String("Версия берётся из ViaFabricPlus при запуске");
   private static final String Е必I = new String("Группа (необязательно)");
   private static final float Е必д = 16.0F;
   private static final float Е必И = 151.0F;
   private static final float Е必9 = 32.0F;
   private static final String Е必ы = new String("Например, survival");
   private static final String ЕПЗ = new String("Пароль /login и /register");
   private static final float Е必衣 = 16.0F;
   private static final float Е必Х = 211.0F;
   private static final float Е必1 = 134.0F;
   private static final float Е必н = 24.0F;
   private static final String ЕПН = new String("Пароль бота");
   private static final float Е必0 = 16.0F;
   private static final float Е必у = 253.0F;
   private static final String ЕПх = new String("autoLogin");
   private static final String ЕП必 = new String("Автоавторизация: ");
   private static final float Е必ш = 16.0F;
   private static final float Е必ц = 92.0F;
   private static final float ЕПЕ = 32.0F;
   private static final String ЕПП = new String("Вкл");
   private static final String ЕПф = new String("Выкл");
   private static final float ЕПЩ = 16.0F;
   private static final float ЕПа = 151.0F;
   private static final float ЕПс = 32.0F;
   private static final String ЕПз = new String("Команды отправляются только по запросу сервера");
   private static final String ЕПт = new String("proxyType");
   private static final String ЕПЙ = new String("Пустой хост — без прокси");
   private static final String ЕПъ = new String("Хост");
   private static final float ЕПл = 16.0F;
   private static final float ЕПД = 211.0F;
   private static final float ЕПШ = 32.0F;
   private static final float ЕПР = 25.0F;
   private static final String ЕПЛ = new String("127.0.0.1");
   private static final float ЕПр = 16.0F;
   private static final float ЕПГ = 252.0F;
   private static final String ЕПв = new String("Порт");
   private static final float ЕПА = 16.0F;
   private static final float ЕПг = 91.0F;
   private static final float ЕПЖ = 86.0F;
   private static final float ЕПЭ = 24.0F;
   private static final String ЕПж = new String("1080");
   private static final float ЕПФ = 112.0F;
   private static final float ЕПЮ = 97.0F;
   private static final String ЕПЪ = new String("Логин (необязательно)");
   private static final String ЕПй = new String("Логин");
   private static final float ЕПO = 16.0F;
   private static final float ЕПТ = 129.0F;
   private static final float ЕПЧ = 113.0F;
   private static final String ЕП4 = new String("Пароль");
   private static final String ЕПя = new String("Пароль");
   private static final float ЕПщ = 89.0F;
   private static final float ЕП7 = 129.0F;
   private static final float ЕПl = 73.0F;
   private static final float ЕПо = 40.0F;
   private static final String ЕП2 = new String("Капча открывается с прокси именно этого бота");
   private static final String ЕПю = new String("  ✓");
   private static final float ЕПЯ = 16.0F;
   private static final float ЕПЦ = 192.0F;
   private static final String ЕПм = new String("  —");
   private static final String ЕПи = new String("Отображение");
   private static final float ЕП5 = 24.0F;
   private static final float ЕПэ = 192.0F;
   private static final String ЕПе = new String("Подключение");
   private static final float ЕП6 = 16.0F;
   private static final float ЕП8 = 261.0F;
   private static final String ЕПМ = new String("Авторизация");
   private static final String ЕПч = new String("Скрыть TAB");
   private static final float ЕПь = 22.0F;
   private static final String ЕПп = new String("Скрыть bossbar");
   private static final String ЕПЫ = new String("Скрыть scoreboard");
   private static final String ЕП诶 = new String("Скрыть чат ботов");
   private static final String ЕП弟 = new String("autoReconnect");
   private static final String ЕПО = new String("Автопереподключение");
   private static final String ЕПб = new String("precheck");
   private static final String ЕПС = new String("Проверять прокси перед входом");
   private static final float ЕПБ = 16.0F;
   private static final float ЕП西 = 100.0F;
   private static final float ЕПК = 32.0F;
   private static final String ЕП3 = new String("Задержка, секунды (1–300)");
   private static final String ЕП衣 = new String("5");
   private static final float ЕПВ = 16.0F;
   private static final float ЕПЬ = 94.0F;
   private static final float ЕПУ = 32.0F;
   private static final String ЕПн = new String("Попытки (1–100)");
   private static final String ЕП_ = new String("5");
   private static final float ЕПд = 16.0F;
   private static final float ЕПИ = 125.0F;
   private static final float ЕП9 = 32.0F;
   private static final float ЕПк = 40.0F;
   private static final String ЕПI = new String("Ручное отключение отменяет повторные подключения");
   private static final String ЕПц = new String("Фразы для /login, через ;");
   private static final float ЕПХ = 16.0F;
   private static final float ЕП1 = 167.0F;
   private static final String ЕфЕ = new String("/login;введите пароль");
   private static final String Ефа = new String("Фразы для /register, через ;");
   private static final float ЕП0 = 24.0F;
   private static final float ЕПу = 167.0F;
   private static final String Ефс = new String("/register;зарегистрируй");
   private static final float ЕПы = 16.0F;
   private static final float ЕПш = 237.0F;
   private static final String Ефф = new String("Пароль и включение — в профиле каждого бота");
   private static final String ЕфШ = new String("Пауза между командами: 5 с, до 5 запросов за вход");
   private static final float ЕфЗ = 16.0F;
   private static final float ЕфН = 94.0F;
   private static final float ЕфЩ = 32.0F;
   private static final String Ефр = new String("Задержка: 1–300 с, попытки: 1–100");
   private static final String ЕфГ = new String("Настройки ботов сохранены");
   private static final float Ефх = 16.0F;
   private static final float Еф必 = 161.0F;
   private static final float ЕфП = 32.0F;
   private static final String Ефт = new String("\\R");
   private static final float Ефл = 16.0F;
   private static final float ЕфД = 234.0F;
   private static final String ЕфЖ = new String("История сохраняется, даже если чат бота скрыт");
   private static final float ЕфР = 16.0F;
   private static final float Ефз = 254.0F;
   private static final String Ефэ = new String("Сообщение / команда…");
   private static final String Еф2 = new String("historySend");
   private static final String Еф6 = new String("→");
   private static final float ЕфА = 32.0F;
   private static final float Ефг = 145.0F;
   private static final String Ефи = new String("Сначала дождись входа бота");
   private static final float ЕфЭ = 16.0F;
   private static final float ЕфЙ = 52.0F;
   private static final float ЕфФ = 16.0F;
   private static final float ЕфЮ = 76.0F;
   private static final float Ефъ = 32.0F;
   private static final float ЕфЛ = 76.0F;
   private static final float ЕфO = 18.0F;
   private static final float ЕфТ = 76.0F;
   private static final float ЕфЧ = 76.0F;
   private static final float Ефв = 32.0F;
   private static final float Ефж = 16.0F;
   private static final float Ефщ = 16.0F;
   private static final float Еф7 = 32.0F;
   private static final float Ефl = 18.0F;
   private static final float Ефо = 16.0F;
   private static final float ЕфЪ = 76.0F;
   private static final float Ефй = 18.0F;
   private static final float ЕфЯ = 76.0F;
   private static final float ЕфЦ = 16.0F;
   private static final float Еф4 = 65.0F;
   private static final float Ефя = 92.0F;
   private static final float Еф5 = 24.0F;
   private static final String ЕфМ = new String("Реши капчу в браузере, затем нажми «Следующая»");
   private static final String ЕфЬ = new String("В браузере: ");
   private static final String ЕфУ = new String("Ожидает: ");
   private static final float Еф8 = 68.0F;
   private static final float Ефю = 65.0F;
   private static final float Ефм = 52.0F;
   private static final float Ефь = 24.0F;
   private static final String ЕфС = new String("Нет ожидающих капч");
   private static final float Ефе = -1.0F;
   private static final String Ефк = new String("captchaRetry");
   private static final float Ефч = 16.0F;
   private static final float Ефп = 54.0F;
   private static final float ЕфЫ = 152.0F;
   private static final float Еф诶 = 16.0F;
   private static final float ЕфБ = 83.0F;
   private static final float Еф西 = 32.0F;
   private static final float ЕфК = 83.0F;
   private static final float Еф弟 = 25.0F;
   private static final float ЕфО = 83.0F;
   private static final float ЕфВ = 83.0F;
   private static final String Еф3 = new String("Открыть повторно");
   private static final String Ефн = new String("captchaNext");
   private static final float Ефб = 16.0F;
   private static final String Еф_ = new String("Решено / следующая");
   private static final float Ефд = 16.0F;
   private static final float ЕфИ = 86.0F;
   private static final float Еф9 = 40.0F;
   private static final String Ефы = new String("Скопируй список прокси, затем открой это окно");
   private static final String ЕлЕ = new String("socks5://user:password@host:port");
   private static final float Еф衣 = 16.0F;
   private static final float ЕфХ = 65.0F;
   private static final float Еф1 = 24.0F;
   private static final String ЕлЩ = new String("http://user:password@host:port");
   private static final String Елх = new String("host:port:user:password  /  host:port");
   private static final float Еф0 = 24.0F;
   private static final float Ефу = 65.0F;
   private static final float ЕфI = 24.0F;
   private static final String Елф = new String("Распределение: ");
   private static final float Ефш = 16.0F;
   private static final float Ефц = 57.0F;
   private static final String Елл = new String("*");
   private static final float ЕлЗ = 16.0F;
   private static final float ЕлН = 82.0F;
   private static final String ЕлД = new String("Все боты");
   private static final float Ела = 16.0F;
   private static final float Елс = 102.0F;
   private static final String Елз = new String("Прокси в буфере: ");
   private static final float Ел必 = 16.0F;
   private static final float ЕлП = 122.0F;
   private static final String Елт = new String("refreshProxyClipboard");
   private static final String ЕлА = new String("Обновить из буфера");
   private static final String ЕлФ = new String("assignProxyClipboard");
   private static final float ЕлШ = 16.0F;
   private static final float ЕлР = 157.0F;
   private static final String ЕлЮ = new String("Распределить");
   private static final float Елр = 16.0F;
   private static final float ЕлГ = 179.0F;
   private static final String Елв = new String("Нужен один прокси на каждого отключённого бота");
   private static final String Ел7 = new String("Без группы");
   private static final float Елг = 16.0F;
   private static final float ЕлЖ = 213.0F;
   private static final float ЕлЭ = 40.0F;
   private static final float ЕлЙ = 25.0F;
   private static final String Елl = new String("Из ViaFabricPlus при запуске");
   private static final String Ело = new String("Выключен");
   private static final float Елъ = 24.0F;
   private static final float ЕлЛ = 40.0F;
   private static final float ЕлO = 213.0F;
   private static final float ЕлТ = 40.0F;
   private static final float ЕлЧ = 25.0F;
   private static final String ЕлЪ = new String("Нет данных");
   private static final float Елж = 16.0F;
   private static final float Елщ = 257.0F;
   private static final String Елэ = new String("checkProxy");
   private static final String Ел2 = new String("Проверить прокси");
   private static final String Ель = new String("Встроенный Baritone недоступен");
   private static final String Елч = new String("Команда Baritone");
   private static final float Елй = 57.0F;
   private static final float ЕлЯ = 32.0F;
   private static final float ЕлЦ = 16.0F;
   private static final float Ел4 = 16.0F;
   private static final float Еля = 32.0F;
   private static final float Ел5 = 22.0F;
   private static final String Елп = new String("mine diamond_ore");
   private static final String Ел西 = new String("mine diamond_ore");
   private static final float Ел6 = 16.0F;
   private static final float Ел8 = 267.0F;
   private static final float Елю = 32.0F;
   private static final float Елм = 25.0F;
   private static final String ЕлО = new String("goto 100 64 100 / follow player Ник");
   private static final float Ели = 32.0F;
   private static final float Еле = 16.0F;
   private static final float ЕлМ = 58.0F;
   private static final String ЕлУ = new String("Команда выполняется выбранным ботом");
   private static final String ЕлИ = new String("baritoneRun");
   private static final float ЕлЫ = 16.0F;
   private static final float Ел诶 = 87.0F;
   private static final float ЕлБ = 32.0F;
   private static final String Ел9 = new String("Выполнить");
   private static final float ЕлК = 16.0F;
   private static final float Ел弟 = 150.0F;
   private static final String ЕлХ = new String("baritoneStop");
   private static final float ЕлВ = 16.0F;
   private static final float ЕлЬ = 174.0F;
   private static final String Ел1 = new String("Стоп");
   private static final float Елб = 16.0F;
   private static final float ЕлС = 202.0F;
   private static final float Елд = 40.0F;
   private static final String Елу = new String("profile");
   private static final String ЕлI = new String("settings");
   private static final float Елк = 16.0F;
   private static final float Ел3 = 235.0F;
   private static final float Ел衣 = 25.0F;
   private static final String Елы = new String("history");
   private static final String Елш = new String("baritone");
   private static final float Елн = 24.0F;
   private static final float Ел_ = 235.0F;
   private static final float Ел0 = 25.0F;
   private static final String Елц = new String("Порт прокси: 1–65535");
   private static final String ЕДЕ = new String("Профиль сохранён. Нажми «Запустить» для подключения");
   private static final String ЕДЗ = new String("•");
   private static final String ЕДщ = new String("profile");
   private static final String ЕД7 = new String("settings");
   private static final String ЕДl = new String("history");
   private static final String ЕДо = new String("baritone");
   private static final float ЕДН = 6.0F;
   private static final float ЕДЩ = 8.0F;
   private static final float ЕДа = 16.0F;
   private static final float ЕДс = 4.0F;
   private static final float ЕДх = 23.0F;
   private static final float ЕД必 = 8.0F;
   private static final float ЕДП = 5.0F;
   private static final float ЕДф = 10.0F;
   private static final float ЕДл = 8.0F;
   private static final float ЕДД = 14.0F;
   private static final long ЕДШ = 1000L;
   private static final long ЕДР = 550L;
   private static final float ЕДз = 8.0F;
   private static final float ЕДр = 7.0F;
   private static final float ЕДГ = 14.0F;
   private static final float ЕДт = 0.5F;
   private static final float ЕДА = 24.0F;
   private static final float ЕДг = 350.0F;
   private static final float ЕДЖ = 18.0F;
   private static final float ЕДЭ = 12.0F;
   private static final float ЕДЙ = 19.0F;
   private static final float ЕДФ = 30.0F;
   private static final float ЕДЮ = 25.0F;
   private static final float ЕДъ = 6.0F;
   private static final float ЕДЛ = 25.0F;
   private static final float ЕДO = 6.0F;
   private static final float ЕДТ = 9.0F;
   private static final float ЕДЧ = 5.0F;
   private static final float ЕДв = 25.0F;
   private static final float ЕДж = 40.0F;
   private static final String ЕДЪ = new String("stop");
   private static final String ЕДй = new String("captcha");
   private static final String ЕДЯ = new String("history");
   private static final String ЕДЦ = new String("proxies");
   private static final String ЕД4 = new String("stop");
   private static final String ЕДя = new String("start");
   private static final String ЕД5 = new String("*");
   private static final String ЕДэ = new String("baritone");
   private static final String ЕД2 = new String("baritone");
   private static final String ЕД6 = new String("info");
   private static final String ЕД8 = new String("Удалён бот ");
   private static final String ЕДю = new String("settings");
   private static final String ЕДм = new String("*");
   private static final String ЕДи = new String("textures/gui/sprites/hud/heart/full.png");
   private static final String ЕДе = new String("textures/gui/sprites/hud/food_full.png");
   private static final String ЕДМ = new String("dd.MM.yyyy");
   private static final String ЕДч = new String("Europe/Moscow");
   private static final float ЕДь = 12.0F;
   private static final Identifier field_43b__Identifier_1cexznr = Identifier.withDefaultNamespace(ЕДи);
   private static final Identifier field_414__Identifier_1cexznr = Identifier.withDefaultNamespace(ЕДе);
   private static final DateTimeFormatter field_41d__DateTimeFormatter_swfmrw = DateTimeFormatter.ofPattern(ЕДМ).withZone(ZoneId.of(ЕДч));
   private static final EquipmentSlot[] field_417__EquipmentSlot_19zyjypArray1 = new EquipmentSlot[]{
      EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.OFFHAND
   };

   private float 弟(String var1, float var2) {
      TimedAnimation var3 = this.field_44a__Map_i9eozg.computeIfAbsent(var1, var0 -> new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT));
      var3.update(var2);
      return var3.getValue();
   }

   private void е(String var1) {
      this.Ег = var1;
      this.field_417_424__int = 0;
      this.ЗР = var1.equals(Е必6) ? -1.0F : 0.0F;
      this.field_415_424__boolean = true;
      this.Еъ = "";
      this.р = null;
      if (var1.equals(Е必ю)) {
         this.backgroundClientOptions = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().getOptions().copy();
         BackgroundClientOptions var2 = this.backgroundClientOptions;
         this.field_414__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj.Цд(Integer.toString(var2.reconnectDelaySeconds));
         this.Ш.Цд(Integer.toString(var2.reconnectAttempts));
         this.Р.Цд(var2.loginTriggers);
         this.з.Цд(var2.registerTriggers);
      } else if (var1.equals(Е必м)) {
         this.ЕЖ = Minecraft.getInstance().keyboardHandler.getClipboard();
      } else if (var1.equals(Е必ь)) {
         this.р = this.а;
      }

      this.Ю.clear();
   }

   public static void 弟(float var0, float var1, float var2, int var3) {
      GuiRenderContext.drawStyledText(SdfFonts.icons(), ЕЩф, var0 - 0.15625F * var2, var1, var2, var3, 0.0F, 0.5F, 1.0F);
   }

   private void 弟(String var1, float var2, float var3, int var4, int var5) {
      GuiRenderContext.drawText(SdfFonts.medium(), var1, var2, var3, var4, var5);
   }

   private String 弟(String var1, float var2, int var3) {
      String var4 = var1.replace('\n', ' ').replace('\r', ' ');
      if (this.弟(var4, var3) <= var2) {
         return var4;
      } else {
         while (!var4.isEmpty()) {
            var4 = var4.substring(0, var4.offsetByCodePoints(var4.length(), -1));
            if (this.弟(var4 + "…", var3) <= var2) {
               return var4 + "…";
            }
         }

         return "";
      }
   }

   private void 弟(float var1, float var2, float var3, String... var4) {
      float var5 = (var3 - 44.0F) / (float)var4.length;

      for (int var6 = 0; var6 < var4.length; var6++) {
         int var7 = var6;
         this.弟(
            "dialogPage:" + var6,
            Localization.translate(var4[var6]),
            var1 + 16.0F + (float)var6 * (var5 + 6.0F),
            var2 + 50.0F,
            var5,
            24.0F,
            var7 == this.field_417_424__int,
            true,
            () -> {
               this.field_417_424__int = var7;
               this.р = null;
            }
         );
      }
   }

   private List<BotSession> method_420__List_1wvunsu() {
      Set<String> var1 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks()
         .method_412__List_1wvunsu()
         .stream()
         .filter(var1x -> this.ЕА.equals(ЕД5) || var1x.group().equalsIgnoreCase(this.ЕА))
         .map(var0 -> var0.nickname().toLowerCase(Locale.ROOT))
         .collect(Collectors.toSet());
      return this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks()
         .method_433__List_1wvunsu()
         .stream()
         .filter(BotSession::isInPlay)
         .filter(var2 -> this.field_415_42e__boolean ? var1.contains(var2.nickname().toLowerCase(Locale.ROOT)) : var2.nickname().equals(this.ЕЭ))
         .toList();
   }

   private void method_33(float var1, float var2, float var3, float var4) {
      List<BotSessionManager.CaptchaLink> var5 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_42b__List_1wvunsu();
      this.弟(Localization.translate(ЕфМ), var1 + 16.0F, var2 + 54.0F, 10, this.method_44e__int());
      float var6 = var4 - 152.0F;
      this.ЗР = Math.clamp(this.ЗР, 0.0F, Math.max(0.0F, (float)(var5.size() * 30) - var6));
      GuiRenderContext.pushScissor(var1 + 16.0F, var2 + 83.0F, var3 - 32.0F, var6);

      for (int var7 = 0; var7 < var5.size(); var7++) {
         float var8 = var2 + 83.0F + (float)(var7 * 30) - this.ЗР;
         if (!(var8 + 25.0F < var2 + 83.0F) && !(var8 > var2 + 83.0F + var6)) {
            this.弟((var7 == 0 ? ЕфЬ : ЕфУ) + var5.get(var7).nickname(), var1 + 16.0F, var8, 11, var7 == 0 ? this.method_44d__int() : this.method_44e__int());
         }
      }

      if (var5.isEmpty()) {
         this.弟(Localization.translate(ЕфС), var1 + 16.0F, var2 + 86.0F, 11, this.method_44e__int());
      }

      GuiRenderContext.popScissor();
      float var9 = (var3 - 40.0F) / 2.0F;
      this.弟(
         Ефк,
         Localization.translate(Еф3),
         var1 + 16.0F,
         var2 + var4 - 65.0F,
         var9,
         24.0F,
         false,
         !var5.isEmpty(),
         () -> this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().lз()
      );
      this.弟(
         Ефн,
         Localization.translate(Еф_),
         var1 + 24.0F + var9,
         var2 + var4 - 65.0F,
         var9,
         24.0F,
         true,
         !var5.isEmpty(),
         () -> this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().l1()
      );
   }

   private void 弟г() {
      this.Ю.clear();
      if (ClickGuiConfig.getQuality() > 0) {
         GuiRenderContext.drawBlur(this.ЗЮ, this.Зъ, this.ЗЛ, this.ЗO, 15.0F, 20.0F, ColorUtils.packArgb(255, 255, 255, 255.0));
      }

      float var1 = Math.min(430.0F, this.ЗЛ - 32.0F);
      float var2 = Math.min(360.0F, this.ЗO - 24.0F);
      float var3 = this.ЗЮ + (this.ЗЛ - var1) / 2.0F;
      float var4 = this.Зъ + (this.ЗO - var2) / 2.0F;
      GuiRenderContext.drawRoundedRect(var3, var4, var1, var2, 10.0F, this.弟(ThemeColorRole.BACKGROUND));
      GuiRenderContext.drawOutline(var3, var4, var1, var2, 1.0F, 10.0F, this.弟(ThemeColorRole.OUTLINE));
      弟(var3 + 16.0F, var4 + 15.0F, 22.0F, this.method_44d__int());
      String var6 = this.Ег;

      String var5 = switch (var6) {
         case "settings" -> Ех1;
         case "history" -> "Чат: " + this.ЕЭ;
         case "captcha" -> Ехн;
         case "proxies" -> Ех_;
         case "info" -> "Соединение: " + this.ЕЭ;
         case "baritone" -> "Baritone: " + this.ЕЭ;
         default -> this.field_415_424__String_10kvj7p.isEmpty() ? Ех0 : Еху;
      };
      this.弟(this.弟(Localization.translate(var5), var1 - 65.0F, 15), var3 + 49.0F, var4 + 17.0F, 15, this.method_37__int());
      var6 = this.Ег;
      switch (var6) {
         case "profile":
            this.о(var3, var4, var1);
            break;
         case "settings":
            this.l(var3, var4, var1);
            break;
         case "history":
            this.Ъ(var3, var4, var1, var2);
            break;
         case "captcha":
            this.method_33(var3, var4, var1, var2);
            break;
         case "proxies":
            this.method_32(var3, var4, var1);
            break;
         case "info":
            this.Б(var3, var4, var1);
            break;
         case "baritone":
            this.必(var3, var4, var1);
      }

      if (!this.Еъ.isEmpty()) {
         this.弟(this.弟(this.Еъ, var1 - 32.0F, 10), var3 + 16.0F, var4 + var2 - 58.0F, 10, this.method_44d__int());
      }

      this.弟(Е必ф, Localization.translate(Е必л), var3 + 16.0F, var4 + var2 - 38.0F, 88.0F, 25.0F, false, true, () -> {
         this.field_415_424__boolean = false;
         this.р = null;
      });
      if (this.Ег.equals(Е必р)) {
         this.弟(Е必Г, Localization.translate(Е必т), var3 + var1 - 124.0F, var4 + var2 - 38.0F, 108.0F, 25.0F, true, true, this::弟О);
      } else if (this.Ег.equals(Е必Й)) {
         this.弟(Е必Ф, Localization.translate(Е必Ю), var3 + var1 - 124.0F, var4 + var2 - 38.0F, 108.0F, 25.0F, true, true, this::弟Ю);
      } else if (this.Ег.equals(Е必Ч)) {
         this.弟(Е必в, Localization.translate(Е必ж), var3 + var1 - 146.0F, var4 + var2 - 38.0F, 130.0F, 25.0F, false, true, () -> {
            this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().нм(this.ЕЭ);
            this.ЗР = 0.0F;
         });
      }
   }

   private void method_437__void(BotSessionManager.SavedBot var1) {
      this.field_415_424__String_10kvj7p = var1 == null ? "" : var1.nickname();
      this.field_417__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj.Цд(this.field_415_424__String_10kvj7p);
      this.field_41d__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj.Цд(var1 == null ? this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().КШ() : var1.address());
      BotProxySettings var2 = var1 == null ? null : var1.proxy();
      this.с.Цд(var2 == null ? "" : var2.host());
      this.х.Цд(var2 == null ? Ехч : Integer.toString(var2.port()));
      this.必.Цд(var2 == null ? "" : var2.username());
      this.П.Цд(var2 == null ? "" : var2.password());
      this.type = var2 == null ? BotProxySettings.Type.SOCKS5 : var2.type();
      this.ф.Цд(var1 == null ? (this.ЕА.equals(Ехп) ? "" : this.ЕА) : var1.group());
      this.field_43b__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj.Цд(var1 == null ? "" : var1.password());
      this.field_415_419__boolean = var1 != null && var1.autoLogin();
      this.Ег = ЕхЫ;
      this.field_417_424__int = 0;
      this.field_415_424__boolean = true;
      this.Еъ = "";
      this.р = this.field_417__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj;
      this.Ю.clear();
   }

   private void 弟п() {
      String var1 = this.弟(this.ЕЛ, Math.min(this.Зт - 24.0F, 350.0F), 11);
      float var2 = this.弟(var1, 11) + 18.0F;
      float var3 = Math.clamp(this.ЗТ + 12.0F, this.Зр, this.Зр + this.Зт - var2);
      float var4 = Math.min(this.ЗЧ + 19.0F, this.ЗГ + this.ЗА - 30.0F);
      GuiRenderContext.drawRoundedRect(var3, var4, var2, 25.0F, 6.0F, this.弟(ThemeColorRole.BACKGROUND));
      GuiRenderContext.drawOutline(var3, var4, var2, 25.0F, 1.0F, 6.0F, this.弟(ThemeColorRole.OUTLINE));
      this.弟(var1, var3 + 9.0F, var4 + 5.0F, 11, this.method_37__int());
   }

   private void ш(String var1) {
      this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().ни(var1);
      if (!this.ЕЭ.equals(var1)) {
         this.ЕЭ = var1;
         this.field_35.reset(0.0F);
      }
   }

   private void Ь(float var1, float var2, float var3, float var4) {
      GuiRenderContext.drawOutline(var1, var2, var3, var4, 1.0F, 10.0F, this.method_5f1f__int(0.0F));
   }

   private void 弟诶() {
      if (!this.Щ.фТ.isBlank()) {
         List<BotSession> var1 = this.method_420__List_1wvunsu();
         if (var1.isEmpty()) {
            this.М(Localization.translate(Ехи));
         } else {
            for (BotSession var3 : var1) {
               this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().Ф(var3.nickname(), this.Щ.фТ);
            }

            this.Щ.Цд("");
            this.М(this.field_415_42e__boolean ? Localization.translate(Ехе) + var1.size() : Localization.translate(ЕхМ) + this.ЕЭ);
         }
      }
   }

   private void з(ItemStack var1, float var2, float var3, float var4, boolean var5) {
      GuiRenderContext.drawOutline(var2, var3, var4, var4, 1.0F, 4.0F, var5 ? this.method_44d__int() : this.method_5f1f__int(0.0F));
      if (!var1.isEmpty()) {
         float var6 = Math.max(0.5F, (var4 - 5.0F) / 16.0F);
         GuiRenderContext.drawItem(var1, var2 + (var4 - 16.0F * var6) / 2.0F, var3 + (var4 - 16.0F * var6) / 2.0F, var6, false);
         if (var1.getCount() > 1) {
            String var7 = String.valueOf(var1.getCount());
            this.弟(var7, var2 + var4 - this.弟(var7, 9) - 1.0F, var3 + var4 - 11.0F, 9, this.method_37__int());
         }

         if (this.з(var2, var3, var4, var4)) {
            this.ЕЛ = var1.getHoverName().getString();
         }
      }
   }

   private List<BotManagerPanel.EditorState> method_432__List_1wvunsu() {
      String var1 = this.Ег;

      return switch (var1) {
         case "profile" -> {
            switch (this.field_417_424__int) {
               case 0:
                  yield List.of(this.field_417__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj, this.field_41d__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj);
               case 1:
                  yield List.of(this.ф, this.field_43b__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj);
               default:
                  yield List.of(this.с, this.х, this.必, this.П);
            }
         }
         case "settings" -> {
            switch (this.field_417_424__int) {
               case 1:
                  yield List.of(this.field_414__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj, this.Ш);
               case 2:
                  yield List.of(this.Р, this.з);
               default:
                  yield List.of();
            }
         }
         case "history" -> List.of(this.Щ);
         case "baritone" -> List.of(this.а);
         default -> List.of();
      };
   }

   public void 弟(GuiGraphicsExtractor var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.ЗТ = var2;
      this.ЗЧ = var3;
      if (System.currentTimeMillis() - this.ЕЩ > 200L) {
         this.field_35.reset(0.0F);
      }

      this.ЕЩ = System.currentTimeMillis();
      this.ЗЮ = var4;
      this.Зъ = var5;
      this.ЗЛ = var6;
      this.ЗO = var7;
      this.Зр = var4 + 16.0F;
      this.ЗГ = var5 + 76.0F;
      this.Зт = var6 - 32.0F;
      this.ЗА = var7 - 90.0F;
      this.Зг = Math.clamp(this.Зт * 0.46F, 280.0F, 360.0F);
      this.ЗЖ = this.ЗГ + 76.0F;
      this.field_417_42d__float = this.ЗА - 126.0F;
      this.field_417_419__float = this.Зр + this.Зг + 12.0F;
      this.field_417_424__float = this.Зт - this.Зг - 12.0F;
      this.Ю.clear();
      this.ЕЛ = "";
      List<BotSessionManager.SavedBot> var8 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_412__List_1wvunsu();
      this.playerPreviews.retainPlayers(var8);
      List<BotSessionManager.SavedBot> var9 = var8.stream()
         .filter(
            var1x -> (this.ЕА.equals(ЕДм) || var1x.group().equalsIgnoreCase(this.ЕА))
                  && (var1x.nickname() + " " + var1x.address() + " " + var1x.group())
                     .toLowerCase(Locale.ROOT)
                     .contains(this.field_415_419__String_10kvj7p.toLowerCase(Locale.ROOT))
         )
         .toList();
      if (var9.stream().noneMatch(var1x -> var1x.nickname().equals(this.ЕЭ))) {
         this.ш(var9.isEmpty() ? "" : var9.getFirst().nickname());
      }

      float var10 = GuiRenderContext.getOpacity();
      弟(this.Зр + 6.0F, this.ЗГ + 6.0F, 18.0F, this.method_44d__int());
      this.弟(Localization.translate(ЕЩщ), this.Зр + 40.0F, this.ЗГ - 1.0F, 16, this.method_37__int());
      this.弟(Localization.translate(ЕЩl), this.Зр + 40.0F, this.ЗГ + 19.0F, 11, this.method_44e__int());
      long var11 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_433__List_1wvunsu().stream().filter(BotSession::isInPlay).count();
      String var13 = var11 + Localization.translate(ЕЩй) + var8.size();
      if (BotWorldContexts.hasVisibleWorld()) {
         this.弟(
            ЕЩЯ,
            Localization.translate(ЕЩЦ),
            this.Зр + this.Зт - 270.0F,
            this.ЗГ,
            70.0F,
            30.0F,
            false,
            true,
            () -> this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().lЭ()
         );
      } else {
         this.弟(var13, this.Зр + this.Зт - 204.0F - this.弟(var13, 11), this.ЗГ + 8.0F, 11, this.method_44e__int());
      }

      this.弟(ЕЩ6, Localization.translate(ЕЩ8), this.Зр + this.Зт - 192.0F, this.ЗГ, 90.0F, 30.0F, false, true, () -> this.е(ЕДю));
      this.弟(ЕЩи, Localization.translate(ЕЩе), this.Зр + this.Зт - 94.0F, this.ЗГ, 94.0F, 30.0F, true, true, () -> this.method_437__void(null));
      this.弟Е();
      this.弟(var1, var9);
      BotSessionManager.SavedBot var14 = var8.stream().filter(var1x -> var1x.nickname().equals(this.ЕЭ)).findFirst().orElse(null);
      this.field_35.update(1.0F);
      GuiRenderContext.setOpacity(var10 * (0.55F + 0.45F * this.field_35.getValue()));
      this.method_5f1f__void(var14);
      GuiRenderContext.setOpacity(var10);
      this.弟м();
      if (System.currentTimeMillis() < this.ЕН) {
         this.弟(this.弟(this.field_415_42e__String_10kvj7p, this.Зт, 10), this.Зр + 2.0F, this.ЗГ + this.ЗА - 10.0F, 10, this.method_44d__int());
      } else {
         this.弟(
            this.field_415_42e__boolean
               ? (this.ЕА.equals(ЕЩ西) ? Localization.translate(ЕЩК) : "Сообщение получит группа " + this.ЕА)
               : Localization.translate(ЕЩ弟),
            this.Зр + 2.0F,
            this.ЗГ + this.ЗА - 10.0F,
            10,
            this.method_44e__int()
         );
      }

      if (!this.ЕЛ.isEmpty() && !this.field_415_424__boolean) {
         this.弟п();
      }

      if (this.field_415_424__boolean) {
         this.弟г();
      }

      GuiRenderContext.setOpacity(var10);
   }

   private static BotManagerPanel.RichText 弟(String var0, int var1, List<ChatLinks.LinkSpan> var2) {
      ArrayList var3 = new ArrayList();
      int var4 = var1 + var0.length();

      for (ChatLinks.LinkSpan var6 : var2) {
         if (var6.start() < var4 && var6.end() > var1) {
            var3.add(new ChatLinks.LinkSpan(Math.max(0, var6.start() - var1), Math.min(var0.length(), var6.end() - var1), var6.target()));
         }
      }

      return new BotManagerPanel.RichText(var0, List.copyOf(var3));
   }

   private boolean з(float var1, float var2, float var3, float var4) {
      return this.ЗТ >= var1 && this.ЗЧ >= var2 && this.ЗТ < var1 + var3 && this.ЗЧ < var2 + var4;
   }

   public boolean х(String var1) {
      if (this.р == null) {
         return this.field_415_424__boolean;
      } else {
         this.р.Цф(var1);
         return true;
      }
   }

   private void Ъ(float var1, float var2, float var3, float var4) {
      List<String> var5 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().l(this.ЕЭ);
      if (!var5.equals(this.field_44a__List_1wvunsu) || this.Зз != var3) {
         this.field_44a__List_1wvunsu = var5;
         this.Зз = var3;
         ArrayList var6 = new ArrayList();

         for (String var8 : var5) {
            for (String var12 : var8.split(Ефт, -1)) {
               List<ChatLinks.LinkSpan> var13 = ChatLinks.findLinks(var12);
               int var14 = 0;
               StringBuilder var15 = new StringBuilder();
               int var16 = 0;

               while (var16 < var12.length()) {
                  int var17 = var12.codePointAt(var16);
                  String glyph = new String(Character.toChars(var17));
                  if (!var15.isEmpty() && this.弟(var15 + glyph, 10) > var3 - 32.0F) {
                     var6.add(弟(var15.toString(), var14, var13));
                     var14 = var16;
                     var15.setLength(0);
                  }

                  var15.append(glyph);
                  var16 += Character.charCount(var17);
               }

               var6.add(弟(var15.toString(), var14, var13));
            }
         }

         this.Л = List.copyOf(var6);
      }

      List<BotManagerPanel.RichText> var20 = this.Л;
      float var21 = var4 - 145.0F;
      float var22 = Math.max(0.0F, (float)(var20.size() * 18) - var21);
      if (this.ЗР < 0.0F) {
         this.ЗР = var22;
      }

      this.ЗР = Math.clamp(this.ЗР, 0.0F, var22);
      this.弟(Localization.translate(ЕфЖ), var1 + 16.0F, var2 + 52.0F, 10, this.method_44e__int());
      GuiRenderContext.pushScissor(var1 + 16.0F, var2 + 76.0F, var3 - 32.0F, var21);

      for (int var23 = 0; var23 < var20.size(); var23++) {
         float var24 = var2 + 76.0F + (float)(var23 * 18) - this.ЗР;
         if (!(var24 + 18.0F < var2 + 76.0F) && !(var24 >= var2 + 76.0F + var21)) {
            BotManagerPanel.RichText var25 = var20.get(var23);
            String var26 = var25.text();
            this.弟(this.弟(var26, var3 - 32.0F, 10), var1 + 16.0F, var24, 10, this.method_37__int());
            if (this.з(var1 + 16.0F, var24, var3 - 32.0F, 18.0F)) {
               this.ЕЛ = var26;
            }

            for (ChatLinks.LinkSpan var28 : var25.links()) {
               float var29 = var1 + 16.0F + this.弟(var26.substring(0, var28.start()), 10);
               String var30 = var26.substring(var28.start(), var28.end());
               float var31 = this.弟(var30, 10);
               this.弟(var30, var29, var24, 10, this.method_44d__int());
               float var32 = Math.max(var24, var2 + 76.0F);
               float var19 = Math.min(var24 + 18.0F, var2 + 76.0F + var21);
               if (!(var19 <= var32)) {
                  if (this.з(var29, var32, var31, var19 - var32)) {
                     this.ЕЛ = var28.target().toString();
                  }

                  this.Ю.add(new BotManagerPanel.ClickRegion(var29, var32, var31, var19 - var32, () -> Util.getPlatform().openUri(var28.target())));
               }
            }
         }
      }

      GuiRenderContext.popScissor();
      this.弟(this.Щ, var1 + 16.0F, var2 + var4 - 65.0F, var3 - 92.0F, 24.0F, Localization.translate(Ефэ));
      this.弟(
         Еф2,
         Еф6,
         var1 + var3 - 68.0F,
         var2 + var4 - 65.0F,
         52.0F,
         24.0F,
         true,
         this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_41a__LocalPlayer_w4tbgu(this.ЕЭ) != null && !this.Щ.фТ.isBlank(),
         this::弟Я
      );
   }

   private void 弟(String var1, String var2, float var3, float var4, float var5, float var6, boolean var7, boolean var8, Runnable var9) {
      float var10 = this.弟(var1, var8 && this.з(var3, var4, var5, var6) ? 1.0F : 0.0F);
      GuiRenderContext.drawOutline(var3, var4, var5, var6, 1.0F, 8.0F, this.method_5f1f__int(var10));
      String var11 = this.弟(var2, var5 - 12.0F, 11);
      this.弟(
         var11,
         var3 + (var5 - this.弟(var11, 11)) / 2.0F,
         var4 + (var6 - 14.0F) / 2.0F,
         11,
         var8
            ? (var7 ? this.method_37__int() : ColorUtils.lerpRgbaVector(this.method_44e__int(), this.method_37__int(), var10))
            : this.з(this.method_44e__int(), 0.45F)
      );
      if (var8) {
         this.Ю.add(new BotManagerPanel.ClickRegion(var3, var4, var5, var6, var9));
      }
   }

   private void method_32(float var1, float var2, float var3) {
      this.弟(Localization.translate(Ефы), var1 + 16.0F, var2 + 57.0F, 10, this.method_44e__int());
      this.弟(ЕлЕ, var1 + 16.0F, var2 + 82.0F, 10, this.method_37__int());
      this.弟(ЕлЩ, var1 + 16.0F, var2 + 102.0F, 10, this.method_37__int());
      this.弟(Елх, var1 + 16.0F, var2 + 122.0F, 10, this.method_37__int());
      this.弟(Localization.translate(Елф) + (this.ЕА.equals(Елл) ? ЕлД : this.ЕА), var1 + 16.0F, var2 + 157.0F, 11, this.method_44d__int());

      int var4;
      try {
         var4 = ProxyListParser.parse(this.ЕЖ).size();
      } catch (IllegalArgumentException var6) {
         var4 = 0;
      }

      this.弟(Localization.translate(Елз) + var4, var1 + 16.0F, var2 + 179.0F, 10, this.method_44e__int());
      this.弟(
         Елт,
         Localization.translate(ЕлА),
         var1 + 16.0F,
         var2 + 213.0F,
         (var3 - 40.0F) / 2.0F,
         25.0F,
         false,
         true,
         () -> this.ЕЖ = Minecraft.getInstance().keyboardHandler.getClipboard()
      );
      this.弟(ЕлФ, Localization.translate(ЕлЮ), var1 + 24.0F + (var3 - 40.0F) / 2.0F, var2 + 213.0F, (var3 - 40.0F) / 2.0F, 25.0F, true, var4 > 0, () -> {
         int var1x = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_431__int(this.ЕЖ, this.ЕА);
         this.field_415_424__boolean = false;
         this.ЕЖ = "";
         this.М("Назначены прокси ботам: " + var1x);
      });
      this.弟(Localization.translate(Елв), var1 + 16.0F, var2 + 257.0F, 10, this.method_44e__int());
   }

   private int method_44e__int() {
      return this.弟(ThemeColorRole.DEACTIVE_TEXT);
   }

   private void 弟Н() {
      try {
         this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().в(this.ЕЭ, this.а.фТ);
         this.Еъ = "";
      } catch (IllegalStateException | IllegalArgumentException var2) {
         this.Еъ = var2.getMessage();
      }
   }

   private int method_37__int() {
      return this.弟(ThemeColorRole.ACTIVE_TEXT);
   }

   public void Ч(String var1) {
      if (!this.field_415_419__String_10kvj7p.equals(var1)) {
         this.field_415_419__String_10kvj7p = var1;
         this.Зв = 0.0F;
      }
   }

   public void 弟у() {
      this.field_415_424__boolean = false;
      this.р = null;
      this.Ю.clear();
      this.playerPreviews.clear();
   }

   private void й(String var1, String var2, String var3) {
      float var4 = this.field_417_419__float + this.field_417_424__float / 2.0F;
      float var5 = this.ЗЖ + Math.max(72.0F, (this.field_417_42d__float - 180.0F) / 2.0F);
      if (this.ЕЭ.isEmpty()) {
         弟(var4 - 16.0F, var5 + 11.0F, 32.0F, this.з(this.method_44d__int(), 0.8F));
      } else {
         弟(var4 - 8.0F, var5 + 14.0F, 24.0F, this.method_44d__int());
      }

      String var6 = this.弟(var1, this.field_417_424__float - 28.0F, 13);
      this.弟(var6, var4 - this.弟(var6, 13) / 2.0F, var5 + 69.0F, 13, this.method_37__int());
      String var7 = this.弟(var2, this.field_417_424__float - 28.0F, 11);
      this.弟(var7, var4 - this.弟(var7, 11) / 2.0F, var5 + 93.0F, 11, this.method_44e__int());
      String var8 = this.弟(var3, this.field_417_424__float - 28.0F, 10);
      this.弟(var8, var4 - this.弟(var8, 10) / 2.0F, var5 + 113.0F, 10, this.method_44e__int());
      if (this.з(this.field_417_419__float + 10.0F, var5 + 111.0F, this.field_417_424__float - 20.0F, 18.0F) && !var3.equals(var8)) {
         this.ЕЛ = var3;
      }
   }

   private void М(String var1) {
      this.field_415_42e__String_10kvj7p = var1;
      this.ЕН = System.currentTimeMillis() + 4500L;
   }

   private void l(float var1, float var2, float var3) {
      this.弟(var1, var2, var3, ЕПи, ЕПе, ЕПМ);
      BackgroundClientOptions var4 = this.backgroundClientOptions;
      if (this.field_417_424__int == 0) {
         String[] var5 = new String[]{ЕПч, ЕПп, ЕПЫ, ЕП诶};
         boolean[] var6 = new boolean[]{var4.hideTab, var4.hideBossbar, var4.hideScoreboard, var4.hideChat};
         Runnable[] var7 = new Runnable[]{
            () -> var4.hideTab = !var4.hideTab,
            () -> var4.hideBossbar = !var4.hideBossbar,
            () -> var4.hideScoreboard = !var4.hideScoreboard,
            () -> var4.hideChat = !var4.hideChat
         };

         for (int var8 = 0; var8 < var5.length; var8++) {
            this.弟("option:" + var8, var5[var8], var6[var8], var1 + 16.0F, var2 + 100.0F + (float)(var8 * 30), var3 - 32.0F, var7[var8]);
         }
      } else if (this.field_417_424__int == 1) {
         this.弟(ЕП弟, ЕПО, var4.autoReconnect, var1 + 16.0F, var2 + 94.0F, var3 - 32.0F, () -> var4.autoReconnect = !var4.autoReconnect);
         this.弟(ЕПб, ЕПС, var4.checkProxy, var1 + 16.0F, var2 + 125.0F, var3 - 32.0F, () -> var4.checkProxy = !var4.checkProxy);
         float var9 = (var3 - 40.0F) / 2.0F;
         this.弟(this.field_414__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj, ЕП3, ЕП衣, var1 + 16.0F, var2 + 167.0F, var9);
         this.弟(this.Ш, ЕПн, ЕП_, var1 + 24.0F + var9, var2 + 167.0F, var9);
         this.弟(Localization.translate(ЕПI), var1 + 16.0F, var2 + 237.0F, 10, this.method_44e__int());
      } else {
         this.弟(this.Р, ЕПц, ЕфЕ, var1 + 16.0F, var2 + 94.0F, var3 - 32.0F);
         this.弟(this.з, Ефа, Ефс, var1 + 16.0F, var2 + 161.0F, var3 - 32.0F);
         this.弟(Localization.translate(Ефф), var1 + 16.0F, var2 + 234.0F, 10, this.method_44e__int());
         this.弟(Localization.translate(ЕфШ), var1 + 16.0F, var2 + 254.0F, 10, this.method_44e__int());
      }
   }

   public void 弟З() {
      this.р = null;
   }

   private void 弟(Identifier var1, String var2, float var3, float var4, int var5, boolean var6) {
      GuiRenderContext.drawTexture(
         var3,
         var4 + 1.0F,
         11.0F,
         11.0F,
         new Vector4f(),
         new Vector4f(0.0F, 0.0F, 1.0F, 1.0F),
         new Vector4i(this.з(-1, var6 ? 1.0F : 0.4F)),
         var1,
         FilterMode.NEAREST
      );
      this.弟("(" + var2 + ")", var3 + 16.0F, var4, 11, var6 ? var5 : this.з(var5, 0.45F));
   }

   public boolean Ъ(float var1, float var2, int var3) {
      if (var3 != 0) {
         return this.field_415_424__boolean;
      } else if (this.field_415_424__boolean || !(var1 < this.Зр) && !(var2 < this.ЗГ) && !(var1 >= this.Зр + this.Зт) && !(var2 >= this.ЗГ + this.ЗА)) {
         this.р = null;

         for (BotManagerPanel.ClickRegion var5 : List.copyOf(this.Ю)) {
            if (var5.hit(var1, var2)) {
               ClientSoundsModule.playUiSound(ClientSoundsModule.UiSound.TAB);

               try {
                  var5.run.run();
               } catch (IllegalStateException | IllegalArgumentException var7) {
                  if (this.field_415_424__boolean) {
                     this.Еъ = var7.getMessage();
                  } else {
                     this.М(var7.getMessage());
                  }
               }

               this.Ю.clear();
               return true;
            }
         }

         return true;
      } else {
         this.р = null;
         return false;
      }
   }

   private int method_44d__int() {
      return this.弟(ThemeColorRole.MAIN);
   }

   private void 弟(GuiGraphicsExtractor var1, List<BotSessionManager.SavedBot> var2) {
      this.Ь(this.Зр, this.ЗЖ, this.Зг, this.field_417_42d__float);
      this.弟(Localization.translate(ЕЩВ), this.Зр + 12.0F, this.ЗЖ + 11.0F, 10, this.method_44e__int());
      this.弟(String.valueOf(var2.size()), this.Зр + this.Зг - 23.0F, this.ЗЖ + 11.0F, 10, this.method_44d__int());
      float var3 = this.ЗЖ + 34.0F;
      float var4 = this.field_417_42d__float - 80.0F;
      int var5 = this.Зг >= 290.0F ? 2 : 1;
      float var6 = 8.0F;
      float var7 = (this.Зг - 20.0F - var6 * (float)(var5 - 1)) / (float)var5;
      float var8 = 194.0F;
      int var9 = (var2.size() + var5 - 1) / var5;
      this.Зж = Math.max(0.0F, (float)var9 * (var8 + var6) - var6 - var4);
      this.Зв = Math.clamp(this.Зв, 0.0F, this.Зж);
      this.я.update(this.Зв);
      GuiRenderContext.pushScissor(this.Зр + 4.0F, var3, this.Зг - 8.0F, var4);

      for (int var10 = 0; var10 < var2.size(); var10++) {
         BotSessionManager.SavedBot var11 = var2.get(var10);
         float var12 = var3 + (float)(var10 / var5) * (var8 + var6) - this.я.getValue();
         float var13 = this.Зр + 10.0F + (float)(var10 % var5) * (var7 + var6);
         if (!(var12 + var8 < var3) && !(var12 > var3 + var4)) {
            boolean var14 = this.ЕЭ.equals(var11.nickname());
            float var15 = this.弟("row:" + var11.nickname(), var14 ? 1.0F : (this.з(var13, var12, var7, var8) ? 0.45F : 0.0F));
            GuiRenderContext.drawRoundedRect(var13, var12, var7, var8, 10.0F, this.з(this.弟(ThemeColorRole.SELECTED), 0.25F + 0.3F * var15));
            GuiRenderContext.drawOutline(var13, var12, var7, var8, 1.0F, 10.0F, var14 ? this.з(this.method_44d__int(), 0.75F) : this.method_5f1f__int(var15));
            BotSession var16 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_418__rpp1dTKyPPBFM5Qe_cvw0er(var11.nickname());
            boolean var17 = var16 != null && !var16.isClosed();
            int var18 = this.弟(var17 ? ThemeColorRole.ACTIVE_STATE : ThemeColorRole.DEACTIVE_STATE);
            if (var17 && !var16.isInPlay()) {
               var18 = this.з(this.method_44d__int(), 0.5F + 0.5F * (float)Math.abs(Math.sin((double)System.currentTimeMillis() / 500.0)));
            }

            GuiRenderContext.drawRoundedRect(var13 + var7 - 13.0F, var12 + 8.0F, 5.0F, 5.0F, 2.5F, var18);
            if (!this.field_415_424__boolean && GuiRenderContext.getOpacity() > 12.0F) {
               this.playerPreviews.render(var1, var11.nickname(), var13 + 8.0F, var12 + 9.0F, var7 - 16.0F, 113.0F, var3, var3 + var4);
            }

            if (Minecraft.getInstance().level == null) {
               String var19 = this.弟(Localization.translate(ЕаШ), var7 - 16.0F, 9);
               this.弟(var19, var13 + (var7 - this.弟(var19, 9)) / 2.0F, var12 + 61.0F, 9, this.method_44e__int());
            }

            String var33 = this.弟(var11.nickname(), var7 - 16.0F, 12);
            this.弟(var33, var13 + (var7 - this.弟(var33, 12)) / 2.0F, var12 + 128.0F, 12, this.method_37__int());
            String var20 = this.弟(
               var11.addedAt() > 0L
                  ? Localization.translate(Еат) + field_41d__DateTimeFormatter_swfmrw.format(Instant.ofEpochMilli(var11.addedAt()))
                  : Localization.translate(ЕаА),
               var7 - 12.0F,
               9
            );
            this.弟(var20, var13 + (var7 - this.弟(var20, 9)) / 2.0F, var12 + 147.0F, 9, this.method_44e__int());
            LocalPlayer var21 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_41a__LocalPlayer_w4tbgu(var11.nickname());
            String var22 = var21 == null ? ЕаЭ : method_5f1f__String_10kvj7p(var21.getHealth());
            String var23 = var21 == null ? ЕаЙ : Integer.toString(var21.getFoodData().getFoodLevel());
            this.弟(field_43b__Identifier_1cexznr, var22, var13 + 13.0F, var12 + 170.0F, -40333, var21 != null);
            String var24 = "(" + var23 + ")";
            this.弟(field_414__Identifier_1cexznr, var23, var13 + var7 - 13.0F - 16.0F - this.弟(var24, 11), var12 + 170.0F, -2711448, var21 != null);
            float var25 = Math.max(var12, var3);
            float var26 = Math.min(var12 + var8, var3 + var4);
            this.Ю.add(new BotManagerPanel.ClickRegion(var13, var25, var7, Math.max(0.0F, var26 - var25), () -> this.ш(var11.nickname())));
         }
      }

      if (var2.isEmpty()) {
         弟(this.Зр + (this.Зг - 30.0F) / 2.0F, var3 + 28.0F, 30.0F, this.з(this.method_44d__int(), 0.6F));
         String var27 = this.field_415_419__String_10kvj7p.isBlank() ? Localization.translate(Еаl) : Localization.translate(Еао);
         this.弟(var27, this.Зр + (this.Зг - this.弟(var27, 11)) / 2.0F, var3 + 72.0F, 11, this.method_44e__int());
      }

      GuiRenderContext.popScissor();
      if (this.Зж > 0.0F) {
         float var28 = Math.max(24.0F, var4 * var4 / (var4 + this.Зж));
         GuiRenderContext.drawRoundedRect(
            this.Зр + this.Зг - 4.0F,
            var3 + (var4 - var28) * Math.clamp(this.я.getValue() / this.Зж, 0.0F, 1.0F),
            2.0F,
            var28,
            1.0F,
            this.弟(ThemeColorRole.SCROLL)
         );
      }

      boolean var29 = !this.ЕЭ.isEmpty();
      BotSession var30 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_418__rpp1dTKyPPBFM5Qe_cvw0er(this.ЕЭ);
      boolean var31 = var29 && (var30 == null || var30.isClosed());
      float var32 = (this.Зг - 28.0F) / 2.0F;
      this.弟(
         Еа4,
         Localization.translate(Еая),
         this.Зр + 10.0F,
         this.ЗЖ + this.field_417_42d__float - 34.0F,
         var32,
         24.0F,
         false,
         var31,
         () -> this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks()
               .method_412__List_1wvunsu()
               .stream()
               .filter(var1x -> var1x.nickname().equals(this.ЕЭ))
               .findFirst()
               .ifPresent(this::method_437__void)
      );
      this.弟(Еа6, Localization.translate(Еа8), this.Зр + 18.0F + var32, this.ЗЖ + this.field_417_42d__float - 34.0F, var32, 24.0F, false, var29, () -> {
         this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().нУ(this.ЕЭ);
         this.М(Localization.translate(ЕД8) + this.ЕЭ);
         this.ш("");
      });
   }

   public boolean 弟(int var1, int var2) {
      if (var1 == 256) {
         if (this.field_415_424__boolean) {
            this.field_415_424__boolean = false;
            this.р = null;
            return true;
         } else if (this.р != null) {
            this.р = null;
            return true;
         } else {
            return false;
         }
      } else if ((var2 & 2) != 0 && var1 == 70 && !this.field_415_424__boolean) {
         this.弟З();
         return false;
      } else if (this.field_415_424__boolean && var1 == 258) {
         List<BotManagerPanel.EditorState> var3 = this.method_432__List_1wvunsu();
         if (var3.isEmpty()) {
            return true;
         } else {
            int var4 = var3.indexOf(this.р);
            this.р = var3.get(Math.floorMod(var4 + ((var2 & 1) != 0 ? -1 : 1), var3.size()));
            return true;
         }
      } else {
         if (var1 == 257 || var1 == 335) {
            if (this.field_415_424__boolean) {
               if (this.Ег.equals(ЕДщ)) {
                  this.弟О();
               } else if (this.Ег.equals(ЕД7)) {
                  this.弟Ю();
               } else if (this.Ег.equals(ЕДl)) {
                  this.弟Я();
               } else if (this.Ег.equals(ЕДо)) {
                  this.弟Н();
               }

               return true;
            }

            if (this.р == this.Щ) {
               this.弟诶();
               return true;
            }
         }

         if (this.р == null) {
            return this.field_415_424__boolean;
         } else {
            this.р.л(var1, var2);
            return true;
         }
      }
   }

   private static String method_5f1f__String_10kvj7p(float var0) {
      return var0 == (float)Math.round(var0) ? Integer.toString(Math.round(var0)) : String.format(Locale.ROOT, Еаи, var0);
   }

   private void 弟(BotManagerPanel.EditorState var1, String var2, String var3, float var4, float var5, float var6) {
      this.弟(Localization.translate(var2), var4, var5, 10, this.method_44e__int());
      this.弟(var1, var4, var5 + 17.0F, var6, 27.0F, Localization.translate(var3));
   }

   public boolean Жч() {
      return this.field_415_424__boolean;
   }

   private void 弟Ю() {
      try {
         int var1 = Integer.parseInt(this.field_414__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj.фТ);
         int var2 = Integer.parseInt(this.Ш.фТ);
         if (var1 < 1 || var1 > 300 || var2 < 1 || var2 > 100) {
            throw new IllegalArgumentException(Ефр);
         }

         BackgroundClientOptions var3 = this.backgroundClientOptions;
         var3.reconnectDelaySeconds = var1;
         var3.reconnectAttempts = var2;
         var3.loginTriggers = this.Р.фТ;
         var3.registerTriggers = this.з.фТ;
         this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().Ф(var3);
         this.field_415_424__boolean = false;
         this.р = null;
         this.М(Localization.translate(ЕфГ));
      } catch (IllegalStateException | IllegalArgumentException var41) {
         this.Еъ = var41.getMessage();
      }
   }

   private void 弟Я() {
      if (!this.Щ.фТ.isBlank()) {
         BotSession var1 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_418__rpp1dTKyPPBFM5Qe_cvw0er(this.ЕЭ);
         if (var1 != null && var1.isInPlay()) {
            this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().Ф(this.ЕЭ, this.Щ.фТ);
            this.Щ.Цд("");
            this.ЗР = -1.0F;
         } else {
            this.Еъ = Ефи;
         }
      }
   }

   private float 弟(String var1, int var2) {
      return GuiRenderContext.getTextWidth(SdfFonts.medium(), var1, var2);
   }

   private void о(float var1, float var2, float var3) {
      this.弟(var1, var2, var3, Е必Б, Е必西, Е必К);
      if (this.field_417_424__int == 0) {
         this.弟(this.field_417__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj, Е必弟, Е必О, var1 + 16.0F, var2 + 92.0F, var3 - 32.0F);
         this.弟(this.field_41d__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj, Е必б, Е必С, var1 + 16.0F, var2 + 151.0F, var3 - 32.0F);
         this.弟(
            Е必к,
            Localization.translate(Е必3),
            var1 + 16.0F,
            var2 + 211.0F,
            134.0F,
            24.0F,
            false,
            !this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().КШ().isBlank(),
            () -> this.field_41d__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj.Цд(this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().КШ())
         );
         this.弟(Localization.translate(Е必_), var1 + 16.0F, var2 + 253.0F, 10, this.method_44e__int());
      } else if (this.field_417_424__int == 1) {
         this.弟(this.ф, Е必I, Е必ы, var1 + 16.0F, var2 + 92.0F, var3 - 32.0F);
         this.弟(this.field_43b__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj, ЕПЗ, ЕПН, var1 + 16.0F, var2 + 151.0F, var3 - 32.0F);
         this.弟(
            ЕПх,
            Localization.translate(ЕП必) + (this.field_415_419__boolean ? ЕПП : ЕПф),
            var1 + 16.0F,
            var2 + 211.0F,
            var3 - 32.0F,
            25.0F,
            this.field_415_419__boolean,
            true,
            () -> this.field_415_419__boolean = !this.field_415_419__boolean
         );
         this.弟(Localization.translate(ЕПз), var1 + 16.0F, var2 + 252.0F, 10, this.method_44e__int());
      } else {
         this.弟(
            ЕПт,
            this.type.name(),
            var1 + 16.0F,
            var2 + 91.0F,
            86.0F,
            24.0F,
            false,
            true,
            () -> this.type = this.type == BotProxySettings.Type.SOCKS5 ? BotProxySettings.Type.HTTP : BotProxySettings.Type.SOCKS5
         );
         this.弟(Localization.translate(ЕПЙ), var1 + 112.0F, var2 + 97.0F, 10, this.method_44e__int());
         this.弟(this.с, ЕПъ, ЕПЛ, var1 + 16.0F, var2 + 129.0F, var3 - 113.0F);
         this.弟(this.х, ЕПв, ЕПж, var1 + var3 - 89.0F, var2 + 129.0F, 73.0F);
         float var4 = (var3 - 40.0F) / 2.0F;
         this.弟(this.必, ЕПЪ, ЕПй, var1 + 16.0F, var2 + 192.0F, var4);
         this.弟(this.П, ЕП4, ЕПя, var1 + 24.0F + var4, var2 + 192.0F, var4);
         this.弟(Localization.translate(ЕП2), var1 + 16.0F, var2 + 261.0F, 10, this.method_44e__int());
      }
   }

   private void 弟Е() {
      float var1 = this.ЗГ + 41.0F;
      float var2 = (this.Зт - 24.0F) / 5.0F;
      String[] var3 = new String[]{Е必Ц, Е必4, Е必я, Е必5, "Капчи " + this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_42b__List_1wvunsu().size()};
      Runnable[] var4 = new Runnable[]{
         () -> this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().е(this.ЕА, ЕДя, ""),
         () -> this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().е(this.ЕА, ЕД4, ""),
         () -> this.е(ЕДЦ),
         () -> this.е(ЕДЯ),
         () -> this.е(ЕДй)
      };

      for (int var5 = 0; var5 < var3.length; var5++) {
         this.弟(
            "groupBar:" + var5,
            Localization.translate(var3[var5]),
            this.Зр + (float)var5 * (var2 + 6.0F),
            var1,
            var2,
            25.0F,
            false,
            var5 != 3 || !this.ЕЭ.isEmpty(),
            var4[var5]
         );
      }
   }

   public boolean й(float var1, float var2, double var3) {
      if (this.field_415_424__boolean) {
         this.ЗР = Math.max(0.0F, this.ЗР - (float)var3 * 25.0F);
         return true;
      } else if (!(var1 < this.Зр) && !(var1 >= this.Зр + this.Зт) && !(var2 < this.ЗЖ) && !(var2 >= this.ЗЖ + this.field_417_42d__float)) {
         if (var1 < this.Зр + this.Зг) {
            this.Зв = Math.clamp(this.Зв - (float)var3 * 40.0F, 0.0F, this.Зж);
         }

         return true;
      } else {
         return false;
      }
   }

   private void 弟(String var1, String var2, float var3, float var4) {
      GuiRenderContext.drawOutline(var3, this.ЗЖ + 69.0F, var4, 31.0F, 1.0F, 6.0F, this.method_5f1f__int(0.0F));
      this.弟(var1, var3 + 8.0F, this.ЗЖ + 73.0F, 9, this.method_44e__int());
      this.弟(this.弟(var2, var4 - 16.0F, 10), var3 + 8.0F, this.ЗЖ + 83.0F, 10, this.method_37__int());
   }

   private BotSessionManager method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks() {
      return BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks();
   }

   private int 弟(ThemeColorRole var1) {
      return ThemeEditor.Я(var1);
   }

   private void 弟(String var1, String var2, boolean var3, float var4, float var5, float var6, Runnable var7) {
      this.弟(var1, Localization.translate(var2) + (var3 ? ЕПю : ЕПм), var4, var5, var6, 22.0F, var3, true, var7);
   }

   private int з(int var1, float var2) {
      return ColorUtils.withOpacity(var1, (float)ColorUtils.alpha(var1) / 255.0F * var2);
   }

   private int method_5f1f__int(float var1) {
      return ColorUtils.packArgb(255, 255, 255, (double)(13.0F + 15.0F * var1));
   }

   private void 弟(BotManagerPanel.EditorState var1, float var2, float var3, float var4, float var5, String var6) {
      boolean var7 = this.р == var1;
      float var8 = this.弟("field:" + System.identityHashCode(var1), var7 ? 1.0F : 0.0F);
      String var9 = var1 != this.П && var1 != this.field_43b__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj ? var1.фТ : ЕДЗ.repeat(var1.фТ.length());
      GuiRenderContext.drawOutline(var2, var3, var4, var5, 1.0F, 6.0F, this.method_5f1f__int(var8));
      GuiRenderContext.pushScissor(var2 + 8.0F, var3 + 2.0F, var4 - 16.0F, var5 - 4.0F);
      float var10 = this.弟(var9.substring(0, var1.лш), 11);
      float var11 = Math.max(0.0F, var10 - var4 + 23.0F);
      if (var7 && var1.хв && !var1.фТ.isEmpty()) {
         GuiRenderContext.drawRoundedRect(var2 + 8.0F - var11, var3 + 5.0F, this.弟(var9, 11), var5 - 10.0F, 2.0F, this.弟(ThemeColorRole.SELECTED));
      }

      this.弟(
         var1.фТ.isEmpty() ? var6 : var9,
         var2 + 8.0F - var11,
         var3 + (var5 - 14.0F) / 2.0F,
         11,
         var1.фТ.isEmpty() ? this.method_44e__int() : this.method_37__int()
      );
      if (var7 && System.currentTimeMillis() % 1000L < 550L) {
         GuiRenderContext.drawRoundedRect(var2 + 8.0F + var10 - var11, var3 + 7.0F, 1.0F, var5 - 14.0F, 0.5F, this.method_44d__int());
      }

      GuiRenderContext.popScissor();
      this.Ю.add(new BotManagerPanel.ClickRegion(var2, var3, var4, var5, () -> {
         this.р = var1;
         var1.лш = var1.фТ.length();
         var1.хв = false;
      }));
   }

   private void 弟м() {
      float var1 = this.ЗГ + this.ЗА - 40.0F;
      this.弟(this.Щ, this.Зр, var1, this.Зт - 166.0F, 27.0F, Localization.translate(ЕхЪ));
      this.弟(
         Ехй,
         this.field_415_42e__boolean ? (this.ЕА.equals(ЕхЯ) ? Localization.translate(ЕхЦ) : Localization.translate(Ех4)) : Localization.translate(Ехя),
         this.Зр + this.Зт - 158.0F,
         var1,
         99.0F,
         27.0F,
         this.field_415_42e__boolean,
         true,
         () -> this.field_415_42e__boolean = !this.field_415_42e__boolean
      );
      boolean var2 = !this.method_420__List_1wvunsu().isEmpty();
      this.弟(Ех6, Ех8, this.Зр + this.Зт - 51.0F, var1, 51.0F, 27.0F, true, var2 && !this.Щ.фТ.isBlank(), this::弟诶);
   }

   private void 弟О() {
      try {
         BotProxySettings var1 = null;
         if (!this.с.фТ.isBlank()) {
            int var2;
            try {
               var2 = Integer.parseInt(this.х.фТ);
            } catch (NumberFormatException var4) {
               throw new IllegalArgumentException(Localization.translate(Елц));
            }

            var1 = new BotProxySettings(this.type, this.с.фТ, var2, this.必.фТ, this.П.фТ);
         }

         this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks()
            .К(
               this.field_415_424__String_10kvj7p,
               this.field_417__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj.фТ,
               this.field_41d__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj.фТ,
               var1,
               this.ф.фТ,
               this.field_43b__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj.фТ,
               this.field_415_419__boolean
            );
         this.ш(this.field_417__du1WRdA2Xscl16yP_yGtBlSEhIHcBCQmJ_hxtokj.фТ.trim());
         this.field_415_424__boolean = false;
         this.р = null;
         this.М(Localization.translate(ЕДЕ));
      } catch (IllegalStateException | IllegalArgumentException var51) {
         this.Еъ = var51.getMessage();
      }
   }

   private void Б(float var1, float var2, float var3) {
      BotSession var4 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_418__rpp1dTKyPPBFM5Qe_cvw0er(this.ЕЭ);
      BotSessionManager.SavedBot var5 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks()
         .method_412__List_1wvunsu()
         .stream()
         .filter(var1x -> var1x.nickname().equals(this.ЕЭ))
         .findFirst()
         .orElse(null);
      if (var5 != null) {
         String[] var6 = new String[]{
            "Сервер: " + var5.address(),
            "Группа: " + (var5.group().isEmpty() ? Ел7 : var5.group()),
            "Версия: " + (var4 == null ? Елl : var4.versionName()),
            "Прокси: " + (var5.proxy() == null ? Ело : var5.proxy().toString()),
            "Пинг: " + (var4 != null && var4.ping() >= 0 ? var4.ping() + " мс" : ЕлЪ),
            "Состояние: " + this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().诶(this.ЕЭ),
            "Проверка прокси: " + this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().ш(this.ЕЭ),
            "Последнее отключение: " + this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().о(this.ЕЭ)
         };

         for (int var7 = 0; var7 < var6.length; var7++) {
            float var8 = var2 + 57.0F + (float)(var7 * 24);
            this.弟(this.弟(var6[var7], var3 - 32.0F, 10), var1 + 16.0F, var8, 10, this.method_44e__int());
            if (this.з(var1 + 16.0F, var8, var3 - 32.0F, 22.0F)) {
               this.ЕЛ = var6[var7];
            }
         }

         this.弟(
            Елэ,
            Localization.translate(Ел2),
            var1 + 16.0F,
            var2 + 267.0F,
            var3 - 32.0F,
            25.0F,
            false,
            var5.proxy() != null,
            () -> this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().н_(this.ЕЭ)
         );
      }
   }

   private void method_5f1f__void(BotSessionManager.SavedBot var1) {
      this.Ь(this.field_417_419__float, this.ЗЖ, this.field_417_424__float, this.field_417_42d__float);
      if (var1 == null) {
         this.й(Localization.translate(Еа诶), Localization.translate(ЕаБ), Localization.translate(Еа西));
         this.弟(
            ЕаК,
            Localization.translate(Еа弟),
            this.field_417_419__float + (this.field_417_424__float - 144.0F) / 2.0F,
            this.ЗЖ + this.field_417_42d__float - 51.0F,
            144.0F,
            30.0F,
            true,
            true,
            () -> this.method_437__void(null)
         );
      } else {
         String var2 = var1.nickname();
         BotSession var3 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_418__rpp1dTKyPPBFM5Qe_cvw0er(var2);
         boolean var4 = var3 != null && !var3.isClosed();
         LocalPlayer var5 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_41a__LocalPlayer_w4tbgu(var2);
         boolean var6 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().с(var2);
         this.弟(this.弟(var2, this.field_417_424__float - 116.0F, 14), this.field_417_419__float + 12.0F, this.ЗЖ + 11.0F, 14, this.method_37__int());
         String var7 = var6
            ? Localization.translate(ЕаИ)
            : (var5 != null ? Localization.translate(Еа9) : (var4 ? Localization.translate(Еак) : Localization.translate(Еа3)));
         float var8 = this.弟(var7, 10) + 16.0F;
         GuiRenderContext.drawOutline(
            this.field_417_419__float + this.field_417_424__float - var8 - 12.0F, this.ЗЖ + 11.0F, var8, 20.0F, 1.0F, 6.0F, this.method_5f1f__int(0.0F)
         );
         this.弟(
            var7,
            this.field_417_419__float + this.field_417_424__float - var8 - 4.0F,
            this.ЗЖ + 14.0F,
            10,
            var4 ? this.method_37__int() : this.method_44e__int()
         );
         this.弟(this.弟(var1.address(), this.field_417_424__float - 103.0F, 10), this.field_417_419__float + 12.0F, this.ЗЖ + 35.0F, 10, this.method_44e__int());
         this.弟(
            Еац,
            Localization.translate(ЕсЕ),
            this.field_417_419__float + this.field_417_424__float - 86.0F,
            this.ЗЖ + 32.0F,
            74.0F,
            20.0F,
            false,
            true,
            () -> this.е(ЕД6)
         );
         if (var5 == null) {
            String var23 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().Ъ(var2);
            this.й(
               var4 ? Localization.translate(Есс) : Localization.translate(Есх),
               var4 ? var3.status() : Localization.translate(Ес必),
               var23.isBlank() ? Localization.translate(ЕсП) : var23
            );
            float var24 = (this.field_417_424__float - 32.0F) / 2.0F;
            this.弟(
               Есл,
               var4 ? Localization.translate(ЕсД) : Localization.translate(ЕсШ),
               this.field_417_419__float + 12.0F,
               this.ЗЖ + this.field_417_42d__float - 42.0F,
               var24,
               28.0F,
               true,
               !var4,
               () -> this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().нв(var2)
            );
            this.弟(
               ЕсГ,
               Localization.translate(Ест),
               this.field_417_419__float + 20.0F + var24,
               this.ЗЖ + this.field_417_42d__float - 42.0F,
               var24,
               28.0F,
               false,
               var4,
               () -> this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().нЗ(var2)
            );
         } else {
            float var9 = Math.clamp(var5.getHealth() / Math.max(1.0F, var5.getMaxHealth()), 0.0F, 1.0F);
            float var10 = this.field_417_424__float - 87.0F;
            this.弟(
               Math.round(var5.getHealth()) + " / " + Math.round(var5.getMaxHealth()),
               this.field_417_419__float + 12.0F,
               this.ЗЖ + 49.0F,
               10,
               this.method_37__int()
            );
            GuiRenderContext.drawRoundedRect(this.field_417_419__float + 75.0F, this.ЗЖ + 55.0F, var10, 4.0F, 2.0F, this.弟(ThemeColorRole.DEACTIVE_STATE));
            GuiRenderContext.drawRoundedRect(
               this.field_417_419__float + 75.0F, this.ЗЖ + 55.0F, var10 * this.弟("health:" + var2, var9), 4.0F, 2.0F, this.弟(ThemeColorRole.ACTIVE_STATE)
            );
            float var11 = (this.field_417_424__float - 36.0F) / 3.0F;
            this.弟(Localization.translate(Есщ), var5.getFoodData().getFoodLevel() + " / 20", this.field_417_419__float + 12.0F, var11);
            this.弟(Localization.translate(Есl), var5.getArmorValue() + " / 20", this.field_417_419__float + 18.0F + var11, var11);
            this.弟(
               Localization.translate(ЕсЪ),
               var6 ? Localization.translate(Есй) : this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().诶(var2),
               this.field_417_419__float + 24.0F + var11 * 2.0F,
               var11
            );
            float var12 = this.ЗЖ + 126.0F;
            float var13 = Math.min(34.0F, Math.min((this.field_417_424__float - 48.0F) / 9.0F, (this.field_417_42d__float - 214.0F) / 4.0F));
            var13 = Math.max(18.0F, var13);
            float var14 = var13 * 9.0F + 24.0F;
            float var15 = this.field_417_419__float + (this.field_417_424__float - var14) / 2.0F;
            this.弟(Localization.translate(Есм), var15, this.ЗЖ + 108.0F, 9, this.method_44e__int());

            for (int var16 = 0; var16 < field_417__EquipmentSlot_19zyjypArray1.length; var16++) {
               this.з(
                  var5.getItemBySlot(field_417__EquipmentSlot_19zyjypArray1[var16]),
                  var15 + var14 - 85.0F + (float)(var16 * 17),
                  this.ЗЖ + 102.0F,
                  15.0F,
                  false
               );
            }

            for (int var26 = 0; var26 < 4; var26++) {
               for (int var17 = 0; var17 < 9; var17++) {
                  int var18 = var26 == 3 ? var17 : 9 + var26 * 9 + var17;
                  this.з(
                     var5.getInventory().getItem(var18),
                     var15 + (float)var17 * (var13 + 3.0F),
                     var12 + (float)var26 * (var13 + 3.0F) + (float)(var26 == 3 ? 4 : 0),
                     var13,
                     var26 == 3 && var5.getInventory().getSelectedSlot() == var17
                  );
               }
            }

            float var27 = this.ЗЖ + this.field_417_42d__float - 67.0F;
            float var28 = (this.field_417_424__float - 32.0F) / 2.0F;
            this.弟(
               ЕсБ,
               var6 ? Localization.translate(Ес西) : Localization.translate(ЕсК),
               this.field_417_419__float + 12.0F,
               var27,
               var28,
               27.0F,
               true,
               true,
               () -> {
                  this.弟у();
                  if (var6) {
                     this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().lЭ();
                  } else {
                     this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().нц(var2);
                  }
               }
            );
            this.弟(
               ЕсВ,
               Localization.translate(ЕсЬ),
               this.field_417_419__float + 20.0F + var28,
               var27,
               var28,
               27.0F,
               false,
               true,
               () -> this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().нЗ(var2)
            );
            float var29 = (this.field_417_424__float - 36.0F) / 3.0F;
            var29 = (this.field_417_424__float - 42.0F) / 4.0F;
            String[] var19 = new String[]{Localization.translate(Еск), Localization.translate(Ес3), Localization.translate(Ес衣), ЕсХ};
            String[] var20 = new String[]{Ес1, Есн, Ес_, Ес0};

            for (int var21 = 0; var21 < var19.length; var21++) {
               String var22 = var20[var21];
               this.弟(
                  "move:" + var22,
                  var19[var21],
                  this.field_417_419__float + 12.0F + (float)var21 * (var29 + 6.0F),
                  var27 + 33.0F,
                  var29,
                  23.0F,
                  false,
                  true,
                  () -> {
                     if (var22.equals(ЕДэ)) {
                        this.е(ЕД2);
                     } else {
                        this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().З(var2, var22);
                     }
                  }
               );
            }
         }
      }
   }

   private void 必(float var1, float var2, float var3) {
      boolean var4 = EmbeddedBaritoneAdapter.method_32_41f();
      boolean var5 = this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().method_41a__LocalPlayer_w4tbgu(this.ЕЭ) != null;
      this.弟(
         this.弟(var4 ? "Состояние: " + this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().诶(this.ЕЭ) : Ель, var3 - 32.0F, 11),
         var1 + 16.0F,
         var2 + 58.0F,
         11,
         this.method_44e__int()
      );
      this.弟(this.а, Елч, Елп, var1 + 16.0F, var2 + 87.0F, var3 - 32.0F);
      this.弟(Ел西, var1 + 16.0F, var2 + 150.0F, 11, this.method_44e__int());
      this.弟(ЕлО, var1 + 16.0F, var2 + 174.0F, 11, this.method_44e__int());
      this.弟(ЕлУ, var1 + 16.0F, var2 + 202.0F, 10, this.method_44e__int());
      float var6 = (var3 - 40.0F) / 2.0F;
      this.弟(ЕлИ, Localization.translate(Ел9), var1 + 16.0F, var2 + 235.0F, var6, 25.0F, true, var4 && var5 && !this.а.фТ.isBlank(), this::弟Н);
      this.弟(
         ЕлХ,
         Localization.translate(Ел1),
         var1 + 24.0F + var6,
         var2 + 235.0F,
         var6,
         25.0F,
         false,
         var5,
         () -> this.method_5f1f__C_0zMj2RMMYqjeJIkH_iwmmks().З(this.ЕЭ, ЕДЪ)
      );
   }

   private static record ClickRegion(float x, float y, float w, float h, Runnable run) {
      boolean hit(float var1, float var2) {
         return var1 >= this.x && var2 >= this.y && var1 < this.x + this.w && var2 < this.y + this.h;
      }
   }

   private static final class EditorState {
      private final int лы;
      private String фТ = "";
      private int лш;
      private boolean хв;
      private static final String сОР = new String("[\\p{Cntrl}§]");

      void Цд(String var1) {
         this.фТ = var1;
         this.лш = var1.length();
         this.хв = false;
      }

      EditorState(int var1) {
         this.лы = var1;
      }

      void л(int var1, int var2) {
         boolean var3 = (var2 & 2) != 0;
         if (var3 && var1 == 65) {
            this.хв = true;
         } else if (var3 && var1 == 67) {
            if (this.хв) {
               Minecraft.getInstance().keyboardHandler.setClipboard(this.фТ);
            }
         } else if (var3 && var1 == 88) {
            if (this.хв) {
               Minecraft.getInstance().keyboardHandler.setClipboard(this.фТ);
               this.Цд("");
            }
         } else if (var3 && var1 == 86) {
            this.Цф(Minecraft.getInstance().keyboardHandler.getClipboard());
         } else if (var1 != 259 && var1 != 261) {
            if (var1 == 263) {
               if (this.лш > 0) {
                  this.лш = this.фТ.offsetByCodePoints(this.лш, -1);
               }

               this.хв = false;
            } else if (var1 == 262) {
               if (this.лш < this.фТ.length()) {
                  this.лш = this.фТ.offsetByCodePoints(this.лш, 1);
               }

               this.хв = false;
            } else if (var1 == 268) {
               this.лш = 0;
               this.хв = false;
            } else if (var1 == 269) {
               this.лш = this.фТ.length();
               this.хв = false;
            }
         } else if (this.хв) {
            this.Цд("");
         } else if (var1 == 259 && this.лш > 0) {
            int var4 = this.фТ.offsetByCodePoints(this.лш, -1);
            this.фТ = this.фТ.substring(0, var4) + this.фТ.substring(this.лш);
            this.лш = var4;
         } else if (var1 == 261 && this.лш < this.фТ.length()) {
            this.фТ = this.фТ.substring(0, this.лш) + this.фТ.substring(this.фТ.offsetByCodePoints(this.лш, 1));
         }
      }

      void Цф(String var1) {
         String var2 = var1.replaceAll(сОР, "");
         if (this.хв) {
            this.Цд("");
         }

         int var3 = this.лы - this.фТ.length();
         if (var2.length() > var3) {
            int var4 = Math.max(0, var3);
            if (var4 > 0 && Character.isHighSurrogate(var2.charAt(var4 - 1))) {
               var4--;
            }

            var2 = var2.substring(0, var4);
         }

         this.фТ = this.фТ.substring(0, this.лш) + var2 + this.фТ.substring(this.лш);
         this.лш = this.лш + var2.length();
      }
   }

   private static record RichText(String text, List<ChatLinks.LinkSpan> links) {
   }
}
